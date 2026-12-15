package com.szchoiceway.canbus.BENZ;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class SeatFragment extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "SeatFragment";
    public static CarSeatStruct mCarSeatStruct = new CarSeatStruct();
    public static CarAirStruct mCarAirStruct = new CarAirStruct();
    private boolean mInitVar = false;
    private View mView = null;
    private SeatReceiver mModule = new SeatReceiver();
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.SeatFragment.4
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4096) {
                SeatFragment.this.GetCarSeatStruct();
                SeatFragment.this.OnRefreshCarSetInofo();
            } else if (i != 4101) {
                if (i != 4102) {
                    return;
                }
                SeatFragment.this.setSysWndInTopState();
            } else {
                if (msg.arg1 == 1) {
                    return;
                }
                int i2 = msg.arg1;
            }
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mSystemTitleHeight = this.mProvider.getRecordInteger("Sys_TitleHeight", this.mSystemTitleHeight);
        this.mInitVar = true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_seat_benz_ml, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        registerReceiver();
        setSysWndInTopState();
    }

    public void setSysWndInTopState() {
        View viewFindViewById = this.mView.findViewById(R.id.lytMainPage);
        if (viewFindViewById != null) {
            int height = getActivity().getWindowManager().getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
            if (!this.mProvider.getRecordBoolean("Sys_Wnd_In_Top", true)) {
                viewFindViewById.setY(height / 2);
                if (this.mUINumber > 0) {
                    WindowManager.LayoutParams attributes = getActivity().getWindow().getAttributes();
                    attributes.windowAnimations = R.style.sec_down;
                    getActivity().getWindow().setAttributes(attributes);
                    return;
                }
                return;
            }
            viewFindViewById.setY(0.0f);
            if (this.mUINumber > 0) {
                WindowManager.LayoutParams attributes2 = getActivity().getWindow().getAttributes();
                attributes2.windowAnimations = R.style.sec_up;
                getActivity().getWindow().setAttributes(attributes2);
            }
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.SeatFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(SeatFragment.TAG, "Thread run");
                    SeatFragment.this.bindViewListern();
                    SeatFragment.this.registerReceiver();
                    SeatFragment.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
        if (this.mInitVar) {
            return;
        }
        setSysWndInTopState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindViewListern() {
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnNext_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnNext_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnNext_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnNext_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnNext_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnNext_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnNext_ZhongkongSet9, R.id.BtnNext_ZhongkongSet10, R.id.BtnPrev_SeatSide, R.id.BtnNext_SeatSide, R.id.BtnPrev_Shoulder, R.id.BtnNext_Shoulder, R.id.BtnPrev_Average, R.id.BtnNext_Average, R.id.BtnPrev_DynamicSeat, R.id.BtnNext_DynamicSeat, R.id.BtnPrev_SeatSidePass, R.id.BtnNext_SeatSidePass, R.id.BtnPrev_ShoulderPass, R.id.BtnNext_ShoulderPass, R.id.BtnPrev_AveragePass, R.id.BtnNext_AveragePass, R.id.BtnPrev_DynamicSeatPass, R.id.BtnNext_DynamicSeatPass};
        for (int i = 0; i < 37; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        SendCmdLstToCanbus(new byte[]{-15, 1, 15});
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.d(TAG, "****onStop***");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        Log.d(TAG, "****onDestroy***");
        unregisterReceiver();
        super.onDestroy();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction("com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class SeatReceiver extends BroadcastReceiver {
        SeatReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                SeatFragment.this.mhandler.sendMessage(SeatFragment.this.mhandler.obtainMessage(4096, null));
            } else if (action.equals("com.choiceway.eventcenter.EventUtils.ZXW_CAN_AIR_DATA_EVT")) {
                SeatFragment.this.mhandler.sendMessage(SeatFragment.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void GetCarSeatStruct() {
        try {
            mCarSeatStruct = BenzGLSCan.GetCarSeatStruct();
            mCarAirStruct = BenzGLSCan.GetCarAirStruct();
        } catch (Exception e) {
            Log.e(TAG, "e = " + e);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int i;
        int i2;
        int i3;
        int i4;
        if (v instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) v;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (v.getId()) {
            case R.id.BtnNext_Average /* -1609957119 */:
                int i5 = mCarSeatStruct.m_iAverageDriver + 1;
                i = i5 <= 6 ? i5 : 6;
                byte[] bArr = {-97, 2, 13, 1};
                bArr[3] = (byte) i;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnNext_AveragePass /* -1609957118 */:
                int i6 = mCarSeatStruct.m_iAveragePassenger + 1;
                i = i6 <= 6 ? i6 : 6;
                byte[] bArr2 = {-97, 2, 17, 1};
                bArr2[3] = (byte) i;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNext_DynamicSeat /* -1609957084 */:
                int i7 = mCarSeatStruct.m_iDynamicSeatDriver + 1;
                i2 = i7 <= 2 ? i7 : 2;
                byte[] bArr3 = {-97, 2, 14, 1};
                bArr3[3] = (byte) i2;
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.BtnNext_DynamicSeatPass /* -1609957083 */:
                int i8 = mCarSeatStruct.m_iDynamicSeatPassenger + 1;
                i2 = i8 <= 2 ? i8 : 2;
                byte[] bArr4 = {-97, 2, 18, 1};
                bArr4[3] = (byte) i2;
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.BtnNext_SeatSide /* -1609956979 */:
                int i9 = mCarSeatStruct.m_iSeatSideDriver + 1;
                i3 = i9 <= 10 ? i9 : 10;
                byte[] bArr5 = {-97, 2, 11, 1};
                bArr5[3] = (byte) i3;
                SendCmdLstToCanbus(bArr5);
                break;
            case R.id.BtnNext_SeatSidePass /* -1609956978 */:
                int i10 = mCarSeatStruct.m_iSeatSidePassenger + 1;
                i3 = i10 <= 10 ? i10 : 10;
                byte[] bArr6 = {-97, 2, 15, 1};
                bArr6[3] = (byte) i3;
                SendCmdLstToCanbus(bArr6);
                break;
            case R.id.BtnNext_Shoulder /* -1609956975 */:
                int i11 = mCarSeatStruct.m_iShoulderDriver + 1;
                i3 = i11 <= 10 ? i11 : 10;
                byte[] bArr7 = {-97, 2, 12, 1};
                bArr7[3] = (byte) i3;
                SendCmdLstToCanbus(bArr7);
                break;
            case R.id.BtnNext_ShoulderPass /* -1609956974 */:
                int i12 = mCarSeatStruct.m_iShoulderPassenger + 1;
                i3 = i12 <= 10 ? i12 : 10;
                byte[] bArr8 = {-97, 2, 16, 1};
                bArr8[3] = (byte) i3;
                SendCmdLstToCanbus(bArr8);
                break;
            case R.id.BtnNext_ZhongkongSet0 /* -1609956932 */:
                int i13 = mCarSeatStruct.m_iMassageDriver + 1;
                if (i13 > 4) {
                    i13 = 4;
                }
                byte[] bArr9 = {-97, 2, 1, 1};
                bArr9[3] = (byte) i13;
                SendCmdLstToCanbus(bArr9);
                break;
            case R.id.BtnNext_ZhongkongSet1 /* -1609956930 */:
                int i14 = mCarSeatStruct.m_iBottomDriver + 1;
                i3 = i14 <= 10 ? i14 : 10;
                byte[] bArr10 = {-97, 2, 2, 1};
                bArr10[3] = (byte) i3;
                SendCmdLstToCanbus(bArr10);
                break;
            case R.id.BtnNext_ZhongkongSet10 /* -1609956929 */:
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), 3);
                builder.setMessage(getString(R.string.lbl_reset_seat_settings) + "?");
                builder.setPositiveButton(R.string.lb_yes, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.canbus.BENZ.SeatFragment.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        SeatFragment.this.SendCmdLstToCanbus(new byte[]{-97, 2, 0, 1});
                    }
                });
                builder.setNegativeButton(R.string.lb_no, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.canbus.BENZ.SeatFragment.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        SeatFragment.this.SendCmdLstToCanbus(new byte[]{-97, 2, 0, 0});
                    }
                });
                setSysWndInTopState(builder.show(), 100);
                break;
            case R.id.BtnNext_ZhongkongSet2 /* -1609956918 */:
                int i15 = mCarSeatStruct.m_iBottomDriver + 1;
                i3 = i15 <= 10 ? i15 : 10;
                byte[] bArr11 = {-97, 2, 3, 1};
                bArr11[3] = (byte) i3;
                SendCmdLstToCanbus(bArr11);
                break;
            case R.id.BtnNext_ZhongkongSet3 /* -1609956906 */:
                int i16 = mCarSeatStruct.m_iBackrestDriver + 1;
                i3 = i16 <= 10 ? i16 : 10;
                byte[] bArr12 = {-97, 2, 4, 1};
                bArr12[3] = (byte) i3;
                SendCmdLstToCanbus(bArr12);
                break;
            case R.id.BtnNext_ZhongkongSet4 /* -1609956894 */:
                int i17 = mCarSeatStruct.m_iSeatCushionDriver + 1;
                i3 = i17 <= 10 ? i17 : 10;
                byte[] bArr13 = {-97, 2, 5, 1};
                bArr13[3] = (byte) i3;
                SendCmdLstToCanbus(bArr13);
                break;
            case R.id.BtnNext_ZhongkongSet5 /* -1609956883 */:
                int i18 = mCarSeatStruct.m_iMassagePassenger + 1;
                if (i18 > 4) {
                    i18 = 4;
                }
                byte[] bArr14 = {-97, 2, 6, 1};
                bArr14[3] = (byte) i18;
                SendCmdLstToCanbus(bArr14);
                break;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                int i19 = mCarSeatStruct.m_iBottomPassenger + 1;
                i3 = i19 <= 10 ? i19 : 10;
                byte[] bArr15 = {-97, 2, 7, 1};
                bArr15[3] = (byte) i3;
                SendCmdLstToCanbus(bArr15);
                break;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                int i20 = mCarSeatStruct.m_iMiddlePassenger + 1;
                i3 = i20 <= 10 ? i20 : 10;
                byte[] bArr16 = {-97, 2, 8, 1};
                bArr16[3] = (byte) i3;
                SendCmdLstToCanbus(bArr16);
                break;
            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                int i21 = mCarSeatStruct.m_iBackrestPassenger + 1;
                i3 = i21 <= 10 ? i21 : 10;
                byte[] bArr17 = {-97, 2, 9, 1};
                bArr17[3] = (byte) i3;
                SendCmdLstToCanbus(bArr17);
                break;
            case R.id.BtnNext_ZhongkongSet9 /* -1609956850 */:
                int i22 = mCarSeatStruct.m_iSeatCushionPassenger + 1;
                i3 = i22 <= 10 ? i22 : 10;
                byte[] bArr18 = {-97, 2, 10, 1};
                bArr18[3] = (byte) i3;
                SendCmdLstToCanbus(bArr18);
                break;
            case R.id.BtnPrev_Average /* -1609956648 */:
                int i23 = mCarSeatStruct.m_iAverageDriver - 1;
                i4 = i23 >= 0 ? i23 : 0;
                byte[] bArr19 = {-97, 2, 13, 1};
                bArr19[3] = (byte) i4;
                SendCmdLstToCanbus(bArr19);
                break;
            case R.id.BtnPrev_AveragePass /* -1609956647 */:
                int i24 = mCarSeatStruct.m_iAveragePassenger - 1;
                i4 = i24 >= 0 ? i24 : 0;
                byte[] bArr20 = {-97, 2, 17, 1};
                bArr20[3] = (byte) i4;
                SendCmdLstToCanbus(bArr20);
                break;
            case R.id.BtnPrev_DynamicSeat /* -1609956614 */:
                int i25 = mCarSeatStruct.m_iDynamicSeatDriver - 1;
                i4 = i25 >= 0 ? i25 : 0;
                byte[] bArr21 = {-97, 2, 14, 1};
                bArr21[3] = (byte) i4;
                SendCmdLstToCanbus(bArr21);
                break;
            case R.id.BtnPrev_DynamicSeatPass /* -1609956613 */:
                int i26 = mCarSeatStruct.m_iDynamicSeatPassenger - 1;
                i4 = i26 >= 0 ? i26 : 0;
                byte[] bArr22 = {-97, 2, 17, 1};
                bArr22[3] = (byte) i4;
                SendCmdLstToCanbus(bArr22);
                break;
            case R.id.BtnPrev_SeatSide /* -1609956513 */:
                int i27 = mCarSeatStruct.m_iSeatSideDriver - 1;
                i4 = i27 >= 0 ? i27 : 0;
                byte[] bArr23 = {-97, 2, 11, 1};
                bArr23[3] = (byte) i4;
                SendCmdLstToCanbus(bArr23);
                break;
            case R.id.BtnPrev_SeatSidePass /* -1609956512 */:
                int i28 = mCarSeatStruct.m_iSeatSidePassenger - 1;
                i4 = i28 >= 0 ? i28 : 0;
                byte[] bArr24 = {-97, 2, 15, 1};
                bArr24[3] = (byte) i4;
                SendCmdLstToCanbus(bArr24);
                break;
            case R.id.BtnPrev_Shoulder /* -1609956509 */:
                int i29 = mCarSeatStruct.m_iShoulderDriver - 1;
                i4 = i29 >= 0 ? i29 : 0;
                byte[] bArr25 = {-97, 2, 12, 1};
                bArr25[3] = (byte) i4;
                SendCmdLstToCanbus(bArr25);
                break;
            case R.id.BtnPrev_ShoulderPass /* -1609956508 */:
                int i30 = mCarSeatStruct.m_iShoulderPassenger - 1;
                i4 = i30 >= 0 ? i30 : 0;
                byte[] bArr26 = {-97, 2, 16, 1};
                bArr26[3] = (byte) i4;
                SendCmdLstToCanbus(bArr26);
                break;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                int i31 = mCarSeatStruct.m_iMassageDriver - 1;
                i4 = i31 >= 0 ? i31 : 0;
                byte[] bArr27 = {-97, 2, 1, 1};
                bArr27[3] = (byte) i4;
                SendCmdLstToCanbus(bArr27);
                break;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                int i32 = mCarSeatStruct.m_iBottomDriver - 1;
                i4 = i32 >= 0 ? i32 : 0;
                byte[] bArr28 = {-97, 2, 2, 1};
                bArr28[3] = (byte) i4;
                SendCmdLstToCanbus(bArr28);
                break;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                int i33 = mCarSeatStruct.m_iBottomDriver - 1;
                i4 = i33 >= 0 ? i33 : 0;
                byte[] bArr29 = {-97, 2, 3, 1};
                bArr29[3] = (byte) i4;
                SendCmdLstToCanbus(bArr29);
                break;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                int i34 = mCarSeatStruct.m_iBackrestDriver - 1;
                i4 = i34 >= 0 ? i34 : 0;
                byte[] bArr30 = {-97, 2, 4, 1};
                bArr30[3] = (byte) i4;
                SendCmdLstToCanbus(bArr30);
                break;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                int i35 = mCarSeatStruct.m_iSeatCushionDriver - 1;
                i4 = i35 >= 0 ? i35 : 0;
                byte[] bArr31 = {-97, 2, 5, 1};
                bArr31[3] = (byte) i4;
                SendCmdLstToCanbus(bArr31);
                break;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                int i36 = mCarSeatStruct.m_iMassagePassenger - 1;
                i4 = i36 >= 0 ? i36 : 0;
                byte[] bArr32 = {-97, 2, 6, 1};
                bArr32[3] = (byte) i4;
                SendCmdLstToCanbus(bArr32);
                break;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                int i37 = mCarSeatStruct.m_iBottomPassenger - 1;
                i4 = i37 >= 0 ? i37 : 0;
                byte[] bArr33 = {-97, 2, 7, 1};
                bArr33[3] = (byte) i4;
                SendCmdLstToCanbus(bArr33);
                break;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                int i38 = mCarSeatStruct.m_iMiddlePassenger - 1;
                i4 = i38 >= 0 ? i38 : 0;
                byte[] bArr34 = {-97, 2, 8, 1};
                bArr34[3] = (byte) i4;
                SendCmdLstToCanbus(bArr34);
                break;
            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                int i39 = mCarSeatStruct.m_iBackrestPassenger - 1;
                i4 = i39 >= 0 ? i39 : 0;
                byte[] bArr35 = {-97, 2, 9, 1};
                bArr35[3] = (byte) i4;
                SendCmdLstToCanbus(bArr35);
                break;
            case R.id.BtnPrev_ZhongkongSet9 /* -1609956385 */:
                int i40 = mCarSeatStruct.m_iSeatCushionPassenger - 1;
                i4 = i40 >= 0 ? i40 : 0;
                byte[] bArr36 = {-97, 2, 10, 1};
                bArr36[3] = (byte) i4;
                SendCmdLstToCanbus(bArr36);
                break;
        }
    }

    public void setSysWndInTopState(Dialog v, int... extraParams) {
        int height = getActivity().getWindowManager().getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        Log.d(TAG, "****height**** = " + height);
        Window window = v.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setGravity(49);
        if (!this.mProvider.getRecordBoolean("Sys_Wnd_In_Top", true)) {
            if (extraParams.length > 0) {
                attributes.y = extraParams[0] + (height / 2);
            } else {
                attributes.y = height / 2;
            }
        } else if (extraParams.length > 0) {
            attributes.y = extraParams[0];
        }
        window.setAttributes(attributes);
    }

    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        if (mCarSeatStruct.m_iMassageDriver == 1) {
            string = getString(R.string.lbl_slow_weak);
        } else if (mCarSeatStruct.m_iMassageDriver == 2) {
            string = getString(R.string.lbl_slow_strong);
        } else if (mCarSeatStruct.m_iMassageDriver == 3) {
            string = getString(R.string.lbl_fast_weak);
        } else if (mCarSeatStruct.m_iMassageDriver == 4) {
            string = getString(R.string.lbl_fast_strong);
        } else {
            string = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet0, string);
        WgtSetText(R.id.ZhongkongSet1, mCarSeatStruct.m_iBottomDriver + "");
        WgtSetText(R.id.ZhongkongSet2, mCarSeatStruct.m_iMiddleDriver + "");
        WgtSetText(R.id.ZhongkongSet3, mCarSeatStruct.m_iBackrestDriver + "");
        WgtSetText(R.id.ZhongkongSet4, mCarSeatStruct.m_iSeatCushionDriver + "");
        if (mCarSeatStruct.m_iMassagePassenger == 1) {
            string2 = getString(R.string.lbl_slow_weak);
        } else if (mCarSeatStruct.m_iMassagePassenger == 2) {
            string2 = getString(R.string.lbl_slow_strong);
        } else if (mCarSeatStruct.m_iMassagePassenger == 3) {
            string2 = getString(R.string.lbl_fast_weak);
        } else if (mCarSeatStruct.m_iMassagePassenger == 4) {
            string2 = getString(R.string.lbl_fast_strong);
        } else {
            string2 = getString(R.string.lb_off);
        }
        WgtSetText(R.id.ZhongkongSet5, string2);
        WgtSetText(R.id.ZhongkongSet6, mCarSeatStruct.m_iBottomPassenger + "");
        WgtSetText(R.id.ZhongkongSet7, mCarSeatStruct.m_iMiddlePassenger + "");
        WgtSetText(R.id.ZhongkongSet8, mCarSeatStruct.m_iBackrestPassenger + "");
        WgtSetText(R.id.ZhongkongSet9, mCarSeatStruct.m_iSeatCushionPassenger + "");
        WgtSetText(R.id.TvSeatSide, mCarSeatStruct.m_iSeatSideDriver + "");
        WgtSetText(R.id.TvShoulder, mCarSeatStruct.m_iShoulderDriver + "");
        WgtSetText(R.id.TvAverage, (mCarSeatStruct.m_iAverageDriver - 3) + "");
        WgtSetText(R.id.TvDynamicSeat, mCarSeatStruct.m_iDynamicSeatDriver + "");
        WgtSetText(R.id.TvSeatSidePass, mCarSeatStruct.m_iSeatSidePassenger + "");
        WgtSetText(R.id.TvShoulderPass, mCarSeatStruct.m_iShoulderPassenger + "");
        WgtSetText(R.id.TvAveragePass, (mCarSeatStruct.m_iAveragePassenger - 3) + "");
        WgtSetText(R.id.TvDynamicSeatPass, mCarSeatStruct.m_iDynamicSeatPassenger + "");
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView = (TextView) getView().findViewById(iResID);
        if (textView != null) {
            textView.setText(TextStr);
        }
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
            if (this.mApp != null && this.mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    this.mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    this.mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
