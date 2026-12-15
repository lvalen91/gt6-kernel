package com.szchoiceway.canbus.SanLing;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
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
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentSanlingSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentSanlingSet";
    private View mView = null;
    private boolean mInitVar = false;
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private CarSetModule mModule = new CarSetModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.SanLing.FragmentSanlingSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentSanlingSet.this.GetstBasicInfo();
            FragmentSanlingSet.this.OnRefreshCarSetInofo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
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
        sendQToCan((byte) 64, (byte) 0);
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.SanLing.FragmentSanlingSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentSanlingSet.TAG, "Thread run");
                    FragmentSanlingSet.this.registerReceiver();
                    FragmentSanlingSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_outlander_set_xp, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev0, R.id.BtnNext0, R.id.BtnPrev1, R.id.BtnNext1, R.id.BtnPrev2, R.id.BtnNext2, R.id.BtnPrev3, R.id.BtnNext3, R.id.BtnPrev4, R.id.BtnNext4, R.id.BtnPrev5, R.id.BtnNext5, R.id.BtnPrev6, R.id.BtnNext6, R.id.BtnPrev7, R.id.BtnNext7, R.id.BtnPrev8, R.id.BtnNext8, R.id.BtnPrev9, R.id.BtnNext9, R.id.BtnPrev10, R.id.BtnNext10, R.id.BtnPrev11, R.id.BtnNext11, R.id.BtnPrev12, R.id.BtnNext12, R.id.BtnPrev13, R.id.BtnNext13, R.id.BtnPrev14, R.id.BtnNext14, R.id.BtnPrev15, R.id.BtnNext15, R.id.BtnPrev16, R.id.BtnNext16, R.id.BtnPrev17, R.id.BtnNext17, R.id.BtnPrev18, R.id.BtnNext18, R.id.BtnPrev19, R.id.BtnNext19, R.id.BtnPrev20, R.id.BtnNext20, R.id.BtnPrev21, R.id.BtnNext21, R.id.BtnPrev22, R.id.BtnNext22, R.id.BtnPrev23, R.id.BtnNext23, R.id.BtnPrev24, R.id.BtnNext24, R.id.BtnPrev25, R.id.BtnNext25, R.id.BtnNextReset};
        for (int i = 0; i < 53; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01db  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:113:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:124:0x0232  */
    /* JADX WARN: Code duplicated, block: B:127:0x023a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0274  */
    /* JADX WARN: Code duplicated, block: B:142:0x027c  */
    /* JADX WARN: Code duplicated, block: B:148:0x029f  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:158:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:161:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:167:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:170:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:172:0x030c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0314  */
    /* JADX WARN: Code duplicated, block: B:177:0x0322  */
    /* JADX WARN: Code duplicated, block: B:180:0x032a  */
    /* JADX WARN: Code duplicated, block: B:91:0x019a  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8  */
    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int i;
        int i2;
        int i3;
        int id = v.getId();
        if (id != R.id.BtnNextReset) {
            switch (id) {
                case R.id.BtnNext0 /* -1609957317 */:
                    int i4 = this.m_stBasicInfo.iTurnSignalAnswerback + 1;
                    i = i4 <= 6 ? i4 : 6;
                    byte[] bArr = {-58, 2, 1, 0};
                    bArr[3] = (byte) i;
                    SendCmdLstToCanbus(bArr);
                    break;
                case R.id.BtnNext1 /* -1609957316 */:
                    int i5 = this.m_stBasicInfo.iReUnlockTimeAfterLocking + 1;
                    i2 = i5 <= 2 ? i5 : 2;
                    byte[] bArr2 = {-58, 2, 2, 0};
                    bArr2[3] = (byte) i2;
                    SendCmdLstToCanbus(bArr2);
                    break;
                case R.id.BtnNext10 /* -1609957315 */:
                    int i6 = this.m_stBasicInfo.iExteriorLightsRemoteUnlock + 1;
                    i2 = i6 <= 2 ? i6 : 2;
                    byte[] bArr3 = {-58, 2, 35, 0};
                    bArr3[3] = (byte) i2;
                    SendCmdLstToCanbus(bArr3);
                    break;
                case R.id.BtnNext11 /* -1609957314 */:
                    int i7 = this.m_stBasicInfo.iInteriorLightTimeout + 1;
                    if (i7 > 3) {
                        i7 = 3;
                    }
                    byte[] bArr4 = {-58, 2, 36, 0};
                    bArr4[3] = (byte) i7;
                    SendCmdLstToCanbus(bArr4);
                    break;
                case R.id.BtnNext12 /* -1609957313 */:
                    int i8 = this.m_stBasicInfo.iInteriorLightTimeoutAfterDoorClosed + 1;
                    i = i8 <= 6 ? i8 : 6;
                    byte[] bArr5 = {-58, 2, 37, 0};
                    bArr5[3] = (byte) i;
                    SendCmdLstToCanbus(bArr5);
                    break;
                case R.id.BtnNext13 /* -1609957312 */:
                    int i9 = this.m_stBasicInfo.iSignalOperationConditions + 1;
                    i3 = i9 <= 1 ? i9 : 0;
                    byte[] bArr6 = {-58, 2, 48, 0};
                    bArr6[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr6);
                    break;
                case R.id.BtnNext14 /* -1609957311 */:
                    int i10 = this.m_stBasicInfo.iOneTouchLeverGiving3Flashes + 1;
                    i3 = i10 <= 1 ? i10 : 0;
                    byte[] bArr7 = {-58, 2, 49, 0};
                    bArr7[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr7);
                    break;
                case R.id.BtnNext15 /* -1609957310 */:
                    int i11 = this.m_stBasicInfo.iOperatingTimeLeverTrigger3Flashes + 1;
                    i3 = i11 <= 1 ? i11 : 0;
                    byte[] bArr8 = {-58, 2, 50, 0};
                    bArr8[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr8);
                    break;
                case R.id.BtnNext16 /* -1609957309 */:
                    int i12 = this.m_stBasicInfo.iTimingAutoRelock + 1;
                    if (i12 > 3) {
                        i12 = 3;
                    }
                    byte[] bArr9 = {-58, 2, 64, 0};
                    bArr9[3] = (byte) i12;
                    SendCmdLstToCanbus(bArr9);
                    break;
                case R.id.BtnNext17 /* -1609957308 */:
                    int i13 = this.m_stBasicInfo.iDoorsBeUnlocked + 1;
                    i3 = i13 <= 1 ? i13 : 0;
                    byte[] bArr10 = {-58, 2, 65, 0};
                    bArr10[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr10);
                    break;
                case R.id.BtnNext18 /* -1609957307 */:
                    int i14 = this.m_stBasicInfo.iAutomaticDoorUnlock + 1;
                    i2 = i14 <= 2 ? i14 : 2;
                    byte[] bArr11 = {-58, 2, 66, 0};
                    bArr11[3] = (byte) i2;
                    SendCmdLstToCanbus(bArr11);
                    break;
                case R.id.BtnNext19 /* -1609957306 */:
                    int i15 = this.m_stBasicInfo.iRecirculationAutomaticControl + 1;
                    i3 = i15 <= 1 ? i15 : 0;
                    byte[] bArr12 = {-58, 2, 80, 0};
                    bArr12[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr12);
                    break;
                case R.id.BtnNext2 /* -1609957305 */:
                    int i16 = this.m_stBasicInfo.iWindshieldWipersIntermittentOperation + 1;
                    if (i16 > 3) {
                        i16 = 3;
                    }
                    byte[] bArr13 = {-58, 2, 16, 0};
                    bArr13[3] = (byte) i16;
                    SendCmdLstToCanbus(bArr13);
                    break;
                case R.id.BtnNext20 /* -1609957304 */:
                    int i17 = this.m_stBasicInfo.iAircConditionerAutomaticControl + 1;
                    i3 = i17 <= 1 ? i17 : 0;
                    byte[] bArr14 = {-58, 2, 81, 0};
                    bArr14[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr14);
                    break;
                case R.id.BtnNext21 /* -1609957303 */:
                    int i18 = this.m_stBasicInfo.iFootWindshieldAirflowRatio + 1;
                    i2 = i18 <= 2 ? i18 : 2;
                    byte[] bArr15 = {-58, 2, 82, 0};
                    bArr15[3] = (byte) i2;
                    SendCmdLstToCanbus(bArr15);
                    break;
                case R.id.BtnNext22 /* -1609957302 */:
                    int i19 = this.m_stBasicInfo.iFaceFootAirflowRatio + 1;
                    i2 = i19 <= 2 ? i19 : 2;
                    byte[] bArr16 = {-58, 2, 83, 0};
                    bArr16[3] = (byte) i2;
                    SendCmdLstToCanbus(bArr16);
                    break;
                case R.id.BtnNext23 /* -1609957301 */:
                    int i20 = this.m_stBasicInfo.iAutomaticRearDefrostAtEngineStart + 1;
                    i3 = i20 <= 1 ? i20 : 0;
                    byte[] bArr17 = {-58, 2, 84, 0};
                    bArr17[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr17);
                    break;
                case R.id.BtnNext24 /* -1609957300 */:
                    int i21 = this.m_stBasicInfo.iAutoFoldWingMirrors + 1;
                    if (i21 > 3) {
                        i21 = 3;
                    }
                    byte[] bArr18 = {-58, 2, 96, 0};
                    bArr18[3] = (byte) i21;
                    SendCmdLstToCanbus(bArr18);
                    break;
                case R.id.BtnNext25 /* -1609957299 */:
                    int i22 = this.m_stBasicInfo.iAccessoryPowerTimeoutIgnitionSwitchACCOnly + 1;
                    i2 = i22 <= 2 ? i22 : 2;
                    byte[] bArr19 = {-58, 2, 97, 0};
                    bArr19[3] = (byte) i2;
                    SendCmdLstToCanbus(bArr19);
                    break;
                case R.id.BtnNext3 /* -1609957298 */:
                    int i23 = this.m_stBasicInfo.iWipersLinkedToWasher + 1;
                    i3 = i23 <= 1 ? i23 : 0;
                    byte[] bArr20 = {-58, 2, 17, 0};
                    bArr20[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr20);
                    break;
                case R.id.BtnNext4 /* -1609957297 */:
                    int i24 = this.m_stBasicInfo.iAutomaticWasherLever + 1;
                    i3 = i24 <= 1 ? i24 : 0;
                    byte[] bArr21 = {-58, 2, 18, 0};
                    bArr21[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr21);
                    break;
                case R.id.BtnNext5 /* -1609957296 */:
                    int i25 = this.m_stBasicInfo.iRearWiperIntermittentInterval + 1;
                    if (i25 > 3) {
                        i25 = 3;
                    }
                    byte[] bArr22 = {-58, 2, 19, 0};
                    bArr22[3] = (byte) i25;
                    SendCmdLstToCanbus(bArr22);
                    break;
                case R.id.BtnNext6 /* -1609957295 */:
                    int i26 = this.m_stBasicInfo.iRearWiperReverse + 1;
                    i3 = i26 <= 1 ? i26 : 0;
                    byte[] bArr23 = {-58, 2, 20, 0};
                    bArr23[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr23);
                    break;
                case R.id.BtnNext7 /* -1609957294 */:
                    int i27 = this.m_stBasicInfo.iHeadlightAutoOff + 1;
                    i3 = i27 <= 1 ? i27 : 0;
                    byte[] bArr24 = {-58, 2, 32, 0};
                    bArr24[3] = (byte) i3;
                    SendCmdLstToCanbus(bArr24);
                    break;
                case R.id.BtnNext8 /* -1609957293 */:
                    int i28 = this.m_stBasicInfo.iAutoLightTiming + 1;
                    if (i28 > 4) {
                        i28 = 4;
                    }
                    byte[] bArr25 = {-58, 2, 33, 0};
                    bArr25[3] = (byte) i28;
                    SendCmdLstToCanbus(bArr25);
                    break;
                case R.id.BtnNext9 /* -1609957292 */:
                    int i29 = this.m_stBasicInfo.iHeadlightTimeoutExitingVehicle + 1;
                    if (i29 > 4) {
                        i29 = 4;
                    }
                    byte[] bArr26 = {-58, 2, 34, 0};
                    bArr26[3] = (byte) i29;
                    SendCmdLstToCanbus(bArr26);
                    break;
                default:
                    switch (id) {
                        case R.id.BtnPrev0 /* -1609956841 */:
                            int i30 = this.m_stBasicInfo.iTurnSignalAnswerback - 1;
                            i3 = i30 >= 0 ? i30 : 0;
                            byte[] bArr27 = {-58, 2, 1, 0};
                            bArr27[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr27);
                            break;
                        case R.id.BtnPrev1 /* -1609956840 */:
                            int i31 = this.m_stBasicInfo.iReUnlockTimeAfterLocking - 1;
                            i3 = i31 >= 0 ? i31 : 0;
                            byte[] bArr28 = {-58, 2, 2, 0};
                            bArr28[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr28);
                            break;
                        case R.id.BtnPrev10 /* -1609956839 */:
                            int i32 = this.m_stBasicInfo.iExteriorLightsRemoteUnlock - 1;
                            i3 = i32 >= 0 ? i32 : 0;
                            byte[] bArr29 = {-58, 2, 35, 0};
                            bArr29[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr29);
                            break;
                        case R.id.BtnPrev11 /* -1609956838 */:
                            int i33 = this.m_stBasicInfo.iInteriorLightTimeout - 1;
                            i3 = i33 >= 0 ? i33 : 0;
                            byte[] bArr30 = {-58, 2, 36, 0};
                            bArr30[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr30);
                            break;
                        case R.id.BtnPrev12 /* -1609956837 */:
                            int i34 = this.m_stBasicInfo.iInteriorLightTimeoutAfterDoorClosed - 1;
                            i3 = i34 >= 0 ? i34 : 0;
                            byte[] bArr31 = {-58, 2, 37, 0};
                            bArr31[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr31);
                            break;
                        case R.id.BtnPrev13 /* -1609956836 */:
                            int i35 = this.m_stBasicInfo.iSignalOperationConditions + 1;
                            if (i35 <= 1) {
                            }
                            byte[] bArr32 = {-58, 2, 48, 0};
                            bArr32[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr32);
                            break;
                        case R.id.BtnPrev14 /* -1609956835 */:
                            int i110 = this.m_stBasicInfo.iOneTouchLeverGiving3Flashes + 1;
                            if (i110 <= 1) {
                            }
                            byte[] bArr33 = {-58, 2, 49, 0};
                            bArr33[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr33);
                            break;
                        case R.id.BtnPrev15 /* -1609956834 */:
                            int i111 = this.m_stBasicInfo.iOperatingTimeLeverTrigger3Flashes + 1;
                            if (i111 <= 1) {
                            }
                            byte[] bArr34 = {-58, 2, 50, 0};
                            bArr34[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr34);
                            break;
                        case R.id.BtnPrev16 /* -1609956833 */:
                            int i36 = this.m_stBasicInfo.iTimingAutoRelock - 1;
                            i3 = i36 >= 0 ? i36 : 0;
                            byte[] bArr35 = {-58, 2, 64, 0};
                            bArr35[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr35);
                            break;
                        case R.id.BtnPrev17 /* -1609956832 */:
                            int i112 = this.m_stBasicInfo.iDoorsBeUnlocked + 1;
                            if (i112 <= 1) {
                            }
                            byte[] bArr110 = {-58, 2, 65, 0};
                            bArr110[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr110);
                            break;
                        case R.id.BtnPrev18 /* -1609956831 */:
                            int i37 = this.m_stBasicInfo.iAutomaticDoorUnlock - 1;
                            i3 = i37 >= 0 ? i37 : 0;
                            byte[] bArr36 = {-58, 2, 66, 0};
                            bArr36[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr36);
                            break;
                        case R.id.BtnPrev19 /* -1609956830 */:
                            int i113 = this.m_stBasicInfo.iRecirculationAutomaticControl + 1;
                            if (i113 <= 1) {
                            }
                            byte[] bArr111 = {-58, 2, 80, 0};
                            bArr111[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr111);
                            break;
                        case R.id.BtnPrev2 /* -1609956829 */:
                            int i38 = this.m_stBasicInfo.iWindshieldWipersIntermittentOperation - 1;
                            i3 = i38 >= 0 ? i38 : 0;
                            byte[] bArr37 = {-58, 2, 16, 0};
                            bArr37[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr37);
                            break;
                        case R.id.BtnPrev20 /* -1609956828 */:
                            int i114 = this.m_stBasicInfo.iAircConditionerAutomaticControl + 1;
                            if (i114 <= 1) {
                            }
                            byte[] bArr112 = {-58, 2, 81, 0};
                            bArr112[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr112);
                            break;
                        case R.id.BtnPrev21 /* -1609956827 */:
                            int i39 = this.m_stBasicInfo.iFootWindshieldAirflowRatio - 1;
                            i3 = i39 >= 0 ? i39 : 0;
                            byte[] bArr38 = {-58, 2, 82, 0};
                            bArr38[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr38);
                            break;
                        case R.id.BtnPrev22 /* -1609956826 */:
                            int i40 = this.m_stBasicInfo.iFaceFootAirflowRatio - 1;
                            i3 = i40 >= 0 ? i40 : 0;
                            byte[] bArr39 = {-58, 2, 83, 0};
                            bArr39[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr39);
                            break;
                        case R.id.BtnPrev23 /* -1609956825 */:
                            int i210 = this.m_stBasicInfo.iAutomaticRearDefrostAtEngineStart + 1;
                            if (i210 <= 1) {
                            }
                            byte[] bArr113 = {-58, 2, 84, 0};
                            bArr113[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr113);
                            break;
                        case R.id.BtnPrev24 /* -1609956824 */:
                            int i41 = this.m_stBasicInfo.iAutoFoldWingMirrors - 1;
                            i3 = i41 >= 0 ? i41 : 0;
                            byte[] bArr40 = {-58, 2, 96, 0};
                            bArr40[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr40);
                            break;
                        case R.id.BtnPrev25 /* -1609956823 */:
                            int i42 = this.m_stBasicInfo.iAccessoryPowerTimeoutIgnitionSwitchACCOnly - 1;
                            i3 = i42 >= 0 ? i42 : 0;
                            byte[] bArr41 = {-58, 2, 97, 0};
                            bArr41[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr41);
                            break;
                        case R.id.BtnPrev3 /* -1609956822 */:
                            int i211 = this.m_stBasicInfo.iWipersLinkedToWasher + 1;
                            if (i211 <= 1) {
                            }
                            byte[] bArr210 = {-58, 2, 17, 0};
                            bArr210[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr210);
                            break;
                        case R.id.BtnPrev4 /* -1609956821 */:
                            int i212 = this.m_stBasicInfo.iAutomaticWasherLever + 1;
                            if (i212 <= 1) {
                            }
                            byte[] bArr211 = {-58, 2, 18, 0};
                            bArr211[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr211);
                            break;
                        case R.id.BtnPrev5 /* -1609956820 */:
                            int i43 = this.m_stBasicInfo.iRearWiperIntermittentInterval - 1;
                            i3 = i43 >= 0 ? i43 : 0;
                            byte[] bArr42 = {-58, 2, 19, 0};
                            bArr42[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr42);
                            break;
                        case R.id.BtnPrev6 /* -1609956819 */:
                            int i213 = this.m_stBasicInfo.iRearWiperReverse + 1;
                            if (i213 <= 1) {
                            }
                            byte[] bArr212 = {-58, 2, 20, 0};
                            bArr212[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr212);
                            break;
                        case R.id.BtnPrev7 /* -1609956818 */:
                            int i214 = this.m_stBasicInfo.iHeadlightAutoOff + 1;
                            if (i214 <= 1) {
                            }
                            byte[] bArr213 = {-58, 2, 32, 0};
                            bArr213[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr213);
                            break;
                        case R.id.BtnPrev8 /* -1609956817 */:
                            int i44 = this.m_stBasicInfo.iAutoLightTiming - 1;
                            i3 = i44 >= 0 ? i44 : 0;
                            byte[] bArr43 = {-58, 2, 33, 0};
                            bArr43[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr43);
                            break;
                        case R.id.BtnPrev9 /* -1609956816 */:
                            int i45 = this.m_stBasicInfo.iHeadlightTimeoutExitingVehicle - 1;
                            i3 = i45 >= 0 ? i45 : 0;
                            byte[] bArr44 = {-58, 2, 34, 0};
                            bArr44[3] = (byte) i3;
                            SendCmdLstToCanbus(bArr44);
                            break;
                    }
                    break;
            }
        }
        SendCmdLstToCanbus(new byte[]{-58, 2, 0, 1});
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

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class CarSetModule extends BroadcastReceiver {
        CarSetModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentSanlingSet.this.mhandler.sendMessage(FragmentSanlingSet.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if (this.mView == null || getActivity() == null || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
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
        int i = this.m_stBasicInfo.iTurnSignalAnswerback;
        if (i == 0) {
            str = "Lock:Once/Unlock:Twice";
        } else if (i == 1) {
            str = "Lock:Once /Unlock:Off";
        } else if (i == 2) {
            str = "Lock:Off/Unlock:Twice";
        } else if (i == 3) {
            str = "Lock:Twice/Unlock:Once";
        } else if (i == 4) {
            str = "Lock:OFF/Unlock:Once";
        } else {
            str = i == 5 ? "Lock:Twice/Unlock:Off" : "OFF";
        }
        WgtSetText(R.id.TvTurnSignalAnswerback, str);
        if (this.m_stBasicInfo.iReUnlockTimeAfterLocking == 1) {
            str2 = "3 Seconds";
        } else {
            str2 = this.m_stBasicInfo.iReUnlockTimeAfterLocking == 2 ? "5 Seconds" : "OFF";
        }
        WgtSetText(R.id.TvReUnlock, str2);
        if (this.m_stBasicInfo.iWindshieldWipersIntermittentOperation == 1) {
            str3 = "variable";
        } else if (this.m_stBasicInfo.iWindshieldWipersIntermittentOperation == 2) {
            str3 = "variable(byvehicle speed)";
        } else {
            str3 = this.m_stBasicInfo.iWindshieldWipersIntermittentOperation == 3 ? "variable(rain sensing)" : "4 Seconds";
        }
        WgtSetText(R.id.TvWindshieldWipers, str3);
        WgtSetText(R.id.TvWipersLinked, this.m_stBasicInfo.iWipersLinkedToWasher == 1 ? "ON" : "OFF");
        WgtSetText(R.id.TvAutomaticWash, this.m_stBasicInfo.iAutomaticWasherLever == 1 ? "ON" : "OFF");
        String str12 = "0 Second";
        if (this.m_stBasicInfo.iRearWiperIntermittentInterval == 1) {
            str4 = "4 Second";
        } else if (this.m_stBasicInfo.iRearWiperIntermittentInterval == 2) {
            str4 = "8 Second";
        } else {
            str4 = this.m_stBasicInfo.iRearWiperIntermittentInterval == 3 ? "16 Second" : "0 Second";
        }
        WgtSetText(R.id.TvRearWiperinterval, str4);
        WgtSetText(R.id.TvRearWiperReverse, this.m_stBasicInfo.iRearWiperReverse == 1 ? "Front/Rear wiper switch on" : "Rear wiper switch on");
        WgtSetText(R.id.TvHeadlightAuto, this.m_stBasicInfo.iHeadlightAutoOff == 1 ? "ON" : "OFF");
        String str13 = "Normal";
        if (this.m_stBasicInfo.iAutoLightTiming == 1) {
            str5 = "Quite fast";
        } else if (this.m_stBasicInfo.iAutoLightTiming == 2) {
            str5 = "Normal";
        } else if (this.m_stBasicInfo.iAutoLightTiming == 3) {
            str5 = "Quite slow";
        } else {
            str5 = this.m_stBasicInfo.iAutoLightTiming == 4 ? "Slow" : "Fast";
        }
        WgtSetText(R.id.TvAutoLight, str5);
        String str14 = "30 Seconds";
        if (this.m_stBasicInfo.iHeadlightTimeoutExitingVehicle == 1) {
            str6 = "15 Seconds";
        } else if (this.m_stBasicInfo.iHeadlightTimeoutExitingVehicle == 2) {
            str6 = "30 Seconds";
        } else if (this.m_stBasicInfo.iHeadlightTimeoutExitingVehicle == 3) {
            str6 = "1 Minute";
        } else {
            str6 = this.m_stBasicInfo.iHeadlightTimeoutExitingVehicle == 4 ? "3 Minute" : "OFF";
        }
        WgtSetText(R.id.TvHeadlightTimeout, str6);
        if (this.m_stBasicInfo.iExteriorLightsRemoteUnlock == 1) {
            str7 = "Front position lamp on";
        } else {
            str7 = this.m_stBasicInfo.iExteriorLightsRemoteUnlock == 2 ? "Head lights on" : "OFF";
        }
        WgtSetText(R.id.TvExteriorLights, str7);
        String str15 = "60 Minutes";
        if (this.m_stBasicInfo.iInteriorLightTimeout == 1) {
            str8 = "3 Minutes";
        } else if (this.m_stBasicInfo.iInteriorLightTimeout == 2) {
            str8 = "30 Minutes";
        } else {
            str8 = this.m_stBasicInfo.iInteriorLightTimeout == 3 ? "60 Minutes" : "Never";
        }
        WgtSetText(R.id.TvInteriorLight, str8);
        if (this.m_stBasicInfo.iInteriorLightTimeoutAfterDoorClosed == 1) {
            str12 = "7.5 Second";
        } else if (this.m_stBasicInfo.iInteriorLightTimeoutAfterDoorClosed == 2) {
            str12 = "15 Second";
        } else if (this.m_stBasicInfo.iInteriorLightTimeoutAfterDoorClosed == 3) {
            str12 = "30 Second";
        } else if (this.m_stBasicInfo.iInteriorLightTimeoutAfterDoorClosed == 4) {
            str12 = "1 Minute";
        } else if (this.m_stBasicInfo.iInteriorLightTimeoutAfterDoorClosed == 5) {
            str12 = "2 Minute";
        } else if (this.m_stBasicInfo.iInteriorLightTimeoutAfterDoorClosed == 6) {
            str12 = "3 Minute";
        }
        WgtSetText(R.id.TvInteriorLightClosed, str12);
        WgtSetText(R.id.TvSignalOperation, this.m_stBasicInfo.iSignalOperationConditions == 1 ? "Ignition switch on" : "Ignition switch on or accessory");
        WgtSetText(R.id.TvOneTouch, this.m_stBasicInfo.iOneTouchLeverGiving3Flashes == 1 ? "ON" : "OFF");
        WgtSetText(R.id.TvOperatingTime, this.m_stBasicInfo.iOperatingTimeLeverTrigger3Flashes == 1 ? "Long" : "Short");
        if (this.m_stBasicInfo.iTimingAutoRelock == 1) {
            str14 = "1 Minute";
        } else if (this.m_stBasicInfo.iTimingAutoRelock == 2) {
            str14 = "2 Minutes";
        } else if (this.m_stBasicInfo.iTimingAutoRelock == 3) {
            str14 = "3 Minutes";
        }
        WgtSetText(R.id.TvTimeRelock, str14);
        WgtSetText(R.id.TvDoorsUnlocked, this.m_stBasicInfo.iDoorsBeUnlocked == 1 ? "Driver door only" : "All doors");
        if (this.m_stBasicInfo.iAutomaticDoorUnlock == 1) {
            str9 = "Connects to gearlever in P position";
        } else {
            str9 = this.m_stBasicInfo.iAutomaticDoorUnlock == 2 ? "Connects to ignition switch OFF(LOCK) position" : "OFF";
        }
        WgtSetText(R.id.TvAutoDoorUnlock, str9);
        WgtSetText(R.id.TvRecirculationControl, this.m_stBasicInfo.iRecirculationAutomaticControl == 1 ? "Automatic" : "Manual");
        WgtSetText(R.id.TvAircAutomatic, this.m_stBasicInfo.iAircConditionerAutomaticControl != 1 ? "Manual" : "Automatic");
        if (this.m_stBasicInfo.iFootWindshieldAirflowRatio == 1) {
            str10 = "More airflow to foot";
        } else {
            str10 = this.m_stBasicInfo.iFootWindshieldAirflowRatio == 2 ? "More airflow to windshield" : "Normal";
        }
        WgtSetText(R.id.TvAirflowRatio, str10);
        if (this.m_stBasicInfo.iFaceFootAirflowRatio == 1) {
            str13 = "More airflow to face";
        } else if (this.m_stBasicInfo.iFaceFootAirflowRatio == 2) {
            str13 = "More airflow to foot";
        }
        WgtSetText(R.id.TvFaceAirflowRatio, str13);
        WgtSetText(R.id.TvRearDefrost, this.m_stBasicInfo.iAutomaticRearDefrostAtEngineStart == 1 ? "ON" : "OFF");
        if (this.m_stBasicInfo.iAutoFoldWingMirrors == 1) {
            str11 = "Fold out(byvehicle speed)";
        } else if (this.m_stBasicInfo.iAutoFoldWingMirrors == 2) {
            str11 = "Fold in/out by ignition switch ON/OFF(lock) and driver door Open/Closed";
        } else {
            str11 = this.m_stBasicInfo.iAutoFoldWingMirrors == 3 ? "Fold in/out by keyless entry(keyless operation) unlock/lock" : "None";
        }
        WgtSetText(R.id.TvAutoMirrors, str11);
        if (this.m_stBasicInfo.iAccessoryPowerTimeoutIgnitionSwitchACCOnly == 1) {
            str15 = "30 Minutes";
        } else if (this.m_stBasicInfo.iAccessoryPowerTimeoutIgnitionSwitchACCOnly != 2) {
            str15 = "Never";
        }
        WgtSetText(R.id.TvAccessoryPower, str15);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        this.m_stBasicInfo = OutLanderCan.GetstBasicInfo();
    }
}
