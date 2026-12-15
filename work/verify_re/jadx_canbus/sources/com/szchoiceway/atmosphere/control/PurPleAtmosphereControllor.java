package com.szchoiceway.atmosphere.control;

import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class PurPleAtmosphereControllor extends BaseAtmosphereControllor {
    private static final int colorType = 4;

    @Override // com.szchoiceway.atmosphere.factory.AtmosphereControllor
    public void dynamicControl(boolean isNo) {
    }

    @Override // com.szchoiceway.atmosphere.factory.AtmosphereControllor
    public void initColor() {
        this.background.setBackgroundResource(R.drawable.chwy_ui4_junglegreen_background);
        this.tvLabel.setText(this.mContext.getString(R.string.lbl_jungle_green));
        this.tvLabel.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.tvBiridess.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        this.btnJian.setImageResource(R.drawable.svg_tanchu_jian2_black);
        this.ivTaiyang.setImageResource(R.drawable.svg_taiyang_black);
        this.btnJia.setImageResource(R.drawable.svg_tanchu_jia2_black);
    }
}
