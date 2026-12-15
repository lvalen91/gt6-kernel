package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.szchoiceway.atmosphere.base.BaseActivity;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.DayNightImageBtnDrawable;

/* JADX INFO: loaded from: classes.dex */
public class LandRoverMagActivity extends BaseActivity implements View.OnClickListener {
    public static final String IS_FRONT = "isFront";
    private static final String TAG = "LandRoverMagActivity";
    private boolean isFront;
    private CanApp mApp;
    private CarAirState mCarAirState;
    private BroadcastReceiver mModel = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.BENZ.LandRoverMagActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            LandRoverMagActivity.this.lifecycleHandler.sendMessage(LandRoverMagActivity.this.lifecycleHandler.obtainMessage(4096, null));
        }
    };

    private void setMagProgram(int program) {
    }

    private void setStrength(int strength) {
    }

    @Override // com.szchoiceway.atmosphere.base.BaseActivity
    protected int getLayoutId() {
        return R.layout.activity_landrover_massage;
    }

    @Override // com.szchoiceway.atmosphere.base.BaseActivity, android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        if (msg.what == 4096) {
            OnRefreshCarSetInofo();
        }
        return super.handleMessage(msg);
    }

    private void OnRefreshCarSetInofo() {
        CarAirState carAirStateGetCarAirState = TDLandRoverCan.GetCarAirState();
        this.mCarAirState = carAirStateGetCarAirState;
        if (carAirStateGetCarAirState == null) {
            return;
        }
        if (this.isFront) {
            if (carAirStateGetCarAirState.byLeftSeatMassageProgram == 1) {
                refreshLeftView(R.id.btn_left_kaobeixiabu);
            } else if (this.mCarAirState.byLeftSeatMassageProgram == 2) {
                refreshLeftView(R.id.btn_left_kaobeishangbu);
            } else if (this.mCarAirState.byLeftSeatMassageProgram == 3) {
                refreshLeftView(R.id.btn_left_xiangxia);
            } else if (this.mCarAirState.byLeftSeatMassageProgram == 4) {
                refreshLeftView(R.id.btn_left_xiangshang);
            } else if (this.mCarAirState.byLeftSeatMassageProgram == 5) {
                refreshLeftView(R.id.btn_left_bodong);
            }
            if (this.mCarAirState.bLeftSeatMassageevel == 1) {
                refreshTextView(R.id.btn1);
            } else if (this.mCarAirState.bLeftSeatMassageevel == 2) {
                refreshTextView(R.id.btn2);
            } else if (this.mCarAirState.bLeftSeatMassageevel == 3) {
                refreshTextView(R.id.btn3);
            } else if (this.mCarAirState.bLeftSeatMassageevel == 4) {
                refreshTextView(R.id.btn4);
            } else if (this.mCarAirState.bLeftSeatMassageevel == 5) {
                refreshTextView(R.id.btn5);
            }
            if (this.mCarAirState.byRightSeatMassageProgram == 1) {
                refreshView(R.id.btn_kaobeixiabu);
            } else if (this.mCarAirState.byRightSeatMassageProgram == 2) {
                refreshView(R.id.btn_kaobeishangbu);
            } else if (this.mCarAirState.byRightSeatMassageProgram == 3) {
                refreshView(R.id.btn_xiangxia);
            } else if (this.mCarAirState.byRightSeatMassageProgram == 4) {
                refreshView(R.id.btn_xiangshang);
            } else if (this.mCarAirState.byRightSeatMassageProgram == 5) {
                refreshView(R.id.btn_bodong);
            }
            if (this.mCarAirState.bRightSeatMassageevel == 1) {
                refreshTextView(R.id.btn1);
                return;
            }
            if (this.mCarAirState.bRightSeatMassageevel == 2) {
                refreshTextView(R.id.btn2);
                return;
            }
            if (this.mCarAirState.bRightSeatMassageevel == 3) {
                refreshTextView(R.id.btn3);
                return;
            } else if (this.mCarAirState.bRightSeatMassageevel == 4) {
                refreshTextView(R.id.btn4);
                return;
            } else {
                if (this.mCarAirState.bRightSeatMassageevel == 5) {
                    refreshTextView(R.id.btn5);
                    return;
                }
                return;
            }
        }
        if (carAirStateGetCarAirState.byRearLeftSeatMassageProgram == 1) {
            refreshLeftView(R.id.btn_left_kaobeixiabu);
        } else if (this.mCarAirState.byRearLeftSeatMassageProgram == 2) {
            refreshLeftView(R.id.btn_left_kaobeishangbu);
        } else if (this.mCarAirState.byRearLeftSeatMassageProgram == 3) {
            refreshLeftView(R.id.btn_left_xiangxia);
        } else if (this.mCarAirState.byRearLeftSeatMassageProgram == 4) {
            refreshLeftView(R.id.btn_left_xiangshang);
        } else if (this.mCarAirState.byRearLeftSeatMassageProgram == 5) {
            refreshLeftView(R.id.btn_left_bodong);
        }
        if (this.mCarAirState.bRearLeftSeatMassageevel == 1) {
            refreshTextView(R.id.btn1);
        } else if (this.mCarAirState.bRearLeftSeatMassageevel == 2) {
            refreshTextView(R.id.btn2);
        } else if (this.mCarAirState.bRearLeftSeatMassageevel == 3) {
            refreshTextView(R.id.btn3);
        } else if (this.mCarAirState.bRearLeftSeatMassageevel == 4) {
            refreshTextView(R.id.btn4);
        } else if (this.mCarAirState.bRearLeftSeatMassageevel == 5) {
            refreshTextView(R.id.btn5);
        }
        if (this.mCarAirState.byRearRightSeatMassageProgram == 1) {
            refreshView(R.id.btn_kaobeixiabu);
        } else if (this.mCarAirState.byRearRightSeatMassageProgram == 2) {
            refreshView(R.id.btn_kaobeishangbu);
        } else if (this.mCarAirState.byRearRightSeatMassageProgram == 3) {
            refreshView(R.id.btn_xiangxia);
        } else if (this.mCarAirState.byRearRightSeatMassageProgram == 4) {
            refreshView(R.id.btn_xiangshang);
        } else if (this.mCarAirState.byRearRightSeatMassageProgram == 5) {
            refreshView(R.id.btn_bodong);
        }
        if (this.mCarAirState.bRearRightSeatMassageevel == 1) {
            refreshTextView(R.id.btn1);
            return;
        }
        if (this.mCarAirState.bRearRightSeatMassageevel == 2) {
            refreshTextView(R.id.btn2);
            return;
        }
        if (this.mCarAirState.bRearRightSeatMassageevel == 3) {
            refreshTextView(R.id.btn3);
        } else if (this.mCarAirState.bRearRightSeatMassageevel == 4) {
            refreshTextView(R.id.btn4);
        } else if (this.mCarAirState.bRearRightSeatMassageevel == 5) {
            refreshTextView(R.id.btn5);
        }
    }

    @Override // com.szchoiceway.atmosphere.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.isFront = getIntent().getBooleanExtra(IS_FRONT, false);
        this.mApp = CanApp.getInstance();
        findViewById(R.id.btn_left_bodong).setOnClickListener(this);
        findViewById(R.id.btn_left_xiangshang).setOnClickListener(this);
        findViewById(R.id.btn_left_xiangxia).setOnClickListener(this);
        findViewById(R.id.btn_left_kaobeishangbu).setOnClickListener(this);
        findViewById(R.id.btn_left_kaobeixiabu).setOnClickListener(this);
        findViewById(R.id.btn_bodong).setOnClickListener(this);
        findViewById(R.id.btn_xiangshang).setOnClickListener(this);
        findViewById(R.id.btn_xiangxia).setOnClickListener(this);
        findViewById(R.id.btn_kaobeishangbu).setOnClickListener(this);
        findViewById(R.id.btn_kaobeixiabu).setOnClickListener(this);
        findViewById(R.id.btn1).setOnClickListener(this);
        findViewById(R.id.btn2).setOnClickListener(this);
        findViewById(R.id.btn3).setOnClickListener(this);
        findViewById(R.id.btn4).setOnClickListener(this);
        findViewById(R.id.btn5).setOnClickListener(this);
        registerRevicer();
    }

    private void registerRevicer() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        registerReceiver(this.mModel, intentFilter);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btn4) {
            setStrength(4);
        }
        if (id == R.id.btn5) {
            setStrength(5);
            return;
        }
        if (id == R.id.btn_bodong) {
            if (this.isFront) {
                sendCarKey(EventUtils.CARTYPE_TULE_HI, 5);
                return;
            } else {
                sendCarKey(EventUtils.CARTYPE_HIGHLANDER_HI, 5);
                return;
            }
        }
        switch (id) {
            case R.id.btn1 /* -1609955072 */:
                setStrength(1);
                break;
            case R.id.btn2 /* -1609955071 */:
                setStrength(2);
                break;
            case R.id.btn3 /* -1609955070 */:
                setStrength(3);
                break;
            default:
                switch (id) {
                    case R.id.btn_kaobeishangbu /* -1609954346 */:
                        if (this.isFront) {
                            sendCarKey(EventUtils.CARTYPE_TULE_HI, 2);
                        } else {
                            sendCarKey(EventUtils.CARTYPE_HIGHLANDER_HI, 2);
                        }
                        break;
                    case R.id.btn_kaobeixiabu /* -1609954345 */:
                        if (this.isFront) {
                            sendCarKey(EventUtils.CARTYPE_TULE_HI, 1);
                        } else {
                            sendCarKey(EventUtils.CARTYPE_HIGHLANDER_HI, 1);
                        }
                        break;
                    case R.id.btn_left_bodong /* -1609954344 */:
                        if (this.isFront) {
                            sendCarKey(EventUtils.CARTYPE_WEILANG_HI, 5);
                        } else {
                            sendCarKey(EventUtils.CARTYPE_BENZ_GLS, 5);
                        }
                        break;
                    case R.id.btn_left_kaobeishangbu /* -1609954343 */:
                        if (this.isFront) {
                            sendCarKey(EventUtils.CARTYPE_WEILANG_HI, 2);
                        } else {
                            sendCarKey(EventUtils.CARTYPE_BENZ_GLS, 2);
                        }
                        setMagProgram(2);
                        break;
                    case R.id.btn_left_kaobeixiabu /* -1609954342 */:
                        if (this.isFront) {
                            sendCarKey(EventUtils.CARTYPE_WEILANG_HI, 1);
                        } else {
                            sendCarKey(EventUtils.CARTYPE_BENZ_GLS, 1);
                        }
                        break;
                    case R.id.btn_left_xiangshang /* -1609954341 */:
                        if (this.isFront) {
                            sendCarKey(EventUtils.CARTYPE_WEILANG_HI, 4);
                        } else {
                            sendCarKey(EventUtils.CARTYPE_BENZ_GLS, 4);
                        }
                        break;
                    case R.id.btn_left_xiangxia /* -1609954340 */:
                        if (this.isFront) {
                            sendCarKey(EventUtils.CARTYPE_WEILANG_HI, 3);
                        } else {
                            sendCarKey(EventUtils.CARTYPE_BENZ_GLS, 3);
                        }
                        break;
                    default:
                        switch (id) {
                            case R.id.btn_xiangshang /* -1609954333 */:
                                if (this.isFront) {
                                    sendCarKey(EventUtils.CARTYPE_TULE_HI, 4);
                                } else {
                                    sendCarKey(EventUtils.CARTYPE_HIGHLANDER_HI, 4);
                                }
                                break;
                            case R.id.btn_xiangxia /* -1609954332 */:
                                if (this.isFront) {
                                    sendCarKey(EventUtils.CARTYPE_TULE_HI, 3);
                                } else {
                                    sendCarKey(EventUtils.CARTYPE_HIGHLANDER_HI, 3);
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    private void sendCarKey(int command, int value) {
        byte[] bArr = {-32, 2, 0, 0};
        bArr[2] = (byte) command;
        bArr[3] = (byte) value;
        SendCmdLstToCanbus(bArr);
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
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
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
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void refreshLeftView(int resId) {
        int[] iArr = {R.id.btn_left_xiangshang, R.id.btn_left_xiangxia, R.id.btn_left_bodong, R.id.btn_left_kaobeishangbu, R.id.btn_left_kaobeixiabu};
        for (int i = 0; i < 5; i++) {
            DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) findViewById(iArr[i]);
            if (dayNightImageBtnDrawable != null) {
                if (iArr[i] == resId) {
                    dayNightImageBtnDrawable.onBtnSelect(true);
                    dayNightImageBtnDrawable.setSelected(true);
                } else {
                    dayNightImageBtnDrawable.onBtnSelect(false);
                    dayNightImageBtnDrawable.setSelected(false);
                }
            }
        }
    }

    private void refreshView(int resId) {
        int[] iArr = {R.id.btn_xiangshang, R.id.btn_xiangxia, R.id.btn_bodong, R.id.btn_kaobeishangbu, R.id.btn_kaobeixiabu};
        for (int i = 0; i < 5; i++) {
            DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) findViewById(iArr[i]);
            if (dayNightImageBtnDrawable != null) {
                if (iArr[i] == resId) {
                    dayNightImageBtnDrawable.onBtnSelect(true);
                    dayNightImageBtnDrawable.setSelected(true);
                } else {
                    dayNightImageBtnDrawable.onBtnSelect(false);
                    dayNightImageBtnDrawable.setSelected(false);
                }
            }
        }
    }

    private void refreshTextView(int resId) {
        int[] iArr = {R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5};
        for (int i = 0; i < 5; i++) {
            DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) findViewById(iArr[i]);
            if (dayNightImageBtnDrawable != null) {
                if (iArr[i] == resId) {
                    dayNightImageBtnDrawable.onBtnSelect(true);
                    dayNightImageBtnDrawable.setSelected(true);
                } else {
                    dayNightImageBtnDrawable.onBtnSelect(false);
                    dayNightImageBtnDrawable.setSelected(false);
                }
            }
        }
    }
}
