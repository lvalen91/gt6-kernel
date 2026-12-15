// SPDX-License-Identifier: GPL-2.0
/*
 * gt6sim_i2c: TEST-ONLY emulated I2C adapter for the GT6 6.18 driver
 * simulation in QEMU virt. Do not use it on hardware.
 *
 * The adapter emulates three register models:
 *   0x5c PR2000, 0x20 LT8918, 0x29 LT8911EXB.
 * Each model is a register file with 256 pages of 256 registers. Register
 * 0xff selects the page. A write message is <reg> <data...>; the register
 * pointer increments after each data byte. A read message reads from the
 * pointer and increments it. The read values of the status registers come
 * only from the register accesses in the drivers under test and from the RE
 * data. The source of each value is in the comment at the value. A value
 * that has no source is marked "MODEL CHOICE". A model only shows the
 * driver logic against the model. It does not prove hardware behaviour.
 *
 * Module parameters (also writable in /sys/module/gt6sim_i2c/parameters/):
 *   fail_at=N      transfer N (1 = first, counted after a stats reset) fails
 *   fail_count=K   K transfers fail from transfer N (default 1)
 *   fail_errno=E   positive errno for the failure (default 5 = EIO, 110 = ETIMEDOUT)
 *   fail_addr=A    count only transfers to address A (0 = all addresses)
 *   pr_chipid, lt18_chipid, lt11_chipid  chip ID values of the models
 *   pr_signal, pr_std   PR2000 page 0 registers 0x01 and 0x00
 *   lt18_signal         LT8918 clock meter and video check give a signal (1) or zeros (0)
 *   lt18_clk            LT8918 clock meter value (MODEL CHOICE, default 26188)
 *   lt11_aux_ok         LT8911EXB AUX status 0x0c (1) or 0x00 (0)
 *   lt11_pll_lock, lt11_lt_result, lt11_vtotal
 *   trace=1             print each register access (slow)
 * debugfs: /sys/kernel/debug/gt6sim_i2c/stats (read: counters; write: reset
 * the counters and the fault counter).
 */
#include <linux/debugfs.h>
#include <linux/i2c.h>
#include <linux/module.h>
#include <linux/mutex.h>
#include <linux/of.h>
#include <linux/platform_device.h>
#include <linux/seq_file.h>
#include <linux/slab.h>
#include <linux/vmalloc.h>

static unsigned int fail_at;
module_param(fail_at, uint, 0644);
static unsigned int fail_count = 1;
module_param(fail_count, uint, 0644);
static unsigned int fail_errno = EIO;
module_param(fail_errno, uint, 0644);
static unsigned int fail_addr;
module_param(fail_addr, uint, 0644);
/* libais_pr2000.so detect: reg 0x00fc, expect 0x2000 (re/vendor/ais_camera/register_tables.tsv:1842) */
static unsigned int pr_chipid = 0x2000;
module_param(pr_chipid, uint, 0644);
/* libais_lt8918.so detect: reg 0x0000, expect 0x1603 (re/vendor/ais_camera/sensor_backends.tsv:27) */
static unsigned int lt18_chipid = 0x1603;
module_param(lt18_chipid, uint, 0644);
/* lontium-lt8911exb.c:1118 expects 17 05 e0 (design_trace.tsv D.005: RE-KERNEL + FRAMARCHY) */
static unsigned int lt11_chipid = 0x1705e0;
module_param(lt11_chipid, uint, 0644);
/* pr2000.c:849-852: 0 = no signal */
static unsigned int pr_signal = 1;
module_param(pr_signal, uint, 0644);
/* pr2000.c:861-866: bits 2:0 = 1 gives PAL. MODEL CHOICE: PAL (runtime_crosscheck.tsv shows PAL on the unit) */
static unsigned int pr_std = 0x01;
module_param(pr_std, uint, 0644);
static unsigned int lt18_signal = 1;
module_param(lt18_signal, uint, 0644);
static unsigned int lt18_clk = 26188;
module_param(lt18_clk, uint, 0644);
static unsigned int lt11_aux_ok = 1;
module_param(lt11_aux_ok, uint, 0644);
/* lontium-lt8911exb.c:61-62: bit 1 = locked */
static unsigned int lt11_pll_lock = 1;
module_param(lt11_pll_lock, uint, 0644);
/* lontium-lt8911exb.c:79-81: bit 5 done, bits 4:0 = 0x1e OK */
static unsigned int lt11_lt_result = 0x3e;
module_param(lt11_lt_result, uint, 0644);
/* design_trace.tsv D.020: unit vtotal 1125 */
static unsigned int lt11_vtotal = 1125;
module_param(lt11_vtotal, uint, 0644);
static bool trace;
module_param(trace, bool, 0644);

