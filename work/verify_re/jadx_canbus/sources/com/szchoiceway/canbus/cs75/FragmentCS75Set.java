package com.szchoiceway.canbus.cs75;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentCS75Set extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentCS75Set";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private int mCS75TrackMoe = 1;
    private int mCS75NotifyRemain = 0;
    private int mCS75BackMirror = 0;
    private int mUpkeep = 0;
    private int mBackMirror = 0;
    private String[] StrTimeList0 = null;
    private String[] StrTimeList1 = null;
    private String[] StrTimeList2 = null;
    private int mData1 = 0;
    private int mData2 = 0;
    private int mData3 = 0;
    private int mData4 = 0;
    SharedPreferences sp = null;
    private byte[] olda = null;
    private boolean mInitVar = true;
    private consoleModule mModule = new consoleModule();
    int data0b = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.cs75.FragmentCS75Set.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            byte[] bArr;
            int i = msg.what;
            if (i == 4096) {
                FragmentCS75Set.this.GetstBasicInfo();
                FragmentCS75Set.this.OnRefreshCarSetInofo();
                return;
            }
            if (i == 4352 && (bArr = (byte[]) msg.obj) != null) {
                FragmentCS75Set.this.olda = bArr;
                SharedPreferences.Editor editorEdit = FragmentCS75Set.this.sp.edit();
                if (FragmentCS75Set.this.olda != null) {
                    editorEdit.putString("olda", Base64.encodeToString(FragmentCS75Set.this.olda, 0));
                }
                editorEdit.commit();
                if (FragmentCS75Set.this.mLogoType == 316) {
                    FragmentCS75Set.this.OnRefreshCarSetInofo3(bArr);
                } else {
                    FragmentCS75Set.this.OnRefreshCarSetInofo2(bArr);
                }
            }
        }
    };
    boolean hasRegist = false;

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    void setStr() {
        this.StrTimeList0 = new String[]{getString(R.string.lb_off), "10s", "30s", "60s", "120s"};
        this.StrTimeList1 = new String[]{getString(R.string.lb_off), "3", "5", "7"};
        this.StrTimeList2 = new String[]{getString(R.string.lb_off), getString(R.string.lb_on), getString(R.string.lbl_open_function)};
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.cs75.FragmentCS75Set.1
                @Override // java.lang.Runnable
                public void run() {
                    FragmentCS75Set fragmentCS75Set = FragmentCS75Set.this;
                    fragmentCS75Set.mCS75TrackMoe = fragmentCS75Set.mProvider.getRecordInteger("Sys_cs75_track_mode", FragmentCS75Set.this.mCS75TrackMoe);
                    FragmentCS75Set fragmentCS75Set2 = FragmentCS75Set.this;
                    fragmentCS75Set2.mCS75NotifyRemain = fragmentCS75Set2.mProvider.getRecordInteger("Sys_cs75_Notify_remain", FragmentCS75Set.this.mCS75NotifyRemain);
                    FragmentCS75Set fragmentCS75Set3 = FragmentCS75Set.this;
                    fragmentCS75Set3.mCS75BackMirror = fragmentCS75Set3.mProvider.getRecordInteger(SysProviderOpt.SYS_CS75_BACK_MIRROR, FragmentCS75Set.this.mCS75BackMirror);
                    FragmentCS75Set fragmentCS75Set4 = FragmentCS75Set.this;
                    fragmentCS75Set4.sp = fragmentCS75Set4.getActivity().getSharedPreferences("carSetInfo", 0);
                    FragmentCS75Set.this.setStr();
                    String string = FragmentCS75Set.this.sp.getString("olda", null);
                    Log.i(FragmentCS75Set.TAG, "onResume: " + string);
                    if (string != null) {
                        byte[] bArrDecode = Base64.decode(string, 0);
                        FragmentCS75Set.this.olda = new byte[bArrDecode.length];
                        for (int i = 0; i < bArrDecode.length; i++) {
                            FragmentCS75Set.this.olda[i] = (byte) (bArrDecode[i] & 255);
                            Log.i("aaaaaaa", "onCreate: " + (bArrDecode[i] & 255));
                        }
                    }
                    if (FragmentCS75Set.this.olda != null) {
                        FragmentCS75Set fragmentCS75Set5 = FragmentCS75Set.this;
                        fragmentCS75Set5.OnRefreshCarSetInofo2(fragmentCS75Set5.olda);
                    }
                    if (FragmentCS75Set.this.olda != null) {
                        Message messageObtainMessage = FragmentCS75Set.this.mhandler.obtainMessage();
                        messageObtainMessage.what = CanUtils.WHAT_REFRESH_UI2;
                        messageObtainMessage.obj = FragmentCS75Set.this.olda;
                        FragmentCS75Set.this.mhandler.sendMessageDelayed(messageObtainMessage, 0L);
                    }
                    FragmentCS75Set.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
            return;
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int i;
        Log.i(TAG, "onCreateView");
        if (this.mLogoType == 316) {
            i = R.layout.fragment_yidong_console_main;
        } else {
            i = this.mLogoType == 335 ? R.layout.fragment_cs95_console_main : R.layout.fragment_cs75_console_main;
        }
        return inflater.inflate(i, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev0, R.id.BtnNext0, R.id.BtnPrev1, R.id.BtnNext1, R.id.BtnPrev2, R.id.BtnNext2, R.id.BtnPrev3, R.id.BtnNext3, R.id.BtnPrev4, R.id.BtnNext4, R.id.BtnPrev5, R.id.BtnNext5, R.id.BtnPrev6, R.id.BtnNext6, R.id.BtnPrev7, R.id.BtnNext7, R.id.BtnPrev8, R.id.BtnNext8, R.id.BtnPrev9, R.id.BtnNext9, R.id.BtnPrev10, R.id.BtnNext10, R.id.BtnPrev11, R.id.BtnNext11, R.id.BtnPrev14, R.id.BtnNext14, R.id.BtnPrev15, R.id.BtnNext15, R.id.BtnPrev16, R.id.BtnNext16, R.id.BtnPrev17, R.id.BtnNext17, R.id.BtnPrev18, R.id.BtnNext18, R.id.BtnPrev19, R.id.BtnNext19, R.id.BtnPrev20, R.id.BtnNext20, R.id.BtnPrev21, R.id.BtnNext21, R.id.BtnPrev22, R.id.BtnNext22, R.id.BtnPrev23, R.id.BtnNext23, R.id.BtnPrev24, R.id.BtnNext24, R.id.btnReset1, R.id.btnReset2, R.id.resetAirSet, R.id.BtnPrev12, R.id.BtnNext12};
        for (int i = 0; i < 51; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        LinearLayout linearLayout = (LinearLayout) this.mView.findViewById(R.id.reAddConsle);
        if (this.mLogoType != 2320 || linearLayout == null) {
            return;
        }
        linearLayout.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        byte[] bArr = {-120, 2, 1, 1};
        byte[] bArr2 = {-58, 2, 1, 1};
        int id = view.getId();
        if (id != R.id.resetAirSet) {
            switch (id) {
                case R.id.BtnNext0 /* -1609957317 */:
                    int i = this.mCS75TrackMoe;
                    if (i == 1) {
                        this.mCS75TrackMoe = 2;
                    } else if (i == 2) {
                        this.mCS75TrackMoe = 3;
                    } else if (i == 3) {
                        this.mCS75TrackMoe = 4;
                    } else if (i == 4) {
                        this.mCS75TrackMoe = 1;
                    }
                    byte[] bArr3 = {-123, 2, 1, 1};
                    bArr3[2] = (byte) this.mCS75TrackMoe;
                    bArr3[3] = (byte) (this.mBackMirror + this.mUpkeep);
                    SendCmdLstToCanbus(bArr3);
                    if (this.mProvider != null) {
                        this.mProvider.updateRecord("Sys_cs75_track_mode", "" + this.mCS75TrackMoe);
                        this.mProvider.updateRecord("Sys_cs75_Notify_remain", "" + this.mCS75NotifyRemain);
                        this.mProvider.updateRecord(SysProviderOpt.SYS_CS75_BACK_MIRROR, "" + this.mCS75BackMirror);
                    }
                    break;
                case R.id.BtnNext1 /* -1609957316 */:
                    if (this.mCS75NotifyRemain == 0) {
                        this.mCS75NotifyRemain = 1;
                    } else {
                        this.mCS75NotifyRemain = 0;
                    }
                    byte[] bArr4 = {-123, 2, 1, 1};
                    bArr4[2] = (byte) this.mCS75TrackMoe;
                    if (this.mCS75NotifyRemain == 1) {
                        this.mUpkeep = -128;
                        bArr4[3] = (byte) (this.mBackMirror - 128);
                    } else {
                        this.mUpkeep = 0;
                        bArr4[3] = (byte) (this.mBackMirror + 0);
                    }
                    SendCmdLstToCanbus(bArr4);
                    if (this.mProvider != null) {
                        this.mProvider.updateRecord("Sys_cs75_track_mode", "" + this.mCS75TrackMoe);
                        this.mProvider.updateRecord("Sys_cs75_Notify_remain", "" + this.mCS75NotifyRemain);
                        this.mProvider.updateRecord(SysProviderOpt.SYS_CS75_BACK_MIRROR, "" + this.mCS75BackMirror);
                    }
                    break;
                case R.id.BtnNext10 /* -1609957315 */:
                    if (this.mLogoType == 316) {
                        bArr2[2] = 2;
                        bArr2[3] = 1;
                        SendCmdLstToCanbus(bArr2);
                    } else {
                        bArr[2] = 8;
                        bArr[3] = 1;
                        SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.BtnNext11 /* -1609957314 */:
                    if (this.mLogoType == 316) {
                        bArr2[2] = 3;
                        bArr2[3] = 1;
                        SendCmdLstToCanbus(bArr2);
                    } else {
                        bArr[2] = 9;
                        bArr[3] = 1;
                        SendCmdLstToCanbus(bArr);
                    }
                    break;
                case R.id.BtnNext12 /* -1609957313 */:
                    bArr[2] = 19;
                    if (this.mData4 >= 5) {
                        this.mData4 = -1;
                    }
                    int i2 = this.mData4 + 1;
                    this.mData4 = i2;
                    bArr[3] = (byte) i2;
                    SendCmdLstToCanbus(bArr);
                    break;
                default:
                    switch (id) {
                        case R.id.BtnNext14 /* -1609957311 */:
                            bArr[2] = 11;
                            int i3 = this.data0b + 1;
                            this.data0b = i3;
                            if (i3 > 3) {
                                this.data0b = 3;
                            }
                            bArr[3] = (byte) this.data0b;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.BtnNext15 /* -1609957310 */:
                            bArr[2] = 13;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.BtnNext16 /* -1609957309 */:
                            bArr[2] = 12;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.BtnNext17 /* -1609957308 */:
                            bArr[2] = 16;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.BtnNext18 /* -1609957307 */:
                            bArr[2] = 15;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.BtnNext19 /* -1609957306 */:
                            bArr[2] = 14;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.BtnNext2 /* -1609957305 */:
                            if (this.mCS75BackMirror == 0) {
                                this.mCS75BackMirror = 1;
                            } else {
                                this.mCS75BackMirror = 0;
                            }
                            byte[] bArr5 = {-123, 2, 1, 1};
                            bArr5[2] = (byte) this.mCS75TrackMoe;
                            if (this.mCS75BackMirror == 1) {
                                this.mBackMirror = 64;
                                bArr5[3] = (byte) (64 + this.mUpkeep);
                            } else {
                                this.mBackMirror = 0;
                                bArr5[3] = (byte) (this.mUpkeep + 0);
                            }
                            if (this.mLogoType == 335) {
                                if (this.mCS75BackMirror == 1) {
                                    bArr[2] = 5;
                                    bArr[3] = 1;
                                } else {
                                    bArr[2] = 5;
                                    bArr[3] = 0;
                                }
                                SendCmdLstToCanbus(bArr);
                            }
                            SendCmdLstToCanbus(bArr5);
                            if (this.mProvider != null) {
                                this.mProvider.updateRecord("Sys_cs75_track_mode", "" + this.mCS75TrackMoe);
                                this.mProvider.updateRecord("Sys_cs75_Notify_remain", "" + this.mCS75NotifyRemain);
                                this.mProvider.updateRecord(SysProviderOpt.SYS_CS75_BACK_MIRROR, "" + this.mCS75BackMirror);
                            }
                            break;
                        case R.id.BtnNext20 /* -1609957304 */:
                            bArr[2] = 18;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.BtnNext21 /* -1609957303 */:
                            bArr[2] = 17;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.BtnNext22 /* -1609957302 */:
                            bArr[2] = 20;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.BtnNext23 /* -1609957301 */:
                            bArr[2] = 33;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        case R.id.BtnNext24 /* -1609957300 */:
                            bArr[2] = 34;
                            bArr[3] = 1;
                            SendCmdLstToCanbus(bArr);
                            break;
                        default:
                            switch (id) {
                                case R.id.BtnNext3 /* -1609957298 */:
                                    bArr[2] = 0;
                                    bArr[3] = 1;
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                case R.id.BtnNext4 /* -1609957297 */:
                                    bArr[2] = 1;
                                    bArr[3] = 1;
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                case R.id.BtnNext5 /* -1609957296 */:
                                    bArr[2] = 2;
                                    bArr[3] = 1;
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                case R.id.BtnNext6 /* -1609957295 */:
                                    bArr[2] = 3;
                                    int i4 = this.mData1 + 1;
                                    this.mData1 = i4;
                                    if (i4 > 4) {
                                        bArr[3] = 0;
                                    } else {
                                        bArr[3] = (byte) i4;
                                    }
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                case R.id.BtnNext7 /* -1609957294 */:
                                    String str = TAG;
                                    Log.i(str, "onClick: BtnNext7");
                                    bArr[2] = 4;
                                    int i5 = this.mData2 + 1;
                                    this.mData2 = i5;
                                    if (i5 > 3) {
                                        bArr[3] = 0;
                                    } else {
                                        bArr[3] = (byte) i5;
                                    }
                                    Log.i(str, "onClick: BtnNext7" + EventUtils.bytesToHexString(bArr));
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                case R.id.BtnNext8 /* -1609957293 */:
                                    bArr[2] = 6;
                                    bArr[3] = 1;
                                    SendCmdLstToCanbus(bArr);
                                    break;
                                case R.id.BtnNext9 /* -1609957292 */:
                                    if (this.mLogoType == 316) {
                                        bArr2[2] = 1;
                                        bArr2[3] = 1;
                                        SendCmdLstToCanbus(bArr2);
                                    } else {
                                        bArr[2] = 7;
                                        bArr[3] = 1;
                                        SendCmdLstToCanbus(bArr);
                                    }
                                    break;
                                default:
                                    switch (id) {
                                        case R.id.BtnPrev0 /* -1609956841 */:
                                            int i6 = this.mCS75TrackMoe;
                                            if (i6 == 1) {
                                                this.mCS75TrackMoe = 2;
                                            } else if (i6 == 2) {
                                                this.mCS75TrackMoe = 3;
                                            } else if (i6 == 3) {
                                                this.mCS75TrackMoe = 4;
                                            } else if (i6 == 4) {
                                                this.mCS75TrackMoe = 1;
                                            }
                                            byte[] bArr6 = {-123, 2, 1, 1};
                                            bArr6[2] = (byte) this.mCS75TrackMoe;
                                            bArr6[3] = (byte) (this.mBackMirror + this.mUpkeep);
                                            SendCmdLstToCanbus(bArr6);
                                            if (this.mProvider != null) {
                                                this.mProvider.updateRecord("Sys_cs75_track_mode", "" + this.mCS75TrackMoe);
                                                this.mProvider.updateRecord("Sys_cs75_Notify_remain", "" + this.mCS75NotifyRemain);
                                                this.mProvider.updateRecord(SysProviderOpt.SYS_CS75_BACK_MIRROR, "" + this.mCS75BackMirror);
                                            }
                                            break;
                                        case R.id.BtnPrev1 /* -1609956840 */:
                                            if (this.mCS75NotifyRemain == 0) {
                                                this.mCS75NotifyRemain = 1;
                                            } else {
                                                this.mCS75NotifyRemain = 0;
                                            }
                                            byte[] bArr7 = {-123, 2, 1, 1};
                                            bArr7[2] = (byte) this.mCS75TrackMoe;
                                            if (this.mCS75NotifyRemain == 1) {
                                                this.mUpkeep = -128;
                                                bArr7[3] = (byte) (this.mBackMirror - 128);
                                            } else {
                                                this.mUpkeep = 0;
                                                bArr7[3] = (byte) (this.mBackMirror + 0);
                                            }
                                            SendCmdLstToCanbus(bArr7);
                                            if (this.mProvider != null) {
                                                this.mProvider.updateRecord("Sys_cs75_track_mode", "" + this.mCS75TrackMoe);
                                                this.mProvider.updateRecord("Sys_cs75_Notify_remain", "" + this.mCS75NotifyRemain);
                                                this.mProvider.updateRecord(SysProviderOpt.SYS_CS75_BACK_MIRROR, "" + this.mCS75BackMirror);
                                            }
                                            break;
                                        case R.id.BtnPrev10 /* -1609956839 */:
                                            if (this.mLogoType == 316) {
                                                bArr2[2] = 2;
                                                bArr2[3] = 0;
                                                SendCmdLstToCanbus(bArr2);
                                            } else {
                                                bArr[2] = 8;
                                                bArr[3] = 0;
                                                SendCmdLstToCanbus(bArr);
                                            }
                                            break;
                                        case R.id.BtnPrev11 /* -1609956838 */:
                                            if (this.mLogoType == 316) {
                                                bArr2[2] = 3;
                                                bArr2[3] = 0;
                                                SendCmdLstToCanbus(bArr2);
                                            } else {
                                                bArr[2] = 9;
                                                bArr[3] = 0;
                                                SendCmdLstToCanbus(bArr);
                                            }
                                            break;
                                        case R.id.BtnPrev12 /* -1609956837 */:
                                            bArr[2] = 19;
                                            if (this.mData4 <= 0) {
                                                this.mData4 = 6;
                                            }
                                            int i7 = this.mData4 - 1;
                                            this.mData4 = i7;
                                            bArr[3] = (byte) i7;
                                            SendCmdLstToCanbus(bArr);
                                            break;
                                        default:
                                            switch (id) {
                                                case R.id.BtnPrev14 /* -1609956835 */:
                                                    bArr[2] = 11;
                                                    int i8 = this.data0b - 1;
                                                    this.data0b = i8;
                                                    if (i8 < 0) {
                                                        this.data0b = 0;
                                                    }
                                                    bArr[3] = (byte) this.data0b;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                case R.id.BtnPrev15 /* -1609956834 */:
                                                    bArr[2] = 13;
                                                    bArr[3] = 0;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                case R.id.BtnPrev16 /* -1609956833 */:
                                                    bArr[2] = 12;
                                                    bArr[3] = 0;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                case R.id.BtnPrev17 /* -1609956832 */:
                                                    bArr[2] = 16;
                                                    bArr[3] = 0;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                case R.id.BtnPrev18 /* -1609956831 */:
                                                    bArr[2] = 15;
                                                    bArr[3] = 0;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                case R.id.BtnPrev19 /* -1609956830 */:
                                                    bArr[2] = 14;
                                                    bArr[3] = 0;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                case R.id.BtnPrev2 /* -1609956829 */:
                                                    if (this.mCS75BackMirror == 0) {
                                                        this.mCS75BackMirror = 1;
                                                    } else {
                                                        this.mCS75BackMirror = 0;
                                                    }
                                                    byte[] bArr8 = {-123, 2, 1, 1};
                                                    bArr8[2] = (byte) this.mCS75TrackMoe;
                                                    if (this.mCS75BackMirror == 1) {
                                                        this.mBackMirror = 64;
                                                        bArr8[3] = (byte) (64 + this.mUpkeep);
                                                    } else {
                                                        this.mBackMirror = 0;
                                                        bArr8[3] = (byte) (this.mUpkeep + 0);
                                                    }
                                                    if (this.mLogoType == 335) {
                                                        if (this.mCS75BackMirror == 1) {
                                                            bArr[2] = 5;
                                                            bArr[3] = 1;
                                                        } else {
                                                            bArr[2] = 5;
                                                            bArr[3] = 0;
                                                        }
                                                        SendCmdLstToCanbus(bArr);
                                                    }
                                                    SendCmdLstToCanbus(bArr8);
                                                    if (this.mProvider != null) {
                                                        this.mProvider.updateRecord("Sys_cs75_track_mode", "" + this.mCS75TrackMoe);
                                                        this.mProvider.updateRecord("Sys_cs75_Notify_remain", "" + this.mCS75NotifyRemain);
                                                        this.mProvider.updateRecord(SysProviderOpt.SYS_CS75_BACK_MIRROR, "" + this.mCS75BackMirror);
                                                    }
                                                    break;
                                                case R.id.BtnPrev20 /* -1609956828 */:
                                                    bArr[2] = 18;
                                                    bArr[3] = 0;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                case R.id.BtnPrev21 /* -1609956827 */:
                                                    bArr[2] = 17;
                                                    bArr[3] = 0;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                case R.id.BtnPrev22 /* -1609956826 */:
                                                    bArr[2] = 20;
                                                    bArr[3] = 0;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                case R.id.BtnPrev23 /* -1609956825 */:
                                                    bArr[2] = 33;
                                                    bArr[3] = 0;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                case R.id.BtnPrev24 /* -1609956824 */:
                                                    bArr[2] = 34;
                                                    bArr[3] = 0;
                                                    SendCmdLstToCanbus(bArr);
                                                    break;
                                                default:
                                                    switch (id) {
                                                        case R.id.BtnPrev3 /* -1609956822 */:
                                                            bArr[2] = 0;
                                                            bArr[3] = 0;
                                                            SendCmdLstToCanbus(bArr);
                                                            break;
                                                        case R.id.BtnPrev4 /* -1609956821 */:
                                                            bArr[2] = 1;
                                                            bArr[3] = 0;
                                                            SendCmdLstToCanbus(bArr);
                                                            break;
                                                        case R.id.BtnPrev5 /* -1609956820 */:
                                                            bArr[2] = 2;
                                                            bArr[3] = 0;
                                                            SendCmdLstToCanbus(bArr);
                                                            break;
                                                        case R.id.BtnPrev6 /* -1609956819 */:
                                                            bArr[2] = 3;
                                                            int i9 = this.mData1 - 1;
                                                            this.mData1 = i9;
                                                            if (i9 < 0) {
                                                                bArr[3] = 4;
                                                            } else {
                                                                bArr[3] = (byte) i9;
                                                            }
                                                            SendCmdLstToCanbus(bArr);
                                                            break;
                                                        case R.id.BtnPrev7 /* -1609956818 */:
                                                            bArr[2] = 4;
                                                            int i10 = this.mData2 - 1;
                                                            this.mData2 = i10;
                                                            if (i10 < 0) {
                                                                bArr[3] = 3;
                                                            } else {
                                                                bArr[3] = (byte) i10;
                                                            }
                                                            SendCmdLstToCanbus(bArr);
                                                            break;
                                                        case R.id.BtnPrev8 /* -1609956817 */:
                                                            bArr[2] = 6;
                                                            bArr[3] = 0;
                                                            SendCmdLstToCanbus(bArr);
                                                            break;
                                                        case R.id.BtnPrev9 /* -1609956816 */:
                                                            if (this.mLogoType == 316) {
                                                                bArr2[2] = 1;
                                                                bArr2[3] = 0;
                                                                SendCmdLstToCanbus(bArr2);
                                                            } else {
                                                                bArr[2] = 7;
                                                                bArr[3] = 0;
                                                                SendCmdLstToCanbus(bArr);
                                                            }
                                                            break;
                                                        default:
                                                            switch (id) {
                                                                case R.id.btnReset1 /* -1609954500 */:
                                                                    bArr[2] = 10;
                                                                    bArr[3] = 0;
                                                                    SendCmdLstToCanbus(bArr);
                                                                    break;
                                                                case R.id.btnReset2 /* -1609954499 */:
                                                                    bArr[2] = -1;
                                                                    bArr[3] = 0;
                                                                    SendCmdLstToCanbus(bArr);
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
        } else if (this.mLogoType == 316) {
            bArr2[2] = 4;
            bArr2[3] = 1;
            SendCmdLstToCanbus(bArr2);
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
        if (this.mAirSupplierID == 0) {
            return;
        }
        m_stBasicInfo = BnrCS75Can.GetstBasicInfo();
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

    public void OnRefreshCarSetInofo3(byte[] bydata) {
        View view;
        if (bydata == null || (view = this.mView) == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.TvMode9);
        if ((bydata[3] & 4) > 0) {
            if (textView != null) {
                textView.setText(R.string.lb_on);
            }
        } else if (textView != null) {
            textView.setText(R.string.lb_off);
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.TvMode10);
        if ((bydata[3] & 2) > 0) {
            if (textView2 != null) {
                textView2.setText(R.string.lb_on);
            }
        } else if (textView2 != null) {
            textView2.setText(R.string.lb_off);
        }
        TextView textView3 = (TextView) this.mView.findViewById(R.id.TvMode11);
        if ((bydata[3] & 1) > 0) {
            if (textView3 != null) {
                textView3.setText(R.string.lb_on);
            }
        } else if (textView3 != null) {
            textView3.setText(R.string.lb_off);
        }
    }

    public void OnRefreshCarSetInofo2(byte[] bydata) {
        View view;
        String str = TAG;
        Log.i(str, "OnRefreshCarSetInofo2: " + EventUtils.bytesToHexString(bydata));
        if (bydata == null || bydata.length < 7 || (view = this.mView) == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.TvMode3);
        if ((bydata[3] & 128) > 0) {
            if (textView != null) {
                textView.setText(R.string.lbl_only_drivers_door);
            }
        } else if (textView != null) {
            textView.setText(R.string.lbl_all_the_doors);
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.TvMode4);
        if ((bydata[3] & 64) > 0) {
            if (textView2 != null) {
                textView2.setText(R.string.lb_on);
            }
        } else if (textView2 != null) {
            textView2.setText(R.string.lb_off);
        }
        TextView textView3 = (TextView) this.mView.findViewById(R.id.TvMode5);
        if ((bydata[3] & 32) > 0) {
            if (textView3 != null) {
                textView3.setText(R.string.lb_on);
            }
        } else if (textView3 != null) {
            textView3.setText(R.string.lb_off);
        }
        int i = (bydata[4] & 224) >> 5;
        this.mData1 = i;
        TextView textView4 = (TextView) this.mView.findViewById(R.id.TvMode6);
        if (i < 5 && textView4 != null) {
            textView4.setText(this.StrTimeList0[i]);
        }
        int i2 = (bydata[4] & 24) >> 3;
        this.mData2 = i2;
        TextView textView5 = (TextView) this.mView.findViewById(R.id.TvMode7);
        if (i2 < 4 && textView5 != null) {
            textView5.setText(this.StrTimeList1[i2]);
        }
        TextView textView6 = (TextView) this.mView.findViewById(R.id.TvMode8);
        if ((bydata[5] & 64) > 0) {
            if (textView6 != null) {
                textView6.setText(R.string.lb_on);
            }
        } else if (textView6 != null) {
            textView6.setText(R.string.lb_off);
        }
        TextView textView7 = (TextView) this.mView.findViewById(R.id.TvMode9);
        if ((bydata[6] & 128) > 0) {
            if (textView7 != null) {
                textView7.setText(R.string.lb_on);
            }
        } else if (textView7 != null) {
            textView7.setText(R.string.lb_off);
        }
        int i3 = (bydata[6] & 96) >> 5;
        this.mData3 = i3;
        TextView textView8 = (TextView) this.mView.findViewById(R.id.TvMode10);
        if (i3 < 3 && textView8 != null) {
            textView8.setText(this.StrTimeList2[i3]);
        }
        TextView textView9 = (TextView) this.mView.findViewById(R.id.TvMode11);
        if ((bydata[6] & 16) > 0) {
            if (textView9 != null) {
                textView9.setText(R.string.lb_on);
            }
        } else if (textView9 != null) {
            textView9.setText(R.string.lb_off);
        }
        if (bydata.length > 11) {
            TextView textView10 = (TextView) this.mView.findViewById(R.id.TvMode17);
            if ((bydata[10] & 4) > 0) {
                if (textView10 != null) {
                    textView10.setText(R.string.lb_on);
                }
            } else if (textView10 != null) {
                textView10.setText(R.string.lb_off);
            }
            TextView textView11 = (TextView) this.mView.findViewById(R.id.TvMode18);
            if ((bydata[10] & 2) > 0) {
                if (textView11 != null) {
                    textView11.setText(R.string.lb_on);
                }
            } else if (textView11 != null) {
                textView11.setText(R.string.lb_off);
            }
            TextView textView12 = (TextView) this.mView.findViewById(R.id.TvMode19);
            if ((bydata[10] & 1) > 0) {
                if (textView12 != null) {
                    textView12.setText(R.string.lb_on);
                }
            } else if (textView12 != null) {
                textView12.setText(R.string.lb_off);
            }
            TextView textView13 = (TextView) this.mView.findViewById(R.id.TvMode20);
            if ((bydata[11] & 2) > 0) {
                if (textView13 != null) {
                    textView13.setText(R.string.lb_on);
                }
            } else if (textView13 != null) {
                textView13.setText(R.string.lb_off);
            }
            TextView textView14 = (TextView) this.mView.findViewById(R.id.TvMode21);
            if ((bydata[11] & 1) > 0) {
                if (textView14 != null) {
                    textView14.setText(R.string.lbl_hight);
                }
            } else if (textView14 != null) {
                textView14.setText(R.string.lb_normal);
            }
            TextView textView15 = (TextView) this.mView.findViewById(R.id.TvMode14);
            Log.i(str, "OnRefreshCarSetInofo2:(bydata[8] & 0x03) == " + (bydata[8] & 3));
            if ((bydata[8] & 3) == 0) {
                if (textView15 != null) {
                    textView15.setText(R.string.lb_off);
                }
            } else if ((bydata[8] & 3) == 1) {
                if (textView15 != null) {
                    textView15.setText(R.string.lbl_recognize_only_prompts);
                }
            } else if ((bydata[8] & 3) == 2) {
                if (textView15 != null) {
                    textView15.setText(R.string.lbl_disappear_only_prompt);
                }
            } else if ((bydata[8] & 3) == 3 && textView15 != null) {
                textView15.setText(R.string.lbl_identify_and_disappear);
            }
            TextView textView16 = (TextView) this.mView.findViewById(R.id.TvMode15);
            if ((bydata[9] & 2) > 0) {
                if (textView16 != null) {
                    textView16.setText(R.string.lb_on);
                }
            } else if (textView16 != null) {
                textView16.setText(R.string.lb_off);
            }
            TextView textView17 = (TextView) this.mView.findViewById(R.id.TvMode16);
            if ((bydata[9] & 1) > 0) {
                if (textView17 != null) {
                    textView17.setText(R.string.lb_on);
                }
            } else if (textView17 != null) {
                textView17.setText(R.string.lb_off);
            }
        }
        TextView textView18 = (TextView) this.mView.findViewById(R.id.TvMode22);
        if ((4 & bydata[4]) > 0) {
            if (textView18 != null) {
                textView18.setText(R.string.lb_on);
            }
        } else if (textView18 != null) {
            textView18.setText(R.string.lb_off);
        }
        TextView textView19 = (TextView) this.mView.findViewById(R.id.TvMode23);
        if ((bydata[5] & 32) > 0) {
            if (textView19 != null) {
                textView19.setText(R.string.lb_on);
            }
        } else if (textView19 != null) {
            textView19.setText(R.string.lb_off);
        }
        TextView textView20 = (TextView) this.mView.findViewById(R.id.TvMode24);
        if ((bydata[5] & 16) > 0) {
            if (textView20 != null) {
                textView20.setText(R.string.lb_on);
            }
        } else if (textView20 != null) {
            textView20.setText(R.string.lb_off);
        }
        int i4 = bydata[7] & 7;
        TextView textView21 = (TextView) this.mView.findViewById(R.id.TvMode12);
        if (i4 <= 0 || i4 >= 6) {
            if (textView21 != null) {
                textView21.setText(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            }
        } else if (textView21 != null) {
            textView21.setText(i4 + "");
        }
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        this.mCS75BackMirror = m_stBasicInfo.mCS75BackMirror;
        WgtSetText(R.id.TvRemainMaintenanceMile, m_stBasicInfo.iRemainMaintenanceMile + "KM");
        int i = this.mCS75TrackMoe;
        if (i == 1) {
            string = getString(R.string.lbl_normal_model);
        } else if (i == 2) {
            string = getString(R.string.lbl_parallel_model);
        } else if (i != 3 && i == 4) {
            string = getString(R.string.lbl_Invalid);
        } else {
            string = getString(R.string.lbl_subline_off);
        }
        WgtSetText(R.id.TvParkMode, string);
        if (this.mCS75NotifyRemain == 1) {
            string2 = getString(R.string.lbl_prompt);
        } else {
            string2 = getString(R.string.lbl_no_prompt);
        }
        WgtSetText(R.id.TvNotifyRemainMaintenance, string2);
        if (this.mCS75BackMirror == 1) {
            string3 = getString(R.string.lb_on);
        } else {
            string3 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.TvFoldBackMirror, string3);
    }

    void registerReceiver() {
        if (this.hasRegist) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CS75_CAR_SET_INFO_CMD);
        getActivity().registerReceiver(this.mModule, intentFilter);
        this.hasRegist = true;
    }

    public void unregisterReceiver() {
        if (this.hasRegist) {
            getActivity().unregisterReceiver(this.mModule);
            this.hasRegist = false;
        }
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.CS75_CAR_SET_INFO_CMD)) {
                Message messageObtainMessage = FragmentCS75Set.this.mhandler.obtainMessage(CanUtils.WHAT_REFRESH_UI2, null);
                messageObtainMessage.obj = intent.getByteArrayExtra(EventUtils.CS75_CAR_SET_INFO);
                FragmentCS75Set.this.mhandler.sendMessage(messageObtainMessage);
            }
        }
    }
}
