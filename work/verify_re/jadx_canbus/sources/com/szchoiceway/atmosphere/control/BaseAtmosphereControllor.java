package com.szchoiceway.atmosphere.control;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.atmosphere.factory.AtmosphereControllor;
import com.szchoiceway.atmosphere.util.AtmosphereUtil;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseAtmosphereControllor implements AtmosphereControllor {
    protected View background;
    protected int brightness = 0;
    protected ImageView btnJia;
    protected ImageView btnJian;
    protected CheckBox chkAntennaSelection;
    protected ImageView ivTaiyang;
    protected Context mContext;
    protected TextView tvBiridess;
    protected TextView tvLabel;
    protected TextView tv_info;
    private View view;

    @Override // com.szchoiceway.atmosphere.factory.AtmosphereControllor
    public void initView(View view) {
        this.view = view;
        this.mContext = view.getContext();
        this.background = view.findViewById(R.id.viewBackground);
        this.tvLabel = (TextView) view.findViewById(R.id.tvLabel);
        this.chkAntennaSelection = (CheckBox) view.findViewById(R.id.chkAntennaSelection);
        this.tv_info = (TextView) view.findViewById(R.id.tv_info);
        this.ivTaiyang = (ImageView) view.findViewById(R.id.ivTaiyang);
        this.btnJian = (ImageView) view.findViewById(R.id.btnJian);
        this.btnJia = (ImageView) view.findViewById(R.id.btnJia);
        this.tvBiridess = (TextView) view.findViewById(R.id.tvBiridess);
    }

    @Override // com.szchoiceway.atmosphere.factory.AtmosphereControllor
    public void refreshColorValue(int brightness) {
        this.brightness = brightness;
        TextView textView = this.tvBiridess;
        if (textView != null) {
            textView.setText(String.valueOf(brightness));
        }
    }

    public void execBrightness() {
        if (this.brightness < 0) {
            this.brightness = 0;
        }
        if (this.brightness > 4) {
            this.brightness = 4;
        }
    }

    @Override // com.szchoiceway.atmosphere.factory.AtmosphereControllor
    public void jian() {
        execBrightness();
        AtmosphereUtil atmosphereUtil = AtmosphereUtil.getInstance();
        int i = this.brightness - 1;
        this.brightness = i;
        atmosphereUtil.setBrightness(i);
        initColor();
        this.btnJian.setImageResource(R.drawable.svg_tanchu_jian2_orange);
    }

    @Override // com.szchoiceway.atmosphere.factory.AtmosphereControllor
    public void jia() {
        execBrightness();
        AtmosphereUtil atmosphereUtil = AtmosphereUtil.getInstance();
        int i = this.brightness + 1;
        this.brightness = i;
        atmosphereUtil.setBrightness(i);
        initColor();
        this.btnJia.setImageResource(R.drawable.svg_tanchu_jia2_orange);
    }

    public void SendCmdLstToCanbus(CanApp mApp, byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        Log.i(FragmentCanBase.TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        if (mApp != null) {
            try {
                if (mApp.getEvtService() != null) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    mApp.getEvtService().sendCanbusData(bArr2);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }
}
