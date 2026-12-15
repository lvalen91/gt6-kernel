package com.szchoiceway.canbus.GMOld;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class GM_AmbientLight_KW_MainActivity extends Activity implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener, SeekBar.OnSeekBarChangeListener {
    private static String TAG = "GM_AmbientLight_KW_MainActivity";
    private static boolean bEnableDebug = true;
    SeekBar mBlueSeekBar;
    SeekBar mGreenSeekBar;
    SeekBar mRedSeekBar;
    private boolean mInitVar = false;
    private CanApp mApp = null;
    private View mConsoleItem = null;
    private SysProviderOpt mProvider = null;
    private int mUINumber = 0;
    private int mCarType = 0;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private boolean bAmbientLight = false;
    private int iAmbientLightVaule = -1;
    private int mLogoType = 0;
    private int mCustomerType = 0;
    private int mR_Progress = 0;
    private int mG_Progress = 0;
    private int mB_Progress = 0;
    private EventUtils.LongClickThread mBtnDelLongClick = null;
    private int m_Global = 0;
    private int m_Passage1 = 0;
    private int m_Passage2 = 0;
    private int m_Passage3 = 0;
    private SeekBar mGlobalBar = null;
    private SeekBar mPassage1Bar = null;
    private SeekBar mPassage2Bar = null;
    private SeekBar mPassage3Bar = null;
    private boolean mBreathe = true;
    private boolean mColorStyle = true;
    private int mStyle = 0;
    private boolean mAllBrightness = true;
    private int mChannel1Num = 0;
    private int mChannel1 = 0;
    private int mChannel2 = 0;
    private int mChannel3 = 0;
    private int mChannel4 = 0;
    private int mChannel5 = 0;
    private int mChannel6 = 0;
    private int mChannel23Num = 0;
    private int mChannel23_1 = 0;
    private int mChannel23_2 = 0;
    private int mChannel23_3 = 0;
    private int mChannel23_4 = 0;
    private int mChannel23_5 = 0;
    private int mChannel23_6 = 0;
    private int mColorInputVal = 0;
    private int mColor23InputVal = 0;
    private int mCilckChannel = 0;
    String[] color = {"#FFFFFC", "#FEFEF4", "#FFFDEC", "#F6F9EB", "#E2F5F1", "#CFF1FB", "#C5E9FF", "#C9DCFE", "#DBCCFF", "#E6C0FD", "#F0B8F9", "#F5B2F2", "#FBACEB", "#FCA9ED", "#FCABED", "#FCA4ED", "#FC87D4", "#FF4266", "#FF0F16", "#FE0001", "#FD1A2A", "#FA4D7B", "#F767AB", "#FA72CD", "#FA75E7", "#F97CFA", "#F588FB", "#EC92FC", "#D796FB", "#9388FC", "#436EFE", "#0660FF", "#066BFE", "#338CFF", "#7DBBFE", "#A0D4FE", "#BCE5FD", "#CDF0FC", "#CBFCF5", "#ADFDF2", "#83FDE8", "#61FDD3", "#49FCA8", "#2FFA61", "#2CF939", "#41F936", "#75FD4E", "#9DFF59", "#B7FF4B", "#CCFE2A", "#DDFF0C", "#EAF908", "#F6DC24", "#FAC346", "#FDBC63", "#FCCB7D", "#F8E79C", "#F6F8B5", "#F8FDCC", "#F9FEE3", "#FCFEF3", "#FEFFFF", "#FFFFFF", "#FEFEFE"};
    protected Toast mTip = null;

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mApp = (CanApp) getApplication();
        this.mProvider = ((CanApp) getApplication()).getProvider();
        this.mCarType = this.mApp.getCanCarType();
        this.mLogoType = this.mApp.getLogoType();
        this.mCustomerType = this.mApp.getmCustomerType();
        this.mUINumber = 0;
        this.mUINumber = this.mProvider.getRecordInteger("Sys_UINumber", 0);
        WindowManager windowManager = getWindowManager();
        windowManager.getDefaultDisplay().getHeight();
        windowManager.getDefaultDisplay().getWidth();
        setContentView(R.layout.activity_fenweideng_kw_main);
        this.mInitVar = true;
        initView();
    }

    @Override // android.app.Activity
    protected void onResume() {
        Log.d(TAG, "****onResume****");
        super.onResume();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.GMOld.GM_AmbientLight_KW_MainActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(GM_AmbientLight_KW_MainActivity.TAG, "Thread run");
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Log.i(TAG, "onDestroy");
        super.onDestroy();
    }

    private void initView() {
        int[] iArr = {R.id.btnLampOn, R.id.btnLampOff, R.id.btnLampAuto, R.id.LED_Red, R.id.LED_Yellow, R.id.LED_Blue, R.id.LED_LtBlue, R.id.LED_Org, R.id.LED_LtGreen, R.id.LED_Green, R.id.LED_White};
        for (int i = 0; i < 11; i++) {
            View viewFindViewById = findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        int[] iArr2 = {R.id.LED_RedUp, R.id.LED_RedDown, R.id.LED_BlueUp, R.id.LED_BlueDown, R.id.LED_GreenUp, R.id.LED_GreenDown};
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnTouchListener(this);
            }
        }
        this.mR_Progress = this.mProvider.getRecordInteger(SysProviderOpt.DG_R_VALUES, this.mR_Progress);
        this.mG_Progress = this.mProvider.getRecordInteger(SysProviderOpt.DG_G_VALUES, this.mG_Progress);
        this.mB_Progress = this.mProvider.getRecordInteger(SysProviderOpt.DG_B_VALUES, this.mB_Progress);
        SeekBar seekBar = (SeekBar) findViewById(R.id.RedSeekBar);
        this.mRedSeekBar = seekBar;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(this);
            this.mRedSeekBar.setProgress(this.mR_Progress);
        }
        SeekBar seekBar2 = (SeekBar) findViewById(R.id.GreenSeekBar);
        this.mGreenSeekBar = seekBar2;
        if (seekBar2 != null) {
            seekBar2.setOnSeekBarChangeListener(this);
            this.mGreenSeekBar.setProgress(this.mG_Progress);
        }
        SeekBar seekBar3 = (SeekBar) findViewById(R.id.BlueSeekBar);
        this.mBlueSeekBar = seekBar3;
        if (seekBar3 != null) {
            seekBar3.setOnSeekBarChangeListener(this);
            this.mBlueSeekBar.setProgress(this.mB_Progress);
        }
        View viewFindViewById3 = findViewById(R.id.layQ50LShow);
        int i3 = this.mLogoType;
        if ((i3 == 35 || i3 == 34 || i3 == 33) && viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
        }
        int[] iArr3 = {R.id.ChkBreathe, R.id.BtnColorOK, R.id.BtnColorInputSub, R.id.BtnColorInputAdd, R.id.BtnChannel23_Sub, R.id.BtnChannel23_Add, R.id.BtnClearColor};
        for (int i4 = 0; i4 < 7; i4++) {
            View viewFindViewById4 = findViewById(iArr3[i4]);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setOnClickListener(this);
            }
        }
        OnRefreshInfo();
        int[] iArr4 = {R.id.rdbColorStyle, R.id.rdbColorCustomize, R.id.rdbStyle1, R.id.rdbStyle2, R.id.rdbStyle3, R.id.rdbStyle4, R.id.rdbStyle5, R.id.rdbStyle6, R.id.rdbStyle7, R.id.rdbAllBrightness, R.id.rdbPartitionBrightness};
        for (int i5 = 0; i5 < 11; i5++) {
            View viewFindViewById5 = findViewById(iArr4[i5]);
            if (viewFindViewById5 != null) {
                viewFindViewById5.setOnClickListener(this);
            }
        }
    }

    public void setSeekBar() {
        SeekBar seekBar = this.mRedSeekBar;
        if (seekBar != null) {
            seekBar.setProgress(this.mR_Progress);
        }
        SeekBar seekBar2 = this.mGreenSeekBar;
        if (seekBar2 != null) {
            seekBar2.setProgress(this.mG_Progress);
        }
        SeekBar seekBar3 = this.mBlueSeekBar;
        if (seekBar3 != null) {
            seekBar3.setProgress(this.mB_Progress);
        }
        SysProviderOpt sysProviderOpt = this.mProvider;
        if (sysProviderOpt != null) {
            sysProviderOpt.updateRecord(SysProviderOpt.DG_R_VALUES, String.valueOf(this.mR_Progress));
            this.mProvider.updateRecord(SysProviderOpt.DG_G_VALUES, String.valueOf(this.mG_Progress));
            this.mProvider.updateRecord(SysProviderOpt.DG_B_VALUES, String.valueOf(this.mB_Progress));
        }
    }

    public void SendDvdIR(int r, int g, int b, int iAuto) {
        byte[] bArr = {73, 19, (byte) r, (byte) g, (byte) b, (byte) iAuto};
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) v;
            checkBox.setChecked(!checkBox.isChecked());
        }
        int id = v.getId();
        if (id == R.id.ChkBreathe) {
            this.mBreathe = !this.mBreathe;
            CheckBox checkBox2 = (CheckBox) findViewById(R.id.ChkBreathe);
            if (checkBox2 != null) {
                checkBox2.setChecked(this.mBreathe);
            }
            sendLightCmd(false);
        }
        if (id == R.id.rdbAllBrightness) {
            this.mAllBrightness = true;
            setAllBrightness();
            sendLightCmd(false);
            return;
        }
        if (id == R.id.rdbPartitionBrightness) {
            this.mAllBrightness = false;
            setAllBrightness();
            sendLightCmd(false);
            return;
        }
        switch (id) {
            case R.id.BtnChannel23_Add /* -1609957353 */:
                int i = this.mChannel23_1;
                this.mColor23InputVal = i;
                int i2 = i + 1;
                this.mColor23InputVal = i2;
                if (i2 > 63) {
                    this.mColor23InputVal = 63;
                }
                this.mChannel23_1 = this.mColor23InputVal;
                setRefreshColorVal();
                sendLightCmd(false);
                break;
            case R.id.BtnChannel23_Sub /* -1609957352 */:
                int i3 = this.mChannel23_1;
                this.mColor23InputVal = i3;
                int i4 = i3 - 1;
                this.mColor23InputVal = i4;
                if (i4 < 0) {
                    this.mColor23InputVal = 0;
                }
                this.mChannel23_1 = this.mColor23InputVal;
                setRefreshColorVal();
                sendLightCmd(false);
                break;
            default:
                switch (id) {
                    case R.id.BtnClearColor /* -1609957350 */:
                        this.mChannel1Num = 0;
                        this.mChannel1 = 0;
                        this.mChannel2 = 0;
                        this.mChannel3 = 0;
                        this.mChannel4 = 0;
                        this.mChannel5 = 0;
                        this.mChannel6 = 0;
                        this.mChannel23Num = 0;
                        this.mChannel23_1 = 0;
                        this.mChannel23_2 = 0;
                        this.mChannel23_3 = 0;
                        this.mChannel23_4 = 0;
                        this.mChannel23_5 = 0;
                        this.mChannel23_6 = 0;
                        this.mColorInputVal = 0;
                        this.mColor23InputVal = 0;
                        setRefreshColorVal();
                        sendLightCmd(false);
                        break;
                    case R.id.BtnColorInputAdd /* -1609957349 */:
                        int i5 = this.mChannel1;
                        this.mColorInputVal = i5;
                        int i6 = i5 + 1;
                        this.mColorInputVal = i6;
                        if (i6 > 63) {
                            this.mColorInputVal = 63;
                        }
                        this.mChannel1 = this.mColorInputVal;
                        setRefreshColorVal();
                        sendLightCmd(false);
                        break;
                    case R.id.BtnColorInputSub /* -1609957348 */:
                        int i7 = this.mChannel1;
                        this.mColorInputVal = i7;
                        int i8 = i7 - 1;
                        this.mColorInputVal = i8;
                        if (i8 < 0) {
                            this.mColorInputVal = 0;
                        }
                        this.mChannel1 = this.mColorInputVal;
                        setRefreshColorVal();
                        sendLightCmd(false);
                        break;
                    case R.id.BtnColorOK /* -1609957347 */:
                        sendLightCmd(true);
                        setSaveData();
                        break;
                    default:
                        switch (id) {
                            case R.id.LED_Blue /* -1609956075 */:
                                this.mR_Progress = 0;
                                this.mG_Progress = 0;
                                this.mB_Progress = 31;
                                SendDvdIR(0, 0, 31, 0);
                                setSeekBar();
                                break;
                            case R.id.LED_BlueDown /* -1609956074 */:
                                int i9 = this.mB_Progress;
                                if (i9 > 0) {
                                    this.mB_Progress = i9 - 1;
                                }
                                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                                setSeekBar();
                                break;
                            case R.id.LED_BlueUp /* -1609956073 */:
                                int i10 = this.mB_Progress;
                                if (i10 < 31) {
                                    this.mB_Progress = i10 + 1;
                                }
                                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                                setSeekBar();
                                break;
                            case R.id.LED_Green /* -1609956072 */:
                                this.mR_Progress = 0;
                                this.mG_Progress = 31;
                                this.mB_Progress = 0;
                                SendDvdIR(0, 31, 0, 0);
                                setSeekBar();
                                break;
                            case R.id.LED_GreenDown /* -1609956071 */:
                                int i11 = this.mG_Progress;
                                if (i11 > 0) {
                                    this.mG_Progress = i11 - 1;
                                }
                                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                                setSeekBar();
                                break;
                            case R.id.LED_GreenUp /* -1609956070 */:
                                int i12 = this.mG_Progress;
                                if (i12 < 31) {
                                    this.mG_Progress = i12 + 1;
                                }
                                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                                setSeekBar();
                                break;
                            default:
                                switch (id) {
                                    case R.id.LED_LtBlue /* -1609956067 */:
                                        this.mR_Progress = 0;
                                        this.mG_Progress = 10;
                                        this.mB_Progress = 31;
                                        SendDvdIR(0, 10, 31, 0);
                                        setSeekBar();
                                        break;
                                    case R.id.LED_LtGreen /* -1609956066 */:
                                        this.mR_Progress = 6;
                                        this.mG_Progress = 31;
                                        this.mB_Progress = 6;
                                        SendDvdIR(6, 31, 6, 0);
                                        setSeekBar();
                                        break;
                                    case R.id.LED_Org /* -1609956065 */:
                                        this.mR_Progress = 31;
                                        this.mG_Progress = 2;
                                        this.mB_Progress = 0;
                                        SendDvdIR(31, 2, 0, 0);
                                        setSeekBar();
                                        break;
                                    case R.id.LED_Red /* -1609956064 */:
                                        this.mR_Progress = 31;
                                        this.mG_Progress = 0;
                                        this.mB_Progress = 0;
                                        SendDvdIR(31, 0, 0, 0);
                                        setSeekBar();
                                        break;
                                    case R.id.LED_RedDown /* -1609956063 */:
                                        int i13 = this.mR_Progress;
                                        if (i13 > 0) {
                                            this.mR_Progress = i13 - 1;
                                        }
                                        SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                                        setSeekBar();
                                        break;
                                    case R.id.LED_RedUp /* -1609956062 */:
                                        int i14 = this.mR_Progress;
                                        if (i14 < 31) {
                                            this.mR_Progress = i14 + 1;
                                        }
                                        SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                                        setSeekBar();
                                        break;
                                    case R.id.LED_White /* -1609956061 */:
                                        this.mR_Progress = 31;
                                        this.mG_Progress = 31;
                                        this.mB_Progress = 31;
                                        SendDvdIR(31, 31, 31, 0);
                                        setSeekBar();
                                        break;
                                    case R.id.LED_Yellow /* -1609956060 */:
                                        this.mR_Progress = 31;
                                        this.mG_Progress = 6;
                                        this.mB_Progress = 0;
                                        SendDvdIR(31, 6, 0, 0);
                                        setSeekBar();
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.btnLampAuto /* -1609954750 */:
                                                SendDvdIR(0, 0, 0, 1);
                                                setSeekBar();
                                                break;
                                            case R.id.btnLampOff /* -1609954749 */:
                                                SendDvdIR(0, 0, 0, 0);
                                                setSeekBar();
                                                break;
                                            case R.id.btnLampOn /* -1609954748 */:
                                                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                                                setSeekBar();
                                                break;
                                            default:
                                                switch (id) {
                                                    case R.id.rdbColorCustomize /* -1609953204 */:
                                                        this.mColorStyle = false;
                                                        setColorStyle();
                                                        sendLightCmd(false);
                                                        break;
                                                    case R.id.rdbColorStyle /* -1609953203 */:
                                                        this.mColorStyle = true;
                                                        setColorStyle();
                                                        sendLightCmd(false);
                                                        break;
                                                    default:
                                                        switch (id) {
                                                            case R.id.rdbStyle1 /* -1609953093 */:
                                                                this.mStyle = 0;
                                                                setCustomizeStyle();
                                                                sendLightCmd(false);
                                                                break;
                                                            case R.id.rdbStyle2 /* -1609953092 */:
                                                                this.mStyle = 1;
                                                                setCustomizeStyle();
                                                                sendLightCmd(false);
                                                                break;
                                                            case R.id.rdbStyle3 /* -1609953091 */:
                                                                this.mStyle = 2;
                                                                setCustomizeStyle();
                                                                sendLightCmd(false);
                                                                break;
                                                            case R.id.rdbStyle4 /* -1609953090 */:
                                                                this.mStyle = 3;
                                                                setCustomizeStyle();
                                                                sendLightCmd(false);
                                                                break;
                                                            case R.id.rdbStyle5 /* -1609953089 */:
                                                                this.mStyle = 4;
                                                                setCustomizeStyle();
                                                                sendLightCmd(false);
                                                                break;
                                                            case R.id.rdbStyle6 /* -1609953088 */:
                                                                this.mStyle = 5;
                                                                setCustomizeStyle();
                                                                sendLightCmd(false);
                                                                break;
                                                            case R.id.rdbStyle7 /* -1609953087 */:
                                                                this.mStyle = 6;
                                                                setCustomizeStyle();
                                                                sendLightCmd(false);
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        switch (v.getId()) {
            case R.id.LED_BlueDown /* -1609956074 */:
                int i = this.mB_Progress;
                if (i > 0) {
                    this.mB_Progress = i - 1;
                }
                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                setSeekBar();
                return true;
            case R.id.LED_BlueUp /* -1609956073 */:
                int i2 = this.mB_Progress;
                if (i2 < 31) {
                    this.mB_Progress = i2 + 1;
                }
                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                setSeekBar();
                return true;
            case R.id.LED_GreenDown /* -1609956071 */:
                int i3 = this.mG_Progress;
                if (i3 > 0) {
                    this.mG_Progress = i3 - 1;
                }
                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                setSeekBar();
                return true;
            case R.id.LED_GreenUp /* -1609956070 */:
                int i4 = this.mG_Progress;
                if (i4 < 31) {
                    this.mG_Progress = i4 + 1;
                }
                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                setSeekBar();
                return true;
            case R.id.LED_RedDown /* -1609956063 */:
                int i5 = this.mR_Progress;
                if (i5 > 0) {
                    this.mR_Progress = i5 - 1;
                }
                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                setSeekBar();
                return true;
            case R.id.LED_RedUp /* -1609956062 */:
                int i6 = this.mR_Progress;
                if (i6 < 31) {
                    this.mR_Progress = i6 + 1;
                }
                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
                setSeekBar();
                return true;
            default:
                return true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (event.getAction() == 0) {
            EventUtils.LongClickThread longClickThread = this.mBtnDelLongClick;
            if (longClickThread != null) {
                longClickThread.exitThread();
                this.mBtnDelLongClick = null;
            }
            EventUtils.LongClickThread longClickThread2 = new EventUtils.LongClickThread();
            this.mBtnDelLongClick = longClickThread2;
            longClickThread2.setView(v, this, this);
            this.mBtnDelLongClick.start();
            this.mBtnDelLongClick.dispatchTouchEvent(event);
            return true;
        }
        EventUtils.LongClickThread longClickThread3 = this.mBtnDelLongClick;
        if (longClickThread3 != null) {
            return longClickThread3.dispatchTouchEvent(event);
        }
        return false;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        boolean z;
        if (fromUser) {
            boolean z2 = true;
            switch (seekBar.getId()) {
                case R.id.BlueSeekBar /* -1609957367 */:
                    this.mB_Progress = progress;
                    z = false;
                    break;
                case R.id.GlobalSeekBar /* -1609956267 */:
                    this.m_Global = progress;
                    z = true;
                    z2 = false;
                    break;
                case R.id.GreenSeekBar /* -1609956266 */:
                    this.mG_Progress = progress;
                    z = false;
                    break;
                case R.id.Passage1SeekBar /* -1609956012 */:
                    this.m_Passage1 = progress;
                    z = true;
                    z2 = false;
                    break;
                case R.id.Passage2SeekBar /* -1609956011 */:
                    this.m_Passage2 = progress;
                    z = true;
                    z2 = false;
                    break;
                case R.id.Passage3SeekBar /* -1609956010 */:
                    this.m_Passage3 = progress;
                    z = true;
                    z2 = false;
                    break;
                case R.id.RedSeekBar /* -1609955927 */:
                    this.mR_Progress = progress;
                    z = false;
                    break;
                default:
                    z = false;
                    z2 = false;
                    break;
            }
            if (z2) {
                SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
            }
            if (z) {
                setWydSeekBar();
                sendLightCmd(false);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        Log.i(TAG, "onStopTrackingTouch progress = " + seekBar.getProgress());
        int id = seekBar.getId();
        boolean z = true;
        if (id != R.id.BlueSeekBar && id != R.id.GreenSeekBar && id != R.id.RedSeekBar) {
            z = false;
        }
        if (z) {
            SendDvdIR(this.mR_Progress, this.mG_Progress, this.mB_Progress, 0);
            SysProviderOpt sysProviderOpt = this.mProvider;
            if (sysProviderOpt != null) {
                sysProviderOpt.updateRecord(SysProviderOpt.DG_R_VALUES, String.valueOf(this.mR_Progress));
                this.mProvider.updateRecord(SysProviderOpt.DG_G_VALUES, String.valueOf(this.mG_Progress));
                this.mProvider.updateRecord(SysProviderOpt.DG_B_VALUES, String.valueOf(this.mB_Progress));
            }
        }
    }

    public void setWydSeekBar() {
        SeekBar seekBar = this.mGlobalBar;
        if (seekBar != null) {
            seekBar.setProgress(this.m_Global);
        }
        SeekBar seekBar2 = this.mPassage1Bar;
        if (seekBar2 != null) {
            seekBar2.setProgress(this.m_Passage1);
        }
        SeekBar seekBar3 = this.mPassage2Bar;
        if (seekBar3 != null) {
            seekBar3.setProgress(this.m_Passage2);
        }
        SeekBar seekBar4 = this.mPassage3Bar;
        if (seekBar4 != null) {
            seekBar4.setProgress(this.m_Passage3);
        }
        WgtSetTextView(R.id.TvGlobal, this.m_Global + "");
        WgtSetTextView(R.id.TvPassage1, this.m_Passage1 + "");
        WgtSetTextView(R.id.TvPassage2, this.m_Passage2 + "");
        WgtSetTextView(R.id.TvPassage3, this.m_Passage3 + "");
    }

    public void setColorStyle() {
        if (this.mColorStyle) {
            WgtSetShowHide(R.id.ShowStyle, true);
            WgtSetShowHide(R.id.ShowCustomize, false);
        } else {
            WgtSetShowHide(R.id.ShowStyle, false);
            WgtSetShowHide(R.id.ShowCustomize, true);
        }
        RadioButton radioButton = (RadioButton) findViewById(R.id.rdbColorStyle);
        if (radioButton != null) {
            radioButton.setChecked(this.mColorStyle);
        }
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.rdbColorCustomize);
        if (radioButton2 != null) {
            radioButton2.setChecked(!this.mColorStyle);
        }
    }

    public void setCustomizeStyle() {
        RadioButton radioButton = (RadioButton) findViewById(R.id.rdbStyle1);
        if (radioButton != null) {
            radioButton.setChecked(this.mStyle == 0);
        }
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.rdbStyle2);
        if (radioButton2 != null) {
            radioButton2.setChecked(this.mStyle == 1);
        }
        RadioButton radioButton3 = (RadioButton) findViewById(R.id.rdbStyle3);
        if (radioButton3 != null) {
            radioButton3.setChecked(this.mStyle == 2);
        }
        RadioButton radioButton4 = (RadioButton) findViewById(R.id.rdbStyle4);
        if (radioButton4 != null) {
            radioButton4.setChecked(this.mStyle == 3);
        }
        RadioButton radioButton5 = (RadioButton) findViewById(R.id.rdbStyle5);
        if (radioButton5 != null) {
            radioButton5.setChecked(this.mStyle == 4);
        }
        RadioButton radioButton6 = (RadioButton) findViewById(R.id.rdbStyle6);
        if (radioButton6 != null) {
            radioButton6.setChecked(this.mStyle == 5);
        }
        RadioButton radioButton7 = (RadioButton) findViewById(R.id.rdbStyle7);
        if (radioButton7 != null) {
            radioButton7.setChecked(this.mStyle == 6);
        }
        ImageView imageView = (ImageView) findViewById(R.id.ImgStyleIcon);
        if (imageView != null) {
            imageView.setImageLevel(this.mStyle);
        }
    }

    public void setAllBrightness() {
        if (this.mAllBrightness) {
            WgtSetShowHide(R.id.ShowGloble, true);
            WgtSetShowHide(R.id.ShowPartition, false);
        } else {
            WgtSetShowHide(R.id.ShowGloble, false);
            WgtSetShowHide(R.id.ShowPartition, true);
        }
        RadioButton radioButton = (RadioButton) findViewById(R.id.rdbAllBrightness);
        if (radioButton != null) {
            radioButton.setChecked(this.mAllBrightness);
        }
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.rdbPartitionBrightness);
        if (radioButton2 != null) {
            radioButton2.setChecked(!this.mAllBrightness);
        }
    }

    public void setColorInput(int iClick, int iColorValue) {
        this.mCilckChannel = iClick;
        Log.i(TAG, "setColorInput mCilckChannel = " + this.mCilckChannel);
        WgtSetShowHide(R.id.ShowColorInput, true);
        this.mColorInputVal = iColorValue;
        String str = iColorValue + "";
        TextView textView = (TextView) findViewById(R.id.TvColorInput);
        if (textView != null) {
            textView.setText(str);
            int i = this.mColorInputVal;
            if (i <= 63) {
                textView.setBackgroundColor(Color.parseColor(this.color[i]));
            }
        }
    }

    public void setRefreshColorVal() {
        TextView textView = (TextView) findViewById(R.id.TvColorInput);
        if (textView != null) {
            textView.setText(this.mColorInputVal + "");
            textView.setBackgroundColor(Color.parseColor(this.color[this.mColorInputVal]));
        }
        TextView textView2 = (TextView) findViewById(R.id.TvColor23Input);
        if (textView2 != null) {
            textView2.setText(this.mColor23InputVal + "");
            textView2.setBackgroundColor(Color.parseColor(this.color[this.mColor23InputVal]));
        }
    }

    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById = findViewById(iResID);
        if (viewFindViewById != null) {
            if (bShow) {
                viewFindViewById.setVisibility(0);
            } else {
                viewFindViewById.setVisibility(8);
            }
        }
    }

    public void WgtSetTextView(int iResID, String str) {
        TextView textView = (TextView) findViewById(iResID);
        if (textView == null || str == null) {
            return;
        }
        textView.setText(str);
    }

    public void setSaveData() {
        SysProviderOpt sysProviderOpt = this.mProvider;
        if (sysProviderOpt == null) {
            return;
        }
        boolean z = this.mBreathe;
        String str = AtmosphereMainActivity.FRAGMENT_HOME_PAGE;
        sysProviderOpt.updateRecord(SysProviderOpt.CAN_BREATHE_KEY, z ? AtmosphereMainActivity.FRAGMENT_HOME_PAGE : AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
        this.mProvider.updateRecord(SysProviderOpt.CAN_GLOBAL_KEY, String.valueOf(this.m_Global));
        this.mProvider.updateRecord(SysProviderOpt.CAN_PASSAGE1_KEY, String.valueOf(this.m_Passage1));
        this.mProvider.updateRecord(SysProviderOpt.CAN_PASSAGE2_KEY, String.valueOf(this.m_Passage2));
        this.mProvider.updateRecord(SysProviderOpt.CAN_PASSAGE3_KEY, String.valueOf(this.m_Passage3));
        this.mProvider.updateRecord(SysProviderOpt.CAN_COLOR_STYLE_KEY, this.mColorStyle ? AtmosphereMainActivity.FRAGMENT_HOME_PAGE : AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
        this.mProvider.updateRecord(SysProviderOpt.CAN_CUSTOM_STYLE_KEY, this.mStyle + "");
        SysProviderOpt sysProviderOpt2 = this.mProvider;
        if (!this.mAllBrightness) {
            str = AtmosphereMainActivity.FRAGMENT_COLOR_PAGE;
        }
        sysProviderOpt2.updateRecord(SysProviderOpt.CAN_ALL_BRIGHTNESS_KEY, str);
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL1_NUM_KEY, this.mChannel1Num + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL1_KEY, this.mChannel1 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL2_KEY, this.mChannel2 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL3_KEY, this.mChannel3 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL4_KEY, this.mChannel4 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL5_KEY, this.mChannel5 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL6_KEY, this.mChannel6 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL23_NUM_KEY, this.mChannel23Num + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL23_1_KEY, this.mChannel23_1 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL23_2_KEY, this.mChannel23_2 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL23_3_KEY, this.mChannel23_3 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL23_4_KEY, this.mChannel23_4 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL23_5_KEY, this.mChannel23_5 + "");
        this.mProvider.updateRecord(SysProviderOpt.CAN_CHANNEL23_6_KEY, this.mChannel23_6 + "");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    public void sendLightCmd(boolean bOK) {
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        byte b7;
        byte b8;
        byte b9;
        byte b10;
        int i;
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        int i2 = this.mColorStyle ? this.mStyle + 1 : 0;
        int i3 = (bOK ? 0 : 128) | (this.mBreathe ? 32 : 0);
        boolean z = this.mAllBrightness;
        byte b16 = (byte) (i2 | (z ? 16 : 0) | i3);
        byte b17 = (byte) (z ? this.m_Global : this.m_Passage1);
        byte b18 = (byte) this.mChannel1;
        byte b19 = (byte) this.mChannel2;
        byte b20 = (byte) this.mChannel3;
        byte b21 = (byte) this.mChannel4;
        byte b22 = (byte) this.mChannel5;
        byte b23 = (byte) this.mChannel6;
        int i4 = this.mChannel1Num;
        if (i4 != 0 && i4 != 1) {
            if (i4 == 2) {
                b4 = b19;
            } else if (i4 == 3) {
                b4 = b19;
                b5 = b20;
                b = -1;
                b2 = -1;
                b3 = -1;
            } else if (i4 == 4) {
                b4 = b19;
                b5 = b20;
                b = b21;
                b2 = -1;
                b3 = -1;
            } else if (i4 == 5) {
                b5 = b20;
                b = b21;
                b2 = b22;
                b3 = -1;
                b4 = b19;
            } else {
                b = b21;
                b2 = b22;
                b3 = b23;
                b4 = b19;
                b5 = b20;
            }
            b6 = (byte) this.mChannel23_1;
            b7 = (byte) this.mChannel23_2;
            b8 = (byte) this.mChannel23_3;
            byte b24 = (byte) this.mChannel23_4;
            b9 = (byte) this.mChannel23_5;
            b10 = (byte) this.mChannel23_6;
            i = this.mChannel23Num;
            if (i == 0) {
                if (i == 1) {
                    b15 = b6;
                } else if (i == 2) {
                    b15 = b6;
                    b11 = b7;
                    b12 = -1;
                    b24 = -1;
                    b13 = -1;
                    b14 = -1;
                } else if (i == 3) {
                    b15 = b6;
                    b11 = b7;
                    b12 = b8;
                    b24 = -1;
                    b13 = -1;
                    b14 = -1;
                } else if (i == 4) {
                    b15 = b6;
                    b11 = b7;
                    b12 = b8;
                    b13 = -1;
                    b14 = -1;
                } else if (i == 5) {
                    b15 = b6;
                    b11 = b7;
                    b12 = b8;
                    b13 = b9;
                    b14 = -1;
                } else {
                    b11 = b7;
                    b12 = b8;
                    b13 = b9;
                    b14 = b10;
                    b15 = b6;
                }
                sendLightCmd(b16, b17, (byte) this.m_Passage2, (byte) this.m_Passage3, b18, b4, b5, b, b2, b3, b15, b11, b12, b24, b13, b14);
            }
            b15 = -1;
            b11 = -1;
            b12 = -1;
            b24 = -1;
            b13 = -1;
            b14 = -1;
            sendLightCmd(b16, b17, (byte) this.m_Passage2, (byte) this.m_Passage3, b18, b4, b5, b, b2, b3, b15, b11, b12, b24, b13, b14);
        }
        b4 = -1;
        b5 = -1;
        b = -1;
        b2 = -1;
        b3 = -1;
        b6 = (byte) this.mChannel23_1;
        b7 = (byte) this.mChannel23_2;
        b8 = (byte) this.mChannel23_3;
        byte b25 = (byte) this.mChannel23_4;
        b9 = (byte) this.mChannel23_5;
        b10 = (byte) this.mChannel23_6;
        i = this.mChannel23Num;
        if (i == 0) {
            if (i == 1) {
                b15 = b6;
            } else if (i == 2) {
                b15 = b6;
                b11 = b7;
                b12 = -1;
                b25 = -1;
                b13 = -1;
                b14 = -1;
            } else if (i == 3) {
                b15 = b6;
                b11 = b7;
                b12 = b8;
                b25 = -1;
                b13 = -1;
                b14 = -1;
            } else if (i == 4) {
                b15 = b6;
                b11 = b7;
                b12 = b8;
                b13 = -1;
                b14 = -1;
            } else if (i == 5) {
                b15 = b6;
                b11 = b7;
                b12 = b8;
                b13 = b9;
                b14 = -1;
            } else {
                b11 = b7;
                b12 = b8;
                b13 = b9;
                b14 = b10;
                b15 = b6;
            }
            sendLightCmd(b16, b17, (byte) this.m_Passage2, (byte) this.m_Passage3, b18, b4, b5, b, b2, b3, b15, b11, b12, b25, b13, b14);
        }
        b15 = -1;
        b11 = -1;
        b12 = -1;
        b25 = -1;
        b13 = -1;
        b14 = -1;
        sendLightCmd(b16, b17, (byte) this.m_Passage2, (byte) this.m_Passage3, b18, b4, b5, b, b2, b3, b15, b11, b12, b25, b13, b14);
    }

    public void sendLightCmd(byte data0, byte data1, byte data2, byte data3, byte data4, byte data5, byte data6, byte data7, byte data8, byte data9, byte data10, byte data11, byte data12, byte data13, byte data14, byte data15) {
        SendCmdLstToCanbus(new byte[]{-52, 16, data0, data1, data2, data3, data4, data5, data6, data7, data8, data9, data10, data11, data12, data13, data14, data15});
    }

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
            CanApp canApp = this.mApp;
            if (canApp == null || canApp.getEvtService() == null) {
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

    public void showTipString(String str) {
        Toast toast = this.mTip;
        if (toast != null) {
            toast.cancel();
        }
        this.mTip = Toast.makeText(this, str, 0);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        int height = windowManager != null ? windowManager.getDefaultDisplay().getHeight() / 4 : 50;
        if (this.mProvider.getRecordBoolean("Sys_Wnd_In_Top", true)) {
            this.mTip.setGravity(48, 0, height - 30);
        } else {
            this.mTip.setGravity(48, 0, (height * 3) - 30);
        }
        this.mTip.show();
    }

    public void OnRefreshInfo() {
        this.mBreathe = this.mProvider.getRecordBoolean(SysProviderOpt.CAN_BREATHE_KEY, true);
        CheckBox checkBox = (CheckBox) findViewById(R.id.ChkBreathe);
        if (checkBox != null) {
            checkBox.setChecked(this.mBreathe);
        }
        this.mColorStyle = this.mProvider.getRecordBoolean(SysProviderOpt.CAN_COLOR_STYLE_KEY, true);
        RadioButton radioButton = (RadioButton) findViewById(R.id.rdbColorStyle);
        if (radioButton != null) {
            radioButton.setChecked(this.mColorStyle);
        }
        RadioButton radioButton2 = (RadioButton) findViewById(R.id.rdbColorCustomize);
        if (radioButton2 != null) {
            radioButton2.setChecked(!this.mColorStyle);
        }
        this.mStyle = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CUSTOM_STYLE_KEY, this.mStyle);
        RadioButton radioButton3 = (RadioButton) findViewById(R.id.rdbStyle1);
        if (radioButton3 != null) {
            radioButton3.setChecked(this.mStyle == 0);
        }
        RadioButton radioButton4 = (RadioButton) findViewById(R.id.rdbStyle2);
        if (radioButton4 != null) {
            radioButton4.setChecked(this.mStyle == 1);
        }
        RadioButton radioButton5 = (RadioButton) findViewById(R.id.rdbStyle3);
        if (radioButton5 != null) {
            radioButton5.setChecked(this.mStyle == 2);
        }
        RadioButton radioButton6 = (RadioButton) findViewById(R.id.rdbStyle4);
        if (radioButton6 != null) {
            radioButton6.setChecked(this.mStyle == 3);
        }
        RadioButton radioButton7 = (RadioButton) findViewById(R.id.rdbStyle5);
        if (radioButton7 != null) {
            radioButton7.setChecked(this.mStyle == 4);
        }
        RadioButton radioButton8 = (RadioButton) findViewById(R.id.rdbStyle6);
        if (radioButton8 != null) {
            radioButton8.setChecked(this.mStyle == 5);
        }
        RadioButton radioButton9 = (RadioButton) findViewById(R.id.rdbStyle7);
        if (radioButton9 != null) {
            radioButton9.setChecked(this.mStyle == 6);
        }
        ImageView imageView = (ImageView) findViewById(R.id.ImgStyleIcon);
        if (imageView != null) {
            imageView.setImageLevel(this.mStyle);
        }
        this.mAllBrightness = this.mProvider.getRecordBoolean(SysProviderOpt.CAN_ALL_BRIGHTNESS_KEY, true);
        this.mAllBrightness = true;
        RadioButton radioButton10 = (RadioButton) findViewById(R.id.rdbAllBrightness);
        if (radioButton10 != null) {
            radioButton10.setChecked(this.mAllBrightness);
        }
        RadioButton radioButton11 = (RadioButton) findViewById(R.id.rdbPartitionBrightness);
        if (radioButton11 != null) {
            radioButton11.setChecked(!this.mAllBrightness);
        }
        this.m_Global = this.mProvider.getRecordInteger(SysProviderOpt.CAN_GLOBAL_KEY, this.m_Global);
        this.m_Passage1 = this.mProvider.getRecordInteger(SysProviderOpt.CAN_PASSAGE1_KEY, this.m_Passage1);
        this.m_Passage2 = this.mProvider.getRecordInteger(SysProviderOpt.CAN_PASSAGE2_KEY, this.m_Passage2);
        this.m_Passage3 = this.mProvider.getRecordInteger(SysProviderOpt.CAN_PASSAGE3_KEY, this.m_Passage3);
        WgtSetTextView(R.id.TvGlobal, this.m_Global + "");
        WgtSetTextView(R.id.TvPassage1, this.m_Passage1 + "");
        WgtSetTextView(R.id.TvPassage2, this.m_Passage2 + "");
        WgtSetTextView(R.id.TvPassage3, this.m_Passage3 + "");
        SeekBar seekBar = (SeekBar) findViewById(R.id.GlobalSeekBar);
        this.mGlobalBar = seekBar;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(this);
            this.mGlobalBar.setProgress(this.m_Global);
        }
        SeekBar seekBar2 = (SeekBar) findViewById(R.id.Passage1SeekBar);
        this.mPassage1Bar = seekBar2;
        if (seekBar2 != null) {
            seekBar2.setOnSeekBarChangeListener(this);
            this.mPassage1Bar.setProgress(this.m_Passage1);
        }
        SeekBar seekBar3 = (SeekBar) findViewById(R.id.Passage2SeekBar);
        this.mPassage2Bar = seekBar3;
        if (seekBar3 != null) {
            seekBar3.setOnSeekBarChangeListener(this);
            this.mPassage2Bar.setProgress(this.m_Passage2);
        }
        SeekBar seekBar4 = (SeekBar) findViewById(R.id.Passage3SeekBar);
        this.mPassage3Bar = seekBar4;
        if (seekBar4 != null) {
            seekBar4.setOnSeekBarChangeListener(this);
            this.mPassage3Bar.setProgress(this.m_Passage3);
        }
        if (this.mColorStyle) {
            WgtSetShowHide(R.id.ShowStyle, true);
            WgtSetShowHide(R.id.ShowCustomize, false);
        } else {
            WgtSetShowHide(R.id.ShowStyle, false);
            WgtSetShowHide(R.id.ShowCustomize, true);
        }
        if (this.mAllBrightness) {
            WgtSetShowHide(R.id.ShowGloble, true);
            WgtSetShowHide(R.id.ShowPartition, false);
        } else {
            WgtSetShowHide(R.id.ShowGloble, false);
            WgtSetShowHide(R.id.ShowPartition, true);
        }
        this.mChannel1Num = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CHANNEL1_NUM_KEY, this.mChannel1Num);
        this.mChannel1 = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CHANNEL1_KEY, this.mChannel1);
        this.mChannel2 = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CHANNEL2_KEY, this.mChannel2);
        this.mChannel3 = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CHANNEL3_KEY, this.mChannel3);
        this.mChannel4 = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CHANNEL4_KEY, this.mChannel4);
        this.mChannel5 = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CHANNEL5_KEY, this.mChannel5);
        this.mChannel6 = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CHANNEL6_KEY, this.mChannel6);
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.CAN_CHANNEL23_1_KEY, this.mChannel23_1);
        this.mChannel23_1 = recordInteger;
        this.mColorInputVal = this.mChannel1;
        this.mColor23InputVal = recordInteger;
        setRefreshColorVal();
    }
}
