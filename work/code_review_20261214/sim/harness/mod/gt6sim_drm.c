// SPDX-License-Identifier: GPL-2.0
/*
 * gt6sim_drm: TEST-ONLY display pipeline parts for the GT6 6.18 LT8911EXB
 * simulation in QEMU virt. Do not use it on hardware.
 *
 *  "gt6sim,dsi-host": a MIPI DSI host that accepts attach and all transfers.
 *  "gt6sim,panel":    a drm_panel with one 1920x1080 mode (design_trace.tsv
 *                     D.020: 88/44/148/2200, 4/5/36/1125, 148.5 MHz).
 *  "gt6sim,kms":      a DRM device with one simple display pipe. It attaches
 *                     the bridge that the "gt6sim,bridge" phandle gives.
 *                     A mode set from user space (modetest) calls the bridge
 *                     atomic_enable.
 * The simple pipe has no hardware and no vblank interrupt. The atomic helpers
 * send a fake vblank event (no_vblank).
 */
#include <linux/module.h>
#include <linux/of.h>
#include <linux/platform_device.h>
#include <drm/drm_atomic_helper.h>
#include <drm/drm_bridge.h>
#include <drm/drm_drv.h>
#include <drm/drm_fourcc.h>
#include <drm/drm_gem_framebuffer_helper.h>
#include <drm/drm_gem_shmem_helper.h>
#include <drm/drm_mipi_dsi.h>
#include <drm/drm_modes.h>
#include <drm/drm_panel.h>
#include <drm/drm_probe_helper.h>
#include <drm/drm_simple_kms_helper.h>

/* ------------------------------------------------------------------ */
/* DSI host                                                            */
/* ------------------------------------------------------------------ */

struct simdsi {
	struct mipi_dsi_host host;
	unsigned int attach_count, detach_count, xfer_count;
};

static int simdsi_attach(struct mipi_dsi_host *host, struct mipi_dsi_device *dsi)
{
	struct simdsi *s = container_of(host, struct simdsi, host);

	s->attach_count++;
	dev_info(host->dev, "attach %s: lanes %u format %d mode_flags 0x%lx\n",
		 dsi->name, dsi->lanes, dsi->format, dsi->mode_flags);
	return 0;
}

static int simdsi_detach(struct mipi_dsi_host *host, struct mipi_dsi_device *dsi)
{
	struct simdsi *s = container_of(host, struct simdsi, host);

	s->detach_count++;
	dev_info(host->dev, "detach %s\n", dsi->name);
	return 0;
}

static ssize_t simdsi_transfer(struct mipi_dsi_host *host,
			       const struct mipi_dsi_msg *msg)
{
	struct simdsi *s = container_of(host, struct simdsi, host);

	s->xfer_count++;
	return msg->tx_len;
}

static const struct mipi_dsi_host_ops simdsi_ops = {
	.attach = simdsi_attach,
	.detach = simdsi_detach,
	.transfer = simdsi_transfer,
};

static int simdsi_probe(struct platform_device *pdev)
{
	struct simdsi *s;

	s = devm_kzalloc(&pdev->dev, sizeof(*s), GFP_KERNEL);
	if (!s)
		return -ENOMEM;
	s->host.dev = &pdev->dev;
	s->host.ops = &simdsi_ops;
	platform_set_drvdata(pdev, s);
	return mipi_dsi_host_register(&s->host);
}

static void simdsi_remove(struct platform_device *pdev)
{
	struct simdsi *s = platform_get_drvdata(pdev);

	mipi_dsi_host_unregister(&s->host);
}

static const struct of_device_id simdsi_of_match[] = {
	{ .compatible = "gt6sim,dsi-host" },
	{ }
};

static struct platform_driver simdsi_driver = {
	.probe = simdsi_probe,
	.remove = simdsi_remove,
	.driver = { .name = "gt6sim-dsi", .of_match_table = simdsi_of_match },
};

/* ------------------------------------------------------------------ */
/* Panel                                                               */
/* ------------------------------------------------------------------ */

struct simpanel {
	struct drm_panel panel;
};

static const struct drm_display_mode simpanel_mode = {
	.clock = 148500,
	.hdisplay = 1920,
	.hsync_start = 1920 + 88,
	.hsync_end = 1920 + 88 + 44,
	.htotal = 2200,
	.vdisplay = 1080,
	.vsync_start = 1080 + 4,
	.vsync_end = 1080 + 4 + 5,
	.vtotal = 1125,
};

static int simpanel_get_modes(struct drm_panel *panel,
			      struct drm_connector *connector)
{
	struct drm_display_mode *mode;

	mode = drm_mode_duplicate(connector->dev, &simpanel_mode);
	if (!mode)
		return -ENOMEM;
	drm_mode_set_name(mode);
	mode->type = DRM_MODE_TYPE_DRIVER | DRM_MODE_TYPE_PREFERRED;
	drm_mode_probed_add(connector, mode);
	connector->display_info.bpc = 8;
	connector->display_info.width_mm = 256;
	connector->display_info.height_mm = 144;
	return 1;
}

static const struct drm_panel_funcs simpanel_funcs = {
	.get_modes = simpanel_get_modes,
};

static int simpanel_probe(struct platform_device *pdev)
{
	struct simpanel *p;

	p = devm_drm_panel_alloc(&pdev->dev, struct simpanel, panel,
				 &simpanel_funcs, DRM_MODE_CONNECTOR_eDP);
	if (IS_ERR(p))
		return PTR_ERR(p);
	platform_set_drvdata(pdev, p);
	drm_panel_add(&p->panel);
	return 0;
}

