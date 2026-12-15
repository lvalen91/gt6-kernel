package com.szchoiceway;

import android.app.Instrumentation;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class CarAirClickWithVoice {
    private static final int CAR_AIR_KEY_EVT = 3333;
    private static final int CAR_AIR_KEY_RETRY_EVT = 3334;
    private static final int FAN_LEVEL = 3;
    private static final int LEFT_TEMP = 1;
    private static final int RIGHT_TEMP = 2;
    protected static final String TAG = "CarAirClickWithVoice";
    private Context mContext;
    private CarAirClickWithVoiceReceiver mModel = null;
    private String mOldLeftTemp = "left_temp";
    private String mOldRightTemp = "right_temp";
    private int mOldFanLevel = -1;
    private View mBtnPower = null;
    private View mBtnRightPower = null;
    private View mBtnFanAdd = null;
    private View mBtnFanSub = null;
    private View mBtnLeftTempAdd = null;
    private View mBtnLeftTempSub = null;
    private View mBtnRightTempAdd = null;
    private View mBtnRightTempSub = null;
    private View mBtnAuto = null;
    private View mBtnAc = null;
    private View mBtnAcMax = null;
    private View mBtnDual = null;
    private View mBtnSync = null;
    private View mBtnRear = null;
    private View mBtnInnerLoop = null;
    private View mBtnOutLoop = null;
    private View mBtnAQS = null;
    private View mBtnFWndMaxDefrost = null;
    private View mBtnRWndMaxDefrost = null;
    private View mBtnFanMid = null;
    private View mBtnFanDown = null;
    private View mBtnManIcon = null;
    private View mBtnMode = null;
    private View mBtnchkManIcon = null;
    private View mBtnchkHuafen = null;
    private View mBtnFWndDefrost = null;
    private View mBtnLeftSeatCold = null;
    private View mBtnLeftSeatHot = null;
    private View mBtnRightSeatCold = null;
    private View mBtnRightSeatHot = null;
    private View mBtnLeftSeatBackHot = null;
    private View mBtnRightSeatBackHot = null;
    private View mBtnESP = null;
    private View mBtnDoorLock = null;
    private View mBtnWheelHot = null;
    private View mBtnBaiDong = null;
    private int mLeftTempSendTime = 0;
    private int mRightTempSendTime = 0;
    private int mFanLevelSendTime = 0;
    private String strLeftTempContent = "";
    private String strRightTempContent = "";
    private float strFanLevel = 0.0f;
    private boolean mFirstCheckLeftTemp = true;
    private boolean mLeftTempAddOrSub = false;
    private boolean mFirstCheckRightTemp = true;
    private boolean mRightTempAddOrSub = false;
    private View mBtnModeAdd = null;
    public CarAirState mCarAirState = CarAirState.getCarAirStateInstance();
    public SysProviderOpt mProvider = null;
    public int mCarType = 0;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.CarAirClickWithVoice.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 1) {
                Log.i(CarAirClickWithVoice.TAG, "handleMessage: mOldLeftTemp == " + CarAirClickWithVoice.this.mOldLeftTemp + " | strLeftTempContent == " + CarAirClickWithVoice.this.strLeftTempContent + " | mCarAirState.m_byLeftTemp == " + CarAirClickWithVoice.this.mCarAirState.m_byLeftTemp);
                if (!CarAirClickWithVoice.this.mOldLeftTemp.equals(CarAirClickWithVoice.this.mCarAirState.m_byLeftTemp)) {
                    CarAirClickWithVoice carAirClickWithVoice = CarAirClickWithVoice.this;
                    carAirClickWithVoice.mOldLeftTemp = carAirClickWithVoice.mCarAirState.m_byLeftTemp;
                    CarAirClickWithVoice carAirClickWithVoice2 = CarAirClickWithVoice.this;
                    if (!carAirClickWithVoice2.isTempEquality(carAirClickWithVoice2.mCarAirState.m_byLeftTemp, CarAirClickWithVoice.this.strLeftTempContent)) {
                        if (CarAirClickWithVoice.this.mFirstCheckLeftTemp) {
                            CarAirClickWithVoice.this.mFirstCheckLeftTemp = false;
                            CarAirClickWithVoice carAirClickWithVoice3 = CarAirClickWithVoice.this;
                            if (carAirClickWithVoice3.checkTemp(carAirClickWithVoice3.mCarAirState.m_byLeftTemp, CarAirClickWithVoice.this.strLeftTempContent)) {
                                CarAirClickWithVoice.this.mLeftTempAddOrSub = true;
                            } else {
                                CarAirClickWithVoice.this.mLeftTempAddOrSub = false;
                            }
                        }
                        if (CarAirClickWithVoice.this.mLeftTempAddOrSub) {
                            if (CarAirClickWithVoice.this.mCarAirState.m_byLeftTemp.equals(CarAirClickWithVoice.this.mContext.getString(R.string.lbl_hi))) {
                                CarAirClickWithVoice.this.mOldLeftTemp = "left_temp";
                                CarAirClickWithVoice.this.mHandler.removeMessages(1);
                                CarAirClickWithVoice.this.mFirstCheckLeftTemp = true;
                                return;
                            }
                        } else if (CarAirClickWithVoice.this.mCarAirState.m_byLeftTemp.equals(CarAirClickWithVoice.this.mContext.getString(R.string.lbl_lo))) {
                            CarAirClickWithVoice.this.mOldLeftTemp = "left_temp";
                            CarAirClickWithVoice.this.mHandler.removeMessages(1);
                            CarAirClickWithVoice.this.mFirstCheckLeftTemp = true;
                            return;
                        }
                        CarAirClickWithVoice carAirClickWithVoice4 = CarAirClickWithVoice.this;
                        if (carAirClickWithVoice4.checkTemp(carAirClickWithVoice4.mCarAirState.m_byLeftTemp, CarAirClickWithVoice.this.strLeftTempContent)) {
                            if (CarAirClickWithVoice.this.mLeftTempAddOrSub) {
                                if (CarAirClickWithVoice.this.mBtnLeftTempAdd != null) {
                                    CarAirClickWithVoice.this.mBtnLeftTempAdd.performClick();
                                }
                            } else if (CarAirClickWithVoice.this.mBtnLeftTempSub != null) {
                                CarAirClickWithVoice.this.mBtnLeftTempSub.performClick();
                            }
                        } else if (!CarAirClickWithVoice.this.mLeftTempAddOrSub) {
                            if (CarAirClickWithVoice.this.mBtnLeftTempSub != null) {
                                CarAirClickWithVoice.this.mBtnLeftTempSub.performClick();
                            }
                        } else if (CarAirClickWithVoice.this.mBtnLeftTempAdd != null) {
                            CarAirClickWithVoice.this.mBtnLeftTempAdd.performClick();
                        }
                    } else {
                        CarAirClickWithVoice.this.mOldLeftTemp = "left_temp";
                        CarAirClickWithVoice.this.mHandler.removeMessages(1);
                        CarAirClickWithVoice.this.mFirstCheckLeftTemp = true;
                        return;
                    }
                } else {
                    CarAirClickWithVoice.access$4308(CarAirClickWithVoice.this);
                    if (CarAirClickWithVoice.this.mLeftTempSendTime > 10) {
                        CarAirClickWithVoice.this.mOldLeftTemp = "left_temp";
                        CarAirClickWithVoice.this.mLeftTempSendTime = 0;
                        CarAirClickWithVoice.this.mHandler.removeMessages(1);
                        CarAirClickWithVoice.this.mFirstCheckLeftTemp = true;
                        return;
                    }
                }
                CarAirClickWithVoice.this.mHandler.removeMessages(1);
                CarAirClickWithVoice.this.mHandler.sendEmptyMessageDelayed(1, 600L);
                return;
            }
            if (i == 2) {
                Log.i(CarAirClickWithVoice.TAG, "handleMessage: mOldRightTemp == " + CarAirClickWithVoice.this.mOldRightTemp + " | strRightTempContent == " + CarAirClickWithVoice.this.strRightTempContent + " | mCarAirState.m_byRighTemp == " + CarAirClickWithVoice.this.mCarAirState.m_byRighTemp);
                if (!CarAirClickWithVoice.this.mOldRightTemp.equals(CarAirClickWithVoice.this.mCarAirState.m_byRighTemp)) {
                    CarAirClickWithVoice carAirClickWithVoice5 = CarAirClickWithVoice.this;
                    carAirClickWithVoice5.mOldRightTemp = carAirClickWithVoice5.mCarAirState.m_byRighTemp;
                    CarAirClickWithVoice carAirClickWithVoice6 = CarAirClickWithVoice.this;
                    if (!carAirClickWithVoice6.isTempEquality(carAirClickWithVoice6.mCarAirState.m_byRighTemp, CarAirClickWithVoice.this.strRightTempContent)) {
                        if (CarAirClickWithVoice.this.mFirstCheckRightTemp) {
                            CarAirClickWithVoice.this.mFirstCheckRightTemp = false;
                            CarAirClickWithVoice carAirClickWithVoice7 = CarAirClickWithVoice.this;
                            if (carAirClickWithVoice7.checkTemp(carAirClickWithVoice7.mCarAirState.m_byRighTemp, CarAirClickWithVoice.this.strRightTempContent)) {
                                CarAirClickWithVoice.this.mRightTempAddOrSub = true;
                            } else {
                                CarAirClickWithVoice.this.mRightTempAddOrSub = false;
                            }
                        }
                        Log.i(CarAirClickWithVoice.TAG, "handleMessage: mRightTempAddOrSub == " + CarAirClickWithVoice.this.mRightTempAddOrSub + " | mFirstCheckRightTemp ==" + CarAirClickWithVoice.this.mFirstCheckRightTemp);
                        if (CarAirClickWithVoice.this.mRightTempAddOrSub) {
                            if (CarAirClickWithVoice.this.mCarAirState.m_byRighTemp.equals(CarAirClickWithVoice.this.mContext.getString(R.string.lbl_hi))) {
                                CarAirClickWithVoice.this.mOldRightTemp = "right_temp";
                                CarAirClickWithVoice.this.mHandler.removeMessages(2);
                                CarAirClickWithVoice.this.mFirstCheckRightTemp = true;
                                return;
                            }
                        } else if (CarAirClickWithVoice.this.mCarAirState.m_byRighTemp.equals(CarAirClickWithVoice.this.mContext.getString(R.string.lbl_lo))) {
                            CarAirClickWithVoice.this.mOldLeftTemp = "right_temp";
                            CarAirClickWithVoice.this.mHandler.removeMessages(2);
                            CarAirClickWithVoice.this.mFirstCheckRightTemp = true;
                            return;
                        }
                        CarAirClickWithVoice carAirClickWithVoice8 = CarAirClickWithVoice.this;
                        if (carAirClickWithVoice8.checkTemp(carAirClickWithVoice8.mCarAirState.m_byRighTemp, CarAirClickWithVoice.this.strRightTempContent)) {
                            if (CarAirClickWithVoice.this.mRightTempAddOrSub) {
                                if (CarAirClickWithVoice.this.mBtnRightTempAdd != null) {
                                    CarAirClickWithVoice.this.mBtnRightTempAdd.performClick();
                                }
                            } else if (CarAirClickWithVoice.this.mBtnRightTempSub != null) {
                                CarAirClickWithVoice.this.mBtnRightTempSub.performClick();
                            }
                        } else if (!CarAirClickWithVoice.this.mRightTempAddOrSub) {
                            if (CarAirClickWithVoice.this.mBtnRightTempSub != null) {
                                CarAirClickWithVoice.this.mBtnRightTempSub.performClick();
                            }
                        } else if (CarAirClickWithVoice.this.mBtnRightTempAdd != null) {
                            CarAirClickWithVoice.this.mBtnRightTempAdd.performClick();
                        }
                    } else {
                        CarAirClickWithVoice.this.mOldRightTemp = "right_temp";
                        CarAirClickWithVoice.this.mHandler.removeMessages(2);
                        CarAirClickWithVoice.this.mFirstCheckRightTemp = true;
                        return;
                    }
                } else {
                    CarAirClickWithVoice.access$4808(CarAirClickWithVoice.this);
                    if (CarAirClickWithVoice.this.mRightTempSendTime > 10) {
                        CarAirClickWithVoice.this.mOldRightTemp = "right_temp";
                        CarAirClickWithVoice.this.mRightTempSendTime = 0;
                        CarAirClickWithVoice.this.mHandler.removeMessages(2);
                        CarAirClickWithVoice.this.mFirstCheckRightTemp = true;
                        return;
                    }
                }
                CarAirClickWithVoice.this.mHandler.removeMessages(2);
                CarAirClickWithVoice.this.mHandler.sendEmptyMessageDelayed(2, 600L);
                return;
            }
            if (i == 3) {
                if (CarAirClickWithVoice.this.mOldFanLevel != CarAirClickWithVoice.this.mCarAirState.byFunStrength) {
                    CarAirClickWithVoice carAirClickWithVoice9 = CarAirClickWithVoice.this;
                    carAirClickWithVoice9.mOldFanLevel = carAirClickWithVoice9.mCarAirState.byFunStrength;
                    if (CarAirClickWithVoice.this.mCarAirState.byFunStrength == CarAirClickWithVoice.this.strFanLevel) {
                        CarAirClickWithVoice.this.mOldFanLevel = -1;
                        CarAirClickWithVoice.this.mHandler.removeMessages(3);
                        return;
                    } else if (CarAirClickWithVoice.this.mCarAirState.byFunStrength < CarAirClickWithVoice.this.strFanLevel) {
                        if (CarAirClickWithVoice.this.mBtnFanAdd != null) {
                            CarAirClickWithVoice.this.mBtnFanAdd.performClick();
                        }
                    } else if (CarAirClickWithVoice.this.mBtnFanSub != null) {
                        CarAirClickWithVoice.this.mBtnFanSub.performClick();
                    }
                } else {
                    CarAirClickWithVoice.access$5108(CarAirClickWithVoice.this);
                    if (CarAirClickWithVoice.this.mFanLevelSendTime > 5) {
                        CarAirClickWithVoice.this.mFanLevelSendTime = 0;
                        CarAirClickWithVoice.this.mOldFanLevel = -1;
                        return;
                    }
                }
                CarAirClickWithVoice.this.mHandler.removeMessages(3);
                CarAirClickWithVoice.this.mHandler.sendEmptyMessageDelayed(3, 300L);
                return;
            }
            if (i == CarAirClickWithVoice.CAR_AIR_KEY_EVT) {
                int i2 = msg.arg1;
                if (i2 == 48) {
                    if (CarAirClickWithVoice.this.mBtnBaiDong != null) {
                        CarAirClickWithVoice.this.mBtnBaiDong.performClick();
                        return;
                    }
                    return;
                }
                if (i2 == 62) {
                    if (CarAirClickWithVoice.this.mBtnSync != null) {
                        CarAirClickWithVoice.this.mBtnSync.performClick();
                        return;
                    }
                    return;
                }
                if (i2 == 51) {
                    if (CarAirClickWithVoice.this.mBtnLeftSeatBackHot != null) {
                        CarAirClickWithVoice.this.mBtnLeftSeatBackHot.performClick();
                        return;
                    }
                    return;
                }
                if (i2 != 52) {
                    switch (i2) {
                        case 0:
                            if (CarAirClickWithVoice.this.mBtnPower != null) {
                                CarAirClickWithVoice.this.mBtnPower.performClick();
                            }
                            if (CarAirClickWithVoice.this.mBtnRightPower != null) {
                                CarAirClickWithVoice.this.mBtnRightPower.performClick();
                            }
                            break;
                        case 1:
                            if (CarAirClickWithVoice.this.mBtnFanAdd != null) {
                                CarAirClickWithVoice.this.mBtnFanAdd.performClick();
                            }
                            break;
                        case 2:
                            if (CarAirClickWithVoice.this.mBtnFanSub != null) {
                                CarAirClickWithVoice.this.mBtnFanSub.performClick();
                            }
                            break;
                        case 3:
                            if (CarAirClickWithVoice.this.mBtnLeftTempAdd != null) {
                                CarAirClickWithVoice.this.mBtnLeftTempAdd.performClick();
                            }
                            break;
                        case 4:
                            if (CarAirClickWithVoice.this.mBtnLeftTempSub != null) {
                                CarAirClickWithVoice.this.mBtnLeftTempSub.performClick();
                            }
                            break;
                        case 5:
                            if (CarAirClickWithVoice.this.mBtnRightTempAdd != null) {
                                CarAirClickWithVoice.this.mBtnRightTempAdd.performClick();
                            }
                            break;
                        case 6:
                            if (CarAirClickWithVoice.this.mBtnRightTempAdd != null) {
                                CarAirClickWithVoice.this.mBtnRightTempSub.performClick();
                            }
                            break;
                        case 7:
                            if (CarAirClickWithVoice.this.mBtnAuto != null) {
                                CarAirClickWithVoice.this.mBtnAuto.performClick();
                            }
                            break;
                        case 8:
                            if (CarAirClickWithVoice.this.mBtnAc != null) {
                                CarAirClickWithVoice.this.mBtnAc.performClick();
                            }
                            break;
                        case 9:
                            if (CarAirClickWithVoice.this.mBtnAcMax != null) {
                                CarAirClickWithVoice.this.mBtnAcMax.performClick();
                            }
                            break;
                        case 10:
                            if (CarAirClickWithVoice.this.mBtnDual != null) {
                                CarAirClickWithVoice.this.mBtnDual.performClick();
                            }
                            break;
                        case 11:
                            if (CarAirClickWithVoice.this.mBtnRear != null) {
                                CarAirClickWithVoice.this.mBtnRear.performClick();
                            }
                            break;
                        case 12:
                            if (CarAirClickWithVoice.this.mBtnInnerLoop != null) {
                                CarAirClickWithVoice.this.mBtnInnerLoop.performClick();
                            }
                            break;
                        case 13:
                            if (CarAirClickWithVoice.this.mBtnInnerLoop != null) {
                                CarAirClickWithVoice.this.mBtnInnerLoop.performClick();
                            }
                            break;
                        case 14:
                            if (CarAirClickWithVoice.this.mBtnAQS != null) {
                                CarAirClickWithVoice.this.mBtnAQS.performClick();
                            }
                            break;
                        case 15:
                            if (CarAirClickWithVoice.this.mBtnFWndMaxDefrost != null) {
                                CarAirClickWithVoice.this.mBtnFWndMaxDefrost.performClick();
                            }
                            break;
                        case 16:
                            if (CarAirClickWithVoice.this.mBtnRWndMaxDefrost != null) {
                                CarAirClickWithVoice.this.mBtnRWndMaxDefrost.performClick();
                            }
                            break;
                        case 17:
                            if (CarAirClickWithVoice.this.mBtnLeftSeatCold != null) {
                                CarAirClickWithVoice.this.mBtnLeftSeatCold.performClick();
                            }
                            break;
                        case 18:
                            if (CarAirClickWithVoice.this.mBtnLeftSeatHot != null) {
                                CarAirClickWithVoice.this.mBtnLeftSeatHot.performClick();
                            }
                            break;
                        case 19:
                            if (CarAirClickWithVoice.this.mBtnRightSeatCold != null) {
                                CarAirClickWithVoice.this.mBtnRightSeatCold.performClick();
                            }
                            break;
                        case 20:
                            if (CarAirClickWithVoice.this.mBtnRightSeatHot != null) {
                                CarAirClickWithVoice.this.mBtnRightSeatHot.performClick();
                            }
                            break;
                        case 21:
                            if (CarAirClickWithVoice.this.mBtnchkManIcon != null) {
                                CarAirClickWithVoice.this.mBtnchkManIcon.performClick();
                            }
                            if (CarAirClickWithVoice.this.mBtnManIcon != null) {
                                CarAirClickWithVoice.this.mBtnManIcon.performClick();
                            }
                            if (CarAirClickWithVoice.this.mBtnManIcon == null) {
                                if (CarAirClickWithVoice.this.mBtnMode != null) {
                                    CarAirClickWithVoice.this.mBtnMode.performClick();
                                }
                                if (CarAirClickWithVoice.this.mBtnModeAdd != null) {
                                    CarAirClickWithVoice.this.mBtnModeAdd.performClick();
                                }
                            }
                            break;
                        case 22:
                            if (CarAirClickWithVoice.this.mBtnFWndDefrost != null) {
                                CarAirClickWithVoice.this.mBtnFWndDefrost.performClick();
                            }
                            break;
                        case 23:
                            if (CarAirClickWithVoice.this.mBtnFanMid != null) {
                                CarAirClickWithVoice.this.mBtnFanMid.performClick();
                            }
                            break;
                        case 24:
                            if (CarAirClickWithVoice.this.mBtnFanDown != null) {
                                CarAirClickWithVoice.this.mBtnFanDown.performClick();
                            }
                            break;
                        default:
                            switch (i2) {
                                case 34:
                                    if (CarAirClickWithVoice.this.mBtnchkHuafen != null) {
                                        CarAirClickWithVoice.this.mBtnchkHuafen.performClick();
                                    }
                                    break;
                                case 35:
                                    if (CarAirClickWithVoice.this.mBtnESP != null) {
                                        CarAirClickWithVoice.this.mBtnESP.performClick();
                                    }
                                    break;
                                case 36:
                                    if (CarAirClickWithVoice.this.mBtnDoorLock != null) {
                                        CarAirClickWithVoice.this.mBtnDoorLock.performClick();
                                    }
                                    break;
                                case 37:
                                    if (CarAirClickWithVoice.this.mBtnWheelHot != null) {
                                        CarAirClickWithVoice.this.mBtnWheelHot.performClick();
                                    }
                                    break;
                            }
                            break;
                    }
                    return;
                }
                if (CarAirClickWithVoice.this.mBtnRightSeatBackHot != null) {
                    CarAirClickWithVoice.this.mBtnRightSeatBackHot.performClick();
                    return;
                }
                return;
            }
            if (i != CarAirClickWithVoice.CAR_AIR_KEY_RETRY_EVT || CarAirClickWithVoice.this.mCarAirState.bAirOn || CarAirClickWithVoice.this.mBtnFanAdd == null) {
                return;
            }
            CarAirClickWithVoice.this.mBtnFanAdd.performClick();
        }
    };

    static /* synthetic */ int access$4308(CarAirClickWithVoice carAirClickWithVoice) {
        int i = carAirClickWithVoice.mLeftTempSendTime;
        carAirClickWithVoice.mLeftTempSendTime = i + 1;
        return i;
    }

    static /* synthetic */ int access$4808(CarAirClickWithVoice carAirClickWithVoice) {
        int i = carAirClickWithVoice.mRightTempSendTime;
        carAirClickWithVoice.mRightTempSendTime = i + 1;
        return i;
    }

    static /* synthetic */ int access$5108(CarAirClickWithVoice carAirClickWithVoice) {
        int i = carAirClickWithVoice.mFanLevelSendTime;
        carAirClickWithVoice.mFanLevelSendTime = i + 1;
        return i;
    }

    public CarAirClickWithVoice(Context context) {
        this.mContext = context;
    }

    public void initCarAirKey(View v) {
        this.mBtnPower = v.findViewById(R.id.btnPower);
        this.mBtnFanAdd = v.findViewById(R.id.btnFanAdd);
        this.mBtnFanSub = v.findViewById(R.id.btnFanSub);
        this.mBtnLeftTempAdd = v.findViewById(R.id.btnLeftAirAdd);
        this.mBtnLeftTempSub = v.findViewById(R.id.btnLeftAirSub);
        this.mBtnRightTempAdd = v.findViewById(R.id.btnRightAirAdd);
        this.mBtnRightTempSub = v.findViewById(R.id.btnRightAirSub);
        this.mBtnAuto = v.findViewById(R.id.btnAuto);
        this.mBtnAc = v.findViewById(R.id.btnAC);
        this.mBtnAcMax = v.findViewById(R.id.btnACMax);
        this.mBtnDual = v.findViewById(R.id.btnDual);
        this.mBtnSync = v.findViewById(R.id.btnSync);
        this.mBtnRear = v.findViewById(R.id.btnRearLock);
        this.mBtnInnerLoop = v.findViewById(R.id.btnCarInnerLoop);
        this.mBtnAQS = v.findViewById(R.id.btnAQS);
        this.mBtnFWndMaxDefrost = v.findViewById(R.id.btnFWndMaxDefrost);
        this.mBtnRWndMaxDefrost = v.findViewById(R.id.btnRWnd);
        this.mBtnFanDown = v.findViewById(R.id.btnFanDown);
        this.mBtnManIcon = v.findViewById(R.id.btnManIcon);
        this.mBtnMode = v.findViewById(R.id.btnMode);
        this.mBtnchkManIcon = v.findViewById(R.id.chkManIcon);
        this.mBtnchkHuafen = v.findViewById(R.id.btnHuafen);
        this.mBtnFWndDefrost = v.findViewById(R.id.btnFWndDefrost);
        this.mBtnFanMid = v.findViewById(R.id.btnFanMid);
        this.mBtnLeftSeatCold = v.findViewById(R.id.btnLeftSeatCold);
        this.mBtnLeftSeatHot = v.findViewById(R.id.btnLeftSeatHot);
        this.mBtnRightSeatCold = v.findViewById(R.id.btnRightSeatCold);
        this.mBtnRightSeatHot = v.findViewById(R.id.btnRightSeatHot);
        this.mBtnLeftSeatBackHot = v.findViewById(R.id.btnLeftSeatBackHot);
        this.mBtnRightSeatBackHot = v.findViewById(R.id.btnRightSeatBackHot);
        this.mBtnESP = v.findViewById(R.id.btnESP);
        this.mBtnWheelHot = v.findViewById(R.id.btnWheelHot);
        this.mBtnBaiDong = v.findViewById(R.id.btnBaiDong);
        this.mBtnModeAdd = v.findViewById(R.id.btnModeSub);
    }

    public void registerReceiver() {
        Log.i(TAG, "registerReceiver() ===========");
        if (this.mModel == null) {
            this.mModel = new CarAirClickWithVoiceReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("CAR_AIR_KEY_KEY");
            intentFilter.addAction(EventUtils.ACTION_AIR_VOICE_CTRL);
            Context context = this.mContext;
            if (context != null) {
                context.registerReceiver(this.mModel, intentFilter);
            }
        }
    }

    public void unregisterReceiver() {
        CarAirClickWithVoiceReceiver carAirClickWithVoiceReceiver = this.mModel;
        if (carAirClickWithVoiceReceiver == null) {
            return;
        }
        Context context = this.mContext;
        if (context != null) {
            context.unregisterReceiver(carAirClickWithVoiceReceiver);
        }
        this.mModel = null;
    }

    private class CarAirClickWithVoiceReceiver extends BroadcastReceiver {
        private CarAirClickWithVoiceReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.startsWith("CAR_AIR_KEY_KEY")) {
                Log.i(CarAirClickWithVoice.TAG, "onReceive CAR_AIR_KEY_KEY");
                int intExtra = intent.getIntExtra("car_key_value", 0);
                Log.i(CarAirClickWithVoice.TAG, "keyVlue: " + intExtra);
                Message messageObtainMessage = CarAirClickWithVoice.this.mHandler.obtainMessage();
                messageObtainMessage.what = CarAirClickWithVoice.CAR_AIR_KEY_EVT;
                messageObtainMessage.arg1 = intExtra;
                CarAirClickWithVoice.this.mHandler.sendMessage(messageObtainMessage);
                return;
            }
            if (action.equals(EventUtils.ACTION_AIR_VOICE_CTRL)) {
                String stringExtra = intent.getStringExtra(EventUtils.EXTRA_AIR_VOICE);
                float floatExtra = intent.getFloatExtra(EventUtils.EXTRA_AIR_VOICE_PARAM, 0.0f);
                Log.i("AirSrvModule", "ACTION_AIR_VOICE_CTRL strVoiceKeyWord = " + stringExtra + " fVoiceParam = " + floatExtra);
                CarAirClickWithVoice.this.startAirVoiceCtrl(stringExtra, floatExtra);
            }
        }
    }

    public void startAirVoiceCtrl(String strVoiceKeyWord, float fVoiceParam) {
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        View view6;
        View view7;
        View view8;
        View view9;
        View view10;
        View view11;
        View view12;
        View view13;
        View view14;
        View view15;
        View view16;
        View view17;
        View view18;
        if (strVoiceKeyWord == null) {
            return;
        }
        Log.i(TAG, "startAirVoiceCtrl: " + strVoiceKeyWord + " | fVoiceParam == " + fVoiceParam);
        this.mHandler.obtainMessage();
        if (strVoiceKeyWord.equals("温度调到")) {
            if (this.mCarAirState.bDualOn) {
                this.strLeftTempContent = fVoiceParam + "℃";
                this.mHandler.sendEmptyMessage(1);
                this.strRightTempContent = fVoiceParam + "℃";
                this.mHandler.sendEmptyMessageDelayed(2, 200L);
                return;
            }
            this.strLeftTempContent = fVoiceParam + "℃";
            this.mHandler.sendEmptyMessage(1);
            this.strRightTempContent = fVoiceParam + "℃";
            return;
        }
        if (strVoiceKeyWord.equals("温度加大") || strVoiceKeyWord.equals("温度调高") || strVoiceKeyWord.equals("温度增加") || strVoiceKeyWord.equals("调高温度")) {
            if (this.mCarAirState.bDualOn) {
                View view19 = this.mBtnLeftTempAdd;
                if (view19 != null) {
                    view19.performClick();
                }
                SystemClock.sleep(300L);
                View view20 = this.mBtnRightTempAdd;
                if (view20 != null) {
                    view20.performClick();
                    return;
                }
                return;
            }
            View view21 = this.mBtnLeftTempAdd;
            if (view21 != null) {
                view21.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("温度减少") || strVoiceKeyWord.equals("温度降低") || strVoiceKeyWord.equals("温度调小") || strVoiceKeyWord.equals("调低温度")) {
            if (this.mCarAirState.bDualOn) {
                View view22 = this.mBtnLeftTempSub;
                if (view22 != null) {
                    view22.performClick();
                }
                SystemClock.sleep(300L);
                View view23 = this.mBtnRightTempSub;
                if (view23 != null) {
                    view23.performClick();
                    return;
                }
                return;
            }
            View view24 = this.mBtnLeftTempSub;
            if (view24 != null) {
                view24.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("温度最小") || strVoiceKeyWord.equals("温度最低") || strVoiceKeyWord.equals("温度最冷") || strVoiceKeyWord.equals("最冷") || strVoiceKeyWord.equals("最低温度")) {
            if (this.mCarAirState.bDualOn) {
                this.strLeftTempContent = this.mContext.getString(R.string.lbl_lo);
                this.mHandler.sendEmptyMessage(1);
                this.strRightTempContent = this.mContext.getString(R.string.lbl_lo);
                this.mHandler.sendEmptyMessageDelayed(2, 200L);
                return;
            }
            this.strLeftTempContent = this.mContext.getString(R.string.lbl_lo);
            this.mHandler.sendEmptyMessage(1);
            return;
        }
        if (strVoiceKeyWord.equals("温度最大") || strVoiceKeyWord.equals("温度最高") || strVoiceKeyWord.equals("温度最热") || strVoiceKeyWord.equals("最热") || strVoiceKeyWord.equals("最高温度")) {
            if (this.mCarAirState.bDualOn) {
                this.strLeftTempContent = this.mContext.getString(R.string.lbl_hi);
                this.mHandler.sendEmptyMessage(1);
                this.strRightTempContent = this.mContext.getString(R.string.lbl_hi);
                this.mHandler.sendEmptyMessageDelayed(2, 200L);
                return;
            }
            this.strLeftTempContent = this.mContext.getString(R.string.lbl_hi);
            this.mHandler.sendEmptyMessage(1);
            return;
        }
        if (strVoiceKeyWord.equals("调节左温度") || strVoiceKeyWord.equals("左边温度调到") || strVoiceKeyWord.equals("左温度")) {
            this.strLeftTempContent = fVoiceParam + "℃";
            this.mHandler.sendEmptyMessage(1);
            return;
        }
        if (strVoiceKeyWord.equals("左温度加") || strVoiceKeyWord.equals("左边温度加") || strVoiceKeyWord.equals("左温度大") || strVoiceKeyWord.equals("左边温度大") || strVoiceKeyWord.equals("左温度高") || strVoiceKeyWord.equals("左边温度高")) {
            View view25 = this.mBtnLeftTempAdd;
            if (view25 != null) {
                view25.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("左温度小") || strVoiceKeyWord.equals("左边温度小") || strVoiceKeyWord.equals("左温度减") || strVoiceKeyWord.equals("左边温度减") || strVoiceKeyWord.equals("左温度低") || strVoiceKeyWord.equals("左边温度低")) {
            View view26 = this.mBtnLeftTempSub;
            if (view26 != null) {
                view26.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("左边温度加大") || strVoiceKeyWord.equals("左边温度调大") || strVoiceKeyWord.equals("左边温度调高")) {
            View view27 = this.mBtnLeftTempAdd;
            if (view27 != null) {
                view27.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("左边温度减小") || strVoiceKeyWord.equals("左边温度调小") || strVoiceKeyWord.equals("左边温度调低")) {
            View view28 = this.mBtnLeftTempSub;
            if (view28 != null) {
                view28.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("左边温度最高") || strVoiceKeyWord.equals("左边温度最大") || strVoiceKeyWord.equals("左温度最热")) {
            this.strLeftTempContent = this.mContext.getString(R.string.lbl_hi);
            this.mHandler.sendEmptyMessage(1);
            return;
        }
        if (strVoiceKeyWord.equals("左边温度最小") || strVoiceKeyWord.equals("左边温度最低") || strVoiceKeyWord.equals("左边温度最低")) {
            this.strLeftTempContent = this.mContext.getString(R.string.lbl_lo);
            this.mHandler.sendEmptyMessage(1);
            return;
        }
        if (strVoiceKeyWord.equals("调节右温度") || strVoiceKeyWord.equals("右边温度调到") || strVoiceKeyWord.equals("右温度")) {
            this.strRightTempContent = fVoiceParam + "℃";
            this.mHandler.sendEmptyMessage(2);
            return;
        }
        if (strVoiceKeyWord.equals("右温度加") || strVoiceKeyWord.equals("右边温度加") || strVoiceKeyWord.equals("右温度大") || strVoiceKeyWord.equals("右边温度大") || strVoiceKeyWord.equals("右温度高") || strVoiceKeyWord.equals("右边温度高")) {
            View view29 = this.mBtnRightTempAdd;
            if (view29 != null) {
                view29.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("右温度小") || strVoiceKeyWord.equals("右边温度小") || strVoiceKeyWord.equals("右温度减") || strVoiceKeyWord.equals("右边温度减") || strVoiceKeyWord.equals("右温度低") || strVoiceKeyWord.equals("右边温度低")) {
            View view30 = this.mBtnRightTempSub;
            if (view30 != null) {
                view30.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("右边温度加大") || strVoiceKeyWord.equals("右边温度调大") || strVoiceKeyWord.equals("右边温度调高")) {
            View view31 = this.mBtnRightTempAdd;
            if (view31 != null) {
                view31.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("右边温度减小") || strVoiceKeyWord.equals("右边温度调小") || strVoiceKeyWord.equals("右边温度调低")) {
            View view32 = this.mBtnRightTempSub;
            if (view32 != null) {
                view32.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("右边温度最高") || strVoiceKeyWord.equals("右边温度最大") || strVoiceKeyWord.equals("右温度最热")) {
            this.strRightTempContent = this.mContext.getString(R.string.lbl_hi);
            this.mHandler.sendEmptyMessage(2);
            return;
        }
        if (strVoiceKeyWord.equals("右边温度最小") || strVoiceKeyWord.equals("右边温度最低") || strVoiceKeyWord.equals("右边温度最低")) {
            this.strRightTempContent = this.mContext.getString(R.string.lbl_lo);
            this.mHandler.sendEmptyMessage(2);
            return;
        }
        if (strVoiceKeyWord.equals("前窗吹风")) {
            return;
        }
        if (strVoiceKeyWord.equals("打开前窗吹风") || strVoiceKeyWord.equals("前窗吹风开")) {
            if (this.mCarAirState.bMaxFrontOn || (view = this.mBtnFWndMaxDefrost) == null) {
                return;
            }
            view.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("关闭前窗吹风") || strVoiceKeyWord.equals("前窗吹风关")) {
            if (!this.mCarAirState.bMaxFrontOn || (view2 = this.mBtnFWndMaxDefrost) == null) {
                return;
            }
            view2.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("最大吹风")) {
            return;
        }
        if (strVoiceKeyWord.equals("打开最大吹风") || strVoiceKeyWord.equals("最大吹风开")) {
            if (this.mCarAirState.bMaxFrontOn || (view3 = this.mBtnFWndMaxDefrost) == null) {
                return;
            }
            view3.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("关闭最大吹风") || strVoiceKeyWord.equals("最大吹风关")) {
            if (!this.mCarAirState.bMaxFrontOn || (view4 = this.mBtnFWndMaxDefrost) == null) {
                return;
            }
            view4.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("自动温度") || strVoiceKeyWord.equals("空调自动") || strVoiceKeyWord.equals("自动空调") || strVoiceKeyWord.equals("进入自动模式") || strVoiceKeyWord.equals("温度自动") || strVoiceKeyWord.equals("打开空调自动")) {
            if (this.mCarAirState.bSmallAutoOn || (view5 = this.mBtnAuto) == null) {
                return;
            }
            view5.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("关闭空调自动")) {
            if (!this.mCarAirState.bSmallAutoOn || (view18 = this.mBtnAuto) == null) {
                return;
            }
            view18.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("后窗吹风") || strVoiceKeyWord.equals("后窗除霜") || strVoiceKeyWord.equals("后除霜")) {
            return;
        }
        if (strVoiceKeyWord.startsWith("打开后窗吹风") || strVoiceKeyWord.equals("后窗吹风开") || strVoiceKeyWord.equals("打开后窗除霜") || strVoiceKeyWord.equals("后窗除霜开") || strVoiceKeyWord.equals("打开后除霜") || strVoiceKeyWord.equals("后除霜开")) {
            if (this.mCarAirState.bRearOn || (view6 = this.mBtnRWndMaxDefrost) == null) {
                return;
            }
            view6.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("关闭后窗吹风") || strVoiceKeyWord.equals("后窗吹风关") || strVoiceKeyWord.equals("关闭后窗除霜") || strVoiceKeyWord.equals("后窗除霜关") || strVoiceKeyWord.equals("关闭后除霜") || strVoiceKeyWord.equals("后除霜关")) {
            if (!this.mCarAirState.bRearOn || (view7 = this.mBtnRWndMaxDefrost) == null) {
                return;
            }
            view7.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("前窗除霜") || strVoiceKeyWord.equals("前除霜")) {
            return;
        }
        if (strVoiceKeyWord.equals("打开前窗除霜") || strVoiceKeyWord.equals("前窗除霜开") || strVoiceKeyWord.equals("打开前除霜") || strVoiceKeyWord.equals("前除霜开")) {
            if (this.mCarAirState.bMaxFrontOn || (view8 = this.mBtnFWndMaxDefrost) == null) {
                return;
            }
            view8.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("关闭前窗除霜") || strVoiceKeyWord.equals("前窗除霜关") || strVoiceKeyWord.equals("关闭前除霜") || strVoiceKeyWord.equals("前除霜关")) {
            if (!this.mCarAirState.bMaxFrontOn || (view9 = this.mBtnFWndMaxDefrost) == null) {
                return;
            }
            view9.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("最大除霜")) {
            return;
        }
        if (strVoiceKeyWord.equals("打开最大除霜") || strVoiceKeyWord.equals("最大除霜开")) {
            if (this.mCarAirState.bMaxFrontOn || (view10 = this.mBtnFWndMaxDefrost) == null) {
                return;
            }
            view10.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("关闭最大除霜") || strVoiceKeyWord.equals("最大除霜关")) {
            if (!this.mCarAirState.bMaxFrontOn || (view11 = this.mBtnFWndMaxDefrost) == null) {
                return;
            }
            view11.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("座椅加热") || strVoiceKeyWord.equals("座椅通风") || strVoiceKeyWord.equals("座椅制冷") || strVoiceKeyWord.equals("左座椅加热") || strVoiceKeyWord.equals("左椅加热") || strVoiceKeyWord.equals("左座椅通风") || strVoiceKeyWord.equals("左座椅制冷") || strVoiceKeyWord.equals("左椅通风") || strVoiceKeyWord.equals("左椅制冷") || strVoiceKeyWord.equals("右座椅加热") || strVoiceKeyWord.equals("右椅加热") || strVoiceKeyWord.equals("右座椅通风") || strVoiceKeyWord.equals("右座椅制冷") || strVoiceKeyWord.equals("右椅通风") || strVoiceKeyWord.equals("右椅制冷") || strVoiceKeyWord.equals("上吹风") || strVoiceKeyWord.equals("吹风模式上调节") || strVoiceKeyWord.equals("吹风上调节") || strVoiceKeyWord.equals("前吹风") || strVoiceKeyWord.equals("平行吹风") || strVoiceKeyWord.equals("下吹风") || strVoiceKeyWord.equals("吹风模式下调节") || strVoiceKeyWord.equals("吹风下调节")) {
            return;
        }
        if (strVoiceKeyWord.equals("风速加") || strVoiceKeyWord.equals("风速加大") || strVoiceKeyWord.equals("风速高") || strVoiceKeyWord.equals("风速大") || strVoiceKeyWord.equals("调高风速") || strVoiceKeyWord.equals("增大风速") || strVoiceKeyWord.equals("增大风量")) {
            View view33 = this.mBtnFanAdd;
            if (view33 != null) {
                view33.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("风速减") || strVoiceKeyWord.equals("风速减小") || strVoiceKeyWord.equals("风速小") || strVoiceKeyWord.equals("风速低") || strVoiceKeyWord.equals("调低风速") || strVoiceKeyWord.equals("减小风速") || strVoiceKeyWord.equals("减小风量")) {
            View view34 = this.mBtnFanSub;
            if (view34 != null) {
                view34.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("风速最小") || strVoiceKeyWord.equals("最小风速")) {
            this.strFanLevel = 0.0f;
            this.mHandler.sendEmptyMessage(3);
            return;
        }
        if (strVoiceKeyWord.equals("风速最大") || strVoiceKeyWord.equals("最大风速")) {
            this.strFanLevel = this.mCarAirState.byMaxFunStrengthStall;
            this.mHandler.sendEmptyMessage(3);
            return;
        }
        if (strVoiceKeyWord.equals("风速调到") || strVoiceKeyWord.equals("风量调到")) {
            this.strFanLevel = fVoiceParam;
            this.mHandler.sendEmptyMessage(3);
            return;
        }
        if (strVoiceKeyWord.equals("温度同步调节")) {
            return;
        }
        if (strVoiceKeyWord.equals("打开车内循环") || strVoiceKeyWord.equals("打开内循环")) {
            if (this.mCarAirState.bOutCircleOn || (view12 = this.mBtnInnerLoop) == null) {
                return;
            }
            view12.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("打开车外循环") || strVoiceKeyWord.equals("打开外循环") || strVoiceKeyWord.equals("打开空气循环") || strVoiceKeyWord.equals("关闭内循环") || strVoiceKeyWord.equals("关闭车内循环")) {
            if (!this.mCarAirState.bOutCircleOn || (view13 = this.mBtnInnerLoop) == null) {
                return;
            }
            view13.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("关空调") || strVoiceKeyWord.equals("关闭空调") || strVoiceKeyWord.equals("空调关闭")) {
            Log.i(TAG, "startAirVoiceCtrl: " + this.mCarAirState.bAirOn);
            if (!this.mCarAirState.bAirOn || (view14 = this.mBtnPower) == null) {
                return;
            }
            view14.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("开空调") || strVoiceKeyWord.equals("打开空调") || strVoiceKeyWord.equals("空调打开") || strVoiceKeyWord.equals("启动空调") || strVoiceKeyWord.equals("起动空调") || strVoiceKeyWord.equals("空调工作")) {
            if (this.mCarAirState.bAirOn || (view15 = this.mBtnPower) == null) {
                return;
            }
            view15.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("打开制冷") || strVoiceKeyWord.equals("打开A/C") || strVoiceKeyWord.equals("打开AC")) {
            if (this.mCarAirState.bAcOn || (view16 = this.mBtnAc) == null) {
                return;
            }
            view16.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("关闭制冷") || strVoiceKeyWord.equals("打开加热") || strVoiceKeyWord.equals("关闭A/C") || strVoiceKeyWord.equals("关闭AC")) {
            if (!this.mCarAirState.bAcOn || (view17 = this.mBtnAc) == null) {
                return;
            }
            view17.performClick();
            return;
        }
        if (strVoiceKeyWord.equals("打开分区")) {
            if (this.mCarAirState.bDualOn) {
                return;
            }
            View view35 = this.mBtnDual;
            if (view35 != null) {
                view35.performClick();
            }
            View view36 = this.mBtnSync;
            if (view36 != null) {
                view36.performClick();
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("关闭分区")) {
            if (this.mCarAirState.bDualOn) {
                View view37 = this.mBtnDual;
                if (view37 != null) {
                    view37.performClick();
                }
                View view38 = this.mBtnSync;
                if (view38 != null) {
                    view38.performClick();
                    return;
                }
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("切换吹风模式")) {
            View view39 = this.mBtnManIcon;
            if (view39 != null) {
                view39.performClick();
            }
            if (this.mBtnManIcon == null) {
                View view40 = this.mBtnMode;
                if (view40 != null) {
                    view40.performClick();
                }
                View view41 = this.mBtnModeAdd;
                if (view41 != null) {
                    view41.performClick();
                    return;
                }
                return;
            }
            return;
        }
        if (strVoiceKeyWord.equals("打开天窗") || strVoiceKeyWord.equals("关闭天窗") || strVoiceKeyWord.equals("吹头") || strVoiceKeyWord.equals("吹脚") || strVoiceKeyWord.equals("吹头吹脚") || strVoiceKeyWord.equals("打开除雾")) {
            return;
        }
        strVoiceKeyWord.equals("关闭除雾");
    }

    public boolean isTempEquality(String temp1, String temp2) {
        Log.i(TAG, "isTempEquality: temp1 = " + temp1 + ", temp2 = " + temp2);
        if (temp1.equals(temp2)) {
            return true;
        }
        float fFloatValue = isTextValidDecimal(this.mContext, temp1) ? Float.valueOf(getFloatFromTemperatureString(temp1)).floatValue() : 0.0f;
        float fFloatValue2 = isTextValidDecimal(this.mContext, temp2) ? Float.valueOf(getFloatFromTemperatureString(temp2)).floatValue() : 0.0f;
        Log.i(TAG, "isTempEquality: mTemperature1 = " + fFloatValue + ", mTemperature2 = " + fFloatValue2);
        if (fFloatValue == fFloatValue2) {
            return (fFloatValue == 0.0f && fFloatValue2 == 0.0f) ? false : true;
        }
        return false;
    }

    public boolean checkTemp(String temp, String targetTemp) {
        float fFloatValue;
        float fFloatValue2 = 0.0f;
        if (isTextValidDecimal(this.mContext, temp)) {
            temp = getFloatFromTemperatureString(temp);
            fFloatValue = Float.valueOf(temp).floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        if (isTextValidDecimal(this.mContext, targetTemp)) {
            targetTemp = getFloatFromTemperatureString(targetTemp);
            fFloatValue2 = Float.valueOf(targetTemp).floatValue();
        }
        Log.i(TAG, "checkTemp: mTemperature == " + fFloatValue + " | mTargetTemp == " + fFloatValue2);
        if (temp.equals(this.mContext.getString(R.string.lbl_hi))) {
            return false;
        }
        return fFloatValue < fFloatValue2 || targetTemp.equals(this.mContext.getString(R.string.lbl_hi));
    }

    public static String getFloatFromTemperatureString(String text) {
        return text.replace("°", "").replace("︒", "").replace("︒", "").replace("F", "").replace("Ｆ", "").replace("f", "").replace("ｆ", "").replace("C", "").replace("Ｃ", "").replace("c", "").replace("ｃ", "").replace("℃", "").replaceAll("\\s*", "");
    }

    public static boolean isTextValidDecimal(Context context, String text) {
        return (context.getText(R.string.lbl_lo).equals(text) || context.getText(R.string.lbl_hi).equals(text) || text == null || "".equals(text) || context.getText(R.string.lbl_auto).equals(text) || "--".equals(text) || "--.-".equals(text)) ? false : true;
    }

    private void simulateClick(View view, float x, float y) {
        Log.i(TAG, "simulateClick: " + x + " | y=" + y);
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, x, y, 0);
        long j = jUptimeMillis + 100;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(j, j, 1, x, y, 0);
        view.onTouchEvent(motionEventObtain);
        view.onTouchEvent(motionEventObtain2);
        motionEventObtain.recycle();
        motionEventObtain2.recycle();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.szchoiceway.CarAirClickWithVoice$2] */
    public static void sendKeyEvent(final int KeyCode) {
        new Thread() { // from class: com.szchoiceway.CarAirClickWithVoice.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    new Instrumentation().sendKeyDownUpSync(KeyCode);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.start();
    }
}
