package com.szchoiceway.canbus.GMOld;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.text.DecimalFormat;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentKepaqiTpms extends FragmentCanBase {
    public static final String TAG = "FragmentKepaqiTpms";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private TextView m_ImgTPMSStatus = null;
    private TextView m_ImgTmpsFLValue = null;
    private TextView m_ImgTmpsFRValue = null;
    private TextView m_ImgTmpsRLValue = null;
    private TextView m_ImgTmpsRRValue = null;
    private TextView m_ImgTmpsSpareValue = null;
    private TextView m_ImgTPMSUnit = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.GMOld.FragmentKepaqiTpms.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentKepaqiTpms.this.GetstBasicInfo();
            FragmentKepaqiTpms.this.OnRefreshCarSetInofo();
        }
    };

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
        sendQToCan((byte) 101);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_camry_tpms, (ViewGroup) null, false);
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
        m_stBasicInfo = GMCanService.GetstBasicInfo();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0221  */
    /* JADX WARN: Code duplicated, block: B:171:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fd  */
    public void OnRefreshCarSetInofo() {
        String strSize2string;
        String strSize2string2;
        String strSize2string3;
        String strSize2string4;
        if (this.mView == null) {
            return;
        }
        if (m_stBasicInfo.m_bSpareHaveTPMS == 0) {
            ShowWgt(R.id.ImgTmpsSpareTMPS, false);
            ShowWgt(R.id.ImgTmpsSpareValue, false);
        } else {
            ShowWgt(R.id.ImgTmpsSpareTMPS, true);
            ShowWgt(R.id.ImgTmpsSpareValue, true);
        }
        TextView textView = (TextView) this.mView.findViewById(R.id.ImgTPMSStatus);
        this.m_ImgTPMSStatus = textView;
        if (textView != null) {
            this.m_ImgTPMSStatus.setText(m_stBasicInfo.m_bHaveTPMS == 1 ? "" : "No Tpms Device");
        }
        this.m_ImgTPMSUnit = (TextView) this.mView.findViewById(R.id.ImgTPMSUnit);
        String str = TAG;
        Log.i(str, "m_byTPMSUnit = " + m_stBasicInfo.m_byTPMSUnit);
        String strSize2string5 = "--";
        if (this.m_ImgTPMSUnit != null) {
            int i = m_stBasicInfo.m_byTPMSUnit;
            String str2 = "KPA";
            if (i == 0) {
                str2 = (this.mAirSupplierID == 8 && (this.mCarType == 201 || this.mCarType == 202 || this.mCarType == 216)) ? "0.1BAR" : "BAR";
            } else if (i == 1) {
                str2 = "PSI";
            } else if (i == 2) {
                if (this.mAirSupplierID == 8 && (this.mCarType == 201 || this.mCarType == 202 || this.mCarType == 216)) {
                    str2 = "2.5KPA";
                }
            } else if (i != 3 || this.mAirSupplierID != 8 || (this.mCarType != 201 && this.mCarType != 202 && this.mCarType != 216)) {
                str2 = "--";
            }
            this.m_ImgTPMSUnit.setText(str2);
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.ImgTmpsFLValue);
        this.m_ImgTmpsFLValue = textView2;
        if (textView2 != null) {
            if (m_stBasicInfo.m_byFLTmpsData == 255 && (this.mAirSupplierID != 8 || (this.mCarType != 201 && this.mCarType != 202 && this.mCarType != 216))) {
                strSize2string4 = "--";
            } else if (this.mAirSupplierID == 8 && (this.mCarType == 201 || this.mCarType == 202 || this.mCarType == 216)) {
                Log.i(str, "OnRefreshCarSetInofo:m_stBasicInfo.m_byFLTmpsData  === " + m_stBasicInfo.m_byFLTmpsData);
                if (m_stBasicInfo.m_byFLTmpsData == 65535) {
                    strSize2string4 = "--";
                } else {
                    strSize2string4 = m_stBasicInfo.m_byFLTmpsData + "";
                }
            } else {
                int i2 = m_stBasicInfo.m_byTPMSUnit;
                if (i2 == 0) {
                    strSize2string4 = size2string(m_stBasicInfo.m_byFLTmpsData, 0.1f);
                } else if (i2 == 1) {
                    strSize2string4 = size2string(m_stBasicInfo.m_byFLTmpsData, 1.0f);
                } else if (i2 != 2) {
                    strSize2string4 = "--";
                } else {
                    strSize2string4 = size2string(m_stBasicInfo.m_byFLTmpsData, 2.5f);
                }
            }
            this.m_ImgTmpsFLValue.setText(strSize2string4);
        }
        TextView textView3 = (TextView) this.mView.findViewById(R.id.ImgTmpsFRValue);
        this.m_ImgTmpsFRValue = textView3;
        if (textView3 != null) {
            if (m_stBasicInfo.m_byFRTmpsData == 255 && (this.mAirSupplierID != 8 || (this.mCarType != 201 && this.mCarType != 202 && this.mCarType != 216))) {
                strSize2string3 = "--";
            } else if (this.mAirSupplierID == 8 && (this.mCarType == 201 || this.mCarType == 202 || this.mCarType == 216)) {
                if (m_stBasicInfo.m_byFRTmpsData == 65535) {
                    strSize2string3 = "--";
                } else {
                    strSize2string3 = m_stBasicInfo.m_byFRTmpsData + "";
                }
            } else {
                int i3 = m_stBasicInfo.m_byTPMSUnit;
                if (i3 == 0) {
                    strSize2string3 = size2string(m_stBasicInfo.m_byFRTmpsData, 0.1f);
                } else if (i3 == 1) {
                    strSize2string3 = size2string(m_stBasicInfo.m_byFRTmpsData, 1.0f);
                } else if (i3 != 2) {
                    strSize2string3 = "--";
                } else {
                    strSize2string3 = size2string(m_stBasicInfo.m_byFRTmpsData, 2.5f);
                }
            }
            this.m_ImgTmpsFRValue.setText(strSize2string3);
        }
        TextView textView4 = (TextView) this.mView.findViewById(R.id.ImgTmpsRLValue);
        this.m_ImgTmpsRLValue = textView4;
        if (textView4 != null) {
            if (m_stBasicInfo.m_byRLTmpsData == 255 && (this.mAirSupplierID != 8 || (this.mCarType != 201 && this.mCarType != 202 && this.mCarType != 216))) {
                strSize2string2 = "--";
            } else if (this.mAirSupplierID == 8 && (this.mCarType == 201 || this.mCarType == 202 || this.mCarType == 216)) {
                if (m_stBasicInfo.m_byRLTmpsData == 65535) {
                    strSize2string2 = "--";
                } else {
                    strSize2string2 = m_stBasicInfo.m_byRLTmpsData + "";
                }
            } else {
                int i4 = m_stBasicInfo.m_byTPMSUnit;
                if (i4 == 0) {
                    strSize2string2 = size2string(m_stBasicInfo.m_byRLTmpsData, 0.1f);
                } else if (i4 == 1) {
                    strSize2string2 = size2string(m_stBasicInfo.m_byRLTmpsData, 1.0f);
                } else if (i4 != 2) {
                    strSize2string2 = "--";
                } else {
                    strSize2string2 = size2string(m_stBasicInfo.m_byRLTmpsData, 2.5f);
                }
            }
            this.m_ImgTmpsRLValue.setText(strSize2string2);
        }
        TextView textView5 = (TextView) this.mView.findViewById(R.id.ImgTmpsRRValue);
        this.m_ImgTmpsRRValue = textView5;
        if (textView5 != null) {
            if (m_stBasicInfo.m_byRRTmpsData == 255 && (this.mAirSupplierID != 8 || (this.mCarType != 201 && this.mCarType != 202 && this.mCarType != 216))) {
                strSize2string = "--";
            } else if (this.mAirSupplierID == 8 && (this.mCarType == 201 || this.mCarType == 202 || this.mCarType == 216)) {
                if (m_stBasicInfo.m_byRRTmpsData == 65535) {
                    strSize2string = "--";
                } else {
                    strSize2string = m_stBasicInfo.m_byRRTmpsData + "";
                }
            } else {
                int i5 = m_stBasicInfo.m_byTPMSUnit;
                if (i5 == 0) {
                    strSize2string = size2string(m_stBasicInfo.m_byRRTmpsData, 0.1f);
                } else if (i5 == 1) {
                    strSize2string = size2string(m_stBasicInfo.m_byRRTmpsData, 1.0f);
                } else if (i5 != 2) {
                    strSize2string = "--";
                } else {
                    strSize2string = size2string(m_stBasicInfo.m_byRRTmpsData, 2.5f);
                }
            }
            this.m_ImgTmpsRRValue.setText(strSize2string);
        }
        TextView textView6 = (TextView) this.mView.findViewById(R.id.ImgTmpsSpareValue);
        this.m_ImgTmpsSpareValue = textView6;
        if (textView6 != null) {
            if (m_stBasicInfo.m_bySpareTmpsData != 255 || (this.mAirSupplierID == 8 && (this.mCarType == 201 || this.mCarType == 202 || this.mCarType == 216))) {
                if (this.mAirSupplierID == 8 && (this.mCarType == 201 || this.mCarType == 202 || this.mCarType == 216)) {
                    if (m_stBasicInfo.m_bySpareTmpsData != 65535) {
                        strSize2string5 = m_stBasicInfo.m_bySpareTmpsData + "";
                    }
                } else {
                    int i6 = m_stBasicInfo.m_byTPMSUnit;
                    if (i6 == 0) {
                        strSize2string5 = size2string(m_stBasicInfo.m_bySpareTmpsData, 0.1f);
                    } else if (i6 == 1) {
                        strSize2string5 = size2string(m_stBasicInfo.m_bySpareTmpsData, 1.0f);
                    } else if (i6 == 2) {
                        strSize2string5 = size2string(m_stBasicInfo.m_bySpareTmpsData, 2.5f);
                    }
                }
            }
            this.m_ImgTmpsSpareValue.setText(strSize2string5);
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
