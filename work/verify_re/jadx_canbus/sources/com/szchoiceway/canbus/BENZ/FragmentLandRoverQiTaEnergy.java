package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.DayNightImageButton;
import com.szchoiceway.view.EnergyView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverQiTaEnergy extends FragmentCanBase implements View.OnClickListener {
    private static final int MAX_FUEL_VAL = 12;
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView;
    private CarSetModule mModule = new CarSetModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverQiTaEnergy.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLandRoverQiTaEnergy.this.GetstBasicInfo();
            FragmentLandRoverQiTaEnergy.this.OnRefreshCarSetInofo();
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
        sendQToCan((byte) 82);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_landrover_energy_td, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (this.mView == null) {
            return;
        }
        view.findViewById(R.id.ibAC).setVisibility(8);
        view.findViewById(R.id.ibFrontforland).setVisibility(0);
        view.findViewById(R.id.ibAfterWindow).setVisibility(0);
        view.findViewById(R.id.ibWheelInfo).setVisibility(0);
        view.findViewById(R.id.ibLeftFrontChair).setVisibility(8);
        view.findViewById(R.id.ibLeftRearChair).setVisibility(8);
        view.findViewById(R.id.ibRightFrontChair).setVisibility(0);
        view.findViewById(R.id.ibRightRearChair).setVisibility(0);
        view.findViewById(R.id.ibFenshan).setVisibility(8);
        view.findViewById(R.id.ibFrontWindow).setVisibility(8);
        reSetViewLayoutParma();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(CanUtils.CAN_CAR_ECO_FUEL_INFO_EVT);
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class CarSetModule extends BroadcastReceiver {
        CarSetModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(CanUtils.CAN_CAR_ECO_FUEL_INFO_EVT)) {
                Log.i(FragmentCanBase.TAG, "onReceive: CAN_CAR_ECO_FUEL_INFO_EVT");
                FragmentLandRoverQiTaEnergy.this.mhandler.sendMessage(FragmentLandRoverQiTaEnergy.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void sendQToCan(byte byCmd) {
        byte[] bArr = {-112, 1, 48};
        bArr[2] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = TDLandRoverCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        DayNightImageButton dayNightImageButton = (DayNightImageButton) this.mView.findViewById(R.id.ibWheelInfo);
        if (dayNightImageButton != null) {
            dayNightImageButton.onBtnSelect(m_stBasicInfo.mSteeringWheelHeating);
        }
        DayNightImageButton dayNightImageButton2 = (DayNightImageButton) this.mView.findViewById(R.id.ibAfterWindow);
        if (dayNightImageButton2 != null) {
            dayNightImageButton2.onBtnSelect(m_stBasicInfo.mAfterRearWindowHeating);
        }
        DayNightImageButton dayNightImageButton3 = (DayNightImageButton) this.mView.findViewById(R.id.ibFrontforland);
        if (dayNightImageButton3 != null) {
            dayNightImageButton3.onBtnSelect(m_stBasicInfo.mFrontFogLamp);
        }
        DayNightImageButton dayNightImageButton4 = (DayNightImageButton) this.mView.findViewById(R.id.ibRightRearChair);
        if (dayNightImageButton4 != null) {
            dayNightImageButton4.onBtnSelect(m_stBasicInfo.mACON);
        }
        DayNightImageButton dayNightImageButton5 = (DayNightImageButton) this.mView.findViewById(R.id.ibRightFrontChair);
        if (dayNightImageButton5 != null) {
            dayNightImageButton5.onBtnSelect(m_stBasicInfo.mFrontRearWindowHeating);
        }
        int[] iArr = new int[5];
        if (m_stBasicInfo.mFrontRearWindowHeating) {
            iArr[0] = 12;
        }
        if (m_stBasicInfo.mACON) {
            iArr[1] = 12;
        }
        if (m_stBasicInfo.mAfterRearWindowHeating) {
            iArr[3] = 12;
        }
        if (m_stBasicInfo.mSteeringWheelHeating) {
            iArr[4] = 12;
        }
        if (m_stBasicInfo.mFrontFogLamp) {
            iArr[2] = 12;
        }
        EnergyView energyView = (EnergyView) this.mView.findViewById(R.id.energyView);
        if (energyView != null) {
            energyView.setValue(iArr);
        }
    }

    private void reSetViewLayoutParma() {
        if (this.mView == null) {
            return;
        }
        int[] layoutValue = getLayoutValue(0);
        if (layoutValue[0] != 0 && layoutValue[1] != 0) {
            setParma(R.id.ibAfterWindow, layoutValue[0], layoutValue[1], true);
            setParma(R.id.ibRightRearChair, layoutValue[0], layoutValue[1], false);
        }
        int[] layoutValue2 = getLayoutValue(1);
        if (layoutValue2[0] == 0 || layoutValue2[1] == 0) {
            return;
        }
        Log.i(TAG, "reSetViewLayoutParma: " + layoutValue2[1]);
        setParma(R.id.ibWheelInfo, layoutValue2[0], layoutValue2[1], true);
        setParma(R.id.ibRightFrontChair, layoutValue2[0], layoutValue2[1], false);
    }

    private int[] getLayoutValue(int type) {
        int[] iArr = new int[2];
        try {
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            if (point.x == 1920 && point.y == 1080) {
                if (type == 0) {
                    int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.chwy_ui4_topmargin_1080p_1);
                    int dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R.dimen.chwy_ui4_startmargin_1080p_1);
                    iArr[0] = dimensionPixelOffset;
                    iArr[1] = dimensionPixelOffset2;
                } else if (type == 1) {
                    int dimensionPixelOffset3 = getContext().getResources().getDimensionPixelOffset(R.dimen.chwy_ui4_topmargin_1080p_2);
                    int dimensionPixelOffset4 = getContext().getResources().getDimensionPixelOffset(R.dimen.chwy_ui4_startmargin_1080p_2);
                    iArr[0] = dimensionPixelOffset3;
                    iArr[1] = dimensionPixelOffset4;
                }
            }
        } catch (Exception unused) {
        }
        return iArr;
    }

    private void setParma(int vId, int topMargin, int sideMargin, boolean isMarginStart) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(vId)) == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams();
        layoutParams.topMargin = topMargin;
        if (isMarginStart) {
            layoutParams.setMarginStart(sideMargin);
        } else {
            layoutParams.setMarginEnd(sideMargin);
        }
        viewFindViewById.setLayoutParams(layoutParams);
    }
}
