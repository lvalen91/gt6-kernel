package com.szchoiceway.canbus.FocusCanbus;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFocusSync extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentFocusSync";
    private boolean mNightMode;
    public static stFocusSetInfo m_stCarSetStatus = new stFocusSetInfo();
    private static final String[] StrCurMenu = {"None", "Phone", "LINE IN", "A2DP", "USB", "IPOD"};
    public static stSyncInfo m_stSyncInfo = new stSyncInfo();
    public static stSyncV3MenuInfo m_stSyncV3MenuInfo = new stSyncV3MenuInfo();
    public static stSyncV3MenuItemInfo m_stSyncV3MenuItemInfo = new stSyncV3MenuItemInfo();
    public static stSyncV3MediaPlayTimeInfo m_stSyncV3MediaPlayTimeInfo = new stSyncV3MediaPlayTimeInfo();
    public static stSyncV3PhoneCallInfo m_stSyncV3PhoneCallInfo = new stSyncV3PhoneCallInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private View mlytCtlPane = null;
    private View mlytNumPane = null;
    private boolean mbShowCtrlPanel = true;
    private int[] SignalPic = {R.drawable.fordicon103, R.drawable.fordicon104, R.drawable.fordicon105, R.drawable.fordicon106, R.drawable.fordicon107};
    private int[] BattPic = {R.drawable.fordicon97, R.drawable.fordicon98, R.drawable.fordicon99, R.drawable.fordicon100, R.drawable.fordicon101};
    private ImageView mImgSignalPic = null;
    private ImageView mImgBattPic = null;
    private ImageView LstLeftIcon0 = null;
    private ImageView LstLeftIcon1 = null;
    private ImageView LstLeftIcon2 = null;
    private ImageView LstLeftIcon3 = null;
    private ImageView LstLeftIcon4 = null;
    private ImageView LstRightIcon0 = null;
    private ImageView LstRightIcon1 = null;
    private ImageView LstRightIcon2 = null;
    private ImageView LstRightIcon3 = null;
    private ImageView LstRightIcon4 = null;
    private ImageView ImgSYNCSoftKeyIcon0 = null;
    private ImageView ImgSYNCSoftKeyIcon1 = null;
    private ImageView ImgSYNCSoftKeyIcon2 = null;
    private ImageView ImgSYNCSoftKeyIcon3 = null;
    private TextView LineInfor0 = null;
    private TextView LineInfor1 = null;
    private TextView LineInfor2 = null;
    private TextView LineInfor3 = null;
    private TextView LineInfor4 = null;
    private int[] IconLst = new int[0];
    private int ss_FocusKey_Null = 0;
    private int SS_FocusKey_SPEECH = 1;
    private int SS_FocusKey_MENU = 2;
    private int SS_FocusKey_PHONE = 3;
    private int SS_FocusKey_END = 4;
    private int SS_FocusKey_SEND = 5;
    private int SS_FocusKey_INFO = 6;
    private int SS_FocusKey_SHUFF = 7;
    private int SS_FocusKey_PREV = 8;
    private int SS_FocusKey_NEXT = 9;
    private int SS_FocusKey_UP = 10;
    private int SS_FocusKey_DOWN = 11;
    private int SS_FocusKey_OK = 12;
    private int SS_FocusKey_NUM0 = 13;
    private int SS_FocusKey_NUM1 = 14;
    private int SS_FocusKey_NUM2 = 15;
    private int SS_FocusKey_NUM3 = 16;
    private int SS_FocusKey_NUM4 = 17;
    private int SS_FocusKey_NUM5 = 18;
    private int SS_FocusKey_NUM6 = 19;
    private int SS_FocusKey_NUM7 = 20;
    private int SS_FocusKey_NUM8 = 21;
    private int SS_FocusKey_NUM9 = 22;
    private int SS_FocusKey_XING = 23;
    private int SS_FocusKey_JING = 24;
    private int SS_FocusKey_LEFT = 25;
    private int SS_FocusKey_RIGHT = 26;
    private int SS_FocusKey_AUX = 27;
    private int SS_FocusKey_S1 = 28;
    private int SS_FocusKey_S2 = 29;
    private int SS_FocusKey_S3 = 30;
    private int SS_FocusKey_S4 = 31;
    private int SS_FocusKey_APP = 32;
    private int SS_FocusKey_2MEDIA = 129;
    private int SS_FocusKey_2OTHERS = EventUtils.CARTYPE_MAGOTAN_MANUAL_AIR;
    private int SS_FocusKey_READY = EventUtils.CARTYPE_VW_CC_LO;
    private int SS_FocusKey_QUIT_SYNC = EventUtils.CARTYPE_VW_CC_HI;
    private int SS_FocusKey_LINE0 = 145;
    private int SS_FocusKey_LINE1 = EventUtils.CARTYPE_OULANDE_NEW_HI;
    private int SS_FocusKey_LINE2 = EventUtils.CARTYPE_RUIZHI_OLD;
    private int SS_FocusKey_LINE3 = EventUtils.CARTYPE_OLD_HUANGGUAN_HI_RIGHT;
    private int SS_FocusKey_LINE4 = EventUtils.CARTYPE_MAITENG2017_MANUAL_LO;
    private int eControlCmdID_TEMP_UNIT = -96;
    private int eControlCmdID_SYNC = -95;
    private int eControlCmdID_PANNEL_LED = -94;
    private int eControlCmdID_CAR_SET = -93;
    private int eControlCmdID_LAN_SET = -92;
    private int eControlCmdID_AIR_KEY = -84;
    private int eControlCmdID_AIR_FUN = -83;
    private int eControlCmdID_AIR_COOL_HEAT = -82;
    private int eControlCmdID_AJUST_LEFT_TEMP = -86;
    private int eControlCmdID_AJUST_RIGHT_TEMP = -85;
    private int eControlCmdID_SEAT_HEAT = -87;
    private int SYNC_MENU_ICON_NONE = 0;
    private int SYNC_MENU_ICON_PHONE = 2;
    private int SYNC_MENU_ICON_LINE_IN = 5;
    private int SYNC_MENU_ICON_A2DP = 8;
    private int SYNC_MENU_ICON_USB = 10;
    private int SYNC_MENU_ICON_IPOD = 12;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFocusSync.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4101) {
                if (msg.arg1 == 1) {
                    return;
                }
                int i2 = msg.arg1;
            }
            if (i == 4369) {
                if (FragmentFocusSync.this.mAirSupplierID == 17) {
                    FragmentFocusSync.this.GetstSyncInfo();
                    if (FragmentFocusSync.m_stSyncInfo.bIsInitiativeCheckIn) {
                        return;
                    }
                    FragmentFocusSync fragmentFocusSync = FragmentFocusSync.this;
                    fragmentFocusSync.sendConsoleCmd((byte) fragmentFocusSync.eControlCmdID_SYNC, (byte) FragmentFocusSync.this.SS_FocusKey_2MEDIA);
                    return;
                }
                return;
            }
            switch (i) {
                case 4096:
                    FragmentFocusSync.this.GetstYageSetInfo();
                    FragmentFocusSync.this.GetstSyncInfo();
                    FragmentFocusSync.this.GetstSyncV3MenuInfo();
                    FragmentFocusSync.this.GetstSyncV3MenuItemInfo();
                    FragmentFocusSync.this.GetstSyncV3MediaPlayTimeInfo();
                    FragmentFocusSync.this.GetstSyncV3PhoneCallInfo();
                    FragmentFocusSync.this.OnRefreshSyncInofo();
                    break;
                case 4097:
                    FragmentFocusSync.m_stSyncInfo.bIsInitiativeCheckIn = false;
                    FragmentFocusSync.this.getActivity().finish();
                    break;
                case 4098:
                    FragmentFocusSync.this.OnKeyEvent((byte) (msg.arg1 & 255));
                    break;
            }
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFocusSync.3
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                FragmentFocusSync.this.mhandler.sendEmptyMessage(iEvtMsgid);
                return;
            }
            if (iEvtMsgid == 4098) {
                Message messageObtainMessage = FragmentFocusSync.this.mhandler.obtainMessage();
                messageObtainMessage.what = 4098;
                messageObtainMessage.arg1 = lParam;
                FragmentFocusSync.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage2 = FragmentFocusSync.this.mhandler.obtainMessage();
                messageObtainMessage2.what = iEvtMsgid;
                messageObtainMessage2.arg1 = wParam;
                messageObtainMessage2.arg2 = lParam;
                FragmentFocusSync.this.mhandler.sendMessage(messageObtainMessage2);
            }
        }
    };

    public void GetstYageSetInfo() {
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        if (this.mAirSupplierID == 17) {
            if (!m_stSyncInfo.bIsInitiativeCheckIn) {
                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_2OTHERS);
            }
            m_stSyncInfo.bIsInitiativeCheckIn = false;
        } else {
            sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_2OTHERS);
        }
        this.mhandler.removeCallbacksAndMessages(null);
        stopConntectService();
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFocusSync.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentFocusSync.TAG, "Thread run");
                    FragmentFocusSync.this.startConnectService();
                    FragmentFocusSync.this.SendCmdLstToCanbus(new byte[]{-112, 2, 50, 0});
                    FragmentFocusSync.this.mhandler.sendEmptyMessageDelayed(CanUtils.WHAT_SEND_MODE, 50L);
                    FragmentFocusSync.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_focus_sync_main, (ViewGroup) null, false);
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
        View viewFindViewById;
        if (view == null) {
            return;
        }
        initIcon();
        if (this.mAirSupplierID == 17 && ((this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 163) && (viewFindViewById = view.findViewById(R.id.ImgImgSYNCMedia)) != null)) {
            viewFindViewById.setVisibility(8);
        }
        int[] iArr = {R.id.ImgImgSYNCBT, R.id.ImgImgSYNCMedia, R.id.ImgSYNCSetting, R.id.ImgInfo, R.id.ImgPre, R.id.ImgNext, R.id.ImgKeyPanelSwitch, R.id.FocusLeft, R.id.FocusRight, R.id.FocusUp, R.id.FocusDown, R.id.FocusSelect, R.id.KeyNum1, R.id.KeyNum2, R.id.KeyNum3, R.id.KeyNum4, R.id.KeyNum5, R.id.KeyNum6, R.id.KeyNum7, R.id.KeyNum8, R.id.KeyNum9, R.id.KeyNum0, R.id.KeyNumXing, R.id.KeyNumJing, R.id.ImgSYNCSoftKey0, R.id.ImgSYNCSoftKey1, R.id.ImgSYNCSoftKey2, R.id.ImgSYNCSoftKey3, R.id.ImgSYNCVR, R.id.KeyMenu, R.id.KeyDev, R.id.KeySuiji, R.id.KeyDial, R.id.KeyHungUp};
        for (int i = 0; i < 34; i++) {
            View viewFindViewById2 = view.findViewById(iArr[i]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
        if (this.mbShowCtrlPanel) {
            View viewFindViewById3 = view.findViewById(R.id.lytCtlPane);
            this.mlytCtlPane = viewFindViewById3;
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
            View viewFindViewById4 = view.findViewById(R.id.lytNumPane);
            this.mlytNumPane = viewFindViewById4;
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(8);
            }
        } else {
            View viewFindViewById5 = view.findViewById(R.id.lytCtlPane);
            this.mlytCtlPane = viewFindViewById5;
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(8);
            }
            View viewFindViewById6 = view.findViewById(R.id.lytNumPane);
            this.mlytNumPane = viewFindViewById6;
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(0);
            }
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.PhoneBatterypowerIcon0);
        this.mImgBattPic = imageView;
        if (imageView != null) {
            imageView.setBackground(null);
        }
        ImageView imageView2 = (ImageView) view.findViewById(R.id.BTSignalstrengthIcon0);
        this.mImgSignalPic = imageView2;
        if (imageView2 != null) {
            imageView2.setBackground(null);
        }
        ImageView imageView3 = (ImageView) view.findViewById(R.id.LstLeftIcon0);
        this.LstLeftIcon0 = imageView3;
        if (imageView3 != null) {
            imageView3.setBackground(null);
        }
        ImageView imageView4 = (ImageView) view.findViewById(R.id.LstLeftIcon1);
        this.LstLeftIcon1 = imageView4;
        if (imageView4 != null) {
            imageView4.setBackground(null);
        }
        ImageView imageView5 = (ImageView) view.findViewById(R.id.LstLeftIcon2);
        this.LstLeftIcon2 = imageView5;
        if (imageView5 != null) {
            imageView5.setBackground(null);
        }
        ImageView imageView6 = (ImageView) view.findViewById(R.id.LstLeftIcon3);
        this.LstLeftIcon3 = imageView6;
        if (imageView6 != null) {
            imageView6.setBackground(null);
        }
        ImageView imageView7 = (ImageView) view.findViewById(R.id.LstLeftIcon4);
        this.LstLeftIcon4 = imageView7;
        if (imageView7 != null) {
            imageView7.setBackground(null);
        }
        ImageView imageView8 = (ImageView) view.findViewById(R.id.LstRightIcon0);
        this.LstRightIcon0 = imageView8;
        if (imageView8 != null) {
            imageView8.setBackground(null);
        }
        ImageView imageView9 = (ImageView) view.findViewById(R.id.LstRightIcon1);
        this.LstRightIcon1 = imageView9;
        if (imageView9 != null) {
            imageView9.setBackground(null);
        }
        ImageView imageView10 = (ImageView) view.findViewById(R.id.LstRightIcon2);
        this.LstRightIcon2 = imageView10;
        if (imageView10 != null) {
            imageView10.setBackground(null);
        }
        ImageView imageView11 = (ImageView) view.findViewById(R.id.LstRightIcon3);
        this.LstRightIcon3 = imageView11;
        if (imageView11 != null) {
            imageView11.setBackground(null);
        }
        ImageView imageView12 = (ImageView) view.findViewById(R.id.LstRightIcon4);
        this.LstRightIcon4 = imageView12;
        if (imageView12 != null) {
            imageView12.setBackground(null);
        }
        ImageView imageView13 = (ImageView) view.findViewById(R.id.ImgSYNCSoftKeyIcon0);
        this.ImgSYNCSoftKeyIcon0 = imageView13;
        if (imageView13 != null) {
            imageView13.setBackground(null);
        }
        ImageView imageView14 = (ImageView) view.findViewById(R.id.ImgSYNCSoftKeyIcon1);
        this.ImgSYNCSoftKeyIcon1 = imageView14;
        if (imageView14 != null) {
            imageView14.setBackground(null);
        }
        ImageView imageView15 = (ImageView) view.findViewById(R.id.ImgSYNCSoftKeyIcon2);
        this.ImgSYNCSoftKeyIcon2 = imageView15;
        if (imageView15 != null) {
            imageView15.setBackground(null);
        }
        ImageView imageView16 = (ImageView) view.findViewById(R.id.ImgSYNCSoftKeyIcon3);
        this.ImgSYNCSoftKeyIcon3 = imageView16;
        if (imageView16 != null) {
            imageView16.setBackground(null);
        }
        TextView textView = (TextView) view.findViewById(R.id.LineInfor0);
        this.LineInfor0 = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.LineInfor1);
        this.LineInfor1 = textView2;
        if (textView2 != null) {
            textView2.setOnClickListener(this);
        }
        TextView textView3 = (TextView) view.findViewById(R.id.LineInfor2);
        this.LineInfor2 = textView3;
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        TextView textView4 = (TextView) view.findViewById(R.id.LineInfor3);
        this.LineInfor3 = textView4;
        if (textView4 != null) {
            textView4.setOnClickListener(this);
        }
        TextView textView5 = (TextView) view.findViewById(R.id.LineInfor4);
        this.LineInfor4 = textView5;
        if (textView5 != null) {
            textView5.setOnClickListener(this);
        }
        WgtLstSetSelLine(0);
    }

    private void WgtLstSetSelLine(int iHighLine) {
        TextView textView;
        Log.i(TAG, "iHighLine ===" + iHighLine);
        TextView textView2 = this.LineInfor0;
        if (textView2 != null) {
            textView2.setBackgroundColor(0);
        }
        TextView textView3 = this.LineInfor1;
        if (textView3 != null) {
            textView3.setBackgroundColor(0);
        }
        TextView textView4 = this.LineInfor2;
        if (textView4 != null) {
            textView4.setBackgroundColor(0);
        }
        TextView textView5 = this.LineInfor3;
        if (textView5 != null) {
            textView5.setBackgroundColor(0);
        }
        TextView textView6 = this.LineInfor4;
        if (textView6 != null) {
            textView6.setBackgroundColor(0);
        }
        if (iHighLine == 0) {
            TextView textView7 = this.LineInfor0;
            if (textView7 != null) {
                textView7.setBackgroundColor(-12303292);
                return;
            }
            return;
        }
        if (iHighLine == 1) {
            TextView textView8 = this.LineInfor1;
            if (textView8 != null) {
                textView8.setBackgroundColor(-12303292);
                return;
            }
            return;
        }
        if (iHighLine == 2) {
            TextView textView9 = this.LineInfor2;
            if (textView9 != null) {
                textView9.setBackgroundColor(-12303292);
                return;
            }
            return;
        }
        if (iHighLine != 3) {
            if (iHighLine == 4 && (textView = this.LineInfor4) != null) {
                textView.setBackgroundColor(-12303292);
                return;
            }
            return;
        }
        TextView textView10 = this.LineInfor3;
        if (textView10 != null) {
            textView10.setBackgroundColor(-12303292);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        switch (id) {
            case R.id.FocusDown /* -1609956276 */:
                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_DOWN);
                break;
            case R.id.FocusLeft /* -1609956275 */:
                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_LEFT);
                break;
            case R.id.FocusRight /* -1609956274 */:
                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_RIGHT);
                break;
            case R.id.FocusSelect /* -1609956273 */:
                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_OK);
                break;
            case R.id.FocusUp /* -1609956272 */:
                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_UP);
                break;
            default:
                switch (id) {
                    case R.id.ImgImgSYNCBT /* -1609956182 */:
                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_PHONE);
                        break;
                    case R.id.ImgImgSYNCMedia /* -1609956181 */:
                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_2MEDIA);
                        break;
                    case R.id.ImgInfo /* -1609956180 */:
                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_INFO);
                        break;
                    default:
                        switch (id) {
                            case R.id.ImgKeyPanelSwitch /* -1609956177 */:
                                boolean z = !this.mbShowCtrlPanel;
                                this.mbShowCtrlPanel = z;
                                View view = this.mView;
                                if (view != null) {
                                    if (z) {
                                        View viewFindViewById = view.findViewById(R.id.lytCtlPane);
                                        this.mlytCtlPane = viewFindViewById;
                                        if (viewFindViewById != null) {
                                            viewFindViewById.setVisibility(0);
                                        }
                                        View viewFindViewById2 = this.mView.findViewById(R.id.lytNumPane);
                                        this.mlytNumPane = viewFindViewById2;
                                        if (viewFindViewById2 != null) {
                                            viewFindViewById2.setVisibility(8);
                                        }
                                    } else {
                                        View viewFindViewById3 = view.findViewById(R.id.lytCtlPane);
                                        this.mlytCtlPane = viewFindViewById3;
                                        if (viewFindViewById3 != null) {
                                            viewFindViewById3.setVisibility(8);
                                        }
                                        View viewFindViewById4 = this.mView.findViewById(R.id.lytNumPane);
                                        this.mlytNumPane = viewFindViewById4;
                                        if (viewFindViewById4 != null) {
                                            viewFindViewById4.setVisibility(0);
                                        }
                                    }
                                }
                                break;
                            case R.id.ImgNext /* -1609956174 */:
                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NEXT);
                                break;
                            case R.id.ImgPre /* -1609956164 */:
                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_PREV);
                                break;
                            case R.id.ImgSYNCVR /* -1609956149 */:
                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_SPEECH);
                                break;
                            default:
                                switch (id) {
                                    case R.id.ImgSYNCSoftKey0 /* -1609956157 */:
                                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_S1);
                                        break;
                                    case R.id.ImgSYNCSoftKey1 /* -1609956156 */:
                                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_S2);
                                        break;
                                    case R.id.ImgSYNCSoftKey2 /* -1609956155 */:
                                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_S3);
                                        break;
                                    case R.id.ImgSYNCSoftKey3 /* -1609956154 */:
                                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_S4);
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.KeyDev /* -1609956092 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_AUX);
                                                break;
                                            case R.id.KeyDial /* -1609956091 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_SEND);
                                                break;
                                            case R.id.KeyHungUp /* -1609956090 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_END);
                                                break;
                                            case R.id.KeyMenu /* -1609956089 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_MENU);
                                                break;
                                            case R.id.KeyNum0 /* -1609956088 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NUM0);
                                                break;
                                            case R.id.KeyNum1 /* -1609956087 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NUM1);
                                                break;
                                            case R.id.KeyNum2 /* -1609956086 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NUM2);
                                                break;
                                            case R.id.KeyNum3 /* -1609956085 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NUM3);
                                                break;
                                            case R.id.KeyNum4 /* -1609956084 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NUM4);
                                                break;
                                            case R.id.KeyNum5 /* -1609956083 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NUM5);
                                                break;
                                            case R.id.KeyNum6 /* -1609956082 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NUM6);
                                                break;
                                            case R.id.KeyNum7 /* -1609956081 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NUM7);
                                                break;
                                            case R.id.KeyNum8 /* -1609956080 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NUM8);
                                                break;
                                            case R.id.KeyNum9 /* -1609956079 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NUM9);
                                                break;
                                            case R.id.KeyNumJing /* -1609956078 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_JING);
                                                break;
                                            case R.id.KeyNumXing /* -1609956077 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_XING);
                                                break;
                                            case R.id.KeySuiji /* -1609956076 */:
                                                sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_SHUFF);
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.LineInfor0 /* -1609956042 */:
                                                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_LINE0);
                                                        break;
                                                    case R.id.LineInfor1 /* -1609956041 */:
                                                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_LINE1);
                                                        break;
                                                    case R.id.LineInfor2 /* -1609956040 */:
                                                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_LINE2);
                                                        break;
                                                    case R.id.LineInfor3 /* -1609956039 */:
                                                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_LINE3);
                                                        break;
                                                    case R.id.LineInfor4 /* -1609956038 */:
                                                        sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_LINE4);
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

    private void setConsolItemInfor(int itemIdx, byte cmd, String str) {
        int[] iArr = {R.id.tvItemName0, R.id.tvItemName1, R.id.tvItemName2, R.id.tvItemName3, R.id.tvItemName4, R.id.tvItemName5};
        View view = this.mView;
        if (view == null || itemIdx < 0 || itemIdx >= 6) {
            return;
        }
        ((TextView) view.findViewById(iArr[itemIdx])).setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectService() {
        try {
            try {
                if (this.mApp == null || this.mApp.getEvtService() == null) {
                    return;
                }
                this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), this.mModeCallback);
                this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
                return;
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            }
        } catch (Exception e2) {
            Log.e(TAG, "onBindService error " + e2.toString());
        }
        Log.e(TAG, "onBindService error " + e2.toString());
    }

    private void stopConntectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue());
        } catch (Exception e) {
            Log.e(TAG, "unbindService error " + e.toString());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        if (event.message.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT") && event.bydata != null && event.bydata[0] == -103) {
            getActivity().finish();
        } else {
            this.mhandler.sendEmptyMessageDelayed(4096, 0L);
        }
    }

    public void OnKeyEvent(byte key) {
        if (key == 1) {
            getActivity().finish();
        } else if (key == 2) {
            sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_NEXT);
        } else {
            if (key != 3) {
                return;
            }
            sendConsoleCmd((byte) this.eControlCmdID_SYNC, (byte) this.SS_FocusKey_PREV);
        }
    }

    public void sendConsoleCmd(byte cmd, byte val) {
        SendCmdLstToCanbus(new byte[]{-58, 2, cmd, val});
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
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void GetstSyncInfo() {
        if (this.mAirSupplierID == 12 && (this.mCarType == 90 || this.mCarType == 91 || this.mCarType == 184 || this.mCarType == 185 || this.mCarType == 238 || this.mCarType == 237)) {
            m_stSyncInfo = FordXPCan.GetstSyncInfo();
            return;
        }
        if (this.mAirSupplierID == 17 && (this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 163)) {
            m_stSyncInfo = LZYemaCan.GetstSyncInfo();
        } else {
            m_stSyncInfo = FocusCan.GetstSyncInfo();
        }
    }

    public void GetstSyncV3MenuInfo() {
        if (this.mAirSupplierID == 12 && (this.mCarType == 90 || this.mCarType == 91 || this.mCarType == 184 || this.mCarType == 185 || this.mCarType == 238 || this.mCarType == 237)) {
            m_stSyncV3MenuInfo = FordXPCan.GetstSyncV3MenuInfo();
            return;
        }
        if (this.mAirSupplierID == 17 && (this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 163)) {
            m_stSyncV3MenuInfo = LZYemaCan.GetstSyncV3MenuInfo();
        } else {
            m_stSyncV3MenuInfo = FocusCan.GetstSyncV3MenuInfo();
        }
    }

    public void GetstSyncV3MenuItemInfo() {
        if (this.mAirSupplierID == 12 && (this.mCarType == 90 || this.mCarType == 91 || this.mCarType == 184 || this.mCarType == 185 || this.mCarType == 238 || this.mCarType == 237)) {
            m_stSyncV3MenuItemInfo = FordXPCan.GetstSyncV3MenuItemInfo();
            return;
        }
        if (this.mAirSupplierID == 17 && (this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 163)) {
            m_stSyncV3MenuItemInfo = LZYemaCan.GetstSyncV3MenuItemInfo();
        } else {
            m_stSyncV3MenuItemInfo = FocusCan.GetstSyncV3MenuItemInfo();
        }
    }

    public void GetstSyncV3MediaPlayTimeInfo() {
        if (this.mAirSupplierID == 12 && (this.mCarType == 90 || this.mCarType == 91 || this.mCarType == 184 || this.mCarType == 185 || this.mCarType == 238 || this.mCarType == 237)) {
            m_stSyncV3MediaPlayTimeInfo = FordXPCan.GetstSyncV3MediaPlayTimeInfo();
            return;
        }
        if (this.mAirSupplierID == 17 && (this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 163)) {
            m_stSyncV3MediaPlayTimeInfo = LZYemaCan.GetstSyncV3MediaPlayTimeInfo();
        } else {
            m_stSyncV3MediaPlayTimeInfo = FocusCan.GetstSyncV3MediaPlayTimeInfo();
        }
    }

    public void GetstSyncV3PhoneCallInfo() {
        if (this.mAirSupplierID == 12 && (this.mCarType == 90 || this.mCarType == 91 || this.mCarType == 184 || this.mCarType == 185 || this.mCarType == 238 || this.mCarType == 237)) {
            m_stSyncV3PhoneCallInfo = FordXPCan.GetstSyncV3PhoneCallInfo();
            return;
        }
        if (this.mAirSupplierID == 17 && (this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 163)) {
            m_stSyncV3PhoneCallInfo = LZYemaCan.GetstSyncV3PhoneCallInfo();
        } else {
            m_stSyncV3PhoneCallInfo = FocusCan.GetstSyncV3PhoneCallInfo();
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        if ((this.mView == null && getActivity() == null) || (textView = (TextView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void OnRefreshSyncInofo() {
        int i;
        if (this.mImgBattPic != null) {
            if (m_stSyncInfo.byPhoneBatteryLevel >= 0 && m_stSyncInfo.byPhoneBatteryLevel <= 4) {
                this.mImgBattPic.setBackgroundResource(this.BattPic[m_stSyncInfo.byPhoneBatteryLevel]);
            } else {
                this.mImgBattPic.setBackground(null);
            }
        }
        if (this.mImgSignalPic != null) {
            if (m_stSyncInfo.byPhoneSignalLevel >= 0 && m_stSyncInfo.byPhoneSignalLevel <= 4) {
                this.mImgSignalPic.setBackgroundResource(this.SignalPic[m_stSyncInfo.byPhoneSignalLevel]);
            } else {
                this.mImgSignalPic.setBackground(null);
            }
        }
        String str = m_stSyncV3MenuInfo.byCurrBigIconIdxofMenu == this.SYNC_MENU_ICON_NONE ? StrCurMenu[0] : "OFF";
        if (m_stSyncV3MenuInfo.byCurrBigIconIdxofMenu == this.SYNC_MENU_ICON_PHONE) {
            str = StrCurMenu[1];
        }
        if (m_stSyncV3MenuInfo.byCurrBigIconIdxofMenu == this.SYNC_MENU_ICON_LINE_IN) {
            str = StrCurMenu[2];
        }
        if (m_stSyncV3MenuInfo.byCurrBigIconIdxofMenu == this.SYNC_MENU_ICON_A2DP) {
            str = StrCurMenu[3];
        }
        if (m_stSyncV3MenuInfo.byCurrBigIconIdxofMenu == this.SYNC_MENU_ICON_USB) {
            str = StrCurMenu[4];
        }
        if (m_stSyncV3MenuInfo.byCurrBigIconIdxofMenu == this.SYNC_MENU_ICON_IPOD) {
            str = StrCurMenu[5];
        }
        WgtSetText(R.id.ImgCarDeviceTitle, str);
        if (m_stSyncV3MenuInfo.byCurrDialogType != 0) {
            if (m_stSyncV3MenuItemInfo.byCurrLineATT3[0] == 0) {
                WgtSetText(R.id.ImgSYNCSoftKey0, "");
            } else if (m_stSyncV3MenuItemInfo.byCurrLineATT3[0] == 10) {
                WgtSetText(R.id.ImgSYNCSoftKey0, m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[0]);
            }
            if (m_stSyncV3MenuItemInfo.byCurrLineATT3[1] == 0) {
                WgtSetText(R.id.ImgSYNCSoftKey1, "");
            } else if (m_stSyncV3MenuItemInfo.byCurrLineATT3[1] == 10) {
                WgtSetText(R.id.ImgSYNCSoftKey1, m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[1]);
            }
            if (m_stSyncV3MenuItemInfo.byCurrLineATT3[2] == 0) {
                WgtSetText(R.id.ImgSYNCSoftKey2, "");
            } else if (m_stSyncV3MenuItemInfo.byCurrLineATT3[2] == 10) {
                WgtSetText(R.id.ImgSYNCSoftKey2, m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[2]);
            }
            if (m_stSyncV3MenuItemInfo.byCurrLineATT3[3] == 0) {
                WgtSetText(R.id.ImgSYNCSoftKey3, "");
            } else if (m_stSyncV3MenuItemInfo.byCurrLineATT3[3] == 10) {
                WgtSetText(R.id.ImgSYNCSoftKey3, m_stSyncV3MenuItemInfo.wcDialogSoftKeyInfo[3]);
            }
            String str2 = m_stSyncV3MenuItemInfo.wcDialogInfo[0];
            Log.i(TAG, "***m_stSyncV3MenuItemInfo.wcDialogInfo[0]***" + m_stSyncV3MenuItemInfo.wcDialogInfo[0]);
            WgtSetText(R.id.LineInfor0, str2);
            WgtSetText(R.id.LineInfor1, m_stSyncV3MenuItemInfo.wcDialogInfo[1]);
            WgtSetText(R.id.LineInfor2, m_stSyncV3MenuItemInfo.wcDialogInfo[2]);
            WgtSetText(R.id.LineInfor3, m_stSyncV3MenuItemInfo.wcDialogInfo[3]);
            WgtSetText(R.id.LineInfor4, m_stSyncV3MenuItemInfo.wcDialogInfo[4]);
        } else {
            if (m_stSyncV3MenuItemInfo.byCurrLineATT2[0] == 0) {
                WgtSetText(R.id.ImgSYNCSoftKey0, "");
            } else if (m_stSyncV3MenuItemInfo.byCurrLineATT2[0] == 10) {
                WgtSetText(R.id.ImgSYNCSoftKey0, m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[0]);
            }
            if (m_stSyncV3MenuItemInfo.byCurrLineATT2[1] == 0) {
                WgtSetText(R.id.ImgSYNCSoftKey1, "");
            } else if (m_stSyncV3MenuItemInfo.byCurrLineATT2[1] == 10) {
                WgtSetText(R.id.ImgSYNCSoftKey1, m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[1]);
            }
            if (m_stSyncV3MenuItemInfo.byCurrLineATT2[2] == 0) {
                WgtSetText(R.id.ImgSYNCSoftKey2, "");
            } else if (m_stSyncV3MenuItemInfo.byCurrLineATT2[2] == 10) {
                WgtSetText(R.id.ImgSYNCSoftKey2, m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[2]);
            }
            if (m_stSyncV3MenuItemInfo.byCurrLineATT2[3] == 0) {
                WgtSetText(R.id.ImgSYNCSoftKey3, "");
            } else if (m_stSyncV3MenuItemInfo.byCurrLineATT2[3] == 10) {
                WgtSetText(R.id.ImgSYNCSoftKey3, m_stSyncV3MenuItemInfo.wcMenuSoftKeyInfo[3]);
            }
            WgtSetText(R.id.LineInfor0, m_stSyncV3MenuItemInfo.wcMenuInfo[0]);
            WgtSetText(R.id.LineInfor1, m_stSyncV3MenuItemInfo.wcMenuInfo[1]);
            WgtSetText(R.id.LineInfor2, m_stSyncV3MenuItemInfo.wcMenuInfo[2]);
            WgtSetText(R.id.LineInfor3, m_stSyncV3MenuItemInfo.wcMenuInfo[3]);
            WgtSetText(R.id.LineInfor4, m_stSyncV3MenuItemInfo.wcMenuInfo[4]);
        }
        if (m_stSyncV3MenuInfo.byCurrDialogType == 0) {
            int i2 = m_stSyncV3MenuItemInfo.m_byLeftIconType0[0] & 255;
            ImageView imageView = this.LstLeftIcon0;
            if (imageView != null) {
                imageView.setBackgroundResource(this.IconLst[i2]);
            }
            int i3 = m_stSyncV3MenuItemInfo.m_byLeftIconType0[1] & 255;
            ImageView imageView2 = this.LstLeftIcon1;
            if (imageView2 != null) {
                imageView2.setBackgroundResource(this.IconLst[i3]);
            }
            int i4 = m_stSyncV3MenuItemInfo.m_byLeftIconType0[2] & 255;
            ImageView imageView3 = this.LstLeftIcon2;
            if (imageView3 != null) {
                imageView3.setBackgroundResource(this.IconLst[i4]);
            }
            int i5 = m_stSyncV3MenuItemInfo.m_byLeftIconType0[3] & 255;
            ImageView imageView4 = this.LstLeftIcon3;
            if (imageView4 != null) {
                imageView4.setBackgroundResource(this.IconLst[i5]);
            }
            int i6 = m_stSyncV3MenuItemInfo.m_byLeftIconType0[4] & 255;
            ImageView imageView5 = this.LstLeftIcon4;
            if (imageView5 != null) {
                imageView5.setBackgroundResource(this.IconLst[i6]);
            }
        } else {
            int i7 = m_stSyncV3MenuItemInfo.m_byLeftIconType1[0] & 255;
            ImageView imageView6 = this.LstLeftIcon0;
            if (imageView6 != null) {
                imageView6.setBackgroundResource(this.IconLst[i7]);
            }
            int i8 = m_stSyncV3MenuItemInfo.m_byLeftIconType1[1] & 255;
            ImageView imageView7 = this.LstLeftIcon1;
            if (imageView7 != null) {
                imageView7.setBackgroundResource(this.IconLst[i8]);
            }
            int i9 = m_stSyncV3MenuItemInfo.m_byLeftIconType1[2] & 255;
            ImageView imageView8 = this.LstLeftIcon2;
            if (imageView8 != null) {
                imageView8.setBackgroundResource(this.IconLst[i9]);
            }
            int i10 = m_stSyncV3MenuItemInfo.m_byLeftIconType1[3] & 255;
            ImageView imageView9 = this.LstLeftIcon3;
            if (imageView9 != null) {
                imageView9.setBackgroundResource(this.IconLst[i10]);
            }
            int i11 = m_stSyncV3MenuItemInfo.m_byLeftIconType1[4] & 255;
            ImageView imageView10 = this.LstLeftIcon4;
            if (imageView10 != null) {
                imageView10.setBackgroundResource(this.IconLst[i11]);
            }
        }
        if (m_stSyncV3MenuInfo.byCurrDialogType == 0) {
            int i12 = m_stSyncV3MenuItemInfo.m_byRightIconType0[0] & 255;
            ImageView imageView11 = this.LstRightIcon0;
            if (imageView11 != null) {
                imageView11.setBackgroundResource(this.IconLst[i12]);
            }
            int i13 = m_stSyncV3MenuItemInfo.m_byRightIconType0[1] & 255;
            ImageView imageView12 = this.LstRightIcon1;
            if (imageView12 != null) {
                imageView12.setBackgroundResource(this.IconLst[i13]);
            }
            int i14 = m_stSyncV3MenuItemInfo.m_byRightIconType0[2] & 255;
            ImageView imageView13 = this.LstRightIcon2;
            if (imageView13 != null) {
                imageView13.setBackgroundResource(this.IconLst[i14]);
            }
            int i15 = m_stSyncV3MenuItemInfo.m_byRightIconType0[3] & 255;
            ImageView imageView14 = this.LstRightIcon3;
            if (imageView14 != null) {
                imageView14.setBackgroundResource(this.IconLst[i15]);
            }
            int i16 = m_stSyncV3MenuItemInfo.m_byRightIconType0[4] & 255;
            ImageView imageView15 = this.LstRightIcon4;
            if (imageView15 != null) {
                imageView15.setBackgroundResource(this.IconLst[i16]);
            }
        } else {
            int i17 = m_stSyncV3MenuItemInfo.m_byRightIconType1[0] & 255;
            ImageView imageView16 = this.LstRightIcon0;
            if (imageView16 != null) {
                imageView16.setBackgroundResource(this.IconLst[i17]);
            }
            int i18 = m_stSyncV3MenuItemInfo.m_byRightIconType1[1] & 255;
            ImageView imageView17 = this.LstRightIcon1;
            if (imageView17 != null) {
                imageView17.setBackgroundResource(this.IconLst[i18]);
            }
            int i19 = m_stSyncV3MenuItemInfo.m_byRightIconType1[2] & 255;
            ImageView imageView18 = this.LstRightIcon2;
            if (imageView18 != null) {
                imageView18.setBackgroundResource(this.IconLst[i19]);
            }
            int i20 = m_stSyncV3MenuItemInfo.m_byRightIconType1[3] & 255;
            ImageView imageView19 = this.LstRightIcon3;
            if (imageView19 != null) {
                imageView19.setBackgroundResource(this.IconLst[i20]);
            }
            int i21 = m_stSyncV3MenuItemInfo.m_byRightIconType1[4] & 255;
            ImageView imageView20 = this.LstRightIcon4;
            if (imageView20 != null) {
                imageView20.setBackgroundResource(this.IconLst[i21]);
            }
        }
        if (m_stSyncV3MenuInfo.byCurrDialogType == 0) {
            int i22 = m_stSyncV3MenuItemInfo.m_byLeftIconType2[0] & 255;
            ImageView imageView21 = this.ImgSYNCSoftKeyIcon0;
            if (imageView21 != null) {
                imageView21.setBackgroundResource(this.IconLst[i22]);
            }
            int i23 = m_stSyncV3MenuItemInfo.m_byLeftIconType2[1] & 255;
            ImageView imageView22 = this.ImgSYNCSoftKeyIcon1;
            if (imageView22 != null) {
                imageView22.setBackgroundResource(this.IconLst[i23]);
            }
            int i24 = m_stSyncV3MenuItemInfo.m_byLeftIconType2[2] & 255;
            ImageView imageView23 = this.ImgSYNCSoftKeyIcon2;
            if (imageView23 != null) {
                imageView23.setBackgroundResource(this.IconLst[i24]);
            }
            int i25 = m_stSyncV3MenuItemInfo.m_byLeftIconType2[3] & 255;
            ImageView imageView24 = this.ImgSYNCSoftKeyIcon3;
            if (imageView24 != null) {
                imageView24.setBackgroundResource(this.IconLst[i25]);
            }
        } else {
            int i26 = m_stSyncV3MenuItemInfo.m_byLeftIconType3[0] & 255;
            ImageView imageView25 = this.ImgSYNCSoftKeyIcon0;
            if (imageView25 != null) {
                imageView25.setBackgroundResource(this.IconLst[i26]);
            }
            int i27 = m_stSyncV3MenuItemInfo.m_byLeftIconType3[1] & 255;
            ImageView imageView26 = this.ImgSYNCSoftKeyIcon1;
            if (imageView26 != null) {
                imageView26.setBackgroundResource(this.IconLst[i27]);
            }
            int i28 = m_stSyncV3MenuItemInfo.m_byLeftIconType3[2] & 255;
            ImageView imageView27 = this.ImgSYNCSoftKeyIcon2;
            if (imageView27 != null) {
                imageView27.setBackgroundResource(this.IconLst[i28]);
            }
            int i29 = m_stSyncV3MenuItemInfo.m_byLeftIconType3[3] & 255;
            ImageView imageView28 = this.ImgSYNCSoftKeyIcon3;
            if (imageView28 != null) {
                imageView28.setBackgroundResource(this.IconLst[i29]);
            }
        }
        if (m_stSyncV3MenuInfo.byCurrDialogType != 0) {
            if (m_stSyncV3MenuInfo.byCurrItemIdxofDialog != 0) {
                i = 5;
                if (m_stSyncV3MenuInfo.byCurrItemIdxofDialog <= 5) {
                    WgtLstSetSelLine(m_stSyncV3MenuInfo.byCurrItemIdxofDialog - 1);
                }
            } else {
                i = 5;
            }
            WgtLstSetSelLine(i);
        } else if (m_stSyncV3MenuInfo.byCurrItemIdxofMenu == 0 || m_stSyncV3MenuInfo.byCurrItemIdxofMenu > 5) {
            WgtLstSetSelLine(5);
        } else {
            WgtLstSetSelLine(m_stSyncV3MenuInfo.byCurrItemIdxofMenu - 1);
        }
        WgtSetText(R.id.ImgPlayOrCallAtiveTime, m_stSyncInfo.bInCallTime ? String.format("%02d:%02d", Integer.valueOf(m_stSyncV3PhoneCallInfo.byMin), Integer.valueOf(m_stSyncV3PhoneCallInfo.bySec)) : String.format("%02d:%02d:%02d", Integer.valueOf(m_stSyncV3MediaPlayTimeInfo.byCurrHour), Integer.valueOf(m_stSyncV3MediaPlayTimeInfo.byMin), Integer.valueOf(m_stSyncV3MediaPlayTimeInfo.bySec)));
        if (m_stSyncInfo.bDeviceInPlaying) {
            return;
        }
        WgtSetText(R.id.ImgPlayOrCallAtiveTime, "");
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        String str = TAG;
        Log.d(str, "onConfigurationChanged" + newConfig);
        Log.d(str, "onConfigurationChanged(). uiMode = " + newConfig.uiMode);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
        }
    }

    public void initIcon() {
        boolean z = (getContext().getResources().getConfiguration().uiMode & 48) == 32;
        this.mNightMode = z;
        if (z) {
            this.IconLst = new int[]{R.drawable.siyi_fordicon0, R.drawable.siyi_fordicon1, R.drawable.siyi_fordicon2, R.drawable.siyi_fordicon3, R.drawable.siyi_fordicon4, R.drawable.siyi_fordicon5, R.drawable.siyi_fordicon6, R.drawable.siyi_fordicon7, R.drawable.siyi_fordicon8, R.drawable.siyi_fordicon9, R.drawable.siyi_fordicon10, R.drawable.siyi_fordicon11, R.drawable.siyi_fordicon12, R.drawable.siyi_fordicon13, R.drawable.siyi_fordicon14, R.drawable.siyi_fordicon15, R.drawable.siyi_fordicon16, R.drawable.siyi_fordicon17, R.drawable.siyi_fordicon18, R.drawable.siyi_fordicon19, R.drawable.siyi_fordicon20, R.drawable.siyi_fordicon21, R.drawable.siyi_fordicon22, R.drawable.siyi_fordicon23, R.drawable.siyi_fordicon24, R.drawable.siyi_fordicon25, R.drawable.siyi_fordicon26, R.drawable.siyi_fordicon27, R.drawable.siyi_fordicon28, R.drawable.siyi_fordicon29, R.drawable.siyi_fordicon30, R.drawable.siyi_fordicon31, R.drawable.siyi_fordicon32, R.drawable.siyi_fordicon33, R.drawable.siyi_fordicon34, R.drawable.siyi_fordicon35, R.drawable.siyi_fordicon36, R.drawable.siyi_fordicon37, R.drawable.siyi_fordicon38, R.drawable.siyi_fordicon39, R.drawable.siyi_fordicon40, R.drawable.siyi_fordicon41, R.drawable.siyi_fordicon42, R.drawable.siyi_fordicon43, R.drawable.siyi_fordicon44, R.drawable.siyi_fordicon45, R.drawable.siyi_fordicon46, R.drawable.siyi_fordicon47, R.drawable.siyi_fordicon48, R.drawable.siyi_fordicon49, R.drawable.siyi_fordicon50, R.drawable.siyi_fordicon51, R.drawable.siyi_fordicon52, R.drawable.siyi_fordicon53, R.drawable.siyi_fordicon54, R.drawable.siyi_fordicon55, R.drawable.siyi_fordicon56, R.drawable.siyi_fordicon57, R.drawable.siyi_fordicon58, R.drawable.siyi_fordicon59, R.drawable.siyi_fordicon60, R.drawable.siyi_fordicon61, R.drawable.siyi_fordicon62, R.drawable.siyi_fordicon63, R.drawable.siyi_fordicon64, R.drawable.siyi_fordicon65, R.drawable.siyi_fordicon66, R.drawable.siyi_fordicon67, R.drawable.siyi_fordicon68, R.drawable.siyi_fordicon69, R.drawable.siyi_fordicon70, R.drawable.siyi_fordicon71, R.drawable.siyi_fordicon72, R.drawable.siyi_fordicon73, R.drawable.siyi_fordicon74, R.drawable.siyi_fordicon75, R.drawable.siyi_fordicon76, R.drawable.siyi_fordicon77, R.drawable.siyi_fordicon78, R.drawable.siyi_fordicon79, R.drawable.siyi_fordicon80, R.drawable.siyi_fordicon81, R.drawable.siyi_fordicon82, R.drawable.siyi_fordicon83, R.drawable.siyi_fordicon84, R.drawable.siyi_fordicon85, R.drawable.siyi_fordicon86, R.drawable.siyi_fordicon87, R.drawable.siyi_fordicon88, R.drawable.siyi_fordicon89, R.drawable.siyi_fordicon90, R.drawable.siyi_fordicon91, R.drawable.siyi_fordicon92, R.drawable.siyi_fordicon93, R.drawable.siyi_fordicon94, R.drawable.siyi_fordicon95, R.drawable.siyi_fordicon96, R.drawable.siyi_fordicon97, R.drawable.siyi_fordicon98, R.drawable.siyi_fordicon99, R.drawable.siyi_fordicon100, R.drawable.siyi_fordicon101, R.drawable.siyi_fordicon102, R.drawable.siyi_fordicon103, R.drawable.siyi_fordicon104, R.drawable.siyi_fordicon105, R.drawable.siyi_fordicon106, R.drawable.siyi_fordicon107, R.drawable.siyi_fordicon108, R.drawable.siyi_fordicon109, R.drawable.siyi_fordicon110, R.drawable.siyi_fordicon111, R.drawable.siyi_fordicon112, R.drawable.siyi_fordicon113, R.drawable.siyi_fordicon114, R.drawable.siyi_fordicon115, R.drawable.siyi_fordicon116, R.drawable.siyi_fordicon117, R.drawable.siyi_fordicon118, R.drawable.siyi_fordicon119, R.drawable.siyi_fordicon120, R.drawable.siyi_fordicon121, R.drawable.siyi_fordicon122, R.drawable.siyi_fordicon123, R.drawable.siyi_fordicon124, R.drawable.siyi_fordicon125, R.drawable.siyi_fordicon126, R.drawable.siyi_fordicon127, R.drawable.siyi_fordicon128, R.drawable.siyi_fordicon129, R.drawable.siyi_fordicon130, R.drawable.siyi_fordicon131, R.drawable.siyi_fordicon132, R.drawable.siyi_fordicon133, R.drawable.siyi_fordicon134, R.drawable.siyi_fordicon135, R.drawable.siyi_fordicon136, R.drawable.siyi_fordicon137, R.drawable.siyi_fordicon138, R.drawable.siyi_fordicon139, R.drawable.siyi_fordicon140, R.drawable.siyi_fordicon141, R.drawable.siyi_fordicon142, R.drawable.siyi_fordicon143, R.drawable.siyi_fordicon144, R.drawable.siyi_fordicon145, R.drawable.siyi_fordicon146, R.drawable.siyi_fordicon147, R.drawable.siyi_fordicon148, R.drawable.siyi_fordicon149, R.drawable.siyi_fordicon150, R.drawable.siyi_fordicon151, R.drawable.siyi_fordicon152, R.drawable.siyi_fordicon153, R.drawable.siyi_fordicon154, R.drawable.siyi_fordicon155, R.drawable.siyi_fordicon156, R.drawable.siyi_fordicon157, R.drawable.siyi_fordicon158, R.drawable.siyi_fordicon159, R.drawable.siyi_fordicon160, R.drawable.siyi_fordicon161, R.drawable.siyi_fordicon162, R.drawable.siyi_fordicon163, R.drawable.siyi_fordicon164, R.drawable.siyi_fordicon165, R.drawable.siyi_fordicon166, R.drawable.siyi_fordicon167, R.drawable.siyi_fordicon168, R.drawable.siyi_fordicon169, R.drawable.siyi_fordicon170, R.drawable.siyi_fordicon171, R.drawable.siyi_fordicon172, R.drawable.siyi_fordicon173, R.drawable.siyi_fordicon174, R.drawable.siyi_fordicon175, R.drawable.siyi_fordicon176, R.drawable.siyi_fordicon177, R.drawable.siyi_fordicon178, R.drawable.siyi_fordicon179, R.drawable.siyi_fordicon180, R.drawable.siyi_fordicon181, R.drawable.siyi_fordicon182, R.drawable.siyi_fordicon183, R.drawable.siyi_fordicon184, R.drawable.siyi_fordicon185, R.drawable.siyi_fordicon186, R.drawable.siyi_fordicon187, R.drawable.siyi_fordicon188, R.drawable.siyi_fordicon189, R.drawable.siyi_fordicon190, R.drawable.siyi_fordicon191, R.drawable.siyi_fordicon192, R.drawable.siyi_fordicon193, R.drawable.siyi_fordicon194, R.drawable.siyi_fordicon195, R.drawable.siyi_fordicon196, R.drawable.siyi_fordicon197, R.drawable.siyi_fordicon198, R.drawable.siyi_fordicon199, R.drawable.siyi_fordicon200, R.drawable.siyi_fordicon201, R.drawable.siyi_fordicon202, R.drawable.siyi_fordicon203, R.drawable.siyi_fordicon204, R.drawable.siyi_fordicon205, R.drawable.siyi_fordicon206, R.drawable.siyi_fordicon207, R.drawable.siyi_fordicon208, R.drawable.siyi_fordicon209, R.drawable.siyi_fordicon210, R.drawable.siyi_fordicon211, R.drawable.siyi_fordicon212, R.drawable.siyi_fordicon213, R.drawable.siyi_fordicon214, R.drawable.siyi_fordicon215, R.drawable.siyi_fordicon216, R.drawable.siyi_fordicon217, R.drawable.siyi_fordicon218, R.drawable.siyi_fordicon219, R.drawable.siyi_fordicon220, R.drawable.siyi_fordicon221, R.drawable.siyi_fordicon222, R.drawable.siyi_fordicon223, R.drawable.siyi_fordicon224, R.drawable.siyi_fordicon225, R.drawable.siyi_fordicon226, R.drawable.siyi_fordicon227, R.drawable.siyi_fordicon228, R.drawable.siyi_fordicon229, R.drawable.siyi_fordicon230, R.drawable.siyi_fordicon231, R.drawable.siyi_fordicon232, R.drawable.siyi_fordicon233, R.drawable.siyi_fordicon234, R.drawable.siyi_fordicon235, R.drawable.siyi_fordicon236, R.drawable.siyi_fordicon237, R.drawable.siyi_fordicon238, R.drawable.siyi_fordicon239, R.drawable.siyi_fordicon240, R.drawable.siyi_fordicon241, R.drawable.siyi_fordicon242, R.drawable.siyi_fordicon243, R.drawable.siyi_fordicon244, R.drawable.siyi_fordicon245, R.drawable.siyi_fordicon246, R.drawable.siyi_fordicon247, R.drawable.siyi_fordicon248, R.drawable.siyi_fordicon249, R.drawable.siyi_fordicon250, R.drawable.siyi_fordicon251, R.drawable.siyi_fordicon252, R.drawable.siyi_fordicon253, R.drawable.siyi_fordicon254, R.drawable.siyi_fordicon255};
            this.SignalPic = new int[]{R.drawable.siyi_fordicon103, R.drawable.siyi_fordicon104, R.drawable.siyi_fordicon105, R.drawable.siyi_fordicon106, R.drawable.siyi_fordicon107};
            this.BattPic = new int[]{R.drawable.siyi_fordicon97, R.drawable.siyi_fordicon98, R.drawable.siyi_fordicon99, R.drawable.siyi_fordicon100, R.drawable.siyi_fordicon101};
        } else {
            this.IconLst = new int[]{R.drawable.fordicon0, R.drawable.fordicon1, R.drawable.fordicon2, R.drawable.fordicon3, R.drawable.fordicon4, R.drawable.fordicon5, R.drawable.fordicon6, R.drawable.fordicon7, R.drawable.fordicon8, R.drawable.fordicon9, R.drawable.fordicon10, R.drawable.fordicon11, R.drawable.fordicon12, R.drawable.fordicon13, R.drawable.fordicon14, R.drawable.fordicon15, R.drawable.fordicon16, R.drawable.fordicon17, R.drawable.fordicon18, R.drawable.fordicon19, R.drawable.fordicon20, R.drawable.fordicon21, R.drawable.fordicon22, R.drawable.fordicon23, R.drawable.fordicon24, R.drawable.fordicon25, R.drawable.fordicon26, R.drawable.fordicon27, R.drawable.fordicon28, R.drawable.fordicon29, R.drawable.fordicon30, R.drawable.fordicon31, R.drawable.fordicon32, R.drawable.fordicon33, R.drawable.fordicon34, R.drawable.fordicon35, R.drawable.fordicon36, R.drawable.fordicon37, R.drawable.fordicon38, R.drawable.fordicon39, R.drawable.fordicon40, R.drawable.fordicon41, R.drawable.fordicon42, R.drawable.fordicon43, R.drawable.fordicon44, R.drawable.fordicon45, R.drawable.fordicon46, R.drawable.fordicon47, R.drawable.fordicon48, R.drawable.fordicon49, R.drawable.fordicon50, R.drawable.fordicon51, R.drawable.fordicon52, R.drawable.fordicon53, R.drawable.fordicon54, R.drawable.fordicon55, R.drawable.fordicon56, R.drawable.fordicon57, R.drawable.fordicon58, R.drawable.fordicon59, R.drawable.fordicon60, R.drawable.fordicon61, R.drawable.fordicon62, R.drawable.fordicon63, R.drawable.fordicon64, R.drawable.fordicon65, R.drawable.fordicon66, R.drawable.fordicon67, R.drawable.fordicon68, R.drawable.fordicon69, R.drawable.fordicon70, R.drawable.fordicon71, R.drawable.fordicon72, R.drawable.fordicon73, R.drawable.fordicon74, R.drawable.fordicon75, R.drawable.fordicon76, R.drawable.fordicon77, R.drawable.fordicon78, R.drawable.fordicon79, R.drawable.fordicon80, R.drawable.fordicon81, R.drawable.fordicon82, R.drawable.fordicon83, R.drawable.fordicon84, R.drawable.fordicon85, R.drawable.fordicon86, R.drawable.fordicon87, R.drawable.fordicon88, R.drawable.fordicon89, R.drawable.fordicon90, R.drawable.fordicon91, R.drawable.fordicon92, R.drawable.fordicon93, R.drawable.fordicon94, R.drawable.fordicon95, R.drawable.fordicon96, R.drawable.fordicon97, R.drawable.fordicon98, R.drawable.fordicon99, R.drawable.fordicon100, R.drawable.fordicon101, R.drawable.fordicon102, R.drawable.fordicon103, R.drawable.fordicon104, R.drawable.fordicon105, R.drawable.fordicon106, R.drawable.fordicon107, R.drawable.fordicon108, R.drawable.fordicon109, R.drawable.fordicon110, R.drawable.fordicon111, R.drawable.fordicon112, R.drawable.fordicon113, R.drawable.fordicon114, R.drawable.fordicon115, R.drawable.fordicon116, R.drawable.fordicon117, R.drawable.fordicon118, R.drawable.fordicon119, R.drawable.fordicon120, R.drawable.fordicon121, R.drawable.fordicon122, R.drawable.fordicon123, R.drawable.fordicon124, R.drawable.fordicon125, R.drawable.fordicon126, R.drawable.fordicon127, R.drawable.fordicon128, R.drawable.fordicon129, R.drawable.fordicon130, R.drawable.fordicon131, R.drawable.fordicon132, R.drawable.fordicon133, R.drawable.fordicon134, R.drawable.fordicon135, R.drawable.fordicon136, R.drawable.fordicon137, R.drawable.fordicon138, R.drawable.fordicon139, R.drawable.fordicon140, R.drawable.fordicon141, R.drawable.fordicon142, R.drawable.fordicon143, R.drawable.fordicon144, R.drawable.fordicon145, R.drawable.fordicon146, R.drawable.fordicon147, R.drawable.fordicon148, R.drawable.fordicon149, R.drawable.fordicon150, R.drawable.fordicon151, R.drawable.fordicon152, R.drawable.fordicon153, R.drawable.fordicon154, R.drawable.fordicon155, R.drawable.fordicon156, R.drawable.fordicon157, R.drawable.fordicon158, R.drawable.fordicon159, R.drawable.fordicon160, R.drawable.fordicon161, R.drawable.fordicon162, R.drawable.fordicon163, R.drawable.fordicon164, R.drawable.fordicon165, R.drawable.fordicon166, R.drawable.fordicon167, R.drawable.fordicon168, R.drawable.fordicon169, R.drawable.fordicon170, R.drawable.fordicon171, R.drawable.fordicon172, R.drawable.fordicon173, R.drawable.fordicon174, R.drawable.fordicon175, R.drawable.fordicon176, R.drawable.fordicon177, R.drawable.fordicon178, R.drawable.fordicon179, R.drawable.fordicon180, R.drawable.fordicon181, R.drawable.fordicon182, R.drawable.fordicon183, R.drawable.fordicon184, R.drawable.fordicon185, R.drawable.fordicon186, R.drawable.fordicon187, R.drawable.fordicon188, R.drawable.fordicon189, R.drawable.fordicon190, R.drawable.fordicon191, R.drawable.fordicon192, R.drawable.fordicon193, R.drawable.fordicon194, R.drawable.fordicon195, R.drawable.fordicon196, R.drawable.fordicon197, R.drawable.fordicon198, R.drawable.fordicon199, R.drawable.fordicon200, R.drawable.fordicon201, R.drawable.fordicon202, R.drawable.fordicon203, R.drawable.fordicon204, R.drawable.fordicon205, R.drawable.fordicon206, R.drawable.fordicon207, R.drawable.fordicon208, R.drawable.fordicon209, R.drawable.fordicon210, R.drawable.fordicon211, R.drawable.fordicon212, R.drawable.fordicon213, R.drawable.fordicon214, R.drawable.fordicon215, R.drawable.fordicon216, R.drawable.fordicon217, R.drawable.fordicon218, R.drawable.fordicon219, R.drawable.fordicon220, R.drawable.fordicon221, R.drawable.fordicon222, R.drawable.fordicon223, R.drawable.fordicon224, R.drawable.fordicon225, R.drawable.fordicon226, R.drawable.fordicon227, R.drawable.fordicon228, R.drawable.fordicon229, R.drawable.fordicon230, R.drawable.fordicon231, R.drawable.fordicon232, R.drawable.fordicon233, R.drawable.fordicon234, R.drawable.fordicon235, R.drawable.fordicon236, R.drawable.fordicon237, R.drawable.fordicon238, R.drawable.fordicon239, R.drawable.fordicon240, R.drawable.fordicon241, R.drawable.fordicon242, R.drawable.fordicon243, R.drawable.fordicon244, R.drawable.fordicon245, R.drawable.fordicon246, R.drawable.fordicon247, R.drawable.fordicon248, R.drawable.fordicon249, R.drawable.fordicon250, R.drawable.fordicon251, R.drawable.fordicon252, R.drawable.fordicon253, R.drawable.fordicon254, R.drawable.fordicon255};
            this.SignalPic = new int[]{R.drawable.fordicon103, R.drawable.fordicon104, R.drawable.fordicon105, R.drawable.fordicon106, R.drawable.fordicon107};
            this.BattPic = new int[]{R.drawable.fordicon97, R.drawable.fordicon98, R.drawable.fordicon99, R.drawable.fordicon100, R.drawable.fordicon101};
        }
    }
}
