package com.szchoiceway.canbus.FengTian;

import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.CacheMemoryUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class FragmentToyotaMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_CARAMP = "CarGongfang";
    public static final String FRAGMENT_TAG_CARSET = "CarSet";
    public static final String FRAGMENT_TAG_CARTPMS = "CarTpms";
    public static final String FRAGMENT_TAG_CAR_LIGHT = "CarLight";
    public static final String FRAGMENT_TAG_CD = "CarCD";
    public static final String FRAGMENT_TAG_CURFUEL = "CurrFuel";
    public static final String FRAGMENT_TAG_FORTUNE_BAOYANG = "CarFortuneBaoyang";
    public static final String FRAGMENT_TAG_HBRID = "CarHbrid";
    public static final String FRAGMENT_TAG_HISFUEL = "HisFuel";
    public static final String FRAGMENT_TAG_INFININTE_SET = "CarInfininteSet";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String FRAGMENT_TAG_SETTING = "BtnSetting";
    public static final String TAG = "FragmentToyotaMain";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurrentPage = FRAGMENT_TAG_CURFUEL;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentToyotaMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentToyotaMain fragmentToyotaMain = FragmentToyotaMain.this;
            fragmentToyotaMain.replaceFragment(fragmentToyotaMain.mCurrentPage);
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

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FengTian.FragmentToyotaMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentToyotaMain.TAG, "Thread run");
                    FragmentToyotaMain.this.mhandler.sendEmptyMessageDelayed(0, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_camry_main, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener(view);
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.BtnCurrFuel, R.id.BtnHisFuel, R.id.BtnCarSet, R.id.BtnCarTpms, R.id.BtnCarGongfang, R.id.BtnSetting, R.id.BtnCarHbrid, R.id.BtnCarCD, R.id.BtnFortuneBaoyang, R.id.BtnCarLight};
        for (int i = 0; i < 10; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        if (this.mCarType == 223 || this.mCarType == 226 || this.mCarType == 227) {
            ShowWgt(R.id.BtnCarSet, false);
            ShowWgt(R.id.BtnCarTpms, false);
            ShowWgt(R.id.BtnCarHbrid, false);
        } else if (this.mAirSupplierID == 17 && (this.mCarType == 73 || this.mCarType == 74 || this.mCarType == 75)) {
            ShowWgt(R.id.BtnCarTpms, false);
            ShowWgt(R.id.BtnCarSet, true);
            ShowWgt(R.id.BtnCarHbrid, false);
        } else if (this.mCarType == 234 || this.mCarType == 233 || this.mCarType == 242 || this.mCarType == 243) {
            ShowWgt(R.id.BtnCarSet, false);
            ShowWgt(R.id.BtnCarTpms, false);
            if (this.mCarType == 242 || this.mCarType == 243) {
                if (this.mAirSupplierID == 17) {
                    ShowWgt(R.id.BtnCarSet, true);
                    ShowWgt(R.id.BtnCarHbrid, false);
                } else {
                    ShowWgt(R.id.BtnCarHbrid, true);
                }
            } else {
                ShowWgt(R.id.BtnCarHbrid, false);
            }
        } else if (this.mCarType == 231 || this.mCarType == 246 || this.mCarType == 267 || (this.mAirSupplierID == 18 && this.mApp.isHorizontal() && (this.mLogoType == 214 || this.mLogoType == 253))) {
            ShowWgt(R.id.BtnCarTpms, false);
            ShowWgt(R.id.BtnCarHbrid, false);
        } else if (this.mLogoType == 167 || this.mCarType == 241 || this.mCarType == 249 || this.mCarType == 252 || this.mCarType == 240 || this.mCarType == 269 || this.mCarType == 272) {
            ShowWgt(R.id.BtnHisFuel, false);
            ShowWgt(R.id.BtnCarSet, false);
            ShowWgt(R.id.BtnCarTpms, false);
            ShowWgt(R.id.BtnCarHbrid, false);
            if (this.mCarType == 269 && this.mCarYear == 0) {
                ShowWgt(R.id.BtnCarCD, false);
            } else {
                ShowWgt(R.id.BtnCarCD, true);
            }
        } else if (this.mCarType == 279) {
            ShowWgt(R.id.BtnHisFuel, false);
            ShowWgt(R.id.BtnCarSet, false);
            ShowWgt(R.id.BtnCarTpms, false);
            ShowWgt(R.id.BtnCarHbrid, false);
            ShowWgt(R.id.BtnCarCD, false);
        } else if (this.mCarType == 164 || this.mCarType == 165 || this.mCarType == 285) {
            ShowWgt(R.id.BtnCurrFuel, false);
            ShowWgt(R.id.BtnHisFuel, false);
            ShowWgt(R.id.BtnCarSet, false);
            ShowWgt(R.id.BtnCarTpms, false);
            ShowWgt(R.id.BtnCarHbrid, false);
            this.mCurrentPage = "CarGongfang";
        } else if (this.mLogoType == 166) {
            ShowWgt(R.id.BtnCurrFuel, false);
            ShowWgt(R.id.BtnHisFuel, false);
            ShowWgt(R.id.BtnCarSet, false);
            ShowWgt(R.id.BtnCarTpms, false);
            ShowWgt(R.id.BtnCarHbrid, false);
            ShowWgt(R.id.BtnCarGongfang, false);
            ShowWgt(R.id.BtnCarCD, true);
            this.mCurrentPage = "CarCD";
        } else if (this.mLogoType == 193 || this.mLogoType == 192) {
            ShowWgt(R.id.BtnFortuneBaoyang, true);
        }
        if ((this.mCustomerType == 13 && this.mAirSupplierID == 1) || this.mAirSupplierID == 18) {
            ShowWgt(R.id.BtnSetting, true);
        }
        if (this.mCarType == 21 || this.mCarType == 23 || this.mCarType == 168 || this.mCarType == 169 || this.mCarType == 80 || this.mCarType == 81) {
            ShowWgt(R.id.BtnCarHbrid, false);
        }
        if ((this.mCarType == 80 || this.mCarType == 81) && this.mCarYear == 0 && this.mAirSupplierID == 18) {
            ShowWgt(R.id.BtnCarSet, false);
        }
        if (this.mAirSupplierID == 8 && (this.mCarType == 202 || this.mCarType == 201 || this.mCarType == 216)) {
            ShowWgt(R.id.BtnCurrFuel, false);
            ShowWgt(R.id.BtnHisFuel, false);
            ShowWgt(R.id.BtnCarSet, false);
            ShowWgt(R.id.BtnCarHbrid, false);
            if (this.mCarType == 216 && this.mCarYear == 0) {
                this.mCurrentPage = "CarTpms";
            } else {
                ShowWgt(R.id.BtnCarLight, true);
                this.mCurrentPage = "CarGongfang";
            }
        } else if (this.mCarType == 31 || this.mCarType == 30) {
            ShowWgt(R.id.layToyotaTitleInfo, false);
            ShowWgt(R.id.line1, false);
            this.mCurrentPage = FRAGMENT_TAG_INFININTE_SET;
            Log.i(TAG, "startModeActivity: infinint");
        }
        String str = (String) CacheMemoryUtils.getInstance().get("currentFrag");
        if (str != null) {
            this.mCurrentPage = str;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        switch (id) {
            case R.id.BtnCarCD /* -1609957360 */:
                replaceFragment("CarCD");
                break;
            case R.id.BtnCarGongfang /* -1609957359 */:
                replaceFragment("CarGongfang");
                break;
            case R.id.BtnCarHbrid /* -1609957358 */:
                replaceFragment(FRAGMENT_TAG_HBRID);
                break;
            case R.id.BtnCarLight /* -1609957357 */:
                replaceFragment(FRAGMENT_TAG_CAR_LIGHT);
                break;
            case R.id.BtnCarSet /* -1609957356 */:
                replaceFragment("CarSet");
                break;
            default:
                switch (id) {
                    case R.id.BtnCarTpms /* -1609957354 */:
                        replaceFragment("CarTpms");
                        break;
                    case R.id.BtnCurrFuel /* -1609957346 */:
                        replaceFragment(FRAGMENT_TAG_CURFUEL);
                        break;
                    case R.id.BtnFortuneBaoyang /* -1609957342 */:
                        replaceFragment(FRAGMENT_TAG_FORTUNE_BAOYANG);
                        break;
                    case R.id.BtnHisFuel /* -1609957326 */:
                        replaceFragment("HisFuel");
                        break;
                    case R.id.BtnSetting /* -1609956361 */:
                        replaceFragment(FRAGMENT_TAG_SETTING);
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentCamryTpms;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "CarTpms":
                fragmentCamryTpms = new FragmentCamryTpms();
                break;
            case "HisFuel":
                if (this.mAirSupplierID == 17 && (this.mCarType == 242 || this.mCarType == 243 || this.mCarType == 73 || this.mCarType == 74 || this.mCarType == 75)) {
                    fragmentCamryTpms = new FragmentAlphaHisFuel();
                    break;
                } else {
                    fragmentCamryTpms = new FragmentHisFuel();
                    break;
                }
                break;
            case "BtnSetting":
                fragmentCamryTpms = new FragmentAirAndCarYear();
                break;
            case "CarInfininteSet":
                fragmentCamryTpms = new FragmentInfiniteSet();
                break;
            case "CarHbrid":
                fragmentCamryTpms = new FragmentCamryHbrid();
                break;
            case "CarLight":
                fragmentCamryTpms = new FragmentFordCarLight();
                break;
            case "CarCD":
                fragmentCamryTpms = new FragmentPradoCD();
                break;
            case "CarGongfang":
                if (this.mAirSupplierID == 17 && (this.mCarType == 242 || this.mCarType == 243 || this.mCarType == 73 || this.mCarType == 74 || this.mCarType == 75)) {
                    fragmentCamryTpms = new FragmentAlphaAmp();
                    break;
                } else {
                    fragmentCamryTpms = new FragmentCamryAmp();
                    break;
                }
                break;
            case "CurrFuel":
                if (this.mAirSupplierID == 17 && (this.mCarType == 242 || this.mCarType == 243 || this.mCarType == 73 || this.mCarType == 74 || this.mCarType == 75)) {
                    fragmentCamryTpms = new FragmentAlphaCurFuel();
                    break;
                } else {
                    fragmentCamryTpms = new FragmentCurFuel();
                    break;
                }
                break;
            case "CarFortuneBaoyang":
                fragmentCamryTpms = new FragmentForTuneBaoyang();
                break;
            case "CarSet":
                if (this.mAirSupplierID == 17 && (this.mCarType == 242 || this.mCarType == 243 || this.mCarType == 73 || this.mCarType == 74 || this.mCarType == 75)) {
                    fragmentCamryTpms = new FragmentAlphaSet();
                    break;
                } else {
                    fragmentCamryTpms = new FragmentCamrySet();
                    break;
                }
                break;
            default:
                fragmentCamryTpms = new FragmentCurFuel();
                break;
        }
        if (fragmentManager.getFragments().size() > 1) {
            fragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentCamryTpms, this.mCurrentTag);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.mCurrentTag = fragmentTag;
        this.mCurrentPageOld = fragmentTag;
        setPageSelected();
        CacheMemoryUtils.getInstance().put("currentFrag", fragmentTag);
    }

    private void setPageSelected() {
        if (this.mView == null) {
            return;
        }
        HashMap map = new HashMap(7);
        map.put(FRAGMENT_TAG_CURFUEL, Integer.valueOf(R.id.BtnCurrFuel));
        map.put("HisFuel", Integer.valueOf(R.id.BtnHisFuel));
        map.put("CarSet", Integer.valueOf(R.id.BtnCarSet));
        map.put("CarTpms", Integer.valueOf(R.id.BtnCarTpms));
        map.put("CarGongfang", Integer.valueOf(R.id.BtnCarGongfang));
        map.put(FRAGMENT_TAG_SETTING, Integer.valueOf(R.id.BtnSetting));
        map.put(FRAGMENT_TAG_HBRID, Integer.valueOf(R.id.BtnCarHbrid));
        map.put("CarCD", Integer.valueOf(R.id.BtnCarCD));
        map.put(FRAGMENT_TAG_FORTUNE_BAOYANG, Integer.valueOf(R.id.BtnFortuneBaoyang));
        map.put(FRAGMENT_TAG_CAR_LIGHT, Integer.valueOf(R.id.BtnCarLight));
        map.put(FRAGMENT_TAG_INFININTE_SET, Integer.valueOf(R.id.BtnSetting));
        Iterator<Integer> it = this.mBtnIDList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue != -1) {
                View viewFindViewById = this.mView.findViewById(iIntValue);
                if (iIntValue != ((Integer) map.get(this.mCurrentTag)).intValue()) {
                    TypedValue typedValue = new TypedValue();
                    getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
                    TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(typedValue.resourceId, new int[]{android.R.attr.selectableItemBackground});
                    if (viewFindViewById != null) {
                        viewFindViewById.setBackground(typedArrayObtainStyledAttributes.getDrawable(0));
                    }
                    typedArrayObtainStyledAttributes.recycle();
                } else if (viewFindViewById != null) {
                    viewFindViewById.setBackgroundResource(R.drawable.btn_select_color_bg);
                }
            }
        }
    }

    private void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        View view = this.mView;
        if (view == null || (viewFindViewById = view.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        String str = TAG;
        Log.d(str, "onConfigurationChanged" + newConfig);
        Log.d(str, "onConfigurationChanged(). uiMode = " + newConfig.uiMode);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
        }
    }
}