enum sim_kind { SIM_PR2000, SIM_LT8918, SIM_LT8911EXB, SIM_NUM };

struct sim_dev {
	const char *name;
	u16 addr;
	u8 page;
	u8 ptr;
	u8 (*regs)[256];		/* [page][reg] */
	/* LT8911EXB AUX FIFO model */
	u8 aux_req[32];
	unsigned int aux_req_len;
	u8 aux_rep[32];
	unsigned int aux_rep_len, aux_rep_pos;
	u8 dpcd[0x300];
	/* statistics */
	u64 xfers, msgs, wr_bytes, rd_bytes, reg_wr, reg_rd, page_wr, faults;
};

struct sim_bus {
	struct i2c_adapter adap;
	struct mutex lock;		/* protects the models and the counters */
	struct sim_dev dev[SIM_NUM];
	u64 seq;			/* counted transfers for fault injection */
	u64 nack;
	struct dentry *dbg;
};

static struct sim_dev *sim_find(struct sim_bus *bus, u16 addr)
{
	int i;

	for (i = 0; i < SIM_NUM; i++)
		if (bus->dev[i].addr == addr)
			return &bus->dev[i];
	return NULL;
}

/* LT8911EXB AUX request through the page 0xa6 FIFO (lontium-lt8911exb.c:267-361) */
static void lt11_aux_run(struct sim_dev *d)
{
	unsigned int cmd, addr, len, i;

	d->aux_rep_len = 0;
	d->aux_rep_pos = 0;
	if (d->aux_req_len < 4)
		return;
	cmd = d->aux_req[0] >> 4;
	addr = (d->aux_req[0] & 0x0f) << 16 | d->aux_req[1] << 8 | d->aux_req[2];
	len = d->aux_req[3] + 1;
	if (len > 16)
		len = 16;
	/* first reply byte: reply header, ACK = 0 (lontium-lt8911exb.c:349) */
	d->aux_rep[d->aux_rep_len++] = 0x00;
	switch (cmd & ~0x4) {	/* without the MOT bit */
	case 0x9:		/* native read */
		for (i = 0; i < len; i++)
			d->aux_rep[d->aux_rep_len++] =
				addr + i < sizeof(d->dpcd) ? d->dpcd[addr + i] : 0;
		break;
	case 0x8:		/* native write */
		for (i = 0; i < len && 4 + i < d->aux_req_len; i++)
			if (addr + i < sizeof(d->dpcd))
				d->dpcd[addr + i] = d->aux_req[4 + i];
		break;
	case 0x1:		/* I2C read: MODEL CHOICE, data 0xff */
		for (i = 0; i < len; i++)
			d->aux_rep[d->aux_rep_len++] = 0xff;
		break;
	default:		/* I2C write: ACK */
		break;
	}
	d->aux_req_len = 0;
}

