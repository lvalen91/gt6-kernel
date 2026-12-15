package com.szchoiceway.canbus.Jeep;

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
public class FragmentJeepMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_DAQIESET = "DaqieSet";
    public static final String FRAGMENT_TAG_JCUVSET_KW = "JcuvKwSet";
    public static final String FRAGMENT_TAG_JEEPSET = "JeepSet";
    public static final String FRAGMENT_TAG_JEEP_CD = "JeepCD";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String FRAGMENT_TAG_XFY_DAQIESET = "XfyDaqieSet";
    public static final String TAG = "FragmentJeepMain";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurPage = FRAGMENT_TAG_JEEP_CD;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            if (FragmentJeepMain.this.mCarType == 47 || FragmentJeepMain.this.mCarType == 48 || FragmentJeepMain.this.mCarType == 97 || FragmentJeepMain.this.mCarType == 98 || FragmentJeepMain.this.mCarType == 232 || FragmentJeepMain.this.mCarType == 282) {
                if (FragmentJeepMain.this.mLogoType == 210 || FragmentJeepMain.this.mLogoType == 213 || FragmentJeepMain.this.mLogoType == 268 || FragmentJeepMain.this.mLogoType == 273 || FragmentJeepMain.this.mCarType == 232 || FragmentJeepMain.this.mCarType == 282 || (FragmentJeepMain.this.mAirSupplierID == 18 && (FragmentJeepMain.this.mCarType == 97 || FragmentJeepMain.this.mCarType == 98))) {
                    FragmentJeepMain.this.replaceFragment(FragmentJeepMain.FRAGMENT_TAG_DAQIESET);
                    return;
                }
                if (((FragmentJeepMain.this.mCustomerType != 2 || (FragmentJeepMain.this.mUINumber != 71 && FragmentJeepMain.this.mUINumber != 103)) && FragmentJeepMain.this.mCustomerType != 53) || (FragmentJeepMain.this.mLogoType != 98 && FragmentJeepMain.this.mLogoType != 97)) {
                    if (FragmentJeepMain.this.mAirSupplierID != 5 || (FragmentJeepMain.this.mCarType != 97 && FragmentJeepMain.this.mCarType != 98)) {
                        if ((FragmentJeepMain.this.mCustomerType == 4 || FragmentJeepMain.this.mCustomerType == 61) && (FragmentJeepMain.this.mLogoType == 98 || FragmentJeepMain.this.mLogoType == 97 || FragmentJeepMain.this.mLogoType == 261)) {
                            FragmentJeepMain.this.replaceFragment(FragmentJeepMain.FRAGMENT_TAG_DAQIESET);
                            return;
                        } else {
                            FragmentJeepMain fragmentJeepMain = FragmentJeepMain.this;
                            fragmentJeepMain.replaceFragment(fragmentJeepMain.mCurPage);
                            return;
                        }
                    }
                    FragmentJeepMain.this.replaceFragment(FragmentJeepMain.FRAGMENT_TAG_XFY_DAQIESET);
                    return;
                }
                FragmentJeepMain.this.replaceFragment(FragmentJeepMain.FRAGMENT_TAG_DAQIESET);
                return;
            }
            if (FragmentJeepMain.this.mCarType == 287 && FragmentJeepMain.this.mAirSupplierID == 11) {
                FragmentJeepMain.this.replaceFragment(FragmentJeepMain.FRAGMENT_TAG_JCUVSET_KW);
            }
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Jeep.FragmentJeepMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentJeepMain.TAG, "Thread run");
                    String str2 = (String) CacheMemoryUtils.getInstance().get("");
                    Log.d(FragmentJeepMain.TAG, "initViewListener: mCurPage11111 == " + FragmentJeepMain.this.mCurPage);
                    if (str2 != null) {
                        if (str2.length() == 0) {
                            FragmentJeepMain.this.mCurPage = FragmentJeepMain.FRAGMENT_TAG_JEEP_CD;
                        } else {
                            FragmentJeepMain.this.mCurPage = str2;
                        }
                        Log.d(FragmentJeepMain.TAG, "initViewListener: mCurPage22222 == " + FragmentJeepMain.this.mCurPage);
                    }
                    FragmentJeepMain.this.mhandler.sendEmptyMessage(0);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 5 && (this.mCarType == 97 || this.mCarType == 98)) {
            return inflater.inflate(R.layout.fragment_jeep_main_xfy, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_main, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener(view);
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.ImgBtnJeepCD, R.id.ImgBtnDaqieSet, R.id.ImgBtnJeepSet};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        if (this.mCarType == 47 || this.mCarType == 48 || this.mCarType == 97 || this.mCarType == 98 || this.mCarType == 232 || this.mCarType == 282) {
            if (this.mLogoType == 210 || this.mLogoType == 213 || this.mLogoType == 268 || this.mLogoType == 273 || this.mCarType == 232 || this.mCarType == 282 || (this.mAirSupplierID == 18 && (this.mCarType == 97 || this.mCarType == 98))) {
                ShowWgt(R.id.layJeepTitleKey, false);
                return;
            }
            if ((this.mCustomerType == 4 || this.mCustomerType == 61) && (this.mLogoType == 98 || this.mLogoType == 97 || this.mLogoType == 261)) {
                ShowWgt(R.id.layJeepTitleKey, false);
                return;
            }
            int[] iArr2 = {R.id.ImgBtnJeepCD, R.id.ImgBtnDaqieSet};
            for (int i3 = 0; i3 < 2; i3++) {
                View viewFindViewById2 = root.findViewById(iArr2[i3]);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
            }
            return;
        }
        if (this.mCarType == 287) {
            ShowWgt(R.id.layJeepTitleKey, false);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public boolean onBackPressed() {
        Log.i(TAG, "onBackPressed 1111: ");
        this.mCurrentTag = "";
        CacheMemoryUtils.getInstance().put("", this.mCurrentTag);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ImgBtnDaqieSet /* -1609956222 */:
                replaceFragment(FRAGMENT_TAG_DAQIESET);
                break;
            case R.id.ImgBtnJeepCD /* -1609956217 */:
                replaceFragment(FRAGMENT_TAG_JEEP_CD);
                break;
            case R.id.ImgBtnJeepSet /* -1609956216 */:
                replaceFragment("JeepSet");
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Fragment fragmentJeepCD = null;
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "JeepCD":
                fragmentJeepCD = new FragmentJeepCD();
                break;
            case "JeepSet":
                fragmentJeepCD = new FragmentDaqieSet();
                break;
            case "XfyDaqieSet":
                fragmentJeepCD = new FragmentXfyDaqieSet();
                break;
            case "JcuvKwSet":
                fragmentJeepCD = new FragmentKwJcuvSet();
                break;
            case "DaqieSet":
                if (this.mCustomerType == 53 && this.mAirSupplierID == 12 && (this.mLogoType == 212 || this.mLogoType == 211 || this.mLogoType == 97 || this.mLogoType == 98)) {
                    fragmentJeepCD = new com.szchoiceway.siyi.FragmentJeepMain();
                    break;
                } else {
                    fragmentJeepCD = new FragmentDaqieSet();
                    break;
                }
                break;
        }
        if (fragmentJeepCD != null) {
            if (fragmentManager.getFragments().size() > 1) {
                fragmentManager.popBackStackImmediate();
            }
            fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentJeepCD, this.mCurrentTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.mCurrentTag = fragmentTag;
            this.mCurrentPageOld = fragmentTag;
            setPageSelected();
            CacheMemoryUtils.getInstance().put("", fragmentTag);
        }
    }

    private void setPageSelected() {
        if (this.mView == null) {
            return;
        }
        HashMap map = new HashMap(7);
        map.put(FRAGMENT_TAG_JEEP_CD, Integer.valueOf(R.id.ImgBtnJeepCD));
        map.put("JeepSet", Integer.valueOf(R.id.ImgBtnDaqieSet));
        map.put(FRAGMENT_TAG_DAQIESET, Integer.valueOf(R.id.ImgBtnDaqieSet));
        map.put(FRAGMENT_TAG_XFY_DAQIESET, Integer.valueOf(R.id.ImgBtnDaqieSet));
        map.put(FRAGMENT_TAG_JCUVSET_KW, Integer.valueOf(R.id.ImgBtnDaqieSet));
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
