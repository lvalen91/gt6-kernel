package com.szchoiceway.canbus.DaZhong;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentGolf7Main extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentGolf7Main";
    public static stGolf7DrivingDataInfo m_stDrivingDataInfo = new stGolf7DrivingDataInfo();
    private static boolean bGolf7Enable = false;
    private static int HEAD_CHAR0 = 90;
    private static int HEAD_CHAR1 = EventUtils.CARTYPE_LKSS_ES240;
    private View mView = null;
    private boolean mInitVar = false;
    private boolean mCarStatusShow = false;
    private int m_iCount = 0;
    private boolean mLandscapeScreen = true;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private TextView mTvReport = null;
    private ImageButton mBtnZiDongqiting = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.FragmentGolf7Main.4
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentGolf7Main.this.GetCarDrivingDataInfo();
            FragmentGolf7Main.this.OnRefreshDrivingDataInofo();
            FragmentGolf7Main.this.OnRefreshConvconInofo();
            if (FragmentGolf7Main.this.mAirSupplierID == 14) {
                FragmentGolf7Main.this.OnRefreshCarStatusInfo();
            }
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
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mAirSupplierID == 9) {
            bGolf7Enable = true;
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.FragmentGolf7Main.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentGolf7Main.TAG, "Thread run");
                    if (FragmentGolf7Main.bGolf7Enable) {
                        FragmentGolf7Main.this.sendVWCanData(new byte[]{10, 1, 19});
                        FragmentGolf7Main.this.sendVWCanData(new byte[]{10, 1, 20});
                        FragmentGolf7Main.this.sendVWCanData(new byte[]{10, 1, 21});
                        FragmentGolf7Main.this.sendVWCanData(new byte[]{10, 1, 22});
                    } else {
                        byte[] bArr = {-112, 2, 80, 16};
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 32;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 33;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 34;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 48;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 49;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 50;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 64;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 65;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 66;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 80;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 81;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 82;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 96;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 97;
                        FragmentGolf7Main.this.SendCmdLstToCanbus(bArr);
                        FragmentGolf7Main.this.SendCmdLstToCanbus(new byte[]{-112, 2, 96, 16});
                    }
                    FragmentGolf7Main.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
            return;
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void sendVWCanData(byte[] bydata) {
        int length = bydata.length + 4;
        byte[] bArr = new byte[length];
        bArr[0] = (byte) HEAD_CHAR0;
        bArr[1] = (byte) HEAD_CHAR1;
        bArr[2] = (byte) (bydata.length - 1);
        byte b = bArr[2];
        for (int i = 0; i < bydata.length; i++) {
            bArr[i + 3] = bydata[i];
            b = (byte) (b + bydata[i]);
        }
        bArr[length - 1] = (byte) ((b & 255) - 1);
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 25) {
                byte[] bArr2 = new byte[length + 2];
                bArr2[0] = 13;
                bArr2[1] = 8;
                for (int i2 = 0; i2 < length; i2++) {
                    bArr2[i2 + 2] = bArr[i2];
                }
                this.mApp.getEvtService().sendCanbusData(bArr2);
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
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
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 25) {
                byte[] bArr2 = new byte[length + 2];
                bArr2[0] = 13;
                bArr2[1] = 8;
                for (int i4 = 0; i4 < length; i4++) {
                    bArr2[i4 + 2] = bArr[i4];
                }
                this.mApp.getEvtService().sendCanbusData(bArr2);
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_golf7_main_bnr, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (this.mView == null) {
            return;
        }
        int[] iArr = {R.id.DrivingData, R.id.Convconsumers, R.id.BtnCarStatus, R.id.BtnSetting, R.id.BtnGolf7Prev, R.id.BtnGolf7Next, R.id.BtnStatGolf7Prev, R.id.ImgExitBox, R.id.BtnStatGolf7Next, R.id.BtnZiDongqiting, R.id.BtnSet, R.id.BtnShitu};
        for (int i = 0; i < 12; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        WgtRelShow(R.id.ImgDrivingData, true);
        WgtRelShow(R.id.ImgConvConsumers, false);
        WgtRelShow(R.id.ImgCarStatus, false);
        WgtRelShow(R.id.CarStatus, true);
        WgtRelShow(R.id.CarTmpsStatus, false);
        WgtRelShow(R.id.lytBoxPage, false);
        OnRresDrivingDataUI(this.m_iCount);
        if (bGolf7Enable) {
            WgtRelShow(R.id.TvFull, false);
            WgtRelShow(R.id.TvConsumption, false);
        }
        if (this.mAirSupplierID == 14) {
            this.mBtnZiDongqiting = (ImageButton) this.mView.findViewById(R.id.BtnZiDongqiting);
            View viewFindViewById2 = this.mView.findViewById(R.id.BtnStatGolf7Prev);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            View viewFindViewById3 = this.mView.findViewById(R.id.BtnStatGolf7Next);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnCarStatus /* -1609957355 */:
                WgtRelShow(R.id.ImgDrivingData, false);
                WgtRelShow(R.id.ImgConvConsumers, false);
                WgtRelShow(R.id.ImgCarStatus, true);
                WgtRelShow(R.id.lytBoxPage, false);
                break;
            case R.id.BtnGolf7Next /* -1609957328 */:
                int i = this.m_iCount + 1;
                this.m_iCount = i;
                if (i > 2) {
                    this.m_iCount = 0;
                }
                OnRresDrivingDataUI(this.m_iCount);
                break;
            case R.id.BtnGolf7Prev /* -1609957327 */:
                int i2 = this.m_iCount - 1;
                this.m_iCount = i2;
                if (i2 < 0) {
                    this.m_iCount = 2;
                }
                OnRresDrivingDataUI(this.m_iCount);
                break;
            case R.id.BtnSet /* -1609956362 */:
                AlertDialog.Builder builder = new AlertDialog.Builder(getActivity(), (getActivity().getResources().getConfiguration().uiMode & 48) == 32 ? 2 : 3);
                builder.setMessage(getString(R.string.lbl_car_rest_tmpstext));
                builder.setPositiveButton(R.string.lb_yes, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.FragmentGolf7Main.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        if (FragmentGolf7Main.bGolf7Enable) {
                            FragmentGolf7Main.this.sendVWCanData(new byte[]{75, 1, 1});
                        } else {
                            FragmentGolf7Main.this.SendCmdLstToCanbus(new byte[]{-58, 2, 34, 1});
                        }
                    }
                });
                builder.setNegativeButton(R.string.lb_no, (DialogInterface.OnClickListener) null);
                setSysWndInTopState(builder.show(), 100);
                break;
            case R.id.BtnShitu /* -1609956360 */:
                WgtRelShow(R.id.lytBoxPage, true);
                final View viewFindViewById = this.mView.findViewById(R.id.Convconsumers);
                this.mhandler.postDelayed(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.FragmentGolf7Main.2
                    @Override // java.lang.Runnable
                    public void run() {
                        viewFindViewById.setSelected(true);
                    }
                }, 10L);
                break;
            case R.id.BtnStatGolf7Next /* -1609956357 */:
                OnRreshCarStatusUI();
                break;
            case R.id.BtnStatGolf7Prev /* -1609956356 */:
                OnRreshCarStatusUI();
                break;
            case R.id.Convconsumers /* -1609956287 */:
                WgtRelShow(R.id.ImgDrivingData, false);
                WgtRelShow(R.id.ImgConvConsumers, true);
                WgtRelShow(R.id.ImgCarStatus, false);
                WgtRelShow(R.id.lytBoxPage, false);
                break;
            case R.id.DrivingData /* -1609956281 */:
                WgtRelShow(R.id.ImgDrivingData, true);
                WgtRelShow(R.id.ImgConvConsumers, false);
                WgtRelShow(R.id.ImgCarStatus, false);
                WgtRelShow(R.id.lytBoxPage, false);
                break;
            case R.id.ImgExitBox /* -1609956190 */:
                WgtRelShow(R.id.lytBoxPage, false);
                break;
        }
    }

    public void setSysWndInTopState(Dialog v, int... extraParams) {
        Window window = v.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setGravity(17);
        window.setAttributes(attributes);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void GetCarDrivingDataInfo() {
        m_stDrivingDataInfo = Golf7CanService.GetstGolf7DrivingDataInfo();
    }

    /* JADX WARN: Code duplicated, block: B:111:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:117:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:123:0x040b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0432  */
    /* JADX WARN: Code duplicated, block: B:131:0x044d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0632  */
    /* JADX WARN: Code duplicated, block: B:52:0x019b A[PHI: r17 r18
      0x019b: PHI (r17v4 java.lang.String) = (r17v0 java.lang.String), (r17v8 java.lang.String) binds: [B:51:0x0199, B:27:0x00f3] A[DONT_GENERATE, DONT_INLINE]
      0x019b: PHI (r18v4 java.lang.String) = (r18v0 java.lang.String), (r18v7 java.lang.String) binds: [B:51:0x0199, B:27:0x00f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x01c1 A[PHI: r17 r18
      0x01c1: PHI (r17v3 java.lang.String) = (r17v0 java.lang.String), (r17v8 java.lang.String) binds: [B:57:0x01bf, B:33:0x011c] A[DONT_GENERATE, DONT_INLINE]
      0x01c1: PHI (r18v3 java.lang.String) = (r18v0 java.lang.String), (r18v7 java.lang.String) binds: [B:57:0x01bf, B:33:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x01e8 A[PHI: r17 r18
      0x01e8: PHI (r17v2 java.lang.String) = (r17v0 java.lang.String), (r17v8 java.lang.String) binds: [B:63:0x01e6, B:39:0x0145] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r18v2 java.lang.String) = (r18v0 java.lang.String), (r18v7 java.lang.String) binds: [B:63:0x01e6, B:39:0x0145] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0203 A[PHI: r17 r18
      0x0203: PHI (r17v1 java.lang.String) = (r17v0 java.lang.String), (r17v8 java.lang.String) binds: [B:61:0x01df, B:37:0x013e] A[DONT_GENERATE, DONT_INLINE]
      0x0203: PHI (r18v1 java.lang.String) = (r18v0 java.lang.String), (r18v7 java.lang.String) binds: [B:61:0x01df, B:37:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    public void OnRefreshDrivingDataInofo() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        if (stGolf7DrivingDataInfo.byRangeUnit == 1) {
            str = stGolf7DrivingDataInfo.iRangeValue + " mi";
        } else {
            str = stGolf7DrivingDataInfo.iRangeValue + " km";
        }
        WgtSetText(R.id.TvRange, str);
        if (bGolf7Enable) {
            if (stGolf7DrivingDataInfo.byDistance_Since_startUnit == 1) {
                str2 = (((double) stGolf7DrivingDataInfo.iDistance_Since_startValue) / 10.0d) + " mi";
            } else {
                str2 = (((double) stGolf7DrivingDataInfo.iDistance_Since_startValue) / 10.0d) + " km";
            }
        } else if (stGolf7DrivingDataInfo.byDistance_Since_startUnit == 1) {
            str2 = stGolf7DrivingDataInfo.iDistance_Since_startValue + " mi";
        } else {
            str2 = stGolf7DrivingDataInfo.iDistance_Since_startValue + " km";
        }
        WgtSetText(R.id.TvSince_startValue, str2);
        if (bGolf7Enable) {
            if (stGolf7DrivingDataInfo.byavg_consumption_Since_startUnit == 0) {
                if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                    str3 = "Av. ---- mpg(US)";
                    str4 = "Av. ---- mpg(UK)";
                } else {
                    str3 = "Av. ---- mpg(US)";
                    str4 = "Av. ---- mpg(UK)";
                    str5 = "Av. " + (((double) stGolf7DrivingDataInfo.iavg_consumption_Since_startValue) / 10.0d) + " L/100km";
                }
            } else {
                str3 = "Av. ---- mpg(US)";
                str4 = "Av. ---- mpg(UK)";
                if (stGolf7DrivingDataInfo.byavg_consumption_Since_startUnit == 1) {
                    if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                        str5 = "Av. ---- km/L";
                    } else {
                        str5 = "Av. " + (((double) stGolf7DrivingDataInfo.iavg_consumption_Since_startValue) / 10.0d) + " km/L";
                    }
                } else if (stGolf7DrivingDataInfo.byavg_consumption_Since_startUnit == 2) {
                    if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                        str5 = str4;
                    } else {
                        str5 = "Av. " + (((double) stGolf7DrivingDataInfo.iavg_consumption_Since_startValue) / 10.0d) + " mpg(UK)";
                    }
                } else if (stGolf7DrivingDataInfo.byavg_consumption_Since_startUnit != 3) {
                    str5 = "";
                } else if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                    str5 = str3;
                } else {
                    str5 = "Av. " + (((double) stGolf7DrivingDataInfo.iavg_consumption_Since_startValue) / 10.0d) + " mpg(US)";
                }
            }
        } else {
            str3 = "Av. ---- mpg(US)";
            str4 = "Av. ---- mpg(UK)";
            if (stGolf7DrivingDataInfo.byavg_consumption_Since_startUnit == 0) {
                str5 = stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535 ? "Av. ---- L/100km" : "Av. " + stGolf7DrivingDataInfo.iavg_consumption_Since_startValue + " L/100km";
            } else if (stGolf7DrivingDataInfo.byavg_consumption_Since_startUnit == 1) {
                if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                    str5 = "Av. ---- km/L";
                } else {
                    str5 = "Av. " + stGolf7DrivingDataInfo.iavg_consumption_Since_startValue + " km/L";
                }
            } else if (stGolf7DrivingDataInfo.byavg_consumption_Since_startUnit == 2) {
                if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                    str5 = str4;
                } else {
                    str5 = "Av. " + stGolf7DrivingDataInfo.iavg_consumption_Since_startValue + " mpg(UK)";
                }
            } else if (stGolf7DrivingDataInfo.byavg_consumption_Since_startUnit != 3) {
                str5 = "";
            } else if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                str5 = str3;
            } else {
                str5 = "Av. " + stGolf7DrivingDataInfo.iavg_consumption_Since_startValue + " mpg(US)";
            }
        }
        WgtSetText(R.id.TvconsumptionSince_startValue, str5);
        if (stGolf7DrivingDataInfo.byavg_speed_Since_startUnit == 1) {
            str6 = "Av. " + stGolf7DrivingDataInfo.iavg_speed_Since_startValue + " mph";
        } else {
            str6 = "Av. " + stGolf7DrivingDataInfo.iavg_speed_Since_startValue + " km/h";
        }
        WgtSetText(R.id.Tvspeed_Since_startValue, str6);
        String str14 = str5;
        WgtSetText(R.id.TvTimeSince_startValue, String.format("%02d:%02d", Integer.valueOf(stGolf7DrivingDataInfo.iavg_Travellingtime_Since_startValue / 60), Integer.valueOf(stGolf7DrivingDataInfo.iavg_Travellingtime_Since_startValue - ((stGolf7DrivingDataInfo.iavg_Travellingtime_Since_startValue / 60) * 60))) + " h");
        if (bGolf7Enable) {
            if (stGolf7DrivingDataInfo.byDistance_Since_refuelingUnit == 1) {
                str7 = "Av. ---- L/100km";
                str8 = (((double) stGolf7DrivingDataInfo.iDistance_Since_refuelingValue) / 10.0d) + " mi";
            } else {
                str7 = "Av. ---- L/100km";
                str8 = (((double) stGolf7DrivingDataInfo.iDistance_Since_refuelingValue) / 10.0d) + " km";
            }
        } else {
            str7 = "Av. ---- L/100km";
            if (stGolf7DrivingDataInfo.byDistance_Since_refuelingUnit == 1) {
                str8 = stGolf7DrivingDataInfo.iDistance_Since_refuelingValue + " mi";
            } else {
                str8 = stGolf7DrivingDataInfo.iDistance_Since_refuelingValue + " km";
            }
        }
        WgtSetText(R.id.TvSince_refuelingValue, str8);
        if (bGolf7Enable) {
            if (stGolf7DrivingDataInfo.byAvg_consumption_Since_refuelingUnit == 0) {
                if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                    str9 = str7;
                } else {
                    str9 = "Av. " + (((double) stGolf7DrivingDataInfo.iAvg_consumption_Since_refuelingValue) / 10.0d) + " L/100km";
                }
            } else if (stGolf7DrivingDataInfo.byAvg_consumption_Since_refuelingUnit == 1) {
                if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                    str9 = "Av. ---- km/L";
                } else {
                    str9 = "Av. " + (((double) stGolf7DrivingDataInfo.iAvg_consumption_Since_refuelingValue) / 10.0d) + " km/L";
                }
            } else if (stGolf7DrivingDataInfo.byAvg_consumption_Since_refuelingUnit == 2) {
                if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                    str9 = str4;
                } else {
                    str9 = "Av. " + (((double) stGolf7DrivingDataInfo.iAvg_consumption_Since_refuelingValue) / 10.0d) + " mpg(UK)";
                }
            } else if (stGolf7DrivingDataInfo.byAvg_consumption_Since_refuelingUnit != 3) {
                str9 = str14;
            } else if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                str9 = str3;
            } else {
                str9 = "Av. " + (((double) stGolf7DrivingDataInfo.iAvg_consumption_Since_refuelingValue) / 10.0d) + " mpg(US)";
            }
        } else if (stGolf7DrivingDataInfo.byAvg_consumption_Since_refuelingUnit == 0) {
            if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 16777215) {
                str9 = str7;
            } else {
                str9 = "Av. " + stGolf7DrivingDataInfo.iAvg_consumption_Since_refuelingValue + " L/100km";
            }
        } else if (stGolf7DrivingDataInfo.byAvg_consumption_Since_refuelingUnit == 1) {
            if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                str9 = "Av. ---- km/L";
            } else {
                str9 = "Av. " + stGolf7DrivingDataInfo.iAvg_consumption_Since_refuelingValue + " km/L";
            }
        } else if (stGolf7DrivingDataInfo.byAvg_consumption_Since_refuelingUnit == 2) {
            if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
                str9 = str4;
            } else {
                str9 = "Av. " + stGolf7DrivingDataInfo.iAvg_consumption_Since_refuelingValue + " mpg(UK)";
            }
        } else if (stGolf7DrivingDataInfo.byAvg_consumption_Since_refuelingUnit != 3) {
            str9 = str14;
        } else if (stGolf7DrivingDataInfo.iavg_consumption_Since_startValue == 65535) {
            str9 = str3;
        } else {
            str9 = "Av. " + stGolf7DrivingDataInfo.iAvg_consumption_Since_refuelingValue + " mpg(US)";
        }
        WgtSetText(R.id.TvconsumptionSince_refuelingValue, str9);
        if (stGolf7DrivingDataInfo.byAvg_speed_Since_refuelingUnit == 1) {
            str10 = "Av. " + stGolf7DrivingDataInfo.iAvg_speed_Since_refuelingValue + " mph";
        } else {
            str10 = "Av. " + stGolf7DrivingDataInfo.iAvg_speed_Since_refuelingValue + " km/h";
        }
        WgtSetText(R.id.Tvspeed_Since_refuelingValue, str10);
        WgtSetText(R.id.TvTimeSince_refuelingValue, String.format("%02d:%02d", Integer.valueOf(stGolf7DrivingDataInfo.iAvg_Travellingtime_Since_refuelingValue / 60), Integer.valueOf(stGolf7DrivingDataInfo.iAvg_Travellingtime_Since_refuelingValue - ((stGolf7DrivingDataInfo.iAvg_Travellingtime_Since_refuelingValue / 60) * 60))) + " h");
        if (bGolf7Enable) {
            if (stGolf7DrivingDataInfo.byDistance_Long_termUnit == 1) {
                str11 = (((double) stGolf7DrivingDataInfo.iDistance_Long_termValue) / 10.0d) + " mi";
            } else {
                str11 = (((double) stGolf7DrivingDataInfo.iDistance_Long_termValue) / 10.0d) + " km";
            }
        } else if (stGolf7DrivingDataInfo.byDistance_Long_termUnit == 1) {
            str11 = stGolf7DrivingDataInfo.iDistance_Long_termValue + " mi";
        } else {
            str11 = stGolf7DrivingDataInfo.iDistance_Long_termValue + " km";
        }
        WgtSetText(R.id.TvSince_Long_termValue, str11);
        if (bGolf7Enable) {
            if (stGolf7DrivingDataInfo.byAvg_consumption_Long_termUnit == 0) {
                str12 = "Av. " + (((double) stGolf7DrivingDataInfo.iAvg_consumption_Long_termValue) / 10.0d) + " L/100km";
            } else if (stGolf7DrivingDataInfo.byAvg_consumption_Long_termUnit == 1) {
                str12 = "Av. " + (((double) stGolf7DrivingDataInfo.iAvg_consumption_Long_termValue) / 10.0d) + " km/L";
            } else if (stGolf7DrivingDataInfo.byAvg_consumption_Long_termUnit == 2) {
                str12 = "Av. " + (((double) stGolf7DrivingDataInfo.iAvg_consumption_Long_termValue) / 10.0d) + " mpg(UK)";
            } else if (stGolf7DrivingDataInfo.byAvg_consumption_Long_termUnit == 3) {
                str12 = "Av. " + (((double) stGolf7DrivingDataInfo.iAvg_consumption_Long_termValue) / 10.0d) + " mpg(US)";
            } else {
                str12 = "";
            }
        } else if (stGolf7DrivingDataInfo.byAvg_consumption_Long_termUnit == 0) {
            str12 = "Av. " + stGolf7DrivingDataInfo.iAvg_consumption_Long_termValue + " L/100km";
        } else if (stGolf7DrivingDataInfo.byAvg_consumption_Long_termUnit == 1) {
            str12 = "Av. " + stGolf7DrivingDataInfo.iAvg_consumption_Long_termValue + " km/L";
        } else if (stGolf7DrivingDataInfo.byAvg_consumption_Long_termUnit == 2) {
            str12 = "Av. " + stGolf7DrivingDataInfo.iAvg_consumption_Long_termValue + " mpg(UK)";
        } else if (stGolf7DrivingDataInfo.byAvg_consumption_Long_termUnit == 3) {
            str12 = "Av. " + stGolf7DrivingDataInfo.iAvg_consumption_Long_termValue + " mpg(US)";
        } else {
            str12 = "";
        }
        WgtSetText(R.id.TvconsumptionSince_Long_termValue, str12);
        if (stGolf7DrivingDataInfo.byAvg_speed_Long_termUnit == 1) {
            str13 = "Av. " + stGolf7DrivingDataInfo.iAvg_speed_Long_termValue + " mph";
        } else {
            str13 = "Av. " + stGolf7DrivingDataInfo.iAvg_speed_Long_termValue + " km/h";
        }
        WgtSetText(R.id.Tvspeed_Since_Long_termValue, str13);
        WgtSetText(R.id.TvTimeSince_Long_termValue, String.format("%02d:%02d", Integer.valueOf(stGolf7DrivingDataInfo.iAvg_Travellingtime_Long_termValue / 60), Integer.valueOf(stGolf7DrivingDataInfo.iAvg_Travellingtime_Long_termValue - ((stGolf7DrivingDataInfo.iAvg_Travellingtime_Long_termValue / 60) * 60))) + " h");
    }

    public void OnRefreshConvconInofo() {
        String str;
        String str2;
        if (bGolf7Enable) {
            if (stGolf7DrivingDataInfo.iConvconsumersValue == 0) {
                str2 = "1/4";
            } else if (stGolf7DrivingDataInfo.iConvconsumersValue == 1) {
                str2 = "3/8";
            } else if (stGolf7DrivingDataInfo.iConvconsumersValue == 2) {
                str2 = "1/2";
            } else if (stGolf7DrivingDataInfo.iConvconsumersValue == 3) {
                str2 = AtmosphereMainActivity.FRAGMENT_HOME_PAGE;
            } else if (stGolf7DrivingDataInfo.iConvconsumersValue == 4) {
                str2 = "3/2";
            } else {
                str2 = stGolf7DrivingDataInfo.iConvconsumersValue == 5 ? AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE : "";
            }
            if (stGolf7DrivingDataInfo.byConvconsumersUnit == 0) {
                str = str2 + " L/h";
                WgtSetText(R.id.TvUnit0, "1/2");
                WgtSetText(R.id.TvUnit1, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
            } else {
                str = str2 + " gal/h";
                WgtSetText(R.id.TvUnit0, "1/8");
                WgtSetText(R.id.TvUnit1, "1/4");
            }
        } else if (stGolf7DrivingDataInfo.byConvconsumersUnit == 1) {
            str = stGolf7DrivingDataInfo.iConvconsumersValue + " L/h";
        } else {
            str = stGolf7DrivingDataInfo.iConvconsumersValue + " gal/h";
        }
        WgtSetText(R.id.TvConvComsumer, str);
        if (stGolf7DrivingDataInfo.byInstantaneous_fuel_consumptionUnit == 0) {
            str = stGolf7DrivingDataInfo.iInstantaneous_fuel_consumptionValue + " L/100km";
        } else if (stGolf7DrivingDataInfo.byInstantaneous_fuel_consumptionUnit == 1) {
            str = stGolf7DrivingDataInfo.iInstantaneous_fuel_consumptionValue + " km/L";
        } else if (stGolf7DrivingDataInfo.byInstantaneous_fuel_consumptionUnit == 2) {
            str = stGolf7DrivingDataInfo.iInstantaneous_fuel_consumptionValue + " mpg(UK)";
        } else if (stGolf7DrivingDataInfo.byInstantaneous_fuel_consumptionUnit == 3) {
            str = stGolf7DrivingDataInfo.iInstantaneous_fuel_consumptionValue + " mpg(US)";
        }
        WgtSetText(R.id.TvConsumption, str);
    }

    public void OnRefreshCarStatusInfo() {
        StringBuffer stringBuffer = new StringBuffer();
        if (m_stDrivingDataInfo.bShowInfoCount == 0) {
            stringBuffer.append(getString(R.string.lb_no_report_information));
        } else {
            String[] strArr = {getCarStatuesInfo(m_stDrivingDataInfo.bInfoNum1), getCarStatuesInfo(m_stDrivingDataInfo.bInfoNum2), getCarStatuesInfo(m_stDrivingDataInfo.bInfoNum3), getCarStatuesInfo(m_stDrivingDataInfo.bInfoNum4), getCarStatuesInfo(m_stDrivingDataInfo.bInfoNum5), getCarStatuesInfo(m_stDrivingDataInfo.bInfoNum6)};
            for (int i = 0; i < m_stDrivingDataInfo.bShowInfoCount; i++) {
                if (i < 6) {
                    stringBuffer.append(i + 1);
                    stringBuffer.append(".");
                    stringBuffer.append(strArr[i]);
                    stringBuffer.append("\n");
                }
            }
        }
        TextView textView = this.mTvReport;
        if (textView != null) {
            textView.setTextSize(15.0f);
            this.mTvReport.setText(stringBuffer.toString());
        }
        if (this.mBtnZiDongqiting != null) {
            if (m_stDrivingDataInfo.bStartStopState) {
                this.mBtnZiDongqiting.setImageResource(R.drawable.golf7_zidongqiting_d);
            } else {
                this.mBtnZiDongqiting.setImageResource(R.drawable.golf7_zidongqiting_n);
            }
        }
    }

    public String getCarStatuesInfo(int statuesNum) {
        switch (statuesNum) {
            case 0:
                return getString(R.string.lbl_trailer_mode);
            case 1:
                return getString(R.string.lbl_windscreen_could_become_fogged);
            case 2:
                return getString(R.string.lbl_operating_temperature_not_maintained);
            case 3:
                return getString(R.string.lbl_no_driver_detected);
            case 4:
                return getString(R.string.lbl_gearbox_requires_engine_to_be_running);
            case 5:
                return getString(R.string.lbl_power_consumption_is_high);
            case 6:
                return getString(R.string.lbl_starting_start_stop_system);
            case 7:
                return getString(R.string.lbl_engine_must_be_running);
            case 8:
                return getString(R.string.lbl_gradient_too_steep);
            case 9:
                return getString(R.string.lbl_start_stop_system_is_currently_not_available);
            case 10:
                return getString(R.string.lbl_emergency_brake_function_intervention);
            case 11:
                return getString(R.string.lbl_brake_requires_engine_to_be_running);
            case 12:
                return getString(R.string.lbl_power_consumption_is_high);
            case 13:
                return getString(R.string.lbl_air_conditioning_requires_engine_to_be_running);
            case 14:
                return getString(R.string.lbl_steering_angle_too_great);
            case 15:
                return getString(R.string.lbl_manoeuvering_mode);
            case 16:
                return getString(R.string.lbl_defrost_function_is_switched_on);
            case 17:
                return getString(R.string.lbl_driver_seatbelt_not_fastened);
            case 18:
                return getString(R.string.lbl_driver_door_open);
            case 19:
                return getString(R.string.lbl_accelerator_is_depressed);
            case 20:
                return getString(R.string.lbl_windscreen_heating_is_switched_on);
            case 21:
                return getString(R.string.lbl_maximum_air_conditioning_requires_engine_to_be_running);
            case 22:
                return getString(R.string.lbl_bonnet_has_been_opened);
            case 23:
                return getString(R.string.lbl_engine_stop_currently_not_possible);
            case 24:
                return getString(R.string.lbl_off_road_mode_is_activated);
            case 25:
                return getString(R.string.lbl_button_lever_activated_too_often);
            case 26:
                return getString(R.string.lbl_gear_is_engaged);
            case 27:
                return getString(R.string.lbl_start_stop_button_pressed);
            case 28:
                return getString(R.string.lbl_air_conditioning_requires_engine_to_be_running);
            case 29:
                return getString(R.string.lbl_acc_intervention);
            case 30:
                return getString(R.string.lbl_park_assist_is_activated);
            case 31:
                return getString(R.string.lbl_esc_is_switched_off);
            case 32:
                return getString(R.string.lbl_power_consumption_is_high);
            case 33:
                return getString(R.string.lbl_start_stop_system_requires_engine_to_be_running);
            default:
                return "";
        }
    }

    public void WgtRelShow(int iResID, boolean check) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(iResID)) == null) {
            return;
        }
        if (check) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    private void OnRresDrivingDataUI(int iCount) {
        Log.i(TAG, "iCount ...... = " + iCount);
        if (iCount == 0) {
            WgtRelShow(R.id.Since_start, true);
            WgtRelShow(R.id.Since_refueling, false);
            WgtRelShow(R.id.Since_Long_term, false);
        } else if (iCount == 1) {
            WgtRelShow(R.id.Since_start, false);
            WgtRelShow(R.id.Since_refueling, true);
            WgtRelShow(R.id.Since_Long_term, false);
        } else {
            WgtRelShow(R.id.Since_start, false);
            WgtRelShow(R.id.Since_refueling, false);
            WgtRelShow(R.id.Since_Long_term, true);
        }
    }

    private void OnRreshCarStatusUI() {
        boolean z = !this.mCarStatusShow;
        this.mCarStatusShow = z;
        if (z) {
            WgtRelShow(R.id.CarStatus, false);
            WgtRelShow(R.id.CarTmpsStatus, true);
        } else {
            WgtRelShow(R.id.CarStatus, true);
            WgtRelShow(R.id.CarTmpsStatus, false);
        }
    }
}