static u8 sim_read_reg(struct sim_dev *d, enum sim_kind k, u8 reg)
{
	u8 page = d->page;
	unsigned int v;

	if (reg == 0xff)
		return page;

	switch (k) {
	case SIM_PR2000:
		/* identify reads 0xfc/0xfd without a page write (pr2000.c:1505-1506) */
		if (reg == 0xfc)
			return pr_chipid >> 8;
		if (reg == 0xfd)
			return pr_chipid & 0xff;
		if (page == 0 && reg == 0x01)
			return pr_signal;
		if (page == 0 && reg == 0x00)
			return pr_std;
		break;
	case SIM_LT8918:
		if (page == 0x60 && reg == 0x00)	/* spec_registers.tsv:13 */
			return lt18_chipid >> 8;
		if (page == 0x60 && reg == 0x01)	/* spec_registers.tsv:14 */
			return lt18_chipid & 0xff;
		if (page == 0x80) {
			/* clock meter 0x30..0x32 (lt8918.c:575-579): 20-bit value */
			v = lt18_signal ? lt18_clk : 0;
			if (reg == 0x30)
				return (v >> 16) & 0x0f;
			if (reg == 0x31)
				return (v >> 8) & 0xff;
			if (reg == 0x32)
				return v & 0xff;
			/* video check: vact 0x50/0x51, hact 0x52/0x53 (lt8918.c:621-622) */
			v = lt18_signal ? 480 : 0;
			if (reg == 0x50)
				return v >> 8;
			if (reg == 0x51)
				return v & 0xff;
			v = lt18_signal ? 800 : 0;
			if (reg == 0x52)
				return v >> 8;
			if (reg == 0x53)
				return v & 0xff;
		}
		break;
	case SIM_LT8911EXB:
		if (page == 0x81 && reg <= 0x02)	/* chip ID (lontium-lt8911exb.c:1118) */
			return (lt11_chipid >> (8 * (2 - reg))) & 0xff;
		if (page == 0x87 && reg == 0x37)
			return lt11_pll_lock ? 0x02 : 0x00;
		if (page == 0xac && reg == 0x82)
			return lt11_lt_result;
		if (page == 0xac && reg == 0x83)	/* MODEL CHOICE: link rate code */
			return 0x0a;
		if (page == 0xac && reg == 0x84)	/* MODEL CHOICE: 2 lanes */
			return 0x02;
		if (page == 0x85 && reg == 0x50)	/* byte clock stable (lontium-lt8911exb.c:764) */
			return 0x03;
		if (page == 0x85 && reg >= 0x4d && reg <= 0x4f)	/* MODEL CHOICE */
			return 0x01;
		if (page == 0x85 && reg == 0x76)
			return lt11_vtotal >> 8;
		if (page == 0x85 && reg == 0x77)
			return lt11_vtotal & 0xff;
		if (page == 0xd0 && reg == 0x82)	/* hact * 3 (lontium-lt8911exb.c:772-773) */
			return (1920 * 3) >> 8;
		if (page == 0xd0 && reg == 0x83)
			return (1920 * 3) & 0xff;
		if (page == 0xd0 && reg == 0x85)
			return 1080 >> 8;
		if (page == 0xd0 && reg == 0x86)
			return 1080 & 0xff;
		if (page == 0xd0 && reg == 0x87)	/* PCR stable bit 4 (lontium-lt8911exb.c:88) */
			return 0x10;
		if (page == 0xa6 && reg == 0x25)	/* AUX done 0x0c (lontium-lt8911exb.c:66) */
			return lt11_aux_ok ? 0x0c : 0x00;
		if (page == 0xa6 && reg == 0x39)
			return 0x00;
		if (page == 0xa6 && reg == 0x2b) {	/* reply FIFO */
			if (d->aux_rep_pos < d->aux_rep_len)
				return d->aux_rep[d->aux_rep_pos++];
			return 0x00;
		}
		break;
	default:
		break;
	}
	return d->regs[page][reg];
}

