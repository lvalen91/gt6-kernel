package com.szchoiceway.atmosphere.control;

import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class SunOrangeAtmosphereControllor extends BaseAtmosphereControllor {
    @Override // com.szchoiceway.atmosphere.factory.AtmosphereControllor
    public void dynamicControl(boolean isNo) {
    }

    @Override // com.szchoiceway.atmosphere.factory.AtmosphereControllor
    public void initColor() {
        this.background.setBackgroundResource(R.drawable.chwy_ui4_sunorange_background);
        this.tvLabel.setText(this.mContext.getString(R.string.lbl_sun_orange));
        this.tvLabel.setTextColor(-1);
        this.tvBiridess.setTextColor(-1);
        this.btnJian.setImageResource(R.drawable.svg_tanchu_jian2);
        this.ivTaiyang.setImageResource(R.drawable.svg_taiyang);
        this.btnJia.setImageResource(R.drawable.svg_tanchu_jia2);
    }
}
