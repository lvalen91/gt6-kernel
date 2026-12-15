package com.szchoiceway.siyi;

import android.animation.ObjectAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepDrivetrain extends FragmentJeep {
    private SteerModule mModule = new SteerModule();
    private ImageView Steering = null;
    private TextView angle = null;
    private ImageView chezhuanxiang = null;
    private TextView transfer = null;
    private TextView locker = null;
    private TextView SwayBar = null;
    private TextView frontAxle = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepDrivetrain.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentJeepDrivetrain.this.OnRefreshXPCarSetInofo();
        }
    };

    @Override // com.szchoiceway.siyi.FragmentJeep, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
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
        return inflater.inflate(R.layout.fragment_jeep_drivetrain, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.angle = (TextView) getActivity().findViewById(R.id.angle);
        this.transfer = (TextView) getActivity().findViewById(R.id.transfer);
        this.locker = (TextView) getActivity().findViewById(R.id.locker);
        this.SwayBar = (TextView) getActivity().findViewById(R.id.SwayBar);
        this.frontAxle = (TextView) getActivity().findViewById(R.id.frontAxle);
        this.Steering = (ImageView) getActivity().findViewById(R.id.Steering);
        this.chezhuanxiang = (ImageView) getActivity().findViewById(R.id.chezhuanxiang);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class SteerModule extends BroadcastReceiver {
        SteerModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepDrivetrain.this.mHandler.sendMessage(FragmentJeepDrivetrain.this.mHandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        if (this.Steering != null && this.chezhuanxiang != null) {
            Log.i(TAG, "OnRefreshCarSetInfo: m_stBasicInfo.Steering==" + m_stBasicInfo.Angle);
            if (m_stBasicInfo.Steer == 1) {
                ObjectAnimator.ofFloat(this.Steering, "rotation", -(m_stBasicInfo.Angle * 1.77f)).start();
                if (m_stBasicInfo.Angle >= 43) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_0);
                } else if (m_stBasicInfo.Angle > 39 && m_stBasicInfo.Angle <= 42) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_1);
                } else if (m_stBasicInfo.Angle > 36 && m_stBasicInfo.Angle <= 39) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_2);
                } else if (m_stBasicInfo.Angle > 33 && m_stBasicInfo.Angle <= 36) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_3);
                } else if (m_stBasicInfo.Angle > 30 && m_stBasicInfo.Angle <= 33) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_4);
                } else if (m_stBasicInfo.Angle > 27 && m_stBasicInfo.Angle <= 30) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_5);
                } else if (m_stBasicInfo.Angle > 24 && m_stBasicInfo.Angle <= 27) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_6);
                } else if (m_stBasicInfo.Angle > 21 && m_stBasicInfo.Angle <= 24) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_7);
                } else if (m_stBasicInfo.Angle > 18 && m_stBasicInfo.Angle <= 21) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_8);
                } else if (m_stBasicInfo.Angle > 15 && m_stBasicInfo.Angle <= 18) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_9);
                } else if (m_stBasicInfo.Angle > 12 && m_stBasicInfo.Angle <= 15) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_10);
                } else if (m_stBasicInfo.Angle > 9 && m_stBasicInfo.Angle <= 12) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_11);
                } else if (m_stBasicInfo.Angle > 6 && m_stBasicInfo.Angle <= 9) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_12);
                } else if (m_stBasicInfo.Angle > 3 && m_stBasicInfo.Angle <= 6) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_13);
                } else if (m_stBasicInfo.Angle > 0 && m_stBasicInfo.Angle <= 3) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_14);
                }
            } else if (m_stBasicInfo.Steer == 2) {
                ObjectAnimator.ofFloat(this.Steering, "rotation", m_stBasicInfo.Angle * 1.77f).start();
                if (m_stBasicInfo.Angle >= 43) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_30);
                } else if (m_stBasicInfo.Angle > 39 && m_stBasicInfo.Angle <= 42) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_29);
                } else if (m_stBasicInfo.Angle > 36 && m_stBasicInfo.Angle <= 39) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_28);
                } else if (m_stBasicInfo.Angle > 33 && m_stBasicInfo.Angle <= 36) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_27);
                } else if (m_stBasicInfo.Angle > 30 && m_stBasicInfo.Angle <= 33) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_26);
                } else if (m_stBasicInfo.Angle > 27 && m_stBasicInfo.Angle <= 30) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_25);
                } else if (m_stBasicInfo.Angle > 24 && m_stBasicInfo.Angle <= 27) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_24);
                } else if (m_stBasicInfo.Angle > 21 && m_stBasicInfo.Angle <= 24) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_23);
                } else if (m_stBasicInfo.Angle > 18 && m_stBasicInfo.Angle <= 21) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_22);
                } else if (m_stBasicInfo.Angle > 15 && m_stBasicInfo.Angle <= 18) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_21);
                } else if (m_stBasicInfo.Angle > 12 && m_stBasicInfo.Angle <= 15) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_20);
                } else if (m_stBasicInfo.Angle > 9 && m_stBasicInfo.Angle <= 12) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_19);
                } else if (m_stBasicInfo.Angle > 6 && m_stBasicInfo.Angle <= 9) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_18);
                } else if (m_stBasicInfo.Angle > 3 && m_stBasicInfo.Angle <= 6) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_17);
                } else if (m_stBasicInfo.Angle > 0 && m_stBasicInfo.Angle <= 3) {
                    this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_16);
                }
            } else if (m_stBasicInfo.Steer == 0) {
                this.chezhuanxiang.setImageResource(R.drawable.mmr_angle_15);
            }
        }
        TextView textView = this.angle;
        if (textView != null) {
            textView.setText("" + m_stBasicInfo.Angle + "°");
        }
        if (this.transfer != null) {
            if (m_stBasicInfo.Transfer == 0) {
                this.transfer.setText("N");
            } else if (m_stBasicInfo.Transfer == 1) {
                this.transfer.setText("2H");
            } else if (m_stBasicInfo.Transfer == 2) {
                this.transfer.setText("4L");
            } else if (m_stBasicInfo.Transfer == 3) {
                this.transfer.setText("4H/Auto");
            } else if (m_stBasicInfo.Transfer == 4) {
                this.transfer.setText("4H/Part Time");
            } else if (m_stBasicInfo.Transfer == 5) {
                this.transfer.setText("2L");
            } else if (m_stBasicInfo.Transfer == 6) {
                this.transfer.setText("4H");
            } else if (m_stBasicInfo.Transfer == 7) {
                this.transfer.setText("2WD");
            } else if (m_stBasicInfo.Transfer == 8) {
                this.transfer.setText("4WD SERV");
            } else if (m_stBasicInfo.Transfer == 9) {
                this.transfer.setText("4WD LOW");
            } else if (m_stBasicInfo.Transfer == 10) {
                this.transfer.setText("4WD LOCK");
            } else if (m_stBasicInfo.Transfer == 11) {
                this.transfer.setText("4WD AUTO");
            }
        }
        if (this.locker != null) {
            if (m_stBasicInfo.Rear_Axle == 0) {
                this.locker.setText("UnLocked");
            } else if (m_stBasicInfo.Rear_Axle == 1) {
                this.locker.setText("Locked");
            }
        }
        if (this.frontAxle != null) {
            if (m_stBasicInfo.Front_Axle == 0) {
                this.frontAxle.setText("UnLocked");
            } else if (m_stBasicInfo.Front_Axle == 1) {
                this.frontAxle.setText("Locked");
            }
        }
        if (this.SwayBar != null) {
            if (m_stBasicInfo.Sway_Bar == 0) {
                this.SwayBar.setText("Disconnected");
            } else if (m_stBasicInfo.Sway_Bar == 1) {
                this.SwayBar.setText("Connected");
            }
        }
    }
}