static void sim_write_reg(struct sim_dev *d, enum sim_kind k, u8 reg, u8 val)
{
	if (reg == 0xff) {
		d->page = val;
		d->page_wr++;
		return;
	}
	d->regs[d->page][reg] = val;
	if (k != SIM_LT8911EXB || d->page != 0xa6)
		return;
	if (reg == 0x2a) {			/* AUX mode: MODEL CHOICE, clear the FIFO */
		d->aux_req_len = 0;
	} else if (reg == 0x2b) {		/* request FIFO */
		if (d->aux_req_len < sizeof(d->aux_req))
			d->aux_req[d->aux_req_len++] = val;
	} else if (reg == 0x2c && lt11_aux_ok) {	/* start */
		lt11_aux_run(d);
	}
}

static int sim_xfer(struct i2c_adapter *adap, struct i2c_msg *msgs, int num)
{
	struct sim_bus *bus = i2c_get_adapdata(adap);
	struct sim_dev *d;
	enum sim_kind k;
	int i, j, ret = num;

	mutex_lock(&bus->lock);
	d = sim_find(bus, msgs[0].addr);
	if (!d) {
		bus->nack++;
		ret = -ENXIO;
		goto out;
	}
	k = d - bus->dev;

	if (!fail_addr || fail_addr == d->addr) {
		bus->seq++;
		if (fail_at && bus->seq >= fail_at &&
		    bus->seq < (u64)fail_at + fail_count) {
			d->faults++;
			ret = -(int)fail_errno;
			if (trace)
				pr_info("gt6sim_i2c: %s transfer %llu fails with %d\n",
					d->name, bus->seq, ret);
			goto out;
		}
	}

	d->xfers++;
	for (i = 0; i < num; i++) {
		struct i2c_msg *m = &msgs[i];

		d->msgs++;
		if (m->addr != d->addr) {
			ret = -ENXIO;
			goto out;
		}
		if (m->flags & I2C_M_RD) {
			d->rd_bytes += m->len;
			for (j = 0; j < m->len; j++) {
				m->buf[j] = sim_read_reg(d, k, d->ptr);
				d->reg_rd++;
				if (trace)
					pr_info("gt6sim_i2c: %s R %02x%02x = %02x\n",
						d->name, d->page, d->ptr, m->buf[j]);
				d->ptr++;
			}
		} else {
			d->wr_bytes += m->len;
			if (!m->len)
				continue;
			d->ptr = m->buf[0];
			for (j = 1; j < m->len; j++) {
				if (trace)
					pr_info("gt6sim_i2c: %s W %02x%02x = %02x\n",
						d->name, d->page, d->ptr, m->buf[j]);
				sim_write_reg(d, k, d->ptr, m->buf[j]);
				d->reg_wr++;
				d->ptr++;
			}
		}
	}
out:
	mutex_unlock(&bus->lock);
	return ret;
}

static u32 sim_func(struct i2c_adapter *adap)
{
	return I2C_FUNC_I2C | I2C_FUNC_SMBUS_EMUL;
}

static const struct i2c_algorithm sim_algo = {
	.xfer = sim_xfer,
	.functionality = sim_func,
};

static int sim_stats_show(struct seq_file *s, void *unused)
{
	struct sim_bus *bus = s->private;
	int i;

	mutex_lock(&bus->lock);
	seq_puts(s, "name\taddr\txfers\tmsgs\twr_bytes\trd_bytes\treg_wr\treg_rd\tpage_wr\tfaults\n");
	for (i = 0; i < SIM_NUM; i++) {
		struct sim_dev *d = &bus->dev[i];

		seq_printf(s, "%s\t0x%02x\t%llu\t%llu\t%llu\t%llu\t%llu\t%llu\t%llu\t%llu\n",
			   d->name, d->addr, d->xfers, d->msgs, d->wr_bytes,
			   d->rd_bytes, d->reg_wr, d->reg_rd, d->page_wr, d->faults);
	}
	seq_printf(s, "seq\t%llu\nnack\t%llu\n", bus->seq, bus->nack);
	mutex_unlock(&bus->lock);
	return 0;
}

static int sim_stats_open(struct inode *inode, struct file *file)
{
	return single_open(file, sim_stats_show, inode->i_private);
}

