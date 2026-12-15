package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Switch;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverMassage extends FragmentCanBase implements View.OnClickListener, Handler.Callback, CompoundButton.OnCheckedChangeListener {
    private boolean isFront;
    private CarAirState mCarAirState;
    private BroadcastReceiver mModel = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverMassage.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            FragmentLandRoverMassage.this.mhandler.sendMessage(FragmentLandRoverMassage.this.mhandler.obtainMessage(4096, null));
        }
    };
    private View mView;
    private Handler mhandler;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (Build.VERSION.SDK_INT > 29) {
            MultipleUtils.setCustomDensity2(getActivity(), getResources(), 1);
        }
        View viewInflate = inflater.inflate(R.layout.fragment_landrover_massage, container, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.mhandler = new Handler(Looper.getMainLooper(), this);
        int[] iArr = {R.id.btn_xiangshang, R.id.btn_xiangxia, R.id.btn_bodong, R.id.btn_kaobeishangbu, R.id.btn_kaobeixiabu, R.id.btn_left_xiangshang, R.id.btn_left_xiangxia, R.id.btn_left_bodong, R.id.btn_left_kaobeishangbu, R.id.btn_left_kaobeixiabu, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btnright1, R.id.btnright2, R.id.btnright3, R.id.btnright4, R.id.btnright5, R.id.chkFrontSeatControl, R.id.chkRearSeatControl};
        for (int i = 0; i < 22; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        int[] iArr2 = {R.id.swLeft, R.id.swRight};
        for (int i2 = 0; i2 < 2; i2++) {
            Switch r2 = (Switch) view.findViewById(iArr2[i2]);
            if (r2 != null) {
                r2.setOnCheckedChangeListener(this);
            }
        }
        setCheckBox(true);
        registerRevicer();
    }

    private void registerRevicer() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        getContext().registerReceiver(this.mModel, intentFilter);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getContext().unregisterReceiver(this.mModel);
    }

    private void setCarRightProgram(byte program) {
        byte[] bArr = {-32, 2, 0, 0};
        if (this.isFront) {
            bArr[2] = -77;
            bArr[3] = program;
            SendCmdLstToCanbus(bArr);
            SystemClock.sleep(10L);
            return;
        }
        bArr[2] = EventUtils.MCU_KEY_JING;
        bArr[3] = program;
        SendCmdLstToCanbus(bArr);
        SystemClock.sleep(10L);
    }

    private void setCarLeftProgram(byte program) {
        byte[] bArr = {-32, 2, 0, 0};
        if (this.isFront) {
            bArr[2] = -79;
            bArr[3] = program;
            SendCmdLstToCanbus(bArr);
            SystemClock.sleep(10L);
            return;
        }
        bArr[2] = EventUtils.MCU_KEY_PAUSE;
        bArr[3] = program;
        SendCmdLstToCanbus(bArr);
        SystemClock.sleep(10L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Log.e("FragmentLandRoverMassage", "onClick");
        int id = v.getId();
        switch (id) {
            case R.id.btn1 /* -1609955072 */:
                refreshTextView(R.id.btn1);
                setCarLeftStrengthKey((byte) 1);
                break;
            case R.id.btn2 /* -1609955071 */:
                refreshTextView(R.id.btn2);
                setCarLeftStrengthKey((byte) 2);
                break;
            case R.id.btn3 /* -1609955070 */:
                refreshTextView(R.id.btn3);
                setCarLeftStrengthKey((byte) 3);
                break;
            default:
                switch (id) {
                    case R.id.btn4 /* -1609955067 */:
                        refreshTextView(R.id.btn4);
                        setCarLeftStrengthKey((byte) 4);
                        break;
                    case R.id.btn5 /* -1609955065 */:
                        refreshTextView(R.id.btn5);
                        setCarLeftStrengthKey((byte) 5);
                        break;
                    case R.id.btn_bodong /* -1609954353 */:
                        refreshView(R.id.btn_bodong);
                        setCarRightProgram((byte) 5);
                        break;
                    case R.id.chkFrontSeatControl /* -1609954225 */:
                        setCheckBox(true);
                        OnRefreshCarSetInofo();
                        break;
                    case R.id.chkRearSeatControl /* -1609954177 */:
                        setCheckBox(false);
                        OnRefreshCarSetInofo();
                        break;
                    default:
                        switch (id) {
                            case R.id.btn_kaobeishangbu /* -1609954346 */:
                                refreshView(R.id.btn_kaobeishangbu);
                                setCarRightProgram((byte) 2);
                                break;
                            case R.id.btn_kaobeixiabu /* -1609954345 */:
                                refreshView(R.id.btn_kaobeixiabu);
                                setCarRightProgram((byte) 1);
                                break;
                            case R.id.btn_left_bodong /* -1609954344 */:
                                refreshLeftView(R.id.btn_left_bodong);
                                setCarLeftProgram((byte) 5);
                                break;
                            case R.id.btn_left_kaobeishangbu /* -1609954343 */:
                                refreshLeftView(R.id.btn_left_kaobeishangbu);
                                setCarLeftProgram((byte) 2);
                                break;
                            case R.id.btn_left_kaobeixiabu /* -1609954342 */:
                                refreshLeftView(R.id.btn_left_kaobeixiabu);
                                setCarLeftProgram((byte) 1);
                                break;
                            case R.id.btn_left_xiangshang /* -1609954341 */:
                                refreshLeftView(R.id.btn_left_xiangshang);
                                setCarLeftProgram((byte) 4);
                                break;
                            case R.id.btn_left_xiangxia /* -1609954340 */:
                                refreshLeftView(R.id.btn_left_xiangxia);
                                setCarLeftProgram((byte) 3);
                                break;
                            default:
                                switch (id) {
                                    case R.id.btn_xiangshang /* -1609954333 */:
                                        refreshView(R.id.btn_xiangshang);
                                        setCarRightProgram((byte) 4);
                                        break;
                                    case R.id.btn_xiangxia /* -1609954332 */:
                                        refreshView(R.id.btn_xiangxia);
                                        setCarRightProgram((byte) 3);
                                        break;
                                    default:
                                        switch (id) {
                                            case R.id.btnright1 /* -1609954328 */:
                                                refreshRightTextView(R.id.btnright1);
                                                setCarRightStrengthKey((byte) 1);
                                                break;
                                            case R.id.btnright2 /* -1609954327 */:
                                                refreshRightTextView(R.id.btnright2);
                                                setCarRightStrengthKey((byte) 2);
                                                break;
                                            case R.id.btnright3 /* -1609954326 */:
                                                refreshRightTextView(R.id.btnright3);
                                                setCarRightStrengthKey((byte) 3);
                                                break;
                                            case R.id.btnright4 /* -1609954325 */:
                                                refreshRightTextView(R.id.btnright4);
                                                setCarRightStrengthKey((byte) 4);
                                                break;
                                            case R.id.btnright5 /* -1609954324 */:
                                                refreshRightTextView(R.id.btnright5);
                                                setCarRightStrengthKey((byte) 5);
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

    private void refreshRightTextView(int resId) {
        int[] iArr = {R.id.btnright1, R.id.btnright2, R.id.btnright3, R.id.btnright4, R.id.btnright5};
        for (int i = 0; i < 5; i++) {
            int i2 = iArr[i];
            DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.mView.findViewById(i2);
            if (dayNightImageBtnDrawable != null) {
                if (i2 == resId) {
                    dayNightImageBtnDrawable.setSelected(true);
                    dayNightImageBtnDrawable.onBtnSelect(true);
                } else {
                    dayNightImageBtnDrawable.setSelected(false);
                    dayNightImageBtnDrawable.onBtnSelect(false);
                }
            }
        }
    }

    private void setCheckBox(boolean isFront) {
        this.isFront = isFront;
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.chkFrontSeatControl);
        if (checkBox != null) {
            checkBox.setChecked(isFront);
        }
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.chkRearSeatControl);
        if (checkBox2 != null) {
            checkBox2.setChecked(!isFront);
        }
    }

    private void refreshView(int resId) {
        int[] iArr = {R.id.btn_xiangshang, R.id.btn_xiangxia, R.id.btn_bodong, R.id.btn_kaobeishangbu, R.id.btn_kaobeixiabu};
        for (int i = 0; i < 5; i++) {
            DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.mView.findViewById(iArr[i]);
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

    private void refreshLeftView(int resId) {
        int[] iArr = {R.id.btn_left_xiangshang, R.id.btn_left_xiangxia, R.id.btn_left_bodong, R.id.btn_left_kaobeishangbu, R.id.btn_left_kaobeixiabu};
        for (int i = 0; i < 5; i++) {
            DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.mView.findViewById(iArr[i]);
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
            DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.mView.findViewById(iArr[i]);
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

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        if (msg.what != 4096) {
            return false;
        }
        OnRefreshCarSetInofo();
        return false;
    }

    public void OnRefreshCarSetInofo() {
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
            Switch r1 = (Switch) this.mView.findViewById(R.id.swLeft);
            if (this.mCarAirState.bLeftSeatMassageevel > 0) {
                if (r1 != null) {
                    r1.setChecked(true);
                }
            } else if (r1 != null) {
                r1.setChecked(false);
            }
            Switch r2 = (Switch) this.mView.findViewById(R.id.swRight);
            if (this.mCarAirState.bRightSeatMassageevel > 0) {
                if (r2 != null) {
                    r2.setChecked(true);
                }
            } else if (r2 != null) {
                r2.setChecked(false);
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
            if (this.mCarAirState.bRightSeatMassageevel == 1) {
                refreshRightTextView(R.id.btnright1);
                return;
            }
            if (this.mCarAirState.bRightSeatMassageevel == 2) {
                refreshRightTextView(R.id.btnright2);
                return;
            }
            if (this.mCarAirState.bRightSeatMassageevel == 3) {
                refreshRightTextView(R.id.btnright3);
                return;
            } else if (this.mCarAirState.bRightSeatMassageevel == 4) {
                refreshRightTextView(R.id.btnright4);
                return;
            } else {
                if (this.mCarAirState.bRightSeatMassageevel == 5) {
                    refreshRightTextView(R.id.btnright5);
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
        Switch r3 = (Switch) this.mView.findViewById(R.id.swLeft);
        if (this.mCarAirState.bRearLeftSeatMassageevel > 0) {
            if (r3 != null) {
                r3.setChecked(true);
            }
        } else if (r3 != null) {
            r3.setChecked(false);
        }
        Switch r4 = (Switch) this.mView.findViewById(R.id.swRight);
        if (this.mCarAirState.bRearRightSeatMassageevel > 0) {
            if (r4 != null) {
                r4.setChecked(true);
            }
        } else if (r4 != null) {
            r4.setChecked(false);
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
        if (this.mCarAirState.bRearRightSeatMassageevel == 1) {
            refreshRightTextView(R.id.btnright1);
            return;
        }
        if (this.mCarAirState.bRearRightSeatMassageevel == 2) {
            refreshRightTextView(R.id.btnright2);
            return;
        }
        if (this.mCarAirState.bRearRightSeatMassageevel == 3) {
            refreshRightTextView(R.id.btnright3);
        } else if (this.mCarAirState.bRearRightSeatMassageevel == 4) {
            refreshRightTextView(R.id.btnright4);
        } else if (this.mCarAirState.bRearRightSeatMassageevel == 5) {
            refreshRightTextView(R.id.btnright5);
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (isChecked) {
            return;
        }
        switch (buttonView.getId()) {
            case R.id.swLeft /* -1609952799 */:
                setCarLeftStrengthKey((byte) 0);
                break;
            case R.id.swRight /* -1609952798 */:
                setCarRightStrengthKey((byte) 0);
                break;
        }
    }

    private void setCarLeftStrengthKey(byte strength) {
        if (this.isFront) {
            byte[] bArr = {-32, 2, 0, 0};
            bArr[2] = -80;
            bArr[3] = strength;
            SendCmdLstToCanbus(bArr);
            SystemClock.sleep(10L);
            return;
        }
        byte[] bArr2 = {-32, 2, 0, 0};
        bArr2[2] = EventUtils.CMD_CAR_INFO;
        bArr2[3] = strength;
        SendCmdLstToCanbus(bArr2);
        SystemClock.sleep(10L);
    }

    private void setCarRightStrengthKey(byte strength) {
        if (this.isFront) {
            byte[] bArr = {-32, 2, 0, 0};
            bArr[2] = -78;
            bArr[3] = strength;
            SendCmdLstToCanbus(bArr);
            SystemClock.sleep(10L);
            return;
        }
        byte[] bArr2 = {-32, 2, 0, 0};
        bArr2[2] = EventUtils.MCU_KEY_XING;
        bArr2[3] = strength;
        SendCmdLstToCanbus(bArr2);
        SystemClock.sleep(10L);
    }
}
