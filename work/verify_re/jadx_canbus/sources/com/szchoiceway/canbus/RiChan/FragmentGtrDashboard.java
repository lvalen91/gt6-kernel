package com.szchoiceway.canbus.RiChan;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.view.DrawLineChart;
import com.szchoiceway.view.DrawLineChart_shu;
import com.szchoiceway.view.RotateDialScale;
import com.szchoiceway.view.VerticalSeekBar;
import java.text.DecimalFormat;
import java.util.Locale;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentGtrDashboard extends FragmentCanBase {
    public static final String TAG = "FragmentGtrDashboard";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private DrawLineChart accel_braking_g_time;
    private DrawLineChart_shu cornering_g_time;
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private RotateDialScale boost_b = null;
    private RotateDialScale boost_s = null;
    private RotateDialScale coolant_temp = null;
    private RotateDialScale engine_oil_temp = null;
    private RotateDialScale trans_oil_pres = null;
    private RotateDialScale engine_oil_pres = null;
    private RotateDialScale fuel_flow = null;
    private RotateDialScale trans_oil_temp = null;
    private RotateDialScale accel_pedal = null;
    private RotateDialScale brake_pedal = null;
    private RotateDialScale fuel_range = null;
    private TextView coolant_temp_default = null;
    private TextView engine_oil_temp_default = null;
    private TextView trans_oil_temp_default = null;
    private TextView accel_pedal_default = null;
    private TextView brake_pedal_default = null;
    private TextView speed_default = null;
    private TextView fuel_econ_default = null;
    private TextView fuel_range_default = null;
    private ImageView gear = null;
    private ImageView accel_braking_pointer = null;
    private ImageView accel_braking_pointer_2 = null;
    private ImageView total_g_pointer = null;
    private ImageView torque_split_pointer = null;
    private VerticalSeekBar mTorque_split_SbAirLevel = null;
    private ImageView cornering_g_pointer = null;
    private ImageView cornering_s_pointer = null;
    private ImageView steering_pointer = null;
    private ImageView fuel_efficiency_pointer = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentGtrDashboard.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentGtrDashboard.this.GetstBasicInfo();
            FragmentGtrDashboard.this.OnRefreshCarSetInfo();
            FragmentGtrDashboard.this.OnRefreshDashboardInfo();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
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
        sendQToCan((byte) 108, (byte) 0);
        sendQToCan((byte) 109, (byte) 0);
        sendQToCan((byte) 112, (byte) 0);
        sendQToCan((byte) 113, (byte) 0);
        sendQToCan((byte) 114, (byte) 0);
        sendQToCan((byte) -47, (byte) 0);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_richan_gtr_dashboard, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.boost_b = (RotateDialScale) view.findViewById(R.id.boost_big);
        this.boost_s = (RotateDialScale) view.findViewById(R.id.boost_s);
        this.coolant_temp = (RotateDialScale) view.findViewById(R.id.coolant_temp);
        this.engine_oil_temp = (RotateDialScale) view.findViewById(R.id.engine_oil_temp);
        this.trans_oil_pres = (RotateDialScale) view.findViewById(R.id.trans_oil_pres);
        this.engine_oil_pres = (RotateDialScale) view.findViewById(R.id.engine_oil_pres);
        this.fuel_flow = (RotateDialScale) view.findViewById(R.id.fuel_flow);
        this.trans_oil_temp = (RotateDialScale) view.findViewById(R.id.trans_oil_temp);
        this.accel_pedal = (RotateDialScale) view.findViewById(R.id.accel_pedal);
        this.brake_pedal = (RotateDialScale) view.findViewById(R.id.brake_pedal);
        this.fuel_range = (RotateDialScale) view.findViewById(R.id.fuel_range);
        this.coolant_temp_default = (TextView) view.findViewById(R.id.coolant_temp_default);
        this.engine_oil_temp_default = (TextView) view.findViewById(R.id.engine_oil_temp_default);
        this.trans_oil_temp_default = (TextView) view.findViewById(R.id.trans_oil_temp_default);
        this.accel_pedal_default = (TextView) view.findViewById(R.id.accel_pedal_default);
        this.brake_pedal_default = (TextView) view.findViewById(R.id.brake_pedal_default);
        this.speed_default = (TextView) view.findViewById(R.id.speed_default);
        this.fuel_econ_default = (TextView) view.findViewById(R.id.fuel_econ_default);
        this.fuel_range_default = (TextView) view.findViewById(R.id.fuel_range_default);
        this.gear = (ImageView) view.findViewById(R.id.gear);
        this.accel_braking_pointer = (ImageView) view.findViewById(R.id.accel_braking_g_pointer);
        this.accel_braking_pointer_2 = (ImageView) view.findViewById(R.id.accel_braking_pointer_2);
        this.total_g_pointer = (ImageView) view.findViewById(R.id.total_g_pointer);
        this.torque_split_pointer = (ImageView) view.findViewById(R.id.torque_split_pointer);
        this.mTorque_split_SbAirLevel = (VerticalSeekBar) view.findViewById(R.id.Torque_split_SbAirLevel);
        this.cornering_g_pointer = (ImageView) view.findViewById(R.id.cornering_g_big_pointer);
        this.cornering_s_pointer = (ImageView) view.findViewById(R.id.cornering_g_pointer);
        this.steering_pointer = (ImageView) view.findViewById(R.id.steering_pointer);
        this.fuel_efficiency_pointer = (ImageView) view.findViewById(R.id.fuel_efficiency_s_pointer);
        this.accel_braking_g_time = (DrawLineChart) view.findViewById(R.id.accel_braking_g_time);
        this.cornering_g_time = (DrawLineChart_shu) view.findViewById(R.id.cornering_g_time);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = RichanXBSCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInfo() {
        String str = TAG;
        Log.i(str, "OnRefreshCarSetInofo: Trans_Oil_Pres" + m_stBasicInfo.pressure_unit);
        RotateDialScale rotateDialScale = this.boost_b;
        if (rotateDialScale != null) {
            rotateDialScale.setMaxSpeed(EventUtils.CARTYPE_Cruiser_100_LO);
            if (m_stBasicInfo.pressure_unit == 0 || m_stBasicInfo.pressure_unit == 2) {
                this.boost_b.setProcessNormalDrawable(R.drawable.gtr_biaopan_boost_bar);
                if (m_stBasicInfo.Boost <= 0.0f) {
                    this.boost_b.setScaleValue((m_stBasicInfo.Boost + 1.0f) * 120.0f);
                } else {
                    this.boost_b.setScaleValue((m_stBasicInfo.Boost * 80.0f) + 120.0f);
                }
            } else if (m_stBasicInfo.pressure_unit == 1) {
                this.boost_b.setProcessNormalDrawable(R.drawable.gtr_biaopan_boost);
                if (m_stBasicInfo.Boost <= 0.0f) {
                    this.boost_b.setScaleValue((m_stBasicInfo.Boost + 15.0f) * 8.0f);
                } else {
                    this.boost_b.setScaleValue((m_stBasicInfo.Boost * 6.0f) + 120.0f);
                }
            }
        }
        RotateDialScale rotateDialScale2 = this.boost_s;
        if (rotateDialScale2 != null) {
            rotateDialScale2.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            if (m_stBasicInfo.pressure_unit == 0 || m_stBasicInfo.pressure_unit == 2) {
                this.boost_s.setProcessNormalDrawable(R.drawable.gtr_biaopan_boost_bar_s);
                if (m_stBasicInfo.Boost <= 0.0f) {
                    this.boost_s.setScaleValue((m_stBasicInfo.Boost + 1.0f) * 90.0f);
                } else {
                    this.boost_s.setScaleValue((m_stBasicInfo.Boost * 60.0f) + 90.0f);
                }
            } else if (m_stBasicInfo.pressure_unit == 1) {
                this.boost_s.setProcessNormalDrawable(R.drawable.gtr_biaopan_boost_psi_s);
                if (m_stBasicInfo.Boost <= 0.0f) {
                    this.boost_s.setScaleValue((m_stBasicInfo.Boost + 15.0f) * 6.0f);
                } else {
                    this.boost_s.setScaleValue((m_stBasicInfo.Boost * 4.5f) + 90.0f);
                }
            }
        }
        if (this.coolant_temp != null) {
            if (m_stBasicInfo.temperature_unit == 0) {
                if (this.coolant_temp_default != null) {
                    this.coolant_temp_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.Coolant_Temp));
                }
                this.coolant_temp.setProcessNormalDrawable(R.drawable.gtr_biaopan_coolant_temp_c_s);
                this.coolant_temp.setMaxSpeed(EventUtils.CARTYPE_RAV4);
                this.coolant_temp.setScaleValue((m_stBasicInfo.Coolant_Temp1 - 50.0f) * 2.25f);
            } else if (m_stBasicInfo.temperature_unit == 1) {
                if (this.coolant_temp_default != null) {
                    this.coolant_temp_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.Coolant_Temp));
                }
                this.coolant_temp.setProcessNormalDrawable(R.drawable.gtr_biaopan_coolant_temp_f_s);
                this.coolant_temp.setMaxSpeed(EventUtils.CARTYPE_RAV4);
                this.coolant_temp.setScaleValue((m_stBasicInfo.Coolant_Temp1 - 120.0f) * 1.2f);
            }
        }
        if (this.engine_oil_temp != null) {
            if (m_stBasicInfo.temperature_unit == 0) {
                if (this.engine_oil_temp_default != null) {
                    this.engine_oil_temp_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.Engine_Oil_Temp));
                }
                this.engine_oil_temp.setProcessNormalDrawable(R.drawable.gtr_biaopan_engine_oil_temp_c_s);
                this.engine_oil_temp.setMaxSpeed(EventUtils.CARTYPE_RAV4);
                this.engine_oil_temp.setScaleValue((m_stBasicInfo.Engine_Oil_Temp1 - 70.0f) * 2.25f);
            } else if (m_stBasicInfo.temperature_unit == 1) {
                if (this.engine_oil_temp_default != null) {
                    this.engine_oil_temp_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.Engine_Oil_Temp));
                }
                this.engine_oil_temp.setProcessNormalDrawable(R.drawable.gtr_biaopan_engine_oil_temp_f_s);
                this.engine_oil_temp.setMaxSpeed(EventUtils.CARTYPE_RAV4);
                this.engine_oil_temp.setScaleValue((m_stBasicInfo.Engine_Oil_Temp1 - 150.0f) * 1.2f);
            }
        }
        if (this.trans_oil_temp != null) {
            if (m_stBasicInfo.temperature_unit == 0) {
                if (this.trans_oil_temp_default != null) {
                    this.trans_oil_temp_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.Trans_Oil_Temp));
                }
                this.trans_oil_temp.setProcessNormalDrawable(R.drawable.gtr_biaopan_trans_oil_temp_c_s);
                this.trans_oil_temp.setMaxSpeed(EventUtils.CARTYPE_RAV4);
                this.trans_oil_temp.setScaleValue((m_stBasicInfo.Trans_Oil_Temp1 - 40.0f) * 1.5f);
            } else if (m_stBasicInfo.temperature_unit == 1) {
                if (this.trans_oil_temp_default != null) {
                    this.trans_oil_temp_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.Trans_Oil_Temp));
                }
                this.trans_oil_temp.setProcessNormalDrawable(R.drawable.gtr_biaopan_trans_oil_temp_f_s);
                this.trans_oil_temp.setMaxSpeed(EventUtils.CARTYPE_RAV4);
                this.trans_oil_temp.setScaleValue((m_stBasicInfo.Trans_Oil_Temp1 - 120.0f) * 0.9f);
            }
        }
        if (this.engine_oil_pres != null) {
            if (m_stBasicInfo.pressure_unit == 0 || m_stBasicInfo.pressure_unit == 2) {
                this.engine_oil_pres.setProcessNormalDrawable(R.drawable.gtr_biaopan_engine_oil_pres_bar_s);
                this.engine_oil_pres.setMaxSpeed(EventUtils.CARTYPE_RAV4);
                this.engine_oil_pres.setScaleValue(m_stBasicInfo.Engine_Oil_Pres * 22.5f);
            } else if (m_stBasicInfo.pressure_unit == 1) {
                this.engine_oil_pres.setProcessNormalDrawable(R.drawable.gtr_biaopan_engine_oil_pres_psi_s);
                this.engine_oil_pres.setMaxSpeed(EventUtils.CARTYPE_RAV4);
                this.engine_oil_pres.setScaleValue(m_stBasicInfo.Engine_Oil_Pres * 1.5f);
            }
        }
        RotateDialScale rotateDialScale3 = this.trans_oil_pres;
        if (rotateDialScale3 != null) {
            rotateDialScale3.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            this.trans_oil_pres.setScaleValue(m_stBasicInfo.Trans_Oil_Pres * 1.8f);
        }
        RotateDialScale rotateDialScale4 = this.fuel_flow;
        if (rotateDialScale4 != null) {
            rotateDialScale4.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            this.fuel_flow.setScaleValue(m_stBasicInfo.Fuel_Flow * 1.8f);
        }
        if (this.brake_pedal != null) {
            if (this.brake_pedal_default != null) {
                this.brake_pedal_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.Brake_Pedal));
            }
            this.brake_pedal.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            this.brake_pedal.setScaleValue(m_stBasicInfo.Brake_Pedal1 * 1.8f);
        }
        if (this.accel_pedal != null) {
            if (this.accel_pedal_default != null) {
                this.accel_pedal_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.Accel_Pedal));
            }
            this.accel_pedal.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            this.accel_pedal.setScaleValue(m_stBasicInfo.Accel_Pedal1 * 1.8f);
        }
        if (this.fuel_range != null) {
            if (this.fuel_range_default != null) {
                this.fuel_range_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.Fuel_Range_Range));
            }
            this.fuel_range.setMaxSpeed(EventUtils.CARTYPE_RAV4);
            this.fuel_range.setScaleValue(m_stBasicInfo.Fuel_Range_Fuel * 1.8f);
        }
        if (this.fuel_econ_default != null) {
            DecimalFormat decimalFormat = (DecimalFormat) DecimalFormat.getInstance(Locale.CHINA);
            decimalFormat.applyPattern("0.00");
            this.fuel_econ_default.setText(decimalFormat.format(m_stBasicInfo.Fuel_Econ));
        }
        if (this.speed_default != null) {
            this.speed_default.setText(((DecimalFormat) DecimalFormat.getInstance(Locale.CHINA)).format(m_stBasicInfo.Speed));
        }
        if (this.gear != null) {
            Log.i(str, "OnRefreshCarSetInfo: Gear==" + m_stBasicInfo.Gear);
            if (m_stBasicInfo.Gear == 0.0f) {
                this.gear.setImageResource(R.drawable.gtr_p);
            } else if (m_stBasicInfo.Gear == 1.0f) {
                this.gear.setImageResource(R.drawable.gtr_r);
            } else if (m_stBasicInfo.Gear == 2.0f) {
                this.gear.setImageResource(R.drawable.gtr_n);
            } else if (m_stBasicInfo.Gear == 3.0f) {
                this.gear.setImageResource(R.drawable.gtr_d);
            } else if (m_stBasicInfo.Gear == 4.0f) {
                this.gear.setImageResource(R.drawable.gtr_a1);
            } else if (m_stBasicInfo.Gear == 5.0f) {
                this.gear.setImageResource(R.drawable.gtr_a2);
            } else if (m_stBasicInfo.Gear == 6.0f) {
                this.gear.setImageResource(R.drawable.gtr_a3);
            } else if (m_stBasicInfo.Gear == 7.0f) {
                this.gear.setImageResource(R.drawable.gtr_a4);
            } else if (m_stBasicInfo.Gear == 8.0f) {
                this.gear.setImageResource(R.drawable.gtr_a5);
            } else if (m_stBasicInfo.Gear == 9.0f) {
                this.gear.setImageResource(R.drawable.gtr_a6);
            } else if (m_stBasicInfo.Gear == 10.0f) {
                this.gear.setImageResource(R.drawable.gtr_m1);
            } else if (m_stBasicInfo.Gear == 11.0f) {
                this.gear.setImageResource(R.drawable.gtr_m2);
            } else if (m_stBasicInfo.Gear == 12.0f) {
                this.gear.setImageResource(R.drawable.gtr_m3);
            } else if (m_stBasicInfo.Gear == 13.0f) {
                this.gear.setImageResource(R.drawable.gtr_m4);
            } else if (m_stBasicInfo.Gear == 14.0f) {
                this.gear.setImageResource(R.drawable.gtr_m5);
            } else if (m_stBasicInfo.Gear == 15.0f) {
                this.gear.setImageResource(R.drawable.gtr_m6);
            }
        }
        ImageView imageView = this.accel_braking_pointer;
        if (imageView != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationY", -(m_stBasicInfo.Accel_Braking_G * 1.75f));
            objectAnimatorOfFloat.setDuration(800L);
            objectAnimatorOfFloat.start();
        }
        ImageView imageView2 = this.accel_braking_pointer_2;
        if (imageView2 != null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView2, "translationY", -(m_stBasicInfo.Accel_Braking_G * 0.78f));
            objectAnimatorOfFloat2.setDuration(800L);
            objectAnimatorOfFloat2.start();
        }
        DrawLineChart drawLineChart = this.accel_braking_g_time;
        if (drawLineChart != null) {
            drawLineChart.setValue(new float[]{m_stBasicInfo.Accel_Braking_G_19 * 1.0f, m_stBasicInfo.Accel_Braking_G_18 * 1.0f, m_stBasicInfo.Accel_Braking_G_17 * 1.0f, m_stBasicInfo.Accel_Braking_G_16 * 1.0f, m_stBasicInfo.Accel_Braking_G_15 * 1.0f, m_stBasicInfo.Accel_Braking_G_14 * 1.0f, m_stBasicInfo.Accel_Braking_G_13 * 1.0f, m_stBasicInfo.Accel_Braking_G_12 * 1.0f, m_stBasicInfo.Accel_Braking_G_11 * 1.0f, m_stBasicInfo.Accel_Braking_G_10 * 1.0f, m_stBasicInfo.Accel_Braking_G_9 * 1.0f, m_stBasicInfo.Accel_Braking_G_8 * 1.0f, m_stBasicInfo.Accel_Braking_G_7 * 1.0f, m_stBasicInfo.Accel_Braking_G_6 * 1.0f, m_stBasicInfo.Accel_Braking_G_5 * 1.0f, m_stBasicInfo.Accel_Braking_G_4 * 1.0f, m_stBasicInfo.Accel_Braking_G_3 * 1.0f, m_stBasicInfo.Accel_Braking_G_2 * 1.0f, m_stBasicInfo.Accel_Braking_G_1 * 1.0f, m_stBasicInfo.Accel_Braking_G_0 * 1.0f});
        }
        DrawLineChart_shu drawLineChart_shu = this.cornering_g_time;
        if (drawLineChart_shu != null) {
            drawLineChart_shu.setValue(new float[]{m_stBasicInfo.Cornering_G_19 * 1.0f, m_stBasicInfo.Cornering_G_18 * 1.0f, m_stBasicInfo.Cornering_G_17 * 1.0f, m_stBasicInfo.Cornering_G_16 * 1.0f, m_stBasicInfo.Cornering_G_15 * 1.0f, m_stBasicInfo.Cornering_G_14 * 1.0f, m_stBasicInfo.Cornering_G_13 * 1.0f, m_stBasicInfo.Cornering_G_12 * 1.0f, m_stBasicInfo.Cornering_G_11 * 1.0f, m_stBasicInfo.Cornering_G_10 * 1.0f, m_stBasicInfo.Cornering_G_9 * 1.0f, m_stBasicInfo.Cornering_G_8 * 1.0f, m_stBasicInfo.Cornering_G_7 * 1.0f, m_stBasicInfo.Cornering_G_6 * 1.0f, m_stBasicInfo.Cornering_G_5 * 1.0f, m_stBasicInfo.Cornering_G_4 * 1.0f, m_stBasicInfo.Cornering_G_3 * 1.0f, m_stBasicInfo.Cornering_G_2 * 1.0f, m_stBasicInfo.Cornering_G_1 * 1.0f, m_stBasicInfo.Cornering_G_0 * 1.0f});
        }
        ImageView imageView3 = this.total_g_pointer;
        if (imageView3 != null) {
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView3, "translationY", -(m_stBasicInfo.Total_G * 148.0f));
            objectAnimatorOfFloat3.setDuration(800L);
            objectAnimatorOfFloat3.start();
        }
        VerticalSeekBar verticalSeekBar = this.mTorque_split_SbAirLevel;
        if (verticalSeekBar != null) {
            verticalSeekBar.setProgress((int) m_stBasicInfo.Toroue_Split);
        }
        ImageView imageView4 = this.cornering_g_pointer;
        if (imageView4 != null) {
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView4, "translationX", m_stBasicInfo.Cornering_G * 2.75f);
            objectAnimatorOfFloat4.setDuration(800L);
            objectAnimatorOfFloat4.start();
        }
        ImageView imageView5 = this.cornering_s_pointer;
        if (imageView5 != null) {
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView5, "translationX", m_stBasicInfo.Cornering_G * 1.2f);
            objectAnimatorOfFloat5.setDuration(800L);
            objectAnimatorOfFloat5.start();
        }
        if (this.steering_pointer != null) {
            Log.i(str, "OnRefreshCarSetInfo: m_stBasicInfo.Steering==" + m_stBasicInfo.Steering);
            ImageView imageView6 = this.steering_pointer;
            imageView6.setPivotX(imageView6.getWidth() / 2);
            ImageView imageView7 = this.steering_pointer;
            imageView7.setPivotY(imageView7.getHeight() * 2);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.steering_pointer, "rotation", (m_stBasicInfo.Steering - 20.0f) * 2.4f);
            objectAnimatorOfFloat6.setDuration(800L);
            objectAnimatorOfFloat6.start();
        }
        if (this.fuel_efficiency_pointer != null) {
            Log.i(str, "OnRefreshCarSetInfo: m_stBasicInfo.Cornering_G==" + m_stBasicInfo.Fuel_Efficiency);
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.fuel_efficiency_pointer, "translationY", -(m_stBasicInfo.Fuel_Efficiency * 7.4f));
            objectAnimatorOfFloat7.setDuration(800L);
            objectAnimatorOfFloat7.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshDashboardInfo() {
        String str;
        Log.i(TAG, "OnRefreshCarSetInofo: 单位刷新");
        if (m_stBasicInfo.pressure_unit == 0) {
            str = "x100Kpa";
        } else if (m_stBasicInfo.pressure_unit == 1) {
            str = "psi";
        } else {
            str = m_stBasicInfo.pressure_unit == 2 ? "bar" : "";
        }
        WgtSetText(R.id.boost_unit, str);
        WgtSetText(R.id.boost_s_unit, str);
        WgtSetText(R.id.engine_oil_pres_s_unit, str);
        if (m_stBasicInfo.temperature_unit == 0) {
            str = "℃";
        } else if (m_stBasicInfo.temperature_unit == 1) {
            str = "℉";
        }
        WgtSetText(R.id.coolant_temp_unit, str);
        WgtSetText(R.id.engine_oil_temp_unit, str);
        WgtSetText(R.id.trans_oil_temp_s_unit, str);
        if (m_stBasicInfo.distance_unit == 0) {
            str = "km";
        } else if (m_stBasicInfo.distance_unit == 1) {
            str = "mile";
        }
        WgtSetText(R.id.fuel_range_unit, str);
        if (m_stBasicInfo.consumption_unit == 0) {
            str = "km/L";
        } else if (m_stBasicInfo.consumption_unit == 1) {
            str = "L/100KM";
        } else if (m_stBasicInfo.consumption_unit == 2) {
            str = "MPG";
        }
        WgtSetText(R.id.fuel_econ_unit, str);
        if (m_stBasicInfo.speed_unit == 0) {
            str = "km/h";
        } else if (m_stBasicInfo.speed_unit == 1) {
            str = "mph";
        }
        WgtSetText(R.id.speed_unit, str);
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        Log.i(TAG, "SendCmdLstToCanbus: 单位刷新");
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
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
