package com.szchoiceway.canbus.FocusCanbus;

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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFocusMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_CARSET = "CarSet";
    public static final String FRAGMENT_TAG_CARSYNC = "CarSync";
    public static final String FRAGMENT_TAG_F150CARSET = "F150CarAmp";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String TAG = "FragmentFocusMain";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurrentPage = FRAGMENT_TAG_CARSYNC;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFocusMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentFocusMain fragmentFocusMain = FragmentFocusMain.this;
            fragmentFocusMain.replaceFragment(fragmentFocusMain.mCurrentPage);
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
        Bundle arguments = getArguments();
        Log.i(str, "bundle = " + arguments);
        if (arguments != null) {
            String string = arguments.getString("FragmentNum");
            Log.i(str, "onResume mPage = " + string);
            if ("FOCUS_SYNC".equals(string)) {
                this.mCurrentPage = FRAGMENT_TAG_CARSYNC;
                this.mInitVar = true;
            }
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentFocusMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentFocusMain.TAG, "Thread run");
                    FragmentFocusMain.this.mhandler.sendEmptyMessageDelayed(0, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_focus_main, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener(view);
    }

    private void initViewListener(View view) {
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.ImgbtnSync, R.id.ImgSYNCSetting};
        for (int i = 0; i < 2; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = view.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mCurrentPage = FRAGMENT_TAG_CARSYNC;
        if (this.mAirSupplierID == 12 && this.mCarYear == 1 && this.mCarType == 11) {
            ShowWgt(R.id.layShowTitle, false);
            this.mCurrentPage = "CarSet";
        }
        if (this.mAirSupplierID == 17 && (this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 163)) {
            View viewFindViewById2 = view.findViewById(R.id.ImgImgSYNCMedia);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            if (this.mCarType == 46) {
                ShowWgt(R.id.layShowTitle, false);
                this.mCurrentPage = "CarSet";
            }
        }
        if (this.mAirSupplierID == 12 && (this.mCarType == 90 || this.mCarType == 91 || this.mCarType == 238 || this.mCarType == 237 || this.mCarType == 201 || this.mCarType == 202)) {
            View viewFindViewById3 = view.findViewById(R.id.ImgSYNCSetting);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(8);
            }
            ShowWgt(R.id.layShowTitle, false);
        }
        if (this.mAirSupplierID == 4 || this.mAirSupplierID == 12) {
            if (this.mCarType == 162 || this.mCarType == 161 || this.mCarType == 3 || this.mCarType == 4 || this.mCarType == 238 || this.mCarType == 237 || this.mCarType == 90 || this.mCarType == 91 || this.mCarType == 184 || this.mCarType == 185 || this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 291 || this.mCarType == 208 || this.mCarType == 209) {
                ShowWgt(R.id.layShowTitle, false);
                this.mCurrentPage = FRAGMENT_TAG_F150CARSET;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.ImgSYNCSetting) {
            replaceFragment("CarSet");
        } else {
            if (id != R.id.ImgbtnSync) {
                return;
            }
            replaceFragment(FRAGMENT_TAG_CARSYNC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentFocusSync;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "CarSync":
                fragmentFocusSync = new FragmentFocusSync();
                break;
            case "F150CarAmp":
                fragmentFocusSync = new FragmentFordF150Set();
                break;
            case "CarSet":
                if (this.mAirSupplierID == 17 && (this.mCarType == 45 || this.mCarType == 46 || this.mCarType == 163)) {
                    fragmentFocusSync = new FragmentLZYemaSet();
                    break;
                } else {
                    if (this.mAirSupplierID == 12 && (this.mCarType == 184 || this.mCarType == 185)) {
                        fragmentFocusSync = new FragmentFordXPSet();
                    } else {
                        fragmentFocusSync = new FragmentFocusSet();
                    }
                    break;
                }
                break;
            default:
                fragmentFocusSync = new FragmentFocusSet();
                break;
        }
        if (fragmentManager.getFragments().size() > 1) {
            fragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentFocusSync, this.mCurrentTag);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        this.mCurrentTag = fragmentTag;
        this.mCurrentPageOld = fragmentTag;
        setPageSelected();
    }

    private void setPageSelected() {
        if (this.mView == null) {
            return;
        }
        HashMap map = new HashMap(7);
        map.put(FRAGMENT_TAG_CARSYNC, Integer.valueOf(R.id.ImgbtnSync));
        map.put("CarSet", Integer.valueOf(R.id.ImgSYNCSetting));
        map.put(FRAGMENT_TAG_F150CARSET, Integer.valueOf(R.id.ImgSYNCSetting));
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
