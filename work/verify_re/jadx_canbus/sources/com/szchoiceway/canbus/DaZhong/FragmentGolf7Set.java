package com.szchoiceway.canbus.DaZhong;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.TimePicker;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.util.Calendar;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentGolf7Set extends FragmentCanBase implements View.OnClickListener, CarSetAdapter.CarSetClickListener {
    public static final String TAG = "FragmentGolf7Set";
    private int dayOfMonth;
    private int hourOfDay;
    private int isecond;
    private int minute;
    private int monthOfYear;
    private int year;
    public static stGolf7CarBodyStatusInfo m_stCarBodyStatusInfo = new stGolf7CarBodyStatusInfo();
    public static stServiceInfo m_stServiceInfo = new stServiceInfo();
    public static stGolf7TimerInfo m_Golf7TimerInfo = new stGolf7TimerInfo();
    private static int HEAD_CHAR0 = 90;
    private static int HEAD_CHAR1 = EventUtils.CARTYPE_LKSS_ES240;
    private static boolean bGolf7Enable = false;
    private View mView = null;
    private int mVWCarTypeYear = 0;
    private boolean mInitVar = false;
    private CarSetAdapter adapter = null;
    private ListView mLvConsoleList = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.FragmentGolf7Set.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentGolf7Set.this.GetCarAllStatusInfo();
            FragmentGolf7Set.this.OnRefreshSetDataInfor();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.FragmentGolf7Set.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentGolf7Set.TAG, "Thread run");
                    if (FragmentGolf7Set.bGolf7Enable) {
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, 69});
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, -123});
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, -122});
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, 71});
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, 104});
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, 103});
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, 118});
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, 105});
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, 100});
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, 70});
                        FragmentGolf7Set.this.sendVWCanData(new byte[]{10, 1, Golf7CanService.DT_GOLF7_UNIT_INFOR});
                    } else {
                        byte[] bArr = {-112, 2, 64, 0};
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 16;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 32;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 48;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 49;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 64;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 80;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 81;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 82;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 96;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = 112;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = -128;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = -112;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = -80;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        bArr[3] = -48;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr);
                        byte[] bArr2 = {-112, 2, 99, 0};
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr2);
                        bArr2[3] = 16;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr2);
                        bArr2[3] = 17;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr2);
                        bArr2[3] = 32;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr2);
                        bArr2[3] = 33;
                        FragmentGolf7Set.this.SendCmdLstToCanbus(bArr2);
                        FragmentGolf7Set.this.SendCmdLstToCanbus(new byte[]{-112, 2, 38, 0});
                    }
                    FragmentGolf7Set.this.mhandler.sendEmptyMessage(4096);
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_golf7_set_bnr, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9};
        for (int i = 0; i < 20; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        ListView listView = (ListView) this.mView.findViewById(R.id.LvConsoleList);
        this.mLvConsoleList = listView;
        if (listView != null) {
            if (this.adapter == null) {
                this.adapter = new CarSetAdapter(getActivity(), bGolf7Enable);
            }
            this.adapter.setOnCarSetListener(this);
            this.mLvConsoleList.setAdapter((ListAdapter) this.adapter);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 16, 1});
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 34, 0});
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 32, 1});
                stGolf7CarBodyStatusInfo.bSpeedwarningOn = true;
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                stGolf7CarBodyStatusInfo.iSpeed -= 10;
                if (stGolf7CarBodyStatusInfo.iSpeed < 30) {
                    stGolf7CarBodyStatusInfo.iSpeed = 30;
                }
                byte[] bArr = {-58, 2, 33, 0};
                bArr[3] = (byte) stGolf7CarBodyStatusInfo.iSpeed;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) (stGolf7CarBodyStatusInfo.byACCDriveprogram + 1);
                if (stGolf7CarBodyStatusInfo.byACCDriveprogram > 3) {
                    stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) 1;
                }
                byte[] bArr2 = {-58, 2, 55, 1};
                bArr2[3] = stGolf7CarBodyStatusInfo.byACCDriveprogram;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                stGolf7CarBodyStatusInfo.bLastdistanceOn = !stGolf7CarBodyStatusInfo.bLastdistanceOn;
                byte[] bArr3 = {-58, 2, 50, 1};
                bArr3[3] = stGolf7CarBodyStatusInfo.bLastdistanceOn ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                stGolf7CarBodyStatusInfo.byACCDistance = (byte) (stGolf7CarBodyStatusInfo.byACCDistance + 1);
                if (stGolf7CarBodyStatusInfo.byACCDistance > 4) {
                    stGolf7CarBodyStatusInfo.byACCDistance = (byte) 0;
                }
                byte[] bArr4 = {-58, 2, 56, 1};
                bArr4[3] = stGolf7CarBodyStatusInfo.byACCDistance;
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                stGolf7CarBodyStatusInfo.bFrontAssistActiveOn = !stGolf7CarBodyStatusInfo.bFrontAssistActiveOn;
                byte[] bArr5 = {-58, 2, 51, 1};
                bArr5[3] = stGolf7CarBodyStatusInfo.bFrontAssistActiveOn ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                stGolf7CarBodyStatusInfo.bDriverAlertSystemOn = !stGolf7CarBodyStatusInfo.bDriverAlertSystemOn;
                byte[] bArr6 = {-58, 2, 49, 1};
                bArr6[3] = stGolf7CarBodyStatusInfo.bDriverAlertSystemOn ? (byte) 1 : (byte) 0;
                SendCmdLstToCanbus(bArr6);
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 16, 0});
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 34, 1});
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                SendCmdLstToCanbus(new byte[]{-58, 2, 32, 0});
                stGolf7CarBodyStatusInfo.bSpeedwarningOn = false;
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                stGolf7CarBodyStatusInfo.iSpeed += 10;
                if (stGolf7CarBodyStatusInfo.iSpeed > 240) {
                    stGolf7CarBodyStatusInfo.iSpeed = EventUtils.CARTYPE_Cruiser_100_LO;
                }
                byte[] bArr7 = {-58, 2, 33, 0};
                bArr7[3] = (byte) stGolf7CarBodyStatusInfo.iSpeed;
                SendCmdLstToCanbus(bArr7);
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) (stGolf7CarBodyStatusInfo.byACCDriveprogram - 1);
                if (stGolf7CarBodyStatusInfo.byACCDriveprogram < 1) {
                    stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) 3;
                }
                byte[] bArr8 = {-58, 2, 55, 1};
                bArr8[3] = stGolf7CarBodyStatusInfo.byACCDriveprogram;
                SendCmdLstToCanbus(bArr8);
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                stGolf7CarBodyStatusInfo.byACCDistance = (byte) (stGolf7CarBodyStatusInfo.byACCDistance - 1);
                if (stGolf7CarBodyStatusInfo.byACCDistance < 0) {
                    stGolf7CarBodyStatusInfo.byACCDistance = (byte) 4;
                }
                byte[] bArr9 = {-58, 2, 56, 1};
                bArr9[3] = stGolf7CarBodyStatusInfo.byACCDistance;
                SendCmdLstToCanbus(bArr9);
                break;
        }
        OnRefreshSetDataInfor();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void GetCarAllStatusInfo() {
        m_stCarBodyStatusInfo = Golf7CanService.GetstGolf7CarBodyStatusInfo();
        m_stServiceInfo = Golf7CanService.GetstServiceInfo();
        m_Golf7TimerInfo = Golf7CanService.GetstGolf7TimerInfo();
    }

    public void OnRefreshSetDataInfor() {
        CarSetAdapter carSetAdapter = this.adapter;
        if (carSetAdapter != null) {
            carSetAdapter.updateData(m_stCarBodyStatusInfo, m_Golf7TimerInfo, m_stServiceInfo);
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

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0 || this.mLogoType == 136) {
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

    @Override // com.szchoiceway.canbus.DaZhong.CarSetAdapter.CarSetClickListener
    public void onItemClick(int i, boolean z) {
        Log.e("pj", "---------position----------" + i);
        switch (i) {
            case 1:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byESCsystemOn = (byte) (stGolf7CarBodyStatusInfo.byESCsystemOn - 1);
                    if (stGolf7CarBodyStatusInfo.byESCsystemOn < 0) {
                        stGolf7CarBodyStatusInfo.byESCsystemOn = (byte) 2;
                    }
                    if (bGolf7Enable) {
                        byte[] bArr = {EventUtils.MCU_KEY_CAR_Gauges, 3, 0};
                        bArr[2] = stGolf7CarBodyStatusInfo.byESCsystemOn;
                        sendVWCanData(bArr);
                    } else {
                        byte[] bArr2 = {-58, 2, 16, 0};
                        bArr2[3] = stGolf7CarBodyStatusInfo.byESCsystemOn;
                        SendCmdLstToCanbus(bArr2);
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byESCsystemOn = (byte) (stGolf7CarBodyStatusInfo.byESCsystemOn + 1);
                    if (stGolf7CarBodyStatusInfo.byESCsystemOn > 2) {
                        stGolf7CarBodyStatusInfo.byESCsystemOn = (byte) 0;
                    }
                    if (bGolf7Enable) {
                        byte[] bArr3 = {EventUtils.MCU_KEY_CAR_Gauges, 3, 0};
                        bArr3[2] = stGolf7CarBodyStatusInfo.byESCsystemOn;
                        sendVWCanData(bArr3);
                    } else {
                        byte[] bArr4 = {-58, 2, 16, 1};
                        bArr4[3] = stGolf7CarBodyStatusInfo.byESCsystemOn;
                        SendCmdLstToCanbus(bArr4);
                    }
                }
                break;
            case 3:
                showDialog(getString(R.string.lbl_indirect_tire_pressure_calibration) + "?", bGolf7Enable ? new byte[]{75, 1, 1} : new byte[]{-58, 2, 34, 1}, null);
                break;
            case 4:
                if (!z) {
                    if (bGolf7Enable) {
                        sendVWCanData(new byte[]{75, 2, 0});
                    } else {
                        SendCmdLstToCanbus(new byte[]{-58, 2, 32, 0});
                    }
                    stGolf7CarBodyStatusInfo.bSpeedwarningOn = false;
                } else {
                    if (bGolf7Enable) {
                        sendVWCanData(new byte[]{75, 2, 1});
                    } else {
                        SendCmdLstToCanbus(new byte[]{-58, 2, 32, 1});
                    }
                    stGolf7CarBodyStatusInfo.bSpeedwarningOn = true;
                }
                break;
            case 5:
                if (!z) {
                    stGolf7CarBodyStatusInfo.iSpeed -= 10;
                    if (stGolf7CarBodyStatusInfo.iSpeed < 30) {
                        stGolf7CarBodyStatusInfo.iSpeed = 30;
                    }
                    if (bGolf7Enable) {
                        byte[] bArr5 = {75, 3, 0};
                        bArr5[2] = (byte) stGolf7CarBodyStatusInfo.iSpeed;
                        sendVWCanData(bArr5);
                    } else {
                        byte[] bArr6 = {-58, 2, 33, 1};
                        bArr6[3] = (byte) stGolf7CarBodyStatusInfo.iSpeed;
                        SendCmdLstToCanbus(bArr6);
                    }
                } else {
                    stGolf7CarBodyStatusInfo.iSpeed += 10;
                    if (stGolf7CarBodyStatusInfo.iSpeed > 240) {
                        stGolf7CarBodyStatusInfo.iSpeed = EventUtils.CARTYPE_Cruiser_100_LO;
                    }
                    if (bGolf7Enable) {
                        byte[] bArr7 = {75, 3, 0};
                        bArr7[2] = (byte) stGolf7CarBodyStatusInfo.iSpeed;
                        sendVWCanData(bArr7);
                    } else {
                        byte[] bArr8 = {-58, 2, 33, 1};
                        bArr8[3] = (byte) stGolf7CarBodyStatusInfo.iSpeed;
                        SendCmdLstToCanbus(bArr8);
                    }
                }
                break;
            case 7:
                if (!z) {
                    if (bGolf7Enable) {
                        stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) (stGolf7CarBodyStatusInfo.byACCDriveprogram - 1);
                        if (stGolf7CarBodyStatusInfo.byACCDriveprogram < 0) {
                            stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) 2;
                        }
                        byte[] bArr9 = {76, 9, 1};
                        bArr9[2] = (byte) (stGolf7CarBodyStatusInfo.byACCDriveprogram + 1);
                        sendVWCanData(bArr9);
                    } else {
                        stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) (stGolf7CarBodyStatusInfo.byACCDriveprogram - 1);
                        if (stGolf7CarBodyStatusInfo.byACCDriveprogram < 1) {
                            stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) 3;
                        }
                        byte[] bArr10 = {-58, 2, 55, 1};
                        bArr10[3] = stGolf7CarBodyStatusInfo.byACCDriveprogram;
                        SendCmdLstToCanbus(bArr10);
                    }
                } else if (bGolf7Enable) {
                    stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) (stGolf7CarBodyStatusInfo.byACCDriveprogram + 1);
                    if (stGolf7CarBodyStatusInfo.byACCDriveprogram > 2) {
                        stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) 0;
                    }
                    byte[] bArr11 = {76, 9, 1};
                    bArr11[2] = (byte) (stGolf7CarBodyStatusInfo.byACCDriveprogram + 1);
                    sendVWCanData(bArr11);
                } else {
                    stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) (stGolf7CarBodyStatusInfo.byACCDriveprogram + 1);
                    if (stGolf7CarBodyStatusInfo.byACCDriveprogram > 3) {
                        stGolf7CarBodyStatusInfo.byACCDriveprogram = (byte) 1;
                    }
                    byte[] bArr12 = {-58, 2, 55, 1};
                    bArr12[3] = stGolf7CarBodyStatusInfo.byACCDriveprogram;
                    SendCmdLstToCanbus(bArr12);
                }
                break;
            case 8:
                if (bGolf7Enable) {
                    if (stGolf7CarBodyStatusInfo.bLastdistanceOn) {
                        sendVWCanData(new byte[]{76, 11, 0});
                        stGolf7CarBodyStatusInfo.bLastdistanceOn = false;
                    } else {
                        sendVWCanData(new byte[]{76, 11, 1});
                        stGolf7CarBodyStatusInfo.bLastdistanceOn = true;
                    }
                } else if (stGolf7CarBodyStatusInfo.bLastdistanceOn) {
                    SendCmdLstToCanbus(new byte[]{-58, 2, 50, 0});
                    stGolf7CarBodyStatusInfo.bLastdistanceOn = false;
                } else {
                    SendCmdLstToCanbus(new byte[]{-58, 2, 50, 1});
                    stGolf7CarBodyStatusInfo.bLastdistanceOn = true;
                }
                break;
            case 9:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byACCDistance = (byte) (stGolf7CarBodyStatusInfo.byACCDistance - 1);
                    if (stGolf7CarBodyStatusInfo.byACCDistance < 0) {
                        stGolf7CarBodyStatusInfo.byACCDistance = (byte) 4;
                    }
                    if (bGolf7Enable) {
                        byte[] bArr13 = {76, 8, 1};
                        bArr13[2] = (byte) (stGolf7CarBodyStatusInfo.byACCDistance + 1);
                        sendVWCanData(bArr13);
                    } else {
                        byte[] bArr14 = {-58, 2, 56, 1};
                        bArr14[3] = stGolf7CarBodyStatusInfo.byACCDistance;
                        SendCmdLstToCanbus(bArr14);
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byACCDistance = (byte) (stGolf7CarBodyStatusInfo.byACCDistance + 1);
                    if (stGolf7CarBodyStatusInfo.byACCDistance > 4) {
                        stGolf7CarBodyStatusInfo.byACCDistance = (byte) 0;
                    }
                    if (bGolf7Enable) {
                        byte[] bArr15 = {76, 8, 1};
                        bArr15[2] = (byte) (stGolf7CarBodyStatusInfo.byACCDistance + 1);
                        sendVWCanData(bArr15);
                    } else {
                        byte[] bArr16 = {-58, 2, 56, 1};
                        bArr16[3] = stGolf7CarBodyStatusInfo.byACCDistance;
                        SendCmdLstToCanbus(bArr16);
                    }
                }
                break;
            case 10:
                if (!z) {
                    stGolf7CarBodyStatusInfo.bFrontAssistActiveOn = false;
                    if (bGolf7Enable) {
                        sendVWCanData(new byte[]{76, 1, 0});
                    } else {
                        SendCmdLstToCanbus(new byte[]{-58, 2, 51, 0});
                    }
                } else {
                    stGolf7CarBodyStatusInfo.bFrontAssistActiveOn = true;
                    if (bGolf7Enable) {
                        sendVWCanData(new byte[]{76, 1, 1});
                    } else {
                        SendCmdLstToCanbus(new byte[]{-58, 2, 51, 1});
                    }
                }
                break;
            case 11:
                if (!z) {
                    stGolf7CarBodyStatusInfo.bDriverAlertSystemOn = false;
                    if (bGolf7Enable) {
                        sendVWCanData(new byte[]{76, 6, 0});
                    } else {
                        SendCmdLstToCanbus(new byte[]{-58, 2, 49, 0});
                    }
                } else {
                    stGolf7CarBodyStatusInfo.bDriverAlertSystemOn = true;
                    if (bGolf7Enable) {
                        sendVWCanData(new byte[]{76, 6, 1});
                    } else {
                        SendCmdLstToCanbus(new byte[]{-58, 2, 49, 1});
                    }
                }
                break;
            case 13:
                stGolf7CarBodyStatusInfo.bActivateautomaticallyOn = !stGolf7CarBodyStatusInfo.bActivateautomaticallyOn;
                if (bGolf7Enable) {
                    byte[] bArr17 = {74, 1, 0};
                    bArr17[2] = stGolf7CarBodyStatusInfo.bActivateautomaticallyOn ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr17);
                } else {
                    byte[] bArr18 = {-58, 2, 64, 1};
                    bArr18[3] = stGolf7CarBodyStatusInfo.bActivateautomaticallyOn ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr18);
                }
                break;
            case 14:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byFrontvolume = (byte) (stGolf7CarBodyStatusInfo.byFrontvolume - 1);
                    if (stGolf7CarBodyStatusInfo.byFrontvolume < 1) {
                        stGolf7CarBodyStatusInfo.byFrontvolume = (byte) 9;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byFrontvolume = (byte) (stGolf7CarBodyStatusInfo.byFrontvolume + 1);
                    if (stGolf7CarBodyStatusInfo.byFrontvolume > 9) {
                        stGolf7CarBodyStatusInfo.byFrontvolume = (byte) 1;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr19 = {74, 2, 0};
                    bArr19[2] = stGolf7CarBodyStatusInfo.byFrontvolume;
                    sendVWCanData(bArr19);
                } else {
                    byte[] bArr20 = {-58, 2, 65, 1};
                    bArr20[3] = stGolf7CarBodyStatusInfo.byFrontvolume;
                    SendCmdLstToCanbus(bArr20);
                }
                break;
            case 15:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byFronttonesetting = (byte) (stGolf7CarBodyStatusInfo.byFronttonesetting - 1);
                    if (stGolf7CarBodyStatusInfo.byFronttonesetting < 1) {
                        stGolf7CarBodyStatusInfo.byFronttonesetting = (byte) 9;
                    }
                    if (bGolf7Enable) {
                        byte[] bArr21 = {74, 3, 0};
                        bArr21[2] = stGolf7CarBodyStatusInfo.byFronttonesetting;
                        sendVWCanData(bArr21);
                    } else {
                        byte[] bArr22 = {-58, 2, 66, 1};
                        bArr22[3] = stGolf7CarBodyStatusInfo.byFronttonesetting;
                        SendCmdLstToCanbus(bArr22);
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byFronttonesetting = (byte) (stGolf7CarBodyStatusInfo.byFronttonesetting + 1);
                    if (stGolf7CarBodyStatusInfo.byFronttonesetting > 9) {
                        stGolf7CarBodyStatusInfo.byFronttonesetting = (byte) 1;
                    }
                    if (bGolf7Enable) {
                        byte[] bArr23 = {74, 3, 0};
                        bArr23[2] = stGolf7CarBodyStatusInfo.byFronttonesetting;
                        sendVWCanData(bArr23);
                    } else {
                        byte[] bArr24 = {-58, 2, 66, 1};
                        bArr24[3] = stGolf7CarBodyStatusInfo.byFronttonesetting;
                        SendCmdLstToCanbus(bArr24);
                    }
                }
                break;
            case 16:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byRearvolume = (byte) (stGolf7CarBodyStatusInfo.byRearvolume - 1);
                    if (stGolf7CarBodyStatusInfo.byRearvolume < 1) {
                        stGolf7CarBodyStatusInfo.byRearvolume = (byte) 9;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byRearvolume = (byte) (stGolf7CarBodyStatusInfo.byRearvolume + 1);
                    if (stGolf7CarBodyStatusInfo.byRearvolume > 9) {
                        stGolf7CarBodyStatusInfo.byRearvolume = (byte) 1;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr25 = {74, 4, 0};
                    bArr25[2] = stGolf7CarBodyStatusInfo.byRearvolume;
                    sendVWCanData(bArr25);
                } else {
                    byte[] bArr26 = {-58, 2, 67, 1};
                    bArr26[3] = stGolf7CarBodyStatusInfo.byRearvolume;
                    SendCmdLstToCanbus(bArr26);
                }
                break;
            case 17:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byReartonesetting = (byte) (stGolf7CarBodyStatusInfo.byReartonesetting - 1);
                    if (stGolf7CarBodyStatusInfo.byReartonesetting < 1) {
                        stGolf7CarBodyStatusInfo.byReartonesetting = (byte) 9;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byReartonesetting = (byte) (stGolf7CarBodyStatusInfo.byReartonesetting + 1);
                    if (stGolf7CarBodyStatusInfo.byReartonesetting > 9) {
                        stGolf7CarBodyStatusInfo.byReartonesetting = (byte) 1;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr27 = {74, 5, 0};
                    bArr27[2] = stGolf7CarBodyStatusInfo.byReartonesetting;
                    sendVWCanData(bArr27);
                } else {
                    byte[] bArr28 = {-58, 2, 68, 1};
                    bArr28[3] = stGolf7CarBodyStatusInfo.byReartonesetting;
                    SendCmdLstToCanbus(bArr28);
                }
                break;
            case 19:
                stGolf7CarBodyStatusInfo.bAutomatic_headlight_control_in_rain = !stGolf7CarBodyStatusInfo.bAutomatic_headlight_control_in_rain;
                if (bGolf7Enable) {
                    byte[] bArr29 = {109, 4, 0};
                    bArr29[2] = stGolf7CarBodyStatusInfo.bAutomatic_headlight_control_in_rain ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr29);
                } else {
                    byte[] bArr30 = {-58, 2, 81, 1};
                    bArr30[3] = stGolf7CarBodyStatusInfo.bAutomatic_headlight_control_in_rain ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr30);
                }
                break;
            case 20:
                stGolf7CarBodyStatusInfo.bLanechangeflash = !stGolf7CarBodyStatusInfo.bLanechangeflash;
                if (bGolf7Enable) {
                    byte[] bArr31 = {109, 5, 0};
                    bArr31[2] = stGolf7CarBodyStatusInfo.bLanechangeflash ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr31);
                } else {
                    byte[] bArr32 = {-58, 2, 82, 1};
                    bArr32[3] = stGolf7CarBodyStatusInfo.bLanechangeflash ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr32);
                }
                break;
            case 21:
                if (!z) {
                    stGolf7CarBodyStatusInfo.iSwitchontime--;
                    if (stGolf7CarBodyStatusInfo.iSwitchontime < 0) {
                        stGolf7CarBodyStatusInfo.iSwitchontime = 2;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.iSwitchontime++;
                    if (stGolf7CarBodyStatusInfo.iSwitchontime > 2) {
                        stGolf7CarBodyStatusInfo.iSwitchontime = 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr33 = {109, 3, 0};
                    bArr33[2] = (byte) stGolf7CarBodyStatusInfo.iSwitchontime;
                    sendVWCanData(bArr33);
                } else {
                    byte[] bArr34 = {-58, 2, 80, 1};
                    bArr34[3] = (byte) stGolf7CarBodyStatusInfo.iSwitchontime;
                    SendCmdLstToCanbus(bArr34);
                }
                break;
            case 22:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byTravelmode = (byte) (stGolf7CarBodyStatusInfo.byTravelmode - 1);
                    if (stGolf7CarBodyStatusInfo.byTravelmode < 0) {
                        stGolf7CarBodyStatusInfo.byTravelmode = (byte) 1;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byTravelmode = (byte) (stGolf7CarBodyStatusInfo.byTravelmode + 1);
                    if (stGolf7CarBodyStatusInfo.byTravelmode > 1) {
                        stGolf7CarBodyStatusInfo.byTravelmode = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr35 = {109, 6, 0};
                    bArr35[2] = stGolf7CarBodyStatusInfo.byTravelmode;
                    sendVWCanData(bArr35);
                } else {
                    byte[] bArr36 = {-58, 2, 86, 1};
                    bArr36[3] = stGolf7CarBodyStatusInfo.byTravelmode;
                    SendCmdLstToCanbus(bArr36);
                }
                break;
            case 23:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting = (byte) (stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting - 10);
                    if (stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting < 0) {
                        stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting = (byte) 100;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting = (byte) (stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting + 10);
                    if (stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting > 100) {
                        stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr37 = {109, 7, 0};
                    bArr37[2] = stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting;
                    sendVWCanData(bArr37);
                } else {
                    byte[] bArr38 = {-58, 2, 83, 1};
                    bArr38[3] = stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting;
                    SendCmdLstToCanbus(bArr38);
                }
                break;
            case 24:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byDoor_ambient_light = (byte) (stGolf7CarBodyStatusInfo.byDoor_ambient_light - 10);
                    if (stGolf7CarBodyStatusInfo.byDoor_ambient_light < 0) {
                        stGolf7CarBodyStatusInfo.byDoor_ambient_light = (byte) 100;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byDoor_ambient_light = (byte) (stGolf7CarBodyStatusInfo.byDoor_ambient_light + 10);
                    if (stGolf7CarBodyStatusInfo.byDoor_ambient_light > 100) {
                        stGolf7CarBodyStatusInfo.byDoor_ambient_light = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr39 = {109, 8, 0};
                    bArr39[2] = stGolf7CarBodyStatusInfo.byDoor_ambient_light;
                    sendVWCanData(bArr39);
                } else {
                    byte[] bArr40 = {-58, 2, 87, 1};
                    bArr40[3] = stGolf7CarBodyStatusInfo.byDoor_ambient_light;
                    SendCmdLstToCanbus(bArr40);
                }
                break;
            case 25:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byFootwell_light = (byte) (stGolf7CarBodyStatusInfo.byFootwell_light - 10);
                    if (stGolf7CarBodyStatusInfo.byFootwell_light < 0) {
                        stGolf7CarBodyStatusInfo.byFootwell_light = (byte) 100;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byFootwell_light = (byte) (stGolf7CarBodyStatusInfo.byFootwell_light + 10);
                    if (stGolf7CarBodyStatusInfo.byFootwell_light > 100) {
                        stGolf7CarBodyStatusInfo.byFootwell_light = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr41 = {109, 9, 0};
                    bArr41[2] = stGolf7CarBodyStatusInfo.byFootwell_light;
                    sendVWCanData(bArr41);
                } else {
                    byte[] bArr42 = {-58, 2, 88, 1};
                    bArr42[3] = stGolf7CarBodyStatusInfo.byFootwell_light;
                    SendCmdLstToCanbus(bArr42);
                }
                break;
            case 26:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byComing_home_function = (byte) (stGolf7CarBodyStatusInfo.byComing_home_function - 5);
                    if (stGolf7CarBodyStatusInfo.byComing_home_function < 0) {
                        stGolf7CarBodyStatusInfo.byComing_home_function = (byte) 30;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byComing_home_function = (byte) (stGolf7CarBodyStatusInfo.byComing_home_function + 5);
                    if (stGolf7CarBodyStatusInfo.byComing_home_function > 30) {
                        stGolf7CarBodyStatusInfo.byComing_home_function = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr43 = {109, 10, 0};
                    bArr43[2] = stGolf7CarBodyStatusInfo.byComing_home_function;
                    sendVWCanData(bArr43);
                } else {
                    byte[] bArr44 = {-58, 2, 84, 1};
                    bArr44[3] = stGolf7CarBodyStatusInfo.byComing_home_function;
                    SendCmdLstToCanbus(bArr44);
                }
                break;
            case 27:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byLeaving_home_Function = (byte) (stGolf7CarBodyStatusInfo.byLeaving_home_Function - 5);
                    if (stGolf7CarBodyStatusInfo.byLeaving_home_Function < 0) {
                        stGolf7CarBodyStatusInfo.byLeaving_home_Function = (byte) 30;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byLeaving_home_Function = (byte) (stGolf7CarBodyStatusInfo.byLeaving_home_Function + 5);
                    if (stGolf7CarBodyStatusInfo.byLeaving_home_Function > 30) {
                        stGolf7CarBodyStatusInfo.byLeaving_home_Function = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr45 = {109, 11, 0};
                    bArr45[2] = stGolf7CarBodyStatusInfo.byLeaving_home_Function;
                    sendVWCanData(bArr45);
                } else {
                    byte[] bArr46 = {-58, 2, 85, 1};
                    bArr46[3] = stGolf7CarBodyStatusInfo.byLeaving_home_Function;
                    SendCmdLstToCanbus(bArr46);
                }
                break;
            case 29:
                stGolf7CarBodyStatusInfo.bSynchronous_adjustment = !stGolf7CarBodyStatusInfo.bSynchronous_adjustment;
                if (bGolf7Enable) {
                    byte[] bArr47 = {110, 1, 0};
                    bArr47[2] = stGolf7CarBodyStatusInfo.bSynchronous_adjustment ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr47);
                } else {
                    byte[] bArr48 = {-58, 2, 96, 1};
                    bArr48[3] = stGolf7CarBodyStatusInfo.bSynchronous_adjustment ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr48);
                }
                break;
            case 30:
                stGolf7CarBodyStatusInfo.bLower_while_reversing = !stGolf7CarBodyStatusInfo.bLower_while_reversing;
                if (bGolf7Enable) {
                    byte[] bArr49 = {110, 2, 0};
                    bArr49[2] = stGolf7CarBodyStatusInfo.bLower_while_reversing ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr49);
                } else {
                    byte[] bArr50 = {-58, 2, 97, 1};
                    bArr50[3] = stGolf7CarBodyStatusInfo.bLower_while_reversing ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr50);
                }
                break;
            case 32:
                stGolf7CarBodyStatusInfo.bAutomatic_wiping_in_rain = !stGolf7CarBodyStatusInfo.bAutomatic_wiping_in_rain;
                if (bGolf7Enable) {
                    byte[] bArr51 = {110, 4, 0};
                    bArr51[2] = stGolf7CarBodyStatusInfo.bAutomatic_wiping_in_rain ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr51);
                } else {
                    byte[] bArr52 = {-58, 2, 98, 1};
                    bArr52[3] = stGolf7CarBodyStatusInfo.bAutomatic_wiping_in_rain ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr52);
                }
                break;
            case 33:
                stGolf7CarBodyStatusInfo.bRear_window_wiping_in_reverse_gear = !stGolf7CarBodyStatusInfo.bRear_window_wiping_in_reverse_gear;
                if (bGolf7Enable) {
                    byte[] bArr53 = {110, 5, 0};
                    bArr53[2] = stGolf7CarBodyStatusInfo.bRear_window_wiping_in_reverse_gear ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr53);
                } else {
                    byte[] bArr54 = {-58, 2, 99, 1};
                    bArr54[3] = stGolf7CarBodyStatusInfo.bRear_window_wiping_in_reverse_gear ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr54);
                }
                break;
            case 35:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byConvOpening = (byte) (stGolf7CarBodyStatusInfo.byConvOpening - 1);
                    if (stGolf7CarBodyStatusInfo.byConvOpening < 0) {
                        stGolf7CarBodyStatusInfo.byConvOpening = (byte) 2;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byConvOpening = (byte) (stGolf7CarBodyStatusInfo.byConvOpening + 1);
                    if (stGolf7CarBodyStatusInfo.byConvOpening > 2) {
                        stGolf7CarBodyStatusInfo.byConvOpening = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr55 = {111, 1, 0};
                    bArr55[2] = stGolf7CarBodyStatusInfo.byConvOpening;
                    sendVWCanData(bArr55);
                } else {
                    byte[] bArr56 = {-58, 2, 112, 1};
                    bArr56[3] = stGolf7CarBodyStatusInfo.byConvOpening;
                    SendCmdLstToCanbus(bArr56);
                }
                break;
            case 36:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byDoor_unlocking = (byte) (stGolf7CarBodyStatusInfo.byDoor_unlocking - 1);
                    if (stGolf7CarBodyStatusInfo.byDoor_unlocking < 0) {
                        stGolf7CarBodyStatusInfo.byDoor_unlocking = (byte) 2;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byDoor_unlocking = (byte) (stGolf7CarBodyStatusInfo.byDoor_unlocking + 1);
                    if (stGolf7CarBodyStatusInfo.byDoor_unlocking > 2) {
                        stGolf7CarBodyStatusInfo.byDoor_unlocking = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr57 = {111, 2, 0};
                    bArr57[2] = stGolf7CarBodyStatusInfo.byDoor_unlocking;
                    sendVWCanData(bArr57);
                } else {
                    byte[] bArr58 = {-58, 2, 113, 1};
                    bArr58[3] = stGolf7CarBodyStatusInfo.byDoor_unlocking;
                    SendCmdLstToCanbus(bArr58);
                }
                break;
            case 37:
                stGolf7CarBodyStatusInfo.bAutomatic_locking = !stGolf7CarBodyStatusInfo.bAutomatic_locking;
                if (bGolf7Enable) {
                    byte[] bArr59 = {111, 3, 0};
                    bArr59[2] = stGolf7CarBodyStatusInfo.bAutomatic_locking ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr59);
                } else {
                    byte[] bArr60 = {-58, 2, 114, 1};
                    bArr60[3] = stGolf7CarBodyStatusInfo.bAutomatic_locking ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr60);
                }
                break;
            case 39:
                stGolf7CarBodyStatusInfo.bCurrentconsumptionOn = !stGolf7CarBodyStatusInfo.bCurrentconsumptionOn;
                if (bGolf7Enable) {
                    byte[] bArr61 = {123, 1, 1};
                    bArr61[2] = stGolf7CarBodyStatusInfo.bCurrentconsumptionOn ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr61);
                } else {
                    byte[] bArr62 = {-58, 2, -128, 1};
                    bArr62[3] = stGolf7CarBodyStatusInfo.bCurrentconsumptionOn ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr62);
                }
                break;
            case 40:
                stGolf7CarBodyStatusInfo.bAverageconsumptionOn = !stGolf7CarBodyStatusInfo.bAverageconsumptionOn;
                if (bGolf7Enable) {
                    byte[] bArr63 = {123, 2, 1};
                    bArr63[2] = stGolf7CarBodyStatusInfo.bAverageconsumptionOn ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr63);
                } else {
                    byte[] bArr64 = {-58, 2, -127, 1};
                    bArr64[3] = stGolf7CarBodyStatusInfo.bAverageconsumptionOn ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr64);
                }
                break;
            case 41:
                stGolf7CarBodyStatusInfo.bConvenience_consumersOn = !stGolf7CarBodyStatusInfo.bConvenience_consumersOn;
                if (bGolf7Enable) {
                    byte[] bArr65 = {123, 3, 1};
                    bArr65[2] = stGolf7CarBodyStatusInfo.bConvenience_consumersOn ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr65);
                } else {
                    byte[] bArr66 = {-58, 2, EventUtils.CMD_DISC_AUTO_IN, 1};
                    bArr66[3] = stGolf7CarBodyStatusInfo.bConvenience_consumersOn ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr66);
                }
                break;
            case 42:
                stGolf7CarBodyStatusInfo.bEco_tipsOn = !stGolf7CarBodyStatusInfo.bEco_tipsOn;
                if (bGolf7Enable) {
                    byte[] bArr67 = {123, 4, 1};
                    bArr67[2] = stGolf7CarBodyStatusInfo.bEco_tipsOn ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr67);
                } else {
                    byte[] bArr68 = {-58, 2, EventUtils.CMD_SYS_RTC_TIME, 1};
                    bArr68[3] = stGolf7CarBodyStatusInfo.bEco_tipsOn ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr68);
                }
                break;
            case 43:
                stGolf7CarBodyStatusInfo.bTravellingtimeOn = !stGolf7CarBodyStatusInfo.bTravellingtimeOn;
                if (bGolf7Enable) {
                    byte[] bArr69 = {123, 5, 1};
                    bArr69[2] = stGolf7CarBodyStatusInfo.bTravellingtimeOn ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr69);
                } else {
                    byte[] bArr70 = {-58, 2, -124, 1};
                    bArr70[3] = stGolf7CarBodyStatusInfo.bTravellingtimeOn ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr70);
                }
                break;
            case 44:
                stGolf7CarBodyStatusInfo.bDistance_traveledOn = !stGolf7CarBodyStatusInfo.bDistance_traveledOn;
                if (bGolf7Enable) {
                    byte[] bArr71 = {123, 6, 1};
                    bArr71[2] = stGolf7CarBodyStatusInfo.bDistance_traveledOn ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr71);
                } else {
                    byte[] bArr72 = {-58, 2, -123, 1};
                    bArr72[3] = stGolf7CarBodyStatusInfo.bDistance_traveledOn ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr72);
                }
                break;
            case 45:
                stGolf7CarBodyStatusInfo.bAveragespeedOn = !stGolf7CarBodyStatusInfo.bAveragespeedOn;
                if (bGolf7Enable) {
                    byte[] bArr73 = {123, 7, 1};
                    bArr73[2] = stGolf7CarBodyStatusInfo.bAveragespeedOn ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr73);
                } else {
                    byte[] bArr74 = {-58, 2, -122, 1};
                    bArr74[3] = stGolf7CarBodyStatusInfo.bAveragespeedOn ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr74);
                }
                break;
            case 46:
                stGolf7CarBodyStatusInfo.bDigital_speed_displayOn = !stGolf7CarBodyStatusInfo.bDigital_speed_displayOn;
                if (bGolf7Enable) {
                    byte[] bArr75 = {123, 8, 1};
                    bArr75[2] = stGolf7CarBodyStatusInfo.bDigital_speed_displayOn ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr75);
                } else {
                    byte[] bArr76 = {-58, 2, EventUtils.MCU_KEY_CAR_INDEX8, 1};
                    bArr76[3] = stGolf7CarBodyStatusInfo.bDigital_speed_displayOn ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr76);
                }
                break;
            case 47:
                stGolf7CarBodyStatusInfo.bSpeed_warningOn = !stGolf7CarBodyStatusInfo.bSpeed_warningOn;
                if (bGolf7Enable) {
                    byte[] bArr77 = {123, 9, 1};
                    bArr77[2] = stGolf7CarBodyStatusInfo.bSpeed_warningOn ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr77);
                } else {
                    byte[] bArr78 = {-58, 2, -120, 1};
                    bArr78[3] = stGolf7CarBodyStatusInfo.bSpeed_warningOn ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr78);
                }
                break;
            case 48:
                showDialog(getString(R.string.lb_restore_factory) + "?", bGolf7Enable ? new byte[]{123, 11, 1} : new byte[]{-58, 2, EventUtils.MCU_KEY_CAR_Gauges, 1}, new byte[]{-58, 2, EventUtils.MCU_KEY_CAR_Gauges, 0});
                break;
            case 49:
                showDialog(getString(R.string.lb_restore_factory) + "?", bGolf7Enable ? new byte[]{123, 12, 1} : new byte[]{-58, 2, EventUtils.MCU_KEY_SPLIT_SCREEN, 1}, new byte[]{-58, 2, EventUtils.MCU_KEY_SPLIT_SCREEN, 0});
                break;
            case 51:
                showSelectDateDia();
                break;
            case 52:
                Intent intent = new Intent(this.mApp, (Class<?>) TimeService.class);
                Bundle bundle = new Bundle();
                bundle.putSerializable("timeInfo", m_Golf7TimerInfo);
                intent.putExtra("bundle", bundle);
                this.mApp.startService(intent);
                break;
            case 53:
                showTime();
                break;
            case 55:
                if (!z) {
                    stGolf7CarBodyStatusInfo.iDistanceUnit--;
                    if (stGolf7CarBodyStatusInfo.iDistanceUnit < 0) {
                        stGolf7CarBodyStatusInfo.iDistanceUnit = 0;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.iDistanceUnit++;
                    if (stGolf7CarBodyStatusInfo.iDistanceUnit > 1) {
                        stGolf7CarBodyStatusInfo.iDistanceUnit = 1;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr79 = {-54, 1, 1};
                    bArr79[2] = (byte) (stGolf7CarBodyStatusInfo.iDistanceUnit + 1);
                    sendVWCanData(bArr79);
                } else {
                    byte[] bArr80 = {-58, 2, -112, 1};
                    bArr80[3] = (byte) stGolf7CarBodyStatusInfo.iDistanceUnit;
                    SendCmdLstToCanbus(bArr80);
                }
                break;
            case 56:
                if (!z) {
                    stGolf7CarBodyStatusInfo.iSpeedUnit--;
                    if (stGolf7CarBodyStatusInfo.iSpeedUnit < 0) {
                        stGolf7CarBodyStatusInfo.iSpeedUnit = 0;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.iSpeedUnit++;
                    if (stGolf7CarBodyStatusInfo.iSpeedUnit > 1) {
                        stGolf7CarBodyStatusInfo.iSpeedUnit = 1;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr81 = {-54, 2, 1};
                    bArr81[2] = (byte) (stGolf7CarBodyStatusInfo.iSpeedUnit + 1);
                    sendVWCanData(bArr81);
                } else {
                    byte[] bArr82 = {-58, 2, -111, 1};
                    bArr82[3] = (byte) stGolf7CarBodyStatusInfo.iSpeedUnit;
                    SendCmdLstToCanbus(bArr82);
                }
                break;
            case 57:
                if (!z) {
                    stGolf7CarBodyStatusInfo.iTemperatureUnit--;
                    if (stGolf7CarBodyStatusInfo.iTemperatureUnit < 0) {
                        stGolf7CarBodyStatusInfo.iTemperatureUnit = 0;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.iTemperatureUnit++;
                    if (stGolf7CarBodyStatusInfo.iTemperatureUnit > 1) {
                        stGolf7CarBodyStatusInfo.iTemperatureUnit = 1;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr83 = {-54, 3, 1};
                    bArr83[2] = (byte) (stGolf7CarBodyStatusInfo.iTemperatureUnit + 1);
                    sendVWCanData(bArr83);
                } else {
                    byte[] bArr84 = {-58, 2, -110, 1};
                    bArr84[3] = (byte) stGolf7CarBodyStatusInfo.iTemperatureUnit;
                    SendCmdLstToCanbus(bArr84);
                }
                break;
            case 58:
                if (!z) {
                    stGolf7CarBodyStatusInfo.iVolumeUnit--;
                    if (stGolf7CarBodyStatusInfo.iVolumeUnit < 0) {
                        stGolf7CarBodyStatusInfo.iVolumeUnit = 2;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.iVolumeUnit++;
                    if (stGolf7CarBodyStatusInfo.iVolumeUnit > 2) {
                        stGolf7CarBodyStatusInfo.iVolumeUnit = 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr85 = {-54, 4, 1};
                    bArr85[2] = (byte) (stGolf7CarBodyStatusInfo.iVolumeUnit + 1);
                    sendVWCanData(bArr85);
                } else {
                    byte[] bArr86 = {-58, 2, -109, 1};
                    bArr86[3] = (byte) stGolf7CarBodyStatusInfo.iVolumeUnit;
                    SendCmdLstToCanbus(bArr86);
                }
                break;
            case 59:
                if (!z) {
                    stGolf7CarBodyStatusInfo.iConsumptionUnit--;
                    if (stGolf7CarBodyStatusInfo.iConsumptionUnit < 0) {
                        stGolf7CarBodyStatusInfo.iConsumptionUnit = 3;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.iConsumptionUnit++;
                    if (stGolf7CarBodyStatusInfo.iConsumptionUnit > 3) {
                        stGolf7CarBodyStatusInfo.iConsumptionUnit = 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr87 = {-54, 5, 1};
                    bArr87[2] = (byte) (stGolf7CarBodyStatusInfo.iConsumptionUnit + 1);
                    sendVWCanData(bArr87);
                } else {
                    byte[] bArr88 = {-58, 2, -108, 1};
                    bArr88[3] = (byte) stGolf7CarBodyStatusInfo.iConsumptionUnit;
                    SendCmdLstToCanbus(bArr88);
                }
                break;
            case 60:
                if (!z) {
                    stGolf7CarBodyStatusInfo.iPressureUnit--;
                    if (stGolf7CarBodyStatusInfo.iPressureUnit < 0) {
                        stGolf7CarBodyStatusInfo.iPressureUnit = 2;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.iPressureUnit++;
                    if (stGolf7CarBodyStatusInfo.iPressureUnit > 2) {
                        stGolf7CarBodyStatusInfo.iPressureUnit = 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr89 = {-54, 6, 1};
                    bArr89[2] = (byte) (stGolf7CarBodyStatusInfo.iPressureUnit + 1);
                    sendVWCanData(bArr89);
                } else {
                    byte[] bArr90 = {-58, 2, -107, 1};
                    bArr90[3] = (byte) stGolf7CarBodyStatusInfo.iPressureUnit;
                    SendCmdLstToCanbus(bArr90);
                }
                break;
            case 66:
                showDialog(getString(R.string.lb_restore_factory) + "?", bGolf7Enable ? new byte[]{26, 64} : new byte[]{-58, 2, Golf7CanService.DT_GOLF7_UNIT_INFOR, 1}, null);
                break;
            case 67:
                showDialog(getString(R.string.lb_restore_factory) + getString(R.string.lb_factory_parking_manoeuvring) + "?", bGolf7Enable ? new byte[]{26, 32} : new byte[]{-58, 2, Golf7CanService.CAN_GOLF7_TIMER_INFO, 1}, null);
                break;
            case 68:
                showDialog(getString(R.string.lb_restore_factory) + getString(R.string.lb_factory_light) + "?", bGolf7Enable ? new byte[]{26, 16} : new byte[]{-58, 2, -61, 1}, null);
                break;
            case 69:
                showDialog(getString(R.string.lb_restore_factory) + getString(R.string.lb_factory_mirrors_wipers) + "?", bGolf7Enable ? new byte[]{26, 8} : new byte[]{-58, 2, -60, 1}, null);
                break;
            case 70:
                showDialog(getString(R.string.lb_restore_factory) + getString(R.string.lb_factory_opening_closing) + "?", bGolf7Enable ? new byte[]{26, 4} : new byte[]{-58, 2, -59, 1}, null);
                break;
            case 71:
                showDialog(getString(R.string.lb_restore_factory) + getString(R.string.lb_factory_multifunction_display) + "?", bGolf7Enable ? new byte[]{26, 2} : new byte[]{-58, 2, -58, 1}, null);
                break;
            case 72:
                showDialog(getString(R.string.lb_factory_all_settings) + "?", bGolf7Enable ? new byte[]{26, -128} : new byte[]{-58, 2, EventUtils.MCU_KEY_WAKE_UP, 1}, null);
                break;
            case 74:
                stGolf7CarBodyStatusInfo.bDynamic_Light_Assist = !stGolf7CarBodyStatusInfo.bDynamic_Light_Assist;
                if (bGolf7Enable) {
                    byte[] bArr91 = {109, 1, 0};
                    bArr91[2] = stGolf7CarBodyStatusInfo.bDynamic_Light_Assist ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr91);
                } else {
                    byte[] bArr92 = {-58, 2, 90, 1};
                    bArr92[3] = stGolf7CarBodyStatusInfo.bDynamic_Light_Assist ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr92);
                }
                break;
            case 75:
                stGolf7CarBodyStatusInfo.bDynamic_Bend_Light = !stGolf7CarBodyStatusInfo.bDynamic_Bend_Light;
                if (bGolf7Enable) {
                    byte[] bArr93 = {109, 2, 0};
                    bArr93[2] = stGolf7CarBodyStatusInfo.bDynamic_Bend_Light ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr93);
                } else {
                    byte[] bArr94 = {-58, 2, 89, 1};
                    bArr94[3] = stGolf7CarBodyStatusInfo.bDynamic_Bend_Light ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr94);
                }
                break;
            case 76:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byAmbient_lighting_color = (byte) (stGolf7CarBodyStatusInfo.byAmbient_lighting_color - 1);
                    if (stGolf7CarBodyStatusInfo.byAmbient_lighting_color < 0) {
                        stGolf7CarBodyStatusInfo.byAmbient_lighting_color = (byte) 3;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byAmbient_lighting_color = (byte) (stGolf7CarBodyStatusInfo.byAmbient_lighting_color + 1);
                    if (stGolf7CarBodyStatusInfo.byAmbient_lighting_color > 3) {
                        stGolf7CarBodyStatusInfo.byAmbient_lighting_color = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr95 = {109, 12, 0};
                    bArr95[2] = stGolf7CarBodyStatusInfo.byAmbient_lighting_color;
                    sendVWCanData(bArr95);
                } else {
                    byte[] bArr96 = {-58, 2, 94, 1};
                    bArr96[3] = stGolf7CarBodyStatusInfo.byAmbient_lighting_color;
                    SendCmdLstToCanbus(bArr96);
                }
                break;
            case 77:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byMood_lighting = (byte) (stGolf7CarBodyStatusInfo.byMood_lighting - 10);
                    if (stGolf7CarBodyStatusInfo.byMood_lighting < 0) {
                        stGolf7CarBodyStatusInfo.byMood_lighting = (byte) 100;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byMood_lighting = (byte) (stGolf7CarBodyStatusInfo.byMood_lighting + 10);
                    if (stGolf7CarBodyStatusInfo.byMood_lighting > 100) {
                        stGolf7CarBodyStatusInfo.byMood_lighting = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr97 = {109, 13, 0};
                    bArr97[2] = stGolf7CarBodyStatusInfo.byMood_lighting;
                    sendVWCanData(bArr97);
                } else {
                    byte[] bArr98 = {-58, 2, 91, 1};
                    bArr98[3] = stGolf7CarBodyStatusInfo.byMood_lighting;
                    SendCmdLstToCanbus(bArr98);
                }
                break;
            case 78:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment = (byte) (stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment - 10);
                    if (stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment < 0) {
                        stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment = (byte) 100;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment = (byte) (stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment + 10);
                    if (stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment > 100) {
                        stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment = (byte) 0;
                    }
                }
                if (bGolf7Enable) {
                    byte[] bArr99 = {109, 14, 0};
                    bArr99[2] = stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment;
                    sendVWCanData(bArr99);
                } else {
                    byte[] bArr100 = {-58, 2, 92, 1};
                    bArr100[3] = stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment;
                    SendCmdLstToCanbus(bArr100);
                }
                break;
            case 80:
                stGolf7CarBodyStatusInfo.bParking_inside_the_car = !stGolf7CarBodyStatusInfo.bParking_inside_the_car;
                if (bGolf7Enable) {
                    byte[] bArr101 = {110, 3, 0};
                    bArr101[2] = stGolf7CarBodyStatusInfo.bParking_inside_the_car ? (byte) 1 : (byte) 0;
                    sendVWCanData(bArr101);
                } else {
                    byte[] bArr102 = {-58, 2, 100, 1};
                    bArr102[3] = stGolf7CarBodyStatusInfo.bParking_inside_the_car ? (byte) 1 : (byte) 0;
                    SendCmdLstToCanbus(bArr102);
                }
                break;
            case 81:
                if (!z) {
                    stGolf7CarBodyStatusInfo.byLang = (byte) 23;
                    if (bGolf7Enable) {
                        byte[] bArr103 = {-102, 1, 0};
                        bArr103[2] = 2;
                        sendVWCanData(bArr103);
                    } else {
                        byte[] bArr104 = {-58, 2, 0, 1};
                        bArr104[3] = 23;
                        SendCmdLstToCanbus(bArr104);
                    }
                } else {
                    stGolf7CarBodyStatusInfo.byLang = (byte) 1;
                    if (bGolf7Enable) {
                        byte[] bArr105 = {-102, 1, 0};
                        bArr105[2] = 1;
                        sendVWCanData(bArr105);
                    } else {
                        byte[] bArr106 = {-58, 2, 0, 1};
                        bArr106[3] = 1;
                        SendCmdLstToCanbus(bArr106);
                    }
                }
                break;
        }
    }

    public void showDialog(String message, final byte[] positiveData, final byte[] negativeData) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity(), (getActivity().getResources().getConfiguration().uiMode & 48) == 32 ? 2 : 3);
        builder.setMessage(message);
        builder.setPositiveButton(R.string.lb_yes, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.FragmentGolf7Set.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (positiveData == null) {
                    return;
                }
                if (FragmentGolf7Set.bGolf7Enable) {
                    FragmentGolf7Set.this.sendVWCanData(positiveData);
                } else {
                    FragmentGolf7Set.this.SendCmdLstToCanbus(positiveData);
                }
            }
        });
        builder.setNegativeButton(R.string.lb_no, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.FragmentGolf7Set.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (negativeData == null || FragmentGolf7Set.bGolf7Enable) {
                    return;
                }
                FragmentGolf7Set.this.SendCmdLstToCanbus(negativeData);
            }
        });
        setSysWndInTopState(builder.show(), 100);
    }

    public void setSysWndInTopState(Dialog v, int... extraParams) {
        Window window = v.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setGravity(17);
        window.setAttributes(attributes);
    }

    private void showTime() {
        if (this.mApp == null) {
            return;
        }
        final Calendar calendar = Calendar.getInstance();
        this.year = calendar.get(1);
        this.monthOfYear = calendar.get(2);
        this.dayOfMonth = calendar.get(5);
        this.hourOfDay = calendar.get(11);
        this.minute = calendar.get(12);
        TimePickerDialog timePickerDialog = new TimePickerDialog(getActivity(), (getActivity().getResources().getConfiguration().uiMode & 48) == 32 ? 2 : 3, new TimePickerDialog.OnTimeSetListener() { // from class: com.szchoiceway.canbus.DaZhong.FragmentGolf7Set.5
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public void onTimeSet(TimePicker view, int hourOfDay, int minute) {
                calendar.set(11, hourOfDay);
                calendar.set(12, minute);
                calendar.set(1, FragmentGolf7Set.this.year);
                calendar.set(2, FragmentGolf7Set.this.monthOfYear);
                calendar.set(5, FragmentGolf7Set.this.dayOfMonth);
                long timeInMillis = calendar.getTimeInMillis();
                if (timeInMillis / 1000 < 2147483647L) {
                    SystemClock.setCurrentTimeMillis(timeInMillis);
                }
            }
        }, this.hourOfDay, this.minute, stGolf7TimerInfo.i24HourMode == 0);
        setSysWndInTopState(timePickerDialog, new int[0]);
        timePickerDialog.show();
    }

    private void showSelectDateDia() {
        if (this.mApp == null) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        this.year = calendar.get(1);
        this.monthOfYear = calendar.get(2);
        this.dayOfMonth = calendar.get(5);
        this.hourOfDay = calendar.get(11);
        this.minute = calendar.get(12);
        this.isecond = calendar.get(13);
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity(), (getActivity().getResources().getConfiguration().uiMode & 48) == 32 ? 2 : 3);
        builder.setTitle(getString(R.string.lb_format));
        builder.setIcon(android.R.drawable.ic_dialog_info);
        builder.setSingleChoiceItems(new String[]{getString(R.string.lb_dmy), getString(R.string.lb_ymd), getString(R.string.lb_mdy)}, stGolf7TimerInfo.iFormat, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.FragmentGolf7Set.6
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                if (FragmentGolf7Set.bGolf7Enable) {
                    byte[] bArr = {-53, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};
                    bArr[2] = (byte) FragmentGolf7Set.this.hourOfDay;
                    bArr[3] = (byte) FragmentGolf7Set.this.minute;
                    bArr[4] = 0;
                    bArr[5] = 0;
                    if (DateFormat.is24HourFormat(FragmentGolf7Set.this.mApp)) {
                        bArr[6] = 1;
                    } else {
                        bArr[6] = 0;
                    }
                    bArr[7] = (byte) ((FragmentGolf7Set.this.year - 2000) & 255);
                    bArr[8] = (byte) FragmentGolf7Set.this.monthOfYear;
                    bArr[9] = (byte) FragmentGolf7Set.this.dayOfMonth;
                    if (which == 0) {
                        stGolf7TimerInfo stgolf7timerinfo = FragmentGolf7Set.m_Golf7TimerInfo;
                        stGolf7TimerInfo.iFormat = 0;
                        bArr[10] = 1;
                    } else if (which == 1) {
                        stGolf7TimerInfo stgolf7timerinfo2 = FragmentGolf7Set.m_Golf7TimerInfo;
                        stGolf7TimerInfo.iFormat = 1;
                        bArr[10] = 2;
                    }
                    if (which == 2) {
                        stGolf7TimerInfo stgolf7timerinfo3 = FragmentGolf7Set.m_Golf7TimerInfo;
                        stGolf7TimerInfo.iFormat = 2;
                        bArr[10] = 3;
                    }
                    FragmentGolf7Set.this.sendVWCanData(bArr);
                    FragmentGolf7Set.this.OnRefreshSetDataInfor();
                } else {
                    byte[] bArr2 = {-90, 7, 0, 0, 0, 0, 0, 0, 1};
                    bArr2[2] = (byte) ((FragmentGolf7Set.this.year - 2000) & 255);
                    bArr2[3] = (byte) FragmentGolf7Set.this.monthOfYear;
                    bArr2[4] = (byte) FragmentGolf7Set.this.dayOfMonth;
                    bArr2[5] = (byte) FragmentGolf7Set.this.hourOfDay;
                    bArr2[6] = (byte) FragmentGolf7Set.this.minute;
                    bArr2[7] = (byte) FragmentGolf7Set.this.isecond;
                    if (which == 0) {
                        stGolf7TimerInfo stgolf7timerinfo4 = FragmentGolf7Set.m_Golf7TimerInfo;
                        stGolf7TimerInfo.iFormat = 0;
                        bArr2[8] = 0;
                    } else if (which == 1) {
                        stGolf7TimerInfo stgolf7timerinfo5 = FragmentGolf7Set.m_Golf7TimerInfo;
                        stGolf7TimerInfo.iFormat = 1;
                        bArr2[8] = 1;
                    }
                    if (which == 2) {
                        stGolf7TimerInfo stgolf7timerinfo6 = FragmentGolf7Set.m_Golf7TimerInfo;
                        stGolf7TimerInfo.iFormat = 2;
                        bArr2[8] = 2;
                    }
                    FragmentGolf7Set.this.SendCmdLstToCanbus(bArr2);
                    FragmentGolf7Set.this.OnRefreshSetDataInfor();
                }
                dialog.dismiss();
            }
        });
        builder.setNegativeButton(getString(R.string.lb_no), (DialogInterface.OnClickListener) null);
        setSysWndInTopState(builder.show(), new int[0]);
    }
}