static ssize_t sim_stats_write(struct file *file, const char __user *ubuf,
			       size_t count, loff_t *ppos)
{
	struct sim_bus *bus = ((struct seq_file *)file->private_data)->private;
	int i;

	mutex_lock(&bus->lock);
	for (i = 0; i < SIM_NUM; i++) {
		struct sim_dev *d = &bus->dev[i];

		d->xfers = d->msgs = d->wr_bytes = d->rd_bytes = 0;
		d->reg_wr = d->reg_rd = d->page_wr = d->faults = 0;
	}
	bus->seq = 0;
	bus->nack = 0;
	mutex_unlock(&bus->lock);
	return count;
}

static const struct file_operations sim_stats_fops = {
	.owner = THIS_MODULE,
	.open = sim_stats_open,
	.read = seq_read,
	.write = sim_stats_write,
	.llseek = seq_lseek,
	.release = single_release,
};

static int sim_probe(struct platform_device *pdev)
{
	static const struct { const char *name; u16 addr; } ids[SIM_NUM] = {
		[SIM_PR2000] = { "pr2000", 0x5c },
		[SIM_LT8918] = { "lt8918", 0x20 },
		[SIM_LT8911EXB] = { "lt8911exb", 0x29 },
	};
	struct sim_bus *bus;
	int i, ret;

	bus = devm_kzalloc(&pdev->dev, sizeof(*bus), GFP_KERNEL);
	if (!bus)
		return -ENOMEM;
	mutex_init(&bus->lock);
	for (i = 0; i < SIM_NUM; i++) {
		bus->dev[i].name = ids[i].name;
		bus->dev[i].addr = ids[i].addr;
		bus->dev[i].regs = devm_kzalloc(&pdev->dev, 256 * 256, GFP_KERNEL);
		if (!bus->dev[i].regs)
			return -ENOMEM;
	}
	/* MODEL CHOICE: DPCD revision 1.2, max rate 0x0a, 2 lanes + enhanced framing */
	bus->dev[SIM_LT8911EXB].dpcd[0x000] = 0x12;
	bus->dev[SIM_LT8911EXB].dpcd[0x001] = 0x0a;
	bus->dev[SIM_LT8911EXB].dpcd[0x002] = 0x82;
	bus->dev[SIM_LT8911EXB].dpcd[0x00d] = 0x01;	/* eDP: alternate scrambler reset capable */

	bus->adap.owner = THIS_MODULE;
	bus->adap.algo = &sim_algo;
	bus->adap.dev.parent = &pdev->dev;
	bus->adap.dev.of_node = pdev->dev.of_node;
	strscpy(bus->adap.name, "gt6sim-i2c", sizeof(bus->adap.name));
	i2c_set_adapdata(&bus->adap, bus);
	platform_set_drvdata(pdev, bus);

	bus->dbg = debugfs_create_dir("gt6sim_i2c", NULL);
	debugfs_create_file("stats", 0600, bus->dbg, bus, &sim_stats_fops);

	ret = i2c_add_adapter(&bus->adap);
	if (ret)
		debugfs_remove_recursive(bus->dbg);
	return ret;
}

static void sim_remove(struct platform_device *pdev)
{
	struct sim_bus *bus = platform_get_drvdata(pdev);

	i2c_del_adapter(&bus->adap);
	debugfs_remove_recursive(bus->dbg);
}

static const struct of_device_id sim_of_match[] = {
	{ .compatible = "gt6sim,i2c-emu" },
	{ }
};
MODULE_DEVICE_TABLE(of, sim_of_match);

static struct platform_driver sim_driver = {
	.probe = sim_probe,
	.remove = sim_remove,
	.driver = {
		.name = "gt6sim-i2c",
		.of_match_table = sim_of_match,
	},
};
module_platform_driver(sim_driver);

MODULE_DESCRIPTION("TEST ONLY: emulated I2C adapter with GT6 chip models");
MODULE_LICENSE("GPL");
