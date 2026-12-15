package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.UserHandle;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.DayNightImageButton;
import com.szchoiceway.view.EnergyView;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverEnergy extends FragmentCanBase implements View.OnClickListener {
    private static final int MAX_FUEL_VAL = 12;
    public static final String TAG = "FragmentLandRoverEnergy";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private CarSetModule mModule = new CarSetModule();
    boolean hasRegist = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverEnergy.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLandRoverEnergy.this.GetstBasicInfo();
            FragmentLandRoverEnergy.this.OnRefreshCarSetInofo();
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
        Log.i(TAG, "onCreateView");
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
        View viewFindViewById = view.findViewById(R.id.ibAC);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        View viewFindViewById2 = view.findViewById(R.id.ibFrontforland);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        View viewFindViewById3 = view.findViewById(R.id.ibAfterWindow);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(8);
        }
        View viewFindViewById4 = view.findViewById(R.id.ibWheelInfo);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(8);
        }
        View viewFindViewById5 = view.findViewById(R.id.ibLeftFrontChair);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(0);
        }
        View viewFindViewById6 = view.findViewById(R.id.ibLeftRearChair);
        if (viewFindViewById6 != null) {
            viewFindViewById6.setVisibility(0);
        }
        View viewFindViewById7 = view.findViewById(R.id.ibRightFrontChair);
        if (viewFindViewById7 != null) {
            viewFindViewById7.setVisibility(8);
        }
        View viewFindViewById8 = view.findViewById(R.id.ibRightRearChair);
        if (viewFindViewById8 != null) {
            viewFindViewById8.setVisibility(8);
        }
        View viewFindViewById9 = view.findViewById(R.id.ibFenshan);
        if (viewFindViewById9 != null) {
            viewFindViewById9.setVisibility(0);
        }
        View viewFindViewById10 = view.findViewById(R.id.ibFrontWindow);
        if (viewFindViewById10 != null) {
            viewFindViewById10.setVisibility(0);
        }
        reSetViewLayoutParma();
        getContext().sendBroadcastAsUser(new Intent("requestData"), UserHandle.ALL);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    void registerReceiver() {
        if (this.hasRegist) {
            return;
        }
        this.hasRegist = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(CanUtils.CAN_CAR_ECO_FUEL_INFO_EVT);
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        if (this.hasRegist) {
            getContext().unregisterReceiver(this.mModule);
            this.hasRegist = false;
        }
    }

    class CarSetModule extends BroadcastReceiver {
        CarSetModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(CanUtils.CAN_CAR_ECO_FUEL_INFO_EVT)) {
                Log.i(FragmentLandRoverEnergy.TAG, "onReceive: CAN_CAR_ECO_FUEL_INFO_EVT");
                FragmentLandRoverEnergy.this.mhandler.sendMessage(FragmentLandRoverEnergy.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = TDLandRoverCan.GetstBasicInfo();
    }

    public void OnRefreshCarSetInofo() {
        Log.i(TAG, "OnRefreshCarSetInofo()");
        if (this.mView == null || getActivity() == null) {
            return;
        }
        DayNightImageButton dayNightImageButton = (DayNightImageButton) this.mView.findViewById(R.id.ibFenshan);
        if (dayNightImageButton != null) {
            dayNightImageButton.onBtnSelect(m_stBasicInfo.mLeftFrontChairFuel);
        }
        DayNightImageButton dayNightImageButton2 = (DayNightImageButton) this.mView.findViewById(R.id.ibFrontWindow);
        if (dayNightImageButton2 != null) {
            dayNightImageButton2.onBtnSelect(m_stBasicInfo.mRightRearChairFuel);
        }
        DayNightImageButton dayNightImageButton3 = (DayNightImageButton) this.mView.findViewById(R.id.ibAC);
        if (dayNightImageButton3 != null) {
            dayNightImageButton3.onBtnSelect(m_stBasicInfo.mRightFrontChairFuel);
        }
        DayNightImageButton dayNightImageButton4 = (DayNightImageButton) this.mView.findViewById(R.id.ibLeftRearChair);
        if (dayNightImageButton4 != null) {
            dayNightImageButton4.onBtnSelect(m_stBasicInfo.mLeftRearChairFuel);
        }
        DayNightImageButton dayNightImageButton5 = (DayNightImageButton) this.mView.findViewById(R.id.ibLeftFrontChair);
        if (dayNightImageButton5 != null) {
            dayNightImageButton5.onBtnSelect(m_stBasicInfo.mFan);
        }
        int[] iArr = new int[5];
        if (m_stBasicInfo.mLeftRearChairFuel) {
            iArr[0] = 12;
        }
        if (m_stBasicInfo.mFan) {
            iArr[2] = 12;
        }
        if (m_stBasicInfo.mLeftFrontChairFuel) {
            iArr[1] = 12;
        }
        if (m_stBasicInfo.mRightFrontChairFuel) {
            iArr[3] = 12;
        }
        if (m_stBasicInfo.mRightRearChairFuel) {
            iArr[4] = 12;
        }
        EnergyView energyView = (EnergyView) this.mView.findViewById(R.id.energyView);
        if (energyView != null) {
            energyView.setValue(iArr);
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void sendQToCan(byte byCmd) {
        byte[] bArr = {-112, 1, 48};
        bArr[2] = byCmd;
        SendCmdLstToCanbus(bArr);
    }

    private void reSetViewLayoutParma() {
        if (this.mView == null) {
            return;
        }
        int[] layoutValue = getLayoutValue(0);
        if (layoutValue[0] != 0 && layoutValue[1] != 0) {
            setParma(R.id.ibAC, layoutValue[0], layoutValue[1], true);
            setParma(R.id.ibFenshan, layoutValue[0], layoutValue[1], false);
        }
        int[] layoutValue2 = getLayoutValue(1);
        if (layoutValue2[0] == 0 || layoutValue2[1] == 0) {
            return;
        }
        Log.i(TAG, "reSetViewLayoutParma: " + layoutValue2[1]);
        setParma(R.id.ibFrontWindow, layoutValue2[0], layoutValue2[1], true);
        setParma(R.id.ibLeftRearChair, layoutValue2[0], layoutValue2[1], false);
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
