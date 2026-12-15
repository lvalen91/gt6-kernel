package com.szchoiceway.canbus.FocusCanbus;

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
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.ScaleView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFordXpSeat extends FragmentCanBase implements View.OnClickListener {
    public static final String CAN_SEAT_DATA = "CAN_SEAT_DATA";
    public static final String CAN_SEAT_DATA_EVT = "com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT";
    public static final String TAG = "FragmentFordXpSeat";
    private View mView = null;
    private SeatReceiver mModule = new SeatReceiver();
    private RelativeLayout mLytSeatAdjust = null;
    private RelativeLayout mLytSeatMassage = null;
    private ScaleView mSvSeatUpLvl = null;
    private ScaleView mSvSeatMidLvl = null;
    private ScaleView mSvSeatDownLvl = null;
    private ScaleView mSvSeatSideLvl = null;
    private ScaleView mSvSeatBottomLvl = null;
    private View mVwDriverUpAdjust = null;
    private View mVwDriverMidAdjust = null;
    private View mVwDriverDownAdjust = null;
    private View mVwDriverSideAdjust = null;
    private View mVwDriverBottomAdjust = null;
    private View mVwCustomerUpAdjust = null;
    private View mVwCustomerMidAdjust = null;
    private View mVwCustomerDownAdjust = null;
    private View mVwCustomerSideAdjust = null;
    private View mVwCustomerBottomAdjust = null;
    private View mVwFocusItem0 = null;
    private View mVwFocusItem1 = null;
    private View mVwFocusItem2 = null;
    private View mVwFocusItem3 = null;
    private View mVwFocusItem4 = null;
    private CheckBox mChkSeatUpMassageClosed = null;
    private CheckBox mChkSeatUpMassageLow = null;
    private CheckBox mChkSeatUpMassageHight = null;
    private CheckBox mChkSeatDownMassageClosed = null;
    private CheckBox mChkSeatDownMassageLow = null;
    private CheckBox mChkSeatDownMassageHight = null;
    private View mVwDriverUpMassage = null;
    private View mVwDriverDownMassage = null;
    private View mVwCustomerUpMassage = null;
    private View mVwCustomerDownMassage = null;
    private CheckBox mChkDriverSeat = null;
    private CheckBox mChkCustomerSeat = null;
    private CheckBox mChkSeatAdjust = null;
    private CheckBox mChkSeatMassage = null;
    private byte[] mDriverData = new byte[8];
    private byte[] mCustomerData = new byte[8];
    private int mCurSeatState = 0;
    private int mCurAdjustState = 0;
    byte[] data = null;
    private int mOldDriverAdjust = 0;
    private int mOldCustomerAdjust = 0;
    private int mOldDriverMassage = 5;
    private int mOldCustomerMassage = 5;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFordXpSeat.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i != 0) {
                if (i == 1 || i == 2) {
                    FragmentFordXpSeat.this.refreshDriverSeat();
                    return;
                }
                return;
            }
            if (FragmentFordXpSeat.this.data == null || FragmentFordXpSeat.this.data.length < 14) {
                return;
            }
            ArrayCopyUtil.arraycopy(FragmentFordXpSeat.this.data, 0, FragmentFordXpSeat.this.mDriverData, 1, FragmentFordXpSeat.this.mDriverData.length - 1);
            ArrayCopyUtil.arraycopy(FragmentFordXpSeat.this.data, 7, FragmentFordXpSeat.this.mCustomerData, 1, FragmentFordXpSeat.this.mCustomerData.length - 1);
            FragmentFordXpSeat.this.mhandler.sendEmptyMessage(1);
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_ford_carair_seat, (ViewGroup) null, false);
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
        if (view == null) {
            return;
        }
        sendQToCan((byte) 72, (byte) 0);
        int[] iArr = {R.id.chkDriverSeat, R.id.chkCustomerSeat, R.id.btnSeatUpLeft, R.id.btnSeatUpRight, R.id.btnSeatMidLeft, R.id.btnSeatMidRight, R.id.btnSeatDownLeft, R.id.btnSeatDownRight, R.id.chkSeatAdjust, R.id.chkMassageAdjust, R.id.chkSeatUpMassageClosed, R.id.chkSeatUpMassageLow, R.id.chkSeatUpMassageHight, R.id.chkSeatDownMassageClosed, R.id.chkSeatDownMassageLow, R.id.chkSeatDownMassageHight};
        for (int i = 0; i < 16; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mLytSeatAdjust = (RelativeLayout) view.findViewById(R.id.lytSeatAdjust);
        this.mLytSeatMassage = (RelativeLayout) view.findViewById(R.id.lytSeatMassage);
        this.mSvSeatUpLvl = (ScaleView) view.findViewById(R.id.svSeatUpLvl);
        this.mSvSeatMidLvl = (ScaleView) view.findViewById(R.id.svSeatMidLvl);
        this.mSvSeatDownLvl = (ScaleView) view.findViewById(R.id.svSeatDownLvl);
        this.mVwDriverUpAdjust = view.findViewById(R.id.vwDriverUpAdjust);
        this.mVwDriverMidAdjust = view.findViewById(R.id.vwDriverMidAdjust);
        this.mVwDriverDownAdjust = view.findViewById(R.id.vwDriverDownAdjust);
        this.mVwCustomerUpAdjust = view.findViewById(R.id.vwCustomerUpAdjust);
        this.mVwCustomerMidAdjust = view.findViewById(R.id.vwCustomerMidAdjust);
        this.mVwCustomerDownAdjust = view.findViewById(R.id.vwCustomerDownAdjust);
        this.mChkSeatUpMassageClosed = (CheckBox) view.findViewById(R.id.chkSeatUpMassageClosed);
        this.mChkSeatUpMassageLow = (CheckBox) view.findViewById(R.id.chkSeatUpMassageLow);
        this.mChkSeatUpMassageHight = (CheckBox) view.findViewById(R.id.chkSeatUpMassageHight);
        this.mChkSeatDownMassageClosed = (CheckBox) view.findViewById(R.id.chkSeatDownMassageClosed);
        this.mChkSeatDownMassageLow = (CheckBox) view.findViewById(R.id.chkSeatDownMassageLow);
        this.mChkSeatDownMassageHight = (CheckBox) view.findViewById(R.id.chkSeatDownMassageHight);
        this.mVwDriverUpMassage = view.findViewById(R.id.vwDriverUpMassage);
        this.mVwDriverDownMassage = view.findViewById(R.id.vwDriverDownMassage);
        this.mVwCustomerUpMassage = view.findViewById(R.id.vwCustomerUpMassage);
        this.mVwCustomerDownMassage = view.findViewById(R.id.vwCustomerDownMassage);
        this.mChkDriverSeat = (CheckBox) view.findViewById(R.id.chkDriverSeat);
        this.mChkCustomerSeat = (CheckBox) view.findViewById(R.id.chkCustomerSeat);
        this.mChkSeatAdjust = (CheckBox) view.findViewById(R.id.chkSeatAdjust);
        this.mChkSeatMassage = (CheckBox) view.findViewById(R.id.chkMassageAdjust);
        this.mVwFocusItem0 = view.findViewById(R.id.vwFocusItem0);
        this.mVwFocusItem1 = view.findViewById(R.id.vwFocusItem1);
        this.mVwFocusItem2 = view.findViewById(R.id.vwFocusItem2);
        sendSeatKey((byte) -68, (byte) 1);
        this.data = FordF150Can.getmSeatData();
        this.mCurSeatState = 0;
        this.mCurAdjustState = 0;
        this.mhandler.sendEmptyMessage(0);
        refreshDriverSeat();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT");
        if (getContext() != null) {
            getContext().registerReceiver(this.mModule, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshDriverSeat() {
        CheckBox checkBox;
        CheckBox checkBox2;
        CheckBox checkBox3;
        CheckBox checkBox4;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        View view = this.mVwDriverUpAdjust;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.mVwDriverMidAdjust;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        View view3 = this.mVwDriverDownAdjust;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.mVwDriverSideAdjust;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.mVwDriverBottomAdjust;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.mVwCustomerUpAdjust;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        View view7 = this.mVwCustomerMidAdjust;
        if (view7 != null) {
            view7.setVisibility(8);
        }
        View view8 = this.mVwCustomerDownAdjust;
        if (view8 != null) {
            view8.setVisibility(8);
        }
        View view9 = this.mVwCustomerSideAdjust;
        if (view9 != null) {
            view9.setVisibility(8);
        }
        View view10 = this.mVwCustomerBottomAdjust;
        if (view10 != null) {
            view10.setVisibility(8);
        }
        View view11 = this.mVwDriverUpMassage;
        if (view11 != null) {
            view11.setVisibility(8);
        }
        View view12 = this.mVwDriverDownMassage;
        if (view12 != null) {
            view12.setVisibility(8);
        }
        View view13 = this.mVwCustomerUpMassage;
        if (view13 != null) {
            view13.setVisibility(8);
        }
        View view14 = this.mVwCustomerDownMassage;
        if (view14 != null) {
            view14.setVisibility(8);
        }
        View view15 = this.mVwFocusItem0;
        if (view15 != null) {
            view15.setVisibility(8);
        }
        View view16 = this.mVwFocusItem1;
        if (view16 != null) {
            view16.setVisibility(8);
        }
        View view17 = this.mVwFocusItem2;
        if (view17 != null) {
            view17.setVisibility(8);
        }
        View view18 = this.mVwFocusItem3;
        if (view18 != null) {
            view18.setVisibility(8);
        }
        View view19 = this.mVwFocusItem4;
        if (view19 != null) {
            view19.setVisibility(8);
        }
        if (this.mCurSeatState == 0) {
            CheckBox checkBox5 = this.mChkDriverSeat;
            if (checkBox5 != null) {
                checkBox5.setChecked(true);
            }
            CheckBox checkBox6 = this.mChkCustomerSeat;
            if (checkBox6 != null) {
                checkBox6.setChecked(false);
            }
            if (this.mCurAdjustState == 0) {
                CheckBox checkBox7 = this.mChkSeatAdjust;
                if (checkBox7 != null) {
                    checkBox7.setChecked(true);
                }
                CheckBox checkBox8 = this.mChkSeatMassage;
                if (checkBox8 != null) {
                    checkBox8.setChecked(false);
                }
                RelativeLayout relativeLayout = this.mLytSeatAdjust;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                RelativeLayout relativeLayout2 = this.mLytSeatMassage;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(8);
                }
                byte[] bArr = this.mDriverData;
                this.mOldDriverAdjust = bArr[0];
                byte b = bArr[0];
                if (b == 0) {
                    View view20 = this.mVwDriverUpAdjust;
                    if (view20 != null) {
                        view20.setVisibility(0);
                    }
                    View view21 = this.mVwFocusItem0;
                    if (view21 != null) {
                        view21.setVisibility(0);
                    }
                } else if (b == 1) {
                    View view22 = this.mVwDriverMidAdjust;
                    if (view22 != null) {
                        view22.setVisibility(0);
                    }
                    View view23 = this.mVwFocusItem1;
                    if (view23 != null) {
                        view23.setVisibility(0);
                    }
                } else if (b == 2) {
                    View view24 = this.mVwDriverDownAdjust;
                    if (view24 != null) {
                        view24.setVisibility(0);
                    }
                    View view25 = this.mVwFocusItem2;
                    if (view25 != null) {
                        view25.setVisibility(0);
                    }
                } else if (b == 3) {
                    View view26 = this.mVwDriverSideAdjust;
                    if (view26 != null) {
                        view26.setVisibility(0);
                    }
                    View view27 = this.mVwFocusItem3;
                    if (view27 != null) {
                        view27.setVisibility(0);
                    }
                } else if (b == 4) {
                    View view28 = this.mVwDriverBottomAdjust;
                    if (view28 != null) {
                        view28.setVisibility(0);
                    }
                    View view29 = this.mVwFocusItem4;
                    if (view29 != null) {
                        view29.setVisibility(0);
                    }
                }
                ScaleView scaleView = this.mSvSeatUpLvl;
                if (scaleView != null) {
                    scaleView.setScaleCurValue(this.mDriverData[1] & 255);
                }
                ScaleView scaleView2 = this.mSvSeatMidLvl;
                if (scaleView2 != null) {
                    scaleView2.setScaleCurValue(this.mDriverData[2] & 255);
                }
                ScaleView scaleView3 = this.mSvSeatDownLvl;
                if (scaleView3 != null) {
                    scaleView3.setScaleCurValue(this.mDriverData[3] & 255);
                }
                ScaleView scaleView4 = this.mSvSeatSideLvl;
                if (scaleView4 != null) {
                    scaleView4.setScaleCurValue(this.mDriverData[4] & 255);
                }
                ScaleView scaleView5 = this.mSvSeatBottomLvl;
                if (scaleView5 != null) {
                    scaleView5.setScaleCurValue(this.mDriverData[5] & 255);
                    return;
                }
                return;
            }
            CheckBox checkBox9 = this.mChkSeatAdjust;
            if (checkBox9 != null) {
                checkBox9.setChecked(false);
            }
            CheckBox checkBox10 = this.mChkSeatMassage;
            if (checkBox10 != null) {
                checkBox10.setChecked(true);
            }
            RelativeLayout relativeLayout3 = this.mLytSeatAdjust;
            if (relativeLayout3 != null) {
                relativeLayout3.setVisibility(8);
            }
            RelativeLayout relativeLayout4 = this.mLytSeatMassage;
            if (relativeLayout4 != null) {
                relativeLayout4.setVisibility(0);
            }
            byte[] bArr2 = this.mDriverData;
            this.mOldDriverMassage = bArr2[0];
            byte b2 = bArr2[0];
            if (b2 == 5) {
                View view30 = this.mVwDriverUpMassage;
                if (view30 != null) {
                    view30.setVisibility(0);
                }
                View view31 = this.mVwFocusItem0;
                if (view31 != null) {
                    view31.setVisibility(0);
                }
            } else if (b2 == 6) {
                View view32 = this.mVwDriverDownMassage;
                if (view32 != null) {
                    view32.setVisibility(0);
                }
                View view33 = this.mVwFocusItem1;
                if (view33 != null) {
                    view33.setVisibility(0);
                }
            }
            CheckBox checkBox11 = this.mChkSeatUpMassageClosed;
            if (checkBox11 != null) {
                checkBox11.setChecked(false);
            }
            CheckBox checkBox12 = this.mChkSeatUpMassageLow;
            if (checkBox12 != null) {
                checkBox12.setChecked(false);
            }
            CheckBox checkBox13 = this.mChkSeatUpMassageHight;
            if (checkBox13 != null) {
                checkBox13.setChecked(false);
            }
            byte b3 = this.mDriverData[6];
            if (b3 == 0) {
                CheckBox checkBox14 = this.mChkSeatUpMassageClosed;
                if (checkBox14 != null) {
                    checkBox14.setChecked(true);
                }
            } else if (b3 == 1) {
                CheckBox checkBox15 = this.mChkSeatUpMassageLow;
                if (checkBox15 != null) {
                    checkBox15.setChecked(true);
                }
            } else if (b3 == 2 && (checkBox4 = this.mChkSeatUpMassageHight) != null) {
                checkBox4.setChecked(true);
            }
            CheckBox checkBox16 = this.mChkSeatDownMassageClosed;
            if (checkBox16 != null) {
                checkBox16.setChecked(false);
            }
            CheckBox checkBox17 = this.mChkSeatDownMassageLow;
            if (checkBox17 != null) {
                checkBox17.setChecked(false);
            }
            CheckBox checkBox18 = this.mChkSeatDownMassageHight;
            if (checkBox18 != null) {
                checkBox18.setChecked(false);
            }
            byte b4 = this.mDriverData[7];
            if (b4 == 0) {
                CheckBox checkBox19 = this.mChkSeatDownMassageClosed;
                if (checkBox19 != null) {
                    checkBox19.setChecked(true);
                    return;
                }
                return;
            }
            if (b4 != 1) {
                if (b4 == 2 && (checkBox3 = this.mChkSeatDownMassageHight) != null) {
                    checkBox3.setChecked(true);
                    return;
                }
                return;
            }
            CheckBox checkBox20 = this.mChkSeatDownMassageLow;
            if (checkBox20 != null) {
                checkBox20.setChecked(true);
                return;
            }
            return;
        }
        CheckBox checkBox21 = this.mChkDriverSeat;
        if (checkBox21 != null) {
            checkBox21.setChecked(false);
        }
        CheckBox checkBox22 = this.mChkCustomerSeat;
        if (checkBox22 != null) {
            checkBox22.setChecked(true);
        }
        if (this.mCurAdjustState == 0) {
            CheckBox checkBox23 = this.mChkSeatAdjust;
            if (checkBox23 != null) {
                checkBox23.setChecked(true);
            }
            CheckBox checkBox24 = this.mChkSeatMassage;
            if (checkBox24 != null) {
                checkBox24.setChecked(false);
            }
            RelativeLayout relativeLayout5 = this.mLytSeatAdjust;
            if (relativeLayout5 != null) {
                relativeLayout5.setVisibility(0);
            }
            RelativeLayout relativeLayout6 = this.mLytSeatMassage;
            if (relativeLayout6 != null) {
                relativeLayout6.setVisibility(8);
            }
            byte[] bArr3 = this.mCustomerData;
            this.mOldCustomerAdjust = bArr3[0];
            byte b5 = bArr3[0];
            if (b5 == 0) {
                View view34 = this.mVwCustomerUpAdjust;
                if (view34 != null) {
                    view34.setVisibility(0);
                }
                View view35 = this.mVwFocusItem0;
                if (view35 != null) {
                    view35.setVisibility(0);
                }
            } else if (b5 == 1) {
                View view36 = this.mVwCustomerMidAdjust;
                if (view36 != null) {
                    view36.setVisibility(0);
                }
                View view37 = this.mVwFocusItem1;
                if (view37 != null) {
                    view37.setVisibility(0);
                }
            } else if (b5 == 2) {
                View view38 = this.mVwCustomerDownAdjust;
                if (view38 != null) {
                    view38.setVisibility(0);
                }
                View view39 = this.mVwFocusItem2;
                if (view39 != null) {
                    view39.setVisibility(0);
                }
            } else if (b5 == 3) {
                View view40 = this.mVwCustomerSideAdjust;
                if (view40 != null) {
                    view40.setVisibility(0);
                }
                View view41 = this.mVwFocusItem3;
                if (view41 != null) {
                    view41.setVisibility(0);
                }
            } else if (b5 == 4) {
                View view42 = this.mVwCustomerBottomAdjust;
                if (view42 != null) {
                    view42.setVisibility(0);
                }
                View view43 = this.mVwFocusItem3;
                if (view43 != null) {
                    view43.setVisibility(0);
                }
            }
            ScaleView scaleView6 = this.mSvSeatUpLvl;
            if (scaleView6 != null) {
                scaleView6.setScaleCurValue(this.mCustomerData[1] & 255);
            }
            ScaleView scaleView7 = this.mSvSeatMidLvl;
            if (scaleView7 != null) {
                scaleView7.setScaleCurValue(this.mCustomerData[2] & 255);
            }
            ScaleView scaleView8 = this.mSvSeatDownLvl;
            if (scaleView8 != null) {
                scaleView8.setScaleCurValue(this.mCustomerData[3] & 255);
            }
            ScaleView scaleView9 = this.mSvSeatSideLvl;
            if (scaleView9 != null) {
                scaleView9.setScaleCurValue(this.mCustomerData[4] & 255);
            }
            ScaleView scaleView10 = this.mSvSeatBottomLvl;
            if (scaleView10 != null) {
                scaleView10.setScaleCurValue(this.mCustomerData[5] & 255);
                return;
            }
            return;
        }
        CheckBox checkBox25 = this.mChkSeatAdjust;
        if (checkBox25 != null) {
            checkBox25.setChecked(false);
        }
        CheckBox checkBox26 = this.mChkSeatMassage;
        if (checkBox26 != null) {
            checkBox26.setChecked(true);
        }
        RelativeLayout relativeLayout7 = this.mLytSeatAdjust;
        if (relativeLayout7 != null) {
            relativeLayout7.setVisibility(8);
        }
        RelativeLayout relativeLayout8 = this.mLytSeatMassage;
        if (relativeLayout8 != null) {
            relativeLayout8.setVisibility(0);
        }
        byte[] bArr4 = this.mCustomerData;
        this.mOldCustomerMassage = bArr4[0];
        byte b6 = bArr4[0];
        if (b6 == 5) {
            View view44 = this.mVwCustomerUpMassage;
            if (view44 != null) {
                view44.setVisibility(0);
            }
            View view45 = this.mVwFocusItem0;
            if (view45 != null) {
                view45.setVisibility(0);
            }
        } else if (b6 == 6) {
            View view46 = this.mVwCustomerDownMassage;
            if (view46 != null) {
                view46.setVisibility(0);
            }
            View view47 = this.mVwFocusItem1;
            if (view47 != null) {
                view47.setVisibility(0);
            }
        }
        CheckBox checkBox27 = this.mChkSeatUpMassageClosed;
        if (checkBox27 != null) {
            checkBox27.setChecked(false);
        }
        CheckBox checkBox28 = this.mChkSeatUpMassageLow;
        if (checkBox28 != null) {
            checkBox28.setChecked(false);
        }
        CheckBox checkBox29 = this.mChkSeatUpMassageHight;
        if (checkBox29 != null) {
            checkBox29.setChecked(false);
        }
        byte b7 = this.mCustomerData[6];
        if (b7 == 0) {
            CheckBox checkBox30 = this.mChkSeatUpMassageClosed;
            if (checkBox30 != null) {
                checkBox30.setChecked(true);
            }
        } else if (b7 == 1) {
            CheckBox checkBox31 = this.mChkSeatUpMassageLow;
            if (checkBox31 != null) {
                checkBox31.setChecked(true);
            }
        } else if (b7 == 2 && (checkBox2 = this.mChkSeatUpMassageHight) != null) {
            checkBox2.setChecked(true);
        }
        CheckBox checkBox32 = this.mChkSeatDownMassageClosed;
        if (checkBox32 != null) {
            checkBox32.setChecked(false);
        }
        CheckBox checkBox33 = this.mChkSeatDownMassageLow;
        if (checkBox33 != null) {
            checkBox33.setChecked(false);
        }
        CheckBox checkBox34 = this.mChkSeatDownMassageHight;
        if (checkBox34 != null) {
            checkBox34.setChecked(false);
        }
        byte b8 = this.mCustomerData[7];
        if (b8 == 0) {
            CheckBox checkBox35 = this.mChkSeatDownMassageClosed;
            if (checkBox35 != null) {
                checkBox35.setChecked(true);
                return;
            }
            return;
        }
        if (b8 != 1) {
            if (b8 == 2 && (checkBox = this.mChkSeatDownMassageHight) != null) {
                checkBox.setChecked(true);
                return;
            }
            return;
        }
        CheckBox checkBox36 = this.mChkSeatDownMassageLow;
        if (checkBox36 != null) {
            checkBox36.setChecked(true);
        }
    }

    public void unregisterReceiver() {
        if (getContext() != null) {
            getContext().unregisterReceiver(this.mModule);
        }
    }

    class SeatReceiver extends BroadcastReceiver {
        SeatReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.szchoiceway.eventcenter.EventUtils.CAN_SEAT_DATA_EVT")) {
                FragmentFordXpSeat.this.data = intent.getByteArrayExtra("CAN_SEAT_DATA");
                Log.i(FragmentFordXpSeat.TAG, "onReceive:CAN_SEAT_DATA_EVT " + EventUtils.bytesToHexString(FragmentFordXpSeat.this.data));
                FragmentFordXpSeat.this.mhandler.sendEmptyMessage(0);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) v;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (v.getId()) {
            case R.id.btnSeatDownLeft /* -1609954457 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 2;
                    sendSeatKey(EventUtils.MCU_KEY_XING, (byte) 1);
                } else {
                    this.mCustomerData[0] = 2;
                    sendSeatKey((byte) -69, (byte) 1);
                }
                break;
            case R.id.btnSeatDownRight /* -1609954456 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 2;
                    sendSeatKey(EventUtils.MCU_KEY_XING, (byte) 2);
                } else {
                    this.mCustomerData[0] = 2;
                    sendSeatKey((byte) -69, (byte) 2);
                }
                break;
            case R.id.btnSeatMidLeft /* -1609954455 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 1;
                    sendSeatKey(EventUtils.MCU_KEY_PAUSE, (byte) 1);
                } else {
                    this.mCustomerData[0] = 1;
                    sendSeatKey((byte) -70, (byte) 1);
                }
                break;
            case R.id.btnSeatMidRight /* -1609954454 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 1;
                    sendSeatKey(EventUtils.MCU_KEY_PAUSE, (byte) 2);
                } else {
                    this.mCustomerData[0] = 1;
                    sendSeatKey((byte) -70, (byte) 2);
                }
                break;
            case R.id.btnSeatUpLeft /* -1609954451 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 0;
                    sendSeatKey(EventUtils.CMD_CAR_INFO, (byte) 1);
                } else {
                    this.mCustomerData[0] = 0;
                    sendSeatKey((byte) -71, (byte) 1);
                }
                break;
            case R.id.btnSeatUpRight /* -1609954450 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 0;
                    sendSeatKey(EventUtils.CMD_CAR_INFO, (byte) 2);
                } else {
                    this.mCustomerData[0] = 0;
                    sendSeatKey((byte) -71, (byte) 2);
                }
                break;
            case R.id.chkCustomerSeat /* -1609954244 */:
                this.mCurSeatState = 1;
                if (this.mCurAdjustState == 0) {
                    sendSeatKey((byte) -68, (byte) 3);
                } else {
                    sendSeatKey((byte) -68, (byte) 4);
                }
                refreshDriverSeat();
                break;
            case R.id.chkDriverSeat /* -1609954240 */:
                this.mCurSeatState = 0;
                if (this.mCurAdjustState == 0) {
                    sendSeatKey((byte) -68, (byte) 1);
                } else {
                    sendSeatKey((byte) -68, (byte) 2);
                }
                refreshDriverSeat();
                break;
            case R.id.chkMassageAdjust /* -1609954199 */:
                this.mCurAdjustState = 1;
                this.mDriverData[0] = (byte) this.mOldDriverMassage;
                this.mCustomerData[0] = (byte) this.mOldCustomerMassage;
                if (this.mCurSeatState == 0) {
                    sendSeatKey((byte) -68, (byte) 2);
                } else {
                    sendSeatKey((byte) -68, (byte) 4);
                }
                refreshDriverSeat();
                break;
            case R.id.chkSeatAdjust /* -1609954161 */:
                this.mCurAdjustState = 0;
                this.mDriverData[0] = (byte) this.mOldDriverAdjust;
                this.mCustomerData[0] = (byte) this.mOldCustomerAdjust;
                if (this.mCurSeatState == 0) {
                    sendSeatKey((byte) -68, (byte) 1);
                } else {
                    sendSeatKey((byte) -68, (byte) 3);
                }
                refreshDriverSeat();
                break;
            case R.id.chkSeatDownMassageClosed /* -1609954160 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 6;
                    sendSeatKey((byte) -77, (byte) 0);
                } else {
                    this.mCustomerData[0] = 6;
                    sendSeatKey(EventUtils.MCU_KEY_APPLIST, (byte) 0);
                }
                break;
            case R.id.chkSeatDownMassageHight /* -1609954159 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 6;
                    sendSeatKey((byte) -77, (byte) 2);
                } else {
                    this.mCustomerData[0] = 6;
                    sendSeatKey(EventUtils.MCU_KEY_APPLIST, (byte) 2);
                }
                break;
            case R.id.chkSeatDownMassageLow /* -1609954158 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 6;
                    sendSeatKey((byte) -77, (byte) 1);
                } else {
                    this.mCustomerData[0] = 6;
                    sendSeatKey(EventUtils.MCU_KEY_APPLIST, (byte) 1);
                }
                break;
            case R.id.chkSeatUpMassageClosed /* -1609954156 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 5;
                    sendSeatKey((byte) -78, (byte) 0);
                } else {
                    this.mCustomerData[0] = 5;
                    sendSeatKey(EventUtils.MCU_KEY_JING, (byte) 0);
                }
                break;
            case R.id.chkSeatUpMassageHight /* -1609954155 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 5;
                    sendSeatKey((byte) -78, (byte) 2);
                } else {
                    this.mCustomerData[0] = 5;
                    sendSeatKey(EventUtils.MCU_KEY_JING, (byte) 2);
                }
                break;
            case R.id.chkSeatUpMassageLow /* -1609954154 */:
                if (this.mCurSeatState == 0) {
                    this.mDriverData[0] = 5;
                    sendSeatKey((byte) -78, (byte) 1);
                } else {
                    this.mCustomerData[0] = 5;
                    sendSeatKey(EventUtils.MCU_KEY_JING, (byte) 1);
                }
                break;
        }
    }

    public void sendSeatKey(byte key, byte argument) {
        byte[] bArr = new byte[6];
        bArr[0] = 46;
        bArr[1] = -58;
        bArr[2] = 2;
        bArr[3] = key;
        bArr[4] = argument;
        bArr[5] = (byte) ((((bArr[1] + bArr[2]) + bArr[3]) + bArr[4]) ^ 255);
        sendCanbusData(bArr);
    }

    public void sendCanbusData(byte[] byData) {
        if (byData == null) {
            return;
        }
        Log.i(TAG, "sendCanbusData: " + EventUtils.bytesToHexString(byData));
        byte[] bArr = new byte[byData.length + 2];
        bArr[0] = 13;
        bArr[1] = 8;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr);
        if (getContext() != null) {
            getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        byte[] bArr = new byte[czData.length + 2];
        byte b = 0;
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        sendCanbusData(bArr);
    }
}
