package com.szchoiceway.canbus.DaZhong;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.szchoiceway.canbus.FengTian.stBasicInfo;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.widget.CustomCanbusItemView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTuRuiConsole extends FragmentCanBase implements View.OnClickListener, CustomCanbusItemView.OnCustomerItemClickListener {
    public static final String TAG = "FragmentTuRuiConsole";
    public static stGolf7CarBodyStatusInfo m_stCarBodyStatusInfo = new stGolf7CarBodyStatusInfo();
    public static stServiceInfo m_stServiceInfo = new stServiceInfo();
    private View mView = null;
    private boolean mInitVar = false;
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.FragmentTuRuiConsole.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentTuRuiConsole.this.GetstBasicInfo();
            FragmentTuRuiConsole.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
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
        sendQToCan((byte) 65, (byte) 0);
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.FragmentTuRuiConsole.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentTuRuiConsole.TAG, "Thread run");
                    FragmentTuRuiConsole.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_turui_console, (ViewGroup) null, false);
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
        int[] iArr = {R.id.item1, R.id.item2, R.id.item3, R.id.item4, R.id.item5, R.id.item6, R.id.item7, R.id.item8, R.id.item9, R.id.item10, R.id.item11, R.id.item12, R.id.item13, R.id.item14, R.id.item15, R.id.item16, R.id.item17, R.id.item18, R.id.item19, R.id.item20, R.id.item21, R.id.item22, R.id.item23, R.id.item24, R.id.item25, R.id.item26, R.id.item27, R.id.item28, R.id.item29, R.id.item30, R.id.item31, R.id.item32, R.id.item33, R.id.item34, R.id.item35};
        for (int i = 0; i < 35; i++) {
            CustomCanbusItemView customCanbusItemView = (CustomCanbusItemView) view.findViewById(iArr[i]);
            if (customCanbusItemView != null) {
                customCanbusItemView.setOnCustomerItemClickListener(this);
            }
        }
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onLeftButtonClick(View view) {
        byte[] bArr = {-58, 2, 1, 0};
        int id = view.getId();
        switch (id) {
            case R.id.item1 /* -1609953734 */:
                bArr[2] = 32;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item10 /* -1609953733 */:
                bArr[2] = 89;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item11 /* -1609953732 */:
                bArr[2] = 102;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item12 /* -1609953731 */:
                bArr[2] = 103;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item13 /* -1609953730 */:
                bArr[2] = 104;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item14 /* -1609953729 */:
                bArr[2] = 114;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item15 /* -1609953728 */:
                bArr[2] = 100;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item16 /* -1609953727 */:
                stGolf7CarBodyStatusInfo.byDoor_unlocking = (byte) (stGolf7CarBodyStatusInfo.byDoor_unlocking - 1);
                if (stGolf7CarBodyStatusInfo.byDoor_unlocking < 0) {
                    stGolf7CarBodyStatusInfo.byDoor_unlocking = (byte) 0;
                }
                bArr[2] = 113;
                bArr[3] = stGolf7CarBodyStatusInfo.byDoor_unlocking;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item17 /* -1609953726 */:
                bArr[2] = 116;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item18 /* -1609953725 */:
                bArr[2] = 64;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item19 /* -1609953724 */:
                stGolf7CarBodyStatusInfo.byFrontvolume = (byte) (stGolf7CarBodyStatusInfo.byFrontvolume - 1);
                if (stGolf7CarBodyStatusInfo.byFrontvolume < 1) {
                    stGolf7CarBodyStatusInfo.byFrontvolume = (byte) 1;
                }
                bArr[2] = 65;
                bArr[3] = stGolf7CarBodyStatusInfo.byFrontvolume;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item2 /* -1609953723 */:
                if (stGolf7CarBodyStatusInfo.iSpeedUnit == 0) {
                    stGolf7CarBodyStatusInfo.iSpeed -= 10;
                    if (stGolf7CarBodyStatusInfo.iSpeed < 30) {
                        stGolf7CarBodyStatusInfo.iSpeed = 30;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.iSpeed -= 5;
                    if (stGolf7CarBodyStatusInfo.iSpeed < 20) {
                        stGolf7CarBodyStatusInfo.iSpeed = 20;
                    }
                }
                bArr[2] = 33;
                bArr[3] = (byte) stGolf7CarBodyStatusInfo.iSpeed;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item20 /* -1609953722 */:
                stGolf7CarBodyStatusInfo.byFronttonesetting = (byte) (stGolf7CarBodyStatusInfo.byFronttonesetting - 1);
                if (stGolf7CarBodyStatusInfo.byFronttonesetting < 1) {
                    stGolf7CarBodyStatusInfo.byFronttonesetting = (byte) 1;
                }
                bArr[2] = 66;
                bArr[3] = stGolf7CarBodyStatusInfo.byFronttonesetting;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item21 /* -1609953721 */:
                stGolf7CarBodyStatusInfo.byRearvolume = (byte) (stGolf7CarBodyStatusInfo.byRearvolume - 1);
                if (stGolf7CarBodyStatusInfo.byRearvolume < 1) {
                    stGolf7CarBodyStatusInfo.byRearvolume = (byte) 1;
                }
                bArr[2] = 67;
                bArr[3] = stGolf7CarBodyStatusInfo.byRearvolume;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item22 /* -1609953720 */:
                stGolf7CarBodyStatusInfo.byReartonesetting = (byte) (stGolf7CarBodyStatusInfo.byReartonesetting - 1);
                if (stGolf7CarBodyStatusInfo.byReartonesetting < 1) {
                    stGolf7CarBodyStatusInfo.byReartonesetting = (byte) 1;
                }
                bArr[2] = 68;
                bArr[3] = stGolf7CarBodyStatusInfo.byReartonesetting;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item23 /* -1609953719 */:
                bArr[2] = -112;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item24 /* -1609953718 */:
                bArr[2] = -111;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item25 /* -1609953717 */:
                bArr[2] = -110;
                bArr[3] = 0;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item26 /* -1609953716 */:
                stGolf7CarBodyStatusInfo.iVolumeUnit--;
                if (stGolf7CarBodyStatusInfo.iVolumeUnit < 0) {
                    stGolf7CarBodyStatusInfo.iVolumeUnit = 0;
                }
                bArr[2] = -109;
                bArr[3] = (byte) stGolf7CarBodyStatusInfo.iVolumeUnit;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item27 /* -1609953715 */:
                stGolf7CarBodyStatusInfo.iConsumptionUnit--;
                if (stGolf7CarBodyStatusInfo.iConsumptionUnit < 0) {
                    stGolf7CarBodyStatusInfo.iConsumptionUnit = 0;
                }
                bArr[2] = -108;
                bArr[3] = (byte) stGolf7CarBodyStatusInfo.iConsumptionUnit;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item28 /* -1609953714 */:
                stGolf7CarBodyStatusInfo.iPressureUnit--;
                if (stGolf7CarBodyStatusInfo.iPressureUnit < 0) {
                    stGolf7CarBodyStatusInfo.iPressureUnit = 0;
                }
                bArr[2] = -107;
                bArr[3] = (byte) stGolf7CarBodyStatusInfo.iPressureUnit;
                SendCmdLstToCanbus(bArr);
                break;
            default:
                switch (id) {
                    case R.id.item4 /* -1609953705 */:
                        bArr[2] = EventUtils.MCU_KEY_RAIDO_BND;
                        bArr[3] = 0;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.item5 /* -1609953704 */:
                        stGolf7CarBodyStatusInfo.byFootwell_light = (byte) (stGolf7CarBodyStatusInfo.byFootwell_light - 10);
                        if (stGolf7CarBodyStatusInfo.byFootwell_light < 0) {
                            stGolf7CarBodyStatusInfo.byFootwell_light = (byte) 0;
                        }
                        bArr[2] = 88;
                        bArr[3] = stGolf7CarBodyStatusInfo.byFootwell_light;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.item6 /* -1609953703 */:
                        stGolf7CarBodyStatusInfo.byComing_home_function = (byte) (stGolf7CarBodyStatusInfo.byComing_home_function - 5);
                        if (stGolf7CarBodyStatusInfo.byComing_home_function < 0) {
                            stGolf7CarBodyStatusInfo.byComing_home_function = (byte) 0;
                        }
                        bArr[2] = 84;
                        bArr[3] = stGolf7CarBodyStatusInfo.byComing_home_function;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.item7 /* -1609953702 */:
                        stGolf7CarBodyStatusInfo.byLeaving_home_Function = (byte) (stGolf7CarBodyStatusInfo.byLeaving_home_Function + 5);
                        if (stGolf7CarBodyStatusInfo.byLeaving_home_Function < 0) {
                            stGolf7CarBodyStatusInfo.byLeaving_home_Function = (byte) 0;
                        }
                        bArr[2] = 85;
                        bArr[3] = stGolf7CarBodyStatusInfo.byLeaving_home_Function;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.item8 /* -1609953701 */:
                        stGolf7CarBodyStatusInfo.byDoor_ambient_light = (byte) (stGolf7CarBodyStatusInfo.byDoor_ambient_light - 10);
                        if (stGolf7CarBodyStatusInfo.byDoor_ambient_light < 0) {
                            stGolf7CarBodyStatusInfo.byDoor_ambient_light = (byte) 0;
                        }
                        bArr[2] = 87;
                        bArr[3] = stGolf7CarBodyStatusInfo.byDoor_ambient_light;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.item9 /* -1609953700 */:
                        bArr[2] = 86;
                        bArr[3] = 0;
                        SendCmdLstToCanbus(bArr);
                        break;
                }
                break;
        }
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onRightButtonClick(View view) {
        byte[] bArr = {-58, 2, 1, 0};
        int id = view.getId();
        switch (id) {
            case R.id.item1 /* -1609953734 */:
                bArr[2] = 32;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item10 /* -1609953733 */:
                bArr[2] = 89;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item11 /* -1609953732 */:
                bArr[2] = 102;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item12 /* -1609953731 */:
                bArr[2] = 103;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item13 /* -1609953730 */:
                bArr[2] = 104;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item14 /* -1609953729 */:
                bArr[2] = 114;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item15 /* -1609953728 */:
                bArr[2] = 100;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item16 /* -1609953727 */:
                stGolf7CarBodyStatusInfo.byDoor_unlocking = (byte) (stGolf7CarBodyStatusInfo.byDoor_unlocking + 1);
                if (stGolf7CarBodyStatusInfo.byDoor_unlocking > 2) {
                    stGolf7CarBodyStatusInfo.byDoor_unlocking = (byte) 2;
                }
                bArr[2] = 113;
                bArr[3] = stGolf7CarBodyStatusInfo.byDoor_unlocking;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item17 /* -1609953726 */:
                bArr[2] = 116;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item18 /* -1609953725 */:
                bArr[2] = 64;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item19 /* -1609953724 */:
                stGolf7CarBodyStatusInfo.byFrontvolume = (byte) (stGolf7CarBodyStatusInfo.byFrontvolume + 1);
                if (stGolf7CarBodyStatusInfo.byFrontvolume > 9) {
                    stGolf7CarBodyStatusInfo.byFrontvolume = (byte) 9;
                }
                bArr[2] = 65;
                bArr[3] = stGolf7CarBodyStatusInfo.byFrontvolume;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item2 /* -1609953723 */:
                if (stGolf7CarBodyStatusInfo.iSpeedUnit == 0) {
                    stGolf7CarBodyStatusInfo.iSpeed += 10;
                    if (stGolf7CarBodyStatusInfo.iSpeed > 240) {
                        stGolf7CarBodyStatusInfo.iSpeed = EventUtils.CARTYPE_Cruiser_100_LO;
                    }
                } else {
                    stGolf7CarBodyStatusInfo.iSpeed += 5;
                    if (stGolf7CarBodyStatusInfo.iSpeed > 150) {
                        stGolf7CarBodyStatusInfo.iSpeed = EventUtils.CARTYPE_ZHIPAO;
                    }
                }
                bArr[2] = 33;
                bArr[3] = (byte) stGolf7CarBodyStatusInfo.iSpeed;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item20 /* -1609953722 */:
                stGolf7CarBodyStatusInfo.byFronttonesetting = (byte) (stGolf7CarBodyStatusInfo.byFronttonesetting + 1);
                if (stGolf7CarBodyStatusInfo.byFronttonesetting > 9) {
                    stGolf7CarBodyStatusInfo.byFronttonesetting = (byte) 9;
                }
                bArr[2] = 66;
                bArr[3] = stGolf7CarBodyStatusInfo.byFronttonesetting;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item21 /* -1609953721 */:
                stGolf7CarBodyStatusInfo.byRearvolume = (byte) (stGolf7CarBodyStatusInfo.byRearvolume + 1);
                if (stGolf7CarBodyStatusInfo.byRearvolume > 9) {
                    stGolf7CarBodyStatusInfo.byRearvolume = (byte) 9;
                }
                bArr[2] = 67;
                bArr[3] = stGolf7CarBodyStatusInfo.byRearvolume;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item22 /* -1609953720 */:
                stGolf7CarBodyStatusInfo.byReartonesetting = (byte) (stGolf7CarBodyStatusInfo.byReartonesetting + 1);
                if (stGolf7CarBodyStatusInfo.byReartonesetting > 9) {
                    stGolf7CarBodyStatusInfo.byReartonesetting = (byte) 9;
                }
                bArr[2] = 68;
                bArr[3] = stGolf7CarBodyStatusInfo.byReartonesetting;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item23 /* -1609953719 */:
                bArr[2] = -112;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item24 /* -1609953718 */:
                bArr[2] = -111;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item25 /* -1609953717 */:
                bArr[2] = -110;
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item26 /* -1609953716 */:
                stGolf7CarBodyStatusInfo.iVolumeUnit++;
                if (stGolf7CarBodyStatusInfo.iVolumeUnit > 2) {
                    stGolf7CarBodyStatusInfo.iVolumeUnit = 2;
                }
                bArr[2] = -109;
                bArr[3] = (byte) stGolf7CarBodyStatusInfo.iVolumeUnit;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item27 /* -1609953715 */:
                stGolf7CarBodyStatusInfo.iConsumptionUnit++;
                if (stGolf7CarBodyStatusInfo.iConsumptionUnit > 3) {
                    stGolf7CarBodyStatusInfo.iConsumptionUnit = 3;
                }
                bArr[2] = -108;
                bArr[3] = (byte) stGolf7CarBodyStatusInfo.iConsumptionUnit;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item28 /* -1609953714 */:
                stGolf7CarBodyStatusInfo.iPressureUnit++;
                if (stGolf7CarBodyStatusInfo.iPressureUnit > 2) {
                    stGolf7CarBodyStatusInfo.iPressureUnit = 2;
                }
                bArr[2] = -107;
                bArr[3] = (byte) stGolf7CarBodyStatusInfo.iPressureUnit;
                SendCmdLstToCanbus(bArr);
                break;
            default:
                switch (id) {
                    case R.id.item4 /* -1609953705 */:
                        bArr[2] = EventUtils.MCU_KEY_RAIDO_BND;
                        bArr[3] = 1;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.item5 /* -1609953704 */:
                        stGolf7CarBodyStatusInfo.byFootwell_light = (byte) (stGolf7CarBodyStatusInfo.byFootwell_light + 10);
                        if (stGolf7CarBodyStatusInfo.byFootwell_light > 100) {
                            stGolf7CarBodyStatusInfo.byFootwell_light = (byte) 100;
                        }
                        bArr[2] = 88;
                        bArr[3] = stGolf7CarBodyStatusInfo.byFootwell_light;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.item6 /* -1609953703 */:
                        stGolf7CarBodyStatusInfo.byComing_home_function = (byte) (stGolf7CarBodyStatusInfo.byComing_home_function + 5);
                        if (stGolf7CarBodyStatusInfo.byComing_home_function > 30) {
                            stGolf7CarBodyStatusInfo.byComing_home_function = (byte) 30;
                        }
                        bArr[2] = 84;
                        bArr[3] = stGolf7CarBodyStatusInfo.byComing_home_function;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.item7 /* -1609953702 */:
                        stGolf7CarBodyStatusInfo.byLeaving_home_Function = (byte) (stGolf7CarBodyStatusInfo.byLeaving_home_Function + 5);
                        if (stGolf7CarBodyStatusInfo.byLeaving_home_Function > 30) {
                            stGolf7CarBodyStatusInfo.byLeaving_home_Function = (byte) 30;
                        }
                        bArr[2] = 85;
                        bArr[3] = stGolf7CarBodyStatusInfo.byLeaving_home_Function;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.item8 /* -1609953701 */:
                        stGolf7CarBodyStatusInfo.byDoor_ambient_light = (byte) (stGolf7CarBodyStatusInfo.byDoor_ambient_light + 10);
                        if (stGolf7CarBodyStatusInfo.byDoor_ambient_light > 100) {
                            stGolf7CarBodyStatusInfo.byDoor_ambient_light = (byte) 100;
                        }
                        bArr[2] = 87;
                        bArr[3] = stGolf7CarBodyStatusInfo.byDoor_ambient_light;
                        SendCmdLstToCanbus(bArr);
                        break;
                    case R.id.item9 /* -1609953700 */:
                        bArr[2] = 86;
                        bArr[3] = 1;
                        SendCmdLstToCanbus(bArr);
                        break;
                }
                break;
        }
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
            if (this.mApp != null && this.mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    this.mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    this.mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        CustomCanbusItemView customCanbusItemView;
        if (this.mView == null || getActivity() == null || (customCanbusItemView = (CustomCanbusItemView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        customCanbusItemView.setContentText(TextStr);
    }

    void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        if (this.mView == null || getActivity() == null || (viewFindViewById = this.mView.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String str;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String str2;
        String string14;
        if (stGolf7CarBodyStatusInfo.bSpeedwarningOn) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item1, string);
        if (stGolf7CarBodyStatusInfo.iSpeedUnit == 0) {
            str = stGolf7CarBodyStatusInfo.iSpeed + "km/h";
        } else {
            str = stGolf7CarBodyStatusInfo.iSpeed + "mph";
        }
        WgtSetText(R.id.item2, str);
        if (stGolf7CarBodyStatusInfo.bDaytimeRunningLamps) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item4, string2);
        WgtSetText(R.id.item5, ((int) stGolf7CarBodyStatusInfo.byFootwell_light) + "%");
        if (stGolf7CarBodyStatusInfo.byComing_home_function == 0) {
            string3 = getString(R.string.lb_off);
        } else {
            string3 = ((int) stGolf7CarBodyStatusInfo.byComing_home_function) + "s";
        }
        WgtSetText(R.id.item6, string3);
        if (stGolf7CarBodyStatusInfo.byLeaving_home_Function == 0) {
            string4 = getString(R.string.lb_off);
        } else {
            string4 = ((int) stGolf7CarBodyStatusInfo.byLeaving_home_Function) + "s";
        }
        WgtSetText(R.id.item7, string4);
        WgtSetText(R.id.item8, ((int) stGolf7CarBodyStatusInfo.byDoor_ambient_light) + "%");
        if (stGolf7CarBodyStatusInfo.byTravelmode == 0) {
            string5 = getString(R.string.lb_right_traffic);
        } else {
            string5 = getString(R.string.lb_left_traffic);
        }
        WgtSetText(R.id.item9, string5);
        if (stGolf7CarBodyStatusInfo.bDynamic_Bend_Light) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item10, string6);
        if (stGolf7CarBodyStatusInfo.bFrontWindow) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item11, string7);
        if (stGolf7CarBodyStatusInfo.bRearWindow) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item12, string8);
        if (stGolf7CarBodyStatusInfo.bSlidingWindow) {
            string9 = getString(R.string.lb_on);
        } else {
            string9 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item13, string9);
        if (stGolf7CarBodyStatusInfo.bAutomatic_locking) {
            string10 = getString(R.string.lb_on);
        } else {
            string10 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item14, string10);
        if (stGolf7CarBodyStatusInfo.bFoldedRearviewMirror) {
            string11 = getString(R.string.lb_on);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item15, string11);
        byte b = stGolf7CarBodyStatusInfo.byDoor_unlocking;
        if (b == 0) {
            string11 = getString(R.string.lb_vehicle_side);
        } else if (b == 1) {
            string11 = getString(R.string.lb_single_door);
        } else if (b == 2) {
            string11 = getString(R.string.lb_all_doors);
        }
        WgtSetText(R.id.item16, string11);
        if (stGolf7CarBodyStatusInfo.bInductionRearTrunk) {
            string12 = getString(R.string.lb_on);
        } else {
            string12 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item17, string12);
        if (stGolf7CarBodyStatusInfo.bActivateautomaticallyOn) {
            string13 = getString(R.string.lb_on);
        } else {
            string13 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item18, string13);
        WgtSetText(R.id.item19, ((int) stGolf7CarBodyStatusInfo.byFrontvolume) + "");
        WgtSetText(R.id.item20, ((int) stGolf7CarBodyStatusInfo.byFronttonesetting) + "");
        WgtSetText(R.id.item21, ((int) stGolf7CarBodyStatusInfo.byRearvolume) + "");
        WgtSetText(R.id.item22, ((int) stGolf7CarBodyStatusInfo.byReartonesetting) + "");
        String str3 = "km";
        String str4 = "mi";
        WgtSetText(R.id.item23, stGolf7CarBodyStatusInfo.iDistanceUnit == 0 ? "km" : "mi");
        WgtSetText(R.id.item24, stGolf7CarBodyStatusInfo.iSpeedUnit != 0 ? "mph" : "km/h");
        WgtSetText(R.id.item25, stGolf7CarBodyStatusInfo.iTemperatureUnit == 0 ? "℃" : "℉");
        if (stGolf7CarBodyStatusInfo.iVolumeUnit == 0) {
            str2 = "L";
        } else {
            str2 = stGolf7CarBodyStatusInfo.iVolumeUnit == 1 ? "gal(UK)" : "gal(US)";
        }
        WgtSetText(R.id.item26, str2);
        int i = stGolf7CarBodyStatusInfo.iConsumptionUnit;
        if (i == 0) {
            str2 = "mpg(UK)";
        } else if (i == 1) {
            str2 = "L/100km";
        } else if (i == 2) {
            str2 = "mpg(US)";
        } else if (i == 3) {
            str2 = "km/L";
        }
        WgtSetText(R.id.item27, str2);
        int i2 = stGolf7CarBodyStatusInfo.iPressureUnit;
        if (i2 == 0) {
            str2 = "bar";
        } else if (i2 == 1) {
            str2 = "pai";
        } else if (i2 == 2) {
            str2 = "kPa";
        }
        WgtSetText(R.id.item28, str2);
        byte b2 = stServiceInfo.byVolkswageninspectionDaysMode;
        String str5 = "--";
        if (b2 == 0) {
            str2 = "--";
        } else if (b2 == 1) {
            str2 = getString(R.string.lbl_qx30_Remaining_days) + stServiceInfo.iVolkswageninspectionDays + "days";
        } else if (b2 == 2) {
            str2 = getString(R.string.lbl_qx30_Days_Overdue) + stServiceInfo.iVolkswageninspectionDays + "days";
        }
        WgtSetText(R.id.item29, str2);
        String str6 = stServiceInfo.byVolkswageninspectionDistanceUnit == 0 ? "km" : "mi";
        String str7 = str6;
        WgtSetText(R.id.item30, str6);
        byte b3 = stServiceInfo.byVolkswageninspectionDistanceMode;
        if (b3 == 0) {
            str6 = "--";
        } else if (b3 == 1) {
            str6 = getString(R.string.lbl_Remaining) + ":" + stServiceInfo.iVolkswageninspectionDistance + str7;
        } else if (b3 == 2) {
            str6 = getString(R.string.lbl_Overdue) + ":" + stServiceInfo.iVolkswageninspectionDistance + str7;
        }
        WgtSetText(R.id.item31, str6);
        byte b4 = stServiceInfo.byOil_change_service_DaysMode;
        if (b4 == 0) {
            str6 = "--";
        } else if (b4 == 1) {
            str6 = getString(R.string.lbl_qx30_Remaining_days) + stServiceInfo.iOil_change_service_Days + "days";
        } else if (b4 == 2) {
            str6 = getString(R.string.lbl_qx30_Days_Overdue) + stServiceInfo.iOil_change_service_Days + "days";
        }
        WgtSetText(R.id.item32, str6);
        if (stServiceInfo.byOil_change_service_DistanceUnit == 0) {
            str4 = "km";
        } else {
            str3 = "mi";
        }
        WgtSetText(R.id.item33, str3);
        byte b5 = stServiceInfo.byOil_change_service_DistanceMode;
        if (b5 != 0) {
            if (b5 == 1) {
                str5 = getString(R.string.lbl_Remaining) + ":" + stServiceInfo.iOil_change_service_Distance + str4;
            } else {
                str5 = b5 != 2 ? str3 : getString(R.string.lbl_Overdue) + ":" + stServiceInfo.iOil_change_service_Distance + str4;
            }
        }
        WgtSetText(R.id.item34, str5);
        if (stServiceInfo.bMaintenance_position) {
            string14 = getString(R.string.lb_on);
        } else {
            string14 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.item35, string14);
    }
}
