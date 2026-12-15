package com.szchoiceway.canbus.FengTian;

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
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentAlphaAmp extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentAlphaAmp";
    public static stCarWarnVolVal m_stCarWarnVolVal = new stCarWarnVolVal();
    private View mView = null;
    public stZhongKongItemVal m_stZhongKongItemVal = new stZhongKongItemVal();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentAlphaAmp.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentAlphaAmp.this.GetstBasicInfo();
            FragmentAlphaAmp.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 42, (byte) 0);
        sendQToCan((byte) 49, (byte) 0);
        sendQToCan((byte) 50, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_alphad_amp, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnNext_ZhongkongSet10, R.id.BtnPrev_ZhongkongSet11, R.id.BtnNext_ZhongkongSet11, R.id.BtnPrev_ZhongkongSet12, R.id.BtnNext_ZhongkongSet12, R.id.BtnPrev_ZhongkongSet13, R.id.BtnNext_ZhongkongSet13, R.id.BtnPrev_ZhongkongSet14, R.id.BtnNext_ZhongkongSet14, R.id.BtnPrev_ZhongkongSet15, R.id.BtnNext_ZhongkongSet15, R.id.BtnPrev_ZhongkongSet16, R.id.BtnNext_ZhongkongSet16, R.id.BtnPrev_ZhongkongSet17, R.id.BtnNext_ZhongkongSet17, R.id.BtnPrev_ZhongkongSet18, R.id.BtnNext_ZhongkongSet18, R.id.BtnPrev_ZhongkongSet19, R.id.BtnNext_ZhongkongSet19, R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21, R.id.BtnPrev_ZhongkongSet22, R.id.BtnNext_ZhongkongSet22, R.id.BtnPrev_ZhongkongSet23, R.id.BtnNext_ZhongkongSet23, R.id.BtnPrev_ZhongkongSet24, R.id.BtnNext_ZhongkongSet24, R.id.BtnPrev_ZhongkongSet25, R.id.BtnNext_ZhongkongSet25};
        for (int i = 0; i < 52; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0368  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int id = view.getId();
        int i2 = 8;
        switch (id) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                int i3 = m_stBasicInfo.iFADVol + 1;
                i = i3 <= 14 ? i3 : 14;
                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                    m_stBasicInfo.iFADVol = i;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) i});
                break;
            case R.id.BtnNext_ZhongkongSet23 /* -1609956914 */:
                int i4 = m_stCarWarnVolVal.iVolVal + 1;
                int i5 = i4 <= 15 ? i4 : 15;
                m_stCarWarnVolVal.iVolVal = i5;
                SendCmdLstToCanbus(new byte[]{-120, 1, (byte) i5});
                break;
            case R.id.BtnNext_ZhongkongSet25 /* -1609956912 */:
                int i6 = m_stBasicInfo.pselState + 1;
                if (i6 > 3) {
                    i6 = 3;
                }
                m_stBasicInfo.pselState = i6;
                SendCmdLstToCanbus(new byte[]{-124, 2, 12, (byte) i6});
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                int i7 = m_stBasicInfo.iBassVol + 1;
                if (i7 > 12) {
                    i7 = 12;
                }
                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                    m_stBasicInfo.iBassVol = i7;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 4, (byte) i7});
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                int i8 = m_stBasicInfo.iTrebleVol + 1;
                if (i8 > 12) {
                    i8 = 12;
                }
                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                    m_stBasicInfo.iTrebleVol = i8;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 5, (byte) i8});
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                int i9 = m_stBasicInfo.iMiddleVol + 1;
                if (i9 > 12) {
                    i9 = 12;
                }
                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                    m_stBasicInfo.iMiddleVol = i9;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 6, (byte) i9});
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                int i10 = m_stBasicInfo.iMainVol + 1;
                if (i10 > 63) {
                    i10 = (this.mCarType == 175 || this.mCarType == 174) ? 63 : 0;
                }
                if ((this.mCarType == 202 || this.mCarType == 201) && i10 > 30) {
                    i10 = 30;
                }
                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                    m_stBasicInfo.iMainVol = i10;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) i10});
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                if (this.mUINumber == 7) {
                    return;
                }
                int i11 = m_stBasicInfo.byAMPPwrOnoff + 1;
                if (i11 > 1) {
                    i11 = 0;
                }
                if (this.mCarType == 164 || this.mCarType == 165) {
                    m_stBasicInfo.byAMPPwrOnoff = i11;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 8, (byte) i11});
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                int i12 = m_stBasicInfo.iFADVol - 1;
                if (i12 < 0) {
                    i12 = 0;
                }
                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                    m_stBasicInfo.iFADVol = i12;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) i12});
                break;
            case R.id.BtnPrev_ZhongkongSet23 /* -1609956449 */:
                int i13 = m_stCarWarnVolVal.iVolVal - 1;
                if (i13 < 0) {
                    i13 = 0;
                }
                m_stCarWarnVolVal.iVolVal = i13;
                SendCmdLstToCanbus(new byte[]{-120, 1, (byte) i13});
                break;
            case R.id.BtnPrev_ZhongkongSet25 /* -1609956447 */:
                int i14 = m_stBasicInfo.pselState - 1;
                if (i14 < 0) {
                    i14 = 0;
                }
                m_stBasicInfo.pselState = i14;
                SendCmdLstToCanbus(new byte[]{-124, 2, 12, (byte) i14});
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                int i15 = m_stBasicInfo.iBassVol - 1;
                if (i15 < 2) {
                    i15 = 2;
                }
                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                    m_stBasicInfo.iBassVol = i15;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 4, (byte) i15});
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                int i16 = m_stBasicInfo.iTrebleVol - 1;
                if (i16 < 2) {
                    i16 = 2;
                }
                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                    m_stBasicInfo.iTrebleVol = i16;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 5, (byte) i16});
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                int i17 = m_stBasicInfo.iMiddleVol - 1;
                if (i17 < 2) {
                    i17 = 2;
                }
                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                    m_stBasicInfo.iMiddleVol = i17;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 6, (byte) i17});
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                int i18 = m_stBasicInfo.iMainVol - 1;
                if (i18 < 0) {
                    i18 = 0;
                }
                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                    m_stBasicInfo.iMainVol = i18;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) i18});
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                if (this.mUINumber == 7) {
                    return;
                }
                int i19 = m_stBasicInfo.byAMPPwrOnoff - 1;
                if (i19 < 0) {
                    i19 = 1;
                }
                if (this.mCarType == 164 || this.mCarType == 165) {
                    m_stBasicInfo.byAMPPwrOnoff = i19;
                }
                SendCmdLstToCanbus(new byte[]{-124, 2, 8, (byte) i19});
                break;
            default:
                switch (id) {
                    case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                        int i20 = m_stBasicInfo.iBALVol + 1;
                        i = i20 <= 14 ? i20 : 14;
                        if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                            m_stBasicInfo.iBALVol = i;
                        }
                        SendCmdLstToCanbus(new byte[]{-124, 2, 2, (byte) i});
                        break;
                    case R.id.BtnNext_ZhongkongSet10 /* -1609956929 */:
                        int i21 = m_stBasicInfo.byBeepOn + 1;
                        if (i21 > 1) {
                            i21 = 1;
                        }
                        if (this.mCarType == 164 || this.mCarType == 165) {
                            m_stBasicInfo.byBeepOn = i21;
                        }
                        this.m_stZhongKongItemVal.byZhongKongItemVal[10] = i21;
                        SendCmdLstToCanbus(new byte[]{-124, 2, 11, (byte) i21});
                        break;
                    case R.id.BtnNext_ZhongkongSet11 /* -1609956928 */:
                        int i22 = this.m_stZhongKongItemVal.byZhongKongItemVal[11] + 1;
                        if (i22 > 1) {
                            i22 = 1;
                        }
                        this.m_stZhongKongItemVal.byZhongKongItemVal[11] = i22;
                        SendCmdLstToCanbus(new byte[]{-124, 2, 12, (byte) i22});
                        break;
                    case R.id.BtnNext_ZhongkongSet12 /* -1609956927 */:
                        int i23 = this.m_stZhongKongItemVal.byZhongKongItemVal[12] + 1;
                        if (i23 > 1) {
                            i23 = 1;
                        }
                        this.m_stZhongKongItemVal.byZhongKongItemVal[12] = i23;
                        SendCmdLstToCanbus(new byte[]{-124, 2, 13, (byte) i23});
                        break;
                    case R.id.BtnNext_ZhongkongSet13 /* -1609956926 */:
                        int i24 = this.m_stZhongKongItemVal.byZhongKongItemVal[13] + 1;
                        if (i24 > 1) {
                            i24 = 1;
                        }
                        this.m_stZhongKongItemVal.byZhongKongItemVal[13] = i24;
                        SendCmdLstToCanbus(new byte[]{-124, 2, 14, (byte) i24});
                        break;
                    case R.id.BtnNext_ZhongkongSet14 /* -1609956925 */:
                        int i25 = this.m_stZhongKongItemVal.byZhongKongItemVal[14] + 1;
                        if (i25 > 1) {
                            i25 = 1;
                        }
                        this.m_stZhongKongItemVal.byZhongKongItemVal[14] = i25;
                        SendCmdLstToCanbus(new byte[]{-124, 2, 15, (byte) i25});
                        break;
                    case R.id.BtnNext_ZhongkongSet15 /* -1609956924 */:
                        int i26 = this.m_stZhongKongItemVal.byZhongKongItemVal[15] + 1;
                        if (i26 > 2) {
                            i26 = 2;
                        }
                        this.m_stZhongKongItemVal.byZhongKongItemVal[15] = i26;
                        SendCmdLstToCanbus(new byte[]{-124, 2, 0, (byte) i26});
                        break;
                    case R.id.BtnNext_ZhongkongSet16 /* -1609956923 */:
                        int i27 = this.m_stZhongKongItemVal.byZhongKongItemVal[16] + 1;
                        if (i27 > 2) {
                            i27 = 2;
                        }
                        this.m_stZhongKongItemVal.byZhongKongItemVal[16] = i27;
                        SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) i27});
                        break;
                    case R.id.BtnNext_ZhongkongSet17 /* -1609956922 */:
                        int i28 = this.m_stZhongKongItemVal.byZhongKongItemVal[17] + 1;
                        if (i28 > 2) {
                            i28 = 2;
                        }
                        this.m_stZhongKongItemVal.byZhongKongItemVal[17] = i28;
                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 2, (byte) i28});
                        break;
                    case R.id.BtnNext_ZhongkongSet18 /* -1609956921 */:
                        int i29 = this.m_stZhongKongItemVal.byZhongKongItemVal[18] + 1;
                        if (i29 > 1) {
                            i29 = 1;
                        }
                        this.m_stZhongKongItemVal.byZhongKongItemVal[18] = i29;
                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 3, (byte) i29});
                        break;
                    case R.id.BtnNext_ZhongkongSet19 /* -1609956920 */:
                        int i30 = this.m_stZhongKongItemVal.byZhongKongItemVal[19] + 1;
                        if (i30 > 1) {
                            i30 = 1;
                        }
                        this.m_stZhongKongItemVal.byZhongKongItemVal[19] = i30;
                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 4, (byte) i30});
                        break;
                    default:
                        switch (id) {
                            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                                int i31 = m_stBasicInfo.byASLVal;
                                if (this.mAirSupplierID == 5 && this.mLogoType == 167) {
                                    if (i31 == 0) {
                                        i2 = 1;
                                    } else {
                                        i2 = 0;
                                    }
                                } else if (i31 != 1) {
                                    i2 = 1;
                                }
                                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                                    m_stBasicInfo.byASLVal = i2;
                                }
                                SendCmdLstToCanbus(new byte[]{-124, 2, 3, (byte) i2});
                                break;
                            case R.id.BtnNext_ZhongkongSet20 /* -1609956917 */:
                                int i32 = this.m_stZhongKongItemVal.byZhongKongItemVal[20] + 1;
                                if (i32 > 1) {
                                    i32 = 1;
                                }
                                this.m_stZhongKongItemVal.byZhongKongItemVal[20] = i32;
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 5, (byte) i32});
                                break;
                            case R.id.BtnNext_ZhongkongSet21 /* -1609956916 */:
                                int i33 = this.m_stZhongKongItemVal.byZhongKongItemVal[21] + 1;
                                if (i33 > 2) {
                                    i33 = 2;
                                }
                                this.m_stZhongKongItemVal.byZhongKongItemVal[21] = i33;
                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 6, (byte) i33});
                                break;
                            default:
                                switch (id) {
                                    case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                                        int i34 = m_stBasicInfo.byLoopbacksoundVal + 1;
                                        if (i34 > 1) {
                                            i34 = 0;
                                        }
                                        if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                                            m_stBasicInfo.byLoopbacksoundVal = i34;
                                        }
                                        SendCmdLstToCanbus(new byte[]{-124, 2, 9, (byte) i34});
                                        break;
                                    case R.id.BtnNext_ZhongkongSet9 /* -1609956850 */:
                                        int i35 = m_stBasicInfo.byMuteOn + 1;
                                        if (i35 > 1) {
                                            i35 = 1;
                                        }
                                        if (this.mCarType == 164 || this.mCarType == 165) {
                                            m_stBasicInfo.byMuteOn = i35;
                                        }
                                        SendCmdLstToCanbus(new byte[]{-124, 2, 10, (byte) i35});
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                                                int i36 = m_stBasicInfo.iBALVol - 1;
                                                if (i36 < 0) {
                                                    i36 = 0;
                                                }
                                                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                                                    m_stBasicInfo.iBALVol = i36;
                                                }
                                                SendCmdLstToCanbus(new byte[]{-124, 2, 2, (byte) i36});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet10 /* -1609956464 */:
                                                int i37 = m_stBasicInfo.byBeepOn - 1;
                                                if (i37 < 0) {
                                                    i37 = 0;
                                                }
                                                if (this.mCarType == 164 || this.mCarType == 165) {
                                                    m_stBasicInfo.byBeepOn = i37;
                                                }
                                                SendCmdLstToCanbus(new byte[]{-124, 2, 11, (byte) i37});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet11 /* -1609956463 */:
                                                int i38 = this.m_stZhongKongItemVal.byZhongKongItemVal[11] - 1;
                                                if (i38 < 0) {
                                                    i38 = 0;
                                                }
                                                this.m_stZhongKongItemVal.byZhongKongItemVal[11] = i38;
                                                SendCmdLstToCanbus(new byte[]{-124, 2, 12, (byte) i38});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet12 /* -1609956462 */:
                                                int i39 = this.m_stZhongKongItemVal.byZhongKongItemVal[12] - 1;
                                                if (i39 < 0) {
                                                    i39 = 0;
                                                }
                                                this.m_stZhongKongItemVal.byZhongKongItemVal[12] = i39;
                                                SendCmdLstToCanbus(new byte[]{-124, 2, 13, (byte) i39});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet13 /* -1609956461 */:
                                                int i40 = this.m_stZhongKongItemVal.byZhongKongItemVal[13] - 1;
                                                if (i40 < 0) {
                                                    i40 = 0;
                                                }
                                                this.m_stZhongKongItemVal.byZhongKongItemVal[13] = i40;
                                                SendCmdLstToCanbus(new byte[]{-124, 2, 14, (byte) i40});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet14 /* -1609956460 */:
                                                int i41 = this.m_stZhongKongItemVal.byZhongKongItemVal[14] - 1;
                                                if (i41 < 0) {
                                                    i41 = 0;
                                                }
                                                this.m_stZhongKongItemVal.byZhongKongItemVal[14] = i41;
                                                SendCmdLstToCanbus(new byte[]{-124, 2, 15, (byte) i41});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet15 /* -1609956459 */:
                                                int i42 = this.m_stZhongKongItemVal.byZhongKongItemVal[15] - 1;
                                                if (i42 < 0) {
                                                    i42 = 0;
                                                }
                                                this.m_stZhongKongItemVal.byZhongKongItemVal[15] = i42;
                                                SendCmdLstToCanbus(new byte[]{-124, 2, 0, (byte) i42});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet16 /* -1609956458 */:
                                                int i43 = this.m_stZhongKongItemVal.byZhongKongItemVal[16] - 1;
                                                if (i43 < 0) {
                                                    i43 = 0;
                                                }
                                                this.m_stZhongKongItemVal.byZhongKongItemVal[16] = i43;
                                                SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) i43});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet17 /* -1609956457 */:
                                                int i44 = this.m_stZhongKongItemVal.byZhongKongItemVal[17] - 1;
                                                if (i44 < 0) {
                                                    i44 = 0;
                                                }
                                                this.m_stZhongKongItemVal.byZhongKongItemVal[17] = i44;
                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 2, (byte) i44});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet18 /* -1609956456 */:
                                                int i45 = this.m_stZhongKongItemVal.byZhongKongItemVal[18] - 1;
                                                if (i45 < 0) {
                                                    i45 = 0;
                                                }
                                                this.m_stZhongKongItemVal.byZhongKongItemVal[18] = i45;
                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 3, (byte) i45});
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet19 /* -1609956455 */:
                                                int i46 = this.m_stZhongKongItemVal.byZhongKongItemVal[19] - 1;
                                                if (i46 < 0) {
                                                    i46 = 0;
                                                }
                                                this.m_stZhongKongItemVal.byZhongKongItemVal[19] = i46;
                                                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 4, (byte) i46});
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                                                        int i47 = m_stBasicInfo.byASLVal;
                                                        if (this.mAirSupplierID == 5 && this.mLogoType == 167) {
                                                            if (i47 == 0) {
                                                                i2 = 1;
                                                            } else {
                                                                i2 = 0;
                                                            }
                                                        } else if (i47 != 1) {
                                                            i2 = 1;
                                                        }
                                                        if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                                                            m_stBasicInfo.byASLVal = i2;
                                                        }
                                                        Log.i(TAG, "byItemVal == " + i2);
                                                        SendCmdLstToCanbus(new byte[]{-124, 2, 3, (byte) i2});
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet20 /* -1609956452 */:
                                                        int i48 = this.m_stZhongKongItemVal.byZhongKongItemVal[20] - 1;
                                                        if (i48 < 0) {
                                                            i48 = 0;
                                                        }
                                                        this.m_stZhongKongItemVal.byZhongKongItemVal[20] = i48;
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 5, (byte) i48});
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet21 /* -1609956451 */:
                                                        int i49 = this.m_stZhongKongItemVal.byZhongKongItemVal[21] - 1;
                                                        if (i49 < 0) {
                                                            i49 = 0;
                                                        }
                                                        this.m_stZhongKongItemVal.byZhongKongItemVal[21] = i49;
                                                        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_DISC_AUTO_IN, 2, 6, (byte) i49});
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                                                                int i50 = m_stBasicInfo.byLoopbacksoundVal + 1;
                                                                if (i50 > 1) {
                                                                    i50 = 0;
                                                                }
                                                                if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201) {
                                                                    m_stBasicInfo.byLoopbacksoundVal = i50;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{-124, 2, 9, (byte) i50});
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet9 /* -1609956385 */:
                                                                int i51 = m_stBasicInfo.byMuteOn - 1;
                                                                if (i51 < 0) {
                                                                    i51 = 0;
                                                                }
                                                                if (this.mCarType == 164 || this.mCarType == 165) {
                                                                    m_stBasicInfo.byMuteOn = i51;
                                                                }
                                                                SendCmdLstToCanbus(new byte[]{-124, 2, 10, (byte) i51});
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
        OnRefreshCarSetInofo();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = LuZhengAlphaCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        WgtSetText(R.id.ZhongkongSet0, m_stBasicInfo.iFADVol + "");
        WgtSetText(R.id.ZhongkongSet1, m_stBasicInfo.iBALVol + "");
        if (m_stBasicInfo.byASLVal == 8) {
            string = getString(R.string.lb_have);
        } else {
            string = getString(R.string.lb_no_have);
        }
        WgtSetText(R.id.ZhongkongSet2, string);
        WgtSetText(R.id.ZhongkongSet3, (m_stBasicInfo.iBassVol - 7) + "");
        WgtSetText(R.id.ZhongkongSet4, (m_stBasicInfo.iTrebleVol - 7) + "");
        WgtSetText(R.id.ZhongkongSet5, (m_stBasicInfo.iMiddleVol - 7) + "");
        WgtSetText(R.id.ZhongkongSet6, m_stBasicInfo.iMainVol + "");
        if (m_stBasicInfo.byAMPPwrOnoff == 0) {
            string2 = getString(R.string.lb_power_off);
        } else {
            string2 = getString(R.string.lb_power_on);
        }
        WgtSetText(R.id.ZhongkongSet7, string2);
        if (m_stBasicInfo.byLoopbacksoundVal == 0) {
            string3 = getString(R.string.lb_off);
        } else {
            string3 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet8, string3);
        if (m_stBasicInfo.byMuteOn == 0) {
            string4 = getString(R.string.lb_off);
        } else {
            string4 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet9, string4);
        if (m_stBasicInfo.byBeepOn == 0) {
            string5 = getString(R.string.lb_off);
        } else {
            string5 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet10, string5);
        if (m_stBasicInfo.byOriginalAMPNode == 0) {
            string6 = getString(R.string.lb_no_have);
        } else {
            string6 = getString(R.string.lb_have);
        }
        WgtSetText(R.id.ZhongkongSet11, string6);
        if (m_stBasicInfo.byBackseatNode == 0) {
            string7 = getString(R.string.lb_no_have);
        } else {
            string7 = getString(R.string.lb_have);
        }
        WgtSetText(R.id.ZhongkongSet12, string7);
        if (m_stBasicInfo.byCarFullCamaraNode == 0) {
            string8 = getString(R.string.lb_no_have);
        } else {
            string8 = getString(R.string.lb_have);
        }
        WgtSetText(R.id.ZhongkongSet14, string8);
        if (m_stBasicInfo.byCarFullSwitch == 0) {
            string9 = getString(R.string.lb_no_have);
        } else {
            string9 = getString(R.string.lb_have);
        }
        WgtSetText(R.id.ZhongkongSet15, string9);
        int i = m_stBasicInfo.pselState;
        if (i == 0) {
            string9 = "POS ALL";
        } else if (i == 1) {
            string9 = "POS FRONT";
        } else if (i == 2) {
            string9 = "POS REAR";
        } else if (i == 3) {
            string9 = "POS DRIVER";
        }
        WgtSetText(R.id.ZhongkongSet25, string9);
        if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 202 || this.mCarType == 201 || needSaveAmpInfo()) {
            SaveCanSndSet();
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

    public void SaveCanSndSet() {
        if (this.mProvider != null) {
            this.mProvider.updateRecord(SysProviderOpt.SET_MAIN_VOL_CAN, "" + m_stBasicInfo.iMainVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_LR_CAN, "" + m_stBasicInfo.iBALVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BAL_FA_CAN, "" + m_stBasicInfo.iFADVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BASS_FREQ_CAN, "" + m_stBasicInfo.iBassVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_MIDDLE_FREQ_CAN, "" + m_stBasicInfo.iMiddleVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_TREBLE_FREQ_CAN, "" + m_stBasicInfo.iTrebleVol);
            this.mProvider.updateRecord(SysProviderOpt.SET_BYSPEED_CAN, "" + m_stBasicInfo.byASLVal);
            this.mProvider.updateRecord(SysProviderOpt.SET_P_SEL_STATE_KEY, "" + m_stBasicInfo.pselState);
            this.mProvider.updateRecord(SysProviderOpt.SET_LOOP_BACK_SOUND_KEY, "" + m_stBasicInfo.byLoopbacksoundVal);
        }
    }

    void LoadCanSndSet() {
        if (this.mProvider != null) {
            m_stBasicInfo.iMainVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MAIN_VOL_CAN, 20);
            m_stBasicInfo.iBALVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_LR_CAN, 10);
            m_stBasicInfo.iFADVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BAL_FA_CAN, 10);
            m_stBasicInfo.iBassVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_BASS_FREQ_CAN, 9);
            m_stBasicInfo.iMiddleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_MIDDLE_FREQ_CAN, 9);
            m_stBasicInfo.iTrebleVol = this.mProvider.getRecordInteger(SysProviderOpt.SET_TREBLE_FREQ_CAN, 9);
            m_stBasicInfo.byASLVal = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_BYSPEED_CAN, 0);
            m_stBasicInfo.pselState = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_P_SEL_STATE_KEY, 0);
            m_stBasicInfo.byLoopbacksoundVal = (byte) this.mProvider.getRecordInteger(SysProviderOpt.SET_LOOP_BACK_SOUND_KEY, 0);
        }
    }

    public boolean needSaveAmpInfo() {
        if (this.mCustomerType == 13 || this.mCustomerType == 60 || this.mCustomerType == 52) {
            return this.mLogoType == 23 || this.mLogoType == 21 || this.mLogoType == 22 || this.mLogoType == 170 || this.mLogoType == 169 || this.mLogoType == 168 || this.mLogoType == 167 || this.mLogoType == 166 || this.mLogoType == 25 || this.mLogoType == 24 || this.mLogoType == 43 || this.mLogoType == 42 || this.mLogoType == 74 || this.mLogoType == 73 || this.mLogoType == 75 || this.mLogoType == 255 || this.mLogoType == 239 || this.mLogoType == 174 || this.mLogoType == 175 || this.mLogoType == 226 || this.mLogoType == 227 || this.mLogoType == 84 || this.mLogoType == 85 || this.mLogoType == 44 || this.mLogoType == 234 || this.mLogoType == 233;
        }
        return false;
    }
}
