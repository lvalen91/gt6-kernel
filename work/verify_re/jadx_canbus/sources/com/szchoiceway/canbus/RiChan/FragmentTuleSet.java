package com.szchoiceway.canbus.RiChan;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.opensource.svgaplayer.BuildConfig;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTuleSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentTuleSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private LinearLayout GTR = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentTuleSet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentTuleSet.this.GetstBasicInfo();
            FragmentTuleSet.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 108, (byte) 0);
        sendQToCan((byte) 109, (byte) 0);
        sendQToCan((byte) 112, (byte) 0);
        sendQToCan((byte) 113, (byte) 0);
        sendQToCan((byte) 114, (byte) 0);
        sendQToCan((byte) -47, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mAirSupplierID == 14 && (this.mCarType == 28 || this.mCarType == 29)) {
            this.mView = inflater.inflate(R.layout.fragment_xtrail_set_rzc, (ViewGroup) null, false);
        } else {
            this.mView = inflater.inflate(R.layout.fragment_tule_set, (ViewGroup) null, false);
        }
        return this.mView;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LinearLayout linearLayout;
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.GTR = (LinearLayout) getActivity().findViewById(R.id.GTR);
        if (this.mLogoType != 338 && (linearLayout = this.GTR) != null) {
            linearLayout.setVisibility(8);
        }
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnNext_ZhongkongSet10, R.id.BtnPrev_ZhongkongSet11, R.id.BtnNext_ZhongkongSet11, R.id.BtnPrev_ZhongkongSet12, R.id.BtnNext_ZhongkongSet12, R.id.BtnPrev_ZhongkongSet13, R.id.BtnNext_ZhongkongSet13, R.id.BtnPrev_ZhongkongSet14, R.id.BtnNext_ZhongkongSet14, R.id.BtnPrev_ZhongkongSet15, R.id.BtnNext_ZhongkongSet15, R.id.BtnPrev_ZhongkongSet16, R.id.BtnNext_ZhongkongSet16, R.id.BtnPrev_ZhongkongSet17, R.id.BtnNext_ZhongkongSet17, R.id.BtnPrev_ZhongkongSet18, R.id.BtnNext_ZhongkongSet18, R.id.BtnPrev_ZhongkongSet19, R.id.BtnNext_ZhongkongSet19, R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21, R.id.BtnPrev_ZhongkongSet22, R.id.BtnNext_ZhongkongSet22, R.id.BtnPrev_ZhongkongSet23, R.id.BtnNext_ZhongkongSet23, R.id.BtnPrev_ZhongkongSet24, R.id.BtnNext_ZhongkongSet24, R.id.BtnPrev_ClimateType, R.id.BtnNext_ClimateType};
        for (int i = 0; i < 52; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        OnRefreshXtrailCarSetInofoRzc();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:45:0x0106  */
    /* JADX WARN: Code duplicated, block: B:46:0x010b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0123  */
    /* JADX WARN: Code duplicated, block: B:50:0x0129  */
    /* JADX WARN: Code duplicated, block: B:51:0x012e  */
    /* JADX WARN: Code duplicated, block: B:58:0x016c  */
    /* JADX WARN: Code duplicated, block: B:59:0x017a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0184  */
    /* JADX WARN: Code duplicated, block: B:61:0x018e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0198  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01de  */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        switch (id) {
            case R.id.BtnNext_ClimateType /* -1609957102 */:
                int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, 0) + 1;
                if (recordInteger > 2) {
                    recordInteger = 2;
                }
                SendCmdLstToCanbus(new byte[]{-30, 2, 0, (byte) recordInteger});
                this.mProvider.updateRecord(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, "" + recordInteger);
                OnRefreshXtrailCarSetInofoRzc();
                break;
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                boolean z = m_stBasicInfo.bAutoInteriorIllumination;
                byte[] bArr = {53, 1, 1};
                bArr[2] = (byte) 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                boolean z2 = m_stBasicInfo.bIntelligentKeyLockUnlock;
                SendCmdLstToCanbus(new byte[]{53, 1, 8});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                SendCmdLstToCanbus(new byte[]{53, 1, 3});
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                SendCmdLstToCanbus(new byte[]{53, 1, 5});
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                boolean z3 = m_stBasicInfo.bParkingSensorDisplay;
                byte[] bArr2 = {52, 1, 1};
                if (this.mAirSupplierID == 15) {
                    bArr2[0] = 57;
                }
                bArr2[2] = (byte) 1;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                byte[] bArr3 = {52, 1, 3};
                if (this.mAirSupplierID == 15) {
                    bArr3[0] = 57;
                }
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.BtnPrev_ClimateType /* -1609956631 */:
                int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, 0) - 1;
                if (recordInteger2 < 0) {
                    recordInteger2 = 0;
                }
                SendCmdLstToCanbus(new byte[]{-30, 2, 0, (byte) recordInteger2});
                this.mProvider.updateRecord(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, recordInteger2 + "");
                OnRefreshXtrailCarSetInofoRzc();
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                SendCmdLstToCanbus(new byte[]{53, 1, 2});
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                SendCmdLstToCanbus(new byte[]{53, 1, 4});
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                byte[] bArr4 = {52, 1, 2};
                if (this.mAirSupplierID == 15) {
                    bArr4[0] = 57;
                }
                SendCmdLstToCanbus(bArr4);
                break;
            default:
                switch (id) {
                    case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                        boolean z4 = m_stBasicInfo.bSpeedSensingWiperInterval;
                        byte[] bArr5 = {53, 1, 6};
                        bArr5[2] = (byte) 6;
                        SendCmdLstToCanbus(bArr5);
                        break;
                    case R.id.BtnNext_ZhongkongSet10 /* -1609956929 */:
                        SendCmdLstToCanbus(new byte[]{54, 1, 2});
                        break;
                    case R.id.BtnNext_ZhongkongSet11 /* -1609956928 */:
                        SendCmdLstToCanbus(new byte[]{54, 1, 3});
                        break;
                    case R.id.BtnNext_ZhongkongSet12 /* -1609956927 */:
                        SendCmdLstToCanbus(new byte[]{54, 1, 5});
                        break;
                    case R.id.BtnNext_ZhongkongSet13 /* -1609956926 */:
                        SendCmdLstToCanbus(new byte[]{54, 1, 7});
                        break;
                    case R.id.BtnNext_ZhongkongSet14 /* -1609956925 */:
                        SendCmdLstToCanbus(new byte[]{55, 1, 1});
                        break;
                    case R.id.BtnNext_ZhongkongSet15 /* -1609956924 */:
                        SendCmdLstToCanbus(new byte[]{55, 1, 2});
                        break;
                    case R.id.BtnNext_ZhongkongSet16 /* -1609956923 */:
                        SendCmdLstToCanbus(new byte[]{55, 1, 3});
                        break;
                    case R.id.BtnNext_ZhongkongSet17 /* -1609956922 */:
                        SendCmdLstToCanbus(new byte[]{55, 1, 4});
                        break;
                    case R.id.BtnNext_ZhongkongSet18 /* -1609956921 */:
                        SendCmdLstToCanbus(new byte[]{55, 1, 5});
                        break;
                    case R.id.BtnNext_ZhongkongSet19 /* -1609956920 */:
                        SendCmdLstToCanbus(new byte[]{55, 1, 6});
                        break;
                    default:
                        switch (id) {
                            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                                boolean z5 = m_stBasicInfo.bSelectiveDoorUnlock;
                                SendCmdLstToCanbus(new byte[]{53, 1, 7});
                                break;
                            case R.id.BtnNext_ZhongkongSet20 /* -1609956917 */:
                                if (m_stBasicInfo.pressure_unit == 2) {
                                    m_stBasicInfo.pressure_unit = 0;
                                } else {
                                    m_stBasicInfo.pressure_unit++;
                                }
                                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 1, (byte) m_stBasicInfo.pressure_unit});
                                break;
                            case R.id.BtnNext_ZhongkongSet21 /* -1609956916 */:
                                if (m_stBasicInfo.temperature_unit == 0) {
                                    m_stBasicInfo.temperature_unit = 1;
                                } else {
                                    m_stBasicInfo.temperature_unit = 0;
                                }
                                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 2, (byte) m_stBasicInfo.temperature_unit});
                                break;
                            case R.id.BtnNext_ZhongkongSet22 /* -1609956915 */:
                                if (m_stBasicInfo.distance_unit == 0) {
                                    m_stBasicInfo.distance_unit = 1;
                                } else {
                                    m_stBasicInfo.distance_unit = 0;
                                }
                                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 3, (byte) m_stBasicInfo.distance_unit});
                                break;
                            case R.id.BtnNext_ZhongkongSet23 /* -1609956914 */:
                                if (m_stBasicInfo.consumption_unit == 2) {
                                    m_stBasicInfo.consumption_unit = 0;
                                } else {
                                    m_stBasicInfo.consumption_unit++;
                                }
                                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 4, (byte) m_stBasicInfo.consumption_unit});
                                break;
                            case R.id.BtnNext_ZhongkongSet24 /* -1609956913 */:
                                if (m_stBasicInfo.speed_unit == 0) {
                                    m_stBasicInfo.speed_unit = 1;
                                } else {
                                    m_stBasicInfo.speed_unit = 0;
                                }
                                SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 5, (byte) m_stBasicInfo.speed_unit});
                                break;
                            default:
                                switch (id) {
                                    case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                                        byte[] bArr6 = {52, 1, 5};
                                        if (this.mAirSupplierID == 15) {
                                            bArr6[0] = 57;
                                        }
                                        SendCmdLstToCanbus(bArr6);
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                                                boolean z6 = m_stBasicInfo.bSpeedSensingWiperInterval;
                                                byte[] bArr7 = {53, 1, 6};
                                                bArr7[2] = (byte) 6;
                                                SendCmdLstToCanbus(bArr7);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet10 /* -1609956464 */:
                                                SendCmdLstToCanbus(new byte[]{54, 1, 2});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet11 /* -1609956463 */:
                                                SendCmdLstToCanbus(new byte[]{54, 1, 3});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet12 /* -1609956462 */:
                                                SendCmdLstToCanbus(new byte[]{54, 1, 4});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet13 /* -1609956461 */:
                                                SendCmdLstToCanbus(new byte[]{54, 1, 6});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet14 /* -1609956460 */:
                                                SendCmdLstToCanbus(new byte[]{55, 1, 1});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet15 /* -1609956459 */:
                                                SendCmdLstToCanbus(new byte[]{55, 1, 2});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet16 /* -1609956458 */:
                                                SendCmdLstToCanbus(new byte[]{55, 1, 3});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet17 /* -1609956457 */:
                                                SendCmdLstToCanbus(new byte[]{55, 1, 4});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet18 /* -1609956456 */:
                                                SendCmdLstToCanbus(new byte[]{55, 1, 5});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet19 /* -1609956455 */:
                                                SendCmdLstToCanbus(new byte[]{55, 1, 6});
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                                                        boolean z7 = m_stBasicInfo.bSelectiveDoorUnlock;
                                                        SendCmdLstToCanbus(new byte[]{53, 1, 7});
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet20 /* -1609956452 */:
                                                        if (m_stBasicInfo.pressure_unit == 0) {
                                                            m_stBasicInfo.pressure_unit = 2;
                                                        } else {
                                                            m_stBasicInfo.pressure_unit--;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 1, (byte) m_stBasicInfo.pressure_unit});
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet21 /* -1609956451 */:
                                                        if (m_stBasicInfo.temperature_unit == 0) {
                                                            m_stBasicInfo.temperature_unit = 1;
                                                        } else {
                                                            m_stBasicInfo.temperature_unit = 0;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 2, (byte) m_stBasicInfo.temperature_unit});
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet22 /* -1609956450 */:
                                                        if (m_stBasicInfo.distance_unit == 0) {
                                                            m_stBasicInfo.distance_unit = 1;
                                                        } else {
                                                            m_stBasicInfo.distance_unit = 0;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 3, (byte) m_stBasicInfo.distance_unit});
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet23 /* -1609956449 */:
                                                        if (m_stBasicInfo.consumption_unit == 0) {
                                                            m_stBasicInfo.consumption_unit = 2;
                                                        } else {
                                                            m_stBasicInfo.consumption_unit--;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 4, (byte) m_stBasicInfo.consumption_unit});
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet24 /* -1609956448 */:
                                                        if (m_stBasicInfo.speed_unit == 0) {
                                                            m_stBasicInfo.speed_unit = 1;
                                                        } else {
                                                            m_stBasicInfo.speed_unit = 0;
                                                        }
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.MCU_KEY_RAIDO_BND, 2, 5, (byte) m_stBasicInfo.speed_unit});
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                                                                byte[] bArr8 = {52, 1, 4};
                                                                if (this.mAirSupplierID == 15) {
                                                                    bArr8[0] = 57;
                                                                }
                                                                SendCmdLstToCanbus(bArr8);
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    case R.id.BtnNext_ZhongkongSet9 /* -1609956850 */:
                                        SendCmdLstToCanbus(new byte[]{54, 1, 1});
                                        break;
                                }
                                break;
                        }
                        break;
                }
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
        m_stBasicInfo = RichanXBSCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        String str;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        if (m_stBasicInfo.bAutoInteriorIllumination) {
            string = getString(R.string.lb_on);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet0, string);
        if (m_stBasicInfo.bSpeedSensingWiperInterval) {
            string2 = getString(R.string.lb_on);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet1, string2);
        if (m_stBasicInfo.bSelectiveDoorUnlock) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet2, string3);
        if (m_stBasicInfo.bIntelligentKeyLockUnlock) {
            string4 = getString(R.string.lb_on);
        } else {
            string4 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet3, string4);
        WgtSetText(R.id.ZhongkongSet4, m_stBasicInfo.iLightSensitivity + "");
        if (m_stBasicInfo.iLightOffdelay == 1) {
            str = "15 S";
        } else if (m_stBasicInfo.iLightOffdelay == 2) {
            str = "30 S";
        } else if (m_stBasicInfo.iLightOffdelay == 3) {
            str = "45 S";
        } else if (m_stBasicInfo.iLightOffdelay == 4) {
            str = "60 S";
        } else if (m_stBasicInfo.iLightOffdelay == 5) {
            str = "90 S";
        } else if (m_stBasicInfo.iLightOffdelay == 6) {
            str = "120 S";
        } else if (m_stBasicInfo.iLightOffdelay == 7) {
            str = "150 S";
        } else {
            str = m_stBasicInfo.iLightOffdelay == 8 ? "180 S" : "0 S";
        }
        WgtSetText(R.id.ZhongkongSet5, str);
        if (m_stBasicInfo.bParkingSensorDisplay) {
            string5 = getString(R.string.lb_on);
        } else {
            string5 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet6, string5);
        WgtSetText(R.id.ZhongkongSet7, m_stBasicInfo.iCornerSensorSensitivity + "");
        WgtSetText(R.id.ZhongkongSet8, m_stBasicInfo.iCentreSensorSensitivity + "");
        if (m_stBasicInfo.bSonar) {
            string6 = getString(R.string.lb_on);
        } else {
            string6 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet9, string6);
        if (m_stBasicInfo.bFRSensorOnly) {
            string7 = getString(R.string.lb_on);
        } else {
            string7 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet10, string7);
        if (m_stBasicInfo.binterruptdisplay) {
            string8 = getString(R.string.lb_on);
        } else {
            string8 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet11, string8);
        if (m_stBasicInfo.isonar_sensitviry == 1) {
            string9 = getString(R.string.lbl_car_tishiqi_1);
        } else if (m_stBasicInfo.isonar_sensitviry == 2) {
            string9 = getString(R.string.lbl_car_tishiqi_2);
        } else if (m_stBasicInfo.isonar_sensitviry == 3) {
            string9 = getString(R.string.lbl_car_tishiqi_3);
        } else {
            string9 = getString(R.string.lbl_car_tishiqi_1);
        }
        WgtSetText(R.id.ZhongkongSet12, string9);
        if (m_stBasicInfo.isonar_volume == 1) {
            string10 = getString(R.string.lbl_car_tishiqi_1);
        } else if (m_stBasicInfo.isonar_volume == 2) {
            string10 = getString(R.string.lbl_car_tishiqi_2);
        } else if (m_stBasicInfo.isonar_volume == 3) {
            string10 = getString(R.string.lbl_car_tishiqi_3);
        } else {
            string10 = getString(R.string.lbl_car_tishiqi_1);
        }
        WgtSetText(R.id.ZhongkongSet13, string10);
        if (m_stBasicInfo.bDistanceControlAssist) {
            string11 = getString(R.string.lb_on);
        } else {
            string11 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet14, string11);
        if (m_stBasicInfo.bLaneDeparturePrevention) {
            string12 = getString(R.string.lb_on);
        } else {
            string12 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet15, string12);
        if (m_stBasicInfo.bBlindSpotIntervention) {
            string13 = getString(R.string.lb_on);
        } else {
            string13 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet16, string13);
        if (m_stBasicInfo.bForwardCollisionWarning) {
            string14 = getString(R.string.lb_on);
        } else {
            string14 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet17, string14);
        if (m_stBasicInfo.bLaneDepartureWarning) {
            string15 = getString(R.string.lb_on);
        } else {
            string15 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet18, string15);
        if (m_stBasicInfo.bBlindSpotWarning) {
            string16 = getString(R.string.lb_on);
        } else {
            string16 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet19, string16);
        if (m_stBasicInfo.pressure_unit == 0) {
            Log.i(TAG, "OnRefreshCarSetInofo: pressure_unit==" + m_stBasicInfo.pressure_unit);
            string16 = "x100kpa";
        } else if (m_stBasicInfo.pressure_unit == 1) {
            string16 = "psi";
        } else if (m_stBasicInfo.pressure_unit == 2) {
            string16 = "bar";
        }
        WgtSetText(R.id.ZhongkongSet20, string16);
        if (m_stBasicInfo.temperature_unit == 0) {
            string16 = "C";
        } else if (m_stBasicInfo.temperature_unit == 1) {
            string16 = "F";
        }
        WgtSetText(R.id.ZhongkongSet21, string16);
        if (m_stBasicInfo.distance_unit == 0) {
            string16 = "km";
        } else if (m_stBasicInfo.distance_unit == 1) {
            string16 = "mile";
        }
        WgtSetText(R.id.ZhongkongSet22, string16);
        if (m_stBasicInfo.consumption_unit == 0) {
            string16 = "km/L";
        } else if (m_stBasicInfo.consumption_unit == 1) {
            string16 = "L/100KM";
        } else if (m_stBasicInfo.consumption_unit == 2) {
            string16 = "MPG";
        }
        WgtSetText(R.id.ZhongkongSet23, string16);
        if (m_stBasicInfo.speed_unit == 0) {
            string16 = "km/h";
        } else if (m_stBasicInfo.speed_unit == 1) {
            string16 = "mph";
        }
        WgtSetText(R.id.ZhongkongSet24, string16);
    }

    private void OnRefreshXtrailCarSetInofoRzc() {
        String str;
        if (this.mAirSupplierID != 14) {
            return;
        }
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SET_LZ_ALPHA_CLIMATE_TYPE_KEY, 0);
        if (recordInteger == 0) {
            str = BuildConfig.VERSION_NAME;
        } else if (recordInteger != 1) {
            str = recordInteger != 2 ? "" : "3.0";
        } else {
            str = "2.0";
        }
        WgtSetText(R.id.TvClimateType, str);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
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
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
