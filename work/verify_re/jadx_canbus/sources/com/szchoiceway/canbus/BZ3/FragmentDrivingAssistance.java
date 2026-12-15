package com.szchoiceway.canbus.BZ3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.szchoiceway.canbus.Chevrolet.XCCorvetteCan;
import com.szchoiceway.canbus.Chevrolet.stBasicInfo;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentDrivingAssistance extends FragmentCanBase implements View.OnTouchListener, SeekBar.OnSeekBarChangeListener {
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private RelativeLayout.LayoutParams layoutParams;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private SeekBar proSpeed = null;
    private TextView tvSpeed = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BZ3.FragmentDrivingAssistance.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentDrivingAssistance.this.OnRefreshCarSetInofo();
        }
    };
    byte datatype = -22;
    byte data0 = 0;
    int data1 = 0;
    boolean send = false;
    boolean press = false;
    boolean bLTA = false;
    boolean bRSA = false;
    boolean bAutoParking = false;
    int iSpeedReminder = 0;
    int iLaneDepartureAssist = 1;
    int iLaneDepartureAssistMode = 0;
    boolean bVSCVehicleStabilityControl = false;
    boolean bTRCTractionControl = false;
    boolean bVehicleApproachWarnSystem = false;
    int iLaneDepartureSensitivity = 0;
    int progress = 1;

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        sendQToCan((byte) 50);
        sendQToCan((byte) 49);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_driving_assistance, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        SeekBar seekBar = (SeekBar) view.findViewById(R.id.proSpeed);
        this.proSpeed = seekBar;
        seekBar.setOnSeekBarChangeListener(this);
        TextView textView = (TextView) view.findViewById(R.id.tvSpeed);
        this.tvSpeed = textView;
        this.layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
        int[] iArr = {R.id.RdBtnLTA, R.id.RdBtnRSA, R.id.RdBtnAutoParking, R.id.RdBtnSpeedReminder, R.id.tvLDAOff, R.id.tvLDAPrevention, R.id.tvLDAKeeping, R.id.tvLDAFunctionality, R.id.tvSensitivity, R.id.tvNormal, R.id.tvAudibleAlarm, R.id.tvWheelVibration, R.id.tvAudibleVibration, R.id.RdBtnVehicleStabilityControl, R.id.RdBtnTractionControl, R.id.RdBtnVAW};
        for (int i = 0; i < 16; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = view.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnTouchListener(this);
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                this.press = false;
                switch (v.getId()) {
                    case R.id.RdBtnAutoParking /* -1609955987 */:
                        this.send = true;
                        this.data0 = (byte) 53;
                        this.data1 = 0;
                        this.datatype = (byte) -19;
                        break;
                    case R.id.RdBtnLTA /* -1609955975 */:
                        this.send = true;
                        this.data0 = (byte) 63;
                        this.data1 = 0;
                        this.datatype = (byte) -19;
                        break;
                    case R.id.RdBtnRSA /* -1609955966 */:
                        this.send = true;
                        this.data0 = (byte) 64;
                        this.data1 = 0;
                        this.datatype = (byte) -19;
                        break;
                    case R.id.RdBtnVAW /* -1609955953 */:
                        this.send = true;
                        this.data0 = (byte) 75;
                        this.data1 = 0;
                        this.datatype = (byte) -19;
                        break;
                    case R.id.RdBtnVehicleStabilityControl /* -1609955952 */:
                        this.send = true;
                        this.data0 = (byte) 62;
                        this.data1 = 0;
                        this.datatype = (byte) -19;
                        break;
                    case R.id.tvAudibleAlarm /* -1609952652 */:
                        this.send = true;
                        this.data0 = (byte) 67;
                        this.data1 = 0;
                        this.datatype = (byte) -19;
                        break;
                    case R.id.tvAudibleVibration /* -1609952651 */:
                        this.send = true;
                        this.data0 = (byte) 69;
                        this.data1 = 0;
                        this.datatype = (byte) -19;
                        break;
                    case R.id.tvNormal /* -1609952393 */:
                        this.send = true;
                        this.data0 = (byte) 23;
                        this.data1 = 0;
                        this.datatype = (byte) -19;
                        break;
                    case R.id.tvSensitivity /* -1609952312 */:
                        this.send = true;
                        this.data0 = (byte) 25;
                        this.data1 = 0;
                        this.datatype = (byte) -19;
                        break;
                    case R.id.tvWheelVibration /* -1609952239 */:
                        this.send = true;
                        this.data0 = (byte) 68;
                        this.data1 = 0;
                        this.datatype = (byte) -19;
                        break;
                }
                WgtSetPress(R.id.tvLDAOff, this.press);
                WgtSetPress(R.id.tvLDAPrevention, this.press);
                WgtSetPress(R.id.tvLDAKeeping, this.press);
                WgtSetPress(R.id.tvLDAFunctionality, this.press);
                if (this.send) {
                    SendCmdLstToCanbus(new byte[]{this.datatype, 2, this.data0, (byte) this.data1});
                }
            }
            return false;
        }
        this.send = true;
        this.press = true;
        switch (v.getId()) {
            case R.id.RdBtnAutoParking /* -1609955987 */:
                this.data0 = (byte) 53;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.RdBtnLTA /* -1609955975 */:
                this.data0 = (byte) 63;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.RdBtnRSA /* -1609955966 */:
                this.data0 = (byte) 64;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.RdBtnSpeedReminder /* -1609955958 */:
                this.send = false;
                this.data0 = (byte) 65;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.RdBtnTractionControl /* -1609955956 */:
                this.data0 = (byte) 8;
                this.send = false;
                if (m_stBasicInfo.bTRCTractionControl) {
                    this.data1 = 0;
                } else {
                    this.data1 = 1;
                }
                this.datatype = (byte) -21;
                break;
            case R.id.RdBtnVAW /* -1609955953 */:
                this.data0 = (byte) 75;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.RdBtnVehicleStabilityControl /* -1609955952 */:
                this.data0 = (byte) 62;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.tvAudibleAlarm /* -1609952652 */:
                this.data0 = (byte) 67;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.tvAudibleVibration /* -1609952651 */:
                this.data0 = (byte) 69;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.tvLDAFunctionality /* -1609952461 */:
                this.send = false;
                this.data0 = (byte) 66;
                this.data1 = 3;
                this.datatype = (byte) -19;
                break;
            case R.id.tvLDAKeeping /* -1609952460 */:
                this.send = false;
                this.data0 = (byte) 66;
                this.data1 = 2;
                this.datatype = (byte) -19;
                break;
            case R.id.tvLDAOff /* -1609952458 */:
                this.send = false;
                this.data0 = (byte) 66;
                this.data1 = 0;
                this.datatype = (byte) -19;
                break;
            case R.id.tvLDAPrevention /* -1609952457 */:
                this.send = false;
                this.data0 = (byte) 66;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.tvNormal /* -1609952393 */:
                this.data0 = (byte) 23;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.tvSensitivity /* -1609952312 */:
                this.data0 = (byte) 25;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
            case R.id.tvWheelVibration /* -1609952239 */:
                this.data0 = (byte) 68;
                this.data1 = 1;
                this.datatype = (byte) -19;
                break;
        }
        SendCmdLstToCanbus(new byte[]{this.datatype, 2, this.data0, (byte) this.data1});
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = XCCorvetteCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (getActivity() == null) {
            return;
        }
        boolean z5 = true;
        if (m_stBasicInfo.bLTA) {
            WgtVisibility(R.id.imgLAT, 0);
            z = true;
        } else {
            WgtVisibility(R.id.imgLAT, 8);
            z = false;
        }
        WgtSetCheck(R.id.RdBtnLTA, z);
        WgtSetCheck(R.id.RdBtnRSA, m_stBasicInfo.bRSA);
        WgtSetCheck(R.id.RdBtnAutoParking, m_stBasicInfo.bAutoParking);
        if (m_stBasicInfo.iSpeedReminder == 0) {
            WgtVisibility(R.id.tvSpeed, 8);
            WgtVisibility(R.id.proSpeed, 8);
            z2 = false;
        } else {
            WgtVisibility(R.id.tvSpeed, 0);
            WgtVisibility(R.id.proSpeed, 0);
            SeekBar seekBar = this.proSpeed;
            if (seekBar != null) {
                seekBar.setProgress(m_stBasicInfo.iSpeedReminder);
            }
            TextView textView = this.tvSpeed;
            if (textView != null) {
                textView.setText(((m_stBasicInfo.iSpeedReminder * 10) + 50) + "km/h");
                this.layoutParams.leftMargin = m_stBasicInfo.iSpeedReminder * 45;
                this.tvSpeed.setLayoutParams(this.layoutParams);
            }
            z2 = true;
        }
        WgtSetCheck(R.id.RdBtnSpeedReminder, z2);
        WgtVisibility(R.id.imgLDADeviate, 8);
        WgtVisibility(R.id.imgLDANormal, 8);
        WgtVisibility(R.id.imgLDAStraight, 8);
        WgtSetSelect(R.id.tvLDAOff, false);
        WgtSetSelect(R.id.tvLDAPrevention, false);
        WgtSetSelect(R.id.tvLDAKeeping, false);
        WgtSetSelect(R.id.tvLDAFunctionality, false);
        if (m_stBasicInfo.iLaneDepartureAssist == 0) {
            WgtSetSelect(R.id.tvLDAOff, true);
        } else if (m_stBasicInfo.iLaneDepartureAssist == 1) {
            WgtSetSelect(R.id.tvLDAPrevention, true);
            WgtVisibility(R.id.imgLDADeviate, 0);
        } else if (m_stBasicInfo.iLaneDepartureAssist == 2) {
            WgtSetSelect(R.id.tvLDAKeeping, true);
            WgtVisibility(R.id.imgLDAStraight, 0);
        } else if (m_stBasicInfo.iLaneDepartureAssist == 3) {
            WgtSetSelect(R.id.tvLDAFunctionality, true);
            WgtVisibility(R.id.imgLDADeviate, 0);
            WgtVisibility(R.id.imgLDAStraight, 0);
        }
        WgtVisibility(R.id.imgLDAWheel, 8);
        WgtVisibility(R.id.imgLDAVol, 8);
        WgtVisibility(R.id.imgLDAVol1, 8);
        WgtSetSelect(R.id.tvAudibleAlarm, false);
        WgtSetSelect(R.id.tvWheelVibration, false);
        WgtSetSelect(R.id.tvAudibleVibration, false);
        if (m_stBasicInfo.iLaneDepartureAssistMode == 0) {
            WgtSetSelect(R.id.tvAudibleAlarm, true);
            WgtVisibility(R.id.imgLDAVol, 0);
            WgtVisibility(R.id.imgLDAVol1, 0);
        } else if (m_stBasicInfo.iLaneDepartureAssistMode == 1) {
            WgtSetSelect(R.id.tvWheelVibration, true);
            WgtVisibility(R.id.imgLDAWheel, 0);
        } else if (m_stBasicInfo.iLaneDepartureAssistMode == 2) {
            WgtSetSelect(R.id.tvAudibleVibration, true);
            WgtVisibility(R.id.imgLDAWheel, 0);
            WgtVisibility(R.id.imgLDAVol, 0);
            WgtVisibility(R.id.imgLDAVol1, 0);
        }
        WgtSetSelect(R.id.tvSensitivity, false);
        WgtSetSelect(R.id.tvNormal, false);
        if (m_stBasicInfo.iLaneDepartureSensitivity == 2) {
            WgtSetSelect(R.id.tvSensitivity, true);
            WgtVisibility(R.id.imgLDADeviate, 0);
        } else if (m_stBasicInfo.iLaneDepartureSensitivity == 0) {
            WgtSetSelect(R.id.tvNormal, true);
            WgtVisibility(R.id.imgLDANormal, 0);
        }
        if (m_stBasicInfo.bVSCVehicleStabilityControl) {
            WgtVisibility(R.id.rlyTRC, 0);
            z3 = true;
        } else {
            WgtVisibility(R.id.rlyTRC, 8);
            z3 = false;
        }
        WgtSetCheck(R.id.RdBtnVehicleStabilityControl, z3);
        if (m_stBasicInfo.bTRCTractionControl) {
            WgtVisibility(R.id.imgTRC, 0);
            z4 = true;
        } else {
            WgtVisibility(R.id.imgTRC, 8);
            z4 = false;
        }
        WgtSetCheck(R.id.RdBtnTractionControl, z4);
        if (m_stBasicInfo.bVehicleApproachWarnSystem) {
            WgtVisibility(R.id.imgVAW, 0);
        } else {
            WgtVisibility(R.id.imgVAW, 8);
            z5 = false;
        }
        WgtSetCheck(R.id.RdBtnVAW, z5);
        WgtVisibility(R.id.rlyLAT, 8);
        WgtVisibility(R.id.rlyLDAPicture, 8);
        WgtVisibility(R.id.rlyLDAMode, 8);
        WgtVisibility(R.id.rlyVSCImage, 8);
        if (this.bLTA != m_stBasicInfo.bRSA || this.bAutoParking != m_stBasicInfo.bAutoParking || this.bLTA != m_stBasicInfo.bLTA || this.iSpeedReminder != m_stBasicInfo.iSpeedReminder) {
            WgtVisibility(R.id.rlyLAT, 0);
            WgtVisibility(R.id.rlyLDAPicture, 8);
            WgtVisibility(R.id.rlyLDAMode, 8);
            WgtVisibility(R.id.rlyVSCImage, 8);
        }
        if (this.iLaneDepartureAssist != m_stBasicInfo.iLaneDepartureAssist) {
            WgtVisibility(R.id.rlyLAT, 8);
            WgtVisibility(R.id.rlyLDAMode, 8);
            WgtVisibility(R.id.rlyVSCImage, 8);
            WgtVisibility(R.id.rlyLDAPicture, 0);
        }
        if (this.iLaneDepartureSensitivity != m_stBasicInfo.iLaneDepartureSensitivity) {
            WgtVisibility(R.id.imgLDAStraight, 8);
        }
        if (this.iLaneDepartureAssistMode != m_stBasicInfo.iLaneDepartureAssistMode) {
            WgtVisibility(R.id.rlyLAT, 8);
            WgtVisibility(R.id.rlyLDAPicture, 8);
            WgtVisibility(R.id.rlyVSCImage, 8);
            WgtVisibility(R.id.rlyLDAMode, 0);
        }
        if (this.bVSCVehicleStabilityControl != m_stBasicInfo.bVSCVehicleStabilityControl || this.bTRCTractionControl != m_stBasicInfo.bTRCTractionControl || this.bVehicleApproachWarnSystem != m_stBasicInfo.bVehicleApproachWarnSystem) {
            WgtVisibility(R.id.rlyLAT, 8);
            WgtVisibility(R.id.rlyLDAPicture, 8);
            WgtVisibility(R.id.rlyVSCImage, 0);
            WgtVisibility(R.id.rlyLDAMode, 8);
        }
        this.bLTA = m_stBasicInfo.bLTA;
        this.bRSA = m_stBasicInfo.bRSA;
        this.bAutoParking = m_stBasicInfo.bAutoParking;
        this.iSpeedReminder = m_stBasicInfo.iSpeedReminder;
        this.iLaneDepartureAssist = m_stBasicInfo.iLaneDepartureAssist;
        this.iLaneDepartureAssistMode = m_stBasicInfo.iLaneDepartureAssistMode;
        this.bVSCVehicleStabilityControl = m_stBasicInfo.bVSCVehicleStabilityControl;
        this.bTRCTractionControl = m_stBasicInfo.bTRCTractionControl;
        this.bVehicleApproachWarnSystem = m_stBasicInfo.bVehicleApproachWarnSystem;
        this.iLaneDepartureSensitivity = m_stBasicInfo.iLaneDepartureSensitivity;
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 1, 50};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    public void WgtSetSelect(int iResID, boolean TextStr) {
        TextView textView;
        if (getActivity() == null || (textView = (TextView) getView().findViewById(iResID)) == null) {
            return;
        }
        textView.setSelected(TextStr);
    }

    public void WgtSetPress(int iResID, boolean TextStr) {
        TextView textView;
        if (getActivity() == null || (textView = (TextView) getView().findViewById(iResID)) == null) {
            return;
        }
        textView.setPressed(TextStr);
    }

    public void WgtSetCheck(int iResID, boolean TextStr) {
        RadioButton radioButton;
        if (getActivity() == null || (radioButton = (RadioButton) getView().findViewById(iResID)) == null) {
            return;
        }
        radioButton.setChecked(TextStr);
    }

    public void WgtVisibility(int iResID, int Visibility) {
        View viewFindViewById;
        if (getActivity() == null || (viewFindViewById = getView().findViewById(iResID)) == null) {
            return;
        }
        viewFindViewById.setVisibility(Visibility);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        if (fromUser && seekBar.getId() == R.id.proSpeed) {
            if (this.proSpeed != null) {
                this.progress = progress;
            }
            TextView textView = this.tvSpeed;
            if (textView != null) {
                textView.setText(((progress * 10) + 50) + "km/h");
                this.layoutParams.leftMargin = progress * 45;
                this.tvSpeed.setLayoutParams(this.layoutParams);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (seekBar.getId() == R.id.proSpeed && this.proSpeed != null) {
            SendCmdLstToCanbus(new byte[]{-19, 2, 65, (byte) this.progress});
        }
    }
}
