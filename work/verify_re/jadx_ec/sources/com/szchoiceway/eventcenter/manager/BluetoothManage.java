package com.szchoiceway.eventcenter.manager;

import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.material.badge.BadgeDrawable;
import com.szchoiceway.eventcenter.DebugLog;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.adapter.SetAdapter;
import com.szchoiceway.eventcenter.base.ItemBean10;
import com.szchoiceway.eventcenter.base.ItemBean6;
import com.szchoiceway.eventcenter.base.ItemBeanBase;
import com.szchoiceway.eventcenter.configs.ItemConfigBase;
import com.szchoiceway.eventcenter.utils.BluetoothUtil;
import com.szchoiceway.eventcenter.utils.MultipleUtils;
import com.szchoiceway.eventcenter.utils.ThreadUtil;
import com.szchoiceway.view.DayNightTextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothManage {
    private static final int HANDLER_CONNECT_BLUETOOTH = 101;
    private static final int HANDLER_QUIT = 100;
    private static final String TAG = "BluetoothManage";
    public boolean mAutoConnectBT;
    private BluetoothAdapter mBluetoothAdapter;
    private ListView mBluetoothListView;
    private CheckBox mChkOpenBluetooth;
    private Handler mConnectHandler;
    private EventService mContext;
    private SetAdapter mSetAdapter;
    private AlertDialog mTipsDialog;
    private DayNightTextView mTvBluetoothName;
    private BluetoothStateReceiver mBluetoothStateReceiver = new BluetoothStateReceiver();
    protected boolean register = false;
    private int iMaxConnectCount = 3;
    public boolean mAutoConnecting = false;
    public int mAutoConnectBtCount = 3;
    public String mUnpairAddress = "";
    public int mBtConnectState = 0;
    private WindowManager.LayoutParams wmBtClickParams = new WindowManager.LayoutParams();
    private View mBtClickView = null;
    private boolean mShowBtClick = false;
    private WindowManager.LayoutParams wmParams = new WindowManager.LayoutParams();
    private WindowManager wm = null;
    private ViewGroup mBluetoothView = null;
    private boolean mShowBluetooth = false;
    private int mWidth = 0;
    private int mHeight = 0;
    private int mNavigationBarHeight = 0;
    List<String> mAddressList = new ArrayList();
    List<ItemBeanBase> mItemList = new ArrayList();
    int mDeviceId = 1000;
    Map<Integer, BluetoothDevice> mValueMap = new HashMap();
    private String mBTCurAddress = "";
    private final Runnable mRunnable = new Runnable() { // from class: com.szchoiceway.eventcenter.manager.BluetoothManage$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.connectBluetooth();
        }
    };
    private View.OnTouchListener onBtClickTouchListener = new View.OnTouchListener() { // from class: com.szchoiceway.eventcenter.manager.BluetoothManage.1
        float downX = 0.0f;
        float downY = 0.0f;
        int oddOffsetX = 0;
        int oddOffsetY = 0;

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Log.i(BluetoothManage.TAG, "onTouch event.getAction(): " + motionEvent.getAction());
            int action = motionEvent.getAction();
            if (action == 0) {
                this.downX = motionEvent.getX();
                this.downY = motionEvent.getY();
                this.oddOffsetX = BluetoothManage.this.wmBtClickParams.x;
                this.oddOffsetY = BluetoothManage.this.wmBtClickParams.y;
            } else if (action == 1) {
                int i = BluetoothManage.this.wmBtClickParams.x;
                int i2 = BluetoothManage.this.wmBtClickParams.y;
                if (Math.abs(i - this.oddOffsetX) <= 20 && Math.abs(i2 - this.oddOffsetY) <= 20) {
                    if (!BluetoothManage.this.mShowBluetooth) {
                        BluetoothManage.this.showBluetoothWnd();
                    } else {
                        BluetoothManage.this.hideBluetoothWnd();
                    }
                }
            } else if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                WindowManager.LayoutParams layoutParams = BluetoothManage.this.wmBtClickParams;
                layoutParams.x = (int) (layoutParams.x + ((x - this.downX) / 3.0f));
                WindowManager.LayoutParams layoutParams2 = BluetoothManage.this.wmBtClickParams;
                layoutParams2.y = (int) (layoutParams2.y + ((y - this.downY) / 3.0f));
                BluetoothManage.this.updateBtClickWnd();
            }
            return true;
        }
    };
    private View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.szchoiceway.eventcenter.manager.BluetoothManage.2
        float downX = 0.0f;
        float downY = 0.0f;
        int oddOffsetX = 0;
        int oddOffsetY = 0;

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.downX = motionEvent.getX();
                this.downY = motionEvent.getY();
                this.oddOffsetX = BluetoothManage.this.wmParams.x;
                this.oddOffsetY = BluetoothManage.this.wmParams.y;
            } else if (action == 1) {
                int i = BluetoothManage.this.wmParams.x;
                int i2 = BluetoothManage.this.wmParams.y;
                if (Math.abs(i - this.oddOffsetX) <= 20) {
                    Math.abs(i2 - this.oddOffsetY);
                }
            } else if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                WindowManager.LayoutParams layoutParams = BluetoothManage.this.wmParams;
                layoutParams.x = (int) (layoutParams.x + ((x - this.downX) / 3.0f));
                WindowManager.LayoutParams layoutParams2 = BluetoothManage.this.wmParams;
                layoutParams2.y = (int) (layoutParams2.y + ((y - this.downY) / 3.0f));
                if (BluetoothManage.this.wmParams.x < 0) {
                    BluetoothManage.this.wmParams.x = 0;
                }
                BluetoothManage.this.updateBluetoothWnd();
            }
            return true;
        }
    };
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.szchoiceway.eventcenter.manager.BluetoothManage.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.CloseBluetoothWnd) {
                BluetoothManage.this.hideBluetoothWnd();
            } else {
                if (id != R.id.btnOpenBluetooth) {
                    return;
                }
                BluetoothUtil.openOrCloseBluetooth(BluetoothManage.this.mBluetoothAdapter);
            }
        }
    };
    private boolean isDialogShow = false;
    private MediaSession mediaSession = null;
    private MediaMetadata.Builder mBuilder = new MediaMetadata.Builder();
    private PlaybackState.Builder mPlayBuilder = new PlaybackState.Builder();

    public BluetoothManage(EventService eventService) {
        this.mAutoConnectBT = false;
        this.mContext = eventService;
        Log.i(TAG, "BluetoothManage mContext: " + this.mContext);
        this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        registerReceiver();
        connectBluetooth(3000L);
        this.mAutoConnectBT = true;
        initBtClickWnd();
        initBluetoohWnd();
        initMediaSession();
        new CheckThread(this, eventService.getMainThreadHandler()).start();
    }

    public void onDestroy() {
        this.mAutoConnectBT = false;
        this.mAutoConnecting = false;
        unregisterReceiver();
        ThreadUtil.get().removeCallbacks(this.mRunnable);
    }

    public void registerReceiver() {
        if (this.register) {
            unregisterReceiver();
        }
        if (this.mContext != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.adapter.action.LOCAL_NAME_CHANGED");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
            this.mContext.registerReceiver(this.mBluetoothStateReceiver, intentFilter);
            this.register = true;
        }
        Log.i(TAG, "registerReceiver");
    }

    public void unregisterReceiver() {
        EventService eventService;
        if (this.register && (eventService = this.mContext) != null) {
            eventService.unregisterReceiver(this.mBluetoothStateReceiver);
            this.register = false;
        }
        DebugLog.i(TAG, "unregisterReceiver");
    }

    public class BluetoothStateReceiver extends BroadcastReceiver {
        public BluetoothStateReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.i(BluetoothManage.TAG, "onReceive:action  " + action);
            action.hashCode();
            switch (action) {
                case "android.bluetooth.adapter.action.DISCOVERY_FINISHED":
                    Log.i(BluetoothManage.TAG, "onReceive: end scan");
                    break;
                case "android.bluetooth.adapter.action.STATE_CHANGED":
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                    Log.i(BluetoothManage.TAG, "onReceive---------: " + intExtra);
                    switch (intExtra) {
                        case 10:
                        case 13:
                            Log.d(BluetoothManage.TAG, "STATE_OFF 手机蓝牙关闭");
                            BluetoothManage.this.refreshmChkOpenBluetooth();
                            break;
                        case 11:
                        case 12:
                            Log.d(BluetoothManage.TAG, "STATE_ON 手机蓝牙开启");
                            BluetoothManage.this.refreshmChkOpenBluetooth();
                            break;
                    }
                    break;
                case "android.bluetooth.adapter.action.DISCOVERY_STARTED":
                    Log.i(BluetoothManage.TAG, "onReceive: start scan");
                    if (!BluetoothManage.this.mAddressList.contains("StartScan")) {
                        BluetoothManage.this.mAddressList.add("StartScan");
                        BluetoothManage.this.mItemList.add(BluetoothManage.this.creatItemBean6(R.string.lbl_other_devices));
                        break;
                    }
                    break;
                case "android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED":
                    int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", 0);
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    Log.i(BluetoothManage.TAG, "onReceive:connectState " + intExtra2 + " | " + bluetoothDevice.getName() + " | " + bluetoothDevice.getDeviceType() + " | " + bluetoothDevice.getAddress());
                    BluetoothManage.this.mBtConnectState = intExtra2;
                    BluetoothManage.this.mContext.getMainThreadHandler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.BluetoothManage.BluetoothStateReceiver.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (BluetoothManage.this.mSetAdapter != null) {
                                BluetoothManage.this.mSetAdapter.notifyDataSetChanged();
                            }
                            BluetoothManage.this.startScan();
                        }
                    }, 111, 200L);
                    if (intExtra2 == 0) {
                        if (BluetoothManage.this.mAutoConnecting) {
                            Log.i(BluetoothManage.TAG, "handleMessage mAutoConnectBtCount: " + BluetoothManage.this.mAutoConnectBtCount);
                            BluetoothManage.this.mAutoConnecting = false;
                            BluetoothManage.this.mAutoConnectBtCount--;
                            if (BluetoothManage.this.mAutoConnectBtCount != 0) {
                                BluetoothManage.this.connectBluetooth(100L);
                            } else {
                                BluetoothManage.this.mAutoConnectBT = false;
                            }
                        }
                        break;
                    } else if (intExtra2 == 1) {
                        BluetoothManage.this.mAutoConnecting = true;
                        break;
                    } else if (intExtra2 == 2) {
                        SystemProperties.set("persist.sys.Bt.Connected.Device.Address", bluetoothDevice.getAddress());
                        ThreadUtil.get().removeCallbacks(BluetoothManage.this.mRunnable);
                        BluetoothManage.this.mAutoConnectBT = false;
                        BluetoothManage.this.mAutoConnecting = false;
                        BluetoothManage bluetoothManage = BluetoothManage.this;
                        bluetoothManage.mAutoConnectBtCount = bluetoothManage.iMaxConnectCount;
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.FOUND":
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    String name = bluetoothDevice2.getName();
                    String address = bluetoothDevice2.getAddress();
                    Log.i(BluetoothManage.TAG, "onReceive:deviceName  " + name + " | " + address);
                    if (!BluetoothManage.this.mAddressList.contains("StartScan")) {
                        BluetoothManage.this.mAddressList.add("StartScan");
                        BluetoothManage.this.mItemList.add(BluetoothManage.this.creatItemBean6(R.string.lbl_other_devices));
                    }
                    try {
                        int majorDeviceClass = bluetoothDevice2.getBluetoothClass().getMajorDeviceClass();
                        Log.i(BluetoothManage.TAG, "startScan:major " + majorDeviceClass + " | " + name);
                        if (!TextUtils.isEmpty(name) && !TextUtils.isEmpty(address) && !BluetoothManage.this.mAddressList.contains(address) && majorDeviceClass == 1024) {
                            Log.i(BluetoothManage.TAG, "onReceive deviceAddress: " + address);
                            BluetoothManage.this.mDeviceId++;
                            BluetoothManage.this.mAddressList.add(address);
                            List<ItemBeanBase> list = BluetoothManage.this.mItemList;
                            BluetoothManage bluetoothManage2 = BluetoothManage.this;
                            list.add(bluetoothManage2.creatItemBean10(name, address, ItemConfigBase.WHAT_CONNECT_BLUETOOTH, bluetoothManage2.mDeviceId));
                            BluetoothManage.this.mValueMap.put(Integer.valueOf(BluetoothManage.this.mDeviceId), bluetoothDevice2);
                            if (BluetoothManage.this.mSetAdapter != null) {
                                BluetoothManage.this.mSetAdapter.setList(BluetoothManage.this.mItemList);
                                BluetoothManage.this.mSetAdapter.notifyDataSetChanged();
                            }
                            break;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                    break;
                case "android.bluetooth.adapter.action.LOCAL_NAME_CHANGED":
                    BluetoothManage.this.refreshmTvBluetoothName();
                    break;
                case "android.bluetooth.device.action.BOND_STATE_CHANGED":
                    try {
                        int intExtra3 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
                        BluetoothDevice bluetoothDevice3 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                        Log.i(BluetoothManage.TAG, "onReceive:bondState= " + intExtra3 + " | " + bluetoothDevice3.getAddress());
                        if (intExtra3 == 10) {
                            BluetoothManage.this.startScan();
                        } else if (intExtra3 == 12) {
                            BluetoothManage.this.connectBluetooth(bluetoothDevice3.getAddress(), 0L);
                            SystemProperties.set("persist.sys.Bt.Connected.Device.Address", bluetoothDevice3.getAddress());
                            ThreadUtil.get().removeCallbacks(BluetoothManage.this.mRunnable);
                        }
                        break;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return;
                    }
                    break;
            }
        }
    }

    public void connectBluetooth() {
        Log.i(TAG, "connectBluetooth mBTCurAddress: " + this.mBTCurAddress);
        BluetoothUtil.connectBluetooth(this.mContext, this.mBluetoothAdapter, this.mBTCurAddress);
    }

    public void connectBluetooth(long j) {
        connectBluetooth(SystemProperties.get("persist.sys.Bt.Connected.Device.Address"), j);
    }

    public void connectBluetooth(String str, long j) {
        Log.i(TAG, "connectBluetooth address: " + str + ", delayMillis: " + j);
        if (str == null || str.length() == 0) {
            return;
        }
        this.mBTCurAddress = str;
        ThreadUtil.get().removeCallbacks(this.mRunnable);
        ThreadUtil.runInUiThread(this.mRunnable, j);
    }

    public void sendNightMode(boolean z) {
        hideBtClickWnd();
        hideBluetoothWnd();
        initBtClickWnd();
        initBluetoohWnd();
    }

    public void initBtClickWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        View view = this.mBtClickView;
        if (view != null && view.isAttachedToWindow()) {
            this.wm.removeView(this.mBtClickView);
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getMetrics(displayMetrics);
        this.mWidth = displayMetrics.widthPixels;
        this.mHeight = displayMetrics.heightPixels + this.mNavigationBarHeight;
        Log.i(TAG, "initBtClickWnd mHeight = " + this.mHeight + ", navbar = " + this.mNavigationBarHeight);
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        Log.i(TAG, "initBtClickWnd dm.heightPixels = " + displayMetrics.heightPixels);
        this.wmBtClickParams.type = 2003;
        this.wmBtClickParams.flags = 8;
        this.wmBtClickParams.format = 1;
        this.wmBtClickParams.gravity = BadgeDrawable.TOP_START;
        this.wmBtClickParams.width = -2;
        this.wmBtClickParams.height = -2;
        Log.i(TAG, "initBtClickWnd wmBtClickParams.width: " + this.wmBtClickParams.width);
        Log.i(TAG, "initBtClickWnd wmBtClickParams.height: " + this.wmBtClickParams.height);
        this.wmBtClickParams.x = -this.mWidth;
        this.wmBtClickParams.y = this.mContext.getEvtApp().getStatusBarHeight();
        if (this.mContext.getEvtApp().isHorizontal()) {
            this.mBtClickView = View.inflate(this.mContext, R.layout.layout_bluetooth_click_wnd_land, null);
        } else {
            this.mBtClickView = View.inflate(this.mContext, R.layout.layout_bluetooth_click_wnd, null);
        }
        Log.i(TAG, "initBtClickWnd mBtClickView: " + this.mBtClickView);
        View view2 = this.mBtClickView;
        if (view2 != null) {
            view2.setOnTouchListener(this.onBtClickTouchListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBtClickWnd() {
        View view;
        if (this.wm == null || (view = this.mBtClickView) == null || view.getParent() != null || this.mShowBtClick) {
            return;
        }
        this.wm.addView(this.mBtClickView, this.wmBtClickParams);
        this.mShowBtClick = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideBtClickWnd() {
        View view;
        if (this.wm == null || (view = this.mBtClickView) == null || view.getParent() == null || !this.mShowBtClick) {
            return;
        }
        this.wm.removeView(this.mBtClickView);
        this.mShowBtClick = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBtClickWnd() {
        View view;
        if (this.wm == null || (view = this.mBtClickView) == null || view.getParent() == null || !this.mShowBtClick) {
            return;
        }
        this.wm.updateViewLayout(this.mBtClickView, this.wmBtClickParams);
    }

    public void initBluetoohWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        ViewGroup viewGroup = this.mBluetoothView;
        if (viewGroup != null && viewGroup.isAttachedToWindow()) {
            this.wm.removeView(this.mBluetoothView);
        }
        if (this.mContext.getEvtApp() != null) {
            this.mNavigationBarHeight = this.mContext.getEvtApp().getNavigationBarHeight();
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.wm.getDefaultDisplay().getMetrics(displayMetrics);
        this.mWidth = displayMetrics.widthPixels;
        this.mHeight = displayMetrics.heightPixels + this.mNavigationBarHeight;
        Log.i(TAG, "initBluetoohWnd mHeight = " + this.mHeight + ", navbar = " + this.mNavigationBarHeight);
        this.wm.getDefaultDisplay().getRealMetrics(displayMetrics);
        Log.i(TAG, "initBluetoohWnd dm.heightPixels = " + displayMetrics.heightPixels);
        this.mBluetoothView = (ViewGroup) View.inflate(this.mContext, R.layout.layout_bluetooth_wnd, null);
        this.wmParams.type = 2003;
        this.wmParams.flags = 1288;
        this.wmParams.format = 1;
        this.wmParams.gravity = 81;
        this.wmParams.width = this.mWidth;
        this.wmParams.height = 600;
        Log.i(TAG, "initBluetoohWnd wmParams.width: " + this.wmParams.width);
        Log.i(TAG, "initBluetoohWnd wmParams.height: " + this.wmParams.height);
        initView(this.mBluetoothView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showBluetoothWnd() {
        ViewGroup viewGroup;
        if (this.wm == null || (viewGroup = this.mBluetoothView) == null || viewGroup.getParent() != null || this.mShowBluetooth) {
            return;
        }
        this.wm.addView(this.mBluetoothView, this.wmParams);
        this.mShowBluetooth = true;
        refreshmChkOpenBluetooth();
        refreshmTvBluetoothName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideBluetoothWnd() {
        ViewGroup viewGroup;
        if (this.wm == null || (viewGroup = this.mBluetoothView) == null || viewGroup.getParent() == null || !this.mShowBluetooth) {
            return;
        }
        this.wm.removeView(this.mBluetoothView);
        this.mShowBluetooth = false;
        BluetoothUtil.stopScan(this.mBluetoothAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBluetoothWnd() {
        ViewGroup viewGroup;
        if (this.wm == null || (viewGroup = this.mBluetoothView) == null || viewGroup.getParent() == null || !this.mShowBluetooth) {
            return;
        }
        this.wm.updateViewLayout(this.mBluetoothView, this.wmParams);
    }

    private void initView(View view) {
        if (view == null) {
            return;
        }
        this.mTvBluetoothName = (DayNightTextView) view.findViewById(R.id.tvBluetoothName);
        this.mChkOpenBluetooth = (CheckBox) view.findViewById(R.id.chkOpenBluetooth);
        int[] iArr = {R.id.btnOpenBluetooth, R.id.btnSetBluetoothName, R.id.CloseBluetoothWnd};
        for (int i = 0; i < 3; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.onClickListener);
            }
        }
        initListView(view);
        refreshmChkOpenBluetooth();
        refreshmTvBluetoothName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshmChkOpenBluetooth() {
        if (this.mChkOpenBluetooth != null) {
            boolean zIsBluetoothOpen = BluetoothUtil.isBluetoothOpen(this.mBluetoothAdapter);
            this.mChkOpenBluetooth.setChecked(zIsBluetoothOpen);
            ListView listView = this.mBluetoothListView;
            if (listView != null) {
                listView.setVisibility(zIsBluetoothOpen ? 0 : 8);
            }
            if (zIsBluetoothOpen) {
                startScan();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshmTvBluetoothName() {
        if (this.mTvBluetoothName != null) {
            this.mTvBluetoothName.setText(BluetoothUtil.getBluetoothName(this.mBluetoothAdapter));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startScan() {
        this.mValueMap.clear();
        this.mAddressList.clear();
        this.mItemList.clear();
        this.mDeviceId = 1000;
        BluetoothUtil.startScan(this.mBluetoothAdapter);
        Set<BluetoothDevice> pairedDevices = BluetoothUtil.getPairedDevices(this.mBluetoothAdapter);
        if (pairedDevices == null || pairedDevices.size() <= 0) {
            return;
        }
        this.mItemList.add(creatItemBean6(R.string.lbl_paired_devices));
        for (BluetoothDevice bluetoothDevice : pairedDevices) {
            String name = bluetoothDevice.getName();
            String address = bluetoothDevice.getAddress();
            try {
                int majorDeviceClass = bluetoothDevice.getBluetoothClass().getMajorDeviceClass();
                Log.i(TAG, "startScan:major " + majorDeviceClass + " | " + name);
                if (!TextUtils.isEmpty(address) && !this.mAddressList.contains(address) && majorDeviceClass == 1024) {
                    this.mDeviceId++;
                    this.mAddressList.add(address);
                    this.mItemList.add(creatItemBean10(name, address, ItemConfigBase.WHAT_CONNECT_BLUETOOTH_PAIRED, this.mDeviceId));
                    this.mValueMap.put(Integer.valueOf(this.mDeviceId), bluetoothDevice);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SetAdapter setAdapter = this.mSetAdapter;
        if (setAdapter != null) {
            setAdapter.setList(this.mItemList);
            this.mSetAdapter.notifyDataSetChanged();
        }
    }

    public ItemBean6 creatItemBean6(int i) {
        ItemBean6 itemBean6 = new ItemBean6();
        itemBean6.setTitleStrId(i);
        return itemBean6;
    }

    public ItemBean10 creatItemBean10(String str, String str2, String str3, int i) {
        ItemBean10 itemBean10 = new ItemBean10();
        itemBean10.setName(str);
        itemBean10.setKey(str2);
        itemBean10.setWhat(str3);
        itemBean10.setDeviceId(i);
        return itemBean10;
    }

    private void initListView(View view) {
        if (view == null) {
            return;
        }
        this.mBluetoothListView = (ListView) view.findViewById(R.id.bluetoothList);
        SetAdapter setAdapter = new SetAdapter(this.mContext);
        this.mSetAdapter = setAdapter;
        setAdapter.setFunctionListener(new SetAdapter.FunctionListener() { // from class: com.szchoiceway.eventcenter.manager.BluetoothManage.4
            @Override // com.szchoiceway.eventcenter.adapter.SetAdapter.FunctionListener
            public String getStrValueByTag(int i) {
                return "";
            }

            @Override // com.szchoiceway.eventcenter.adapter.SetAdapter.FunctionListener
            public int getValueByTag(int i) {
                try {
                    return BluetoothUtil.isDeviceConnected(BluetoothManage.this.mBluetoothAdapter, BluetoothManage.this.mValueMap.get(Integer.valueOf(i)).getAddress()) ? 1 : 0;
                } catch (Exception unused) {
                    return 0;
                }
            }

            @Override // com.szchoiceway.eventcenter.adapter.SetAdapter.FunctionListener
            public void onBtnClick(int i, String str, int i2, String str2) {
                str2.hashCode();
                switch (str2) {
                    case "Connect_bluetooth_paired":
                    case "Connect_bluetooth":
                        if (BluetoothUtil.isDeviceConnected(BluetoothManage.this.mBluetoothAdapter, str)) {
                            BluetoothUtil.disconnectBluetooth(BluetoothManage.this.mBluetoothAdapter, str);
                            break;
                        } else {
                            BluetoothManage.this.connectBluetooth(str, 0L);
                            break;
                        }
                        break;
                    case "Unpair_bluetooth":
                        BluetoothManage.this.mUnpairAddress = str;
                        BluetoothManage.this.showDialog();
                        break;
                }
            }
        });
        ListView listView = this.mBluetoothListView;
        if (listView != null) {
            listView.setAdapter((ListAdapter) this.mSetAdapter);
        }
    }

    public void showDialog() {
        if (this.isDialogShow) {
            return;
        }
        if (this.mTipsDialog == null) {
            Resources resources = this.mContext.getResources();
            this.mContext.getEvtApp();
            MultipleUtils.setCustomDensity(null, resources, EventApp.getOrientation());
            AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
            builder.setTitle(R.string.lbl_unpair);
            this.mTipsDialog = builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.manager.BluetoothManage.6
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    BluetoothManage.this.hideDialog();
                }
            }).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.manager.BluetoothManage.5
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (BluetoothManage.this.mUnpairAddress != null && BluetoothManage.this.mUnpairAddress.length() > 0) {
                        BluetoothUtil.unPairBluetooth(BluetoothManage.this.mBluetoothAdapter, BluetoothManage.this.mUnpairAddress);
                    }
                    BluetoothManage.this.hideDialog();
                }
            }).create();
            new ViewGroup.LayoutParams(-1, -1);
            this.mTipsDialog.setCancelable(false);
            this.mTipsDialog.setCanceledOnTouchOutside(false);
            this.mTipsDialog.setIcon(R.drawable.radar_tanhao);
            this.mTipsDialog.getWindow().setType(2038);
        }
        this.mTipsDialog.show();
        this.isDialogShow = true;
    }

    public void hideDialog() {
        if (this.isDialogShow) {
            this.mTipsDialog.dismiss();
        }
    }

    private class CheckThread extends Thread {
        BluetoothManage mBluetoothManage;
        private Handler mHandler;
        WeakReference<BluetoothManage> mWeakReference;
        boolean running = true;
        private boolean isAtslcarconsoleOld = false;

        public CheckThread(BluetoothManage bluetoothManage, Handler handler) {
            WeakReference<BluetoothManage> weakReference = new WeakReference<>(bluetoothManage);
            this.mWeakReference = weakReference;
            this.mBluetoothManage = weakReference.get();
            this.mHandler = handler;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (this.running) {
                SystemClock.sleep(1500L);
                try {
                    boolean z = false;
                    if ("com.android.atslcarconsole".equals(EventUtils.getTopPackageName(BluetoothManage.this.mContext, 0)) && BluetoothManage.this.mBluetoothAdapter.getConnectionState() != 2) {
                        z = true;
                    }
                    if (this.isAtslcarconsoleOld != z) {
                        Log.i(BluetoothManage.TAG, "run: isAtslcarconsole = " + z);
                        Log.i(BluetoothManage.TAG, "run mBluetoothAdapter.getConnectionState(): " + BluetoothManage.this.mBluetoothAdapter.getConnectionState());
                        this.isAtslcarconsoleOld = z;
                        BluetoothManage.this.notifyOriginalPagerState(z);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        public void stopThread() {
            this.running = false;
        }
    }

    public void notifyOriginalPagerState(final boolean z) {
        this.mContext.getMainThreadHandler().post(new Runnable() { // from class: com.szchoiceway.eventcenter.manager.BluetoothManage.7
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    BluetoothManage.this.showBtClickWnd();
                } else {
                    BluetoothManage.this.hideBtClickWnd();
                    BluetoothManage.this.hideBluetoothWnd();
                }
            }
        });
    }

    public void initMediaSession() {
        if (this.mediaSession == null) {
            this.mediaSession = new MediaSession(this.mContext, "zxwMediaInfo");
        }
        this.mediaSession.setActive(true);
    }

    public void setMediaSessionInfor(int i, int i2, int i3, String str, String str2, String str3) {
        if (this.mediaSession != null) {
            int i4 = i == 1 ? 3 : 2;
            PlaybackState.Builder builder = this.mPlayBuilder;
            if (builder != null) {
                builder.setState(i4, i2, 1.0f);
                this.mediaSession.setPlaybackState(this.mPlayBuilder.build());
            }
            MediaMetadata.Builder builder2 = this.mBuilder;
            if (builder2 != null) {
                builder2.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, i3);
                this.mBuilder.putString(MediaMetadataCompat.METADATA_KEY_ALBUM, str2);
                this.mBuilder.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, str3);
                this.mBuilder.putString(MediaMetadataCompat.METADATA_KEY_TITLE, str);
                this.mediaSession.setMetadata(this.mBuilder.build());
            }
        }
    }
}
