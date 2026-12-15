package com.szchoiceway.siyi;

import android.animation.ObjectAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.RotateGForceView;
import java.text.DecimalFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepGForce extends FragmentJeep {
    private static final int MSG_CAR_CAN_INFOR = 9;
    private AccessoryModule mModule = new AccessoryModule();
    private RotateGForceView GForceXY = null;
    private TextView tvLeft = null;
    private TextView tvLeftPeak = null;
    private TextView tvFrontPeak = null;
    private TextView tvFront = null;
    private TextView tvSpeed = null;
    private TextView tvSpeedUnit = null;
    private TextView tvRight = null;
    private TextView tvRightPeak = null;
    private TextView tvRear = null;
    private TextView tvRearPeak = null;
    private TextView tvAngle = null;
    private TextView tvLeftUnit = null;
    private TextView tvFrontUnit = null;
    private TextView tvRightUnit = null;
    private TextView tvRearUnit = null;
    int width = 0;
    int height = 0;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepGForce.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            String str;
            int i = msg.what;
            if (i != 9) {
                if (i != 4096) {
                    return;
                }
                FragmentJeepGForce.this.OnRefreshXPCarSetInofo();
                return;
            }
            byte[] bArr = (byte[]) msg.obj;
            if (bArr == null || bArr.length != 3) {
                return;
            }
            DecimalFormat decimalFormat = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
            decimalFormat.format(bArr[0] & 255);
            if (FragmentJeep.m_stBasicInfo.iSpeed == 0) {
                str = decimalFormat.format(bArr[0] & 255);
            } else {
                str = decimalFormat.format((int) (((double) (bArr[0] & 255)) * 0.62d));
            }
            if (FragmentJeepGForce.this.tvSpeed != null) {
                FragmentJeepGForce.this.tvSpeed.setText(str);
            }
            if (FragmentJeepGForce.this.tvSpeedUnit != null) {
                if (FragmentJeep.m_stBasicInfo.iSpeed == 0) {
                    FragmentJeepGForce.this.tvSpeedUnit.setText("km/h");
                } else {
                    FragmentJeepGForce.this.tvSpeedUnit.setText("mph");
                }
            }
        }
    };

    @Override // com.szchoiceway.siyi.FragmentJeep, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        WindowManager windowManager = getActivity().getWindow().getWindowManager();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        this.width = displayMetrics.widthPixels;
        this.height = displayMetrics.heightPixels;
        Log.i(TAG, "onCreate: width == " + this.width + ",height == " + this.height);
        registerReceiver();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mHandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_jeep_g_force, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.GForceXY = (RotateGForceView) getActivity().findViewById(R.id.GForceXY);
        this.tvLeft = (TextView) getActivity().findViewById(R.id.tvLeft);
        this.tvLeftPeak = (TextView) getActivity().findViewById(R.id.tvLeftPeak);
        this.tvFrontPeak = (TextView) getActivity().findViewById(R.id.tvFrontPeak);
        this.tvFront = (TextView) getActivity().findViewById(R.id.tvFront);
        this.tvSpeed = (TextView) getActivity().findViewById(R.id.tvSpeed);
        this.tvSpeedUnit = (TextView) getActivity().findViewById(R.id.tvSpeedUnit);
        this.tvRight = (TextView) getActivity().findViewById(R.id.tvRight);
        this.tvRightPeak = (TextView) getActivity().findViewById(R.id.tvRightPeak);
        this.tvRear = (TextView) getActivity().findViewById(R.id.tvRear);
        this.tvRearPeak = (TextView) getActivity().findViewById(R.id.tvRearPeak);
        this.tvAngle = (TextView) getActivity().findViewById(R.id.tvAngle);
        this.tvLeftUnit = (TextView) getActivity().findViewById(R.id.tvLeftUnit);
        this.tvFrontUnit = (TextView) getActivity().findViewById(R.id.tvFrontUnit);
        this.tvRightUnit = (TextView) getActivity().findViewById(R.id.tvRightUnit);
        this.tvRearUnit = (TextView) getActivity().findViewById(R.id.tvRearUnit);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class AccessoryModule extends BroadcastReceiver {
        AccessoryModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepGForce.this.mHandler.sendMessage(FragmentJeepGForce.this.mHandler.obtainMessage(4096, null));
                return;
            }
            if (action.equals("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO")) {
                Log.i(FragmentJeep.TAG, "onReceive: MCU_CAR_CAN_INFO == com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                byte[] byteArrayExtra = intent.getByteArrayExtra("EventUtils.CAR_CAN_DATA");
                if (byteArrayExtra == null || byteArrayExtra.length <= 0) {
                    return;
                }
                Message messageObtainMessage = FragmentJeepGForce.this.mHandler.obtainMessage();
                messageObtainMessage.what = 9;
                messageObtainMessage.obj = byteArrayExtra;
                FragmentJeepGForce.this.mHandler.sendMessage(messageObtainMessage);
            }
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        if (this.tvSpeedUnit != null) {
            if (m_stBasicInfo.iSpeed == 0) {
                this.tvSpeedUnit.setText("km/h");
            } else {
                this.tvSpeedUnit.setText("mph");
            }
        }
        DecimalFormat decimalFormat = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
        decimalFormat.applyPattern("0.00");
        if (this.tvLeft != null && this.tvRight != null && this.tvLeftUnit != null && this.tvRightUnit != null) {
            String str = decimalFormat.format(Math.abs((m_stBasicInfo.g_force_left - 150) * 0.01f));
            this.tvLeft.setText(decimalFormat.format(Math.abs((m_stBasicInfo.g_force_left - 150) * 0.01f)));
            this.tvRight.setText(str);
            if (m_stBasicInfo.g_force_left - 150 > 0) {
                this.tvLeft.setVisibility(4);
                this.tvRight.setVisibility(0);
                this.tvLeftUnit.setVisibility(4);
                this.tvRightUnit.setVisibility(0);
            } else if (m_stBasicInfo.g_force_left - 150 < 0) {
                this.tvLeft.setVisibility(0);
                this.tvRight.setVisibility(4);
                this.tvLeftUnit.setVisibility(0);
                this.tvRightUnit.setVisibility(4);
            } else {
                this.tvLeft.setVisibility(4);
                this.tvRight.setVisibility(4);
                this.tvLeftUnit.setVisibility(4);
                this.tvRightUnit.setVisibility(4);
            }
        }
        if (this.tvFront != null && this.tvRear != null && this.tvFrontUnit != null && this.tvRearUnit != null) {
            String str2 = decimalFormat.format(Math.abs((m_stBasicInfo.g_force_front - 150) * 0.01f));
            String str3 = decimalFormat.format(Math.abs((m_stBasicInfo.g_force_front - 150) * 0.01f));
            this.tvFront.setText(str2);
            this.tvRear.setText(str3);
            if (m_stBasicInfo.g_force_front - 150 > 0) {
                this.tvRear.setVisibility(4);
                this.tvFront.setVisibility(0);
                this.tvRearUnit.setVisibility(4);
                this.tvFrontUnit.setVisibility(0);
            } else if (m_stBasicInfo.g_force_front - 150 < 0) {
                this.tvRear.setVisibility(0);
                this.tvFront.setVisibility(4);
                this.tvRearUnit.setVisibility(0);
                this.tvFrontUnit.setVisibility(4);
            } else {
                this.tvRear.setVisibility(4);
                this.tvFront.setVisibility(4);
                this.tvRearUnit.setVisibility(4);
                this.tvFrontUnit.setVisibility(4);
            }
        }
        if (this.tvLeftPeak != null) {
            this.tvLeftPeak.setText(decimalFormat.format(m_stBasicInfo.g_force_left_peak * 0.01f) + "g");
        }
        if (this.tvRightPeak != null) {
            this.tvRightPeak.setText(decimalFormat.format(m_stBasicInfo.g_force_right_peak * 0.01f) + "g");
        }
        if (this.tvFrontPeak != null) {
            this.tvFrontPeak.setText(decimalFormat.format(m_stBasicInfo.g_force_front_peak * 0.01f) + "g");
        }
        if (this.tvRearPeak != null) {
            this.tvRearPeak.setText(decimalFormat.format(m_stBasicInfo.g_force_rear_peak * 0.01f) + "g");
        }
        TextView textView = this.tvAngle;
        if (textView != null) {
            textView.setText(m_stBasicInfo.Angle + "°");
        }
        if (this.GForceXY != null) {
            if (this.width == 768) {
                if (Math.abs(m_stBasicInfo.g_force_left - 150) >= Math.abs(m_stBasicInfo.g_force_front - 150)) {
                    if (Math.abs(m_stBasicInfo.g_force_left - 150) <= 50) {
                        this.GForceXY.setScaleValue(Math.abs(m_stBasicInfo.g_force_left - 150) * 1.16f);
                    } else if (Math.abs(m_stBasicInfo.g_force_left - 150) > 50 && Math.abs(m_stBasicInfo.g_force_left - 150) <= 100) {
                        this.GForceXY.setScaleValue((Math.abs(Math.abs(m_stBasicInfo.g_force_left - 150) - 50) * 0.96f) + 58.0f);
                    } else {
                        this.GForceXY.setScaleValue((Math.abs(Math.abs(m_stBasicInfo.g_force_left - 150) - 100) * 0.96f) + 106.0f);
                    }
                } else if (Math.abs(m_stBasicInfo.g_force_front - 150) >= Math.abs(m_stBasicInfo.g_force_front - 150)) {
                    if (Math.abs(m_stBasicInfo.g_force_front - 150) <= 50) {
                        this.GForceXY.setScaleValue(Math.abs(m_stBasicInfo.g_force_front - 150) * 1.16f);
                    } else if (Math.abs(m_stBasicInfo.g_force_front - 150) > 50 && Math.abs(m_stBasicInfo.g_force_front - 150) <= 100) {
                        this.GForceXY.setScaleValue((Math.abs(Math.abs(m_stBasicInfo.g_force_front - 150) - 50) * 0.96f) + 58.0f);
                    } else {
                        this.GForceXY.setScaleValue((Math.abs(Math.abs(m_stBasicInfo.g_force_front - 150) - 100) * 0.96f) + 106.0f);
                    }
                }
            } else if (Math.abs(m_stBasicInfo.g_force_left - 150) >= Math.abs(m_stBasicInfo.g_force_front - 150)) {
                if (Math.abs(m_stBasicInfo.g_force_left - 150) <= 50) {
                    this.GForceXY.setScaleValue(Math.abs(m_stBasicInfo.g_force_left - 150) * 1.7f);
                } else if (Math.abs(m_stBasicInfo.g_force_left - 150) > 50 && Math.abs(m_stBasicInfo.g_force_left - 150) <= 100) {
                    this.GForceXY.setScaleValue((Math.abs(Math.abs(m_stBasicInfo.g_force_left - 150) - 50) * 1.54f) + 85.0f);
                } else {
                    this.GForceXY.setScaleValue((Math.abs(Math.abs(m_stBasicInfo.g_force_left - 150) - 100) * 1.42f) + 162.0f);
                }
            } else if (Math.abs(m_stBasicInfo.g_force_front - 150) >= Math.abs(m_stBasicInfo.g_force_front - 150)) {
                if (Math.abs(m_stBasicInfo.g_force_front - 150) <= 50) {
                    this.GForceXY.setScaleValue(Math.abs(m_stBasicInfo.g_force_front - 150) * 1.7f);
                } else if (Math.abs(m_stBasicInfo.g_force_front - 150) > 50 && Math.abs(m_stBasicInfo.g_force_front - 150) <= 100) {
                    this.GForceXY.setScaleValue((Math.abs(Math.abs(m_stBasicInfo.g_force_front - 150) - 50) * 1.54f) + 85.0f);
                } else {
                    this.GForceXY.setScaleValue((Math.abs(Math.abs(m_stBasicInfo.g_force_front - 150) - 100) * 1.42f) + 162.0f);
                }
            }
            double dAbs = 0.0d;
            if (m_stBasicInfo.g_force_left - 150 != 0) {
                dAbs = Math.abs((Math.atan((((double) (m_stBasicInfo.g_force_front - 150)) * 1.0d) / ((double) (m_stBasicInfo.g_force_left - 150))) * 180.0d) / 3.141592653589793d);
                if (m_stBasicInfo.g_force_front - 150 == 0) {
                    if (m_stBasicInfo.g_force_left - 150 < 0) {
                        startRotationAnimation(this.GForceXY, 90.0f, 800L);
                    } else {
                        startRotationAnimation(this.GForceXY, 270.0f, 800L);
                    }
                }
            } else if (m_stBasicInfo.g_force_front - 150 > 0) {
                startRotationAnimation(this.GForceXY, 180.0f, 800L);
            } else {
                startRotationAnimation(this.GForceXY, 0.0f, 800L);
            }
            if (m_stBasicInfo.g_force_left - 150 > 0 && m_stBasicInfo.g_force_front - 150 > 0) {
                Log.i(TAG, "OnRefreshXPCarSetInofo: R == " + dAbs);
                startRotationAnimation(this.GForceXY, (float) ((90.0d - dAbs) + 180.0d), 800L);
                return;
            }
            if (m_stBasicInfo.g_force_left - 150 < 0 && m_stBasicInfo.g_force_front - 150 > 0) {
                startRotationAnimation(this.GForceXY, (float) (dAbs + 90.0d), 800L);
                return;
            }
            if (m_stBasicInfo.g_force_left - 150 < 0 && m_stBasicInfo.g_force_front - 150 < 0) {
                startRotationAnimation(this.GForceXY, (float) (90.0d - dAbs), 800L);
            } else {
                if (m_stBasicInfo.g_force_left - 150 <= 0 || m_stBasicInfo.g_force_front - 150 >= 0) {
                    return;
                }
                startRotationAnimation(this.GForceXY, (float) (dAbs + 270.0d), 800L);
            }
        }
    }

    private void startRotationAnimation(View rotationView, float degree, long duration) {
        if (rotationView == null) {
            return;
        }
        if (rotationView.getTag() != null) {
            ((ObjectAnimator) rotationView.getTag()).cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(rotationView, "rotation", rotationView.getRotation(), degree);
        rotationView.setTag(objectAnimatorOfFloat);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(duration);
        objectAnimatorOfFloat.start();
    }
}
