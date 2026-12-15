package com.szchoiceway.canbus.GMOld;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.text.DecimalFormat;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentGMCTpms extends FragmentCanBase {
    public static final String TAG = "FragmentGMCTpms";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    public stZhongKongItemVal m_stZhongKongItemVal = new stZhongKongItemVal();
    private TextView m_ImgTPMSStatus = null;
    private TextView m_ImgTmpsFLValue = null;
    private TextView m_ImgTmpsFRValue = null;
    private TextView m_ImgTmpsRLValue = null;
    private TextView m_ImgTmpsRRValue = null;
    private TextView m_ImgTPMSUnit = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.GMOld.FragmentGMCTpms.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentGMCTpms.this.GetstBasicInfo();
            FragmentGMCTpms.this.OnRefreshCarSetInofo();
        }
    };
    private int mTmpsUnit = 0;

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
        sendQToCan((byte) 51);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_gmc_tpms_xp, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        this.m_stZhongKongItemVal = GMCanService.GetstZhongKongItemVal();
        m_stBasicInfo = GMCanService.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String str;
        String string;
        String str2;
        String string2;
        String string3;
        String str3;
        String string4;
        String string5;
        String str4;
        String str5;
        View view = this.mView;
        if (view == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.ImgTPMSStatus);
        this.m_ImgTPMSStatus = textView;
        String string6 = "";
        if (textView != null) {
            textView.setText("");
        }
        this.m_ImgTPMSUnit = (TextView) this.mView.findViewById(R.id.ImgTPMSUnit);
        Log.i(TAG, "m_byTPMSUnit = " + m_stBasicInfo.m_byTPMSUnit);
        if (this.m_ImgTPMSUnit != null) {
            int i = this.m_stZhongKongItemVal.iTemperatureUnit;
            if (i == 1) {
                this.mTmpsUnit = 1;
                str5 = "PSI";
            } else if (i == 2) {
                this.mTmpsUnit = 2;
                str5 = "BAR";
            } else {
                this.mTmpsUnit = 0;
                str5 = "KPA";
            }
            this.m_ImgTPMSUnit.setText(str5);
        }
        int i2 = this.mTmpsUnit;
        if (i2 == 1) {
            str = ((int) (((double) m_stBasicInfo.m_byFLTmpsData) * 0.1450377d)) + "";
        } else if (i2 == 2) {
            str = String.format(Locale.CHINA, "%.1f", Double.valueOf(((double) m_stBasicInfo.m_byFLTmpsData) * 0.01d));
        } else {
            str = m_stBasicInfo.m_byFLTmpsData + "";
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.ImgTmpsFLValue);
        this.m_ImgTmpsFLValue = textView2;
        if (textView2 != null) {
            textView2.setText(str);
        }
        int i3 = m_stBasicInfo.m_byFLTmpsStatus;
        int i4 = R.drawable.zuoqian_tire_d;
        if (i3 == 1) {
            string = getString(R.string.lbl_pressure_hi);
        } else if (m_stBasicInfo.m_byFLTmpsStatus == 2) {
            string = getString(R.string.lbl_pressure_lo);
        } else if (m_stBasicInfo.m_byFLTmpsStatus == 4) {
            string = getString(R.string.lbl_please_check_the_tire_pressure);
        } else {
            i4 = R.drawable.zuoqian_tire_n;
            string = "";
        }
        ImageView imageView = (ImageView) this.mView.findViewById(R.id.ImgTmpsFLTMPS);
        TextView textView3 = (TextView) this.mView.findViewById(R.id.tvFrontLeftInfor);
        if (imageView != null) {
            imageView.setBackgroundResource(i4);
        }
        if (textView3 != null) {
            textView3.setText(string);
        }
        int i5 = this.mTmpsUnit;
        if (i5 == 1) {
            str2 = ((int) (((double) m_stBasicInfo.m_byFRTmpsData) * 0.1450377d)) + "";
        } else if (i5 == 2) {
            str2 = String.format(Locale.CHINA, "%.1f", Double.valueOf(((double) m_stBasicInfo.m_byFRTmpsData) * 0.01d));
        } else {
            str2 = m_stBasicInfo.m_byFRTmpsData + "";
        }
        TextView textView4 = (TextView) this.mView.findViewById(R.id.ImgTmpsFRValue);
        this.m_ImgTmpsFRValue = textView4;
        if (textView4 != null) {
            textView4.setText(str2);
        }
        int i6 = m_stBasicInfo.m_byFRTmpsStatus;
        int i7 = R.drawable.youqian_tire_d;
        if (i6 == 1) {
            string2 = getString(R.string.lbl_pressure_hi);
        } else {
            if (m_stBasicInfo.m_byFRTmpsStatus == 2) {
                string3 = getString(R.string.lbl_pressure_lo);
            } else if (m_stBasicInfo.m_byFRTmpsStatus == 4) {
                string3 = getString(R.string.lbl_please_check_the_tire_pressure);
            } else {
                i7 = R.drawable.youqian_tire_n;
                string2 = "";
            }
            string2 = string3;
        }
        ImageView imageView2 = (ImageView) this.mView.findViewById(R.id.ImgTmpsFRTMPS);
        if (imageView2 != null) {
            imageView2.setBackgroundResource(i7);
        }
        TextView textView5 = (TextView) this.mView.findViewById(R.id.tvFrontRightInfor);
        if (textView5 != null) {
            textView5.setText(string2);
        }
        int i8 = this.mTmpsUnit;
        if (i8 == 1) {
            str3 = ((int) (((double) m_stBasicInfo.m_byRLTmpsData) * 0.1450377d)) + "";
        } else if (i8 == 2) {
            str3 = String.format(Locale.CHINA, "%.1f", Double.valueOf(((double) m_stBasicInfo.m_byRLTmpsData) * 0.01d));
        } else {
            str3 = m_stBasicInfo.m_byRLTmpsData + "";
        }
        TextView textView6 = (TextView) this.mView.findViewById(R.id.ImgTmpsRLValue);
        this.m_ImgTmpsRLValue = textView6;
        if (textView6 != null) {
            textView6.setText(str3);
        }
        int i9 = m_stBasicInfo.m_byRLTmpsStatus;
        int i10 = R.drawable.zuohou_tire_d;
        if (i9 == 1) {
            string4 = getString(R.string.lbl_pressure_hi);
        } else {
            if (m_stBasicInfo.m_byRLTmpsStatus == 2) {
                string5 = getString(R.string.lbl_pressure_lo);
            } else if (m_stBasicInfo.m_byRLTmpsStatus == 4) {
                string5 = getString(R.string.lbl_please_check_the_tire_pressure);
            } else {
                i10 = R.drawable.zuohou_tire_n;
                string4 = "";
            }
            string4 = string5;
        }
        ImageView imageView3 = (ImageView) this.mView.findViewById(R.id.ImgTmpsRLTMPS);
        if (imageView3 != null) {
            imageView3.setBackgroundResource(i10);
        }
        TextView textView7 = (TextView) this.mView.findViewById(R.id.tvRearLeftInfor);
        if (textView7 != null) {
            textView7.setText(string4);
        }
        int i11 = this.mTmpsUnit;
        if (i11 == 1) {
            str4 = ((int) (((double) m_stBasicInfo.m_byRRTmpsData) * 0.1450377d)) + "";
        } else if (i11 == 2) {
            str4 = String.format(Locale.CHINA, "%.1f", Double.valueOf(((double) m_stBasicInfo.m_byRRTmpsData) * 0.01d));
        } else {
            str4 = m_stBasicInfo.m_byRRTmpsData + "";
        }
        TextView textView8 = (TextView) this.mView.findViewById(R.id.ImgTmpsRRValue);
        this.m_ImgTmpsRRValue = textView8;
        if (textView8 != null) {
            textView8.setText(str4);
        }
        int i12 = m_stBasicInfo.m_byRRTmpsStatus;
        int i13 = R.drawable.youhou_tire_d;
        if (i12 == 1) {
            string6 = getString(R.string.lbl_pressure_hi);
        } else if (m_stBasicInfo.m_byRRTmpsStatus == 2) {
            string6 = getString(R.string.lbl_pressure_lo);
        } else if (m_stBasicInfo.m_byRRTmpsStatus == 4) {
            string6 = getString(R.string.lbl_please_check_the_tire_pressure);
        } else {
            i13 = R.drawable.youhou_tire_n;
        }
        ImageView imageView4 = (ImageView) this.mView.findViewById(R.id.ImgTmpsRRTMPS);
        if (imageView4 != null) {
            imageView4.setBackgroundResource(i13);
        }
        TextView textView9 = (TextView) this.mView.findViewById(R.id.tvRearRightInfor);
        if (textView9 != null) {
            textView9.setText(string6);
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    private String size2string(long size, float f) {
        return new DecimalFormat("0.00").format(size * f);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 1, 0};
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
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
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
