package com.szchoiceway.canbus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public class DoorInfoWindow extends View implements View.OnClickListener {
    private static final int MSG_ACCORD_CAN_INFOR = 1026;
    private static final int MSG_AUTO_HIDE_DOOR_INFOR = 1027;
    private static final int MSG_CAR_DOOR_INFOR = 1025;
    private static final String TAG = "DoorInfoWindow";
    private static CanApp mApp;
    private boolean bRearDoorSet;
    private boolean bRegister;
    private boolean bRightPeptide;
    private int iDataOld;
    private ImageView imgMinFrontLeftDoor;
    private ImageView imgMinFrontRightDoor;
    private ImageView imgMinHeadDoor;
    private ImageView imgMinRearLeftDoor;
    private ImageView imgMinRearRightDoor;
    private ImageView imgMinTailDoor;
    private RelativeLayout lytCarDoorPane;
    private int mCustomerType;
    private View mFloatView;
    private boolean mFloatWndIsShow;
    private boolean mIsAddView;
    private int mLogoType;
    private View mMainView;
    private CarDoorModule mModule;
    private boolean mNeedtoShowCarDoorTip;
    private boolean mNightMode;
    private int mOldDoorData;
    private SysProviderOpt mProvider;
    private int mSystemTitleHeight;
    private int mUINumber;
    private Handler mhander;
    private boolean showCarInforWndEnable;
    private WindowManager wm;
    private WindowManager.LayoutParams wmMinDoorParams;
    private WindowManager.LayoutParams wmParams;

    public DoorInfoWindow(Context context) {
        super(context);
        this.mMainView = null;
        this.wmParams = new WindowManager.LayoutParams();
        this.wm = null;
        this.mIsAddView = false;
        this.showCarInforWndEnable = true;
        this.mModule = new CarDoorModule();
        this.imgMinHeadDoor = null;
        this.imgMinFrontLeftDoor = null;
        this.imgMinRearLeftDoor = null;
        this.imgMinFrontRightDoor = null;
        this.imgMinRearRightDoor = null;
        this.imgMinTailDoor = null;
        this.mFloatView = null;
        this.wmMinDoorParams = new WindowManager.LayoutParams();
        this.mFloatWndIsShow = false;
        this.lytCarDoorPane = null;
        this.mProvider = null;
        this.mUINumber = 0;
        this.mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
        this.mLogoType = 0;
        this.mCustomerType = 0;
        this.bRightPeptide = false;
        this.bRearDoorSet = false;
        this.mNeedtoShowCarDoorTip = false;
        this.mOldDoorData = 0;
        this.iDataOld = 0;
        this.mhander = new Handler() { // from class: com.szchoiceway.canbus.DoorInfoWindow.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                int i;
                switch (msg.what) {
                    case 1025:
                        DoorInfoWindow doorInfoWindow = DoorInfoWindow.this;
                        doorInfoWindow.bRearDoorSet = doorInfoWindow.mProvider.getRecordBoolean(SysProviderOpt.SYS_REAR_DOOR_TIP_SET, false);
                        DoorInfoWindow doorInfoWindow2 = DoorInfoWindow.this;
                        doorInfoWindow2.bRightPeptide = doorInfoWindow2.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", DoorInfoWindow.this.bRightPeptide);
                        int i2 = msg.arg1 & 31;
                        if (DoorInfoWindow.this.iDataOld != i2) {
                            DoorInfoWindow.this.iDataOld = i2;
                            if ((i2 & 31) > 0) {
                                DoorInfoWindow.this.mNeedtoShowCarDoorTip = true;
                                if (DoorInfoWindow.this.lytCarDoorPane != null) {
                                    DoorInfoWindow.this.lytCarDoorPane.setVisibility(0);
                                }
                            } else {
                                DoorInfoWindow.this.mNeedtoShowCarDoorTip = false;
                                if (DoorInfoWindow.this.lytCarDoorPane != null) {
                                    DoorInfoWindow.this.lytCarDoorPane.setVisibility(8);
                                }
                                DoorInfoWindow.this.hideMinCarDoorTipWnd();
                            }
                            if ((i2 & 1) > 0) {
                                if (DoorInfoWindow.this.imgMinTailDoor != null) {
                                    DoorInfoWindow.this.imgMinTailDoor.setVisibility(0);
                                }
                            } else if (DoorInfoWindow.this.imgMinTailDoor != null) {
                                DoorInfoWindow.this.imgMinTailDoor.setVisibility(8);
                            }
                            if (DoorInfoWindow.this.bRearDoorSet) {
                                if ((i2 & 2) > 0) {
                                    if (DoorInfoWindow.this.imgMinRearLeftDoor != null) {
                                        DoorInfoWindow.this.imgMinRearLeftDoor.setVisibility(0);
                                    }
                                } else if (DoorInfoWindow.this.imgMinRearLeftDoor != null) {
                                    DoorInfoWindow.this.imgMinRearLeftDoor.setVisibility(8);
                                }
                                if ((i2 & 4) > 0) {
                                    if (DoorInfoWindow.this.imgMinRearRightDoor != null) {
                                        DoorInfoWindow.this.imgMinRearRightDoor.setVisibility(0);
                                    }
                                } else if (DoorInfoWindow.this.imgMinRearRightDoor != null) {
                                    DoorInfoWindow.this.imgMinRearRightDoor.setVisibility(8);
                                }
                            } else {
                                if ((i2 & 2) > 0) {
                                    if (DoorInfoWindow.this.imgMinRearRightDoor != null) {
                                        DoorInfoWindow.this.imgMinRearRightDoor.setVisibility(0);
                                    }
                                } else if (DoorInfoWindow.this.imgMinRearRightDoor != null) {
                                    DoorInfoWindow.this.imgMinRearRightDoor.setVisibility(8);
                                }
                                if ((i2 & 4) > 0) {
                                    if (DoorInfoWindow.this.imgMinRearLeftDoor != null) {
                                        DoorInfoWindow.this.imgMinRearLeftDoor.setVisibility(0);
                                    }
                                } else if (DoorInfoWindow.this.imgMinRearLeftDoor != null) {
                                    DoorInfoWindow.this.imgMinRearLeftDoor.setVisibility(8);
                                }
                            }
                            int i3 = DoorInfoWindow.this.bRightPeptide ? ((i2 >> 1) & 40) + ((i2 << 1) & 80) : i2;
                            if ((i3 & 8) > 0) {
                                if (DoorInfoWindow.this.imgMinFrontRightDoor != null) {
                                    DoorInfoWindow.this.imgMinFrontRightDoor.setVisibility(0);
                                }
                            } else if (DoorInfoWindow.this.imgMinFrontRightDoor != null) {
                                DoorInfoWindow.this.imgMinFrontRightDoor.setVisibility(8);
                            }
                            if ((i3 & 16) > 0) {
                                if (DoorInfoWindow.this.imgMinFrontLeftDoor != null) {
                                    DoorInfoWindow.this.imgMinFrontLeftDoor.setVisibility(0);
                                }
                            } else if (DoorInfoWindow.this.imgMinFrontLeftDoor != null) {
                                DoorInfoWindow.this.imgMinFrontLeftDoor.setVisibility(8);
                            }
                            if (DoorInfoWindow.this.mOldDoorData != i2) {
                                DoorInfoWindow.this.mOldDoorData = i2;
                            }
                            if (DoorInfoWindow.this.mNeedtoShowCarDoorTip) {
                                if (DoorInfoWindow.this.mIsAddView) {
                                    DoorInfoWindow.this.hideMinCarDoorTipWnd();
                                } else {
                                    DoorInfoWindow.this.showMinCarDoorTipWnd();
                                }
                            }
                            break;
                        }
                        break;
                    case DoorInfoWindow.MSG_ACCORD_CAN_INFOR /* 1026 */:
                        if (DoorInfoWindow.this.mUINumber != 108 && DoorInfoWindow.this.mUINumber != 126 && DoorInfoWindow.this.mUINumber != 127 && DoorInfoWindow.this.mUINumber != 10022 && DoorInfoWindow.this.iDataOld != (i = msg.arg1 & EventUtils.CARTYPE_Cruiser_100_LOW_AUTO)) {
                            DoorInfoWindow.this.iDataOld = i;
                            if (i > 0) {
                                DoorInfoWindow.this.mNeedtoShowCarDoorTip = true;
                                if (DoorInfoWindow.this.lytCarDoorPane != null) {
                                    DoorInfoWindow.this.lytCarDoorPane.setVisibility(0);
                                }
                            } else {
                                DoorInfoWindow.this.mNeedtoShowCarDoorTip = false;
                                if (DoorInfoWindow.this.lytCarDoorPane != null) {
                                    DoorInfoWindow.this.lytCarDoorPane.setVisibility(8);
                                }
                                DoorInfoWindow.this.hideMinCarDoorTipWnd();
                            }
                            DoorInfoWindow doorInfoWindow3 = DoorInfoWindow.this;
                            doorInfoWindow3.bRearDoorSet = doorInfoWindow3.mProvider.getRecordBoolean(SysProviderOpt.SYS_REAR_DOOR_TIP_SET, false);
                            DoorInfoWindow doorInfoWindow4 = DoorInfoWindow.this;
                            doorInfoWindow4.bRightPeptide = doorInfoWindow4.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", DoorInfoWindow.this.bRightPeptide);
                            if ((i & 8) > 0) {
                                if (DoorInfoWindow.this.imgMinTailDoor != null) {
                                    DoorInfoWindow.this.imgMinTailDoor.setVisibility(0);
                                }
                            } else if (DoorInfoWindow.this.imgMinTailDoor != null) {
                                DoorInfoWindow.this.imgMinTailDoor.setVisibility(8);
                            }
                            if (DoorInfoWindow.this.bRearDoorSet) {
                                if ((i & 16) > 0) {
                                    if (DoorInfoWindow.this.imgMinRearLeftDoor != null) {
                                        DoorInfoWindow.this.imgMinRearLeftDoor.setVisibility(0);
                                    }
                                } else if (DoorInfoWindow.this.imgMinRearLeftDoor != null) {
                                    DoorInfoWindow.this.imgMinRearLeftDoor.setVisibility(8);
                                }
                                if ((i & 32) > 0) {
                                    if (DoorInfoWindow.this.imgMinRearRightDoor != null) {
                                        DoorInfoWindow.this.imgMinRearRightDoor.setVisibility(0);
                                    }
                                } else if (DoorInfoWindow.this.imgMinRearRightDoor != null) {
                                    DoorInfoWindow.this.imgMinRearRightDoor.setVisibility(8);
                                }
                            } else {
                                if ((i & 16) > 0) {
                                    if (DoorInfoWindow.this.imgMinRearRightDoor != null) {
                                        DoorInfoWindow.this.imgMinRearRightDoor.setVisibility(0);
                                    }
                                } else if (DoorInfoWindow.this.imgMinRearRightDoor != null) {
                                    DoorInfoWindow.this.imgMinRearRightDoor.setVisibility(8);
                                }
                                if ((i & 32) > 0) {
                                    if (DoorInfoWindow.this.imgMinRearLeftDoor != null) {
                                        DoorInfoWindow.this.imgMinRearLeftDoor.setVisibility(0);
                                    }
                                } else if (DoorInfoWindow.this.imgMinRearLeftDoor != null) {
                                    DoorInfoWindow.this.imgMinRearLeftDoor.setVisibility(8);
                                }
                            }
                            int i4 = DoorInfoWindow.this.bRightPeptide ? ((i >> 1) & 80) + ((i << 1) & EventUtils.CARTYPE_K5_HI) : i;
                            if ((i4 & 64) > 0) {
                                if (DoorInfoWindow.this.imgMinFrontRightDoor != null) {
                                    DoorInfoWindow.this.imgMinFrontRightDoor.setVisibility(0);
                                }
                            } else if (DoorInfoWindow.this.imgMinFrontRightDoor != null) {
                                DoorInfoWindow.this.imgMinFrontRightDoor.setVisibility(8);
                            }
                            if ((i4 & 128) > 0) {
                                if (DoorInfoWindow.this.imgMinFrontLeftDoor != null) {
                                    DoorInfoWindow.this.imgMinFrontLeftDoor.setVisibility(0);
                                }
                            } else if (DoorInfoWindow.this.imgMinFrontLeftDoor != null) {
                                DoorInfoWindow.this.imgMinFrontLeftDoor.setVisibility(8);
                            }
                            if ((i & 4) > 0) {
                                if (DoorInfoWindow.this.imgMinHeadDoor != null) {
                                    DoorInfoWindow.this.imgMinHeadDoor.setVisibility(0);
                                }
                            } else if (DoorInfoWindow.this.imgMinHeadDoor != null) {
                                DoorInfoWindow.this.imgMinHeadDoor.setVisibility(8);
                            }
                            if (DoorInfoWindow.this.mOldDoorData != i) {
                                DoorInfoWindow.this.mOldDoorData = i;
                            }
                            if (DoorInfoWindow.this.mNeedtoShowCarDoorTip) {
                                if (DoorInfoWindow.this.mIsAddView) {
                                    DoorInfoWindow.this.hideMinCarDoorTipWnd();
                                } else {
                                    DoorInfoWindow.this.showMinCarDoorTipWnd();
                                }
                            }
                            break;
                        }
                        break;
                    case DoorInfoWindow.MSG_AUTO_HIDE_DOOR_INFOR /* 1027 */:
                        DoorInfoWindow.this.hideMinCarDoorTipWnd();
                        break;
                }
            }
        };
        this.bRegister = false;
        CanApp canApp = (CanApp) this.mContext.getApplicationContext();
        mApp = canApp;
        this.mProvider = canApp.getProvider();
        this.mCustomerType = mApp.getmCustomerType();
        this.mLogoType = mApp.getLogoType();
        this.mUINumber = mApp.getmUINumber();
        this.mSystemTitleHeight = mApp.getStatusBarHeight();
        registerReceiver();
        createMinCarDoorTipWnd();
        Log.i(TAG, "*****DoorInfoWindow()*****");
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unregisterReceiver();
        Log.i(TAG, "onDetachedFromWindow");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        Log.d(TAG, "onConfigurationChanged" + newConfig);
        Log.d(TAG, "onConfigurationChanged(). uiMode = " + newConfig.uiMode);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
        }
    }

    private void createMinCarDoorTipWnd() {
        Log.i(TAG, "*****createMinCarDoorTipWnd()*****");
        MultipleUtils.setCustomDensity(null, getResources(), 1);
        this.mFloatView = View.inflate(this.mContext, R.layout.float_car_infor, null);
        int i = this.mCustomerType;
        if (i == 53 || i == 4) {
            int i2 = this.mLogoType;
            if (i2 == 162 || i2 == 161 || i2 == 250 || i2 == 220 || i2 == 349 || i2 == 353 || i2 == 210 || i2 == 211 || i2 == 212 || i2 == 213 || i2 == 137 || i2 == 138 || i2 == 136 || i2 == 277) {
                this.mFloatView = View.inflate(this.mContext, R.layout.float_car_infor_siyi_pika, null);
            } else if (i2 == 282) {
                this.mFloatView = View.inflate(this.mContext, R.layout.float_car_infor_siyi_jeep, null);
            } else if (i2 == 45 || i2 == 46) {
                this.mFloatView = View.inflate(this.mContext, R.layout.float_car_infor_siyi_paoche, null);
            }
        }
        View view = this.mFloatView;
        if (view != null) {
            this.imgMinHeadDoor = (ImageView) view.findViewById(R.id.imgMinHeadDoor);
            this.imgMinFrontLeftDoor = (ImageView) this.mFloatView.findViewById(R.id.imgMinLeftFrontDoor);
            this.imgMinRearLeftDoor = (ImageView) this.mFloatView.findViewById(R.id.imgMinLeftRearDoor);
            this.imgMinFrontRightDoor = (ImageView) this.mFloatView.findViewById(R.id.imgMinRightFrontDoor);
            this.imgMinRearRightDoor = (ImageView) this.mFloatView.findViewById(R.id.imgMinRightRearDoor);
            this.imgMinTailDoor = (ImageView) this.mFloatView.findViewById(R.id.imgMinTailDoor);
            View viewFindViewById = this.mFloatView.findViewById(R.id.layDoorInfo);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
            if (this.wm == null) {
                this.wm = (WindowManager) this.mContext.getSystemService("window");
            }
            this.wmMinDoorParams.type = 2038;
            this.wmMinDoorParams.format = 1;
            this.wmMinDoorParams.flags = EventUtils.CARTYPE_LC70_LC76;
            this.wmMinDoorParams.gravity = 53;
            this.wmMinDoorParams.x = 50;
            this.wmMinDoorParams.y = this.mSystemTitleHeight + EventUtils.CARTYPE_Xtrail_OLD;
            this.wmMinDoorParams.width = (int) getResources().getDimension(R.dimen.float_car_infor_width);
            this.wmMinDoorParams.height = (int) getResources().getDimension(R.dimen.float_car_infor_height);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMinCarDoorTipWnd() {
        WindowManager windowManager;
        int i = this.mUINumber;
        if (i == 44 || i == 138 || this.mIsAddView) {
            return;
        }
        if (!this.mFloatWndIsShow) {
            View view = this.mFloatView;
            if (view != null && (windowManager = this.wm) != null) {
                windowManager.addView(view, this.wmMinDoorParams);
                this.mFloatWndIsShow = true;
            }
        } else {
            updateMinCarDoorTipWnd();
        }
        this.mhander.removeMessages(MSG_AUTO_HIDE_DOOR_INFOR);
        this.mhander.sendEmptyMessageDelayed(MSG_AUTO_HIDE_DOOR_INFOR, 10000L);
    }

    private void updateMinCarDoorTipWnd() {
        View view;
        WindowManager windowManager;
        if (!this.mFloatWndIsShow || (view = this.mFloatView) == null || (windowManager = this.wm) == null) {
            return;
        }
        windowManager.updateViewLayout(view, this.wmMinDoorParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideMinCarDoorTipWnd() {
        if (this.mFloatWndIsShow) {
            this.mhander.removeMessages(MSG_AUTO_HIDE_DOOR_INFOR);
            View view = this.mFloatView;
            if (view != null && this.wm != null && view.getParent() != null) {
                if (this.mLogoType != 15) {
                    ImageView imageView = this.imgMinTailDoor;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    ImageView imageView2 = this.imgMinRearRightDoor;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    ImageView imageView3 = this.imgMinRearLeftDoor;
                    if (imageView3 != null) {
                        imageView3.setVisibility(8);
                    }
                    ImageView imageView4 = this.imgMinFrontRightDoor;
                    if (imageView4 != null) {
                        imageView4.setVisibility(8);
                    }
                    ImageView imageView5 = this.imgMinFrontLeftDoor;
                    if (imageView5 != null) {
                        imageView5.setVisibility(8);
                    }
                }
                this.wm.removeView(this.mFloatView);
            }
            this.mFloatWndIsShow = false;
        }
    }

    void registerReceiver() {
        if (this.bRegister) {
            return;
        }
        this.bRegister = true;
        IntentFilter intentFilter = new IntentFilter();
        if (this.mProvider.getRecordBoolean("Sys_set_show_door_state", false)) {
            intentFilter.addAction(EventUtils.MCU_CAR_DOOR_INFO);
            intentFilter.addAction(EventUtils.ACCORD_DOOR_INFO);
        }
        this.mContext.registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        if (this.bRegister) {
            this.bRegister = false;
            this.mContext.unregisterReceiver(this.mModule);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() != R.id.layDoorInfo) {
            return;
        }
        this.mhander.sendEmptyMessage(MSG_AUTO_HIDE_DOOR_INFOR);
    }

    private class CarDoorModule extends BroadcastReceiver {
        private CarDoorModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals(EventUtils.MCU_CAR_DOOR_INFO)) {
                byte byteExtra = intent.getByteExtra(EventUtils.CAR_DOOR_DATA, (byte) 0);
                Message messageObtainMessage = DoorInfoWindow.this.mhander.obtainMessage();
                messageObtainMessage.what = 1025;
                messageObtainMessage.arg1 = byteExtra & 255;
                DoorInfoWindow.this.mhander.sendMessage(messageObtainMessage);
                return;
            }
            if (action.equals(EventUtils.ACCORD_DOOR_INFO)) {
                byte byteExtra2 = intent.getByteExtra(EventUtils.CAR_DOOR_DATA, (byte) 0);
                Message messageObtainMessage2 = DoorInfoWindow.this.mhander.obtainMessage();
                messageObtainMessage2.what = DoorInfoWindow.MSG_ACCORD_CAN_INFOR;
                messageObtainMessage2.arg1 = byteExtra2 & 255;
                DoorInfoWindow.this.mhander.sendMessage(messageObtainMessage2);
            }
        }
    }
}
