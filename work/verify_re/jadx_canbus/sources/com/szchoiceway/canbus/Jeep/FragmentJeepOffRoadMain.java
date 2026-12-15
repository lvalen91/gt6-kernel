package com.szchoiceway.canbus.Jeep;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.siyi.FragmentJeep;
import com.szchoiceway.siyi.FragmentJeepAuto;
import com.szchoiceway.siyi.FragmentJeepDashboard;
import com.szchoiceway.siyi.FragmentJeepDrivetrain;
import com.szchoiceway.siyi.FragmentJeepDyno;
import com.szchoiceway.siyi.FragmentJeepESaving1;
import com.szchoiceway.siyi.FragmentJeepGForce;
import com.szchoiceway.utils.CacheMemoryUtils;
import com.szchoiceway.utils.MessageEvent;
import com.szchoiceway.utils.ShareUtil;
import com.szchoiceway.view.GPSMonitor_siyi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepOffRoadMain extends FragmentJeep implements View.OnClickListener {
    public static final String FRAGMENT_TAG_JEEP_ACCESSORY_GAUGES = "Accessory Gauges";
    public static final String FRAGMENT_TAG_JEEP_AUTO = "Auto";
    public static final String FRAGMENT_TAG_JEEP_DASHBOARD = "Dashboard";
    public static final String FRAGMENT_TAG_JEEP_DRIVETRAIN = "Drivetrain";
    public static final String FRAGMENT_TAG_JEEP_DYNO = "Dyno";
    public static final String FRAGMENT_TAG_JEEP_E_SAVING = "E_Saving";
    public static final String FRAGMENT_TAG_JEEP_G_FORCE = "G_Force";
    public static final String FRAGMENT_TAG_JEEP_PITCH_ROLL = "Pitch_Roll";
    private static final int MSG_REFRESH_GPS_DATA = 4168;
    public static final String TAG = "FragmentJeepOffRoadMain";
    public static final int WHAT_INIT_UI = 0;
    private GPSMonitor_siyi mGPSMonitor;
    private OffRoadModule mModule = new OffRoadModule();
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    private TextView Transfer = null;
    private TextView tvLatitude = null;
    private TextView tvLongitude = null;
    private TextView tvAltitude = null;
    private TextView tvLatitudeUnit = null;
    private TextView tvLongitudeUnit = null;
    private RadioButton ImgESaving = null;
    private RadioButton ImgDyno = null;
    private RadioButton ImgAuto = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurPage = "Drivetrain";
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepOffRoadMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 0) {
                FragmentJeepOffRoadMain fragmentJeepOffRoadMain = FragmentJeepOffRoadMain.this;
                fragmentJeepOffRoadMain.replaceFragment(fragmentJeepOffRoadMain.mCurPage);
            } else {
                if (i != 4096) {
                    return;
                }
                FragmentJeepOffRoadMain.this.OnRefreshXPCarSetInofo();
            }
        }
    };

    @Override // com.szchoiceway.siyi.FragmentJeep, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        registerReceiver();
        GPSMonitors gPSMonitors = new GPSMonitors();
        this.mGPSMonitor = gPSMonitors;
        gPSMonitors.GPSMonitor(getContext());
        this.mHandler.sendEmptyMessageDelayed(4096, 0L);
        this.mInitVar = true;
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        Bundle arguments = getArguments();
        Log.i(str, "bundle = " + arguments);
        if (arguments != null) {
            String string = arguments.getString("FragmentNum");
            Log.i(str, "onResume mPage = " + string);
            if ("Pitch_Roll".equals(string)) {
                this.mCurPage = "Pitch_Roll";
                this.mInitVar = true;
            }
            setArguments(null);
        }
        if (this.mInitVar) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepOffRoadMain.1
                @Override // java.lang.Runnable
                public void run() {
                    FragmentJeepOffRoadMain.this.mHandler.sendEmptyMessage(0);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_jeep_off_road_main_wyd, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.Transfer = (TextView) getActivity().findViewById(R.id.Transfer);
        this.tvLongitude = (TextView) getActivity().findViewById(R.id.tvLatitude);
        this.tvLatitude = (TextView) getActivity().findViewById(R.id.tvLongitude);
        this.tvAltitude = (TextView) getActivity().findViewById(R.id.tvAltitude);
        this.tvLatitudeUnit = (TextView) getActivity().findViewById(R.id.tvLatitudeUnit);
        this.tvLongitudeUnit = (TextView) getActivity().findViewById(R.id.tvLongitudeUnit);
        this.ImgESaving = (RadioButton) view.findViewById(R.id.ImgESaving);
        this.ImgDyno = (RadioButton) view.findViewById(R.id.ImgDyno);
        RadioButton radioButton = (RadioButton) view.findViewById(R.id.ImgAuto);
        this.ImgAuto = radioButton;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
        setImgESaving();
        this.mView = view;
        initViewListener(view);
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.ImgBtnDrivetrain, R.id.ImgBtnAccessory, R.id.ImgBtnPitch, R.id.ImgDashboard, R.id.ImgAuto, R.id.ImgESaving, R.id.ImgDyno, R.id.ImgGForce};
        for (int i = 0; i < 8; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        String str = (String) CacheMemoryUtils.getInstance().get("");
        String str2 = TAG;
        Log.d(str2, "initViewListener: mCurPage1 == " + this.mCurPage);
        Log.d(str2, "initViewListener: mFirstFragment == " + str);
        if (str == null || str.length() <= 0) {
            return;
        }
        if ("Drivetrain".equals(str) || "Accessory Gauges".equals(str) || "Pitch_Roll".equals(str) || "Dashboard".equals(str) || "Auto".equals(str) || "E_Saving".equals(str)) {
            this.mCurPage = str;
            Log.d(str2, "initViewListener: mCurPage2 == " + this.mCurPage);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(MessageEvent message) {
        Log.i(TAG, "onMessageEvent: onMessageEvent == " + message);
        setImgESaving();
    }

    public void setImgESaving() {
        String string = ShareUtil.getString(EventUtils.JEEP4XE_OFF_ON_INFO);
        if (!TextUtils.isEmpty(string)) {
            EventUtils.JEEP4XE_OFF_ON_NUM = Integer.parseInt(string.trim());
        }
        if (EventUtils.JEEP4XE_OFF_ON_NUM == 0) {
            this.ImgESaving.setVisibility(8);
        } else {
            this.ImgESaving.setVisibility(0);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public boolean onBackPressed() {
        Log.i(TAG, "onBackPressed: ");
        this.mCurrentTag = "";
        CacheMemoryUtils.getInstance().put("", this.mCurrentTag);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ImgAuto /* -1609956236 */:
                replaceFragment("Auto");
                break;
            case R.id.ImgBtnAccessory /* -1609956232 */:
                replaceFragment("Accessory Gauges");
                break;
            case R.id.ImgBtnDrivetrain /* -1609956221 */:
                replaceFragment("Drivetrain");
                break;
            case R.id.ImgBtnPitch /* -1609956213 */:
                replaceFragment("Pitch_Roll");
                break;
            case R.id.ImgDashboard /* -1609956197 */:
                replaceFragment("Dashboard");
                break;
            case R.id.ImgDyno /* -1609956193 */:
                replaceFragment(FRAGMENT_TAG_JEEP_DYNO);
                break;
            case R.id.ImgESaving /* -1609956192 */:
                replaceFragment("E_Saving");
                break;
            case R.id.ImgGForce /* -1609956188 */:
                replaceFragment(FRAGMENT_TAG_JEEP_G_FORCE);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        FragmentManager fragmentManager;
        Fragment fragmentJeepDrivetrain;
        if (this.mCurrentPageOld.equals(fragmentTag) || (fragmentManager = getFragmentManager()) == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "Drivetrain":
                fragmentJeepDrivetrain = new FragmentJeepDrivetrain();
                break;
            case "Accessory Gauges":
                fragmentJeepDrivetrain = new FragmentJeepAccessoryGauges_wyd();
                break;
            case "Auto":
                fragmentJeepDrivetrain = new FragmentJeepAuto();
                break;
            case "Dyno":
                fragmentJeepDrivetrain = new FragmentJeepDyno();
                break;
            case "E_Saving":
                fragmentJeepDrivetrain = new FragmentJeepESaving1();
                break;
            case "Dashboard":
                fragmentJeepDrivetrain = new FragmentJeepDashboard();
                break;
            case "G_Force":
                fragmentJeepDrivetrain = new FragmentJeepGForce();
                break;
            case "Pitch_Roll":
                fragmentJeepDrivetrain = new FragmentJeepPitchRoll_wyd();
                break;
            default:
                fragmentJeepDrivetrain = new FragmentJeepDrivetrain();
                break;
        }
        if (fragmentManager.getFragments().size() > 1) {
            fragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage1, fragmentJeepDrivetrain, this.mCurrentTag);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.mCurrentTag = fragmentTag;
        this.mCurrentPageOld = fragmentTag;
        setPageSelected();
        CacheMemoryUtils.getInstance().put("", fragmentTag);
    }

    private void setPageSelected() {
        if (this.mView == null) {
            return;
        }
        HashMap map = new HashMap(7);
        map.put("Drivetrain", Integer.valueOf(R.id.ImgBtnDrivetrain));
        map.put("Accessory Gauges", Integer.valueOf(R.id.ImgBtnAccessory));
        map.put("Pitch_Roll", Integer.valueOf(R.id.ImgBtnPitch));
        map.put("Dashboard", Integer.valueOf(R.id.ImgDashboard));
        map.put("Auto", Integer.valueOf(R.id.ImgAuto));
        map.put("E_Saving", Integer.valueOf(R.id.ImgESaving));
        map.put(FRAGMENT_TAG_JEEP_DYNO, Integer.valueOf(R.id.ImgDyno));
        map.put(FRAGMENT_TAG_JEEP_G_FORCE, Integer.valueOf(R.id.ImgGForce));
        Iterator<Integer> it = this.mBtnIDList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue != -1) {
                View viewFindViewById = this.mView.findViewById(iIntValue);
                if (iIntValue == ((Integer) map.get(this.mCurrentTag)).intValue()) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setSelected(true);
                    }
                } else if (viewFindViewById != null) {
                    viewFindViewById.setSelected(false);
                }
            }
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        this.mApp.getApplicationContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        this.mApp.getApplicationContext().unregisterReceiver(this.mModule);
    }

    class OffRoadModule extends BroadcastReceiver {
        OffRoadModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepOffRoadMain.this.mHandler.sendMessage(FragmentJeepOffRoadMain.this.mHandler.obtainMessage(4096, null));
            }
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        if (this.Transfer != null) {
            if (m_stBasicInfo.Transfer == 0) {
                this.Transfer.setText("N");
                return;
            }
            if (m_stBasicInfo.Transfer == 1) {
                this.Transfer.setText("2H");
                return;
            }
            if (m_stBasicInfo.Transfer == 2) {
                this.Transfer.setText("4L");
                return;
            }
            if (m_stBasicInfo.Transfer == 3) {
                this.Transfer.setText("4H/Auto");
                return;
            }
            if (m_stBasicInfo.Transfer == 4) {
                this.Transfer.setText("4H/Part Time");
                return;
            }
            if (m_stBasicInfo.Transfer == 5) {
                this.Transfer.setText("2L");
            } else if (m_stBasicInfo.Transfer == 6) {
                this.Transfer.setText("4H");
            } else if (m_stBasicInfo.Transfer == 7) {
                this.Transfer.setText("2WD");
            }
        }
    }

    private class GPSMonitors extends GPSMonitor_siyi {
        @Override // com.szchoiceway.view.GPSMonitor_siyi
        public void setGpsBear(float Bear) {
        }

        @Override // com.szchoiceway.view.GPSMonitor_siyi
        public void setGpsSpeed(float Speed) {
        }

        private GPSMonitors() {
        }

        @Override // com.szchoiceway.view.GPSMonitor_siyi
        public void setGpslongitude(float longitude) {
            if (FragmentJeepOffRoadMain.this.tvLongitude != null) {
                if (longitude > 0.0f) {
                    FragmentJeepOffRoadMain.this.tvLongitude.setText(String.format("%d°%d'%d\"", Integer.valueOf((int) longitude), Integer.valueOf(((int) (60.0f * longitude)) % 60), Integer.valueOf(((int) (longitude * 3600.0f)) % 60)));
                    FragmentJeepOffRoadMain.this.tvLatitudeUnit.setText("E");
                } else {
                    float f = -longitude;
                    FragmentJeepOffRoadMain.this.tvLongitude.setText(String.format("%d°%d'%d\"", Integer.valueOf((int) f), Integer.valueOf(((int) (60.0f * f)) % 60), Integer.valueOf(((int) (f * 3600.0f)) % 60)));
                    FragmentJeepOffRoadMain.this.tvLatitudeUnit.setText("W");
                }
            }
        }

        @Override // com.szchoiceway.view.GPSMonitor_siyi
        public void setGpslatitude(float latitude) {
            Log.i("GPSMonitor", "GPSMonitors latitude = " + latitude);
            if (FragmentJeepOffRoadMain.this.tvLatitude != null) {
                if (latitude > 0.0f) {
                    FragmentJeepOffRoadMain.this.tvLatitude.setText(String.format("%d°%d'%d\"", Integer.valueOf((int) latitude), Integer.valueOf(((int) (60.0f * latitude)) % 60), Integer.valueOf(((int) (latitude * 3600.0f)) % 60)));
                    FragmentJeepOffRoadMain.this.tvLongitudeUnit.setText("N");
                } else {
                    float f = -latitude;
                    FragmentJeepOffRoadMain.this.tvLatitude.setText(String.format("%d°%d'%d\"", Integer.valueOf((int) f), Integer.valueOf(((int) (60.0f * f)) % 60), Integer.valueOf(((int) (f * 3600.0f)) % 60)));
                    FragmentJeepOffRoadMain.this.tvLongitudeUnit.setText("S");
                }
            }
        }

        @Override // com.szchoiceway.view.GPSMonitor_siyi
        public void setGpsAltitude(float altitude) {
            if (FragmentJeepOffRoadMain.this.tvAltitude != null) {
                FragmentJeepOffRoadMain.this.tvAltitude.setText(String.format("%.2f ft", Double.valueOf(((double) altitude) * 3.2808d)));
            }
        }
    }
}