static void simpanel_remove(struct platform_device *pdev)
{
	struct simpanel *p = platform_get_drvdata(pdev);

	drm_panel_remove(&p->panel);
}

static const struct of_device_id simpanel_of_match[] = {
	{ .compatible = "gt6sim,panel" },
	{ }
};

static struct platform_driver simpanel_driver = {
	.probe = simpanel_probe,
	.remove = simpanel_remove,
	.driver = { .name = "gt6sim-panel", .of_match_table = simpanel_of_match },
};

/* ------------------------------------------------------------------ */
/* KMS device                                                          */
/* ------------------------------------------------------------------ */

struct simkms {
	struct drm_device drm;
	struct drm_simple_display_pipe pipe;
};

DEFINE_DRM_GEM_FOPS(simkms_fops);

static const struct drm_driver simkms_driver = {
	.driver_features = DRIVER_GEM | DRIVER_MODESET | DRIVER_ATOMIC,
	.fops = &simkms_fops,
	DRM_GEM_SHMEM_DRIVER_OPS,
	.name = "gt6sim",
	.desc = "GT6 simulation KMS (test only)",
	.major = 1,
	.minor = 0,
};

static const struct drm_mode_config_funcs simkms_mode_config_funcs = {
	.fb_create = drm_gem_fb_create,
	.atomic_check = drm_atomic_helper_check,
	.atomic_commit = drm_atomic_helper_commit,
};

static void simkms_enable(struct drm_simple_display_pipe *pipe,
			  struct drm_crtc_state *crtc_state,
			  struct drm_plane_state *plane_state)
{
	drm_info(pipe->crtc.dev, "pipe enable %dx%d\n",
		 crtc_state->adjusted_mode.hdisplay,
		 crtc_state->adjusted_mode.vdisplay);
}

static void simkms_disable(struct drm_simple_display_pipe *pipe)
{
	drm_info(pipe->crtc.dev, "pipe disable\n");
}

static void simkms_update(struct drm_simple_display_pipe *pipe,
			  struct drm_plane_state *old_state)
{
}

static const struct drm_simple_display_pipe_funcs simkms_pipe_funcs = {
	.enable = simkms_enable,
	.disable = simkms_disable,
	.update = simkms_update,
};

static const u32 simkms_formats[] = { DRM_FORMAT_XRGB8888 };

static int simkms_probe(struct platform_device *pdev)
{
	struct device *dev = &pdev->dev;
	struct drm_bridge *bridge;
	struct device_node *np;
	struct simkms *sk;
	struct drm_device *drm;
	int ret;

	np = of_parse_phandle(dev->of_node, "gt6sim,bridge", 0);
	if (!np)
		return -EINVAL;
	bridge = of_drm_find_bridge(np);
	of_node_put(np);
	if (!bridge)
		return dev_err_probe(dev, -EPROBE_DEFER, "bridge not found\n");

	sk = devm_drm_dev_alloc(dev, &simkms_driver, struct simkms, drm);
	if (IS_ERR(sk))
		return PTR_ERR(sk);
	drm = &sk->drm;
	platform_set_drvdata(pdev, sk);

	ret = drmm_mode_config_init(drm);
	if (ret)
		return ret;
	drm->mode_config.min_width = 0;
	drm->mode_config.min_height = 0;
	drm->mode_config.max_width = 4096;
	drm->mode_config.max_height = 4096;
	drm->mode_config.funcs = &simkms_mode_config_funcs;

	ret = drm_simple_display_pipe_init(drm, &sk->pipe, &simkms_pipe_funcs,
					   simkms_formats, ARRAY_SIZE(simkms_formats),
					   NULL, NULL);
	if (ret)
		return ret;
	/* flags 0: the last bridge (panel bridge) creates the connector */
	ret = drm_simple_display_pipe_attach_bridge(&sk->pipe, bridge);
	if (ret)
		return dev_err_probe(dev, ret, "bridge attach failed\n");

	drm_mode_config_reset(drm);
	ret = drm_dev_register(drm, 0);
	if (ret)
		return ret;
	drm_info(drm, "registered\n");
	return 0;
}

static void simkms_remove(struct platform_device *pdev)
{
	struct simkms *sk = platform_get_drvdata(pdev);

	drm_dev_unregister(&sk->drm);
	drm_atomic_helper_shutdown(&sk->drm);
}

static const struct of_device_id simkms_of_match[] = {
	{ .compatible = "gt6sim,kms" },
	{ }
};

static struct platform_driver simkms_driver_pd = {
	.probe = simkms_probe,
	.remove = simkms_remove,
	.driver = { .name = "gt6sim-kms", .of_match_table = simkms_of_match },
};

/*
 * kms=0 registers only the DSI host and the panel drivers. Use it for the
 * bridge probe/remove cycles: a KMS device that holds the bridge must not
 * stay bound while the bridge module unloads.
 */
static bool kms = true;
module_param(kms, bool, 0444);

static struct platform_driver * const simdrm_drivers[] = {
	&simdsi_driver, &simpanel_driver, &simkms_driver_pd,
};

static int __init simdrm_init(void)
{
	return platform_register_drivers(simdrm_drivers,
					 ARRAY_SIZE(simdrm_drivers) - (kms ? 0 : 1));
}
module_init(simdrm_init);

static void __exit simdrm_exit(void)
{
	platform_unregister_drivers(simdrm_drivers,
				    ARRAY_SIZE(simdrm_drivers) - (kms ? 0 : 1));
}
module_exit(simdrm_exit);

MODULE_DESCRIPTION("TEST ONLY: DSI host, panel and KMS device for the GT6 LT8911EXB simulation");
MODULE_LICENSE("GPL");
