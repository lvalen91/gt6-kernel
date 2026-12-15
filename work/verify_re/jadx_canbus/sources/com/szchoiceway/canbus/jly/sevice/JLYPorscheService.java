package com.szchoiceway.canbus.jly.sevice;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.database.Cursor;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MotionEventCompat;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.OnCanDataReceive;
import com.szchoiceway.canbus.jly.OnMediaListSelectListener;
import com.szchoiceway.canbus.jly.OnPhoneListSelectListener;
import com.szchoiceway.canbus.jly.entity.CallRec;
import com.szchoiceway.canbus.jly.entity.PhoneBook;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class JLYPorscheService extends BaseCanService {
    private static final byte AIR_A_OFF = 58;
    private static final byte AIR_ECO = 59;
    private static final byte AIR_LEFT_COLD = 61;
    private static final byte AIR_PWR = 60;
    private static final byte AIR_RIGHT_CLOD = 62;
    private static final Uri CALL_LIST_URI = Uri.parse("content://com.szchoiceway.btsuite.CallListProvider/query");
    private static final int HBCP_STATUS_STORAGE_DIALED_CALL = 3;
    private static final int HBCP_STATUS_STORAGE_MISSED_CALL = 1;
    private static final int HBCP_STATUS_STORAGE_RECEIVED_CALL = 2;
    public static final String TAG = "JRYPorscheService";
    private boolean isBTConnect;
    private boolean isKeyOn;
    private boolean isShowSpeaking;
    private byte[] lastMediaCurBytes;
    private Configuration mConfiguration;
    private ContentObserver mContentObserver;
    private boolean mIsUpdateMode;
    private GetMediaInformThread mMediaInformThread;
    private boolean mNightMode;
    private int mPos;
    private int mPosIndex;
    private View mlytHighLanderRearAir;
    private OnPhoneListSelectListener onPhoneListSelectListener;
    private int phoneMenuPos;
    private int phoneMenuPosIndex;
    private boolean reQuesrFromCan;
    private Runnable setupRun = new Runnable() { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.2
        @Override // java.lang.Runnable
        public void run() {
            JLYPorscheService.this.SendCmdLstToCanbus(new byte[]{-112, 1, 36});
            JLYPorscheService.this.SendCmdLstToCanbus(new byte[]{-112, 1, 18});
            JLYPorscheService.this.SendCmdLstToCanbus(new byte[]{-112, 1, 48});
            JLYPorscheService.this.SendCmdLstToCanbus(new byte[]{-112, 1, 53});
            JLYPorscheService.this.SendCmdLstToCanbus(new byte[]{-112, 1, 11});
            JLYPorscheService.this.SendCmdLstToCanbus(new byte[]{-112, 3, 11});
        }
    };
    private ServiceStub serviceStub = new ServiceStub(this);
    private Vector<CallRec> missedList = new Vector<>();
    private Vector<CallRec> pickedUpList = new Vector<>();
    private Vector<CallRec> dialedList = new Vector<>();
    private Vector<PhoneBook> phoneBooks = new Vector<>();
    private Vector<PlayTrack> curPhoneMenuShow = new Vector<>();
    private ConcurrentHashMap<String, OnMediaListSelectListener> onMediaListSelectListeners = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, OnCanDataReceive> onCanDataReceives = new ConcurrentHashMap<>();
    private int phoneShowPageIndex = -1;
    private int mCurMode = EventUtils.eSrcMode.SRC_NONE.getIntValue();
    private Vector<PlayTrack> mMediaList = new Vector<>();
    private int mCurPlayIndex = 0;
    private boolean mIsPlay = false;
    private Handler handler = new Handler(this.mHandler.getLooper()) { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.9
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            JLYPorscheService jLYPorscheService = JLYPorscheService.this;
            jLYPorscheService.SendCmdLstToCanbus(jLYPorscheService.getSpeakingByteToSend());
        }
    };
    private double GpsbearOld = 0.0d;
    private View.OnKeyListener mMyKeyEvt = new View.OnKeyListener() { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.10
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v, int keyCode, KeyEvent event) {
            if (keyCode != 4) {
                return true;
            }
            JLYPorscheService.this.mHandler.sendEmptyMessage(4097);
            return true;
        }
    };
    private float mPosX = 0.0f;
    private float mPosY = 0.0f;
    private float mCurPosX = 0.0f;
    private float mCurPosY = 0.0f;
    private View.OnTouchListener mMyTouchEvt = new View.OnTouchListener() { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.11
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int action = event.getAction();
            if (action == 0) {
                JLYPorscheService.this.mPosX = event.getX();
                JLYPorscheService.this.mPosY = event.getY();
                return false;
            }
            if (action != 1) {
                if (action != 2) {
                    return false;
                }
                JLYPorscheService.this.mCurPosX = event.getX();
                JLYPorscheService.this.mCurPosY = event.getY();
                return false;
            }
            JLYPorscheService.this.mCurPosX = event.getX();
            JLYPorscheService.this.mCurPosY = event.getY();
            Log.i(JLYPorscheService.TAG, "mCarAirView mCurPosX = " + JLYPorscheService.this.mCurPosX + ", mCurPosY = " + JLYPorscheService.this.mCurPosY);
            if (JLYPorscheService.this.mCurPosY - JLYPorscheService.this.mPosY > 0.0f && Math.abs(JLYPorscheService.this.mCurPosY - JLYPorscheService.this.mPosY) > 250.0f) {
                Log.i(JLYPorscheService.TAG, "向下滑動");
                if (!JLYPorscheService.this.mIsCarAirShow) {
                    return false;
                }
                JLYPorscheService.this.mHandler.removeMessages(4097);
                JLYPorscheService.this.mHandler.sendEmptyMessageDelayed(4097, 0L);
                return false;
            }
            if (JLYPorscheService.this.mCurPosY - JLYPorscheService.this.mPosY < 0.0f && Math.abs(JLYPorscheService.this.mCurPosY - JLYPorscheService.this.mPosY) > 250.0f) {
                Log.i(JLYPorscheService.TAG, "向上滑动");
                return false;
            }
            if (JLYPorscheService.this.mCurPosX - JLYPorscheService.this.mPosX > 0.0f && Math.abs(JLYPorscheService.this.mCurPosX - JLYPorscheService.this.mPosX) > 250.0f) {
                Log.i(JLYPorscheService.TAG, "向右滑动");
                return false;
            }
            if (JLYPorscheService.this.mCurPosX - JLYPorscheService.this.mPosX >= 0.0f || Math.abs(JLYPorscheService.this.mCurPosX - JLYPorscheService.this.mPosX) <= 250.0f) {
                return false;
            }
            Log.i(JLYPorscheService.TAG, "向左滑动");
            return false;
        }
    };
    private boolean bFunHeadOld = false;
    private boolean bFunLevelOld = false;
    private boolean bFunFootOld = false;

    private interface BTPhoneListKey {
        public static final int KEY_BACK = 5;
        public static final int KEY_NEXT = 1;
        public static final int KEY_OK = 2;
        public static final int KEY_PRE = 0;
        public static final int KEY_REQUEST_BT_CURRENT_STATE = 4;
        public static final int KEY_REQUEST_PHONE_LIST = 3;
    }

    private interface MediaListKey {
        public static final int MEDIA_NEXT = 1;
        public static final int MEDIA_OK = 2;
        public static final int MEDIA_PRE = 0;
        public static final int MEDIA_REQUEST_GPS_INFORM = 5;
        public static final int MEDIA_REQUEST_MEDIA_CURRENT_PLAY = 4;
        public static final int MEDIA_REQUEST_MEDIA_LIST = 3;
    }

    private interface MenuType {
        public static final int TYPE_BOOK = 0;
        public static final int TYPE_DIAL = 1;
        public static final int TYPE_MAIN = -1;
        public static final int TYPE_MISSED = 3;
        public static final int TYPE_PICKUP = 2;
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void SendMediaInform() {
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void SendPhoneInfo() {
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void SendVolInfo() {
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void canSystemTimeEvt() {
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void sendQToCan(byte byItem, byte byCmd) {
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void sendSysRTCTimerToCanRZC() {
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService, android.app.Service
    public void onCreate() {
        super.onCreate();
        GetMediaInformThread getMediaInformThread = new GetMediaInformThread(this);
        this.mMediaInformThread = getMediaInformThread;
        getMediaInformThread.start();
        this.mContentObserver = new ContentObserver(this.mHandler) { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                Log.e(JLYPorscheService.TAG, "====onChange===1===");
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange, Uri uri) {
                Log.e(JLYPorscheService.TAG, "====onChange===2===");
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange, Uri uri, int userId) {
                Log.e(JLYPorscheService.TAG, "====onChange===3===");
                JLYPorscheService.this.notifyCallListChange();
                JLYPorscheService jLYPorscheService = JLYPorscheService.this;
                jLYPorscheService.setupSubShow(jLYPorscheService.phoneShowPageIndex);
            }
        };
        try {
            getContentResolver().registerContentObserver(CALL_LIST_URI, false, this.mContentObserver);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.mHandler.postDelayed(this.setupRun, 1000L);
        Log.i(TAG, "onCreate()");
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService, android.app.Service
    public IBinder onBind(Intent intent) {
        return this.serviceStub;
    }

    private static final class ServiceStub extends IJLYService.Stub {
        private final WeakReference<JLYPorscheService> weakReference;

        ServiceStub(JLYPorscheService JLYPorscheService) {
            this.weakReference = new WeakReference<>(JLYPorscheService);
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void SendCmdLstToCanbus(byte[] bytes) throws RemoteException {
            if (this.weakReference.get() != null) {
                this.weakReference.get().SendCmdLstToCanbus(bytes);
            }
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void setOnReceiveCallBack(String id, OnCanDataReceive onCanDataReceive) throws RemoteException {
            if (this.weakReference.get() != null) {
                this.weakReference.get().setOnReceiveCallBack(id, onCanDataReceive);
            }
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void sendCanUpdateData(byte[] bytes) throws RemoteException {
            if (this.weakReference.get() != null) {
                this.weakReference.get().sendCanUpdateData(bytes);
            }
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void enterUpdateMode(boolean isUpdate) throws RemoteException {
            if (this.weakReference.get() != null) {
                this.weakReference.get().enterUpdateMode(isUpdate);
            }
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void notifyMediaInformChange(int curPlayIndex, boolean isPlay, List<String> strList) throws RemoteException {
            if (this.weakReference.get() != null) {
                this.weakReference.get().notifyMediaInformChange(curPlayIndex, isPlay, strList);
            }
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void setMediaListSelectedListener(String strKey, OnMediaListSelectListener onMediaListSelectListener) throws RemoteException {
            if (this.weakReference.get() != null) {
                this.weakReference.get().setMediaListSelectedListener(strKey, onMediaListSelectListener);
            }
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void setPhoneListSelectedListener(OnPhoneListSelectListener onPhoneListSelectListener) throws RemoteException {
            if (this.weakReference.get() != null) {
                this.weakReference.get().setPhoneListSelectedListener(onPhoneListSelectListener);
            }
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void sendBTPhoneBookToCanbus(List<PhoneBook> books) throws RemoteException {
            if (this.weakReference.get() != null) {
                this.weakReference.get().sendBTPhoneBookToCanbus(books);
            }
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public String formatTemp(String resultStr) throws RemoteException {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().formatTemp(resultStr);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatTemp(String resultStr) {
        return EventUtils.LoadTempText(mApp.getApplicationContext(), resultStr, this.mbTmpUnitC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPhoneListSelectedListener(OnPhoneListSelectListener onPhoneListSelectListener) {
        this.onPhoneListSelectListener = onPhoneListSelectListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void notifyCallListChange() {
        Log.e(TAG, "====notifyCallListChange========");
        initCallListData();
    }

    private void initCallListData() {
        ArrayList<CallRec> callList = getCallList(1);
        ArrayList<CallRec> callList2 = getCallList(2);
        ArrayList<CallRec> callList3 = getCallList(3);
        this.missedList = new Vector<>(callList);
        this.pickedUpList = new Vector<>(callList2);
        this.dialedList = new Vector<>(callList3);
    }

    private ArrayList<CallRec> getCallList(int type) {
        Cursor cursorQuery = getContentResolver().query(CALL_LIST_URI, new String[]{type + ""}, null, null, null);
        ArrayList<CallRec> arrayList = new ArrayList<>();
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                CallRec callRec = new CallRec();
                callRec._id = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
                callRec.name = cursorQuery.getString(cursorQuery.getColumnIndex("name"));
                callRec.num = cursorQuery.getString(cursorQuery.getColumnIndex("num"));
                callRec.date = cursorQuery.getString(cursorQuery.getColumnIndex("date"));
                callRec.time = cursorQuery.getString(cursorQuery.getColumnIndex("time"));
                callRec.type = cursorQuery.getInt(cursorQuery.getColumnIndex("calltype"));
                arrayList.add(callRec);
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendBTPhoneBookToCanbus(List<PhoneBook> books) {
        this.phoneBooks = new Vector<>(books);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMediaListSelectedListener(String strKey, OnMediaListSelectListener onMediaListSelectListener) {
        if (onMediaListSelectListener != null) {
            this.onMediaListSelectListeners.put(strKey, onMediaListSelectListener);
        } else {
            this.onMediaListSelectListeners.remove(strKey);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyMediaInformChange(int curPlayIndex, boolean isPlay, List<String> strList) {
        Log.e(TAG, "=====notifyMediaInformChange========");
        this.mCurPlayIndex = curPlayIndex;
        this.mPosIndex = curPlayIndex;
        Log.e(TAG, "=====mPosIndex========" + this.mPosIndex);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < strList.size(); i++) {
            String str = strList.get(i);
            Log.e(TAG, "====notifyMediaInformChange===m=" + str);
            arrayList.add(new PlayTrack(str, i));
        }
        this.mIsPlay = isPlay;
        this.mMediaList = new Vector<>(arrayList);
        getMediaInformDelay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterUpdateMode(boolean mIsUpdateMode) {
        this.mIsUpdateMode = mIsUpdateMode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnReceiveCallBack(String id, OnCanDataReceive onCanDataReceive) {
        if (onCanDataReceive != null) {
            this.onCanDataReceives.put(id, onCanDataReceive);
        } else {
            this.onCanDataReceives.remove(id);
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void sendProcessHandler(byte[] bybuf) {
        if (!this.mIsUpdateMode) {
            notifyOnCanDataReceive(bybuf);
        }
        boolean zPassJRYCan = false;
        try {
            zPassJRYCan = passJRYCan(bybuf);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (zPassJRYCan) {
            return;
        }
        super.sendProcessHandler(bybuf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnCanDataReceive(byte[] bybuf) {
        try {
            LinkedList linkedList = new LinkedList(this.onCanDataReceives.values());
            for (int i = 0; i < linkedList.size(); i++) {
                OnCanDataReceive onCanDataReceive = (OnCanDataReceive) linkedList.get(i);
                if (onCanDataReceive != null) {
                    onCanDataReceive.onReceiveCanData(bybuf);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void notifyOnUpdateDataReceive(byte[] bybuf) {
        try {
            LinkedList linkedList = new LinkedList(this.onCanDataReceives.values());
            for (int i = 0; i < linkedList.size(); i++) {
                OnCanDataReceive onCanDataReceive = (OnCanDataReceive) linkedList.get(i);
                if (onCanDataReceive != null) {
                    onCanDataReceive.onReceiveUpdateData(bybuf);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean passJRYCan(final byte[] bybuf) {
        byte b = bybuf[1];
        if (b != -10) {
            if (b == -2) {
                EventUtils.startActivityIfNotRuning(getApplicationContext(), "com.frank.canbus.ui", "com.frank.canbus.ui.CanUpdateActivity");
                if (this.mHandler != null) {
                    this.mHandler.postDelayed(new Runnable() { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.3
                        @Override // java.lang.Runnable
                        public void run() {
                            JLYPorscheService.this.notifyOnCanDataReceive(bybuf);
                        }
                    }, 1500L);
                }
            } else if (b != 11) {
                if (b == 30) {
                    bybuf[1] = 33;
                } else if (b == 38) {
                    bybuf[1] = 41;
                } else if (b == 50) {
                    syncCanTime(bybuf);
                } else {
                    if (b == 3) {
                        int i = bybuf[3] & 255;
                        int i2 = ((bybuf[4] & 255) * 256) + (bybuf[5] & 255);
                        if (i > 0) {
                            i2 = -i2;
                        }
                        double d = ((double) i2) * 0.1d;
                        String str = d + "";
                        String strLoadTempText = EventUtils.LoadTempText(mApp.getApplicationContext(), new DecimalFormat("#0.0").format(d), this.mbTmpUnitC);
                        Log.e(TAG, "===resultTemp=========" + strLoadTempText);
                        Intent intent = new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_OUT_SIDE_TEMP_EVT");
                        intent.putExtra(EventUtils.CAN_CAR_OUT_SIDE_TEMP_EVT_EXTRA_STR, strLoadTempText);
                        sendBroadcastAsUser(intent, UserHandle.ALL);
                        return true;
                    }
                    if (b == 4) {
                        bybuf[1] = 104;
                    } else if (b == 5) {
                        bybuf[1] = 106;
                    } else if (b == 7) {
                        SendCmdLstToCanbus(new byte[]{7, 0});
                    } else {
                        if (b == 8) {
                            if (this.mCurMode != EventUtils.eSrcMode.SRC_RADIO.getIntValue() && this.mCurMode != EventUtils.eSrcMode.SRC_MUSIC.getIntValue()) {
                                EventUtils.eSrcMode.SRC_MOVIE.getIntValue();
                            }
                            onMediaListKeyEvt(bybuf);
                            return true;
                        }
                        if (b == 9) {
                            if (this.isBTConnect) {
                                onBTPhoneBookKeyEvt(bybuf);
                            }
                            return true;
                        }
                        switch (b) {
                            case 32:
                                switch (bybuf[3]) {
                                    case 1:
                                        bybuf[3] = 22;
                                        break;
                                    case 2:
                                        bybuf[3] = 23;
                                        break;
                                    case 3:
                                        bybuf[3] = 18;
                                        break;
                                    case 4:
                                        bybuf[3] = 19;
                                        break;
                                    case 5:
                                        bybuf[3] = 16;
                                        break;
                                    case 6:
                                        bybuf[3] = 3;
                                        break;
                                    case 7:
                                        bybuf[3] = 2;
                                        break;
                                    case 10:
                                        bybuf[3] = 85;
                                        break;
                                    case 11:
                                        bybuf[3] = 17;
                                        break;
                                    case 12:
                                        bybuf[3] = 1;
                                        break;
                                }
                                break;
                            case 33:
                                bybuf[1] = 36;
                                int i3 = 1 & bybuf[3];
                                int i4 = bybuf[3] & 2;
                                int i5 = bybuf[3] & 4;
                                int i6 = bybuf[3] & 8;
                                int iBIT_ON = i3 > 0 ? BIT_ON(0, 6) : BIT_OFF(0, 6);
                                int iBIT_ON2 = i4 > 0 ? BIT_ON(iBIT_ON, 7) : BIT_OFF(iBIT_ON, 7);
                                int iBIT_ON3 = i5 > 0 ? BIT_ON(iBIT_ON2, 4) : BIT_OFF(iBIT_ON2, 4);
                                int iBIT_ON4 = i6 > 0 ? BIT_ON(iBIT_ON3, 5) : BIT_OFF(iBIT_ON3, 5);
                                bybuf[3] = (byte) iBIT_ON4;
                                Log.e(TAG, "=====result===" + iBIT_ON4);
                                break;
                            case 34:
                                bybuf[1] = 30;
                                break;
                            case 35:
                                bybuf[1] = 29;
                                break;
                        }
                    }
                }
            } else if (mApp.getProvider().getRecordBoolean(SysProviderOpt.SYS_ORIGINAL_WITH_AMP, false)) {
                try {
                    if ((bybuf[3] & 255) == 0) {
                        mApp.getEvtService().changeSetup(SysProviderOpt.SET_MAIN_VOL_CAN, (bybuf[4] & 255) + "");
                    } else if ((bybuf[3] & 255) == 8) {
                        mApp.getEvtService().changeSetup(SysProviderOpt.SET_MUTE_ON_CAN, (bybuf[4] & 255) + "");
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
                return true;
            }
        } else if ((bybuf[3] & 255) == 3) {
            boolean recordBoolean = mApp.getProvider().getRecordBoolean(SysProviderOpt.SYS_ORIGINAL_WITH_AMP, false);
            boolean z = (bybuf[4] & 255) > 0;
            if (recordBoolean != z) {
                mApp.getProvider().updateRecord(SysProviderOpt.SYS_ORIGINAL_WITH_AMP, z ? AtmosphereMainActivity.FRAGMENT_HOME_PAGE : AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
                PowerManager powerManager = (PowerManager) mApp.getSystemService("power");
                if (powerManager != null) {
                    powerManager.reboot("重启");
                }
                return true;
            }
        }
        return false;
    }

    private void onBTPhoneBookKeyEvt(byte[] bybuf) {
        int i = bybuf[3] & 255;
        int i2 = this.phoneMenuPos;
        int i3 = this.phoneMenuPosIndex;
        int i4 = this.phoneShowPageIndex;
        int i5 = this.mBTConnectState;
        Vector<PlayTrack> vector = this.curPhoneMenuShow;
        int i6 = 4;
        int i7 = 0;
        if (i == 0) {
            if (this.isShowSpeaking) {
                if (i5 == 4) {
                    this.isKeyOn = false;
                } else if (i5 == 5) {
                    this.isKeyOn = !this.isKeyOn;
                } else if (i5 == 6) {
                    this.isKeyOn = false;
                } else {
                    this.isKeyOn = false;
                }
                SendCmdLstToCanbus(getSpeakingByteToSend());
                return;
            }
            int i8 = i2 - 1;
            int i9 = i3 - 1;
            if (i9 < 0) {
                return;
            }
            if (vector.size() < 5) {
                if (i8 < 0) {
                    i8 = 0;
                }
                byte[] totalTrakToBytes = getTotalTrakToBytes(i9);
                SendCmdLstToCanbus(new byte[]{15, 3, (byte) i8, totalTrakToBytes[0], totalTrakToBytes[1]});
            } else {
                if (i8 < 0) {
                    SendCmdLstToCanbus(getSendBeyondTrack(i9, 0, 16, vector));
                } else {
                    byte[] totalTrakToBytes2 = getTotalTrakToBytes(i9);
                    SendCmdLstToCanbus(new byte[]{15, 3, (byte) i8, totalTrakToBytes2[0], totalTrakToBytes2[1]});
                }
                this.phoneMenuPos = i7;
                this.phoneMenuPosIndex = i9;
                return;
            }
            i7 = i8;
            this.phoneMenuPos = i7;
            this.phoneMenuPosIndex = i9;
            return;
        }
        if (i == 1) {
            if (this.isShowSpeaking) {
                if (i5 == 4) {
                    this.isKeyOn = false;
                } else if (i5 == 5) {
                    this.isKeyOn = !this.isKeyOn;
                } else if (i5 == 6) {
                    this.isKeyOn = false;
                } else {
                    this.isKeyOn = false;
                }
                SendCmdLstToCanbus(getSpeakingByteToSend());
                return;
            }
            int size = i2 + 1;
            int i10 = i3 + 1;
            if (i10 > vector.size() - 1) {
                vector.size();
                return;
            }
            if (vector.size() < 5) {
                if (size > vector.size() - 1) {
                    size = vector.size() - 1;
                }
                byte[] totalTrakToBytes3 = getTotalTrakToBytes(i10);
                SendCmdLstToCanbus(new byte[]{15, 3, (byte) size, totalTrakToBytes3[0], totalTrakToBytes3[1]});
            } else {
                if (size > 4) {
                    SendCmdLstToCanbus(getSendBeyondTrack(i10, 4, 16, vector));
                } else {
                    byte[] totalTrakToBytes4 = getTotalTrakToBytes(i10);
                    SendCmdLstToCanbus(new byte[]{15, 3, (byte) size, totalTrakToBytes4[0], totalTrakToBytes4[1]});
                }
                this.phoneMenuPos = i6;
                this.phoneMenuPosIndex = i10;
                return;
            }
            i6 = size;
            this.phoneMenuPos = i6;
            this.phoneMenuPosIndex = i10;
            return;
        }
        if (i != 2) {
            if (i == 3) {
                sendBTPhoneMenu();
                return;
            }
            if (i == 4) {
                sendBTCurrentState();
                return;
            } else {
                if (i != 5) {
                    return;
                }
                if (i4 != -1) {
                    sendBTPhoneMenu();
                    return;
                } else {
                    sendBTCurrentState();
                    return;
                }
            }
        }
        if (this.isShowSpeaking) {
            if (i5 == 4) {
                this.isKeyOn = false;
            } else if (i5 != 5) {
                if (i5 == 6) {
                    this.isKeyOn = false;
                } else {
                    this.isKeyOn = false;
                }
            }
            if (this.isKeyOn) {
                sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 23);
                return;
            } else {
                sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 22);
                return;
            }
        }
        if (i4 == -1) {
            setupSubShow(i2);
            return;
        }
        String str = null;
        if (i4 == 0) {
            str = this.phoneBooks.get(i3).mPhoneNum;
        } else if (i4 == 1) {
            str = this.dialedList.get(i3).num;
        } else if (i4 == 2) {
            str = this.pickedUpList.get(i3).num;
        } else if (i4 == 3) {
            str = this.missedList.get(i3).num;
        }
        if (str != null) {
            onPhoneBookMenuSelect(str, i3);
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void whatCanDoorEvt() {
        Intent intent = new Intent(EventUtils.ACCORD_DOOR_INFO);
        intent.putExtra(EventUtils.CAR_DOOR_DATA, mbyDoorData);
        sendBroadcastAsUser(intent, UserHandle.ALL);
        SendCmdLstToCanbus(new byte[]{-112, 1, 33});
        SendCmdLstToCanbus(new byte[]{-112, 1, 3});
        SendCmdLstToCanbus(new byte[]{-112, 1, 4});
        SendCmdLstToCanbus(new byte[]{-112, 1, 5});
        this.mHandler.removeMessages(4146);
        this.mHandler.sendEmptyMessageDelayed(4146, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setupSubShow(int phoneMenuPos) {
        try {
            if (phoneMenuPos == 0) {
                sendBTPhoneBookList();
            } else if (phoneMenuPos == 1) {
                sendBTPhoneDialList();
            } else if (phoneMenuPos == 2) {
                sendBTPhonePickedUpList();
            } else if (phoneMenuPos == 3) {
                sendBTPhoneMissedUpList();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void onPhoneBookMenuSelect(String curSelectStr, int phoneMenuPosIndex) {
        notifyPhoneListSelect(curSelectStr, phoneMenuPosIndex);
    }

    private void notifyPhoneListSelect(String curSelectStr, int phoneMenuPosIndex) {
        OnPhoneListSelectListener onPhoneListSelectListener = this.onPhoneListSelectListener;
        if (onPhoneListSelectListener != null) {
            try {
                onPhoneListSelectListener.onSelected(curSelectStr, phoneMenuPosIndex);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    private void sendBTPhoneMenu() {
        this.phoneMenuPos = 0;
        this.phoneMenuPosIndex = 0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PlayTrack(getString(R.string.jly_phone_book), 0));
        arrayList.add(new PlayTrack(getString(R.string.jly_Dialed), 1));
        arrayList.add(new PlayTrack(getString(R.string.jly_Received_call), 2));
        arrayList.add(new PlayTrack(getString(R.string.jly_Missed_call), 3));
        arrayList.add(new PlayTrack("", 4));
        sendBTPhoneBookData(getString(R.string.jly_phone), arrayList);
        this.phoneShowPageIndex = -1;
        setCurPhoneMenu();
    }

    private void sendBTPhoneBookList() {
        this.phoneMenuPos = 0;
        this.phoneMenuPosIndex = 0;
        this.phoneShowPageIndex = 0;
        setCurPhoneMenu();
        sendBTPhoneBookData(getString(R.string.jly_phone_book), getSendPhoneListTrack());
    }

    private void setCurPhoneMenu() {
        int i = this.phoneShowPageIndex;
        Vector<PhoneBook> vector = this.phoneBooks;
        Vector<CallRec> vector2 = this.dialedList;
        Vector<CallRec> vector3 = this.pickedUpList;
        Vector<CallRec> vector4 = this.missedList;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (i == 0) {
            while (i2 < vector.size()) {
                PhoneBook phoneBook = vector.get(i2);
                if (TextUtils.isEmpty(phoneBook.mPhoneName)) {
                    arrayList.add(new PlayTrack(phoneBook.mPhoneNum, i2));
                } else {
                    arrayList.add(new PlayTrack(phoneBook.mPhoneName, i2));
                }
                i2++;
            }
        } else if (i == 1) {
            while (i2 < vector2.size()) {
                CallRec callRec = vector2.get(i2);
                if (TextUtils.isEmpty(callRec.name)) {
                    arrayList.add(new PlayTrack(callRec.num, i2));
                } else {
                    arrayList.add(new PlayTrack(callRec.name, i2));
                }
                i2++;
            }
        } else if (i == 2) {
            while (i2 < vector3.size()) {
                CallRec callRec2 = vector3.get(i2);
                if (TextUtils.isEmpty(callRec2.name)) {
                    arrayList.add(new PlayTrack(callRec2.num, i2));
                } else {
                    arrayList.add(new PlayTrack(callRec2.name, i2));
                }
                i2++;
            }
        } else if (i == 3) {
            while (i2 < vector4.size()) {
                CallRec callRec3 = vector4.get(i2);
                if (TextUtils.isEmpty(callRec3.name)) {
                    arrayList.add(new PlayTrack(callRec3.num, i2));
                } else {
                    arrayList.add(new PlayTrack(callRec3.name, i2));
                }
                i2++;
            }
        } else {
            arrayList.add(new PlayTrack(getString(R.string.jly_phone_book), 0));
            arrayList.add(new PlayTrack(getString(R.string.jly_Dialed), 1));
            arrayList.add(new PlayTrack(getString(R.string.jly_Received_call), 2));
            arrayList.add(new PlayTrack(getString(R.string.jly_Missed_call), 3));
        }
        this.curPhoneMenuShow = new Vector<>(arrayList);
    }

    private void sendBTPhoneDialList() {
        this.phoneMenuPos = 0;
        this.phoneMenuPosIndex = 0;
        if (this.dialedList.size() == 0) {
            initCallListData();
        }
        this.phoneShowPageIndex = 1;
        setCurPhoneMenu();
        sendBTPhoneBookData(getString(R.string.jly_Dialed), getSendPhoneListTrack());
    }

    private void sendBTPhonePickedUpList() {
        this.phoneMenuPos = 0;
        this.phoneMenuPosIndex = 0;
        if (this.pickedUpList.size() == 0) {
            initCallListData();
        }
        this.phoneShowPageIndex = 2;
        setCurPhoneMenu();
        sendBTPhoneBookData(getString(R.string.jly_Received_call), getSendPhoneListTrack());
    }

    private void sendBTPhoneMissedUpList() {
        this.phoneMenuPos = 0;
        this.phoneMenuPosIndex = 0;
        if (this.missedList.size() == 0) {
            initCallListData();
        }
        this.phoneShowPageIndex = 3;
        setCurPhoneMenu();
        sendBTPhoneBookData(getString(R.string.jly_Missed_call), getSendPhoneListTrack());
    }

    private List<PlayTrack> getSendPhoneListTrack() {
        int i = this.phoneMenuPosIndex;
        Vector<PlayTrack> vector = this.curPhoneMenuShow;
        String str = vector.size() > 0 ? vector.get(i).title : null;
        String str2 = vector.size() > 1 ? vector.get(i + 1).title : null;
        String str3 = vector.size() > 2 ? vector.get(i + 2).title : null;
        String str4 = vector.size() > 3 ? vector.get(i + 3).title : null;
        String str5 = vector.size() > 4 ? vector.get(i + 4).title : null;
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(new PlayTrack(str, 0));
        }
        if (str != null) {
            arrayList.add(new PlayTrack(str2, 1));
        }
        if (str != null) {
            arrayList.add(new PlayTrack(str3, 2));
        }
        if (str != null) {
            arrayList.add(new PlayTrack(str4, 3));
        }
        if (str != null) {
            arrayList.add(new PlayTrack(str5, 4));
        }
        return arrayList;
    }

    private void sendBTCurrentState() {
        GetMediaInformThread getMediaInformThread = this.mMediaInformThread;
        if (getMediaInformThread != null) {
            getMediaInformThread.addGetEvt(new GetMediaInformThread.OnGetMediaEvt() { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.4
                @Override // com.szchoiceway.canbus.jly.sevice.JLYPorscheService.GetMediaInformThread.OnGetMediaEvt
                public void get() {
                    JLYPorscheService.this.SendCmdLstToCanbus(JLYPorscheService.this.getBtCurStateSendByte());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] getBtCurStateSendByte() {
        boolean z = this.isBTConnect;
        LinkedList<Byte> linkedList = new LinkedList<>();
        int iAddToList = addToList(new byte[]{(byte) (z ? BIT_ON(100, 7) : BIT_OFF(100, 7))}, linkedList, addToList(new byte[]{0}, linkedList, addToList(new byte[]{13}, linkedList, 0, 1), 1), 1);
        String bTDeviceName = getBTDeviceName();
        if (TextUtils.isEmpty(bTDeviceName)) {
            bTDeviceName = "";
        }
        int iAddToList2 = addToList(bTDeviceName, linkedList, iAddToList, 25);
        String bTConnectDeviceName = getBTConnectDeviceName();
        addToList(TextUtils.isEmpty(bTConnectDeviceName) ? "" : bTConnectDeviceName, linkedList, iAddToList2, 25);
        int size = linkedList.size();
        byte[] bArr = new byte[size];
        byte size2 = (byte) (linkedList.size() - 2);
        for (int i = 0; i < size; i++) {
            if (i == 1) {
                bArr[i] = size2;
            } else {
                bArr[i] = linkedList.get(i).byteValue();
            }
        }
        return bArr;
    }

    private String getBTDeviceName() {
        OnPhoneListSelectListener onPhoneListSelectListener = this.onPhoneListSelectListener;
        if (onPhoneListSelectListener != null) {
            try {
                return onPhoneListSelectListener.getBTDeviceName();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    private String getBTConnectDeviceName() {
        OnPhoneListSelectListener onPhoneListSelectListener = this.onPhoneListSelectListener;
        if (onPhoneListSelectListener != null) {
            try {
                return onPhoneListSelectListener.getPhoneNum();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    private void sendBTPhoneBookData(final String title, final List<PlayTrack> stringsToSend) {
        GetMediaInformThread getMediaInformThread = this.mMediaInformThread;
        if (getMediaInformThread != null) {
            getMediaInformThread.addGetEvt(new GetMediaInformThread.OnGetMediaEvt() { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.5
                @Override // com.szchoiceway.canbus.jly.sevice.JLYPorscheService.GetMediaInformThread.OnGetMediaEvt
                public void get() {
                    JLYPorscheService.this.SendCmdLstToCanbus(JLYPorscheService.this.getSendPhoneList(title, stringsToSend));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] getSendPhoneList(String title, List<PlayTrack> strToSend) {
        Vector<PhoneBook> vector = this.phoneBooks;
        int i = this.phoneMenuPos;
        int i2 = this.phoneMenuPosIndex;
        LinkedList<Byte> linkedList = new LinkedList<>();
        int iAddToList = addToList(new byte[]{0}, linkedList, addToList(new byte[]{12}, linkedList, 0, 1), 1);
        byte[] totalTrakToBytes = getTotalTrakToBytes(vector.size());
        int iAddToList2 = addToList(totalTrakToBytes, linkedList, iAddToList, totalTrakToBytes.length);
        byte[] totalTrakToBytes2 = getTotalTrakToBytes(i2);
        int iAddToList3 = addToList(title, linkedList, addToList(new byte[]{0}, linkedList, addToList(new byte[]{(byte) (strToSend.size() << 5)}, linkedList, addToList(new byte[]{(byte) i}, linkedList, addToList(totalTrakToBytes2, linkedList, iAddToList2, totalTrakToBytes2.length), 1), 1), 1), 25);
        for (int i3 = 0; i3 < strToSend.size(); i3++) {
            iAddToList3 = addToList(strToSend.get(i3).title, linkedList, iAddToList3, 25);
        }
        int size = linkedList.size();
        byte[] bArr = new byte[size];
        byte size2 = (byte) (linkedList.size() - 2);
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 1) {
                bArr[i4] = size2;
            } else {
                bArr[i4] = linkedList.get(i4).byteValue();
            }
        }
        return bArr;
    }

    private void syncCanTime(byte[] bybuf) {
        Log.e(TAG, "======syncCanTime====" + EventUtils.bytesToHexString(bybuf));
    }

    private void onMediaListKeyEvt(byte[] bybuf) {
        int i = bybuf[3] & 255;
        int size = this.mPos;
        int i2 = this.mPosIndex;
        Vector<PlayTrack> vector = this.mMediaList;
        if (i == 0) {
            int i3 = i2 - 1;
            if (i3 < 0) {
                return;
            }
            if (vector.size() < 5) {
                size--;
                if (size < 0) {
                    size = 0;
                }
                byte[] totalTrakToBytes = getTotalTrakToBytes(i3);
                SendCmdLstToCanbus(new byte[]{8, 3, (byte) size, totalTrakToBytes[0], totalTrakToBytes[1]});
            } else {
                int i4 = i3 - 2;
                if (size > 2) {
                    size--;
                    byte[] totalTrakToBytes2 = getTotalTrakToBytes(i3);
                    SendCmdLstToCanbus(new byte[]{8, 3, (byte) size, totalTrakToBytes2[0], totalTrakToBytes2[1]});
                } else if (i4 < 0) {
                    size--;
                    if (size < 0) {
                        size = 0;
                    }
                    byte[] totalTrakToBytes3 = getTotalTrakToBytes(i3);
                    SendCmdLstToCanbus(new byte[]{8, 3, (byte) size, totalTrakToBytes3[0], totalTrakToBytes3[1]});
                } else {
                    SendCmdLstToCanbus(getSendBeyondTrack(i4, size, 9, vector));
                }
            }
            this.mPos = size;
            this.mPosIndex = i3;
            return;
        }
        if (i != 1) {
            if (i == 2) {
                if (i2 >= 0 && vector.size() != 0) {
                    notifyMediaListSelect(vector.get(i2).title, i2);
                    return;
                }
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                this.reQuesrFromCan = true;
                getMediaInformDelay();
                return;
            }
            Log.e(TAG, "==MEDIA_REQUEST_MEDIA_LIST=======");
            try {
                if (mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_MOVIE.getIntValue() || mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_MUSIC.getIntValue() || mApp.getEvtService().getValidMode() == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
                    sendMediaList();
                    return;
                }
                return;
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            }
        }
        int i5 = i2 + 1;
        if (i5 > vector.size() - 1) {
            vector.size();
            return;
        }
        if (vector.size() < 5) {
            size++;
            if (size > vector.size() - 1) {
                size = vector.size() - 1;
            }
            byte[] totalTrakToBytes4 = getTotalTrakToBytes(i5);
            SendCmdLstToCanbus(new byte[]{8, 3, (byte) size, totalTrakToBytes4[0], totalTrakToBytes4[1]});
        } else {
            int i6 = i5 + 2;
            if (size < 2) {
                size++;
                byte[] totalTrakToBytes5 = getTotalTrakToBytes(i5);
                SendCmdLstToCanbus(new byte[]{8, 3, (byte) size, totalTrakToBytes5[0], totalTrakToBytes5[1]});
            } else if (i6 > vector.size() - 1) {
                size++;
                if (size > 4) {
                    size = 4;
                }
                byte[] totalTrakToBytes6 = getTotalTrakToBytes(i5);
                SendCmdLstToCanbus(new byte[]{8, 3, (byte) size, totalTrakToBytes6[0], totalTrakToBytes6[1]});
            } else {
                SendCmdLstToCanbus(getSendBeyondTrack(i6, size, 9, vector));
            }
        }
        this.mPos = size;
        this.mPosIndex = i5;
    }

    private void notifyMediaListSelect(String strPlaySelect, int posIndex) {
        LinkedList linkedList = new LinkedList(this.onMediaListSelectListeners.values());
        for (int i = 0; i < linkedList.size(); i++) {
            OnMediaListSelectListener onMediaListSelectListener = (OnMediaListSelectListener) linkedList.get(i);
            if (onMediaListSelectListener != null) {
                try {
                    onMediaListSelectListener.onSelected(strPlaySelect, posIndex);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private byte[] getSendBeyondTrack(int mPosIndex, int mPos, int id, Vector<PlayTrack> mMediaList) {
        String str = mMediaList.get(mPosIndex).title;
        int i = mMediaList.get(mPosIndex).id;
        Log.e(TAG, "====strBeyondTrack==========");
        Log.e(TAG, "====strBeyondTrack==========");
        LinkedList<Byte> linkedList = new LinkedList<>();
        int iAddToList = addToList(new byte[]{(byte) (i == this.mCurPlayIndex ? BIT_ON(mPos, 7) : BIT_OFF(mPos, 7))}, linkedList, addToList(new byte[]{0}, linkedList, addToList(new byte[]{(byte) id}, linkedList, 0, 1), 1), 1);
        byte[] totalTrakToBytes = getTotalTrakToBytes(mPosIndex);
        addToList(str, linkedList, addToList(totalTrakToBytes, linkedList, iAddToList, totalTrakToBytes.length), 20);
        int size = linkedList.size();
        byte[] bArr = new byte[size];
        byte size2 = (byte) (linkedList.size() - 2);
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 == 1) {
                bArr[i2] = size2;
            } else {
                bArr[i2] = linkedList.get(i2).byteValue();
            }
        }
        return bArr;
    }

    private void sendMediaList() {
        GetMediaInformThread getMediaInformThread = this.mMediaInformThread;
        if (getMediaInformThread != null) {
            getMediaInformThread.addGetEvt(new GetMediaInformThread.OnGetMediaEvt() { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.6
                private void formatTacks(List<String> listToSend) {
                }

                @Override // com.szchoiceway.canbus.jly.sevice.JLYPorscheService.GetMediaInformThread.OnGetMediaEvt
                public void get() {
                    JLYPorscheService jLYPorscheService = JLYPorscheService.this;
                    jLYPorscheService.mPosIndex = jLYPorscheService.mCurPlayIndex;
                    JLYPorscheService.this.SendCmdLstToCanbus(getSendMediaList(getStringsToSend()));
                }

                /* JADX WARN: Code duplicated, block: B:23:0x006a A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:24:0x006b  */
                /* JADX WARN: Code duplicated, block: B:27:0x0076 A[LOOP:0: B:25:0x0070->B:27:0x0076, LOOP_END] */
                private Vector<PlayTrack> getStringsToSend() {
                    int size;
                    List<PlayTrack> listSubList;
                    Vector<PlayTrack> vector = JLYPorscheService.this.mMediaList;
                    int i = JLYPorscheService.this.mCurPlayIndex;
                    int iMax = Math.max(i - 2, 0);
                    int iMin = Math.min(i + 2, vector.size() - 1);
                    if ((vector.size() > 4 && i == 1) || (vector.size() > 4 && i == 0)) {
                        iMin = 4;
                    }
                    if (vector.size() > 4 && i == vector.size() - 2) {
                        size = vector.size();
                    } else {
                        if (vector.size() > 4 && i == vector.size() - 1) {
                            size = vector.size();
                        }
                        JLYPorscheService.this.mPos = Math.max(i - iMax, 0);
                        if (vector.size() == 0) {
                            return vector;
                        }
                        listSubList = vector.subList(iMax, iMin + 1);
                        for (int i2 = 0; i2 < listSubList.size(); i2++) {
                            Log.e(JLYPorscheService.TAG, "====s========" + listSubList.get(i2).title);
                        }
                        return new Vector<>(listSubList);
                    }
                    iMax = size - 5;
                    JLYPorscheService.this.mPos = Math.max(i - iMax, 0);
                    if (vector.size() == 0) {
                        return vector;
                    }
                    listSubList = vector.subList(iMax, iMin + 1);
                    while (i2 < listSubList.size()) {
                        Log.e(JLYPorscheService.TAG, "====s========" + listSubList.get(i2).title);
                    }
                    return new Vector<>(listSubList);
                }

                private byte[] getSendMediaList(List<PlayTrack> strToSend) {
                    LinkedList linkedList = new LinkedList();
                    int i = JLYPorscheService.this.mPosIndex;
                    int i2 = JLYPorscheService.this.mCurMode;
                    Vector vector = JLYPorscheService.this.mMediaList;
                    int iAddToList = JLYPorscheService.this.addToList(new byte[]{0}, (LinkedList<Byte>) linkedList, JLYPorscheService.this.addToList(new byte[]{4}, (LinkedList<Byte>) linkedList, 0, 1), 1);
                    byte[] totalTrakToBytes = JLYPorscheService.this.getTotalTrakToBytes(vector.size());
                    int iAddToList2 = JLYPorscheService.this.addToList(totalTrakToBytes, (LinkedList<Byte>) linkedList, iAddToList, totalTrakToBytes.length);
                    byte[] totalTrakToBytes2 = JLYPorscheService.this.getTotalTrakToBytes(i);
                    int iAddToList3 = JLYPorscheService.this.addToList(new byte[]{(byte) JLYPorscheService.this.mPos}, (LinkedList<Byte>) linkedList, JLYPorscheService.this.addToList(totalTrakToBytes2, (LinkedList<Byte>) linkedList, iAddToList2, totalTrakToBytes2.length), 1);
                    int size = strToSend.size() << 5;
                    getCurPlayState(strToSend, size);
                    int iAddToList4 = JLYPorscheService.this.addToList(MediaModeStr.values()[i2].name(), (LinkedList<Byte>) linkedList, JLYPorscheService.this.addToList(new byte[]{(byte) size}, (LinkedList<Byte>) linkedList, iAddToList3, 1), 20);
                    Iterator<PlayTrack> it = strToSend.iterator();
                    while (it.hasNext()) {
                        iAddToList4 = JLYPorscheService.this.addToList(it.next().title, (LinkedList<Byte>) linkedList, iAddToList4, 25);
                    }
                    int size2 = linkedList.size();
                    byte[] bArr = new byte[size2];
                    byte size3 = (byte) (linkedList.size() - 2);
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (i3 == 1) {
                            bArr[i3] = size3;
                        } else {
                            bArr[i3] = ((Byte) linkedList.get(i3)).byteValue();
                        }
                    }
                    return bArr;
                }

                private void getCurPlayState(List<PlayTrack> list, int playState) {
                    int i = 0;
                    while (true) {
                        if (i >= list.size()) {
                            Log.e(JLYPorscheService.TAG, "==== playState========" + EventUtils.bytesToHexString(new byte[]{(byte) playState}));
                            return;
                        } else {
                            playState = list.get(i).id == JLYPorscheService.this.mCurPlayIndex ? BaseCanService.BIT_ON(playState, i) : BaseCanService.BIT_OFF(playState, 0);
                            i++;
                        }
                    }
                }
            });
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void OnHandleCanKeyCmd(byte[] bydata) {
        Log.i(TAG, "OnHandleCanKeyCmd: " + EventUtils.bytesToHexString(bydata));
        if (bydata[4] == 1) {
            iCAN_RECE_BUTTON_FLAG = 0;
            receive_can_key_time = 0;
            if (bydata[3] != 0) {
                iCanCar_button = bydata[3] & 255;
                Log.i(TAG, "iCanCar_button == " + iCanCar_button);
                iCAN_RECE_BUTTON_FLAG = 1;
            }
        } else if (bydata[4] == 0) {
            receive_can_key_time = 0;
            if (iCAN_RECE_BUTTON_FLAG == 1) {
                iCAN_RECE_BUTTON_FLAG = 0;
                onCanKeyChange();
            }
        } else if (bydata[4] == 2) {
            iCAN_RECE_BUTTON_FLAG = 0;
            iCanCar_button = bydata[3] & 255;
            onCanKeyChange();
        }
        if (iCAN_RECE_BUTTON_FLAG != 0 || g_byKeyVal == 0) {
            return;
        }
        Log.i(TAG, "Can key Num == " + g_byKeyVal);
        if (mApp != null) {
            sendBroadcastCanKeyExtra(mApp.getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", g_byKeyVal);
        }
        g_byKeyVal = 0;
    }

    private void onCanKeyChange() {
        if (iCanCar_button <= 255) {
            g_byKeyVal = iCanCar_button;
            iCanCar_button = 0;
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void OnStartActivity() {
        Log.i(TAG, "OnStartActivity");
        showWin();
    }

    private void showWin() {
        EventUtils.startActivityIfNotRuning(this, "com.frank.canbus.ui", "com.frank.canbus.ui.MainActivity");
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        GetMediaInformThread getMediaInformThread = this.mMediaInformThread;
        if (getMediaInformThread != null) {
            getMediaInformThread.shutDown();
            this.mMediaInformThread = null;
        }
        if (this.mContentObserver != null) {
            getContentResolver().unregisterContentObserver(this.mContentObserver);
            this.mContentObserver = null;
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void sendSysRTCTimerToCan() {
        byte[] bArr = {50, 7, 1, 0, 0, 0, 0, 0, 0};
        Calendar calendar = Calendar.getInstance();
        bArr[2] = getYear(calendar);
        bArr[3] = (byte) (((byte) calendar.get(2)) + 1);
        bArr[4] = (byte) calendar.get(5);
        bArr[5] = (byte) calendar.get(11);
        bArr[6] = (byte) calendar.get(12);
        bArr[7] = (byte) calendar.get(13);
        bArr[8] = (byte) getAMPM(calendar);
        SendCmdLstToCanbus(bArr);
    }

    private int getAMPM(Calendar calendar) {
        return !DateFormat.is24HourFormat(this) ? 1 : 0;
    }

    private byte getYear(Calendar c) {
        int i = c.get(1);
        return (byte) (i >= 2000 ? i - 2000 : 0);
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void SendRadioInfo(int iMode) {
        Log.e(TAG, "====SendRadioInfo=====" + iMode);
        if (this.mCurMode == iMode) {
            return;
        }
        this.mCurMode = iMode;
        SendCmdLstToCanbus(new byte[]{10, 1, 0});
        SendCmdLstToCanbus(new byte[]{28, 1, 0});
    }

    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    private void getMediaInformDelay() {
        GetMediaInformThread getMediaInformThread = this.mMediaInformThread;
        if (getMediaInformThread != null) {
            getMediaInformThread.addGetEvt(new GetMediaInformThread.OnGetMediaEvt() { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.7
                @Override // com.szchoiceway.canbus.jly.sevice.JLYPorscheService.GetMediaInformThread.OnGetMediaEvt
                public void get() {
                    int size;
                    int i;
                    try {
                        if (BaseCanService.mApp == null || BaseCanService.mApp.getEvtService() == null) {
                            return;
                        }
                        String str = "";
                        if (BaseCanService.mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_NONE.getIntValue() && BaseCanService.mApp.getEvtService().getValidMode() != EventUtils.eSrcMode.SRC_NULL.getIntValue()) {
                            String strTrim = BaseCanService.mApp.getEvtService().getValidModeTitleInfor().trim();
                            String strTrim2 = BaseCanService.mApp.getEvtService().getValidModeOtherInfor().trim();
                            if (TextUtils.isEmpty(strTrim)) {
                                strTrim = "";
                            }
                            if (!TextUtils.isEmpty(strTrim2)) {
                                str = strTrim2;
                            }
                            if (JLYPorscheService.this.mMediaList != null) {
                                size = JLYPorscheService.this.mMediaList.size();
                                i = JLYPorscheService.this.mCurPlayIndex;
                            } else {
                                size = 0;
                                i = 0;
                            }
                            byte[] curMediaInformToSendCan = getCurMediaInformToSendCan(strTrim, str, size, i);
                            if (!Arrays.equals(curMediaInformToSendCan, JLYPorscheService.this.lastMediaCurBytes) || JLYPorscheService.this.reQuesrFromCan) {
                                JLYPorscheService.this.lastMediaCurBytes = curMediaInformToSendCan;
                                JLYPorscheService.this.SendCmdLstToCanbus(curMediaInformToSendCan);
                                JLYPorscheService.this.reQuesrFromCan = false;
                                return;
                            }
                            return;
                        }
                        JLYPorscheService.this.SendCmdLstToCanbus(getCurMediaInformToSendCan("PORSCHE PLUS", "", 0, 0));
                    } catch (RemoteException e) {
                        Log.i(JLYPorscheService.TAG, "********RemoteException" + e.getMessage());
                        e.printStackTrace();
                    }
                }

                private byte[] getCurMediaInformToSendCan(String strTmp, String strTmpOther, int totalTrack, int curTrack) {
                    LinkedList linkedList = new LinkedList();
                    int iAddToList = JLYPorscheService.this.addToList(new byte[]{0}, (LinkedList<Byte>) linkedList, JLYPorscheService.this.addToList(new byte[]{3}, (LinkedList<Byte>) linkedList, 0, 1), 1);
                    byte[] totalTrakToBytes = JLYPorscheService.this.getTotalTrakToBytes(totalTrack);
                    int iAddToList2 = JLYPorscheService.this.addToList(totalTrakToBytes, (LinkedList<Byte>) linkedList, iAddToList, totalTrakToBytes.length);
                    byte[] totalTrakToBytes2 = JLYPorscheService.this.getTotalTrakToBytes(curTrack);
                    JLYPorscheService.this.addToList(strTmpOther, (LinkedList<Byte>) linkedList, JLYPorscheService.this.addToList(strTmp, (LinkedList<Byte>) linkedList, JLYPorscheService.this.addToList(totalTrakToBytes2, (LinkedList<Byte>) linkedList, iAddToList2, totalTrakToBytes2.length), 20), 20);
                    int size = linkedList.size();
                    byte[] bArr = new byte[size];
                    byte size2 = (byte) (linkedList.size() - 2);
                    for (int i = 0; i < size; i++) {
                        if (i == 1) {
                            bArr[i] = size2;
                        } else {
                            bArr[i] = ((Byte) linkedList.get(i)).byteValue();
                        }
                    }
                    return bArr;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] getTotalTrakToBytes(int totalTrack) {
        byte[] bArrIntToBytes2 = intToBytes2(totalTrack);
        return new byte[]{bArrIntToBytes2[2], bArrIntToBytes2[3]};
    }

    public byte[] intToBytes2(int n) {
        byte[] bArr = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr[i] = (byte) (n >> (24 - (i * 8)));
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int addToList(String strTmp, LinkedList<Byte> bytes, int addIndex, int maxLen) {
        if (!TextUtils.isEmpty(strTmp)) {
            if (strTmp.length() > maxLen) {
                strTmp = strTmp.substring(0, maxLen);
            }
            byte[] bytes2 = strTmp.getBytes(StandardCharsets.UTF_8);
            bytes.add(addIndex, Byte.valueOf((byte) bytes2.length));
            int i = addIndex + 1;
            for (byte b : bytes2) {
                bytes.add(i, Byte.valueOf(b));
                i++;
            }
            return i;
        }
        bytes.add((byte) 0);
        return addIndex + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int addToList(byte[] bytes, LinkedList<Byte> list, int addIndex, int maxLen) {
        if (bytes != null && bytes.length > 0) {
            int length = bytes.length;
            if (length <= maxLen) {
                maxLen = length;
            }
            for (int i = 0; i < maxLen; i++) {
                list.add(addIndex, Byte.valueOf(bytes[i]));
                addIndex++;
            }
        }
        return addIndex;
    }

    private static final class GetMediaInformThread extends Thread {
        private static final String TAG = "GetMediaInformThread";
        private boolean mExit;
        private LinkedList<OnGetMediaEvt> mMediaGetEvt = new LinkedList<>();

        private interface OnGetMediaEvt {
            void get();
        }

        GetMediaInformThread(JLYPorscheService service) {
            new WeakReference(service);
        }

        void shutDown() {
            this.mExit = true;
            synchronized (this) {
                notifyAll();
            }
        }

        void addGetEvt(OnGetMediaEvt onGetMediaEvt) {
            synchronized (this) {
                this.mMediaGetEvt.add(onGetMediaEvt);
                notifyAll();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!this.mExit) {
                try {
                    synchronized (this) {
                        if (this.mMediaGetEvt.size() == 0) {
                            wait();
                        } else if (this.mExit) {
                            return;
                        }
                        while (this.mMediaGetEvt.size() > 0) {
                            synchronized (this) {
                                OnGetMediaEvt first = this.mMediaGetEvt.getFirst();
                                this.mMediaGetEvt.removeFirst();
                                if (first != null) {
                                    first.get();
                                }
                            }
                        }
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void AddRegisterAction(IntentFilter intent) {
        super.AddRegisterAction(intent);
        intent.addAction(EventUtils.MCU_MSG_BACKCAR_START_EVT);
        intent.addAction(EventUtils.MCU_MSG_BACKCAR_END_EVT);
        intent.addAction(EventUtils.ACTION_HOST_MCU_BUTTON_KEY);
        intent.addAction(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT);
    }

    public static class PlayTrack {
        public int id;
        public String title;

        public PlayTrack(String title, int id) {
            this.title = title;
            this.id = id;
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void onBroCastReceiver(String action, Intent intent) {
        if (action.equals(EventUtils.ACTION_ACC_SLEEP_STATUS_EVT)) {
            if (intent.getIntExtra("ACC_Status", -1) == 1) {
                this.setupRun.run();
                return;
            }
            return;
        }
        if (action.equals(EventUtils.MCU_MSG_BACKCAR_START_EVT)) {
            startBackcarEvt(true);
            return;
        }
        if (action.equals(EventUtils.MCU_MSG_BACKCAR_END_EVT)) {
            startBackcarEvt(false);
            return;
        }
        if (action.equals(EventUtils.ACTION_HOST_MCU_BUTTON_KEY)) {
            int intExtra = intent.getIntExtra(EventUtils.EXTRA_HOST_KEY, 0);
            int intExtra2 = intent.getIntExtra(EventUtils.EXTRA_HOST_MAIN_VOL, -1);
            byte byteExtra = intent.getByteExtra(EventUtils.EXTRA_HOST_STATUS_KEY, (byte) 0);
            Log.i(TAG, "iKey ikeyState = " + intExtra + " | " + ((int) byteExtra));
            Log.i(TAG, "iKey ikeyState = " + intExtra + " | " + intExtra2);
            if (intExtra2 != -1) {
                SendCmdLstToCanbus(new byte[]{11, 2, 0, (byte) intExtra2});
            }
            if (byteExtra == 1 || byteExtra == 2) {
                if (intExtra == 2) {
                    SendCmdLstToCanbus(new byte[]{11, 2, 10, 1});
                } else if (intExtra == 3) {
                    SendCmdLstToCanbus(new byte[]{11, 2, 10, 2});
                } else if (intExtra == 4) {
                    SendCmdLstToCanbus(new byte[]{11, 2, 11, -1});
                }
            }
        }
    }

    private void startBackcarEvt(boolean isBackcar) {
        Log.e(TAG, "startBackcarEvt" + isBackcar);
        if (isBackcar) {
            SendCmdLstToCanbus(new byte[]{-112, 1, 34});
            SendCmdLstToCanbus(new byte[]{-112, 1, 35});
            SendCmdLstToCanbus(new byte[]{-112, 1, 38});
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public boolean checkSum(byte[] byData) {
        if (DebugLog.prnLog) {
            return true;
        }
        return super.checkSum(byData);
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void OnHandleCanBackRadarInfoCmd(byte[] bydata) {
        int i = (int) (((double) (bydata[3] & 255)) / 18.6d);
        if ((bydata[3] & 255) > 149) {
            i = 8;
        }
        if ((bydata[3] & 255) >= 102 && (bydata[3] & 255) <= 149) {
            i = 7;
        }
        if (i >= 0 && i <= 8) {
            m_stBackRadarInfo[0] = (byte) this.iRadarArray[i];
        }
        int i2 = (int) (((double) (bydata[4] & 255)) / 18.6d);
        if ((bydata[4] & 255) > 149) {
            i2 = 8;
        }
        if ((bydata[4] & 255) >= 102 && (bydata[4] & 255) <= 149) {
            i2 = 7;
        }
        if (i2 >= 0 && i2 <= 8) {
            m_stBackRadarInfo[1] = (byte) this.iRadarArray[i2];
        }
        int i3 = (int) (((double) (bydata[6] & 255)) / 18.6d);
        if ((bydata[6] & 255) > 149) {
            i3 = 8;
        }
        if ((bydata[6] & 255) >= 102 && (bydata[6] & 255) <= 149) {
            i3 = 7;
        }
        if (i3 >= 0 && i3 <= 8) {
            m_stBackRadarInfo[2] = (byte) this.iRadarArray[i3];
        }
        int i4 = (int) (((double) (bydata[7] & 255)) / 18.6d);
        if ((bydata[7] & 255) > 149) {
            i4 = 8;
        }
        if ((bydata[7] & 255) >= 102 && (bydata[7] & 255) <= 149) {
            i4 = 7;
        }
        if (i4 >= 0 && i4 <= 8) {
            m_stBackRadarInfo[3] = (byte) this.iRadarArray[i4];
        }
        byte[] bArr = {1, m_stHeadRadarInfo[0], m_stHeadRadarInfo[1], m_stHeadRadarInfo[2], m_stHeadRadarInfo[3], m_stBackRadarInfo[0], m_stBackRadarInfo[1], m_stBackRadarInfo[2], m_stBackRadarInfo[3]};
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
            }
            SetRadarData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void initRadarData() {
        this.iRadarArray[0] = 3;
        this.iRadarArray[1] = 40;
        this.iRadarArray[2] = 60;
        this.iRadarArray[3] = 80;
        this.iRadarArray[4] = 100;
        this.iRadarArray[5] = 120;
        this.iRadarArray[6] = 140;
        this.iRadarArray[7] = 159;
        this.iRadarArray[8] = 160;
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void OnHandleCanFrontRadarInfoCmd(byte[] bydata) {
        int i = (int) (((double) (bydata[3] & 255)) / 18.6d);
        if ((bydata[3] & 255) > 149) {
            i = 8;
        }
        if ((bydata[3] & 255) >= 102 && (bydata[3] & 255) <= 149) {
            i = 7;
        }
        if (i >= 0 && i <= 8) {
            m_stHeadRadarInfo[0] = (byte) this.iRadarArray[i];
        }
        int i2 = (int) (((double) (bydata[4] & 255)) / 18.6d);
        if ((bydata[4] & 255) > 149) {
            i2 = 8;
        }
        if ((bydata[4] & 255) >= 102 && (bydata[4] & 255) <= 149) {
            i2 = 7;
        }
        if (i2 >= 0 && i2 <= 8) {
            m_stHeadRadarInfo[1] = (byte) this.iRadarArray[i2];
        }
        int i3 = (int) (((double) (bydata[6] & 255)) / 18.6d);
        if ((bydata[6] & 255) > 149) {
            i3 = 8;
        }
        if ((bydata[6] & 255) >= 102 && (bydata[6] & 255) <= 149) {
            i3 = 7;
        }
        if (i3 >= 0 && i3 <= 8) {
            m_stHeadRadarInfo[2] = (byte) this.iRadarArray[i3];
        }
        int i4 = (int) (((double) (bydata[7] & 255)) / 18.6d);
        if ((bydata[7] & 255) > 149) {
            i4 = 8;
        }
        if ((bydata[7] & 255) >= 102 && (bydata[7] & 255) <= 149) {
            i4 = 7;
        }
        if (i4 >= 0 && i4 <= 8) {
            m_stHeadRadarInfo[3] = (byte) this.iRadarArray[i4];
        }
        byte[] bArr = {1, m_stHeadRadarInfo[0], m_stHeadRadarInfo[1], m_stHeadRadarInfo[2], m_stHeadRadarInfo[3], m_stBackRadarInfo[0], m_stBackRadarInfo[1], m_stBackRadarInfo[2], m_stBackRadarInfo[3]};
        if (mApp == null || mApp.getEvtService() == null) {
            return;
        }
        try {
            if (mApp.getEvtService().IsBackCarConneted()) {
                EventUtils.sendBroadcastRadar(getApplicationContext(), EventUtils.MCU_CAR_CAN_RADAR_INFO, bArr);
            }
            SetRadarData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void OnHandleCanWheelTrackCmd(byte[] bydata) {
        int iBIT_ON;
        int i = (bydata[4] & 255) | ((bydata[3] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
        int i2 = i & 32767;
        if ((i & 32768) > 0) {
            iBIT_ON = i2 / EventUtils.CARTYPE_K5_HI;
        } else {
            iBIT_ON = BIT_ON(i2 / EventUtils.CARTYPE_K5_HI, 7);
        }
        sendBroadcastCanDataExtra(getApplicationContext(), "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT", "com.choiceway.eventcenter.EventUtils.ZXW_CAN_WHEEL_TRACK_EVT_EXTRA", iBIT_ON & 255);
    }

    public void sendCanUpdateData(byte[] bytes) {
        try {
            if (mApp == null || mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr = new byte[bytes.length + 2];
            bArr[0] = 13;
            bArr[1] = 8;
            ArrayCopyUtil.arraycopy(bytes, 0, bArr, 2, bytes.length);
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected boolean onCanAllReceive(byte[] bydata) {
        if (this.mIsUpdateMode) {
            notifyOnUpdateDataReceive(bydata);
        }
        return this.mIsUpdateMode;
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void SendCmdLstToCanbus(byte[] czData) {
        if (this.mIsUpdateMode) {
            return;
        }
        super.SendCmdLstToCanbus(czData);
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void SendMediaInfo(int iMode) {
        if (iMode == EventUtils.eSrcMode.SRC_RADIO.getIntValue()) {
            SendCmdLstToCanbus(new byte[]{-5, 1, 0});
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_MUSIC.getIntValue()) {
            SendCmdLstToCanbus(new byte[]{-5, 1, 1});
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_MOVIE.getIntValue()) {
            SendCmdLstToCanbus(new byte[]{-5, 1, 2});
            return;
        }
        if (iMode == EventUtils.eSrcMode.SRC_AUX.getIntValue()) {
            SendCmdLstToCanbus(new byte[]{-5, 1, 6});
        } else if (iMode == EventUtils.eSrcMode.SRC_BT.getIntValue()) {
            SendCmdLstToCanbus(new byte[]{-5, 1, 5});
        } else if (iMode == EventUtils.eSrcMode.SRC_BTMUSIC.getIntValue()) {
            SendCmdLstToCanbus(new byte[]{-5, 1, 5});
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void onBTStateChange(int mBTConnectState) {
        boolean z = mBTConnectState >= 3;
        if (z != this.isBTConnect) {
            this.isBTConnect = z;
        }
        sendBTCurrentState();
        if (mBTConnectState > 3 && !this.isShowSpeaking) {
            this.isShowSpeaking = true;
            sendBTSpeakingToCan();
        } else {
            if (mBTConnectState > 3 || !this.isShowSpeaking) {
                return;
            }
            this.isShowSpeaking = false;
            sendBTSpeakingToCan();
        }
    }

    private void sendBTSpeakingToCan() {
        GetMediaInformThread getMediaInformThread = this.mMediaInformThread;
        if (getMediaInformThread != null) {
            getMediaInformThread.addGetEvt(new GetMediaInformThread.OnGetMediaEvt() { // from class: com.szchoiceway.canbus.jly.sevice.JLYPorscheService.8
                @Override // com.szchoiceway.canbus.jly.sevice.JLYPorscheService.GetMediaInformThread.OnGetMediaEvt
                public void get() {
                    JLYPorscheService.this.SendCmdLstToCanbus(JLYPorscheService.this.getSpeakingByteToSend());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] getSpeakingByteToSend() {
        int iAddToList;
        int i = this.mBTConnectState;
        boolean z = this.isKeyOn;
        LinkedList<Byte> linkedList = new LinkedList<>();
        String string = getString(R.string.jly_calling);
        if (i == 4) {
            string = getString(R.string.jly_calling);
        } else if (i == 5) {
            string = getString(R.string.jly_incoming);
        } else if (i == 6) {
            string = getString(R.string.jly_speaking);
        }
        int iAddToList2 = addToList(new byte[]{0}, linkedList, addToList(new byte[]{14}, linkedList, 0, 1), 1);
        int i2 = i > 3 ? i - 3 : 4;
        int iBIT_OFF = (i == 5 && z) ? BIT_ON(i2, 7) : BIT_OFF(i2, 7);
        int iAddToList3 = addToList(string, linkedList, addToList(string, linkedList, addToList(new byte[]{(byte) iBIT_OFF}, linkedList, iAddToList2, 1), 25), 25);
        String callingName = getCallingName();
        String callingNum = getCallingNum();
        if (TextUtils.isEmpty(callingNum)) {
            this.handler.removeMessages(4096);
            this.handler.sendEmptyMessageDelayed(4096, 500L);
            iAddToList = addToList(getString(R.string.jly_unknow_num), linkedList, addToList(getString(R.string.jly_unknow_contact), linkedList, iAddToList3, 25), 25);
        } else {
            iAddToList = addToList(callingNum, linkedList, addToList(callingName, linkedList, iAddToList3, 25), 25);
        }
        if (i == 4) {
            addToList("", linkedList, addToList(getResources().getString(R.string.lbl_hang_up), linkedList, iAddToList, 25), 25);
        } else if (i == 5) {
            addToList(getResources().getString(R.string.lbl_jly_call_on), linkedList, addToList(getResources().getString(R.string.lbl_hang_up), linkedList, iAddToList, 25), 25);
        } else if (i == 6) {
            addToList("", linkedList, addToList(getResources().getString(R.string.lbl_hang_up), linkedList, iAddToList, 25), 25);
        }
        int size = linkedList.size();
        byte[] bArr = new byte[size];
        byte size2 = (byte) (linkedList.size() - 2);
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 == 1) {
                bArr[i3] = size2;
            } else {
                bArr[i3] = linkedList.get(i3).byteValue();
            }
        }
        return bArr;
    }

    private String getCallingNum() {
        OnPhoneListSelectListener onPhoneListSelectListener = this.onPhoneListSelectListener;
        if (onPhoneListSelectListener != null) {
            try {
                return onPhoneListSelectListener.getCallingNum();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    private String getCallingName() {
        OnPhoneListSelectListener onPhoneListSelectListener = this.onPhoneListSelectListener;
        if (onPhoneListSelectListener != null) {
            try {
                return onPhoneListSelectListener.getCallingName();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    private String getBTCurPlayMusic() {
        OnPhoneListSelectListener onPhoneListSelectListener = this.onPhoneListSelectListener;
        if (onPhoneListSelectListener != null) {
            try {
                return onPhoneListSelectListener.getBTCurPlayMusic();
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void onGPSInformChange(double gpsBear) {
        if (this.GpsbearOld != gpsBear) {
            this.GpsbearOld = gpsBear;
            byte[] bArrIntToBytes2 = intToBytes2((int) gpsBear);
            SendCmdLstToCanbus(new byte[]{1, 2, bArrIntToBytes2[2], bArrIntToBytes2[3]});
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:110:0x0206  */
    /* JADX WARN: Code duplicated, block: B:113:0x0215  */
    /* JADX WARN: Code duplicated, block: B:115:0x0218  */
    /* JADX WARN: Code duplicated, block: B:117:0x021b  */
    /* JADX WARN: Code duplicated, block: B:119:0x021e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0221  */
    /* JADX WARN: Code duplicated, block: B:122:0x022e  */
    /* JADX WARN: Code duplicated, block: B:123:0x023b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0248  */
    /* JADX WARN: Code duplicated, block: B:125:0x0255  */
    /* JADX WARN: Code duplicated, block: B:128:0x0266  */
    /* JADX WARN: Code duplicated, block: B:129:0x0268  */
    /* JADX WARN: Code duplicated, block: B:132:0x026f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0271  */
    /* JADX WARN: Code duplicated, block: B:136:0x0278  */
    /* JADX WARN: Code duplicated, block: B:137:0x027a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0281  */
    /* JADX WARN: Code duplicated, block: B:141:0x0283  */
    /* JADX WARN: Code duplicated, block: B:144:0x028a  */
    /* JADX WARN: Code duplicated, block: B:145:0x028c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0293  */
    /* JADX WARN: Code duplicated, block: B:149:0x0295  */
    /* JADX WARN: Code duplicated, block: B:152:0x029c  */
    /* JADX WARN: Code duplicated, block: B:153:0x029e  */
    /* JADX WARN: Code duplicated, block: B:157:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:163:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:166:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:167:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:170:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:171:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:175:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:178:0x0304  */
    /* JADX WARN: Code duplicated, block: B:31:0x009b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:59:0x0100  */
    /* JADX WARN: Code duplicated, block: B:62:0x0110  */
    /* JADX WARN: Code duplicated, block: B:63:0x0115  */
    /* JADX WARN: Code duplicated, block: B:66:0x011f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0124  */
    /* JADX WARN: Code duplicated, block: B:69:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x012b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0130 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:73:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x0137  */
    /* JADX WARN: Code duplicated, block: B:75:0x0139  */
    /* JADX WARN: Code duplicated, block: B:77:0x013d  */
    /* JADX WARN: Code duplicated, block: B:78:0x013f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0144  */
    /* JADX WARN: Code duplicated, block: B:83:0x0148  */
    /* JADX WARN: Code duplicated, block: B:84:0x015d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0162  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:97:0x01af  */
    /* JADX WARN: Code duplicated, block: B:98:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c9  */
    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void OnHandleCanAirCmd(byte[] bydata) {
        String str;
        String str2;
        String string;
        int i;
        String string2;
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
        boolean z;
        int i13;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        byte b;
        Log.e(TAG, "==OnHandleCanAirCmd======" + EventUtils.bytesToHexString(bydata));
        if (bydata != null && bydata.length > 0) {
            int i14 = bydata[3] & 255;
            String string3 = "17.5";
            if (i14 == 255) {
                str = "16.0";
                string = "--.-";
            } else {
                if (i14 == 0) {
                    string = getString(R.string.lbl_lo);
                } else if (i14 == 31) {
                    string = getString(R.string.lbl_hi);
                } else {
                    if (i14 == 32) {
                        string = "16.0";
                        str = string;
                    } else if (i14 == 33) {
                        string = "16.5";
                        str = "16.0";
                        str2 = string;
                    } else if (i14 == 34) {
                        string = "17.0";
                    } else if (i14 == 35) {
                        string = "17.5";
                    } else if (i14 <= 29) {
                        str = "16.0";
                        str2 = "16.5";
                        string = new DecimalFormat("#00.0").format(((float) (((double) i14) * 0.5d)) + 18.0f);
                    } else {
                        str = "16.0";
                        str2 = "16.5";
                        string = "";
                    }
                    if (mApp != null) {
                        string = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
                    }
                    if (this.bYouTaiCar) {
                        this.mCarAirState.m_byRighTemp = string;
                    } else {
                        this.mCarAirState.m_byLeftTemp = string;
                    }
                    i = bydata[4] & 255;
                    if (i == 255) {
                        string2 = "--.-";
                    } else if (i == 0) {
                        string2 = getString(R.string.lbl_lo);
                    } else if (i == 31) {
                        string2 = getString(R.string.lbl_hi);
                    } else if (i == 32) {
                        string2 = str;
                    } else if (i == 33) {
                        string2 = str2;
                    } else if (i == 34) {
                        string2 = "17.0";
                    } else if (i == 35) {
                        string2 = "17.5";
                    } else if (i <= 29) {
                        string2 = new DecimalFormat("#00.0").format(((float) (((double) i) * 0.5d)) + 18.0f);
                    } else {
                        string2 = "";
                    }
                    if (mApp != null) {
                        string2 = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
                    }
                    if (this.bYouTaiCar) {
                        this.mCarAirState.m_byLeftTemp = string2;
                    } else {
                        this.mCarAirState.m_byRighTemp = string2;
                    }
                    i2 = bydata[7] & 255;
                    if (i2 == 255) {
                        string3 = "--.-";
                    } else if (i2 == 0) {
                        string3 = getString(R.string.lbl_lo);
                    } else if (i2 == 31) {
                        string3 = getString(R.string.lbl_hi);
                    } else if (i2 == 32) {
                        string3 = str;
                    } else if (i2 == 33) {
                        string3 = str2;
                    } else if (i2 == 34) {
                        string3 = "17.0";
                    } else if (i2 != 35) {
                        if (i2 <= 29) {
                            string3 = new DecimalFormat("#00.0").format(((float) (((double) i2) * 0.5d)) + 18.0f);
                        } else {
                            string3 = "";
                        }
                    }
                    if (mApp != null) {
                        string3 = EventUtils.LoadTempText(mApp.getApplicationContext(), string3, this.mbTmpUnitC);
                    }
                    this.mCarAirState.m_byRearLeftTemp = string3;
                    i3 = bydata[5] & 1;
                    i4 = bydata[5] & 2;
                    i5 = bydata[5] & 4;
                    i6 = bydata[5] & 8;
                    i7 = bydata[5] & 16;
                    i8 = 32 & bydata[5];
                    i9 = bydata[5] & 64;
                    i10 = bydata[5] & 128;
                    i11 = bydata[8] & 8;
                    this.mCarAirState.byRearFunStrength = bydata[8] & 7;
                    i12 = (bydata[8] & 240) >> 4;
                    if (i12 != 0) {
                        this.mCarAirState.bRearFunDirectHead = false;
                        this.mCarAirState.bRearFunDirectLevel = false;
                        this.mCarAirState.bRearFunDirectFoot = false;
                    } else if (i12 != 1) {
                        this.mCarAirState.bRearFunDirectHead = false;
                        this.mCarAirState.bRearFunDirectLevel = true;
                        this.mCarAirState.bRearFunDirectFoot = false;
                    } else if (i12 != 2) {
                        this.mCarAirState.bRearFunDirectHead = false;
                        this.mCarAirState.bRearFunDirectLevel = true;
                        this.mCarAirState.bRearFunDirectFoot = true;
                    } else if (i12 == 3) {
                        this.mCarAirState.bRearFunDirectHead = false;
                        this.mCarAirState.bRearFunDirectLevel = false;
                        this.mCarAirState.bRearFunDirectFoot = true;
                    }
                    if ((bydata[6] & 8) > 0) {
                        this.mCarAirState.bNanoeOn = true;
                    } else {
                        this.mCarAirState.bNanoeOn = false;
                    }
                    int i15 = bydata[6] & 7;
                    this.mCarAirState.byFunStrength = i15;
                    CarAirState carAirState = this.mCarAirState;
                    if (i9 <= 0 || i15 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    carAirState.bAirOn = z;
                    i13 = ((bydata[6] & 240) >> 4) & 255;
                    if (i13 != 0) {
                        z2 = true;
                        if (i13 != 1) {
                            this.mCarAirState.bFunDirectHead = false;
                            this.mCarAirState.bFunDirectLevel = true;
                            this.mCarAirState.bFunDirectFoot = false;
                        } else if (i13 != 2) {
                            this.mCarAirState.bFunDirectHead = false;
                            this.mCarAirState.bFunDirectLevel = true;
                            this.mCarAirState.bFunDirectFoot = true;
                        } else if (i13 != 3) {
                            this.mCarAirState.bFunDirectHead = false;
                            this.mCarAirState.bFunDirectLevel = false;
                            this.mCarAirState.bFunDirectFoot = true;
                        } else if (i13 == 4) {
                            this.mCarAirState.bFunDirectHead = true;
                            this.mCarAirState.bFunDirectLevel = false;
                            this.mCarAirState.bFunDirectFoot = true;
                        }
                    } else {
                        z2 = true;
                        this.mCarAirState.bFunDirectHead = false;
                        this.mCarAirState.bFunDirectLevel = false;
                        this.mCarAirState.bFunDirectFoot = false;
                    }
                    CarAirState carAirState2 = this.mCarAirState;
                    if (i8 > 0) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    carAirState2.bSmallAutoOn = z3;
                    CarAirState carAirState3 = this.mCarAirState;
                    if (i10 > 0) {
                        z4 = z2;
                    } else {
                        z4 = false;
                    }
                    carAirState3.bRearLock = z4;
                    CarAirState carAirState4 = this.mCarAirState;
                    if (i3 > 0) {
                        z5 = z2;
                    } else {
                        z5 = false;
                    }
                    carAirState4.bAcOn = z5;
                    CarAirState carAirState5 = this.mCarAirState;
                    if (i7 > 0) {
                        z6 = z2;
                    } else {
                        z6 = false;
                    }
                    carAirState5.bDualOn = z6;
                    CarAirState carAirState6 = this.mCarAirState;
                    if (i4 > 0) {
                        z7 = z2;
                    } else {
                        z7 = false;
                    }
                    carAirState6.bMaxFrontOn = z7;
                    CarAirState carAirState7 = this.mCarAirState;
                    if (i5 > 0) {
                        z8 = z2;
                    } else {
                        z8 = false;
                    }
                    carAirState7.bRearOn = z8;
                    CarAirState carAirState8 = this.mCarAirState;
                    if (i6 > 0) {
                        z9 = z2;
                    } else {
                        z9 = false;
                    }
                    carAirState8.bOutCircleOn = z9;
                    CarAirState carAirState9 = this.mCarAirState;
                    if (i11 <= 0) {
                        z2 = false;
                    }
                    carAirState9.bRearAirOn = z2;
                    if (bydata.length > 9) {
                        if ((bydata[9] & 128) > 0) {
                            this.mCarAirState.bRightSeatHotLevel = (bydata[9] >> 4) & 3;
                        } else {
                            this.mCarAirState.bRightSeatHotLevel = 0;
                        }
                        if ((bydata[9] & 64) > 0) {
                            b = 3;
                            this.mCarAirState.byRightColdLevel = (bydata[9] >> 4) & 3;
                        } else {
                            b = 3;
                            this.mCarAirState.byRightColdLevel = 0;
                        }
                        if ((bydata[9] & 8) > 0) {
                            this.mCarAirState.bLeftSeatHotLevel = bydata[9] & b;
                        } else {
                            this.mCarAirState.bLeftSeatHotLevel = 0;
                        }
                        if ((bydata[9] & 4) > 0) {
                            this.mCarAirState.byLeftColdLevel = bydata[9] & b;
                        } else {
                            this.mCarAirState.byLeftColdLevel = 0;
                        }
                    }
                    if (!this.mCarAirState.bAirOn) {
                        this.mCarAirState.bMaxFrontOn = false;
                        this.mCarAirState.bHuaFenOn = false;
                        this.mCarAirState.bAcMax = false;
                        this.mCarAirState.bDualOn = false;
                        this.mCarAirState.bAcOn = false;
                        this.mCarAirState.bSmallAutoOn = false;
                        this.mCarAirState.bFunDirectHead = false;
                        this.mCarAirState.bFunDirectLevel = false;
                        this.mCarAirState.bFunDirectFoot = false;
                        this.mCarAirState.m_byRighTemp = "";
                        this.mCarAirState.m_byLeftTemp = "";
                    }
                    this.mHandler.removeMessages(4096);
                    this.mHandler.sendEmptyMessage(4096);
                    Intent intent = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
                    intent.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
                    sendBroadcastAsUser(intent, UserHandle.ALL);
                }
                str = "16.0";
            }
            str2 = "16.5";
            if (mApp != null) {
                string = EventUtils.LoadTempText(mApp.getApplicationContext(), string, this.mbTmpUnitC);
            }
            if (this.bYouTaiCar) {
                this.mCarAirState.m_byRighTemp = string;
            } else {
                this.mCarAirState.m_byLeftTemp = string;
            }
            i = bydata[4] & 255;
            if (i == 255) {
                string2 = "--.-";
            } else if (i == 0) {
                string2 = getString(R.string.lbl_lo);
            } else if (i == 31) {
                string2 = getString(R.string.lbl_hi);
            } else if (i == 32) {
                string2 = str;
            } else if (i == 33) {
                string2 = str2;
            } else if (i == 34) {
                string2 = "17.0";
            } else if (i == 35) {
                string2 = "17.5";
            } else if (i <= 29) {
                string2 = new DecimalFormat("#00.0").format(((float) (((double) i) * 0.5d)) + 18.0f);
            } else {
                string2 = "";
            }
            if (mApp != null) {
                string2 = EventUtils.LoadTempText(mApp.getApplicationContext(), string2, this.mbTmpUnitC);
            }
            if (this.bYouTaiCar) {
                this.mCarAirState.m_byLeftTemp = string2;
            } else {
                this.mCarAirState.m_byRighTemp = string2;
            }
            i2 = bydata[7] & 255;
            if (i2 == 255) {
                string3 = "--.-";
            } else if (i2 == 0) {
                string3 = getString(R.string.lbl_lo);
            } else if (i2 == 31) {
                string3 = getString(R.string.lbl_hi);
            } else if (i2 == 32) {
                string3 = str;
            } else if (i2 == 33) {
                string3 = str2;
            } else if (i2 == 34) {
                string3 = "17.0";
            } else if (i2 != 35) {
                if (i2 <= 29) {
                    string3 = new DecimalFormat("#00.0").format(((float) (((double) i2) * 0.5d)) + 18.0f);
                } else {
                    string3 = "";
                }
            }
            if (mApp != null) {
                string3 = EventUtils.LoadTempText(mApp.getApplicationContext(), string3, this.mbTmpUnitC);
            }
            this.mCarAirState.m_byRearLeftTemp = string3;
            i3 = bydata[5] & 1;
            i4 = bydata[5] & 2;
            i5 = bydata[5] & 4;
            i6 = bydata[5] & 8;
            i7 = bydata[5] & 16;
            i8 = 32 & bydata[5];
            i9 = bydata[5] & 64;
            i10 = bydata[5] & 128;
            i11 = bydata[8] & 8;
            this.mCarAirState.byRearFunStrength = bydata[8] & 7;
            i12 = (bydata[8] & 240) >> 4;
            if (i12 != 0) {
                this.mCarAirState.bRearFunDirectHead = false;
                this.mCarAirState.bRearFunDirectLevel = false;
                this.mCarAirState.bRearFunDirectFoot = false;
            } else if (i12 != 1) {
                this.mCarAirState.bRearFunDirectHead = false;
                this.mCarAirState.bRearFunDirectLevel = true;
                this.mCarAirState.bRearFunDirectFoot = false;
            } else if (i12 != 2) {
                this.mCarAirState.bRearFunDirectHead = false;
                this.mCarAirState.bRearFunDirectLevel = true;
                this.mCarAirState.bRearFunDirectFoot = true;
            } else if (i12 == 3) {
                this.mCarAirState.bRearFunDirectHead = false;
                this.mCarAirState.bRearFunDirectLevel = false;
                this.mCarAirState.bRearFunDirectFoot = true;
            }
            if ((bydata[6] & 8) > 0) {
                this.mCarAirState.bNanoeOn = true;
            } else {
                this.mCarAirState.bNanoeOn = false;
            }
            int i16 = bydata[6] & 7;
            this.mCarAirState.byFunStrength = i16;
            CarAirState carAirState10 = this.mCarAirState;
            if (i9 <= 0) {
                z = true;
            } else {
                z = true;
            }
            carAirState10.bAirOn = z;
            i13 = ((bydata[6] & 240) >> 4) & 255;
            if (i13 != 0) {
                z2 = true;
                if (i13 != 1) {
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = false;
                } else if (i13 != 2) {
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = true;
                    this.mCarAirState.bFunDirectFoot = true;
                } else if (i13 != 3) {
                    this.mCarAirState.bFunDirectHead = false;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = true;
                } else if (i13 == 4) {
                    this.mCarAirState.bFunDirectHead = true;
                    this.mCarAirState.bFunDirectLevel = false;
                    this.mCarAirState.bFunDirectFoot = true;
                }
            } else {
                z2 = true;
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
            }
            CarAirState carAirState11 = this.mCarAirState;
            if (i8 > 0) {
                z3 = z2;
            } else {
                z3 = false;
            }
            carAirState11.bSmallAutoOn = z3;
            CarAirState carAirState12 = this.mCarAirState;
            if (i10 > 0) {
                z4 = z2;
            } else {
                z4 = false;
            }
            carAirState12.bRearLock = z4;
            CarAirState carAirState13 = this.mCarAirState;
            if (i3 > 0) {
                z5 = z2;
            } else {
                z5 = false;
            }
            carAirState13.bAcOn = z5;
            CarAirState carAirState14 = this.mCarAirState;
            if (i7 > 0) {
                z6 = z2;
            } else {
                z6 = false;
            }
            carAirState14.bDualOn = z6;
            CarAirState carAirState15 = this.mCarAirState;
            if (i4 > 0) {
                z7 = z2;
            } else {
                z7 = false;
            }
            carAirState15.bMaxFrontOn = z7;
            CarAirState carAirState16 = this.mCarAirState;
            if (i5 > 0) {
                z8 = z2;
            } else {
                z8 = false;
            }
            carAirState16.bRearOn = z8;
            CarAirState carAirState17 = this.mCarAirState;
            if (i6 > 0) {
                z9 = z2;
            } else {
                z9 = false;
            }
            carAirState17.bOutCircleOn = z9;
            CarAirState carAirState18 = this.mCarAirState;
            if (i11 <= 0) {
                z2 = false;
            }
            carAirState18.bRearAirOn = z2;
            if (bydata.length > 9) {
                if ((bydata[9] & 128) > 0) {
                    this.mCarAirState.bRightSeatHotLevel = (bydata[9] >> 4) & 3;
                } else {
                    this.mCarAirState.bRightSeatHotLevel = 0;
                }
                if ((bydata[9] & 64) > 0) {
                    b = 3;
                    this.mCarAirState.byRightColdLevel = (bydata[9] >> 4) & 3;
                } else {
                    b = 3;
                    this.mCarAirState.byRightColdLevel = 0;
                }
                if ((bydata[9] & 8) > 0) {
                    this.mCarAirState.bLeftSeatHotLevel = bydata[9] & b;
                } else {
                    this.mCarAirState.bLeftSeatHotLevel = 0;
                }
                if ((bydata[9] & 4) > 0) {
                    this.mCarAirState.byLeftColdLevel = bydata[9] & b;
                } else {
                    this.mCarAirState.byLeftColdLevel = 0;
                }
            }
            if (!this.mCarAirState.bAirOn) {
                this.mCarAirState.bMaxFrontOn = false;
                this.mCarAirState.bHuaFenOn = false;
                this.mCarAirState.bAcMax = false;
                this.mCarAirState.bDualOn = false;
                this.mCarAirState.bAcOn = false;
                this.mCarAirState.bSmallAutoOn = false;
                this.mCarAirState.bFunDirectHead = false;
                this.mCarAirState.bFunDirectLevel = false;
                this.mCarAirState.bFunDirectFoot = false;
                this.mCarAirState.m_byRighTemp = "";
                this.mCarAirState.m_byLeftTemp = "";
            }
            this.mHandler.removeMessages(4096);
            this.mHandler.sendEmptyMessage(4096);
            Intent intent2 = new Intent(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
            intent2.putExtra(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO, this.mCarAirState);
            sendBroadcastAsUser(intent2, UserHandle.ALL);
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void hideCarAirWnd() {
        this.mHandler.removeMessages(4097);
        DebugLog.e(TAG, "===hideCarAirWnd=======");
        if (this.mIsCarAirShow) {
            if (this.wm != null && this.mCarAirView != null) {
                this.wm.removeView(this.mCarAirView);
            }
            this.mIsCarAirShow = false;
            EventUtils.sendShowCarAirWndBroadcast(getApplicationContext(), 0);
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void showCarAirWnd() {
        if (!this.mIsCarAirShow) {
            EventUtils.sendShowCarAirWndBroadcast(this, 1);
            this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) getSystemService("activity")).getRunningTasks(1);
            ComponentName componentName = null;
            if (runningTasks != null && runningTasks.size() > 0) {
                componentName = runningTasks.get(0).topActivity;
            }
            if (componentName != null) {
                this.mTopActClassName = componentName.getClassName();
            } else {
                this.mTopActClassName = "";
            }
            this.wmCarAirParams.y = this.mSystemTitleHeight;
            this.wmCarAirParams.windowAnimations = R.style.sec_down;
            if (this.wm != null && this.mCarAirView != null) {
                this.wm.addView(this.mCarAirView, this.wmCarAirParams);
            }
            this.mIsCarAirShow = true;
            if (this.bAccAnimStatus) {
                this.mHandler.sendEmptyMessageDelayed(BaseCanService.MSG_START_ANIM_CAR_EVENT, 600L);
            }
            if (this.mAnimAirBlowDrawable != null && !this.mAnimAirBlowDrawable.isRunning() && !this.bAccAnimStatus) {
                setAirWindModeAnimStart(600);
            }
        }
        this.mHandler.removeMessages(4097);
        this.mHandler.sendEmptyMessageDelayed(4097, 10000L);
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void updateCarAirWnd() {
        if (this.mIsCarAirShow) {
            this.wmCarAirParams.y = this.mSystemTitleHeight;
            this.wmCarAirParams.windowAnimations = R.style.sec_down;
            if (this.wm == null || this.mCarAirView == null) {
                return;
            }
            this.wm.updateViewLayout(this.mCarAirView, this.wmCarAirParams);
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    public void initCarAirWnd() {
        MultipleUtils.setCustomDensity(null, getResources(), 1);
        this.mNightMode = (getResources().getConfiguration().uiMode & 48) == 32;
        if (this.wm == null) {
            this.wm = (WindowManager) getSystemService("window");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        Log.i(TAG, "widthPixels = " + displayMetrics.widthPixels + ", heightPixels = " + displayMetrics.heightPixels);
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
        int width = this.wm.getDefaultDisplay().getWidth();
        int height = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.wmCarAirParams.type = 2038;
        this.wmCarAirParams.format = 1;
        this.wmCarAirParams.flags = EventUtils.CARTYPE_MASERATI_LEVANTE;
        this.wmCarAirParams.gravity = 51;
        this.wmCarAirParams.x = 0;
        this.wmCarAirParams.width = width;
        this.wmCarAirParams.height = height;
        this.wmCarAirParams.y = this.mSystemTitleHeight;
        this.wmCarAirParams.windowAnimations = R.style.sec_down;
        if (this.mCarType == 284) {
            this.mCarAirView = View.inflate(this, R.layout.jly_air_with_rearair_hairrer, null);
        } else {
            this.mCarAirView = View.inflate(this, R.layout.jly_air_hi_with_rearair, null);
        }
        if (this.mCarAirClickWithVoice != null) {
            this.mCarAirClickWithVoice.registerReceiver();
            this.mCarAirClickWithVoice.initCarAirKey(this.mCarAirView);
        }
        initCamryView();
    }

    private void initCamryView() {
        Log.i(TAG, "initCamryView");
        if (this.mCarAirView == null) {
            return;
        }
        this.mlytHighLanderRearAir = (RelativeLayout) this.mCarAirView.findViewById(R.id.lytHighLanderRearAir);
        int[] iArr = {R.id.btnFWndDefrost, R.id.btnFWndMaxDefrost, R.id.btnPower, R.id.btnRWnd, R.id.btnFanDown, R.id.btnFanMid, R.id.btnDual, R.id.btnAutoStartStop, R.id.btnECO, R.id.btnPwr, R.id.btnLeftSeatHot, R.id.btnLeftSeatCold, R.id.btnRightSeatCold, R.id.btnRightSeatHot, R.id.btnRearPower, R.id.btnFWndMaxDefrost, R.id.btnFWndDefrost, R.id.btnAC, R.id.btnAuto, R.id.btnCarInnerLoop, R.id.btnRWnd, R.id.btnDual, R.id.btnRearLock, R.id.btnRearAuto, R.id.btnRearManIcon, R.id.btnManIcon, R.id.btnExitRearAir, R.id.btnRearAir, R.id.btnFanAdd, R.id.btnFanSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearRightAirAdd, R.id.btnRearRightAirSub, R.id.btnRearFanMid, R.id.btnRearFanDown};
        int[] iArr2 = {R.id.btnLeftAirAdd, R.id.btnLeftAirSub, R.id.btnRightAirAdd, R.id.btnRightAirSub, R.id.btnRearFanAdd, R.id.btnRearFanSub, R.id.btnRearLeftAirAdd, R.id.btnRearLeftAirSub, R.id.btnRearRightAirAdd, R.id.btnRearRightAirSub};
        for (int i = 0; i < 38; i++) {
            View viewFindViewById = this.mCarAirView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.mBnrRichanEvt);
                if (viewFindViewById instanceof ImageButton) {
                    setImageButtonColor((ImageButton) viewFindViewById, ContextCompat.getColor(this, this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal));
                }
            }
        }
        for (int i2 = 0; i2 < 10; i2++) {
            View viewFindViewById2 = this.mCarAirView.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnTouchListener(this.mBnrRichanEvt);
            }
        }
        View viewFindViewById3 = this.mCarAirView.findViewById(R.id.vwTouchHook);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnTouchListener(this);
        }
        this.mimgCarAirAmin = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirAmin);
        if (this.mimgCarAirAmin != null) {
            if (this.bYouTaiCar) {
                this.mimgCarAirAmin.setScaleX(-1.0f);
            }
            this.mimgCarAirAmin.clearAnimation();
        }
        this.mimgCarAirBlowAmin = (ImageView) this.mCarAirView.findViewById(R.id.imgCarAirBlowAmin);
        if (this.mimgCarAirBlowAmin != null) {
            this.mimgCarAirBlowAmin.clearAnimation();
            this.mimgCarAirBlowAmin.setImageResource(R.drawable.car_air_blow_anim);
            this.mAnimAirBlowDrawable = (AnimationDrawable) this.mimgCarAirBlowAmin.getDrawable();
        }
        this.mCarAirView.setFocusable(true);
        this.mCarAirView.setFocusableInTouchMode(true);
        this.mCarAirView.requestFocus();
        this.mCarAirView.setOnKeyListener(this.mMyKeyEvt);
        this.mCarAirView.setOnTouchListener(this.mMyTouchEvt);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected boolean onCustomClick(View v) {
        Log.e(TAG, "====onCustomClick=====" + v.getId());
        switch (v.getId()) {
            case R.id.btnAutoStartStop /* -1609955024 */:
                sendBuickAirkey(58, (byte) 0);
                sendBuickAirkey(58, (byte) 1);
                return false;
            case R.id.btnECO /* -1609954841 */:
                sendBuickAirkey(59, (byte) 0);
                sendBuickAirkey(59, (byte) 1);
                return false;
            case R.id.btnExitRearAir /* -1609954830 */:
            case R.id.btnRearAir /* -1609954537 */:
                View view = this.mlytHighLanderRearAir;
                if (view != null) {
                    if (view.getVisibility() == 8) {
                        WgtSetShowHide(R.id.tvFrontSeatControl, false);
                        WgtSetShowHide(R.id.layFrontFanShow, false);
                        WgtSetShowHide(R.id.lytLeftAirShow, false);
                        WgtSetShowHide(R.id.lytRightAirShow, false);
                        WgtSetShowHide(R.id.liMain, false);
                        this.mlytHighLanderRearAir.setVisibility(0);
                    } else {
                        WgtSetShowHide(R.id.tvFrontSeatControl, true);
                        WgtSetShowHide(R.id.layFrontFanShow, true);
                        WgtSetShowHide(R.id.lytLeftAirShow, true);
                        WgtSetShowHide(R.id.lytRightAirShow, true);
                        WgtSetShowHide(R.id.liMain, true);
                        this.mlytHighLanderRearAir.setVisibility(8);
                    }
                }
                return false;
            case R.id.btnLeftSeatCold /* -1609954731 */:
                sendBuickAirkey(61, (byte) 0);
                sendBuickAirkey(61, (byte) 1);
                return false;
            case R.id.btnPwr /* -1609954553 */:
                sendBuickAirkey(60, (byte) 0);
                sendBuickAirkey(60, (byte) 1);
                return false;
            case R.id.btnRearAuto /* -1609954536 */:
                sendBuickAirkey(45, (byte) 0);
                sendBuickAirkey(45, (byte) 1);
                return false;
            case R.id.btnRearLock /* -1609954522 */:
                sendBuickAirkey(43, (byte) 0);
                sendBuickAirkey(43, (byte) 1);
                return false;
            case R.id.btnRearManIcon /* -1609954521 */:
                sendBuickAirkey(42, (byte) 0);
                sendBuickAirkey(42, (byte) 1);
                return false;
            case R.id.btnRearPower /* -1609954518 */:
                sendBuickAirkey(29, (byte) 0);
                sendBuickAirkey(29, (byte) 1);
                return false;
            case R.id.btnRightSeatCold /* -1609954470 */:
                sendBuickAirkey(62, (byte) 0);
                sendBuickAirkey(62, (byte) 1);
                return false;
            default:
                return false;
        }
    }

    public void WgtSetShowHide(int iResID, boolean bShow) {
        View viewFindViewById;
        if (this.mCarAirView == null || (viewFindViewById = this.mCarAirView.findViewById(iResID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    protected void whatRefreshAirEvt(byte[] bArr) {
        boolean z;
        Log.i(TAG, "OnRefreshCanAirInfo");
        ImageButton imageButton = (ImageButton) this.mCarAirView.findViewById(R.id.btnPower);
        if (imageButton != null) {
            imageButton.setImageLevel(this.mCarAirState.bAirOn ? 1 : 0);
        }
        ImageButton imageButton2 = (ImageButton) this.mCarAirView.findViewById(R.id.btnRearPower);
        if (imageButton2 != null) {
            imageButton2.setImageLevel(this.mCarAirState.bRearAirOn ? 1 : 0);
        }
        setAirBtnColor(R.id.btnRearFanMid, this.mCarAirState.bRearFunDirectLevel);
        setAirBtnColor(R.id.btnRearFanDown, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnRearLock, this.mCarAirState.bRearFunDirectFoot);
        setAirBtnColor(R.id.btnAC, this.mCarAirState.bAcOn);
        setAirBtnColor(R.id.btnCarInnerLoop, this.mCarAirState.bOutCircleOn);
        setAirBtnColor(R.id.btnAuto, this.mCarAirState.bSmallAutoOn);
        setAirBtnColor(R.id.btnFanMid, this.mCarAirState.bFunDirectLevel);
        setAirBtnColor(R.id.btnFanDown, this.mCarAirState.bFunDirectFoot);
        setAirBtnColor(R.id.btnFWndDefrost, this.mCarAirState.bFunDirectHead);
        setAirBtnColor(R.id.btnRWnd, this.mCarAirState.bRearOn);
        setAirBtnColor(R.id.btnFWndMaxDefrost, this.mCarAirState.bMaxFrontOn);
        setAirBtnColor(R.id.btnDual, this.mCarAirState.bDualOn);
        Log.i(TAG, "mCarAirStruct.m_byLeftTemp = " + this.mCarAirState.m_byLeftTemp);
        TempView tempView = (TempView) this.mCarAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) this.mCarAirView.findViewById(R.id.vwRightTemp);
        TempView tempView3 = (TempView) this.mCarAirView.findViewById(R.id.vwRearLeftTemp);
        String str = this.mCarAirState.m_byLeftTemp;
        if (tempView != null) {
            tempView.setText(str);
        }
        String str2 = this.mCarAirState.m_byRighTemp;
        if (tempView2 != null) {
            tempView2.setText(str2);
        }
        String str3 = this.mCarAirState.m_byRearLeftTemp;
        if (tempView3 != null) {
            tempView3.setText(str3);
        }
        setAirFanLevel(this.mCarAirState.byFunStrength);
        setRearAirFanLevel(this.mCarAirState.byRearFunStrength);
        int i = this.mCarAirState.bLeftSeatHotLevel;
        TextView textView = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatHot);
        boolean z2 = true;
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3) && textView != null) {
                textView.setText("" + i);
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = this.mCarAirState.bRightSeatHotLevel;
        TextView textView2 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3) && textView2 != null) {
                textView2.setText("" + i2);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i3 = this.mCarAirState.byLeftColdLevel;
        TextView textView3 = (TextView) this.mCarAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3) && textView3 != null) {
                textView3.setText("" + i3);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = this.mCarAirState.byRightColdLevel;
        TextView textView4 = (TextView) this.mCarAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3) && textView4 != null) {
                textView4.setText("" + i4);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        if (this.bFunHeadOld != this.mCarAirState.bFunDirectHead) {
            this.bFunHeadOld = this.mCarAirState.bFunDirectHead;
            z = true;
        } else {
            z = false;
        }
        if (this.bFunLevelOld != this.mCarAirState.bFunDirectLevel) {
            this.bFunLevelOld = this.mCarAirState.bFunDirectLevel;
            z = true;
        }
        if (this.bFunFootOld != this.mCarAirState.bFunDirectFoot) {
            this.bFunFootOld = this.mCarAirState.bFunDirectFoot;
        } else {
            z2 = z;
        }
        if (z2) {
            setAirWindModeAnimStart(0);
        }
    }

    private void setAirBtnColor(int id, boolean bBtnSelect) {
        ImageButton imageButton;
        if (this.mCarAirView == null || (imageButton = (ImageButton) this.mCarAirView.findViewById(id)) == null) {
            return;
        }
        if (imageButton instanceof DayNightImageBtnDrawable) {
            ((DayNightImageBtnDrawable) imageButton).onBtnSelect(bBtnSelect);
        } else {
            setImageButtonColor(imageButton, ContextCompat.getColor(this, getThemeColors(bBtnSelect)));
        }
    }

    public int getThemeColors(boolean bSelect) {
        if (bSelect) {
            return this.mNightMode ? R.color.color_airBtn_select_night : R.color.color_airBtn_select;
        }
        return this.mNightMode ? R.color.color_airBtn_normal_night : R.color.color_airBtn_normal;
    }

    private void setImageButtonColor(ImageButton btn, int color) {
        Drawable drawable;
        if ((btn instanceof DayNightImageBtnDrawable) || (drawable = btn.getDrawable()) == null) {
            return;
        }
        btn.setImageDrawable(tintDrawable(drawable, ColorStateList.valueOf(color)));
    }

    public Drawable tintDrawable(Drawable drawable, ColorStateList colors) {
        Drawable drawableWrap = DrawableCompat.wrap(drawable);
        DrawableCompat.setTintList(drawableWrap, colors);
        return drawableWrap;
    }

    private void setRearAirFanLevel(int level) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) this.mCarAirView.findViewById(R.id.HZSbRearAirLevel);
        if (horizonSeekBar != null) {
            horizonSeekBar.setDrawText("" + level);
            horizonSeekBar.setProgress(level);
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.BaseCanService
    void sendBuickAirkey(int key, byte keyState) {
        Log.e(TAG, "=====sendBuickAirkey=======" + key + ", keyState = " + ((int) keyState));
        if (keyState == 0) {
            return;
        }
        int i = -1;
        if (key == 1) {
            i = 8;
        } else if (key == 2) {
            i = 14;
        } else if (key == 3) {
            i = 13;
        } else if (key == 4) {
            i = 16;
        } else if (key == 5) {
            i = 15;
        } else if (key == 13) {
            i = 40;
        } else if (key == 16) {
            i = 0;
        } else if (key == 23) {
            i = 5;
        } else if (key == 25) {
            i = 4;
        } else if (key == 29) {
            i = 24;
        } else if (key == 36) {
            i = 3;
        } else if (key != 45) {
            switch (key) {
                case 9:
                    i = 1;
                    break;
                case 10:
                    i = 2;
                    break;
                case 11:
                    i = 42;
                    break;
                default:
                    switch (key) {
                        case 19:
                            i = 6;
                            break;
                        case 20:
                            i = 7;
                            break;
                        case 21:
                            i = 9;
                            break;
                        default:
                            switch (key) {
                                case 38:
                                    i = 21;
                                    break;
                                case 39:
                                    i = 22;
                                    break;
                                case 40:
                                    i = 17;
                                    break;
                                case 41:
                                    i = 18;
                                    break;
                                case 42:
                                    i = 19;
                                    break;
                                case 43:
                                    i = 23;
                                    break;
                                default:
                                    switch (key) {
                                        case 58:
                                            i = 10;
                                            break;
                                        case 59:
                                            i = 11;
                                            break;
                                        case 60:
                                            i = 12;
                                            break;
                                        case 61:
                                            i = 43;
                                            break;
                                        case 62:
                                            i = 41;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i = 20;
        }
        if (i < 0) {
            return;
        }
        SendCmdLstToCanbus(new byte[]{30, 1, (byte) (i & 255)});
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Log.d(TAG, "onConfigurationChanged" + newConfig);
        if (!newConfig.equals(this.mConfiguration)) {
            this.mConfiguration = new Configuration(newConfig);
        }
        Log.d(TAG, "onConfigurationChanged(). uiMode = " + newConfig.uiMode);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
            this.bAccAnimStatus = true;
            hideCarAirWnd();
            initCarAirWnd();
            this.mHandler.sendEmptyMessage(4096);
        }
    }
}
