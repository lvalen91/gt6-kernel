package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;
import com.szchoiceway.view.DayNightTextView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverMagDirection extends FragmentCanBase implements View.OnClickListener, Handler.Callback {
    private CheckBox chkFrontSeatControl;
    private CheckBox chkRearSeatControl;
    private boolean isFront;
    private int leftProgram;
    private int leftStrength;
    private CarAirState mCarAirState;
    private Handler mHandler;
    private BroadcastReceiver mModel = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverMagDirection.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            FragmentLandRoverMagDirection.this.mHandler.sendMessage(FragmentLandRoverMagDirection.this.mHandler.obtainMessage(4096, null));
        }
    };
    private View mView;
    private int rightProgram;
    private int rightStrength;
    private DayNightTextView tvLeftSeatVal;
    private DayNightTextView tvRightSeatVal;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_landrover_mag_direction, container, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.mHandler = new Handler(Looper.getMainLooper(), this);
        this.chkFrontSeatControl = (CheckBox) view.findViewById(R.id.chkFrontSeatControl);
        this.chkRearSeatControl = (CheckBox) view.findViewById(R.id.chkRearSeatControl);
        this.tvLeftSeatVal = (DayNightTextView) view.findViewById(R.id.tvLeftSeatVal);
        this.tvRightSeatVal = (DayNightTextView) view.findViewById(R.id.tvRightSeatVal);
        this.chkFrontSeatControl.setOnClickListener(this);
        this.chkRearSeatControl.setOnClickListener(this);
        view.findViewById(R.id.rlLeft).setOnClickListener(this);
        view.findViewById(R.id.btnLeftSeatAdd).setOnClickListener(this);
        view.findViewById(R.id.btnLeftSeatSub).setOnClickListener(this);
        view.findViewById(R.id.rlRight).setOnClickListener(this);
        view.findViewById(R.id.btnRightSeatPower).setOnClickListener(this);
        view.findViewById(R.id.btnLeftSeatPower).setOnClickListener(this);
        view.findViewById(R.id.btnRightSeatAdd).setOnClickListener(this);
        view.findViewById(R.id.btnRightSeatSub).setOnClickListener(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.CAN_NEW_CAR_AIR_DATA_INFO_EVT);
        getContext().registerReceiver(this.mModel, intentFilter);
        setCheckBox(true);
        this.mHandler.sendMessage(this.mHandler.obtainMessage(4096, null));
    }

    private void setCheckBox(boolean isFront) {
        this.isFront = isFront;
        CheckBox checkBox = this.chkFrontSeatControl;
        if (checkBox != null) {
            checkBox.setChecked(isFront);
        }
        CheckBox checkBox2 = this.chkRearSeatControl;
        if (checkBox2 != null) {
            checkBox2.setChecked(!isFront);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnLeftSeatAdd /* -1609954733 */:
                if (this.leftStrength >= 4) {
                    this.leftStrength = 4;
                }
                if (this.isFront) {
                    int i = this.leftStrength + 1;
                    this.leftStrength = i;
                    sendCarKey(EventUtils.CARTYPE_WEILANG_LO, i);
                } else {
                    int i2 = this.leftStrength + 1;
                    this.leftStrength = i2;
                    sendCarKey(EventUtils.CARTYPE_RAV4, i2);
                }
                break;
            case R.id.btnLeftSeatPower /* -1609954729 */:
                if (this.leftStrength != 0) {
                    if (this.isFront) {
                        sendCarKey(EventUtils.CARTYPE_WEILANG_LO, 0);
                    } else {
                        sendCarKey(EventUtils.CARTYPE_RAV4, 0);
                    }
                } else if (this.isFront) {
                    sendCarKey(EventUtils.CARTYPE_WEILANG_LO, 1);
                } else {
                    sendCarKey(EventUtils.CARTYPE_RAV4, 1);
                }
                break;
            case R.id.btnLeftSeatSub /* -1609954728 */:
                if (this.leftStrength < 1) {
                    this.leftStrength = 1;
                }
                if (this.isFront) {
                    int i3 = this.leftStrength - 1;
                    this.leftStrength = i3;
                    sendCarKey(EventUtils.CARTYPE_WEILANG_LO, i3);
                } else {
                    int i4 = this.leftStrength - 1;
                    this.leftStrength = i4;
                    sendCarKey(EventUtils.CARTYPE_RAV4, i4);
                }
                break;
            case R.id.btnRightSeatAdd /* -1609954472 */:
                if (this.rightStrength >= 4) {
                    this.rightStrength = 4;
                }
                if (this.isFront) {
                    int i5 = this.rightStrength + 1;
                    this.rightStrength = i5;
                    sendCarKey(EventUtils.CARTYPE_TULE_LO, i5);
                } else {
                    int i6 = this.rightStrength + 1;
                    this.rightStrength = i6;
                    sendCarKey(EventUtils.CARTYPE_HIGHLANDER_LO, i6);
                }
                break;
            case R.id.btnRightSeatPower /* -1609954468 */:
                if (this.rightStrength != 0) {
                    if (this.isFront) {
                        sendCarKey(EventUtils.CARTYPE_TULE_LO, 0);
                    } else {
                        sendCarKey(EventUtils.CARTYPE_HIGHLANDER_LO, 0);
                    }
                } else if (this.isFront) {
                    sendCarKey(EventUtils.CARTYPE_TULE_LO, 1);
                } else {
                    sendCarKey(EventUtils.CARTYPE_HIGHLANDER_LO, 1);
                }
                break;
            case R.id.btnRightSeatSub /* -1609954467 */:
                if (this.rightStrength < 1) {
                    this.rightStrength = 1;
                }
                if (this.isFront) {
                    int i7 = this.rightStrength - 1;
                    this.rightStrength = i7;
                    sendCarKey(EventUtils.CARTYPE_TULE_LO, i7);
                } else {
                    int i8 = this.rightStrength - 1;
                    this.rightStrength = i8;
                    sendCarKey(EventUtils.CARTYPE_HIGHLANDER_LO, i8);
                }
                break;
            case R.id.chkFrontSeatControl /* -1609954225 */:
                setCheckBox(true);
                break;
            case R.id.chkRearSeatControl /* -1609954177 */:
                setCheckBox(false);
                break;
            case R.id.rlLeft /* -1609952982 */:
                if (this.leftProgram >= 5) {
                    this.leftProgram = 0;
                }
                if (this.isFront) {
                    int i9 = this.leftProgram + 1;
                    this.leftProgram = i9;
                    sendCarKey(EventUtils.CARTYPE_WEILANG_HI, i9);
                } else {
                    int i10 = this.leftProgram + 1;
                    this.leftProgram = i10;
                    sendCarKey(EventUtils.CARTYPE_BENZ_GLS, i10);
                }
                break;
            case R.id.rlRight /* -1609952978 */:
                if (this.rightProgram >= 5) {
                    this.rightProgram = 0;
                }
                if (this.isFront) {
                    int i11 = this.rightProgram + 1;
                    this.rightProgram = i11;
                    sendCarKey(EventUtils.CARTYPE_TULE_HI, i11);
                } else {
                    int i12 = this.rightProgram + 1;
                    this.rightProgram = i12;
                    sendCarKey(EventUtils.CARTYPE_HIGHLANDER_HI, i12);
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

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        if (msg.what != 4096) {
            return false;
        }
        OnRefreshCarSetInofo();
        return false;
    }

    private void OnRefreshCarSetInofo() {
        DayNightTextView dayNightTextView;
        DayNightTextView dayNightTextView2;
        DayNightTextView dayNightTextView3;
        DayNightTextView dayNightTextView4;
        CarAirState carAirStateGetCarAirState = TDLandRoverCan.GetCarAirState();
        this.mCarAirState = carAirStateGetCarAirState;
        if (carAirStateGetCarAirState == null || this.mView == null || getActivity() == null) {
            return;
        }
        if (this.isFront) {
            DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnLeftSeatPower);
            if (dayNightImageBtnDrawable != null) {
                dayNightImageBtnDrawable.onBtnSelect(true);
            }
            DayNightTextView dayNightTextView5 = this.tvLeftSeatVal;
            if (dayNightTextView5 != null) {
                dayNightTextView5.setVisibility(0);
            }
            View viewFindViewById = this.mView.findViewById(R.id.btnLeftSeatAdd);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            View viewFindViewById2 = this.mView.findViewById(R.id.btnLeftSeatSub);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            this.leftStrength = this.mCarAirState.bLeftSeatMassageevel;
            if (this.mCarAirState.bLeftSeatMassageevel == 0) {
                if (dayNightImageBtnDrawable != null) {
                    dayNightImageBtnDrawable.onBtnSelect(false);
                }
                DayNightTextView dayNightTextView6 = this.tvLeftSeatVal;
                if (dayNightTextView6 != null) {
                    dayNightTextView6.setVisibility(8);
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
            } else if (this.mCarAirState.bLeftSeatMassageevel == 1) {
                DayNightTextView dayNightTextView7 = this.tvLeftSeatVal;
                if (dayNightTextView7 != null) {
                    dayNightTextView7.setText(AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                }
            } else if (this.mCarAirState.bLeftSeatMassageevel == 2) {
                DayNightTextView dayNightTextView8 = this.tvLeftSeatVal;
                if (dayNightTextView8 != null) {
                    dayNightTextView8.setText(AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                }
            } else if (this.mCarAirState.bLeftSeatMassageevel == 3) {
                DayNightTextView dayNightTextView9 = this.tvLeftSeatVal;
                if (dayNightTextView9 != null) {
                    dayNightTextView9.setText("3");
                }
            } else if (this.mCarAirState.bLeftSeatMassageevel == 4) {
                DayNightTextView dayNightTextView10 = this.tvLeftSeatVal;
                if (dayNightTextView10 != null) {
                    dayNightTextView10.setText("4");
                }
            } else if (this.mCarAirState.bLeftSeatMassageevel == 5 && (dayNightTextView3 = this.tvLeftSeatVal) != null) {
                dayNightTextView3.setText("5");
            }
            this.rightStrength = this.mCarAirState.bRightSeatMassageevel;
            DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnRightSeatPower);
            if (dayNightImageBtnDrawable2 != null) {
                dayNightImageBtnDrawable2.onBtnSelect(true);
            }
            DayNightTextView dayNightTextView11 = this.tvRightSeatVal;
            if (dayNightTextView11 != null) {
                dayNightTextView11.setVisibility(0);
            }
            View viewFindViewById3 = this.mView.findViewById(R.id.btnRightSeatAdd);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
            View viewFindViewById4 = this.mView.findViewById(R.id.btnRightSeatSub);
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(0);
            }
            if (this.mCarAirState.bRightSeatMassageevel == 0) {
                if (dayNightImageBtnDrawable2 != null) {
                    dayNightImageBtnDrawable2.onBtnSelect(false);
                }
                DayNightTextView dayNightTextView12 = this.tvRightSeatVal;
                if (dayNightTextView12 != null) {
                    dayNightTextView12.setVisibility(8);
                }
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setVisibility(8);
                }
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setVisibility(8);
                }
            } else if (this.mCarAirState.bRightSeatMassageevel == 1) {
                DayNightTextView dayNightTextView13 = this.tvRightSeatVal;
                if (dayNightTextView13 != null) {
                    dayNightTextView13.setText(AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
                }
            } else if (this.mCarAirState.bRightSeatMassageevel == 2) {
                DayNightTextView dayNightTextView14 = this.tvRightSeatVal;
                if (dayNightTextView14 != null) {
                    dayNightTextView14.setText(AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
                }
            } else if (this.mCarAirState.bRightSeatMassageevel == 3) {
                DayNightTextView dayNightTextView15 = this.tvRightSeatVal;
                if (dayNightTextView15 != null) {
                    dayNightTextView15.setText("3");
                }
            } else if (this.mCarAirState.bRightSeatMassageevel == 4) {
                DayNightTextView dayNightTextView16 = this.tvRightSeatVal;
                if (dayNightTextView16 != null) {
                    dayNightTextView16.setText("4");
                }
            } else if (this.mCarAirState.bRightSeatMassageevel == 5 && (dayNightTextView4 = this.tvRightSeatVal) != null) {
                dayNightTextView4.setText("5");
            }
            this.leftProgram = this.mCarAirState.byLeftSeatMassageProgram;
            this.rightProgram = this.mCarAirState.byRightSeatMassageProgram;
            ImageView imageView = (ImageView) this.mView.findViewById(R.id.ivLeftbg);
            ImageView imageView2 = (ImageView) this.mView.findViewById(R.id.ivLeftfg);
            ImageView imageView3 = (ImageView) this.mView.findViewById(R.id.ivRightBg);
            ImageView imageView4 = (ImageView) this.mView.findViewById(R.id.ivRightFg);
            if (imageView4 == null || imageView3 == null || imageView == null || imageView2 == null) {
                return;
            }
            if (this.mCarAirState.bLeftSeatMassageevel < 1) {
                imageView.setVisibility(8);
                imageView2.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                imageView2.setVisibility(0);
            }
            if (this.mCarAirState.bRightSeatMassageevel < 1) {
                imageView3.setVisibility(8);
                imageView4.setVisibility(8);
            } else {
                imageView3.setVisibility(0);
                imageView4.setVisibility(0);
            }
            int i = this.leftProgram;
            if (i == 1) {
                imageView.setImageResource(R.drawable.chwy_ui4_msg_bg_left_yaobu);
                imageView2.setImageResource(R.drawable.chwy_ui4_msg_fg_leftxia);
            } else if (i == 2) {
                imageView.setImageResource(R.drawable.chwy_ui4_bg_left_jianbu);
                imageView2.setImageResource(R.drawable.chwy_ui4_msg_fg_leftshang);
            } else if (i == 3) {
                imageView.setImageResource(R.drawable.chwy_ui4_msg_bg_bodong);
                imageView2.setImageResource(R.drawable.chwy_ui4_msg_fg_leftxia);
            } else if (i == 4) {
                imageView.setImageResource(R.drawable.chwy_ui4_msg_bg_bodong);
                imageView2.setImageResource(R.drawable.chwy_ui4_msg_fg_leftshang);
            } else if (i == 5) {
                imageView.setImageResource(R.drawable.chwy_ui4_msg_bg_bodong);
                imageView2.setImageResource(R.drawable.chwy_ui4_msg_fg_bodong);
            }
            int i2 = this.rightProgram;
            if (i2 == 1) {
                imageView3.setImageResource(R.drawable.chwy_ui4_msg_bg_right_yaobu);
                imageView4.setImageResource(R.drawable.chwy_ui4_msg_fg_rightxia);
                return;
            }
            if (i2 == 2) {
                imageView3.setImageResource(R.drawable.chwy_ui4_bg_right_jianbu);
                imageView4.setImageResource(R.drawable.chwy_ui4_msg_fg_rightshang);
                return;
            }
            if (i2 == 3) {
                imageView3.setImageResource(R.drawable.chwy_ui4_msg_bg_right_bodong);
                imageView4.setImageResource(R.drawable.chwy_ui4_msg_fg_rightxia);
                return;
            } else if (i2 == 4) {
                imageView3.setImageResource(R.drawable.chwy_ui4_msg_bg_right_bodong);
                imageView4.setImageResource(R.drawable.chwy_ui4_msg_fg_rightshang);
                return;
            } else {
                if (i2 == 5) {
                    imageView3.setImageResource(R.drawable.chwy_ui4_msg_bg_right_bodong);
                    imageView4.setImageResource(R.drawable.chwy_ui4_msg_fg_right_bodong);
                    return;
                }
                return;
            }
        }
        this.leftStrength = this.mCarAirState.bRearLeftSeatMassageevel;
        DayNightImageBtnDrawable dayNightImageBtnDrawable3 = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnLeftSeatPower);
        if (dayNightImageBtnDrawable3 != null) {
            dayNightImageBtnDrawable3.onBtnSelect(true);
        }
        DayNightTextView dayNightTextView17 = this.tvLeftSeatVal;
        if (dayNightTextView17 != null) {
            dayNightTextView17.setVisibility(0);
        }
        View viewFindViewById5 = this.mView.findViewById(R.id.btnLeftSeatAdd);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(0);
        }
        View viewFindViewById6 = this.mView.findViewById(R.id.btnLeftSeatSub);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setVisibility(0);
        }
        if (this.leftStrength == 0) {
            if (dayNightImageBtnDrawable3 != null) {
                dayNightImageBtnDrawable3.onBtnSelect(false);
            }
            DayNightTextView dayNightTextView18 = this.tvLeftSeatVal;
            if (dayNightTextView18 != null) {
                dayNightTextView18.setVisibility(8);
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setVisibility(8);
            }
            if (viewFindViewById6 != null) {
                viewFindViewById6.setVisibility(8);
            }
        }
        if (this.mCarAirState.bRearLeftSeatMassageevel >= 1 && this.mCarAirState.bRearLeftSeatMassageevel <= 5 && (dayNightTextView2 = this.tvLeftSeatVal) != null) {
            dayNightTextView2.setText(String.valueOf(this.mCarAirState.bRearLeftSeatMassageevel));
        }
        this.rightStrength = this.mCarAirState.bRearRightSeatMassageevel;
        DayNightImageBtnDrawable dayNightImageBtnDrawable4 = (DayNightImageBtnDrawable) this.mView.findViewById(R.id.btnRightSeatPower);
        if (dayNightImageBtnDrawable4 != null) {
            dayNightImageBtnDrawable4.onBtnSelect(true);
        }
        DayNightTextView dayNightTextView19 = this.tvRightSeatVal;
        if (dayNightTextView19 != null) {
            dayNightTextView19.setVisibility(0);
        }
        View viewFindViewById7 = this.mView.findViewById(R.id.btnRightSeatAdd);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setVisibility(0);
        }
        View viewFindViewById8 = this.mView.findViewById(R.id.btnRightSeatSub);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setVisibility(0);
        }
        if (this.rightStrength == 0) {
            if (dayNightImageBtnDrawable4 != null) {
                dayNightImageBtnDrawable4.onBtnSelect(false);
            }
            DayNightTextView dayNightTextView20 = this.tvRightSeatVal;
            if (dayNightTextView20 != null) {
                dayNightTextView20.setVisibility(8);
            }
            if (viewFindViewById7 != null) {
                viewFindViewById7.setVisibility(8);
            }
            if (viewFindViewById8 != null) {
                viewFindViewById8.setVisibility(8);
            }
        }
        if (this.mCarAirState.bRearRightSeatMassageevel >= 1 && this.mCarAirState.bRearRightSeatMassageevel <= 5 && (dayNightTextView = this.tvRightSeatVal) != null) {
            dayNightTextView.setText(String.valueOf(this.mCarAirState.bRearRightSeatMassageevel));
        }
        this.leftProgram = this.mCarAirState.byRearLeftSeatMassageProgram;
        this.rightProgram = this.mCarAirState.byRearRightSeatMassageProgram;
        ImageView imageView5 = (ImageView) this.mView.findViewById(R.id.ivLeftbg);
        ImageView imageView6 = (ImageView) this.mView.findViewById(R.id.ivLeftfg);
        ImageView imageView7 = (ImageView) this.mView.findViewById(R.id.ivRightBg);
        ImageView imageView8 = (ImageView) this.mView.findViewById(R.id.ivRightFg);
        if (imageView8 == null || imageView7 == null || imageView5 == null || imageView6 == null) {
            return;
        }
        if (this.mCarAirState.bRearRightSeatMassageevel < 1) {
            imageView7.setVisibility(8);
            imageView8.setVisibility(8);
        } else {
            imageView7.setVisibility(0);
            imageView8.setVisibility(0);
        }
        if (this.mCarAirState.bRearLeftSeatMassageevel < 1) {
            imageView5.setVisibility(8);
            imageView6.setVisibility(8);
        } else {
            imageView5.setVisibility(0);
            imageView6.setVisibility(0);
        }
        int i3 = this.leftProgram;
        if (i3 == 1) {
            imageView5.setImageResource(R.drawable.chwy_ui4_msg_bg_left_yaobu);
            imageView6.setImageResource(R.drawable.chwy_ui4_msg_fg_leftxia);
        } else if (i3 == 2) {
            imageView5.setImageResource(R.drawable.chwy_ui4_bg_left_jianbu);
            imageView6.setImageResource(R.drawable.chwy_ui4_msg_fg_leftshang);
        } else if (i3 == 3) {
            imageView5.setImageResource(R.drawable.chwy_ui4_msg_bg_bodong);
            imageView6.setImageResource(R.drawable.chwy_ui4_msg_fg_leftxia);
        } else if (i3 == 4) {
            imageView5.setImageResource(R.drawable.chwy_ui4_msg_bg_bodong);
            imageView6.setImageResource(R.drawable.chwy_ui4_msg_fg_leftshang);
        } else if (i3 == 5) {
            imageView5.setImageResource(R.drawable.chwy_ui4_msg_bg_bodong);
            imageView6.setImageResource(R.drawable.chwy_ui4_msg_fg_bodong);
        }
        int i4 = this.rightProgram;
        if (i4 == 1) {
            imageView7.setImageResource(R.drawable.chwy_ui4_msg_bg_right_yaobu);
            imageView8.setImageResource(R.drawable.chwy_ui4_msg_fg_rightxia);
            return;
        }
        if (i4 == 2) {
            imageView7.setImageResource(R.drawable.chwy_ui4_bg_right_jianbu);
            imageView8.setImageResource(R.drawable.chwy_ui4_msg_fg_rightshang);
            return;
        }
        if (i4 == 3) {
            imageView7.setImageResource(R.drawable.chwy_ui4_msg_bg_right_bodong);
            imageView8.setImageResource(R.drawable.chwy_ui4_msg_fg_rightxia);
        } else if (i4 == 4) {
            imageView7.setImageResource(R.drawable.chwy_ui4_msg_bg_right_bodong);
            imageView8.setImageResource(R.drawable.chwy_ui4_msg_fg_rightshang);
        } else if (i4 == 5) {
            imageView7.setImageResource(R.drawable.chwy_ui4_msg_bg_right_bodong);
            imageView8.setImageResource(R.drawable.chwy_ui4_msg_fg_right_bodong);
        }
    }
}
