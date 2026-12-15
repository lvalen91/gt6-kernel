// SPDX-License-Identifier: GPL-2.0
/*
 * gt6sim_cam: TEST-ONLY camera host for the GT6 6.18 driver simulation.
 * It replaces camss in QEMU virt. It binds the sensor subdevices of its OF
 * graph endpoints with a v4l2 async notifier, registers a media device and
 * the subdevice nodes (/dev/v4l-subdevN), and gives debugfs controls:
 *   /sys/kernel/debug/gt6sim_cam/<subdev name>/stream        write 1 or 0
 *        (v4l2_subdev_call(sd, video, s_stream, n), same call as a bridge)
 *   /sys/kernel/debug/gt6sim_cam/<subdev name>/input_status  read
 *        (v4l2_subdev_call(sd, video, g_input_status))
 * Do not use it on hardware.
 */
#include <linux/debugfs.h>
#include <linux/module.h>
#include <linux/of.h>
#include <linux/platform_device.h>
#include <linux/property.h>
#include <media/media-device.h>
#include <media/v4l2-async.h>
#include <media/v4l2-device.h>
#include <media/v4l2-subdev.h>

#define SIMCAM_MAX	4

struct simcam {
	struct device *dev;
	struct media_device mdev;
	struct v4l2_device v4l2_dev;
	struct v4l2_async_notifier nf;
	struct mutex lock;		/* protects sd[] and the debugfs dirs */
	struct v4l2_subdev *sd[SIMCAM_MAX];
	struct dentry *sd_dir[SIMCAM_MAX];
	struct dentry *root;
};

static struct v4l2_subdev *simcam_sd(struct file *file, struct simcam **out)
{
	struct v4l2_subdev *sd = file->private_data;

	*out = dev_get_drvdata(sd->v4l2_dev->dev);
	return sd;
}

static ssize_t simcam_stream_write(struct file *file, const char __user *ubuf,
				   size_t count, loff_t *ppos)
{
	struct simcam *sc;
	struct v4l2_subdev *sd = simcam_sd(file, &sc);
	char c;
	int ret;

	if (!count || get_user(c, ubuf))
		return -EINVAL;
	ret = v4l2_subdev_call(sd, video, s_stream, c == '1');
	dev_info(sc->dev, "%s: s_stream(%d) = %d\n", sd->name, c == '1', ret);
	return ret ? ret : count;
}

static ssize_t simcam_status_read(struct file *file, char __user *ubuf,
				  size_t count, loff_t *ppos)
{
	struct simcam *sc;
	struct v4l2_subdev *sd = simcam_sd(file, &sc);
	char buf[48];
	u32 st = 0;
	int ret, len;

	if (*ppos)
		return 0;
	ret = v4l2_subdev_call(sd, video, g_input_status, &st);
	len = scnprintf(buf, sizeof(buf), "ret=%d status=0x%x\n", ret, st);
	return simple_read_from_buffer(ubuf, count, ppos, buf, len);
}

static const struct file_operations simcam_stream_fops = {
	.owner = THIS_MODULE,
	.open = simple_open,
	.write = simcam_stream_write,
};

static const struct file_operations simcam_status_fops = {
	.owner = THIS_MODULE,
	.open = simple_open,
	.read = simcam_status_read,
};

static int simcam_bound(struct v4l2_async_notifier *nf, struct v4l2_subdev *sd,
			struct v4l2_async_connection *asc)
{
	struct simcam *sc = container_of(nf, struct simcam, nf);
	char name[32];
	int i;

	mutex_lock(&sc->lock);
	for (i = 0; i < SIMCAM_MAX && sc->sd[i]; i++)
		;
	if (i == SIMCAM_MAX) {
		mutex_unlock(&sc->lock);
		return -ENOSPC;
	}
	sc->sd[i] = sd;
	scnprintf(name, sizeof(name), "%s", sd->name);
	strreplace(name, ' ', '_');
	sc->sd_dir[i] = debugfs_create_dir(name, sc->root);
	debugfs_create_file("stream", 0200, sc->sd_dir[i], sd, &simcam_stream_fops);
	debugfs_create_file("input_status", 0400, sc->sd_dir[i], sd, &simcam_status_fops);
	mutex_unlock(&sc->lock);
	dev_info(sc->dev, "bound %s\n", sd->name);
	return 0;
}

