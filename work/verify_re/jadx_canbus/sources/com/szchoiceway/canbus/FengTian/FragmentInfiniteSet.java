package com.szchoiceway.canbus.FengTian;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentInfiniteSet extends FragmentCanBase implements View.OnClickListener {
    private static final int MSG_CARSET_INFO = 4352;
    private static final int MSG_REFRESH_UI = 4353;
    public static final String TAG = "FragmentInfiniteSet";
    private View mView = null;
    private boolean mInitVar = false;
    private TextView mTvLinMingDu = null;
    private TextView mTvYanShi = null;
    private TextView mTvJieShuo = null;
    private TextView mTvZL = null;
    private TextView mTvZDD = null;
    private RelativeLayout mLytMsgYesNo = null;
    private CarSetModule mModule = new CarSetModule();
    private byte[] olda = null;
    private byte[] oldb = null;
    private byte[] oldc = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentInfiniteSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4352) {
                FragmentInfiniteSet.this.parseAmpInfo((byte[]) msg.obj);
            } else {
                if (i != FragmentInfiniteSet.MSG_REFRESH_UI) {
                    return;
                }
                FragmentInfiniteSet.this.refreshShowSetUI();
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
        this.mHandler.removeCallbacksAndMessages(null);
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
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FengTian.FragmentInfiniteSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentInfiniteSet.TAG, "Thread run");
                    FragmentInfiniteSet.this.registerReceiver();
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        if (this.mLogoType == 40 && this.mCarYear == 2) {
            return inflater.inflate(R.layout.fragment_infinint_set_fx35_12, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_infinint_set, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (view == null) {
            return;
        }
        this.mLytMsgYesNo = (RelativeLayout) view.findViewById(R.id.LytMsgYesNo);
        this.mTvLinMingDu = (TextView) view.findViewById(R.id.tvLinMingDu);
        this.mTvJieShuo = (TextView) view.findViewById(R.id.tvJieShuo);
        this.mTvYanShi = (TextView) view.findViewById(R.id.tvYanShi);
        this.mTvZL = (TextView) view.findViewById(R.id.tvZL);
        this.mTvZDD = (TextView) view.findViewById(R.id.tvZDD);
        int[] iArr = {R.id.btnLmdLeft, R.id.btnLmdRight, R.id.btnYsLeft, R.id.btnYsRight, R.id.btnJieShuoLeft, R.id.btnJieShuoRight, R.id.btnZlLeft, R.id.btnZlRight, R.id.btnZDDLeft, R.id.btnZDDRight, R.id.btnMoRen, R.id.BtnResetYes, R.id.BtnResetNo, R.id.btnPrev0, R.id.BtnNext0, R.id.btnPrev1, R.id.BtnNext1, R.id.btnPrev2, R.id.BtnNext2, R.id.btnPrev3, R.id.BtnNext3, R.id.btnPrev4, R.id.BtnNext4, R.id.btnPrev5, R.id.BtnNext5, R.id.btnPrev6, R.id.BtnNext6, R.id.btnPrev7, R.id.BtnNext7, R.id.btnPrev8, R.id.BtnNext8, R.id.btnPrev12, R.id.BtnNext12, R.id.btnPrev13, R.id.BtnNext13, R.id.btnPrev14, R.id.BtnNext14, R.id.btnPrev15, R.id.BtnNext15, R.id.btnPrev16, R.id.BtnNext16, R.id.btnPrev17, R.id.BtnNext17, R.id.btnResetYou, R.id.btnPrev18, R.id.BtnNext18, R.id.btnPrev19, R.id.BtnNext19, R.id.btnPrev20, R.id.BtnNext20, R.id.btnPrev21, R.id.BtnNext21, R.id.btnPrev22, R.id.BtnNext22, R.id.btnPrev23, R.id.BtnNext23, R.id.btnPrev24, R.id.BtnNext24};
        for (int i = 0; i < 58; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        View viewFindViewById2 = view.findViewById(R.id.rehi);
        View viewFindViewById3 = view.findViewById(R.id.rehi1);
        View viewFindViewById4 = view.findViewById(R.id.rehi2);
        View viewFindViewById5 = view.findViewById(R.id.rehi4);
        View viewFindViewById6 = view.findViewById(R.id.cejiao);
        View viewFindViewById7 = view.findViewById(R.id.zhongyang);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.liFx35);
        if (this.mLogoType == 32 || (this.mLogoType == 40 && this.mCarYear == 1)) {
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(0);
                return;
            }
            return;
        }
        if (this.mLogoType == 31) {
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(0);
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(8);
                return;
            }
            return;
        }
        if (this.mLogoType == 30) {
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(0);
            }
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(0);
                return;
            }
            return;
        }
        if (this.mLogoType == 40) {
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(0);
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(8);
            }
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            View viewFindViewById8 = view.findViewById(R.id.re15);
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(4);
            }
            this.mHandler.sendEmptyMessage(MSG_REFRESH_UI);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:51:0x0111  */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    /* JADX WARN: Code duplicated, block: B:64:0x015e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0208  */
    /* JADX WARN: Code duplicated, block: B:89:0x020e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0218  */
    /* JADX WARN: Code duplicated, block: B:92:0x021e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0228  */
    /* JADX WARN: Code duplicated, block: B:95:0x022e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0234  */
    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        switch (id) {
            case R.id.BtnNext0 /* -1609957317 */:
                sendQx50CarKeySet((byte) -102, (byte) 10);
                break;
            case R.id.BtnNext1 /* -1609957316 */:
                sendQx50CarKeySet((byte) -102, (byte) 11);
                break;
            default:
                switch (id) {
                    case R.id.BtnNext12 /* -1609957313 */:
                        sendQx50CarKeySet((byte) -101, (byte) 3);
                        break;
                    case R.id.BtnNext13 /* -1609957312 */:
                        sendQx50CarKeySet((byte) -101, (byte) 13);
                        break;
                    case R.id.BtnNext14 /* -1609957311 */:
                        sendQx50CarKeySet((byte) -101, (byte) 14);
                        break;
                    case R.id.BtnNext15 /* -1609957310 */:
                        sendQx50CarKeySet((byte) -101, (byte) 15);
                        break;
                    case R.id.BtnNext16 /* -1609957309 */:
                        sendQx50CarKeySet((byte) -101, (byte) 16);
                        break;
                    case R.id.BtnNext17 /* -1609957308 */:
                        sendQx50CarKeySet((byte) -101, (byte) 6);
                        break;
                    case R.id.BtnNext18 /* -1609957307 */:
                        sendQx50CarKeySet((byte) -101, (byte) 17);
                        break;
                    case R.id.BtnNext19 /* -1609957306 */:
                        sendQx50CarKeySet((byte) -101, (byte) 18);
                        break;
                    case R.id.BtnNext2 /* -1609957305 */:
                        sendQx50CarKeySet((byte) -101, (byte) 9);
                        break;
                    case R.id.BtnNext20 /* -1609957304 */:
                        sendQx50CarKeySet((byte) -101, (byte) 19);
                        break;
                    case R.id.BtnNext21 /* -1609957303 */:
                        sendQx50CarKeySet((byte) -101, (byte) 20);
                        break;
                    case R.id.BtnNext22 /* -1609957302 */:
                        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_FIRST_SHOW_KEY, 0);
                        if (recordInteger == 1) {
                            sendQx50CarKeySet((byte) -101, (byte) 23);
                            this.mProvider.updateRecord(SysProviderOpt.SYS_FIRST_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                        } else if (recordInteger == 2) {
                            sendQx50CarKeySet((byte) -101, (byte) 21);
                            this.mProvider.updateRecord(SysProviderOpt.SYS_FIRST_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                        } else {
                            sendQx50CarKeySet((byte) -101, (byte) 22);
                            this.mProvider.updateRecord(SysProviderOpt.SYS_FIRST_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                        }
                        this.mHandler.sendEmptyMessage(MSG_REFRESH_UI);
                        break;
                    case R.id.BtnNext23 /* -1609957301 */:
                        int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_SECOND_SHOW_KEY, 0);
                        if (recordInteger2 == 1) {
                            sendQx50CarKeySet((byte) -101, (byte) 26);
                            this.mProvider.updateRecord(SysProviderOpt.SYS_SECOND_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                        } else if (recordInteger2 == 2) {
                            sendQx50CarKeySet((byte) -101, (byte) 24);
                            this.mProvider.updateRecord(SysProviderOpt.SYS_SECOND_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                        } else {
                            sendQx50CarKeySet((byte) -101, (byte) 25);
                            this.mProvider.updateRecord(SysProviderOpt.SYS_SECOND_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                        }
                        this.mHandler.sendEmptyMessage(MSG_REFRESH_UI);
                        break;
                    case R.id.BtnNext24 /* -1609957300 */:
                        int recordInteger3 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_THIRD_SHOW_KEY, 0);
                        if (recordInteger3 == 1) {
                            sendQx50CarKeySet((byte) -101, (byte) 29);
                            this.mProvider.updateRecord(SysProviderOpt.SYS_THIRD_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                        } else if (recordInteger3 == 2) {
                            sendQx50CarKeySet((byte) -101, (byte) 27);
                            this.mProvider.updateRecord(SysProviderOpt.SYS_THIRD_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                        } else {
                            sendQx50CarKeySet((byte) -101, (byte) 28);
                            this.mProvider.updateRecord(SysProviderOpt.SYS_THIRD_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                        }
                        this.mHandler.sendEmptyMessage(MSG_REFRESH_UI);
                        break;
                    default:
                        switch (id) {
                            case R.id.BtnNext3 /* -1609957298 */:
                                sendQx50CarKeySet((byte) -101, (byte) 4);
                                break;
                            case R.id.BtnNext4 /* -1609957297 */:
                                sendQx50CarKeySet((byte) -101, (byte) 3);
                                break;
                            case R.id.BtnNext5 /* -1609957296 */:
                                sendQx50CarKeySet((byte) -101, (byte) 2);
                                break;
                            case R.id.BtnNext6 /* -1609957295 */:
                                sendQx50CarKeySet((byte) -101, (byte) 1);
                                break;
                            case R.id.BtnNext7 /* -1609957294 */:
                                sendQx50CarKeySet((byte) -101, (byte) 6);
                                break;
                            case R.id.BtnNext8 /* -1609957293 */:
                                sendQx50CarKeySet((byte) -101, (byte) 8);
                                break;
                            default:
                                switch (id) {
                                    case R.id.BtnResetNo /* -1609956366 */:
                                        this.mLytMsgYesNo.setVisibility(8);
                                        break;
                                    case R.id.BtnResetYes /* -1609956365 */:
                                        sendQx50CarKeySet((byte) -102, (byte) 9);
                                        this.mLytMsgYesNo.setVisibility(8);
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.btnJieShuoLeft /* -1609954757 */:
                                            case R.id.btnJieShuoRight /* -1609954756 */:
                                                sendQx50CarKeySet((byte) -102, (byte) 7);
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.btnLmdLeft /* -1609954721 */:
                                                        sendQx50CarKeySet((byte) -102, (byte) 3);
                                                        break;
                                                    case R.id.btnLmdRight /* -1609954720 */:
                                                        sendQx50CarKeySet((byte) -102, (byte) 4);
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.btnMoRen /* -1609954701 */:
                                                                this.mLytMsgYesNo.setVisibility(0);
                                                                break;
                                                            case R.id.btnPrev12 /* -1609954616 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 3);
                                                                break;
                                                            case R.id.btnPrev13 /* -1609954615 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 12);
                                                                break;
                                                            case R.id.btnPrev14 /* -1609954614 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 14);
                                                                break;
                                                            case R.id.btnPrev15 /* -1609954613 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 15);
                                                                break;
                                                            case R.id.btnPrev16 /* -1609954612 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 16);
                                                                break;
                                                            case R.id.btnPrev17 /* -1609954611 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 5);
                                                                break;
                                                            case R.id.btnPrev18 /* -1609954610 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 17);
                                                                break;
                                                            case R.id.btnPrev19 /* -1609954609 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 18);
                                                                break;
                                                            case R.id.btnPrev2 /* -1609954608 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 9);
                                                                break;
                                                            case R.id.btnPrev20 /* -1609954607 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 19);
                                                                break;
                                                            case R.id.btnPrev21 /* -1609954606 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 20);
                                                                break;
                                                            case R.id.btnPrev22 /* -1609954605 */:
                                                                int recordInteger4 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_FIRST_SHOW_KEY, 0);
                                                                if (recordInteger4 == 1) {
                                                                    sendQx50CarKeySet((byte) -101, (byte) 21);
                                                                    this.mProvider.updateRecord(SysProviderOpt.SYS_FIRST_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                                                } else if (recordInteger4 == 2) {
                                                                    sendQx50CarKeySet((byte) -101, (byte) 22);
                                                                    this.mProvider.updateRecord(SysProviderOpt.SYS_FIRST_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                                                } else {
                                                                    sendQx50CarKeySet((byte) -101, (byte) 23);
                                                                    this.mProvider.updateRecord(SysProviderOpt.SYS_FIRST_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                                                                }
                                                                this.mHandler.sendEmptyMessage(MSG_REFRESH_UI);
                                                                break;
                                                            case R.id.btnPrev23 /* -1609954604 */:
                                                                int recordInteger5 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_SECOND_SHOW_KEY, 0);
                                                                if (recordInteger5 == 1) {
                                                                    sendQx50CarKeySet((byte) -101, (byte) 24);
                                                                    this.mProvider.updateRecord(SysProviderOpt.SYS_SECOND_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                                                } else if (recordInteger5 == 2) {
                                                                    sendQx50CarKeySet((byte) -101, (byte) 25);
                                                                    this.mProvider.updateRecord(SysProviderOpt.SYS_SECOND_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                                                } else {
                                                                    sendQx50CarKeySet((byte) -101, (byte) 26);
                                                                    this.mProvider.updateRecord(SysProviderOpt.SYS_SECOND_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                                                                }
                                                                this.mHandler.sendEmptyMessage(MSG_REFRESH_UI);
                                                                break;
                                                            case R.id.btnPrev24 /* -1609954603 */:
                                                                int recordInteger6 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_THIRD_SHOW_KEY, 0);
                                                                if (recordInteger6 == 1) {
                                                                    sendQx50CarKeySet((byte) -101, (byte) 27);
                                                                    this.mProvider.updateRecord(SysProviderOpt.SYS_THIRD_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                                                                } else if (recordInteger6 == 2) {
                                                                    sendQx50CarKeySet((byte) -101, (byte) 28);
                                                                    this.mProvider.updateRecord(SysProviderOpt.SYS_THIRD_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                                                                } else {
                                                                    sendQx50CarKeySet((byte) -101, (byte) 29);
                                                                    this.mProvider.updateRecord(SysProviderOpt.SYS_THIRD_SHOW_KEY, AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                                                                }
                                                                this.mHandler.sendEmptyMessage(MSG_REFRESH_UI);
                                                                break;
                                                            case R.id.btnPrev3 /* -1609954602 */:
                                                                sendQx50CarKeySet((byte) -101, (byte) 4);
                                                                break;
                                                            case R.id.btnResetYou /* -1609954492 */:
                                                                sendQx50CarKeySet((byte) -102, (byte) 12);
                                                                break;
                                                            case R.id.btnZDDLeft /* -1609954366 */:
                                                            case R.id.btnZDDRight /* -1609954365 */:
                                                                sendQx50CarKeySet((byte) -102, (byte) 2);
                                                                break;
                                                            case R.id.btnZlLeft /* -1609954357 */:
                                                            case R.id.btnZlRight /* -1609954356 */:
                                                                sendQx50CarKeySet((byte) -102, (byte) 8);
                                                                break;
                                                            default:
                                                                switch (id) {
                                                                    case R.id.btnPrev0 /* -1609954620 */:
                                                                        sendQx50CarKeySet((byte) -102, (byte) 0);
                                                                        break;
                                                                    case R.id.btnPrev1 /* -1609954619 */:
                                                                        sendQx50CarKeySet((byte) -102, (byte) 0);
                                                                        break;
                                                                    default:
                                                                        switch (id) {
                                                                            case R.id.btnPrev4 /* -1609954600 */:
                                                                                sendQx50CarKeySet((byte) -101, (byte) 3);
                                                                                break;
                                                                            case R.id.btnPrev5 /* -1609954599 */:
                                                                                sendQx50CarKeySet((byte) -101, (byte) 2);
                                                                                break;
                                                                            case R.id.btnPrev6 /* -1609954598 */:
                                                                                sendQx50CarKeySet((byte) -101, (byte) 1);
                                                                                break;
                                                                            case R.id.btnPrev7 /* -1609954597 */:
                                                                                sendQx50CarKeySet((byte) -101, (byte) 5);
                                                                                break;
                                                                            case R.id.btnPrev8 /* -1609954596 */:
                                                                                sendQx50CarKeySet((byte) -101, (byte) 7);
                                                                                break;
                                                                            default:
                                                                                switch (id) {
                                                                                    case R.id.btnYsLeft /* -1609954370 */:
                                                                                        sendQx50CarKeySet((byte) -102, (byte) 5);
                                                                                        break;
                                                                                    case R.id.btnYsRight /* -1609954369 */:
                                                                                        sendQx50CarKeySet((byte) -102, (byte) 6);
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
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.QX50_CAR_SET_INFO);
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
            if (intent.getAction().equals(EventUtils.QX50_CAR_SET_INFO)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra(EventUtils.QX50_CAR_SET);
                FragmentInfiniteSet.this.mHandler.sendMessage(FragmentInfiniteSet.this.mHandler.obtainMessage(4352, byteArrayExtra));
                Log.i(FragmentInfiniteSet.TAG, "onReceive: " + EventUtils.bytesToHexString(byteArrayExtra));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshShowSetUI() {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        TextView textView = (TextView) this.mView.findViewById(R.id.tvHi22);
        if (textView != null) {
            int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_FIRST_SHOW_KEY, 0);
            if (recordInteger == 1) {
                textView.setText(getString(R.string.lbl_side_camera));
            } else if (recordInteger == 2) {
                textView.setText(getString(R.string.lbl_wide_area));
            } else {
                textView.setText(getString(R.string.lbl_overlooking));
            }
        }
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tvHi23);
        if (textView2 != null) {
            int recordInteger2 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_SECOND_SHOW_KEY, 0);
            if (recordInteger2 == 1) {
                textView2.setText(getString(R.string.lbl_side_camera));
            } else if (recordInteger2 == 2) {
                textView2.setText(getString(R.string.lbl_wide_area));
            } else {
                textView2.setText(getString(R.string.lbl_overlooking));
            }
        }
        TextView textView3 = (TextView) this.mView.findViewById(R.id.tvHi24);
        if (textView3 != null) {
            int recordInteger3 = this.mProvider.getRecordInteger(SysProviderOpt.SYS_THIRD_SHOW_KEY, 0);
            if (recordInteger3 == 1) {
                textView3.setText(getString(R.string.lbl_side_camera));
            } else if (recordInteger3 == 2) {
                textView3.setText(getString(R.string.lbl_wide_area));
            } else {
                textView3.setText(getString(R.string.lbl_overlooking));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseAmpInfo(byte[] carSetInfo) {
        TextView textView;
        Log.i(TAG, "parseAmpInfo: " + EventUtils.bytesToHexString(carSetInfo));
        if (carSetInfo == null || this.mView == null || getActivity() == null) {
            return;
        }
        if (carSetInfo[0] == 42) {
            this.olda = carSetInfo;
            TextView textView2 = (TextView) this.mView.findViewById(R.id.tvHi0);
            if ((carSetInfo[2] & 16) > 0) {
                if (textView2 != null) {
                    textView2.setText(R.string.lb_on);
                }
            } else if (textView2 != null) {
                textView2.setText(R.string.lb_off);
            }
            TextView textView3 = (TextView) this.mView.findViewById(R.id.tvHi1);
            if ((carSetInfo[2] & 8) > 0) {
                if (textView3 != null) {
                    textView3.setText(R.string.lb_on);
                }
            } else if (textView3 != null) {
                textView3.setText(R.string.lb_off);
            }
            if ((carSetInfo[2] & 4) > 0) {
                TextView textView4 = this.mTvZDD;
                if (textView4 != null) {
                    textView4.setText(R.string.lb_on);
                }
            } else {
                TextView textView5 = this.mTvZDD;
                if (textView5 != null) {
                    textView5.setText(R.string.lb_off);
                }
            }
            if ((carSetInfo[2] & 2) > 0) {
                TextView textView6 = this.mTvJieShuo;
                if (textView6 != null) {
                    textView6.setText(R.string.lb_on);
                }
            } else {
                TextView textView7 = this.mTvJieShuo;
                if (textView7 != null) {
                    textView7.setText(R.string.lb_off);
                }
            }
            if ((carSetInfo[2] & 1) > 0) {
                TextView textView8 = this.mTvZL;
                if (textView8 != null) {
                    textView8.setText(R.string.lb_on);
                }
            } else {
                TextView textView9 = this.mTvZL;
                if (textView9 != null) {
                    textView9.setText(R.string.lb_off);
                }
            }
            byte b = carSetInfo[3];
            if (b == 1) {
                TextView textView10 = this.mTvLinMingDu;
                if (textView10 != null) {
                    textView10.setText(AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                }
            } else if (b == 2) {
                TextView textView11 = this.mTvLinMingDu;
                if (textView11 != null) {
                    textView11.setText(AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                }
            } else if (b == 3) {
                TextView textView12 = this.mTvLinMingDu;
                if (textView12 != null) {
                    textView12.setText("3");
                }
            } else if (b == 4 && (textView = this.mTvLinMingDu) != null) {
                textView.setText("4");
            }
            switch (carSetInfo[4]) {
                case 0:
                    TextView textView13 = this.mTvYanShi;
                    if (textView13 != null) {
                        textView13.setText("0S");
                    }
                    break;
                case 1:
                    TextView textView14 = this.mTvYanShi;
                    if (textView14 != null) {
                        textView14.setText("30S");
                    }
                    break;
                case 2:
                    TextView textView15 = this.mTvYanShi;
                    if (textView15 != null) {
                        textView15.setText("45S");
                    }
                    break;
                case 3:
                    TextView textView16 = this.mTvYanShi;
                    if (textView16 != null) {
                        textView16.setText("60S");
                    }
                    break;
                case 4:
                    TextView textView17 = this.mTvYanShi;
                    if (textView17 != null) {
                        textView17.setText("90S");
                    }
                    break;
                case 5:
                    TextView textView18 = this.mTvYanShi;
                    if (textView18 != null) {
                        textView18.setText("120S");
                    }
                    break;
                case 6:
                    TextView textView19 = this.mTvYanShi;
                    if (textView19 != null) {
                        textView19.setText("150S");
                    }
                    break;
                case 7:
                    TextView textView20 = this.mTvYanShi;
                    if (textView20 != null) {
                        textView20.setText("180S");
                    }
                    break;
            }
            return;
        }
        if (carSetInfo[0] == 43) {
            this.oldb = carSetInfo;
            TextView textView21 = (TextView) this.mView.findViewById(R.id.tvHi2);
            if ((carSetInfo[2] & 16) > 0) {
                if (textView21 != null) {
                    textView21.setText(R.string.lb_on);
                }
            } else if (textView21 != null) {
                textView21.setText(R.string.lb_off);
            }
            TextView textView22 = (TextView) this.mView.findViewById(R.id.tvHi3);
            if ((carSetInfo[2] & 8) > 0) {
                if (textView22 != null) {
                    textView22.setText(R.string.lb_on);
                }
            } else if (textView22 != null) {
                textView22.setText(R.string.lb_off);
            }
            TextView textView23 = (TextView) this.mView.findViewById(R.id.tvHi4);
            if ((carSetInfo[2] & 4) > 0) {
                if (textView23 != null) {
                    textView23.setText(R.string.lb_on);
                }
            } else if (textView23 != null) {
                textView23.setText(R.string.lb_off);
            }
            TextView textView24 = (TextView) this.mView.findViewById(R.id.tvHi5);
            if ((carSetInfo[2] & 2) > 0) {
                if (textView24 != null) {
                    textView24.setText(R.string.lb_on);
                }
            } else if (textView24 != null) {
                textView24.setText(R.string.lb_off);
            }
            TextView textView25 = (TextView) this.mView.findViewById(R.id.tvHi6);
            if ((carSetInfo[2] & 1) > 0) {
                if (textView25 != null) {
                    textView25.setText(R.string.lb_on);
                }
            } else if (textView25 != null) {
                textView25.setText(R.string.lb_off);
            }
            TextView textView26 = (TextView) this.mView.findViewById(R.id.tvHi7);
            byte b2 = carSetInfo[3];
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 == 4 && textView26 != null) {
                            textView26.setText(R.string.lbl_car_tishiqi_4);
                        }
                    } else if (textView26 != null) {
                        textView26.setText(R.string.lbl_car_tishiqi_3);
                    }
                } else if (textView26 != null) {
                    textView26.setText(R.string.lbl_car_tishiqi_2);
                }
            } else if (textView26 != null) {
                textView26.setText(R.string.lbl_car_tishiqi_1);
            }
            TextView textView27 = (TextView) this.mView.findViewById(R.id.tvHi8);
            byte b3 = carSetInfo[4];
            if (b3 != 1) {
                if (b3 != 2) {
                    if (b3 != 3) {
                        if (b3 == 4 && textView27 != null) {
                            textView27.setText(R.string.lbl_car_tishiqi_4);
                        }
                    } else if (textView27 != null) {
                        textView27.setText(R.string.lbl_car_tishiqi_3);
                    }
                } else if (textView27 != null) {
                    textView27.setText(R.string.lbl_car_tishiqi_2);
                }
            } else if (textView27 != null) {
                textView27.setText(R.string.lbl_car_tishiqi_1);
            }
            TextView textView28 = (TextView) this.mView.findViewById(R.id.tvHi12);
            if ((carSetInfo[2] & 4) > 0) {
                if (textView28 != null) {
                    textView28.setText(R.string.lb_on);
                }
            } else if (textView28 != null) {
                textView28.setText(R.string.lb_off);
            }
            if (carSetInfo.length < 7) {
                return;
            }
            TextView textView29 = (TextView) this.mView.findViewById(R.id.tvHi13);
            byte b4 = carSetInfo[5];
            if (b4 != 1) {
                if (b4 != 2) {
                    if (b4 != 3) {
                        if (b4 == 4 && textView29 != null) {
                            textView29.setText("4");
                        }
                    } else if (textView29 != null) {
                        textView29.setText("3");
                    }
                } else if (textView29 != null) {
                    textView29.setText(AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                }
            } else if (textView29 != null) {
                textView29.setText(AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
            }
            TextView textView30 = (TextView) this.mView.findViewById(R.id.tvHi14);
            if ((carSetInfo[6] & 4) > 0) {
                if (textView30 != null) {
                    textView30.setText(R.string.lb_on);
                }
            } else if (textView30 != null) {
                textView30.setText(R.string.lb_off);
            }
            TextView textView31 = (TextView) this.mView.findViewById(R.id.tvHi15);
            if ((carSetInfo[6] & 2) > 0) {
                if (textView31 != null) {
                    textView31.setText(R.string.lb_on);
                }
            } else if (textView31 != null) {
                textView31.setText(R.string.lb_off);
            }
            TextView textView32 = (TextView) this.mView.findViewById(R.id.tvHi16);
            if ((carSetInfo[6] & 1) > 0) {
                if (textView32 != null) {
                    textView32.setText(R.string.lb_on);
                }
            } else if (textView32 != null) {
                textView32.setText(R.string.lb_off);
            }
            TextView textView33 = (TextView) this.mView.findViewById(R.id.tvHi17);
            byte b5 = carSetInfo[3];
            if (b5 != 1) {
                if (b5 != 2) {
                    if (b5 != 3) {
                        if (b5 == 4 && textView33 != null) {
                            textView33.setText(R.string.lbl_car_tishiqi_4);
                        }
                    } else if (textView33 != null) {
                        textView33.setText(R.string.lbl_car_tishiqi_3);
                    }
                } else if (textView33 != null) {
                    textView33.setText(R.string.lbl_car_tishiqi_2);
                }
            } else if (textView33 != null) {
                textView33.setText(R.string.lbl_car_tishiqi_1);
            }
            TextView textView34 = (TextView) this.mView.findViewById(R.id.tvHi18);
            if ((carSetInfo[6] & 8) > 0) {
                if (textView34 != null) {
                    textView34.setText(R.string.lb_on);
                }
            } else if (textView34 != null) {
                textView34.setText(R.string.lb_off);
            }
            TextView textView35 = (TextView) this.mView.findViewById(R.id.tvHi19);
            if ((carSetInfo[6] & 16) > 0) {
                if (textView35 != null) {
                    textView35.setText(R.string.lb_on);
                }
            } else if (textView35 != null) {
                textView35.setText(R.string.lb_off);
            }
            TextView textView36 = (TextView) this.mView.findViewById(R.id.tvHi20);
            if ((carSetInfo[6] & 32) > 0) {
                if (textView36 != null) {
                    textView36.setText(R.string.lb_on);
                }
            } else if (textView36 != null) {
                textView36.setText(R.string.lb_off);
            }
            TextView textView37 = (TextView) this.mView.findViewById(R.id.tvHi21);
            if ((carSetInfo[6] & 64) > 0) {
                if (textView37 != null) {
                    textView37.setText(R.string.lb_on);
                    return;
                }
                return;
            } else {
                if (textView37 != null) {
                    textView37.setText(R.string.lb_off);
                    return;
                }
                return;
            }
        }
        this.oldc = carSetInfo;
        TextView textView38 = (TextView) this.mView.findViewById(R.id.tvHi9);
        String str = (((carSetInfo[2] & 255) * 256) + (carSetInfo[3] & 255)) + " km";
        if (textView38 != null) {
            textView38.setText(str);
        }
        TextView textView39 = (TextView) this.mView.findViewById(R.id.tvHi10);
        String str2 = (((carSetInfo[4] & 255) * 256) + (carSetInfo[5] & 255)) + " L/100km";
        if (textView39 != null) {
            textView39.setText(str2);
        }
        TextView textView40 = (TextView) this.mView.findViewById(R.id.tvHi11);
        String str3 = (((carSetInfo[6] & 255) * 256) + (carSetInfo[7] & 255)) + " L/100km";
        if (textView40 != null) {
            textView40.setText(str3);
        }
    }

    public void sendCanbusDataOther(byte[] byData) {
        if (byData == null) {
            return;
        }
        byte[] bArr = new byte[byData.length + 1];
        bArr[0] = 48;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 1, byData.length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void sendQx50CarKeySet(byte a, byte b) {
        if (this.mCustomerType != 15) {
            byte[] bArr = {-1, 85, -102, 1, 0, -101};
            bArr[2] = a;
            bArr[4] = b;
            bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
            sendCanbusDataOther(bArr);
            return;
        }
        byte[] bArr2 = {-1, 85, -102, 1, 0, -101};
        Intent intent = new Intent();
        intent.setAction(EventUtils.SEND_QX50_CAR_SET_INFO);
        bArr2[4] = b;
        bArr2[5] = (byte) (bArr2[2] + bArr2[3] + bArr2[4]);
        intent.putExtra(EventUtils.SEND_QX50_CAR_SET, bArr2);
        getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
    }
}
