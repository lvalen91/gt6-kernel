package com.szchoiceway.canbus.BENZ;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.Bentley.FragmentBentleyCD;
import com.szchoiceway.canbus.FengTian.FragmentToyotaMainHorizontal;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.CacheMemoryUtils;
import com.szchoiceway.view.SelectStateTextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLandRoverMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_4x4INFO = "4x4iInfo";
    public static final String FRAGMENT_TAG_AirFanMode = "AirFanMode";
    public static final String FRAGMENT_TAG_AirSeat = "AirSeat";
    public static final String FRAGMENT_TAG_DRIVING_STYLE = "DrivingStyle";
    public static final String FRAGMENT_TAG_ENERGY = "Energy";
    public static final String FRAGMENT_TAG_HISFUEL = "HisFuel";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String FRAGMENT_TAG_MASSAGE = "Massage";
    private static final String FRAGMENT_TAG_WHEEL_RULER = "wheelRuler";
    public static final String FRAGMENT_TAG_WadeSense = "WadeSense";
    public static final String TAG = "FragmentLandRoverMain";
    public static final int WHAT_INIT_UI = 0;
    private String mFragmentNum;
    private int selectId;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurPage = FRAGMENT_TAG_DRIVING_STYLE;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            if (FragmentLandRoverMain.this.mView != null) {
                View viewFindViewById = FragmentLandRoverMain.this.mView.findViewById(R.id.layDriveInfo);
                View viewFindViewById2 = FragmentLandRoverMain.this.mView.findViewById(R.id.lay4x4iInfo);
                View viewFindViewById3 = FragmentLandRoverMain.this.mView.findViewById(R.id.laychairInfo);
                if (FragmentLandRoverMain.FRAGMENT_TAG_DRIVING_STYLE.equals(FragmentLandRoverMain.this.mCurPage) || FragmentLandRoverMain.FRAGMENT_TAG_ENERGY.equals(FragmentLandRoverMain.this.mCurPage) || "HisFuel".equals(FragmentLandRoverMain.this.mCurPage)) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(0);
                    }
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(8);
                    }
                } else if (FragmentLandRoverMain.FRAGMENT_TAG_MASSAGE.equals(FragmentLandRoverMain.this.mCurPage) || FragmentLandRoverMain.FRAGMENT_TAG_AirSeat.equals(FragmentLandRoverMain.this.mCurPage)) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(8);
                    }
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(0);
                    }
                } else {
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(8);
                    }
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(0);
                    }
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(8);
                    }
                }
                if (FragmentLandRoverMain.FRAGMENT_TAG_AirFanMode.equals(FragmentLandRoverMain.this.mCurPage)) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setVisibility(8);
                    }
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                    if (viewFindViewById3 != null) {
                        viewFindViewById3.setVisibility(8);
                    }
                }
            }
            FragmentLandRoverMain fragmentLandRoverMain = FragmentLandRoverMain.this;
            fragmentLandRoverMain.replaceFragment(fragmentLandRoverMain.mCurPage);
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initData();
    }

    private void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("FragmentNum");
            if (string == null) {
                string = (String) CacheMemoryUtils.getInstance().get("FragmentNum");
            } else {
                CacheMemoryUtils.getInstance().put("FragmentNum", string);
            }
            this.mFragmentNum = string;
            getCurrPage(string);
            this.mInitVar = true;
        }
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.FragmentLandRoverMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentLandRoverMain.TAG, "Thread run");
                    FragmentLandRoverMain.this.mhandler.sendEmptyMessage(0);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    public String getCurrPage(String mPage) {
        Log.i(TAG, "onResume mPage = " + mPage);
        if (FragmentToyotaMainHorizontal.LandRover_Driving_Style.equals(mPage)) {
            this.mCurPage = FRAGMENT_TAG_DRIVING_STYLE;
        } else if (FragmentToyotaMainHorizontal.FRAGMENT_Energy.equals(mPage)) {
            this.mCurPage = FRAGMENT_TAG_ENERGY;
        } else if ("LandRover_4x4iInfo".equals(mPage)) {
            this.mCurPage = FRAGMENT_TAG_4x4INFO;
        } else if ("LandRover_Wade_sensor".equals(mPage)) {
            this.mCurPage = FRAGMENT_TAG_WadeSense;
        } else if (FragmentToyotaMainHorizontal.FRAGMENT_AIR_FANMODE.equals(mPage)) {
            this.mCurPage = FRAGMENT_TAG_AirFanMode;
        } else if ("LandRover_AirSeat".equals(mPage)) {
            this.mCurPage = FRAGMENT_TAG_AirSeat;
        } else if ("LandRover_Massage".equals(mPage)) {
            this.mCurPage = FRAGMENT_TAG_MASSAGE;
        } else if ("LandRover_WHEEL_RULER".equals(mPage)) {
            this.mCurPage = FRAGMENT_TAG_WHEEL_RULER;
        } else if ("LandRover_history".equals(mPage)) {
            this.mCurPage = "HisFuel";
        } else {
            this.mCurPage = FRAGMENT_TAG_DRIVING_STYLE;
        }
        return this.mCurPage;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_landrover_main, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener(view);
    }

    private void initViewListener(View root) {
        if (root == null) {
            return;
        }
        int[] iArr = {R.id.btnDrivingStyle, R.id.btnEnergy, R.id.btnFuelTips, R.id.btnHistoryRecord, R.id.btn4x4iInfo, R.id.btnWadeSense, R.id.btnAllTerrainInfo, R.id.btnAllTerrainSetting, R.id.btnChairSetting, R.id.btnChairMassageSetting, R.id.btnWheelRuler};
        for (int i = 0; i < 11; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        this.selectId = v.getId();
        switch (v.getId()) {
            case R.id.btn4x4iInfo /* -1609955066 */:
                this.mCurPage = FRAGMENT_TAG_4x4INFO;
                replaceFragment(FRAGMENT_TAG_4x4INFO);
                break;
            case R.id.btnChairMassageSetting /* -1609954985 */:
                this.mCurPage = FRAGMENT_TAG_MASSAGE;
                replaceFragment(FRAGMENT_TAG_MASSAGE);
                break;
            case R.id.btnChairSetting /* -1609954984 */:
                this.mCurPage = FRAGMENT_TAG_AirSeat;
                replaceFragment(FRAGMENT_TAG_AirSeat);
                break;
            case R.id.btnDrivingStyle /* -1609954844 */:
                this.mCurPage = FRAGMENT_TAG_DRIVING_STYLE;
                replaceFragment(FRAGMENT_TAG_DRIVING_STYLE);
                break;
            case R.id.btnEnergy /* -1609954836 */:
                this.mCurPage = FRAGMENT_TAG_ENERGY;
                replaceFragment(FRAGMENT_TAG_ENERGY);
                break;
            case R.id.btnHistoryRecord /* -1609954777 */:
                this.mCurPage = "HisFuel";
                replaceFragment("HisFuel");
                break;
            case R.id.btnWadeSense /* -1609954379 */:
                this.mCurPage = FRAGMENT_TAG_WadeSense;
                replaceFragment(FRAGMENT_TAG_WadeSense);
                break;
            case R.id.btnWheelRuler /* -1609954375 */:
                this.mCurPage = FRAGMENT_TAG_WHEEL_RULER;
                replaceFragment(FRAGMENT_TAG_WHEEL_RULER);
                break;
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Object objRemove = CacheMemoryUtils.getInstance().remove("cacheFlag");
        if ((objRemove == null || !(objRemove instanceof Boolean)) ? false : ((Boolean) objRemove).booleanValue()) {
            initData();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        CacheMemoryUtils.getInstance().put("FragmentNum", this.mFragmentNum);
        CacheMemoryUtils.getInstance().put("cacheFlag", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentLandRoverMagDirection;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "Massage":
                fragmentLandRoverMagDirection = new FragmentLandRoverMagDirection();
                this.mFragmentNum = "LandRover_Massage";
                break;
            case "HisFuel":
                fragmentLandRoverMagDirection = new FragmentLandRoverHisFuel();
                this.mFragmentNum = "LandRover_history";
                break;
            case "DrivingStyle":
                fragmentLandRoverMagDirection = new FragmentLandRoverDriveMode();
                this.mFragmentNum = FragmentToyotaMainHorizontal.LandRover_Driving_Style;
                break;
            case "WadeSense":
                fragmentLandRoverMagDirection = new FragmentLandRoverWadeSense();
                this.mFragmentNum = "LandRover_Wade_sensor";
                break;
            case "AirSeat":
                fragmentLandRoverMagDirection = new FragmentLandRoverCarAirSeat();
                this.mFragmentNum = "LandRover_AirSeat";
                break;
            case "AirFanMode":
                fragmentLandRoverMagDirection = new FragmentLandRoverCarAirFanMode();
                this.mFragmentNum = FragmentToyotaMainHorizontal.FRAGMENT_AIR_FANMODE;
                break;
            case "4x4iInfo":
                fragmentLandRoverMagDirection = new FragmentLandRoverNew4x4Info();
                this.mFragmentNum = "LandRover_4x4iInfo";
                break;
            case "wheelRuler":
                fragmentLandRoverMagDirection = new FragmentLandRover4x4Info();
                this.mFragmentNum = "LandRover_WHEEL_RULER";
                break;
            case "Energy":
                fragmentLandRoverMagDirection = new FragmentLandRoverEnergyMain();
                this.mFragmentNum = FragmentToyotaMainHorizontal.FRAGMENT_Energy;
                break;
            default:
                fragmentLandRoverMagDirection = new FragmentBentleyCD();
                break;
        }
        if (childFragmentManager.getFragments().size() > 1) {
            childFragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentLandRoverMagDirection, this.mCurrentTag);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.mCurrentTag = fragmentTag;
        this.mCurrentPageOld = fragmentTag;
        setPageSelected();
        CacheMemoryUtils.getInstance().put("FragmentNum", this.mFragmentNum);
        Log.i(TAG, "replaceFragment: FragmentNum=" + this.mFragmentNum);
    }

    private void setPageSelected() {
        if (this.mView == null || FRAGMENT_TAG_AirFanMode.equals(this.mCurrentTag)) {
            return;
        }
        HashMap map = new HashMap(7);
        map.put(FRAGMENT_TAG_DRIVING_STYLE, Integer.valueOf(R.id.btnDrivingStyle));
        map.put(FRAGMENT_TAG_ENERGY, Integer.valueOf(R.id.btnEnergy));
        map.put("HisFuel", Integer.valueOf(R.id.btnHistoryRecord));
        map.put(FRAGMENT_TAG_4x4INFO, Integer.valueOf(R.id.btn4x4iInfo));
        map.put(FRAGMENT_TAG_WadeSense, Integer.valueOf(R.id.btnWadeSense));
        map.put(FRAGMENT_TAG_MASSAGE, Integer.valueOf(R.id.btnChairMassageSetting));
        map.put(FRAGMENT_TAG_AirSeat, Integer.valueOf(R.id.btnChairSetting));
        map.put(FRAGMENT_TAG_WHEEL_RULER, Integer.valueOf(R.id.btnWheelRuler));
        Iterator<Integer> it = this.mBtnIDList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue != -1) {
                SelectStateTextView selectStateTextView = (SelectStateTextView) this.mView.findViewById(iIntValue);
                if (iIntValue == ((Integer) map.get(this.mCurrentTag)).intValue()) {
                    if (selectStateTextView != null) {
                        selectStateTextView.setSelected(true);
                    }
                } else if (selectStateTextView != null) {
                    selectStateTextView.setSelected(false);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mhandler.removeCallbacksAndMessages(null);
    }
}
