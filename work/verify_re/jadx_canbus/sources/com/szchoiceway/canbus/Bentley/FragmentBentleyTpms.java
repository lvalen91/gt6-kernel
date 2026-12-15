package com.szchoiceway.canbus.Bentley;

import android.content.Intent;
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
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentBentleyTpms extends FragmentCanBase implements View.OnClickListener {
    private static final int REQUEST_CODE_SPEED = 0;
    private static final int REQUEST_CODE_TIRE_CALIB = 2;
    private static final int REQUEST_CODE_TIRE_MODEL = 3;
    private static final int REQUEST_CODE_TPMS = 1;
    public static final String TAG = "FragmentBentleyTpms";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private TextView mtvLeftFrontInfor = null;
    private TextView mtvLeftRearInfor = null;
    private TextView mtvRightFrontInfor = null;
    private TextView mtvRightRearInfor = null;
    private TextView mTvLeftFrontPressure = null;
    private TextView mTvLeftRearPressure = null;
    private TextView mTvRightFrontPressure = null;
    private TextView mTvRightRearPressure = null;
    private ImageView mvwLeftFrontState = null;
    private ImageView mvwRightFrontState = null;
    private ImageView mvwLeftRearState = null;
    private ImageView mvwRightRearState = null;
    private int mAirSupplierID = 0;
    private int mCustomerType = 0;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyTpms.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentBentleyTpms.this.GetstBasicInfo();
            FragmentBentleyTpms.this.OnRefreshCarSetInofo();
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
        SendCmdLstToCanbus(new byte[]{-112, 1, 84});
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_bentley_tpms, (ViewGroup) null, false);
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
        this.mTvLeftFrontPressure = (TextView) view.findViewById(R.id.tvLeftFrontPressure);
        this.mTvLeftRearPressure = (TextView) view.findViewById(R.id.tvLeftRearPressure);
        this.mTvRightFrontPressure = (TextView) view.findViewById(R.id.tvRightFrontPressure);
        this.mTvRightRearPressure = (TextView) view.findViewById(R.id.tvRightRearPressure);
        this.mvwLeftFrontState = (ImageView) view.findViewById(R.id.vwLeftFrontState);
        this.mvwRightFrontState = (ImageView) view.findViewById(R.id.vwRightFrontState);
        this.mvwLeftRearState = (ImageView) view.findViewById(R.id.vwLeftRearState);
        this.mvwRightRearState = (ImageView) view.findViewById(R.id.vwRightRearState);
        int[] iArr = {R.id.btnSpeed, R.id.btnTpms, R.id.btnTireCalibration, R.id.btnTireModel};
        for (int i = 0; i < 4; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btnSpeed) {
            showSpeedPage();
        }
        switch (id) {
            case R.id.btnTireCalibration /* -1609954404 */:
                showTireCalibPage();
                break;
            case R.id.btnTireModel /* -1609954403 */:
                showTireModelPage();
                break;
            case R.id.btnTpms /* -1609954402 */:
                showTpmsPage();
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = BentleyXBSCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        String string;
        String str;
        if (m_stBasicInfo == null || getContext() == null || getActivity() == null) {
            return;
        }
        int i = m_stBasicInfo.bTireModel;
        if (i == 1) {
            string = getString(R.string.lbl_20_inch_tires);
        } else if (i == 2) {
            string = getString(R.string.lbl_21_inch_tires);
        } else if (i == 3) {
            string = getString(R.string.lbl_winter_tires);
        } else if (i == 4) {
            string = getString(R.string.lbl_21_winter_tires);
        } else {
            string = getString(R.string.lbl_19_inch_tires);
        }
        WgtSetText(R.id.tvTireModel, string);
        if (m_stBasicInfo.bTireUnit == 1) {
            str = " kpa";
        } else {
            str = m_stBasicInfo.bTireUnit == 2 ? " bar" : " psi";
        }
        WgtSetText(R.id.tvFrontTirepres, m_stBasicInfo.iTirePressure[0] == 65535 ? "--" : String.format(Locale.CHINA, "%.1f" + str, Double.valueOf(((double) m_stBasicInfo.iTirePressure[0]) * 0.1d)));
        WgtSetText(R.id.tvRearTirepres, m_stBasicInfo.iTirePressure[1] == 65535 ? "--" : String.format(Locale.CHINA, "%.1f" + str, Double.valueOf(((double) m_stBasicInfo.iTirePressure[1]) * 0.1d)));
        String str2 = m_stBasicInfo.iTirePressure[2] == 65535 ? "--" : String.format(Locale.CHINA, "%.1f" + str, Double.valueOf(((double) m_stBasicInfo.iTirePressure[2]) * 0.1d));
        TextView textView = this.mTvLeftFrontPressure;
        if (textView != null) {
            textView.setText(str2);
        }
        String str3 = m_stBasicInfo.iTirePressure[3] == 65535 ? "--" : String.format(Locale.CHINA, "%.1f" + str, Double.valueOf(((double) m_stBasicInfo.iTirePressure[3]) * 0.1d));
        TextView textView2 = this.mTvRightFrontPressure;
        if (textView2 != null) {
            textView2.setText(str3);
        }
        String str4 = m_stBasicInfo.iTirePressure[4] == 65535 ? "--" : String.format(Locale.CHINA, "%.1f" + str, Double.valueOf(((double) m_stBasicInfo.iTirePressure[4]) * 0.1d));
        TextView textView3 = this.mTvLeftRearPressure;
        if (textView3 != null) {
            textView3.setText(str4);
        }
        String str5 = m_stBasicInfo.iTirePressure[5] != 65535 ? String.format(Locale.CHINA, "%.1f" + str, Double.valueOf(((double) m_stBasicInfo.iTirePressure[5]) * 0.1d)) : "--";
        TextView textView4 = this.mTvRightRearPressure;
        if (textView4 != null) {
            textView4.setText(str5);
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

    private void showSpeedPage() {
        Intent intent = new Intent(getContext(), (Class<?>) BentleySpeedDialog.class);
        intent.putExtra(BentleySpeedDialog.EXTRA_SPEED_SELECTION, m_stBasicInfo.iTireSpeed);
        startActivityForResult(intent, 0);
    }

    private void showTpmsPage() {
        Intent intent = new Intent(getContext(), (Class<?>) BentleyTpmsDialog.class);
        intent.putExtra(BentleyTpmsDialog.EXTRA_TPMS_SELECTION, m_stBasicInfo.bTireMonitoring ? 1 : 0);
        startActivityForResult(intent, 1);
    }

    private void showTireCalibPage() {
        Intent intent = new Intent(getContext(), (Class<?>) BentleyTireCalibDialog.class);
        intent.putExtra(BentleyTireCalibDialog.EXTRA_TIRE_CALIB_SELECTION, m_stBasicInfo.bTireCalibration ? 1 : 0);
        startActivityForResult(intent, 2);
    }

    private void showTireModelPage() {
        Intent intent = new Intent(getContext(), (Class<?>) BentleyTireModelDialog.class);
        intent.putExtra(BentleyTireModelDialog.EXTRA_TIRE_MODEL_SELECTION, m_stBasicInfo.bTireModel);
        startActivityForResult(intent, 3);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 0) {
            if (resultCode == -1) {
                sendCarCmd(98, data.getIntExtra(BentleySpeedDialog.EXTRA_SPEED_SELECTION, 0));
            }
        } else if (requestCode == 1) {
            if (resultCode == -1) {
                sendCarCmd(99, data.getIntExtra(BentleyTpmsDialog.EXTRA_TPMS_SELECTION, 0));
            }
        } else if (requestCode == 2) {
            if (resultCode == -1) {
                sendCarCmd(100, data.getIntExtra(BentleyTireCalibDialog.EXTRA_TIRE_CALIB_SELECTION, 0));
            }
        } else if (requestCode == 3 && resultCode == -1) {
            sendCarCmd(101, data.getIntExtra(BentleyTireModelDialog.EXTRA_TIRE_MODEL_SELECTION, 0));
        }
    }

    private void sendCarCmd(int cmd, int data) {
        SendCmdLstToCanbus(new byte[]{-58, 2, (byte) cmd, (byte) data});
    }
}
