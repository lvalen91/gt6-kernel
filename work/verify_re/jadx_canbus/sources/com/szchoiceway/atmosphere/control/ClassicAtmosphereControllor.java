package com.szchoiceway.atmosphere.control;

import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class ClassicAtmosphereControllor extends BaseAtmosphereControllor {
    @Override // com.szchoiceway.atmosphere.factory.AtmosphereControllor
    public void dynamicControl(boolean isNo) {
    }

    @Override // com.szchoiceway.atmosphere.factory.AtmosphereControllor
    public void initColor() {
        this.background.setBackgroundResource(R.drawable.chwy_ui4_classic_background);
        this.tvLabel.setText(this.mContext.getResources().getString(R.string.lbl_classic));
        this.tvLabel.setTextColor(-1);
        this.tvBiridess.setTextColor(-1);
        this.tv_info.setVisibility(8);
        this.chkAntennaSelection.setVisibility(8);
        this.btnJian.setImageResource(R.drawable.svg_tanchu_jian2);
        this.ivTaiyang.setImageResource(R.drawable.svg_taiyang);
        this.btnJia.setImageResource(R.drawable.svg_tanchu_jia2);
    }
}
