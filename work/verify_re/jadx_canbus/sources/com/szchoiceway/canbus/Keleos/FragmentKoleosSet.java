package com.szchoiceway.canbus.Keleos;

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
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class FragmentKoleosSet extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentKoleosSet";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private consoleModule mModule = new consoleModule();
    private byte[] carSetData = null;
    private byte[] carPadInfo = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Keleos.FragmentKoleosSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i != 4096) {
                if (i != 4097) {
                    return;
                }
                FragmentKoleosSet.this.OnRefreshCarPadInofo();
            } else if (FragmentKoleosSet.this.mCarType == 102 || FragmentKoleosSet.this.mCarType == 101) {
                FragmentKoleosSet.this.OnRefreshKeiLeiJiaCarSetInofo();
            } else {
                FragmentKoleosSet.this.OnRefreshCarSetInofo();
            }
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
        sendQToCan((byte) -127, (byte) 0);
        sendKeleoCarKeySet((byte) 0, (byte) 1);
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Keleos.FragmentKoleosSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentKoleosSet.TAG, "Thread run");
                    FragmentKoleosSet.this.registerReceiver();
                    if (FragmentKoleosSet.this.mCarType == 102 || FragmentKoleosSet.this.mCarType == 101) {
                        FragmentKoleosSet.this.OnRefreshKeiLeiJiaCarSetInofo();
                    } else {
                        FragmentKoleosSet.this.OnRefreshCarSetInofo();
                    }
                    FragmentKoleosSet.this.OnRefreshCarPadInofo();
                    FragmentKoleosSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mCarType == 102 || this.mCarType == 101) {
            this.mView = inflater.inflate(R.layout.fragment_keijia_set, (ViewGroup) null, false);
        } else {
            this.mView = inflater.inflate(R.layout.fragment_keleo_set, (ViewGroup) null, false);
        }
        return this.mView;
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
        int[] iArr = {R.id.btnLmdLeft, R.id.btnLmdRight, R.id.btnYsLeft, R.id.btnYsRight, R.id.btnCfLeft, R.id.btnCfRight, R.id.btnQfLeft, R.id.btnQfRight, R.id.btnHfLeft, R.id.btnHfRight, R.id.btnCarAirLeft, R.id.btnCarAirRight, R.id.btnAutoONLeft, R.id.btnAutoOnRight, R.id.btnLiZhiLeft, R.id.btnLiZhiRight, R.id.btnHbLeft, R.id.btnHbRight, R.id.btnDcLeft, R.id.btnDcRight, R.id.btnZcLeft, R.id.btnZcRight, R.id.btnWbLeft, R.id.btnWbRight, R.id.btnNbdLeft, R.id.btnNbdRight, R.id.btnNbLeft, R.id.btnNbRight, R.id.btnJsLeft, R.id.btnJsRight, R.id.btnTsLeft, R.id.btnTsRight, R.id.btnSysYsLeft, R.id.btnSysYsRight, R.id.btnSysLdLeft, R.id.btnSysLdRight, R.id.btnYaoShiLeft, R.id.btnSysYaoShiRight, R.id.btnFwdLeft, R.id.btnFwdRight, R.id.btnQbFwdLeft, R.id.btnQbFwdRight, R.id.btnHbFwdLeft, R.id.btnHbFwdRight, R.id.btnYsFwdLeft, R.id.btnYsFwdRight, R.id.btnQdFwdLeft, R.id.btnQdFwdRight, R.id.btnCheDaoLeft, R.id.btnCheDaoRight, R.id.btnPianLilmdLeft, R.id.btnPianLiLmdRight, R.id.btnPianLiYlLeft, R.id.btnPianLiYlRight, R.id.btnZdzyLeft, R.id.btnZdzyRight, R.id.btnMqtxLeft, R.id.btnMqtxRight, R.id.btnPljgLeft, R.id.btnPljgRight, R.id.btnLdjyLeft, R.id.btnLdjyRight, R.id.btnZdygdLeft, R.id.btnZdygRight, R.id.btnYyszLeft, R.id.btnYyszRight};
        int[] iArr2 = {R.id.resetCarPad, R.id.resetUserSet, R.id.resetFuZhu, R.id.resetFenWeiDeng, R.id.resetTaiYa};
        for (int i = 0; i < 66; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        for (int i2 = 0; i2 < 5; i2++) {
            View viewFindViewById2 = view.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        TextView textView = (TextView) view.findViewById(R.id.YuYanSheZhi);
        if (this.mProvider.getRecordInteger(SysProviderOpt.SYS_F150_LANGUAGE_KEY, 0) == 1) {
            if (textView != null) {
                textView.setText(getString(R.string.lbl_english));
            }
        } else if (textView != null) {
            textView.setText(getString(R.string.lbl_chinese));
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_KELEO_CAR_SET_INFO);
        intentFilter.addAction(EventUtils.MCU_KELEO_CAR_PAD_INFO);
        if (getContext() != null) {
            getContext().registerReceiver(this.mModule, intentFilter);
        }
    }

    public void unregisterReceiver() {
        if (getContext() != null) {
            getContext().unregisterReceiver(this.mModule);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnAutoONLeft /* -1609955028 */:
                sendKeleoCarKeySet((byte) 5, (byte) 0);
                break;
            case R.id.btnAutoOnRight /* -1609955027 */:
                sendKeleoCarKeySet((byte) 5, (byte) 1);
                break;
            case R.id.btnCarAirLeft /* -1609954999 */:
                sendKeleoCarKeySet((byte) 3, (byte) 0);
                break;
            case R.id.btnCarAirRight /* -1609954998 */:
                sendKeleoCarKeySet((byte) 3, (byte) 1);
                break;
            case R.id.btnCfLeft /* -1609954987 */:
                sendKeleoCarKeySet((byte) 18, (byte) 0);
                break;
            case R.id.btnCfRight /* -1609954986 */:
                sendKeleoCarKeySet((byte) 18, (byte) 1);
                break;
            case R.id.btnCheDaoLeft /* -1609954872 */:
                sendKeleoCarKeySet((byte) 64, (byte) 0);
                break;
            case R.id.btnCheDaoRight /* -1609954871 */:
                sendKeleoCarKeySet((byte) 64, (byte) 1);
                break;
            case R.id.btnDcLeft /* -1609954852 */:
                sendKeleoCarKeySet((byte) 11, (byte) 0);
                break;
            case R.id.btnDcRight /* -1609954851 */:
                sendKeleoCarKeySet((byte) 11, (byte) 1);
                break;
            case R.id.btnFwdLeft /* -1609954790 */:
                sendKeleoCarKeySet((byte) 48, (byte) 0);
                break;
            case R.id.btnFwdRight /* -1609954789 */:
                sendKeleoCarKeySet((byte) 48, (byte) 1);
                break;
            case R.id.btnHbFwdLeft /* -1609954787 */:
                sendKeleoCarKeySet((byte) 50, (byte) 0);
                break;
            case R.id.btnHbFwdRight /* -1609954786 */:
                sendKeleoCarKeySet((byte) 50, (byte) 1);
                break;
            case R.id.btnHbLeft /* -1609954785 */:
                sendKeleoCarKeySet((byte) 12, (byte) 0);
                break;
            case R.id.btnHbRight /* -1609954784 */:
                sendKeleoCarKeySet((byte) 12, (byte) 1);
                break;
            case R.id.btnHfLeft /* -1609954781 */:
                sendKeleoCarKeySet((byte) 2, (byte) 0);
                break;
            case R.id.btnHfRight /* -1609954780 */:
                sendKeleoCarKeySet((byte) 2, (byte) 1);
                break;
            case R.id.btnJsLeft /* -1609954755 */:
                sendKeleoCarKeySet((byte) 6, (byte) 0);
                break;
            case R.id.btnJsRight /* -1609954754 */:
                sendKeleoCarKeySet((byte) 6, (byte) 1);
                break;
            case R.id.btnLdjyLeft /* -1609954744 */:
                sendKeleoCarKeySet((byte) 71, (byte) 0);
                break;
            case R.id.btnLdjyRight /* -1609954743 */:
                sendKeleoCarKeySet((byte) 71, (byte) 1);
                break;
            case R.id.btnLiZhiLeft /* -1609954725 */:
                String string = ((TextView) this.mView.findViewById(R.id.LiZhi)).getText().toString();
                if (getString(R.string.lb_off).equals(string)) {
                    sendKeleoCarKeySet((byte) 4, (byte) 2);
                } else if (getString(R.string.lbl_car_lizi_z).equals(string)) {
                    sendKeleoCarKeySet((byte) 4, (byte) 0);
                } else if (getString(R.string.lbl_car_lizi_f).equals(string)) {
                    sendKeleoCarKeySet((byte) 4, (byte) 1);
                }
                break;
            case R.id.btnLiZhiRight /* -1609954724 */:
                String string2 = ((TextView) this.mView.findViewById(R.id.LiZhi)).getText().toString();
                if (getString(R.string.lb_off).equals(string2)) {
                    sendKeleoCarKeySet((byte) 4, (byte) 1);
                } else if (getString(R.string.lbl_car_lizi_z).equals(string2)) {
                    sendKeleoCarKeySet((byte) 4, (byte) 2);
                } else if (getString(R.string.lbl_car_lizi_f).equals(string2)) {
                    sendKeleoCarKeySet((byte) 4, (byte) 0);
                }
                break;
            case R.id.btnLmdLeft /* -1609954721 */:
                String string3 = ((TextView) this.mView.findViewById(R.id.tvLinMingDu)).getText().toString();
                if (getString(R.string.lbl_car_park_side).equals(string3)) {
                    sendKeleoCarKeySet((byte) 19, (byte) 3);
                } else if (getString(R.string.lbl_car_park_vertical).equals(string3)) {
                    sendKeleoCarKeySet((byte) 19, (byte) 1);
                } else if (getString(R.string.lbl_car_park_xiexian).equals(string3)) {
                    sendKeleoCarKeySet((byte) 19, (byte) 2);
                }
                break;
            case R.id.btnLmdRight /* -1609954720 */:
                String string4 = ((TextView) this.mView.findViewById(R.id.tvLinMingDu)).getText().toString();
                if (getString(R.string.lbl_car_park_side).equals(string4)) {
                    sendKeleoCarKeySet((byte) 19, (byte) 2);
                } else if (getString(R.string.lbl_car_park_vertical).equals(string4)) {
                    sendKeleoCarKeySet((byte) 19, (byte) 3);
                } else if (getString(R.string.lbl_car_park_xiexian).equals(string4)) {
                    sendKeleoCarKeySet((byte) 19, (byte) 1);
                }
                break;
            case R.id.btnMqtxLeft /* -1609954696 */:
                sendKeleoCarKeySet((byte) 68, (byte) 0);
                break;
            case R.id.btnMqtxRight /* -1609954695 */:
                sendKeleoCarKeySet((byte) 68, (byte) 1);
                break;
            case R.id.btnNbLeft /* -1609954691 */:
                sendKeleoCarKeySet((byte) 8, (byte) 0);
                break;
            case R.id.btnNbRight /* -1609954690 */:
                sendKeleoCarKeySet((byte) 8, (byte) 1);
                break;
            case R.id.btnNbdLeft /* -1609954689 */:
                sendKeleoCarKeySet((byte) 33, (byte) 0);
                break;
            case R.id.btnNbdRight /* -1609954688 */:
                sendKeleoCarKeySet((byte) 33, (byte) 1);
                break;
            case R.id.btnPianLiLmdRight /* -1609954633 */:
                String string5 = ((TextView) this.mView.findViewById(R.id.PianLiLmd)).getText().toString();
                if (getString(R.string.lbl_lo).equals(string5)) {
                    sendKeleoCarKeySet((byte) 65, (byte) 1);
                } else if (getString(R.string.lbl_mi).equals(string5)) {
                    sendKeleoCarKeySet((byte) 65, (byte) 2);
                } else if (getString(R.string.lbl_hi).equals(string5)) {
                    sendKeleoCarKeySet((byte) 65, (byte) 0);
                }
                break;
            case R.id.btnPianLiYlLeft /* -1609954632 */:
                String string6 = ((TextView) this.mView.findViewById(R.id.PianLiYl)).getText().toString();
                if (getString(R.string.lbl_car_cdpl_yl_1).equals(string6)) {
                    sendKeleoCarKeySet((byte) 66, (byte) 4);
                } else if (getString(R.string.lbl_car_cdpl_yl_2).equals(string6)) {
                    sendKeleoCarKeySet((byte) 66, (byte) 0);
                } else if (getString(R.string.lbl_car_cdpl_yl_3).equals(string6)) {
                    sendKeleoCarKeySet((byte) 66, (byte) 1);
                } else if (getString(R.string.lbl_car_cdpl_yl_4).equals(string6)) {
                    sendKeleoCarKeySet((byte) 66, (byte) 2);
                } else if (getString(R.string.lbl_car_cdpl_yl_5).equals(string6)) {
                    sendKeleoCarKeySet((byte) 66, (byte) 3);
                }
                break;
            case R.id.btnPianLiYlRight /* -1609954631 */:
                String string7 = ((TextView) this.mView.findViewById(R.id.PianLiYl)).getText().toString();
                if (getString(R.string.lbl_car_cdpl_yl_1).equals(string7)) {
                    sendKeleoCarKeySet((byte) 66, (byte) 1);
                } else if (getString(R.string.lbl_car_cdpl_yl_2).equals(string7)) {
                    sendKeleoCarKeySet((byte) 66, (byte) 2);
                } else if (getString(R.string.lbl_car_cdpl_yl_3).equals(string7)) {
                    sendKeleoCarKeySet((byte) 66, (byte) 3);
                } else if (getString(R.string.lbl_car_cdpl_yl_4).equals(string7)) {
                    sendKeleoCarKeySet((byte) 66, (byte) 4);
                } else if (getString(R.string.lbl_car_cdpl_yl_5).equals(string7)) {
                    sendKeleoCarKeySet((byte) 66, (byte) 0);
                }
                break;
            case R.id.btnPianLilmdLeft /* -1609954630 */:
                String string8 = ((TextView) this.mView.findViewById(R.id.PianLiLmd)).getText().toString();
                if (getString(R.string.lbl_lo).equals(string8)) {
                    sendKeleoCarKeySet((byte) 65, (byte) 2);
                } else if (getString(R.string.lbl_mi).equals(string8)) {
                    sendKeleoCarKeySet((byte) 65, (byte) 0);
                } else if (getString(R.string.lbl_hi).equals(string8)) {
                    sendKeleoCarKeySet((byte) 65, (byte) 1);
                }
                break;
            case R.id.btnPljgLeft /* -1609954626 */:
                sendKeleoCarKeySet((byte) 70, (byte) 0);
                break;
            case R.id.btnPljgRight /* -1609954625 */:
                sendKeleoCarKeySet((byte) 70, (byte) 1);
                break;
            case R.id.btnQbFwdLeft /* -1609954552 */:
                sendKeleoCarKeySet((byte) 49, (byte) 0);
                break;
            case R.id.btnQbFwdRight /* -1609954551 */:
                sendKeleoCarKeySet((byte) 49, (byte) 1);
                break;
            case R.id.btnQdFwdLeft /* -1609954550 */:
                int i = Integer.parseInt(((TextView) this.mView.findViewById(R.id.QdFengWeiDeng)).getText().toString()) - 5;
                if (i < 0) {
                    sendKeleoCarKeySet((byte) 52, (byte) 100);
                } else {
                    sendKeleoCarKeySet((byte) 52, (byte) i);
                }
                break;
            case R.id.btnQdFwdRight /* -1609954549 */:
                int i2 = Integer.parseInt(((TextView) this.mView.findViewById(R.id.QdFengWeiDeng)).getText().toString()) + 5;
                if (i2 > 100) {
                    sendKeleoCarKeySet((byte) 52, (byte) 0);
                } else {
                    sendKeleoCarKeySet((byte) 52, (byte) i2);
                }
                break;
            case R.id.btnQfLeft /* -1609954548 */:
                sendKeleoCarKeySet((byte) 1, (byte) 0);
                break;
            case R.id.btnQfRight /* -1609954547 */:
                sendKeleoCarKeySet((byte) 1, (byte) 1);
                break;
            case R.id.btnSysLdLeft /* -1609954410 */:
                int i3 = Integer.parseInt(((TextView) this.mView.findViewById(R.id.LiangDu)).getText().toString()) - 5;
                if (i3 < 0) {
                    sendKeleoCarKeySet((byte) 15, (byte) 100);
                } else {
                    sendKeleoCarKeySet((byte) 15, (byte) i3);
                }
                break;
            case R.id.btnSysLdRight /* -1609954409 */:
                int i4 = Integer.parseInt(((TextView) this.mView.findViewById(R.id.LiangDu)).getText().toString()) + 5;
                if (i4 > 100) {
                    sendKeleoCarKeySet((byte) 15, (byte) 0);
                } else {
                    sendKeleoCarKeySet((byte) 15, (byte) i4);
                }
                break;
            case R.id.btnSysYaoShiRight /* -1609954408 */:
                sendKeleoCarKeySet((byte) 32, (byte) 1);
                break;
            case R.id.btnSysYsLeft /* -1609954407 */:
                String string9 = ((TextView) this.mView.findViewById(R.id.YangShi)).getText().toString();
                if (getString(R.string.lbl_car_ys_1).equals(string9)) {
                    sendKeleoCarKeySet((byte) 14, (byte) 4);
                } else if (getString(R.string.lbl_car_ys_2).equals(string9)) {
                    sendKeleoCarKeySet((byte) 14, (byte) 1);
                } else if (getString(R.string.lbl_car_ys_3).equals(string9)) {
                    sendKeleoCarKeySet((byte) 14, (byte) 2);
                } else if (getString(R.string.lbl_car_ys_4).equals(string9)) {
                    sendKeleoCarKeySet((byte) 14, (byte) 3);
                }
                break;
            case R.id.btnSysYsRight /* -1609954406 */:
                String string10 = ((TextView) this.mView.findViewById(R.id.YangShi)).getText().toString();
                if (getString(R.string.lbl_car_ys_1).equals(string10)) {
                    sendKeleoCarKeySet((byte) 14, (byte) 2);
                } else if (getString(R.string.lbl_car_ys_2).equals(string10)) {
                    sendKeleoCarKeySet((byte) 14, (byte) 3);
                } else if (getString(R.string.lbl_car_ys_3).equals(string10)) {
                    sendKeleoCarKeySet((byte) 14, (byte) 4);
                } else if (getString(R.string.lbl_car_ys_4).equals(string10)) {
                    sendKeleoCarKeySet((byte) 14, (byte) 1);
                }
                break;
            case R.id.btnTsLeft /* -1609954393 */:
                String string11 = ((TextView) this.mView.findViewById(R.id.TiShi)).getText().toString();
                if (getString(R.string.lbl_car_tishiqi_1).equals(string11)) {
                    sendKeleoCarKeySet((byte) 7, (byte) 3);
                } else if (getString(R.string.lbl_car_tishiqi_2).equals(string11)) {
                    sendKeleoCarKeySet((byte) 7, (byte) 1);
                } else if (getString(R.string.lbl_car_tishiqi_3).equals(string11)) {
                    sendKeleoCarKeySet((byte) 7, (byte) 2);
                }
                break;
            case R.id.btnTsRight /* -1609954392 */:
                String string12 = ((TextView) this.mView.findViewById(R.id.TiShi)).getText().toString();
                if (getString(R.string.lbl_car_tishiqi_1).equals(string12)) {
                    sendKeleoCarKeySet((byte) 7, (byte) 2);
                } else if (getString(R.string.lbl_car_tishiqi_2).equals(string12)) {
                    sendKeleoCarKeySet((byte) 7, (byte) 3);
                } else if (getString(R.string.lbl_car_tishiqi_3).equals(string12)) {
                    sendKeleoCarKeySet((byte) 7, (byte) 1);
                }
                break;
            case R.id.btnWbLeft /* -1609954378 */:
                sendKeleoCarKeySet((byte) 9, (byte) 0);
                break;
            case R.id.btnWbRight /* -1609954377 */:
                sendKeleoCarKeySet((byte) 9, (byte) 1);
                break;
            case R.id.btnYaoShiLeft /* -1609954373 */:
                sendKeleoCarKeySet((byte) 32, (byte) 0);
                break;
            case R.id.btnYsFwdLeft /* -1609954372 */:
                String string13 = ((TextView) this.mView.findViewById(R.id.YsFengWeiDeng)).getText().toString();
                if (getString(R.string.lbl_car_fwd_lv).equals(string13)) {
                    sendKeleoCarKeySet((byte) 51, (byte) 4);
                } else if (getString(R.string.lbl_car_fwd_h).equals(string13)) {
                    sendKeleoCarKeySet((byte) 51, (byte) 0);
                } else if (getString(R.string.lbl_car_fwd_lan).equals(string13)) {
                    sendKeleoCarKeySet((byte) 51, (byte) 1);
                } else if (getString(R.string.lbl_car_fwd_z).equals(string13)) {
                    sendKeleoCarKeySet((byte) 51, (byte) 2);
                } else if (getString(R.string.lbl_car_fwd_c).equals(string13)) {
                    sendKeleoCarKeySet((byte) 51, (byte) 3);
                }
                break;
            case R.id.btnYsFwdRight /* -1609954371 */:
                String string14 = ((TextView) this.mView.findViewById(R.id.YsFengWeiDeng)).getText().toString();
                if (getString(R.string.lbl_car_fwd_lv).equals(string14)) {
                    sendKeleoCarKeySet((byte) 51, (byte) 1);
                } else if (getString(R.string.lbl_car_fwd_h).equals(string14)) {
                    sendKeleoCarKeySet((byte) 51, (byte) 2);
                } else if (getString(R.string.lbl_car_fwd_lan).equals(string14)) {
                    sendKeleoCarKeySet((byte) 51, (byte) 3);
                } else if (getString(R.string.lbl_car_fwd_z).equals(string14)) {
                    sendKeleoCarKeySet((byte) 51, (byte) 4);
                } else if (getString(R.string.lbl_car_fwd_c).equals(string14)) {
                    sendKeleoCarKeySet((byte) 51, (byte) 0);
                }
                break;
            case R.id.btnYsLeft /* -1609954370 */:
                sendKeleoCarKeySet((byte) 17, (byte) 0);
                break;
            case R.id.btnYsRight /* -1609954369 */:
                sendKeleoCarKeySet((byte) 17, (byte) 1);
                break;
            case R.id.btnYyszLeft /* -1609954368 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_F150_LANGUAGE_KEY, "0");
                TextView textView = (TextView) this.mView.findViewById(R.id.YuYanSheZhi);
                if (textView != null) {
                    textView.setText(getString(R.string.lbl_chinese));
                }
                sendKeleoCarKeySet((byte) 13, (byte) 0);
                break;
            case R.id.btnYyszRight /* -1609954367 */:
                this.mProvider.updateRecord(SysProviderOpt.SYS_F150_LANGUAGE_KEY, "1");
                TextView textView2 = (TextView) this.mView.findViewById(R.id.YuYanSheZhi);
                if (textView2 != null) {
                    textView2.setText(getString(R.string.lbl_english));
                }
                sendKeleoCarKeySet((byte) 13, (byte) 1);
                break;
            case R.id.btnZcLeft /* -1609954364 */:
                sendKeleoCarKeySet((byte) 10, (byte) 0);
                break;
            case R.id.btnZcRight /* -1609954363 */:
                sendKeleoCarKeySet((byte) 10, (byte) 1);
                break;
            case R.id.btnZdygRight /* -1609954362 */:
                sendKeleoCarKeySet((byte) 69, (byte) 1);
                break;
            case R.id.btnZdygdLeft /* -1609954361 */:
                sendKeleoCarKeySet((byte) 69, (byte) 0);
                break;
            case R.id.btnZdzyLeft /* -1609954360 */:
                sendKeleoCarKeySet((byte) 67, (byte) 0);
                break;
            case R.id.btnZdzyRight /* -1609954359 */:
                sendKeleoCarKeySet((byte) 67, (byte) 1);
                break;
            case R.id.resetCarPad /* -1609953008 */:
                sendKeleoCarKeySet((byte) -128, (byte) 1);
                break;
            case R.id.resetFenWeiDeng /* -1609953007 */:
                sendKeleoCarKeySet((byte) -128, (byte) 5);
                break;
            case R.id.resetFuZhu /* -1609953006 */:
                sendKeleoCarKeySet((byte) -128, (byte) 4);
                break;
            case R.id.resetTaiYa /* -1609953005 */:
                sendKeleoCarKeySet((byte) -128, (byte) 3);
                break;
            case R.id.resetUserSet /* -1609953004 */:
                sendKeleoCarKeySet((byte) -128, (byte) 2);
                break;
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    public void sendKeleoCarKeySet(byte b, byte c) {
        byte[] bArr = {46, EventUtils.CMD_SYS_RTC_TIME, 2, 0, 1, 0};
        new Intent().setAction(EventUtils.SEND_KELEOS_CAR_SET_INFO);
        bArr[3] = b;
        bArr[4] = c;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 25) {
                byte[] bArr2 = new byte[8];
                bArr2[0] = 13;
                bArr2[1] = 8;
                for (int i = 0; i < 6; i++) {
                    bArr2[i + 2] = bArr[i];
                }
                this.mApp.getEvtService().sendCanbusData(bArr2);
            } else {
                this.mApp.getEvtService().sendCanbusData(bArr);
            }
            Log.i(TAG, "SendCmdLstToCanbus2" + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.i(FragmentKoleosSet.TAG, "onReceive: " + action);
            if (action.equals(EventUtils.MCU_KELEO_CAR_SET_INFO)) {
                FragmentKoleosSet.this.carSetData = intent.getByteArrayExtra(EventUtils.KELEO_CAR_SET);
                FragmentKoleosSet.this.mhandler.sendMessage(FragmentKoleosSet.this.mhandler.obtainMessage(4096, null));
                return;
            }
            if (action.equals(EventUtils.MCU_KELEO_CAR_PAD_INFO)) {
                FragmentKoleosSet.this.carPadInfo = intent.getByteArrayExtra(EventUtils.KELEO_CAR_PAD);
                FragmentKoleosSet.this.mhandler.sendMessage(FragmentKoleosSet.this.mhandler.obtainMessage(4097, null));
            }
        }
    }

    public void OnRefreshCarPadInofo() {
        byte[] bArr;
        Log.i(TAG, "OnRefreshCarPadInofo: " + EventUtils.bytesToHexString(this.carPadInfo));
        if (this.mView == null || getActivity() == null || (bArr = this.carPadInfo) == null || bArr.length < 10) {
            return;
        }
        TextView textView = (TextView) this.mView.findViewById(R.id.youhao);
        byte[] bArr2 = this.carPadInfo;
        int i = ((bArr2[3] & 255) * 256) + (bArr2[4] & 255);
        String str = i == 65535 ? "--.-" : String.format("%.1f", Float.valueOf(i * 0.1f)) + "L/100KM";
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.sudu);
        byte[] bArr3 = this.carPadInfo;
        int i2 = ((bArr3[5] & 255) * 256) + (bArr3[6] & 255);
        String str2 = i2 != 65535 ? String.format("%.1f", Float.valueOf(i2 * 0.1f)) + "KM/H" : "--.-";
        if (textView2 != null) {
            textView2.setText(str2);
        }
        TextView textView3 = (TextView) this.mView.findViewById(R.id.licheng);
        byte[] bArr4 = this.carPadInfo;
        int i3 = ((bArr4[7] & 255) * 256) + (bArr4[8] & 255);
        String string = ((bArr4[9] & 1) <= 0 || i3 != 65535) ? String.format("%.1f", Float.valueOf(i3 * 0.1f)) + "KM" : getString(R.string.lbl_null);
        if (textView3 != null) {
            textView3.setText(string);
        }
    }

    public void OnRefreshKeiLeiJiaCarSetInofo() {
        if (this.mView == null || getActivity() == null || this.carSetData == null) {
            return;
        }
        Log.i(TAG, "OnRefreshKeiLeiJiaCarSetInofo: " + EventUtils.bytesToHexString(this.carSetData));
        int i = (this.carSetData[3] & 48) >> 4;
        TextView textView = (TextView) this.mView.findViewById(R.id.tvLinMingDu);
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && textView != null) {
                    textView.setText(getString(R.string.lbl_car_park_xiexian));
                }
            } else if (textView != null) {
                textView.setText(getString(R.string.lbl_car_park_vertical));
            }
        } else if (textView != null) {
            textView.setText(getString(R.string.lbl_car_park_side));
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvYanShi);
        if ((this.carSetData[3] & 8) > 0) {
            if (textView2 != null) {
                textView2.setText(getString(R.string.lb_on));
            }
        } else if (textView2 != null) {
            textView2.setText(getString(R.string.lb_off));
        }
        TextView textView3 = (TextView) this.mView.findViewById(R.id.CheFang);
        if ((this.carSetData[3] & 4) > 0) {
            if (textView3 != null) {
                textView3.setText(getString(R.string.lb_on));
            }
        } else if (textView3 != null) {
            textView3.setText(getString(R.string.lb_off));
        }
        TextView textView4 = (TextView) this.mView.findViewById(R.id.QianFang);
        if ((this.carSetData[3] & 2) > 0) {
            if (textView4 != null) {
                textView4.setText(getString(R.string.lb_on));
            }
        } else if (textView4 != null) {
            textView4.setText(getString(R.string.lb_off));
        }
        TextView textView5 = (TextView) this.mView.findViewById(R.id.HouFang);
        if ((this.carSetData[3] & 1) > 0) {
            if (textView5 != null) {
                textView5.setText(getString(R.string.lb_on));
            }
        } else if (textView5 != null) {
            textView5.setText(getString(R.string.lb_off));
        }
        TextView textView6 = (TextView) this.mView.findViewById(R.id.CarAir);
        if ((this.carSetData[4] & 8) > 0) {
            if (textView6 != null) {
                textView6.setText(getString(R.string.lb_on));
            }
        } else if (textView6 != null) {
            textView6.setText(getString(R.string.lb_off));
        }
        TextView textView7 = (TextView) this.mView.findViewById(R.id.AutoOn);
        if ((this.carSetData[4] & 4) > 0) {
            if (textView7 != null) {
                textView7.setText(getString(R.string.lb_on));
            }
        } else if (textView7 != null) {
            textView7.setText(getString(R.string.lb_off));
        }
        TextView textView8 = (TextView) this.mView.findViewById(R.id.LiZhi);
        int i2 = this.carSetData[4] & 3;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2 && textView8 != null) {
                    textView8.setText(getString(R.string.lbl_car_lizi_f));
                }
            } else if (textView8 != null) {
                textView8.setText(getString(R.string.lbl_car_lizi_z));
            }
        } else if (textView8 != null) {
            textView8.setText(getString(R.string.lb_off));
        }
        TextView textView9 = (TextView) this.mView.findViewById(R.id.HuanBao);
        if ((this.carSetData[5] & 128) > 0) {
            if (textView9 != null) {
                textView9.setText(getString(R.string.lb_on));
            }
        } else if (textView9 != null) {
            textView9.setText(getString(R.string.lb_off));
        }
        TextView textView10 = (TextView) this.mView.findViewById(R.id.DaoChe);
        if ((this.carSetData[5] & 64) > 0) {
            if (textView10 != null) {
                textView10.setText(getString(R.string.lb_on));
            }
        } else if (textView10 != null) {
            textView10.setText(getString(R.string.lb_off));
        }
        TextView textView11 = (TextView) this.mView.findViewById(R.id.ZuoCang);
        if ((this.carSetData[5] & 32) > 0) {
            if (textView11 != null) {
                textView11.setText(getString(R.string.lb_on));
            }
        } else if (textView11 != null) {
            textView11.setText(getString(R.string.lb_off));
        }
        TextView textView12 = (TextView) this.mView.findViewById(R.id.WaiBu);
        if ((this.carSetData[5] & 16) > 0) {
            if (textView12 != null) {
                textView12.setText(getString(R.string.lb_on));
            }
        } else if (textView12 != null) {
            textView12.setText(getString(R.string.lb_off));
        }
        TextView textView13 = (TextView) this.mView.findViewById(R.id.NeiBu);
        if ((this.carSetData[5] & 8) > 0) {
            if (textView13 != null) {
                textView13.setText(getString(R.string.lb_on));
            }
        } else if (textView13 != null) {
            textView13.setText(getString(R.string.lb_off));
        }
        TextView textView14 = (TextView) this.mView.findViewById(R.id.JiaShi);
        if ((this.carSetData[5] & 4) > 0) {
            if (textView14 != null) {
                textView14.setText(getString(R.string.lb_on));
            }
        } else if (textView14 != null) {
            textView14.setText(getString(R.string.lb_off));
        }
        TextView textView15 = (TextView) this.mView.findViewById(R.id.TiShi);
        int i3 = this.carSetData[5] & 3;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3 && textView15 != null) {
                    textView15.setText(getString(R.string.lbl_car_tishiqi_3));
                }
            } else if (textView15 != null) {
                textView15.setText(getString(R.string.lbl_car_tishiqi_2));
            }
        } else if (textView15 != null) {
            textView15.setText(getString(R.string.lbl_car_tishiqi_1));
        }
        TextView textView16 = (TextView) this.mView.findViewById(R.id.YangShi);
        byte b = this.carSetData[8];
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b == 4 && textView16 != null) {
                        textView16.setText(getString(R.string.lbl_car_ys_4));
                    }
                } else if (textView16 != null) {
                    textView16.setText(getString(R.string.lbl_car_ys_3));
                }
            } else if (textView16 != null) {
                textView16.setText(getString(R.string.lbl_car_ys_2));
            }
        } else if (textView16 != null) {
            textView16.setText(getString(R.string.lbl_car_ys_1));
        }
        TextView textView17 = (TextView) this.mView.findViewById(R.id.LiangDu);
        if (textView17 != null) {
            textView17.setText(((int) this.carSetData[9]) + "");
        }
    }

    public void OnRefreshCarSetInofo() {
        byte[] bArr;
        if (this.mView == null || getActivity() == null || (bArr = this.carSetData) == null || bArr.length < 16) {
            return;
        }
        Log.i(TAG, "OnRefreshCarSetInofo: " + EventUtils.bytesToHexString(this.carSetData));
        int i = (this.carSetData[3] & 48) >> 4;
        TextView textView = (TextView) this.mView.findViewById(R.id.tvLinMingDu);
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && textView != null) {
                    textView.setText(getString(R.string.lbl_car_park_xiexian));
                }
            } else if (textView != null) {
                textView.setText(getString(R.string.lbl_car_park_vertical));
            }
        } else if (textView != null) {
            textView.setText(getString(R.string.lbl_car_park_side));
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvYanShi);
        if ((this.carSetData[3] & 8) > 0) {
            if (textView2 != null) {
                textView2.setText(getString(R.string.lb_on));
            }
        } else if (textView2 != null) {
            textView2.setText(getString(R.string.lb_off));
        }
        TextView textView3 = (TextView) this.mView.findViewById(R.id.CheFang);
        if ((this.carSetData[3] & 4) > 0) {
            if (textView3 != null) {
                textView3.setText(getString(R.string.lb_on));
            }
        } else if (textView3 != null) {
            textView3.setText(getString(R.string.lb_off));
        }
        TextView textView4 = (TextView) this.mView.findViewById(R.id.QianFang);
        if ((this.carSetData[3] & 2) > 0) {
            if (textView4 != null) {
                textView4.setText(getString(R.string.lb_on));
            }
        } else if (textView4 != null) {
            textView4.setText(getString(R.string.lb_off));
        }
        TextView textView5 = (TextView) this.mView.findViewById(R.id.HouFang);
        if ((this.carSetData[3] & 1) > 0) {
            if (textView5 != null) {
                textView5.setText(getString(R.string.lb_on));
            }
        } else if (textView5 != null) {
            textView5.setText(getString(R.string.lb_off));
        }
        TextView textView6 = (TextView) this.mView.findViewById(R.id.CarAir);
        if ((this.carSetData[4] & 8) > 0) {
            if (textView6 != null) {
                textView6.setText(getString(R.string.lb_on));
            }
        } else if (textView6 != null) {
            textView6.setText(getString(R.string.lb_off));
        }
        TextView textView7 = (TextView) this.mView.findViewById(R.id.AutoOn);
        if ((this.carSetData[4] & 4) > 0) {
            if (textView7 != null) {
                textView7.setText(getString(R.string.lb_on));
            }
        } else if (textView7 != null) {
            textView7.setText(getString(R.string.lb_off));
        }
        TextView textView8 = (TextView) this.mView.findViewById(R.id.LiZhi);
        int i2 = this.carSetData[4] & 3;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2 && textView8 != null) {
                    textView8.setText(getString(R.string.lbl_car_lizi_f));
                }
            } else if (textView8 != null) {
                textView8.setText(getString(R.string.lbl_car_lizi_z));
            }
        } else if (textView8 != null) {
            textView8.setText(getString(R.string.lb_off));
        }
        TextView textView9 = (TextView) this.mView.findViewById(R.id.HuanBao);
        if ((this.carSetData[5] & 128) > 0) {
            if (textView9 != null) {
                textView9.setText(getString(R.string.lb_on));
            }
        } else if (textView9 != null) {
            textView9.setText(getString(R.string.lb_off));
        }
        TextView textView10 = (TextView) this.mView.findViewById(R.id.DaoChe);
        if ((this.carSetData[5] & 64) > 0) {
            if (textView10 != null) {
                textView10.setText(getString(R.string.lb_on));
            }
        } else if (textView10 != null) {
            textView10.setText(getString(R.string.lb_off));
        }
        TextView textView11 = (TextView) this.mView.findViewById(R.id.ZuoCang);
        if ((this.carSetData[5] & 32) > 0) {
            if (textView11 != null) {
                textView11.setText(getString(R.string.lb_on));
            }
        } else if (textView11 != null) {
            textView11.setText(getString(R.string.lb_off));
        }
        TextView textView12 = (TextView) this.mView.findViewById(R.id.WaiBu);
        if ((this.carSetData[5] & 16) > 0) {
            if (textView12 != null) {
                textView12.setText(getString(R.string.lb_on));
            }
        } else if (textView12 != null) {
            textView12.setText(getString(R.string.lb_off));
        }
        TextView textView13 = (TextView) this.mView.findViewById(R.id.NeiBu);
        if ((this.carSetData[5] & 8) > 0) {
            if (textView13 != null) {
                textView13.setText(getString(R.string.lb_on));
            }
        } else if (textView13 != null) {
            textView13.setText(getString(R.string.lb_off));
        }
        TextView textView14 = (TextView) this.mView.findViewById(R.id.JiaShi);
        if ((this.carSetData[5] & 4) > 0) {
            if (textView14 != null) {
                textView14.setText(getString(R.string.lb_on));
            }
        } else if (textView14 != null) {
            textView14.setText(getString(R.string.lb_off));
        }
        TextView textView15 = (TextView) this.mView.findViewById(R.id.TiShi);
        int i3 = this.carSetData[5] & 3;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3 && textView15 != null) {
                    textView15.setText(getString(R.string.lbl_car_tishiqi_3));
                }
            } else if (textView15 != null) {
                textView15.setText(getString(R.string.lbl_car_tishiqi_2));
            }
        } else if (textView15 != null) {
            textView15.setText(getString(R.string.lbl_car_tishiqi_1));
        }
        TextView textView16 = (TextView) this.mView.findViewById(R.id.YangShi);
        byte b = this.carSetData[8];
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b == 4 && textView16 != null) {
                        textView16.setText(getString(R.string.lbl_car_ys_4));
                    }
                } else if (textView16 != null) {
                    textView16.setText(getString(R.string.lbl_car_ys_3));
                }
            } else if (textView16 != null) {
                textView16.setText(getString(R.string.lbl_car_ys_2));
            }
        } else if (textView16 != null) {
            textView16.setText(getString(R.string.lbl_car_ys_1));
        }
        TextView textView17 = (TextView) this.mView.findViewById(R.id.LiangDu);
        if (textView17 != null) {
            textView17.setText(((int) this.carSetData[9]) + "");
        }
        TextView textView18 = (TextView) this.mView.findViewById(R.id.YaoShi);
        if ((this.carSetData[10] & 128) > 0) {
            if (textView18 != null) {
                textView18.setText(getString(R.string.lb_on));
            }
        } else if (textView18 != null) {
            textView18.setText(getString(R.string.lb_off));
        }
        TextView textView19 = (TextView) this.mView.findViewById(R.id.NeiBuDeng);
        if ((this.carSetData[10] & 64) > 0) {
            if (textView19 != null) {
                textView19.setText(getString(R.string.lb_on));
            }
        } else if (textView19 != null) {
            textView19.setText(getString(R.string.lb_off));
        }
        TextView textView20 = (TextView) this.mView.findViewById(R.id.FengWeiDeng);
        if ((this.carSetData[11] & 128) > 0) {
            if (textView20 != null) {
                textView20.setText(getString(R.string.lb_on));
            }
        } else if (textView20 != null) {
            textView20.setText(getString(R.string.lb_off));
        }
        TextView textView21 = (TextView) this.mView.findViewById(R.id.QbFengWeiDeng);
        if ((this.carSetData[11] & 64) > 0) {
            if (textView21 != null) {
                textView21.setText(getString(R.string.lb_on));
            }
        } else if (textView21 != null) {
            textView21.setText(getString(R.string.lb_off));
        }
        TextView textView22 = (TextView) this.mView.findViewById(R.id.HbFengWeiDeng);
        if ((this.carSetData[11] & 32) > 0) {
            if (textView22 != null) {
                textView22.setText(getString(R.string.lb_on));
            }
        } else if (textView22 != null) {
            textView22.setText(getString(R.string.lb_off));
        }
        TextView textView23 = (TextView) this.mView.findViewById(R.id.YsFengWeiDeng);
        int i4 = this.carSetData[11] & 7;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 == 4 && textView23 != null) {
                            textView23.setText(getString(R.string.lbl_car_fwd_c));
                        }
                    } else if (textView23 != null) {
                        textView23.setText(getString(R.string.lbl_car_fwd_z));
                    }
                } else if (textView23 != null) {
                    textView23.setText(getString(R.string.lbl_car_fwd_lan));
                }
            } else if (textView23 != null) {
                textView23.setText(getString(R.string.lbl_car_fwd_h));
            }
        } else if (textView23 != null) {
            textView23.setText(getString(R.string.lbl_car_fwd_lv));
        }
        TextView textView24 = (TextView) this.mView.findViewById(R.id.QdFengWeiDeng);
        if (textView24 != null) {
            textView24.setText(((int) this.carSetData[12]) + "");
        }
        TextView textView25 = (TextView) this.mView.findViewById(R.id.CheDaoPianLi);
        if ((this.carSetData[13] & 128) > 0) {
            if (textView25 != null) {
                textView25.setText(getString(R.string.lb_on));
            }
        } else if (textView25 != null) {
            textView25.setText(getString(R.string.lb_off));
        }
        TextView textView26 = (TextView) this.mView.findViewById(R.id.PianLiLmd);
        int i5 = (this.carSetData[13] & 96) >> 5;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2 && textView26 != null) {
                    textView26.setText(getString(R.string.lbl_hi));
                }
            } else if (textView26 != null) {
                textView26.setText(getString(R.string.lbl_mi));
            }
        } else if (textView26 != null) {
            textView26.setText(getString(R.string.lbl_lo));
        }
        TextView textView27 = (TextView) this.mView.findViewById(R.id.PianLiYl);
        int i6 = this.carSetData[13] & 15;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 == 5 && textView27 != null) {
                            textView27.setText(getString(R.string.lbl_car_cdpl_yl_5));
                        }
                    } else if (textView27 != null) {
                        textView27.setText(getString(R.string.lbl_car_cdpl_yl_4));
                    }
                } else if (textView27 != null) {
                    textView27.setText(getString(R.string.lbl_car_cdpl_yl_3));
                }
            } else if (textView27 != null) {
                textView27.setText(getString(R.string.lbl_car_cdpl_yl_2));
            }
        } else if (textView27 != null) {
            textView27.setText(getString(R.string.lbl_car_cdpl_yl_1));
        }
        TextView textView28 = (TextView) this.mView.findViewById(R.id.ZhuDongZhiYue);
        if ((this.carSetData[14] & 128) > 0) {
            if (textView28 != null) {
                textView28.setText(getString(R.string.lb_on));
            }
        } else if (textView28 != null) {
            textView28.setText(getString(R.string.lb_off));
        }
        TextView textView29 = (TextView) this.mView.findViewById(R.id.MangQuTiXing);
        if ((this.carSetData[14] & 64) > 0) {
            if (textView29 != null) {
                textView29.setText(getString(R.string.lb_on));
            }
        } else if (textView29 != null) {
            textView29.setText(getString(R.string.lb_off));
        }
        TextView textView30 = (TextView) this.mView.findViewById(R.id.ZiDongYuanGuang);
        if ((this.carSetData[14] & 32) > 0) {
            if (textView30 != null) {
                textView30.setText(getString(R.string.lb_on));
            }
        } else if (textView30 != null) {
            textView30.setText(getString(R.string.lb_off));
        }
        TextView textView31 = (TextView) this.mView.findViewById(R.id.PiLaoJingGao);
        if ((16 & this.carSetData[14]) > 0) {
            if (textView31 != null) {
                textView31.setText(getString(R.string.lb_on));
            }
        } else if (textView31 != null) {
            textView31.setText(getString(R.string.lb_off));
        }
        TextView textView32 = (TextView) this.mView.findViewById(R.id.LeiDaJingYing);
        if ((this.carSetData[15] & 1) > 0) {
            if (textView32 != null) {
                textView32.setText(getString(R.string.lb_on));
            }
        } else if (textView32 != null) {
            textView32.setText(getString(R.string.lb_off));
        }
    }
}
