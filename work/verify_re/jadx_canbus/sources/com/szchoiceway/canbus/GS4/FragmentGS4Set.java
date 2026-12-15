package com.szchoiceway.canbus.GS4;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.Calendar;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentGS4Set extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentGS4Set";
    private static final int WHAT_START_ANIMATION = 34825;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private TextView mTvTimeResidue = null;
    private ImageView mImgNormal = null;
    private ImageView mImgCharge = null;
    private ProgressBar mCharge_progress = null;
    private ImageView mImgAnimation1 = null;
    private ImageView mImgAnimation2 = null;
    private ImageView mImgAnimation3 = null;
    private ImageView mImgAnimation4 = null;
    private ImageView mImgAnimation5 = null;
    private ImageView mImgDian = null;
    private int mImgAnimation1Num = 0;
    private int mImgAnimation2Num = 0;
    private int mImgAnimation3Num = 0;
    private int mImgAnimation4Num = 0;
    private int mImgAnimation5Num = 0;
    byte[] byPowerCmdLst = {-96, 6, 0, 0, 0, 0, 0, 0};
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.GS4.FragmentGS4Set.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4096) {
                FragmentGS4Set.this.GetstBasicInfo();
                FragmentGS4Set.this.OnRefreshCarSetInofo();
                return;
            }
            if (i != FragmentGS4Set.WHAT_START_ANIMATION) {
                return;
            }
            stBasicInfo stbasicinfo = FragmentGS4Set.m_stBasicInfo;
            switch (stBasicInfo.byChargingState) {
                case 2:
                    if (FragmentGS4Set.this.mImgAnimation3 != null) {
                        if (FragmentGS4Set.this.mImgAnimation3Num == 0) {
                            FragmentGS4Set.this.mImgAnimation3.setBackgroundResource(R.drawable.hou_1_gs4);
                            FragmentGS4Set.this.mImgAnimation3Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation3.setBackgroundResource(R.drawable.hou_2_gs4);
                            FragmentGS4Set.this.mImgAnimation3Num = 0;
                        }
                    }
                    break;
                case 3:
                case 5:
                    if (FragmentGS4Set.this.mImgAnimation1 != null) {
                        if (FragmentGS4Set.this.mImgAnimation1Num == 0) {
                            FragmentGS4Set.this.mImgAnimation1.setBackgroundResource(R.drawable.shangni_1_gs4);
                            FragmentGS4Set.this.mImgAnimation1Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation1.setBackgroundResource(R.drawable.shangni_2_gs4);
                            FragmentGS4Set.this.mImgAnimation1Num = 0;
                        }
                    }
                    if (FragmentGS4Set.this.mImgAnimation3 != null) {
                        if (FragmentGS4Set.this.mImgAnimation3Num == 0) {
                            FragmentGS4Set.this.mImgAnimation3.setBackgroundResource(R.drawable.qian_1_gs4);
                            FragmentGS4Set.this.mImgAnimation3Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation3.setBackgroundResource(R.drawable.qian_2_gs4);
                            FragmentGS4Set.this.mImgAnimation3Num = 0;
                        }
                    }
                    if (FragmentGS4Set.this.mImgAnimation4 != null) {
                        if (FragmentGS4Set.this.mImgAnimation4Num == 0) {
                            FragmentGS4Set.this.mImgAnimation4.setBackgroundResource(R.drawable.xiani_1_gs4);
                            FragmentGS4Set.this.mImgAnimation4Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation4.setBackgroundResource(R.drawable.xiani_2_gs4);
                            FragmentGS4Set.this.mImgAnimation4Num = 0;
                        }
                    }
                    break;
                case 4:
                    if (FragmentGS4Set.this.mImgAnimation1 != null) {
                        if (FragmentGS4Set.this.mImgAnimation1Num == 0) {
                            FragmentGS4Set.this.mImgAnimation1.setBackgroundResource(R.drawable.shangni_1_gs4);
                            FragmentGS4Set.this.mImgAnimation1Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation1.setBackgroundResource(R.drawable.shangni_2_gs4);
                            FragmentGS4Set.this.mImgAnimation1Num = 0;
                        }
                    }
                    if (FragmentGS4Set.this.mImgAnimation4 != null) {
                        if (FragmentGS4Set.this.mImgAnimation4Num == 0) {
                            FragmentGS4Set.this.mImgAnimation4.setBackgroundResource(R.drawable.xiani_1_gs4);
                            FragmentGS4Set.this.mImgAnimation4Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation4.setBackgroundResource(R.drawable.xiani_2_gs4);
                            FragmentGS4Set.this.mImgAnimation4Num = 0;
                        }
                    }
                    break;
                case 6:
                    if (FragmentGS4Set.this.mImgAnimation1 != null) {
                        if (FragmentGS4Set.this.mImgAnimation1Num == 0) {
                            FragmentGS4Set.this.mImgAnimation1.setBackgroundResource(R.drawable.shangni_1d_gs4);
                            FragmentGS4Set.this.mImgAnimation1Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation1.setBackgroundResource(R.drawable.shangni_2d_gs4);
                            FragmentGS4Set.this.mImgAnimation1Num = 0;
                        }
                    }
                    if (FragmentGS4Set.this.mImgAnimation4 != null) {
                        if (FragmentGS4Set.this.mImgAnimation4Num == 0) {
                            FragmentGS4Set.this.mImgAnimation4.setBackgroundResource(R.drawable.xiani_1d_gs4);
                            FragmentGS4Set.this.mImgAnimation4Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation4.setBackgroundResource(R.drawable.xiani_2d_gs4);
                            FragmentGS4Set.this.mImgAnimation4Num = 0;
                        }
                    }
                    break;
                case 7:
                    if (FragmentGS4Set.this.mImgAnimation1 != null) {
                        if (FragmentGS4Set.this.mImgAnimation1Num == 0) {
                            FragmentGS4Set.this.mImgAnimation1.setBackgroundResource(R.drawable.shangni_1_gs4);
                            FragmentGS4Set.this.mImgAnimation1Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation1.setBackgroundResource(R.drawable.shangni_2d_gs4);
                            FragmentGS4Set.this.mImgAnimation1Num = 0;
                        }
                    }
                    if (FragmentGS4Set.this.mImgAnimation3 != null) {
                        if (FragmentGS4Set.this.mImgAnimation3Num == 0) {
                            FragmentGS4Set.this.mImgAnimation3.setBackgroundResource(R.drawable.qian_1_gs4);
                            FragmentGS4Set.this.mImgAnimation3Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation3.setBackgroundResource(R.drawable.qian_2_gs4);
                            FragmentGS4Set.this.mImgAnimation3Num = 0;
                        }
                    }
                    if (FragmentGS4Set.this.mImgAnimation4 != null) {
                        if (FragmentGS4Set.this.mImgAnimation4Num == 0) {
                            FragmentGS4Set.this.mImgAnimation4.setBackgroundResource(R.drawable.xiani_1_gs4);
                            FragmentGS4Set.this.mImgAnimation4Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation4.setBackgroundResource(R.drawable.xiani_2d_gs4);
                            FragmentGS4Set.this.mImgAnimation4Num = 0;
                        }
                    }
                    break;
                case 8:
                    if (FragmentGS4Set.this.mImgAnimation2 != null) {
                        if (FragmentGS4Set.this.mImgAnimation2Num == 0) {
                            FragmentGS4Set.this.mImgAnimation2.setBackgroundResource(R.drawable.shangshun_1_gs4);
                            FragmentGS4Set.this.mImgAnimation2Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation2.setBackgroundResource(R.drawable.shangshun_2_gs4);
                            FragmentGS4Set.this.mImgAnimation2Num = 0;
                        }
                    }
                    if (FragmentGS4Set.this.mImgAnimation3 != null) {
                        if (FragmentGS4Set.this.mImgAnimation3Num == 0) {
                            FragmentGS4Set.this.mImgAnimation3.setBackgroundResource(R.drawable.hou_1_gs4);
                            FragmentGS4Set.this.mImgAnimation3Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation3.setBackgroundResource(R.drawable.hou_2_gs4);
                            FragmentGS4Set.this.mImgAnimation3Num = 0;
                        }
                    }
                    if (FragmentGS4Set.this.mImgAnimation5 != null) {
                        if (FragmentGS4Set.this.mImgAnimation5Num == 0) {
                            FragmentGS4Set.this.mImgAnimation5.setBackgroundResource(R.drawable.xiashun_1_gs4);
                            FragmentGS4Set.this.mImgAnimation5Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation5.setBackgroundResource(R.drawable.xiashun_2_gs4);
                            FragmentGS4Set.this.mImgAnimation5Num = 0;
                        }
                    }
                    break;
                case 9:
                    if (FragmentGS4Set.this.mImgAnimation1 != null) {
                        if (FragmentGS4Set.this.mImgAnimation1Num == 0) {
                            FragmentGS4Set.this.mImgAnimation1.setBackgroundResource(R.drawable.shangni_1_gs4);
                            FragmentGS4Set.this.mImgAnimation1Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation1.setBackgroundResource(R.drawable.shangni_2_gs4);
                            FragmentGS4Set.this.mImgAnimation1Num = 0;
                        }
                    }
                    if (FragmentGS4Set.this.mImgAnimation3 != null) {
                        if (FragmentGS4Set.this.mImgAnimation3Num == 0) {
                            FragmentGS4Set.this.mImgAnimation3.setBackgroundResource(R.drawable.hou_1_gs4);
                            FragmentGS4Set.this.mImgAnimation3Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation3.setBackgroundResource(R.drawable.hou_2_gs4);
                            FragmentGS4Set.this.mImgAnimation3Num = 0;
                        }
                    }
                    if (FragmentGS4Set.this.mImgAnimation4 != null) {
                        if (FragmentGS4Set.this.mImgAnimation4Num == 0) {
                            FragmentGS4Set.this.mImgAnimation4.setBackgroundResource(R.drawable.xiani_1_gs4);
                            FragmentGS4Set.this.mImgAnimation4Num = 1;
                        } else {
                            FragmentGS4Set.this.mImgAnimation4.setBackgroundResource(R.drawable.xiani_2_gs4);
                            FragmentGS4Set.this.mImgAnimation4Num = 0;
                        }
                    }
                    break;
            }
            FragmentGS4Set.this.mhandler.removeMessages(FragmentGS4Set.WHAT_START_ANIMATION);
            FragmentGS4Set.this.mhandler.sendEmptyMessageDelayed(FragmentGS4Set.WHAT_START_ANIMATION, 300L);
        }
    };

    public static int BIT_OFF(int val, int pos) {
        return val & (~(1 << pos));
    }

    public static int BIT_ON(int val, int pos) {
        return val | (1 << pos);
    }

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
        SendCmdLstToCanbus(new byte[]{-112, 2, 50, 0});
        SendCmdLstToCanbus(new byte[]{-112, 2, 107, 0});
        SendCmdLstToCanbus(new byte[]{-112, 2, 108, 0});
        SendCmdLstToCanbus(new byte[]{-112, 2, 109, 0});
        SendCmdLstToCanbus(new byte[]{-112, 2, 110, 0});
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_gs4_set, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnNext_ZhongkongSet10, R.id.BtnPrev_ZhongkongSet11, R.id.BtnNext_ZhongkongSet11, R.id.BtnPrev_ZhongkongSet12, R.id.BtnNext_ZhongkongSet12, R.id.BtnPrev_ZhongkongSet13, R.id.BtnNext_ZhongkongSet13, R.id.BtnPrev_ZhongkongSet14, R.id.BtnNext_ZhongkongSet14, R.id.BtnPrev_ZhongkongSet15, R.id.BtnNext_ZhongkongSet15, R.id.BtnPrev_ZhongkongSet16, R.id.BtnNext_ZhongkongSet16, R.id.BtnPrev_ZhongkongSet17, R.id.BtnNext_ZhongkongSet17, R.id.BtnPrev_ZhongkongSet18, R.id.BtnNext_ZhongkongSet18, R.id.BtnPrev_ZhongkongSet19, R.id.BtnNext_ZhongkongSet19, R.id.BtnPrev_ZhongkongSet20, R.id.BtnNext_ZhongkongSet20, R.id.BtnPrev_ZhongkongSet21, R.id.BtnNext_ZhongkongSet21, R.id.BtnPrev_ZhongkongSet22, R.id.BtnNext_ZhongkongSet22, R.id.BtnPrev_ZhongkongSet23, R.id.BtnNext_ZhongkongSet23, R.id.BtnPrev_ZhongkongSet24, R.id.BtnNext_ZhongkongSet24, R.id.BtnPrev_ZhongkongSet25, R.id.BtnNext_ZhongkongSet25, R.id.BtnPrev_ZhongkongSet26, R.id.BtnNext_ZhongkongSet26, R.id.BtnPrev_ZhongkongSet27, R.id.BtnNext_ZhongkongSet27, R.id.BtnPrev_ZhongkongSet28, R.id.BtnNext_ZhongkongSet28, R.id.BtnPrev_ZhongkongSet29, R.id.BtnNext_ZhongkongSet29, R.id.BtnPrev_ZhongkongSet30, R.id.BtnNext_ZhongkongSet30, R.id.BtnPrev_ZhongkongSet31, R.id.BtnNext_ZhongkongSet31, R.id.BtnPrev_ZhongkongSet32, R.id.BtnNext_ZhongkongSet32, R.id.BtnPrev_ZhongkongSet33, R.id.BtnNext_ZhongkongSet33, R.id.BtnPrev_ZhongkongSet34, R.id.BtnNext_ZhongkongSet34, R.id.BtnPrev_ZhongkongSet35, R.id.BtnNext_ZhongkongSet35, R.id.BtnPrev_ZhongkongSet36, R.id.BtnNext_ZhongkongSet36, R.id.BtnPrev_ZhongkongSet37, R.id.BtnNext_ZhongkongSet37, R.id.BtnPrev_ZhongkongSet38, R.id.BtnNext_ZhongkongSet38, R.id.BtnPrev_ZhongkongSet39, R.id.BtnNext_ZhongkongSet39, R.id.BtnPrev_ZhongkongSet40, R.id.BtnNext_ZhongkongSet40, R.id.BtnPrev_ZhongkongSet41, R.id.BtnNext_ZhongkongSet41, R.id.BtnPrev_ZhongkongSet42, R.id.BtnNext_ZhongkongSet42, R.id.BtnPrev_ZhongkongSet43, R.id.BtnNext_ZhongkongSet43, R.id.BtnPrev_ZhongkongSet44, R.id.BtnNext_ZhongkongSet44, R.id.BtnPrev_ZhongkongSet45, R.id.BtnNext_ZhongkongSet45, R.id.BtnPrev_ZhongkongSet46, R.id.BtnNext_ZhongkongSet46, R.id.BtnPrev_ZhongkongSet47, R.id.BtnNext_ZhongkongSet47, R.id.BtnPrev_ZhongkongSet48, R.id.BtnNext_ZhongkongSet48, R.id.BtnPrev_ZhongkongSet49, R.id.BtnNext_ZhongkongSet49, R.id.BtnPrev_ZhongkongSet50, R.id.BtnNext_ZhongkongSet50, R.id.BtnPrev_ZhongkongSet51, R.id.BtnNext_ZhongkongSet51, R.id.BtnPrev_ZhongkongSet52, R.id.BtnNext_ZhongkongSet52, R.id.BtnPrev_ZhongkongSet53, R.id.BtnNext_ZhongkongSet53, R.id.btnFactoryReset, R.id.BtnPrev_ZhongkongSet54, R.id.BtnNext_ZhongkongSet54, R.id.charging1, R.id.charging2, R.id.charging3, R.id.time1Up, R.id.time1Down, R.id.time2Up, R.id.time2Down, R.id.time3Up, R.id.time3Down, R.id.time4Up, R.id.time4Down, R.id.week1, R.id.week2, R.id.week3, R.id.week4, R.id.week4, R.id.week5, R.id.week6, R.id.week7};
        for (int i = 0; i < 130; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mTvTimeResidue = (TextView) this.mView.findViewById(R.id.tvTimeResidue);
        this.mImgNormal = (ImageView) this.mView.findViewById(R.id.imgNormal);
        this.mImgCharge = (ImageView) this.mView.findViewById(R.id.imgCharge);
        this.mCharge_progress = (ProgressBar) this.mView.findViewById(R.id.charge_progress);
        this.mImgAnimation1 = (ImageView) this.mView.findViewById(R.id.imgAnimation1);
        this.mImgAnimation2 = (ImageView) this.mView.findViewById(R.id.imgAnimation2);
        this.mImgAnimation3 = (ImageView) this.mView.findViewById(R.id.imgAnimation3);
        this.mImgAnimation4 = (ImageView) this.mView.findViewById(R.id.imgAnimation4);
        this.mImgAnimation5 = (ImageView) this.mView.findViewById(R.id.imgAnimation5);
        this.mImgDian = (ImageView) this.mView.findViewById(R.id.imgDian);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        switch (id) {
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                stBasicInfo.bAuto_compressor_status = !stBasicInfo.bAuto_compressor_status;
                byte[] bArr = {EventUtils.CMD_SYS_RTC_TIME, 2, 2, 1};
                bArr[3] = (byte) (stBasicInfo.bAuto_compressor_status ? 1 : 2);
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                stBasicInfo.bDrive_seat_automatic_heat_set = !stBasicInfo.bDrive_seat_automatic_heat_set;
                byte[] bArr2 = {EventUtils.CMD_SYS_RTC_TIME, 2, 5, 1};
                bArr2[3] = (byte) (stBasicInfo.bDrive_seat_automatic_heat_set ? 1 : 2);
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                stBasicInfo.bPassenger_seat_automatic_heat_set = !stBasicInfo.bPassenger_seat_automatic_heat_set;
                byte[] bArr3 = {EventUtils.CMD_SYS_RTC_TIME, 2, 6, 1};
                bArr3[3] = (byte) (stBasicInfo.bPassenger_seat_automatic_heat_set ? 1 : 2);
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.BtnNext_ZhongkongSet54 /* -1609956878 */:
                if (stBasicInfo.byRecovery_level < 2) {
                    stBasicInfo.byRecovery_level++;
                }
                SendCmdLstToCanbus(new byte[]{-95, 1, (byte) stBasicInfo.byRecovery_level});
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                stBasicInfo.bNegative_ion_mode = !stBasicInfo.bNegative_ion_mode;
                byte[] bArr4 = {EventUtils.CMD_SYS_RTC_TIME, 2, 24, 1};
                bArr4[3] = (byte) (stBasicInfo.bNegative_ion_mode ? 1 : 2);
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                stBasicInfo.bAuto_compressor_status = !stBasicInfo.bAuto_compressor_status;
                byte[] bArr5 = {EventUtils.CMD_SYS_RTC_TIME, 2, 2, 1};
                bArr5[3] = (byte) (stBasicInfo.bAuto_compressor_status ? 1 : 2);
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                stBasicInfo.bDrive_seat_automatic_heat_set = !stBasicInfo.bDrive_seat_automatic_heat_set;
                byte[] bArr6 = {EventUtils.CMD_SYS_RTC_TIME, 2, 5, 1};
                bArr6[3] = (byte) (stBasicInfo.bDrive_seat_automatic_heat_set ? 1 : 2);
                SendCmdLstToCanbus(bArr6);
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                stBasicInfo.bPassenger_seat_automatic_heat_set = !stBasicInfo.bPassenger_seat_automatic_heat_set;
                byte[] bArr7 = {EventUtils.CMD_SYS_RTC_TIME, 2, 6, 1};
                bArr7[3] = (byte) (stBasicInfo.bPassenger_seat_automatic_heat_set ? 1 : 2);
                SendCmdLstToCanbus(bArr7);
                break;
            case R.id.BtnPrev_ZhongkongSet54 /* -1609956413 */:
                if (stBasicInfo.byRecovery_level > 0) {
                    stBasicInfo.byRecovery_level--;
                }
                SendCmdLstToCanbus(new byte[]{-95, 1, (byte) stBasicInfo.byRecovery_level});
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                stBasicInfo.bNegative_ion_mode = !stBasicInfo.bNegative_ion_mode;
                byte[] bArr8 = {EventUtils.CMD_SYS_RTC_TIME, 2, 24, 1};
                bArr8[3] = (byte) (stBasicInfo.bNegative_ion_mode ? 1 : 2);
                SendCmdLstToCanbus(bArr8);
                break;
            case R.id.btnFactoryReset /* -1609954821 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, -1});
                break;
            default:
                switch (id) {
                    case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                        if (stBasicInfo.byAutoAQSStatus == 1) {
                            stBasicInfo.byAutoAQSStatus = (byte) 2;
                        } else {
                            stBasicInfo.byAutoAQSStatus = (byte) 1;
                        }
                        byte[] bArr9 = {EventUtils.CMD_SYS_RTC_TIME, 2, 3, 1};
                        bArr9[3] = stBasicInfo.byAutoAQSStatus;
                        SendCmdLstToCanbus(bArr9);
                        break;
                    case R.id.BtnNext_ZhongkongSet10 /* -1609956929 */:
                        stBasicInfo.iPowerUp_time++;
                        if (stBasicInfo.iPowerUp_time > 30) {
                            stBasicInfo.iPowerUp_time = 0;
                        }
                        byte[] bArr10 = {EventUtils.CMD_SYS_RTC_TIME, 2, 9, 1};
                        bArr10[3] = (byte) stBasicInfo.iPowerUp_time;
                        SendCmdLstToCanbus(bArr10);
                        break;
                    case R.id.BtnNext_ZhongkongSet11 /* -1609956928 */:
                        stBasicInfo.iStart_time++;
                        if (stBasicInfo.iStart_time > 30) {
                            stBasicInfo.iStart_time = 0;
                        }
                        byte[] bArr11 = {EventUtils.CMD_SYS_RTC_TIME, 2, 10, 1};
                        bArr11[3] = (byte) stBasicInfo.iStart_time;
                        SendCmdLstToCanbus(bArr11);
                        break;
                    case R.id.BtnNext_ZhongkongSet12 /* -1609956927 */:
                        stBasicInfo.bySteering_mode = (byte) (stBasicInfo.bySteering_mode + 1);
                        if (stBasicInfo.bySteering_mode > 3) {
                            stBasicInfo.bySteering_mode = (byte) 1;
                        }
                        byte[] bArr12 = {EventUtils.CMD_SYS_RTC_TIME, 2, 11, 1};
                        bArr12[3] = stBasicInfo.bySteering_mode;
                        SendCmdLstToCanbus(bArr12);
                        break;
                    case R.id.BtnNext_ZhongkongSet13 /* -1609956926 */:
                        stBasicInfo.byRemote_Unlock = (byte) (stBasicInfo.byRemote_Unlock + 1);
                        if (stBasicInfo.byRemote_Unlock > 2) {
                            stBasicInfo.byRemote_Unlock = (byte) 1;
                        }
                        byte[] bArr13 = {EventUtils.CMD_SYS_RTC_TIME, 2, 12, 1};
                        bArr13[3] = stBasicInfo.byRemote_Unlock;
                        SendCmdLstToCanbus(bArr13);
                        break;
                    case R.id.BtnNext_ZhongkongSet14 /* -1609956925 */:
                        stBasicInfo.bSpeed_Lock = !stBasicInfo.bSpeed_Lock;
                        byte[] bArr14 = {EventUtils.CMD_SYS_RTC_TIME, 2, 13, 1};
                        bArr14[3] = (byte) (stBasicInfo.bSpeed_Lock ? 1 : 2);
                        SendCmdLstToCanbus(bArr14);
                        break;
                    case R.id.BtnNext_ZhongkongSet15 /* -1609956924 */:
                        stBasicInfo.bAuto_Unlock = !stBasicInfo.bAuto_Unlock;
                        byte[] bArr15 = {EventUtils.CMD_SYS_RTC_TIME, 2, 14, 1};
                        bArr15[3] = (byte) (stBasicInfo.bAuto_Unlock ? 1 : 2);
                        SendCmdLstToCanbus(bArr15);
                        break;
                    case R.id.BtnNext_ZhongkongSet16 /* -1609956923 */:
                        stBasicInfo.bRemote_left_front_window_and_skylight = !stBasicInfo.bRemote_left_front_window_and_skylight;
                        byte[] bArr16 = {EventUtils.CMD_SYS_RTC_TIME, 2, 15, 1};
                        bArr16[3] = (byte) (stBasicInfo.bRemote_left_front_window_and_skylight ? 1 : 2);
                        SendCmdLstToCanbus(bArr16);
                        break;
                    case R.id.BtnNext_ZhongkongSet17 /* -1609956922 */:
                        stBasicInfo.bFront_wiper_maintenance_functions = !stBasicInfo.bFront_wiper_maintenance_functions;
                        byte[] bArr17 = {EventUtils.CMD_SYS_RTC_TIME, 2, 16, 1};
                        bArr17[3] = (byte) (stBasicInfo.bFront_wiper_maintenance_functions ? 1 : 2);
                        SendCmdLstToCanbus(bArr17);
                        break;
                    case R.id.BtnNext_ZhongkongSet18 /* -1609956921 */:
                        stBasicInfo.bRear_wiper_reverse_automatic_wiper = !stBasicInfo.bRear_wiper_reverse_automatic_wiper;
                        byte[] bArr18 = {EventUtils.CMD_SYS_RTC_TIME, 2, 17, 1};
                        bArr18[3] = (byte) (stBasicInfo.bRear_wiper_reverse_automatic_wiper ? 1 : 2);
                        SendCmdLstToCanbus(bArr18);
                        break;
                    case R.id.BtnNext_ZhongkongSet19 /* -1609956920 */:
                        stBasicInfo.bAutomatic_folding_exterior_mirrors = !stBasicInfo.bAutomatic_folding_exterior_mirrors;
                        byte[] bArr19 = {EventUtils.CMD_SYS_RTC_TIME, 2, 27, 1};
                        bArr19[3] = (byte) (stBasicInfo.bAutomatic_folding_exterior_mirrors ? 1 : 2);
                        SendCmdLstToCanbus(bArr19);
                        break;
                    default:
                        switch (id) {
                            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                                stBasicInfo.byAir_comfort_curve_set = (byte) (stBasicInfo.byAir_comfort_curve_set - 1);
                                if (stBasicInfo.byAir_comfort_curve_set < 1) {
                                    stBasicInfo.byAir_comfort_curve_set = (byte) 3;
                                }
                                byte[] bArr20 = {EventUtils.CMD_SYS_RTC_TIME, 2, 4, 1};
                                bArr20[3] = stBasicInfo.byAir_comfort_curve_set;
                                SendCmdLstToCanbus(bArr20);
                                break;
                            case R.id.BtnNext_ZhongkongSet20 /* -1609956917 */:
                                stBasicInfo.byWith_my_home = (byte) (stBasicInfo.byWith_my_home + 1);
                                if (stBasicInfo.byWith_my_home > 3) {
                                    stBasicInfo.byWith_my_home = (byte) 1;
                                }
                                byte[] bArr21 = {EventUtils.CMD_SYS_RTC_TIME, 2, 18, 1};
                                bArr21[3] = stBasicInfo.byWith_my_home;
                                SendCmdLstToCanbus(bArr21);
                                break;
                            case R.id.BtnNext_ZhongkongSet21 /* -1609956916 */:
                                stBasicInfo.bFog_lamps_and_auxiliary_steering = !stBasicInfo.bFog_lamps_and_auxiliary_steering;
                                byte[] bArr22 = {EventUtils.CMD_SYS_RTC_TIME, 2, 19, 1};
                                bArr22[3] = (byte) (stBasicInfo.bFog_lamps_and_auxiliary_steering ? 1 : 2);
                                SendCmdLstToCanbus(bArr22);
                                break;
                            case R.id.BtnNext_ZhongkongSet22 /* -1609956915 */:
                                stBasicInfo.bDaytime_running_lights = !stBasicInfo.bDaytime_running_lights;
                                byte[] bArr23 = {EventUtils.CMD_SYS_RTC_TIME, 2, 20, 1};
                                bArr23[3] = (byte) (stBasicInfo.bDaytime_running_lights ? 1 : 2);
                                SendCmdLstToCanbus(bArr23);
                                break;
                            case R.id.BtnNext_ZhongkongSet23 /* -1609956914 */:
                                stBasicInfo.byAutomatic_light_sensitivity = (byte) (stBasicInfo.byAutomatic_light_sensitivity + 1);
                                if (stBasicInfo.byAutomatic_light_sensitivity > 3) {
                                    stBasicInfo.byAutomatic_light_sensitivity = (byte) 1;
                                }
                                byte[] bArr24 = {EventUtils.CMD_SYS_RTC_TIME, 2, 21, 1};
                                bArr24[3] = stBasicInfo.byAutomatic_light_sensitivity;
                                SendCmdLstToCanbus(bArr24);
                                break;
                            case R.id.BtnNext_ZhongkongSet24 /* -1609956913 */:
                                stBasicInfo.bSeat_welcome_feature_set = !stBasicInfo.bSeat_welcome_feature_set;
                                byte[] bArr25 = {EventUtils.CMD_SYS_RTC_TIME, 2, 25, 1};
                                bArr25[3] = (byte) (stBasicInfo.bSeat_welcome_feature_set ? 1 : 2);
                                SendCmdLstToCanbus(bArr25);
                                break;
                            case R.id.BtnNext_ZhongkongSet25 /* -1609956912 */:
                                stBasicInfo.bIntelligent_Key_automatically_identify_seating_positions = !stBasicInfo.bIntelligent_Key_automatically_identify_seating_positions;
                                byte[] bArr26 = {EventUtils.CMD_SYS_RTC_TIME, 2, 26, 1};
                                bArr26[3] = (byte) (stBasicInfo.bIntelligent_Key_automatically_identify_seating_positions ? 1 : 2);
                                SendCmdLstToCanbus(bArr26);
                                break;
                            case R.id.BtnNext_ZhongkongSet26 /* -1609956911 */:
                                stBasicInfo.iLan_Idx++;
                                if (stBasicInfo.iLan_Idx > 2) {
                                    stBasicInfo.iLan_Idx = 1;
                                }
                                byte[] bArr27 = {EventUtils.CMD_SYS_RTC_TIME, 2, 1, 1};
                                bArr27[3] = (byte) stBasicInfo.iLan_Idx;
                                SendCmdLstToCanbus(bArr27);
                                break;
                            default:
                                switch (id) {
                                    case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                                        stBasicInfo.iSpeed_alarm++;
                                        if (stBasicInfo.iSpeed_alarm > 20) {
                                            stBasicInfo.iSpeed_alarm = 0;
                                        }
                                        byte[] bArr28 = {EventUtils.CMD_SYS_RTC_TIME, 2, 7, 1};
                                        bArr28[3] = (byte) stBasicInfo.iSpeed_alarm;
                                        SendCmdLstToCanbus(bArr28);
                                        break;
                                    case R.id.BtnNext_ZhongkongSet9 /* -1609956850 */:
                                        stBasicInfo.iAlarm_volume++;
                                        if (stBasicInfo.iAlarm_volume > 3) {
                                            stBasicInfo.iAlarm_volume = 1;
                                        }
                                        byte[] bArr29 = {EventUtils.CMD_SYS_RTC_TIME, 2, 8, 1};
                                        bArr29[3] = (byte) stBasicInfo.iAlarm_volume;
                                        SendCmdLstToCanbus(bArr29);
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                                                if (stBasicInfo.byAutoAQSStatus == 1) {
                                                    stBasicInfo.byAutoAQSStatus = (byte) 2;
                                                } else {
                                                    stBasicInfo.byAutoAQSStatus = (byte) 1;
                                                }
                                                byte[] bArr30 = {EventUtils.CMD_SYS_RTC_TIME, 2, 3, 1};
                                                bArr30[3] = stBasicInfo.byAutoAQSStatus;
                                                SendCmdLstToCanbus(bArr30);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet10 /* -1609956464 */:
                                                stBasicInfo.iPowerUp_time--;
                                                if (stBasicInfo.iPowerUp_time < 0) {
                                                    stBasicInfo.iPowerUp_time = 30;
                                                }
                                                byte[] bArr31 = {EventUtils.CMD_SYS_RTC_TIME, 2, 9, 1};
                                                bArr31[3] = (byte) stBasicInfo.iPowerUp_time;
                                                SendCmdLstToCanbus(bArr31);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet11 /* -1609956463 */:
                                                stBasicInfo.iStart_time--;
                                                if (stBasicInfo.iStart_time < 0) {
                                                    stBasicInfo.iStart_time = 30;
                                                }
                                                byte[] bArr32 = {EventUtils.CMD_SYS_RTC_TIME, 2, 10, 1};
                                                bArr32[3] = (byte) stBasicInfo.iStart_time;
                                                SendCmdLstToCanbus(bArr32);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet12 /* -1609956462 */:
                                                stBasicInfo.bySteering_mode = (byte) (stBasicInfo.bySteering_mode - 1);
                                                if (stBasicInfo.bySteering_mode < 1) {
                                                    stBasicInfo.bySteering_mode = (byte) 3;
                                                }
                                                byte[] bArr33 = {EventUtils.CMD_SYS_RTC_TIME, 2, 11, 1};
                                                bArr33[3] = stBasicInfo.bySteering_mode;
                                                SendCmdLstToCanbus(bArr33);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet13 /* -1609956461 */:
                                                stBasicInfo.byRemote_Unlock = (byte) (stBasicInfo.byRemote_Unlock - 1);
                                                if (stBasicInfo.byRemote_Unlock < 1) {
                                                    stBasicInfo.byRemote_Unlock = (byte) 2;
                                                }
                                                byte[] bArr34 = {EventUtils.CMD_SYS_RTC_TIME, 2, 12, 1};
                                                bArr34[3] = stBasicInfo.byRemote_Unlock;
                                                SendCmdLstToCanbus(bArr34);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet14 /* -1609956460 */:
                                                stBasicInfo.bSpeed_Lock = !stBasicInfo.bSpeed_Lock;
                                                byte[] bArr35 = {EventUtils.CMD_SYS_RTC_TIME, 2, 13, 1};
                                                bArr35[3] = (byte) (stBasicInfo.bSpeed_Lock ? 1 : 2);
                                                SendCmdLstToCanbus(bArr35);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet15 /* -1609956459 */:
                                                stBasicInfo.bAuto_Unlock = !stBasicInfo.bAuto_Unlock;
                                                byte[] bArr36 = {EventUtils.CMD_SYS_RTC_TIME, 2, 14, 1};
                                                bArr36[3] = (byte) (stBasicInfo.bAuto_Unlock ? 1 : 2);
                                                SendCmdLstToCanbus(bArr36);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet16 /* -1609956458 */:
                                                stBasicInfo.bRemote_left_front_window_and_skylight = !stBasicInfo.bRemote_left_front_window_and_skylight;
                                                byte[] bArr37 = {EventUtils.CMD_SYS_RTC_TIME, 2, 15, 1};
                                                bArr37[3] = (byte) (stBasicInfo.bRemote_left_front_window_and_skylight ? 1 : 2);
                                                SendCmdLstToCanbus(bArr37);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet17 /* -1609956457 */:
                                                stBasicInfo.bFront_wiper_maintenance_functions = !stBasicInfo.bFront_wiper_maintenance_functions;
                                                byte[] bArr38 = {EventUtils.CMD_SYS_RTC_TIME, 2, 16, 1};
                                                bArr38[3] = (byte) (stBasicInfo.bFront_wiper_maintenance_functions ? 1 : 2);
                                                SendCmdLstToCanbus(bArr38);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet18 /* -1609956456 */:
                                                stBasicInfo.bRear_wiper_reverse_automatic_wiper = !stBasicInfo.bRear_wiper_reverse_automatic_wiper;
                                                byte[] bArr39 = {EventUtils.CMD_SYS_RTC_TIME, 2, 17, 1};
                                                bArr39[3] = (byte) (stBasicInfo.bRear_wiper_reverse_automatic_wiper ? 1 : 2);
                                                SendCmdLstToCanbus(bArr39);
                                                break;
                                            case R.id.BtnPrev_ZhongkongSet19 /* -1609956455 */:
                                                stBasicInfo.bAutomatic_folding_exterior_mirrors = !stBasicInfo.bAutomatic_folding_exterior_mirrors;
                                                byte[] bArr40 = {EventUtils.CMD_SYS_RTC_TIME, 2, 27, 1};
                                                bArr40[3] = (byte) (stBasicInfo.bAutomatic_folding_exterior_mirrors ? 1 : 2);
                                                SendCmdLstToCanbus(bArr40);
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                                                        stBasicInfo.byAir_comfort_curve_set = (byte) (stBasicInfo.byAir_comfort_curve_set - 1);
                                                        if (stBasicInfo.byAir_comfort_curve_set < 1) {
                                                            stBasicInfo.byAir_comfort_curve_set = (byte) 3;
                                                        }
                                                        byte[] bArr41 = {EventUtils.CMD_SYS_RTC_TIME, 2, 4, 1};
                                                        bArr41[3] = stBasicInfo.byAir_comfort_curve_set;
                                                        SendCmdLstToCanbus(bArr41);
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet20 /* -1609956452 */:
                                                        stBasicInfo.byWith_my_home = (byte) (stBasicInfo.byWith_my_home - 1);
                                                        if (stBasicInfo.byWith_my_home < 1) {
                                                            stBasicInfo.byWith_my_home = (byte) 3;
                                                        }
                                                        byte[] bArr42 = {EventUtils.CMD_SYS_RTC_TIME, 2, 18, 1};
                                                        bArr42[3] = stBasicInfo.byWith_my_home;
                                                        SendCmdLstToCanbus(bArr42);
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet21 /* -1609956451 */:
                                                        stBasicInfo.bFog_lamps_and_auxiliary_steering = !stBasicInfo.bFog_lamps_and_auxiliary_steering;
                                                        byte[] bArr43 = {EventUtils.CMD_SYS_RTC_TIME, 2, 19, 1};
                                                        bArr43[3] = (byte) (stBasicInfo.bFog_lamps_and_auxiliary_steering ? 1 : 2);
                                                        SendCmdLstToCanbus(bArr43);
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet22 /* -1609956450 */:
                                                        stBasicInfo.bDaytime_running_lights = !stBasicInfo.bDaytime_running_lights;
                                                        byte[] bArr44 = {EventUtils.CMD_SYS_RTC_TIME, 2, 20, 1};
                                                        bArr44[3] = (byte) (stBasicInfo.bDaytime_running_lights ? 1 : 2);
                                                        SendCmdLstToCanbus(bArr44);
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet23 /* -1609956449 */:
                                                        stBasicInfo.byAutomatic_light_sensitivity = (byte) (stBasicInfo.byAutomatic_light_sensitivity - 1);
                                                        if (stBasicInfo.byAutomatic_light_sensitivity < 1) {
                                                            stBasicInfo.byAutomatic_light_sensitivity = (byte) 3;
                                                        }
                                                        byte[] bArr45 = {EventUtils.CMD_SYS_RTC_TIME, 2, 21, 1};
                                                        bArr45[3] = stBasicInfo.byAutomatic_light_sensitivity;
                                                        SendCmdLstToCanbus(bArr45);
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet24 /* -1609956448 */:
                                                        stBasicInfo.bSeat_welcome_feature_set = !stBasicInfo.bSeat_welcome_feature_set;
                                                        byte[] bArr46 = {EventUtils.CMD_SYS_RTC_TIME, 2, 25, 1};
                                                        bArr46[3] = (byte) (stBasicInfo.bSeat_welcome_feature_set ? 1 : 2);
                                                        SendCmdLstToCanbus(bArr46);
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet25 /* -1609956447 */:
                                                        stBasicInfo.bIntelligent_Key_automatically_identify_seating_positions = !stBasicInfo.bIntelligent_Key_automatically_identify_seating_positions;
                                                        byte[] bArr47 = {EventUtils.CMD_SYS_RTC_TIME, 2, 26, 1};
                                                        bArr47[3] = (byte) (stBasicInfo.bIntelligent_Key_automatically_identify_seating_positions ? 1 : 2);
                                                        SendCmdLstToCanbus(bArr47);
                                                        break;
                                                    case R.id.BtnPrev_ZhongkongSet26 /* -1609956446 */:
                                                        stBasicInfo.iLan_Idx--;
                                                        if (stBasicInfo.iLan_Idx < 1) {
                                                            stBasicInfo.iLan_Idx = 1;
                                                        }
                                                        byte[] bArr48 = {EventUtils.CMD_SYS_RTC_TIME, 2, 1, 1};
                                                        bArr48[3] = (byte) stBasicInfo.iLan_Idx;
                                                        SendCmdLstToCanbus(bArr48);
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                                                                stBasicInfo.iSpeed_alarm--;
                                                                if (stBasicInfo.iSpeed_alarm < 0) {
                                                                    stBasicInfo.iSpeed_alarm = 20;
                                                                }
                                                                byte[] bArr49 = {EventUtils.CMD_SYS_RTC_TIME, 2, 7, 1};
                                                                bArr49[3] = (byte) stBasicInfo.iSpeed_alarm;
                                                                SendCmdLstToCanbus(bArr49);
                                                                break;
                                                            case R.id.BtnPrev_ZhongkongSet9 /* -1609956385 */:
                                                                stBasicInfo.iAlarm_volume--;
                                                                if (stBasicInfo.iAlarm_volume < 1) {
                                                                    stBasicInfo.iAlarm_volume = 3;
                                                                }
                                                                byte[] bArr50 = {EventUtils.CMD_SYS_RTC_TIME, 2, 8, 1};
                                                                bArr50[3] = (byte) stBasicInfo.iAlarm_volume;
                                                                SendCmdLstToCanbus(bArr50);
                                                                break;
                                                            default:
                                                                switch (id) {
                                                                    case R.id.charging1 /* -1609954291 */:
                                                                        stBasicInfo.byCharging_method = 1;
                                                                        sendPowerByte();
                                                                        break;
                                                                    case R.id.charging2 /* -1609954290 */:
                                                                        stBasicInfo.byCharging_method = 2;
                                                                        sendPowerByte();
                                                                        break;
                                                                    case R.id.charging3 /* -1609954289 */:
                                                                        stBasicInfo.byCharging_method = 3;
                                                                        sendPowerByte();
                                                                        break;
                                                                    default:
                                                                        switch (id) {
                                                                            case R.id.time1Down /* -1609952737 */:
                                                                                if (stBasicInfo.byReserve_charging_start_time_h > 0) {
                                                                                    stBasicInfo.byReserve_charging_start_time_h--;
                                                                                }
                                                                                sendPowerByte();
                                                                                break;
                                                                            case R.id.time1Up /* -1609952736 */:
                                                                                if (stBasicInfo.byReserve_charging_start_time_h < 23) {
                                                                                    stBasicInfo.byReserve_charging_start_time_h++;
                                                                                }
                                                                                sendPowerByte();
                                                                                break;
                                                                            case R.id.time2Down /* -1609952735 */:
                                                                                if (stBasicInfo.byReserve_charging_start_time_m > 0) {
                                                                                    stBasicInfo.byReserve_charging_start_time_m--;
                                                                                }
                                                                                sendPowerByte();
                                                                                break;
                                                                            case R.id.time2Up /* -1609952734 */:
                                                                                if (stBasicInfo.byReserve_charging_start_time_m < 59) {
                                                                                    stBasicInfo.byReserve_charging_start_time_m++;
                                                                                }
                                                                                sendPowerByte();
                                                                                break;
                                                                            case R.id.time3Down /* -1609952733 */:
                                                                                if (stBasicInfo.byReserve_charging_over_time_h > 0) {
                                                                                    stBasicInfo.byReserve_charging_over_time_h--;
                                                                                }
                                                                                sendPowerByte();
                                                                                break;
                                                                            case R.id.time3Up /* -1609952732 */:
                                                                                if (stBasicInfo.byReserve_charging_over_time_h < 23) {
                                                                                    stBasicInfo.byReserve_charging_over_time_h++;
                                                                                }
                                                                                sendPowerByte();
                                                                                break;
                                                                            case R.id.time4Down /* -1609952731 */:
                                                                                if (stBasicInfo.byReserve_charging_over_time_m > 0) {
                                                                                    stBasicInfo.byReserve_charging_over_time_m--;
                                                                                }
                                                                                sendPowerByte();
                                                                                break;
                                                                            case R.id.time4Up /* -1609952730 */:
                                                                                if (stBasicInfo.byReserve_charging_over_time_m < 59) {
                                                                                    stBasicInfo.byReserve_charging_over_time_m++;
                                                                                }
                                                                                sendPowerByte();
                                                                                break;
                                                                            default:
                                                                                switch (id) {
                                                                                    case R.id.week1 /* -1609952080 */:
                                                                                        stBasicInfo.byCycle_date_monday = !stBasicInfo.byCycle_date_monday;
                                                                                        sendPowerByte();
                                                                                        break;
                                                                                    case R.id.week2 /* -1609952079 */:
                                                                                        stBasicInfo.byCycle_date_tuesday = !stBasicInfo.byCycle_date_tuesday;
                                                                                        sendPowerByte();
                                                                                        break;
                                                                                    case R.id.week3 /* -1609952078 */:
                                                                                        stBasicInfo.byCycle_date_wednesday = !stBasicInfo.byCycle_date_wednesday;
                                                                                        sendPowerByte();
                                                                                        break;
                                                                                    case R.id.week4 /* -1609952077 */:
                                                                                        stBasicInfo.byCycle_date_thursday = !stBasicInfo.byCycle_date_thursday;
                                                                                        sendPowerByte();
                                                                                        break;
                                                                                    case R.id.week5 /* -1609952076 */:
                                                                                        stBasicInfo.byCycle_date_friday = !stBasicInfo.byCycle_date_friday;
                                                                                        sendPowerByte();
                                                                                        break;
                                                                                    case R.id.week6 /* -1609952075 */:
                                                                                        stBasicInfo.byCycle_date_saturday = !stBasicInfo.byCycle_date_saturday;
                                                                                        sendPowerByte();
                                                                                        break;
                                                                                    case R.id.week7 /* -1609952074 */:
                                                                                        stBasicInfo.byCycle_date_sunday = !stBasicInfo.byCycle_date_sunday;
                                                                                        sendPowerByte();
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
                                break;
                        }
                        break;
                }
                break;
        }
        PostRefreshUI();
    }

    public void sendPowerByte() {
        this.byPowerCmdLst[2] = (byte) stBasicInfo.byCharging_method;
        this.byPowerCmdLst[3] = (byte) stBasicInfo.byReserve_charging_start_time_h;
        this.byPowerCmdLst[4] = (byte) stBasicInfo.byReserve_charging_start_time_m;
        this.byPowerCmdLst[5] = (byte) stBasicInfo.byReserve_charging_over_time_h;
        this.byPowerCmdLst[6] = (byte) stBasicInfo.byReserve_charging_over_time_m;
        if (stBasicInfo.byCycle_date_monday) {
            byte[] bArr = this.byPowerCmdLst;
            bArr[7] = (byte) (BIT_ON(bArr[7], 1) & 255);
        } else {
            byte[] bArr2 = this.byPowerCmdLst;
            bArr2[7] = (byte) (BIT_OFF(bArr2[7], 1) & 255);
        }
        if (stBasicInfo.byCycle_date_tuesday) {
            byte[] bArr3 = this.byPowerCmdLst;
            bArr3[7] = (byte) (BIT_ON(bArr3[7], 2) & 255);
        } else {
            byte[] bArr4 = this.byPowerCmdLst;
            bArr4[7] = (byte) (BIT_OFF(bArr4[7], 2) & 255);
        }
        if (stBasicInfo.byCycle_date_wednesday) {
            byte[] bArr5 = this.byPowerCmdLst;
            bArr5[7] = (byte) (BIT_ON(bArr5[7], 3) & 255);
        } else {
            byte[] bArr6 = this.byPowerCmdLst;
            bArr6[7] = (byte) (BIT_OFF(bArr6[7], 3) & 255);
        }
        if (stBasicInfo.byCycle_date_thursday) {
            byte[] bArr7 = this.byPowerCmdLst;
            bArr7[7] = (byte) (BIT_ON(bArr7[7], 4) & 255);
        } else {
            byte[] bArr8 = this.byPowerCmdLst;
            bArr8[7] = (byte) (BIT_OFF(bArr8[7], 4) & 255);
        }
        if (stBasicInfo.byCycle_date_friday) {
            byte[] bArr9 = this.byPowerCmdLst;
            bArr9[7] = (byte) (BIT_ON(bArr9[7], 5) & 255);
        } else {
            byte[] bArr10 = this.byPowerCmdLst;
            bArr10[7] = (byte) (BIT_OFF(bArr10[7], 5) & 255);
        }
        if (stBasicInfo.byCycle_date_saturday) {
            byte[] bArr11 = this.byPowerCmdLst;
            bArr11[7] = (byte) (BIT_ON(bArr11[7], 6) & 255);
        } else {
            byte[] bArr12 = this.byPowerCmdLst;
            bArr12[7] = (byte) (BIT_OFF(bArr12[7], 6) & 255);
        }
        if (stBasicInfo.byCycle_date_sunday) {
            byte[] bArr13 = this.byPowerCmdLst;
            bArr13[7] = (byte) (BIT_ON(bArr13[7], 7) & 255);
        } else {
            byte[] bArr14 = this.byPowerCmdLst;
            bArr14[7] = (byte) (BIT_OFF(bArr14[7], 7) & 255);
        }
        SendCmdLstToCanbus(this.byPowerCmdLst);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void PostRefreshUI() {
        Handler handler = this.mhandler;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(4096, 50L);
        }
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
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        String str = TAG;
        Log.d(str, "****OnRefreshCarSetInofo***");
        if (!stBasicInfo.bAuto_compressor_status) {
            string = getString(R.string.lb_off);
        } else {
            string = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet0, string);
        if (stBasicInfo.byAutoAQSStatus == 1) {
            string = getString(R.string.lbl_auto);
        } else if (stBasicInfo.byAutoAQSStatus == 2) {
            string = getString(R.string.lbl_manual_operation);
        }
        WgtSetText(R.id.ZhongkongSet1, string);
        if (stBasicInfo.byAir_comfort_curve_set == 1) {
            string = getString(R.string.lbl_slow);
        } else if (stBasicInfo.byAir_comfort_curve_set == 2) {
            string = getString(R.string.lbl_normal);
        } else if (stBasicInfo.byAir_comfort_curve_set == 3) {
            string = getString(R.string.lbl_fast);
        }
        WgtSetText(R.id.ZhongkongSet2, string);
        if (!stBasicInfo.bDrive_seat_automatic_heat_set) {
            string2 = getString(R.string.lb_off);
        } else {
            string2 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet3, string2);
        if (!stBasicInfo.bPassenger_seat_automatic_heat_set) {
            string3 = getString(R.string.lb_off);
        } else {
            string3 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet4, string3);
        WgtSetText(R.id.ZhongkongSet5, "--");
        WgtSetText(R.id.ZhongkongSet6, "--");
        if (!stBasicInfo.bNegative_ion_mode) {
            string4 = getString(R.string.lb_off);
        } else {
            string4 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet7, string4);
        String string17 = (stBasicInfo.iSpeed_alarm * 10) + " km/h";
        WgtSetText(R.id.ZhongkongSet8, string17);
        if (stBasicInfo.iAlarm_volume == 1) {
            string17 = getString(R.string.lbl_low);
        } else if (stBasicInfo.iAlarm_volume == 2) {
            string17 = getString(R.string.lbl_middle);
        } else if (stBasicInfo.iAlarm_volume == 3) {
            string17 = getString(R.string.lbl_hight);
        }
        WgtSetText(R.id.ZhongkongSet9, string17);
        WgtSetText(R.id.ZhongkongSet10, stBasicInfo.iPowerUp_time + " min");
        String string18 = stBasicInfo.iStart_time + " min";
        WgtSetText(R.id.ZhongkongSet11, string18);
        if (stBasicInfo.bySteering_mode == 1) {
            string18 = getString(R.string.lb_sport);
        } else if (stBasicInfo.bySteering_mode == 2) {
            string18 = getString(R.string.lb_normal);
        } else if (stBasicInfo.bySteering_mode == 3) {
            string18 = getString(R.string.lbl_comfortable);
        }
        WgtSetText(R.id.ZhongkongSet12, string18);
        if (stBasicInfo.byRemote_Unlock == 1) {
            string18 = getString(R.string.lb_all_doors);
        } else if (stBasicInfo.byRemote_Unlock == 2) {
            string18 = getString(R.string.lb_driver_door);
        }
        WgtSetText(R.id.ZhongkongSet13, string18);
        if (!stBasicInfo.bSpeed_Lock) {
            string5 = getString(R.string.lb_off);
        } else {
            string5 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet14, string5);
        if (!stBasicInfo.bAuto_Unlock) {
            string6 = getString(R.string.lb_off);
        } else {
            string6 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet15, string6);
        if (!stBasicInfo.bRemote_left_front_window_and_skylight) {
            string7 = getString(R.string.lb_off);
        } else {
            string7 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet16, string7);
        if (!stBasicInfo.bFront_wiper_maintenance_functions) {
            string8 = getString(R.string.lb_off);
        } else {
            string8 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet17, string8);
        if (!stBasicInfo.bRear_wiper_reverse_automatic_wiper) {
            string9 = getString(R.string.lb_off);
        } else {
            string9 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet18, string9);
        if (!stBasicInfo.bAutomatic_folding_exterior_mirrors) {
            string10 = getString(R.string.lb_off);
        } else {
            string10 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet19, string10);
        if (stBasicInfo.byWith_my_home == 1) {
            string10 = getString(R.string.lb_off);
        } else if (stBasicInfo.byWith_my_home == 2) {
            string10 = getString(R.string.lbl_low_beam_only);
        } else if (stBasicInfo.byWith_my_home == 3) {
            string10 = getString(R.string.lbl_after_light_fog);
        }
        WgtSetText(R.id.ZhongkongSet20, string10);
        if (!stBasicInfo.bFog_lamps_and_auxiliary_steering) {
            string11 = getString(R.string.lb_off);
        } else {
            string11 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet21, string11);
        if (!stBasicInfo.bDaytime_running_lights) {
            string12 = getString(R.string.lb_off);
        } else {
            string12 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet22, string12);
        if (stBasicInfo.byAutomatic_light_sensitivity == 1) {
            string12 = getString(R.string.lbl_low);
        } else if (stBasicInfo.byAutomatic_light_sensitivity == 2) {
            string12 = getString(R.string.lbl_middle);
        } else if (stBasicInfo.byAutomatic_light_sensitivity == 3) {
            string12 = getString(R.string.lbl_hight);
        }
        WgtSetText(R.id.ZhongkongSet23, string12);
        if (!stBasicInfo.bSeat_welcome_feature_set) {
            string13 = getString(R.string.lb_off);
        } else {
            string13 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet24, string13);
        if (!stBasicInfo.bIntelligent_Key_automatically_identify_seating_positions) {
            string14 = getString(R.string.lb_off);
        } else {
            string14 = getString(R.string.lb_on);
        }
        WgtSetText(R.id.ZhongkongSet25, string14);
        Log.i(str, "m_stBasicInfo.iLan_Idx == " + stBasicInfo.iLan_Idx);
        if (stBasicInfo.iLan_Idx == 1) {
            string15 = getString(R.string.lbl_chinese);
        } else {
            string15 = getString(R.string.lbl_english);
        }
        WgtSetText(R.id.ZhongkongSet26, string15);
        int i = stBasicInfo.byRecovery_level;
        if (i == 1) {
            string16 = getString(R.string.lbl_lo);
        } else if (i == 2) {
            string16 = getString(R.string.lbl_hi);
        } else {
            string16 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet54, string16);
        int i2 = stBasicInfo.byCharging_method;
        if (i2 == 1) {
            WgtSetTextSelected(R.id.charging1, true);
            WgtSetTextSelected(R.id.charging2, false);
            WgtSetTextSelected(R.id.charging3, false);
        } else if (i2 == 2) {
            WgtSetTextSelected(R.id.charging1, false);
            WgtSetTextSelected(R.id.charging2, true);
            WgtSetTextSelected(R.id.charging3, false);
        } else if (i2 == 3) {
            WgtSetTextSelected(R.id.charging1, false);
            WgtSetTextSelected(R.id.charging2, false);
            WgtSetTextSelected(R.id.charging3, true);
        } else {
            WgtSetTextSelected(R.id.charging1, false);
            WgtSetTextSelected(R.id.charging2, false);
            WgtSetTextSelected(R.id.charging3, false);
        }
        WgtSetText(R.id.tvTime1, "" + stBasicInfo.byReserve_charging_start_time_h);
        WgtSetText(R.id.tvTime2, "" + stBasicInfo.byReserve_charging_start_time_m);
        WgtSetText(R.id.tvTime3, "" + stBasicInfo.byReserve_charging_over_time_h);
        WgtSetText(R.id.tvTime4, "" + stBasicInfo.byReserve_charging_over_time_m);
        WgtSetTextSelected(R.id.week1, stBasicInfo.byCycle_date_monday);
        WgtSetTextSelected(R.id.week2, stBasicInfo.byCycle_date_tuesday);
        WgtSetTextSelected(R.id.week3, stBasicInfo.byCycle_date_wednesday);
        WgtSetTextSelected(R.id.week4, stBasicInfo.byCycle_date_thursday);
        WgtSetTextSelected(R.id.week5, stBasicInfo.byCycle_date_friday);
        WgtSetTextSelected(R.id.week6, stBasicInfo.byCycle_date_saturday);
        WgtSetTextSelected(R.id.week7, stBasicInfo.byCycle_date_sunday);
        WgtSetText(R.id.tvTimeResidue, stBasicInfo.sStartTime);
        View[] viewArr = {this.mImgNormal, this.mImgCharge, this.mImgAnimation1, this.mImgAnimation2, this.mImgAnimation3, this.mImgAnimation4, this.mImgAnimation5, this.mCharge_progress};
        for (int i3 = 0; i3 < 8; i3++) {
            View view = viewArr[i3];
            if (view != null) {
                view.setVisibility(8);
            }
        }
        ImageView imageView = this.mImgDian;
        if (imageView != null) {
            imageView.setBackgroundResource(R.drawable.dian_n);
        }
        switch (stBasicInfo.byChargingState) {
            case 0:
                ImageView imageView2 = this.mImgNormal;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                break;
            case 1:
                ImageView imageView3 = this.mImgNormal;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                ProgressBar progressBar = this.mCharge_progress;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                }
                break;
            case 2:
                ProgressBar progressBar2 = this.mCharge_progress;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(0);
                }
                ImageView imageView4 = this.mImgCharge;
                if (imageView4 != null) {
                    imageView4.setVisibility(0);
                }
                ImageView imageView5 = this.mImgAnimation3;
                if (imageView5 != null) {
                    imageView5.setVisibility(0);
                }
                break;
            case 3:
                ProgressBar progressBar3 = this.mCharge_progress;
                if (progressBar3 != null) {
                    progressBar3.setVisibility(0);
                }
                ImageView imageView6 = this.mImgNormal;
                if (imageView6 != null) {
                    imageView6.setVisibility(0);
                }
                ImageView imageView7 = this.mImgAnimation1;
                if (imageView7 != null) {
                    imageView7.setVisibility(0);
                }
                ImageView imageView8 = this.mImgAnimation3;
                if (imageView8 != null) {
                    imageView8.setVisibility(0);
                }
                ImageView imageView9 = this.mImgAnimation4;
                if (imageView9 != null) {
                    imageView9.setVisibility(0);
                }
                ImageView imageView10 = this.mImgDian;
                if (imageView10 != null) {
                    imageView10.setBackgroundResource(R.drawable.dian_c);
                }
                break;
            case 4:
                ProgressBar progressBar4 = this.mCharge_progress;
                if (progressBar4 != null) {
                    progressBar4.setVisibility(0);
                }
                ImageView imageView11 = this.mImgCharge;
                if (imageView11 != null) {
                    imageView11.setVisibility(0);
                }
                ImageView imageView12 = this.mImgAnimation1;
                if (imageView12 != null) {
                    imageView12.setVisibility(0);
                }
                ImageView imageView13 = this.mImgAnimation4;
                if (imageView13 != null) {
                    imageView13.setVisibility(0);
                }
                ImageView imageView14 = this.mImgDian;
                if (imageView14 != null) {
                    imageView14.setBackgroundResource(R.drawable.dian_c);
                }
                break;
            case 5:
                ProgressBar progressBar5 = this.mCharge_progress;
                if (progressBar5 != null) {
                    progressBar5.setVisibility(0);
                }
                ImageView imageView15 = this.mImgCharge;
                if (imageView15 != null) {
                    imageView15.setVisibility(0);
                }
                ImageView imageView16 = this.mImgAnimation1;
                if (imageView16 != null) {
                    imageView16.setVisibility(0);
                }
                ImageView imageView17 = this.mImgAnimation3;
                if (imageView17 != null) {
                    imageView17.setVisibility(0);
                }
                ImageView imageView18 = this.mImgAnimation4;
                if (imageView18 != null) {
                    imageView18.setVisibility(0);
                }
                ImageView imageView19 = this.mImgDian;
                if (imageView19 != null) {
                    imageView19.setBackgroundResource(R.drawable.dian_c);
                }
                break;
            case 6:
                ProgressBar progressBar6 = this.mCharge_progress;
                if (progressBar6 != null) {
                    progressBar6.setVisibility(0);
                }
                ImageView imageView20 = this.mImgCharge;
                if (imageView20 != null) {
                    imageView20.setVisibility(0);
                }
                ImageView imageView21 = this.mImgAnimation1;
                if (imageView21 != null) {
                    imageView21.setVisibility(0);
                }
                ImageView imageView22 = this.mImgAnimation4;
                if (imageView22 != null) {
                    imageView22.setVisibility(0);
                }
                break;
            case 7:
                ProgressBar progressBar7 = this.mCharge_progress;
                if (progressBar7 != null) {
                    progressBar7.setVisibility(0);
                }
                ImageView imageView23 = this.mImgCharge;
                if (imageView23 != null) {
                    imageView23.setVisibility(0);
                }
                ImageView imageView24 = this.mImgAnimation1;
                if (imageView24 != null) {
                    imageView24.setVisibility(0);
                }
                ImageView imageView25 = this.mImgAnimation3;
                if (imageView25 != null) {
                    imageView25.setVisibility(0);
                }
                ImageView imageView26 = this.mImgAnimation4;
                if (imageView26 != null) {
                    imageView26.setVisibility(0);
                }
                ImageView imageView27 = this.mImgDian;
                if (imageView27 != null) {
                    imageView27.setBackgroundResource(R.drawable.dian_c);
                }
                break;
            case 8:
                ProgressBar progressBar8 = this.mCharge_progress;
                if (progressBar8 != null) {
                    progressBar8.setVisibility(0);
                }
                ImageView imageView28 = this.mImgNormal;
                if (imageView28 != null) {
                    imageView28.setVisibility(0);
                }
                if (this.mImgAnimation1 != null) {
                    this.mImgAnimation2.setVisibility(0);
                }
                ImageView imageView29 = this.mImgAnimation3;
                if (imageView29 != null) {
                    imageView29.setVisibility(0);
                }
                if (this.mImgAnimation4 != null) {
                    this.mImgAnimation5.setVisibility(0);
                }
                ImageView imageView30 = this.mImgDian;
                if (imageView30 != null) {
                    imageView30.setBackgroundResource(R.drawable.dian_c);
                }
                break;
            case 9:
                ProgressBar progressBar9 = this.mCharge_progress;
                if (progressBar9 != null) {
                    progressBar9.setVisibility(0);
                }
                ImageView imageView31 = this.mImgCharge;
                if (imageView31 != null) {
                    imageView31.setVisibility(0);
                }
                ImageView imageView32 = this.mImgAnimation1;
                if (imageView32 != null) {
                    imageView32.setVisibility(0);
                }
                ImageView imageView33 = this.mImgAnimation3;
                if (imageView33 != null) {
                    imageView33.setVisibility(0);
                }
                ImageView imageView34 = this.mImgAnimation4;
                if (imageView34 != null) {
                    imageView34.setVisibility(0);
                }
                ImageView imageView35 = this.mImgDian;
                if (imageView35 != null) {
                    imageView35.setBackgroundResource(R.drawable.dian_c);
                }
                break;
            default:
                ImageView imageView36 = this.mImgNormal;
                if (imageView36 != null) {
                    imageView36.setVisibility(0);
                }
                break;
        }
        ProgressBar progressBar10 = this.mCharge_progress;
        if (progressBar10 != null) {
            progressBar10.setProgress(stBasicInfo.byEnergyFlow);
        }
        this.mhandler.sendEmptyMessage(WHAT_START_ANIMATION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v312 */
    /* JADX WARN: Type inference failed for: r2v313 */
    /* JADX WARN: Type inference failed for: r2v314 */
    /* JADX WARN: Type inference failed for: r2v315 */
    /* JADX WARN: Type inference failed for: r2v316 */
    /* JADX WARN: Type inference failed for: r2v317 */
    /* JADX WARN: Type inference failed for: r2v318 */
    /* JADX WARN: Type inference failed for: r2v319 */
    /* JADX WARN: Type inference failed for: r2v320 */
    /* JADX WARN: Type inference failed for: r2v321 */
    /* JADX WARN: Type inference failed for: r2v322 */
    /* JADX WARN: Type inference failed for: r2v323 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public void OnRefreshTimeInofo() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (this.mTvTimeResidue != null) {
            StringBuffer stringBuffer = new StringBuffer();
            Calendar calendar = Calendar.getInstance();
            calendar.get(1);
            calendar.get(2);
            calendar.get(5);
            int i17 = calendar.get(7);
            int i18 = calendar.get(11);
            int i19 = calendar.get(12);
            int i20 = -1;
            int i21 = i17 == 1 ? 7 : i17 - 1;
            ?? r2 = stBasicInfo.byCycle_date_monday;
            if (stBasicInfo.byCycle_date_tuesday) {
                r2 = 2;
            }
            ?? r3 = r2;
            if (stBasicInfo.byCycle_date_wednesday) {
                r3 = 3;
            }
            ?? r4 = r3;
            if (stBasicInfo.byCycle_date_thursday) {
                r4 = 4;
            }
            ?? r5 = r4;
            if (stBasicInfo.byCycle_date_friday) {
                r5 = 5;
            }
            ?? r6 = r5;
            if (stBasicInfo.byCycle_date_saturday) {
                r6 = 6;
            }
            ?? r7 = r6;
            if (stBasicInfo.byCycle_date_sunday) {
                r7 = 7;
            }
            if (r7 == 0) {
                stringBuffer.append("--");
            } else {
                switch (i21) {
                    case 1:
                        i20 = stBasicInfo.byCycle_date_monday ? ((1 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60) + (stBasicInfo.byReserve_charging_start_time_m - i19) : -1;
                        if (i20 < 0) {
                            if (stBasicInfo.byCycle_date_tuesday) {
                                i20 = ((2 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60) + (stBasicInfo.byReserve_charging_start_time_m - i19);
                            } else if (stBasicInfo.byCycle_date_wednesday) {
                                i11 = ((3 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i12 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i11 + (i12 - i19);
                            } else if (stBasicInfo.byCycle_date_thursday) {
                                i9 = ((4 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i10 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i9 + (i10 - i19);
                            } else if (stBasicInfo.byCycle_date_friday) {
                                i7 = ((5 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i8 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i7 + (i8 - i19);
                            } else if (stBasicInfo.byCycle_date_saturday) {
                                i5 = ((6 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i6 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i5 + (i6 - i19);
                            } else if (stBasicInfo.byCycle_date_sunday) {
                                i3 = ((7 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i4 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i3 + (i4 - i19);
                            } else if (stBasicInfo.byCycle_date_monday) {
                                i = ((8 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i2 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i + (i2 - i19);
                            }
                        }
                        break;
                    case 2:
                        i20 = stBasicInfo.byCycle_date_tuesday ? ((2 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60) + (stBasicInfo.byReserve_charging_start_time_m - i19) : -1;
                        if (i20 < 0) {
                            if (stBasicInfo.byCycle_date_wednesday) {
                                i11 = ((3 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i12 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i11 + (i12 - i19);
                            } else if (stBasicInfo.byCycle_date_thursday) {
                                i9 = ((4 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i10 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i9 + (i10 - i19);
                            } else if (stBasicInfo.byCycle_date_friday) {
                                i7 = ((5 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i8 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i7 + (i8 - i19);
                            } else if (stBasicInfo.byCycle_date_saturday) {
                                i5 = ((6 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i6 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i5 + (i6 - i19);
                            } else if (stBasicInfo.byCycle_date_sunday) {
                                i3 = ((7 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i4 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i3 + (i4 - i19);
                            } else {
                                if (stBasicInfo.byCycle_date_monday) {
                                    i = ((8 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_tuesday) {
                                    i = ((9 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                }
                                i20 = i + (i2 - i19);
                            }
                        }
                        break;
                    case 3:
                        i20 = stBasicInfo.byCycle_date_wednesday ? ((3 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60) + (stBasicInfo.byReserve_charging_start_time_m - i19) : -1;
                        if (i20 < 0) {
                            if (stBasicInfo.byCycle_date_thursday) {
                                i9 = ((4 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i10 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i9 + (i10 - i19);
                            } else if (stBasicInfo.byCycle_date_friday) {
                                i7 = ((5 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i8 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i7 + (i8 - i19);
                            } else if (stBasicInfo.byCycle_date_saturday) {
                                i5 = ((6 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i6 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i5 + (i6 - i19);
                            } else if (stBasicInfo.byCycle_date_sunday) {
                                i3 = ((7 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i4 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i3 + (i4 - i19);
                            } else {
                                if (stBasicInfo.byCycle_date_monday) {
                                    i = ((8 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_tuesday) {
                                    i = ((9 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_wednesday) {
                                    i = ((10 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                }
                                i20 = i + (i2 - i19);
                            }
                        }
                        break;
                    case 4:
                        i20 = stBasicInfo.byCycle_date_thursday ? ((4 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60) + (stBasicInfo.byReserve_charging_start_time_m - i19) : -1;
                        if (i20 < 0) {
                            if (stBasicInfo.byCycle_date_friday) {
                                i7 = ((5 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i8 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i7 + (i8 - i19);
                            } else if (stBasicInfo.byCycle_date_saturday) {
                                i5 = ((6 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i6 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i5 + (i6 - i19);
                            } else if (stBasicInfo.byCycle_date_sunday) {
                                i3 = ((7 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i4 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i3 + (i4 - i19);
                            } else {
                                if (stBasicInfo.byCycle_date_monday) {
                                    i = ((8 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_tuesday) {
                                    i = ((9 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_wednesday) {
                                    i = ((10 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_thursday) {
                                    i13 = ((11 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i14 = stBasicInfo.byReserve_charging_start_time_m;
                                    i20 = i13 + (i14 - i19);
                                }
                                i20 = i + (i2 - i19);
                            }
                        }
                        break;
                    case 5:
                        i20 = stBasicInfo.byCycle_date_friday ? ((5 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60) + (stBasicInfo.byReserve_charging_start_time_m - i19) : -1;
                        if (i20 < 0) {
                            if (stBasicInfo.byCycle_date_saturday) {
                                i5 = ((6 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i6 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i5 + (i6 - i19);
                            } else if (stBasicInfo.byCycle_date_sunday) {
                                i3 = ((7 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i4 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i3 + (i4 - i19);
                            } else {
                                if (stBasicInfo.byCycle_date_monday) {
                                    i = ((8 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_tuesday) {
                                    i = ((9 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_wednesday) {
                                    i = ((10 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_thursday) {
                                    i13 = ((11 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i14 = stBasicInfo.byReserve_charging_start_time_m;
                                    i20 = i13 + (i14 - i19);
                                } else if (stBasicInfo.byCycle_date_friday) {
                                    i15 = ((12 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i16 = stBasicInfo.byReserve_charging_start_time_m;
                                    i20 = i15 + (i16 - i19);
                                }
                                i20 = i + (i2 - i19);
                            }
                        }
                        break;
                    case 6:
                        i20 = stBasicInfo.byCycle_date_saturday ? ((6 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60) + (stBasicInfo.byReserve_charging_start_time_m - i19) : -1;
                        if (i20 < 0) {
                            if (stBasicInfo.byCycle_date_sunday) {
                                i3 = ((7 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i4 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i3 + (i4 - i19);
                            } else {
                                if (stBasicInfo.byCycle_date_monday) {
                                    i = ((8 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_tuesday) {
                                    i = ((9 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_wednesday) {
                                    i = ((10 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                } else if (stBasicInfo.byCycle_date_thursday) {
                                    i13 = ((11 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i14 = stBasicInfo.byReserve_charging_start_time_m;
                                    i20 = i13 + (i14 - i19);
                                } else if (stBasicInfo.byCycle_date_friday) {
                                    i15 = ((12 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i16 = stBasicInfo.byReserve_charging_start_time_m;
                                    i20 = i15 + (i16 - i19);
                                } else if (stBasicInfo.byCycle_date_saturday) {
                                    i = ((13 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                    i2 = stBasicInfo.byReserve_charging_start_time_m;
                                }
                                i20 = i + (i2 - i19);
                            }
                        }
                        break;
                    case 7:
                        i20 = stBasicInfo.byCycle_date_sunday ? ((7 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60) + (stBasicInfo.byReserve_charging_start_time_m - i19) : -1;
                        if (i20 < 0) {
                            if (stBasicInfo.byCycle_date_monday) {
                                i = ((8 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i2 = stBasicInfo.byReserve_charging_start_time_m;
                            } else if (stBasicInfo.byCycle_date_tuesday) {
                                i = ((9 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i2 = stBasicInfo.byReserve_charging_start_time_m;
                            } else if (stBasicInfo.byCycle_date_wednesday) {
                                i = ((10 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i2 = stBasicInfo.byReserve_charging_start_time_m;
                            } else if (stBasicInfo.byCycle_date_thursday) {
                                i13 = ((11 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i14 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i13 + (i14 - i19);
                                break;
                            } else if (stBasicInfo.byCycle_date_friday) {
                                i15 = ((12 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i16 = stBasicInfo.byReserve_charging_start_time_m;
                                i20 = i15 + (i16 - i19);
                                break;
                            } else if (stBasicInfo.byCycle_date_saturday) {
                                i = ((13 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i2 = stBasicInfo.byReserve_charging_start_time_m;
                            } else if (stBasicInfo.byCycle_date_sunday) {
                                i = ((14 - i21) * 24 * 60) + ((stBasicInfo.byReserve_charging_start_time_h - i18) * 60);
                                i2 = stBasicInfo.byReserve_charging_start_time_m;
                            }
                            i20 = i + (i2 - i19);
                        }
                        break;
                }
                if (i20 < 0) {
                    i20 = 0;
                }
                int i22 = i20 / 1440;
                stringBuffer.append("" + i22);
                stringBuffer.append(getString(R.string.lbl_day));
                stringBuffer.append("" + ((i20 - ((i22 * 24) * 60)) / 60));
                stringBuffer.append(getString(R.string.lbl_hour));
                stringBuffer.append("" + (i20 % 60));
                stringBuffer.append(getString(R.string.lbl_minute));
            }
            this.mTvTimeResidue.setText(stringBuffer.toString());
        }
    }

    public void WgtSetTextSelected(int iResID, boolean isSelected) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(iResID)) == null) {
            return;
        }
        viewFindViewById.setSelected(isSelected);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = GS4Service.GetstBasicInfo();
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
}
