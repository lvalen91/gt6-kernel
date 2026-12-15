package com.szchoiceway.canbus.RiChan;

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
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTuleTpms extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentTuleTpms";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private TextView mtvLeftFrontInfor = null;
    private TextView mtvLeftRearInfor = null;
    private TextView mtvRightFrontInfor = null;
    private TextView mtvRightRearInfor = null;
    private ImageView mtvLeftFrontLowInfor = null;
    private ImageView mtvLeftRearLowInfor = null;
    private ImageView mtvRightFrontLowInfor = null;
    private ImageView mtvRightRearLowInfor = null;
    private TextView mTvLeftFrontPressure = null;
    private TextView mTvLeftRearPressure = null;
    private TextView mTvRightFrontPressure = null;
    private TextView mTvRightRearPressure = null;
    private ImageView mvwLeftFrontState = null;
    private ImageView mvwRightFrontState = null;
    private ImageView mvwLeftRearState = null;
    private ImageView mvwRightRearState = null;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentTuleTpms.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentTuleTpms.this.GetstBasicInfo();
            FragmentTuleTpms.this.OnRefreshCarSetInofo();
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
        byte[] bArr = {-112, 2, 107, 0};
        if (this.mAirSupplierID == 1 || this.mAirSupplierID == 18 || this.mAirSupplierID == 23) {
            bArr = new byte[]{-112, 2, 112, 0};
        }
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        SendCmdLstToCanbus(bArr);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_tule_tpms, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        this.mtvLeftFrontInfor = (TextView) view.findViewById(R.id.tvLeftFrontInfor);
        this.mtvLeftRearInfor = (TextView) view.findViewById(R.id.tvLeftRearInfor);
        this.mtvRightFrontInfor = (TextView) view.findViewById(R.id.tvRightFrontInfor);
        this.mtvRightRearInfor = (TextView) view.findViewById(R.id.tvRightRearInfor);
        this.mtvLeftFrontLowInfor = (ImageView) view.findViewById(R.id.tvLeftFrontLowInfor);
        this.mtvLeftRearLowInfor = (ImageView) view.findViewById(R.id.tvLeftRearLowInfor);
        this.mtvRightFrontLowInfor = (ImageView) view.findViewById(R.id.tvRightFrontLowInfor);
        this.mtvRightRearLowInfor = (ImageView) view.findViewById(R.id.tvRightRearLowInfor);
        this.mTvLeftFrontPressure = (TextView) view.findViewById(R.id.tvLeftFrontPressure);
        this.mTvLeftRearPressure = (TextView) view.findViewById(R.id.tvLeftRearPressure);
        this.mTvRightFrontPressure = (TextView) view.findViewById(R.id.tvRightFrontPressure);
        this.mTvRightRearPressure = (TextView) view.findViewById(R.id.tvRightRearPressure);
        this.mvwLeftFrontState = (ImageView) view.findViewById(R.id.vwLeftFrontState);
        this.mvwRightFrontState = (ImageView) view.findViewById(R.id.vwRightFrontState);
        this.mvwLeftRearState = (ImageView) view.findViewById(R.id.vwLeftRearState);
        this.mvwRightRearState = (ImageView) view.findViewById(R.id.vwRightRearState);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 1 && this.mCarType == 178) {
            m_stBasicInfo = RichanCan.GetstBasicInfo();
            return;
        }
        if (this.mAirSupplierID == 18 && (this.mCarType == 265 || this.mCarType == 271 || this.mCarType == 276 || this.mCarType == 41)) {
            m_stBasicInfo = TDRichanCan.GetstBasicInfo();
        } else if (this.mAirSupplierID == 23) {
            m_stBasicInfo = XCRichanCan.GetstBasicInfo();
        } else {
            m_stBasicInfo = RichanXBSCan.GetstBasicInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        String str;
        String str2;
        String str3;
        String str4;
        stBasicInfo stbasicinfo = m_stBasicInfo;
        if (stbasicinfo == null) {
            return;
        }
        String str5 = stbasicinfo.pressure_unit == 1 ? "psi" : "KPa";
        if (m_stBasicInfo.iTirePressure[0] == 65535) {
            str = "** " + str5;
        } else {
            str = m_stBasicInfo.iTirePressure[0] + " " + str5;
        }
        TextView textView = this.mTvLeftFrontPressure;
        if (textView != null) {
            textView.setText(str);
        }
        if (m_stBasicInfo.iTirePressure[1] == 65535) {
            str2 = "** " + str5;
        } else {
            str2 = m_stBasicInfo.iTirePressure[1] + " " + str5;
        }
        TextView textView2 = this.mTvRightFrontPressure;
        if (textView2 != null) {
            textView2.setText(str2);
        }
        if (m_stBasicInfo.iTirePressure[2] == 65535) {
            str3 = "** " + str5;
        } else {
            str3 = m_stBasicInfo.iTirePressure[2] + " " + str5;
        }
        TextView textView3 = this.mTvLeftRearPressure;
        if (textView3 != null) {
            textView3.setText(str3);
        }
        if (m_stBasicInfo.iTirePressure[3] == 65535) {
            str4 = "** " + str5;
        } else {
            str4 = m_stBasicInfo.iTirePressure[3] + " " + str5;
        }
        TextView textView4 = this.mTvRightRearPressure;
        if (textView4 != null) {
            textView4.setText(str4);
        }
        if (m_stBasicInfo.byTireStatus[0] == 1) {
            ImageView imageView = this.mtvLeftFrontLowInfor;
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.mx6_taiya);
            }
            ImageView imageView2 = this.mvwLeftFrontState;
            if (imageView2 != null) {
                imageView2.setBackgroundResource(R.drawable.zuoqian_tire_d);
            }
            TextView textView5 = this.mtvLeftFrontInfor;
            if (textView5 != null) {
                textView5.setText(R.string.lbl_pressure_lo);
            }
        } else if (m_stBasicInfo.byTireStatus[0] == 2) {
            ImageView imageView3 = this.mtvLeftFrontLowInfor;
            if (imageView3 != null) {
                imageView3.setBackgroundResource(R.drawable.mx6_louqi);
            }
            ImageView imageView4 = this.mvwLeftFrontState;
            if (imageView4 != null) {
                imageView4.setBackgroundResource(R.drawable.zuoqian_tire_d);
            }
            TextView textView6 = this.mtvLeftFrontInfor;
            if (textView6 != null) {
                textView6.setText(R.string.lbl_gas_leak);
            }
        } else if (m_stBasicInfo.byTireStatus[0] == 3) {
            ImageView imageView5 = this.mtvLeftFrontLowInfor;
            if (imageView5 != null) {
                imageView5.setBackgroundResource(R.drawable.mx6_taiya);
            }
            ImageView imageView6 = this.mvwLeftFrontState;
            if (imageView6 != null) {
                imageView6.setBackgroundResource(R.drawable.zuoqian_tire_d);
            }
            TextView textView7 = this.mtvLeftFrontInfor;
            if (textView7 != null) {
                textView7.setText(R.string.lbl_pressure_hi);
            }
        } else {
            ImageView imageView7 = this.mtvLeftFrontLowInfor;
            if (imageView7 != null) {
                imageView7.setBackground(null);
            }
            ImageView imageView8 = this.mvwLeftFrontState;
            if (imageView8 != null) {
                imageView8.setBackgroundResource(R.drawable.zuoqian_tire_n);
            }
            TextView textView8 = this.mtvLeftFrontInfor;
            if (textView8 != null) {
                textView8.setText("");
            }
        }
        if (m_stBasicInfo.byTireStatus[1] == 1) {
            ImageView imageView9 = this.mtvRightFrontLowInfor;
            if (imageView9 != null) {
                imageView9.setBackgroundResource(R.drawable.mx6_taiya);
            }
            ImageView imageView10 = this.mvwRightFrontState;
            if (imageView10 != null) {
                imageView10.setBackgroundResource(R.drawable.youqian_tire_d);
            }
            TextView textView9 = this.mtvRightFrontInfor;
            if (textView9 != null) {
                textView9.setText(R.string.lbl_pressure_lo);
            }
        } else if (m_stBasicInfo.byTireStatus[1] == 2) {
            ImageView imageView11 = this.mtvRightFrontLowInfor;
            if (imageView11 != null) {
                imageView11.setBackgroundResource(R.drawable.mx6_louqi);
            }
            ImageView imageView12 = this.mvwRightFrontState;
            if (imageView12 != null) {
                imageView12.setBackgroundResource(R.drawable.youqian_tire_d);
            }
            TextView textView10 = this.mtvRightFrontInfor;
            if (textView10 != null) {
                textView10.setText(R.string.lbl_gas_leak);
            }
        } else if (m_stBasicInfo.byTireStatus[1] == 3) {
            ImageView imageView13 = this.mtvRightFrontLowInfor;
            if (imageView13 != null) {
                imageView13.setBackgroundResource(R.drawable.mx6_taiya);
            }
            ImageView imageView14 = this.mvwRightFrontState;
            if (imageView14 != null) {
                imageView14.setBackgroundResource(R.drawable.youqian_tire_d);
            }
            TextView textView11 = this.mtvRightFrontInfor;
            if (textView11 != null) {
                textView11.setText(R.string.lbl_pressure_hi);
            }
        } else {
            ImageView imageView15 = this.mtvRightFrontLowInfor;
            if (imageView15 != null) {
                imageView15.setBackground(null);
            }
            ImageView imageView16 = this.mvwRightFrontState;
            if (imageView16 != null) {
                imageView16.setBackgroundResource(R.drawable.youqian_tire_n);
            }
            TextView textView12 = this.mtvRightFrontInfor;
            if (textView12 != null) {
                textView12.setText("");
            }
        }
        if (m_stBasicInfo.byTireStatus[2] == 1) {
            ImageView imageView17 = this.mtvLeftRearLowInfor;
            if (imageView17 != null) {
                imageView17.setBackgroundResource(R.drawable.mx6_taiya);
            }
            ImageView imageView18 = this.mvwLeftRearState;
            if (imageView18 != null) {
                imageView18.setBackgroundResource(R.drawable.zuohou_tire_d);
            }
            TextView textView13 = this.mtvLeftRearInfor;
            if (textView13 != null) {
                textView13.setText(R.string.lbl_pressure_lo);
            }
        } else if (m_stBasicInfo.byTireStatus[2] == 2) {
            ImageView imageView19 = this.mtvLeftRearLowInfor;
            if (imageView19 != null) {
                imageView19.setBackgroundResource(R.drawable.mx6_louqi);
            }
            ImageView imageView20 = this.mvwLeftRearState;
            if (imageView20 != null) {
                imageView20.setBackgroundResource(R.drawable.zuohou_tire_d);
            }
            TextView textView14 = this.mtvLeftRearInfor;
            if (textView14 != null) {
                textView14.setText(R.string.lbl_gas_leak);
            }
        } else if (m_stBasicInfo.byTireStatus[2] == 3) {
            ImageView imageView21 = this.mtvLeftRearLowInfor;
            if (imageView21 != null) {
                imageView21.setBackgroundResource(R.drawable.mx6_taiya);
            }
            ImageView imageView22 = this.mvwLeftRearState;
            if (imageView22 != null) {
                imageView22.setBackgroundResource(R.drawable.zuohou_tire_d);
            }
            TextView textView15 = this.mtvLeftRearInfor;
            if (textView15 != null) {
                textView15.setText(R.string.lbl_pressure_hi);
            }
        } else {
            ImageView imageView23 = this.mtvLeftRearLowInfor;
            if (imageView23 != null) {
                imageView23.setBackground(null);
            }
            ImageView imageView24 = this.mvwLeftRearState;
            if (imageView24 != null) {
                imageView24.setBackgroundResource(R.drawable.zuohou_tire_n);
            }
            TextView textView16 = this.mtvLeftRearInfor;
            if (textView16 != null) {
                textView16.setText("");
            }
        }
        if (m_stBasicInfo.byTireStatus[3] == 1) {
            ImageView imageView25 = this.mtvRightRearLowInfor;
            if (imageView25 != null) {
                imageView25.setBackgroundResource(R.drawable.mx6_taiya);
            }
            ImageView imageView26 = this.mvwRightRearState;
            if (imageView26 != null) {
                imageView26.setBackgroundResource(R.drawable.youhou_tire_d);
            }
            TextView textView17 = this.mtvRightRearInfor;
            if (textView17 != null) {
                textView17.setText(R.string.lbl_pressure_lo);
                return;
            }
            return;
        }
        if (m_stBasicInfo.byTireStatus[3] == 2) {
            ImageView imageView27 = this.mtvRightRearLowInfor;
            if (imageView27 != null) {
                imageView27.setBackgroundResource(R.drawable.mx6_louqi);
            }
            ImageView imageView28 = this.mvwRightRearState;
            if (imageView28 != null) {
                imageView28.setBackgroundResource(R.drawable.youhou_tire_d);
            }
            TextView textView18 = this.mtvRightRearInfor;
            if (textView18 != null) {
                textView18.setText(R.string.lbl_gas_leak);
                return;
            }
            return;
        }
        if (m_stBasicInfo.byTireStatus[3] == 3) {
            ImageView imageView29 = this.mtvRightRearLowInfor;
            if (imageView29 != null) {
                imageView29.setBackgroundResource(R.drawable.mx6_taiya);
            }
            ImageView imageView30 = this.mvwRightRearState;
            if (imageView30 != null) {
                imageView30.setBackgroundResource(R.drawable.youhou_tire_d);
            }
            TextView textView19 = this.mtvRightRearInfor;
            if (textView19 != null) {
                textView19.setText(R.string.lbl_pressure_hi);
                return;
            }
            return;
        }
        ImageView imageView31 = this.mtvRightRearLowInfor;
        if (imageView31 != null) {
            imageView31.setBackground(null);
        }
        ImageView imageView32 = this.mvwRightRearState;
        if (imageView32 != null) {
            imageView32.setBackgroundResource(R.drawable.youhou_tire_n);
        }
        TextView textView20 = this.mtvRightRearInfor;
        if (textView20 != null) {
            textView20.setText("");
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