static void simcam_unbind(struct v4l2_async_notifier *nf, struct v4l2_subdev *sd,
			  struct v4l2_async_connection *asc)
{
	struct simcam *sc = container_of(nf, struct simcam, nf);
	int i;

	mutex_lock(&sc->lock);
	for (i = 0; i < SIMCAM_MAX; i++) {
		if (sc->sd[i] != sd)
			continue;
		debugfs_remove_recursive(sc->sd_dir[i]);
		sc->sd_dir[i] = NULL;
		sc->sd[i] = NULL;
	}
	mutex_unlock(&sc->lock);
	dev_info(sc->dev, "unbound %s\n", sd->name);
}

static int simcam_complete(struct v4l2_async_notifier *nf)
{
	struct simcam *sc = container_of(nf, struct simcam, nf);
	int ret;

	ret = v4l2_device_register_subdev_nodes(&sc->v4l2_dev);
	dev_info(sc->dev, "complete: register_subdev_nodes = %d\n", ret);
	return ret;
}

static const struct v4l2_async_notifier_operations simcam_nf_ops = {
	.bound = simcam_bound,
	.unbind = simcam_unbind,
	.complete = simcam_complete,
};

static int simcam_probe(struct platform_device *pdev)
{
	struct device *dev = &pdev->dev;
	struct fwnode_handle *ep;
	struct simcam *sc;
	int ret;

	sc = devm_kzalloc(dev, sizeof(*sc), GFP_KERNEL);
	if (!sc)
		return -ENOMEM;
	sc->dev = dev;
	mutex_init(&sc->lock);
	platform_set_drvdata(pdev, sc);

	sc->mdev.dev = dev;
	strscpy(sc->mdev.model, "gt6sim camera host", sizeof(sc->mdev.model));
	media_device_init(&sc->mdev);
	sc->v4l2_dev.mdev = &sc->mdev;
	ret = v4l2_device_register(dev, &sc->v4l2_dev);
	if (ret)
		goto err_mdev;
	ret = media_device_register(&sc->mdev);
	if (ret)
		goto err_v4l2;

	sc->root = debugfs_create_dir("gt6sim_cam", NULL);

	v4l2_async_nf_init(&sc->nf, &sc->v4l2_dev);
	fwnode_graph_for_each_endpoint(dev_fwnode(dev), ep) {
		struct v4l2_async_connection *asc;

		asc = v4l2_async_nf_add_fwnode_remote(&sc->nf, ep,
						      struct v4l2_async_connection);
		if (IS_ERR(asc))
			dev_warn(dev, "endpoint %pfw: %ld\n", ep, PTR_ERR(asc));
	}
	sc->nf.ops = &simcam_nf_ops;
	ret = v4l2_async_nf_register(&sc->nf);
	if (ret)
		goto err_nf;
	return 0;

err_nf:
	v4l2_async_nf_cleanup(&sc->nf);
	debugfs_remove_recursive(sc->root);
	media_device_unregister(&sc->mdev);
err_v4l2:
	v4l2_device_unregister(&sc->v4l2_dev);
err_mdev:
	media_device_cleanup(&sc->mdev);
	return ret;
}

static void simcam_remove(struct platform_device *pdev)
{
	struct simcam *sc = platform_get_drvdata(pdev);

	v4l2_async_nf_unregister(&sc->nf);
	v4l2_async_nf_cleanup(&sc->nf);
	debugfs_remove_recursive(sc->root);
	media_device_unregister(&sc->mdev);
	v4l2_device_unregister(&sc->v4l2_dev);
	media_device_cleanup(&sc->mdev);
}

static const struct of_device_id simcam_of_match[] = {
	{ .compatible = "gt6sim,camera-host" },
	{ }
};
MODULE_DEVICE_TABLE(of, simcam_of_match);

static struct platform_driver simcam_driver = {
	.probe = simcam_probe,
	.remove = simcam_remove,
	.driver = {
		.name = "gt6sim-cam",
		.of_match_table = simcam_of_match,
	},
};
module_platform_driver(simcam_driver);

MODULE_DESCRIPTION("TEST ONLY: camera host for the GT6 sensor driver simulation");
MODULE_LICENSE("GPL");
