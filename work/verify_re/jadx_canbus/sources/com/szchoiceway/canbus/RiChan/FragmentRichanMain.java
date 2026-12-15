package com.szchoiceway.canbus.RiChan;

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
public class FragmentRichanMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_CARAMP = "CarGongfang";
    public static final String FRAGMENT_TAG_CARSET = "CarSet";
    public static final String FRAGMENT_TAG_CARTPMS = "CarTpms";
    public static final String FRAGMENT_TAG_FUEL = "Fuel";
    public static final String FRAGMENT_TAG_HEADINFO = "HeadrestInfo";
    public static final String FRAGMENT_TAG_HEADSET = "HeadrestSet";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String TAG = "FragmentRichanMain";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurPage = FRAGMENT_TAG_FUEL;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentRichanMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentRichanMain fragmentRichanMain = FragmentRichanMain.this;
            fragmentRichanMain.replaceFragment(fragmentRichanMain.mCurPage);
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
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.RiChan.FragmentRichanMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentRichanMain.TAG, "Thread run");
                    FragmentRichanMain.this.mhandler.sendEmptyMessageDelayed(0, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 11 && this.mLogoType == 338) {
            return inflater.inflate(R.layout.fragment_richan_gtr_main, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_richan_tule_main, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener(view);
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.ImgBtnFule, R.id.ImgBtnConsole, R.id.ImgBtnTPMS, R.id.ImgBtnAMP, R.id.btnHeadrestSet, R.id.btnHeadrestShow};
        for (int i = 0; i < 6; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        if (this.mAirSupplierID != 2 && this.mCarType == 178) {
            int[] iArr2 = {R.id.ImgBtnTPMS, R.id.ImgBtnFule};
            for (int i3 = 0; i3 < 2; i3++) {
                View viewFindViewById2 = root.findViewById(iArr2[i3]);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
            }
        }
        View viewFindViewById3 = root.findViewById(R.id.reCurfuel);
        if (this.mAirSupplierID == 1 && this.mCarType == 178 && viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
        }
        if (this.mAirSupplierID == 18 && (this.mCarType == 265 || this.mCarType == 271 || this.mCarType == 276 || this.mCarType == 41)) {
            int[] iArr3 = {R.id.ImgBtnTPMS, R.id.ImgBtnAMP, R.id.ImgBtnConsole, R.id.ImgBtnFule};
            for (int i4 = 0; i4 < 4; i4++) {
                View viewFindViewById4 = root.findViewById(iArr3[i4]);
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setVisibility(0);
                }
            }
        }
        if (this.mAirSupplierID == 18 && (this.mCarType == 271 || this.mCarType == 276 || this.mCarType == 41)) {
            int[] iArr4 = {R.id.ImgBtnConsole};
            for (int i5 = 0; i5 < 1; i5++) {
                View viewFindViewById5 = root.findViewById(iArr4[i5]);
                if (this.mLogoType == 179) {
                    if (viewFindViewById5 != null) {
                        viewFindViewById5.setVisibility(0);
                    }
                } else if (viewFindViewById5 != null) {
                    viewFindViewById5.setVisibility(8);
                }
            }
        }
        if (this.mAirSupplierID == 23) {
            int[] iArr5 = {R.id.ImgBtnTPMS, R.id.ImgBtnAMP, R.id.ImgBtnConsole, R.id.ImgBtnFule};
            for (int i6 = 0; i6 < 4; i6++) {
                View viewFindViewById6 = root.findViewById(iArr5[i6]);
                if (viewFindViewById6 != null) {
                    viewFindViewById6.setVisibility(0);
                }
            }
        }
        if (this.mCarType == 179) {
            int[] iArr6 = {R.id.ImgBtnTPMS, R.id.ImgBtnAMP, R.id.ImgBtnConsole, R.id.ImgBtnFule, R.id.btnHeadrestSet, R.id.btnHeadrestShow};
            for (int i7 = 0; i7 < 6; i7++) {
                View viewFindViewById7 = root.findViewById(iArr6[i7]);
                if (this.mAirSupplierID == 11 && this.mLogoType == 338) {
                    if (this.mAirSupplierID == 5 || i7 != 6) {
                        if (viewFindViewById7 != null) {
                            viewFindViewById7.setVisibility(0);
                        }
                    } else if (viewFindViewById7 != null) {
                        viewFindViewById7.setVisibility(8);
                    }
                } else if (this.mAirSupplierID == 5 || i7 != 5) {
                    if (viewFindViewById7 != null) {
                        viewFindViewById7.setVisibility(0);
                    }
                } else if (viewFindViewById7 != null) {
                    viewFindViewById7.setVisibility(8);
                }
            }
        }
        if (this.mAirSupplierID == 0 && this.mCustomerType == 5 && (this.mCarType == 179 || this.mCarType == 178)) {
            int[] iArr7 = {R.id.ImgBtnAMP, R.id.btnHeadrestSet, R.id.btnHeadrestShow};
            for (int i8 = 0; i8 < 3; i8++) {
                View viewFindViewById8 = root.findViewById(iArr7[i8]);
                if (viewFindViewById8 != null) {
                    viewFindViewById8.setVisibility(8);
                }
            }
        }
        if (this.mAirSupplierID == 14 && (this.mCarType == 28 || this.mCarType == 29)) {
            this.mCurPage = "CarSet";
            int[] iArr8 = {R.id.ImgBtnConsole};
            for (int i9 = 0; i9 < 1; i9++) {
                View viewFindViewById9 = root.findViewById(iArr8[i9]);
                if (viewFindViewById9 != null) {
                    viewFindViewById9.setVisibility(0);
                }
            }
        }
        String str = (String) CacheMemoryUtils.getInstance().get("currentFrag");
        if (str != null) {
            this.mCurPage = str;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ImgBtnAMP /* -1609956233 */:
                replaceFragment("CarGongfang");
                break;
            case R.id.ImgBtnConsole /* -1609956224 */:
                replaceFragment("CarSet");
                break;
            case R.id.ImgBtnFule /* -1609956218 */:
                replaceFragment(FRAGMENT_TAG_FUEL);
                break;
            case R.id.ImgBtnTPMS /* -1609956211 */:
                replaceFragment("CarTpms");
                break;
            case R.id.btnHeadrestSet /* -1609954783 */:
                replaceFragment("HeadrestSet");
                break;
            case R.id.btnHeadrestShow /* -1609954782 */:
                replaceFragment(FRAGMENT_TAG_HEADINFO);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentTuleTpms;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "CarTpms":
                if (this.mAirSupplierID == 0 && this.mCustomerType == 5 && (this.mCarType == 179 || this.mCarType == 178)) {
                    fragmentTuleTpms = new FragmentXHTuleTpms();
                    break;
                } else {
                    fragmentTuleTpms = new FragmentTuleTpms();
                    break;
                }
                break;
            case "Fuel":
                if (this.mAirSupplierID == 0 && this.mCustomerType == 5 && (this.mCarType == 179 || this.mCarType == 178)) {
                    fragmentTuleTpms = new FragmentXHTuleFuel();
                    break;
                } else {
                    fragmentTuleTpms = new FragmentTuleFuel();
                    break;
                }
                break;
            case "CarGongfang":
                if ((this.mAirSupplierID == 18 && (this.mCarType == 265 || this.mCarType == 271 || this.mCarType == 276 || this.mCarType == 41)) || this.mAirSupplierID == 23) {
                    fragmentTuleTpms = new FragmentInfiniteESQAMP();
                    break;
                } else {
                    if (this.mAirSupplierID == 0 && this.mCustomerType == 5 && (this.mCarType == 179 || this.mCarType == 178)) {
                        fragmentTuleTpms = new FragmentXHTuleAmp();
                    } else {
                        fragmentTuleTpms = new FragmentTuleAmp();
                    }
                    break;
                }
                break;
            case "HeadrestSet":
                fragmentTuleTpms = new FragmentTuleHeadRestSet();
                break;
            case "HeadrestInfo":
                if (this.mAirSupplierID == 11 && this.mLogoType == 338) {
                    fragmentTuleTpms = new FragmentGtrDashboard();
                    break;
                } else {
                    fragmentTuleTpms = new FragmentTuleRearDisplay();
                    break;
                }
                break;
            case "CarSet":
                if ((this.mAirSupplierID == 18 && (this.mCarType == 265 || this.mCarType == 271 || this.mCarType == 276 || this.mCarType == 41)) || this.mAirSupplierID == 23) {
                    fragmentTuleTpms = new FragmentInfiniteESQConsole();
                    break;
                } else {
                    if (this.mAirSupplierID == 0 && this.mCustomerType == 5 && (this.mCarType == 179 || this.mCarType == 178)) {
                        fragmentTuleTpms = new FragmentXHTuleSet();
                    } else {
                        fragmentTuleTpms = new FragmentTuleSet();
                    }
                    break;
                }
                break;
            default:
                fragmentTuleTpms = new FragmentTuleFuel();
                break;
        }
        if (fragmentManager.getFragments().size() > 1) {
            fragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentTuleTpms, this.mCurrentTag);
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
        map.put(FRAGMENT_TAG_FUEL, Integer.valueOf(R.id.ImgBtnFule));
        map.put("CarSet", Integer.valueOf(R.id.ImgBtnConsole));
        map.put("CarTpms", Integer.valueOf(R.id.ImgBtnTPMS));
        map.put("CarGongfang", Integer.valueOf(R.id.ImgBtnAMP));
        map.put("HeadrestSet", Integer.valueOf(R.id.btnHeadrestSet));
        map.put(FRAGMENT_TAG_HEADINFO, Integer.valueOf(R.id.btnHeadrestShow));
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
