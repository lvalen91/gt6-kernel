package com.szchoiceway.canbus.SanLing;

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
import com.szchoiceway.canbus.FengTian.FragmentCamryAmp;
import com.szchoiceway.canbus.FengTian.FragmentCurFuel;
import com.szchoiceway.canbus.FengTian.FragmentPajieluoAmp;
import com.szchoiceway.canbus.FengTian.FragmentPajieluoTpms;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class FragmentSanlingMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_CARAMP = "CarAmp";
    public static final String FRAGMENT_TAG_CARSET = "CarSet";
    public static final String FRAGMENT_TAG_CURFUEL = "CarCurFuel";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String FRAGMENT_TAG_TD_CARAMP = "CarSet_td";
    public static final String FRAGMENT_TAG_TPMS = "CarTpms";
    public static final String TAG = "FragmentSanlingMain";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurrentPage = "CarAmp";
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.SanLing.FragmentSanlingMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentSanlingMain fragmentSanlingMain = FragmentSanlingMain.this;
            fragmentSanlingMain.replaceFragment(fragmentSanlingMain.mCurrentPage);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.SanLing.FragmentSanlingMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentSanlingMain.TAG, "Thread run");
                    FragmentSanlingMain.this.mhandler.sendEmptyMessageDelayed(0, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_sanling_main, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener(view);
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.ImgBtnAMP, R.id.btnOulandeSetting, R.id.btnPaJieluoFuel, R.id.btnPaJieluoTpms};
        for (int i = 0; i < 4; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        if (this.mCarType == 126 || this.mCarType == 127 || this.mCarType == 198) {
            if (this.mAirSupplierID == 8) {
                ShowWgt(R.id.layShowTitle, true);
                ShowWgt(R.id.btnOulandeSetting, false);
                ShowWgt(R.id.btnPaJieluoFuel, true);
                ShowWgt(R.id.btnPaJieluoTpms, false);
            } else if (this.mAirSupplierID == 5 || this.mAirSupplierID == 12) {
                if (this.mLogoType == 199) {
                    ShowWgt(R.id.layShowTitle, true);
                    ShowWgt(R.id.btnOulandeSetting, false);
                    ShowWgt(R.id.btnPaJieluoTpms, true);
                } else if (this.mLogoType != 198) {
                    ShowWgt(R.id.layShowTitle, false);
                }
            } else {
                ShowWgt(R.id.layShowTitle, false);
            }
        } else if (this.mAirSupplierID == 12) {
            if (this.mCarType == 145 || this.mCarType == 146 || this.mCarType == 264) {
                ShowWgt(R.id.layShowTitle, true);
            }
        } else {
            ShowWgt(R.id.layShowTitle, false);
        }
        if (this.mAirSupplierID == 18) {
            if (this.mCarType == 126 || this.mCarType == 127) {
                this.mCurrentPage = FRAGMENT_TAG_TD_CARAMP;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ImgBtnAMP /* -1609956233 */:
                replaceFragment("CarAmp");
                break;
            case R.id.btnOulandeSetting /* -1609954641 */:
                replaceFragment("CarSet");
                break;
            case R.id.btnPaJieluoFuel /* -1609954638 */:
                if (this.mAirSupplierID == 8) {
                    replaceFragment(FRAGMENT_TAG_CURFUEL);
                }
                break;
            case R.id.btnPaJieluoTpms /* -1609954637 */:
                replaceFragment("CarTpms");
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentPajieluoTpms;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "CarTpms":
                fragmentPajieluoTpms = new FragmentPajieluoTpms();
                break;
            case "CarCurFuel":
                fragmentPajieluoTpms = new FragmentCurFuel();
                break;
            case "CarSet_td":
                fragmentPajieluoTpms = new FragmentSanlingTdAmp();
                break;
            case "CarAmp":
                if (this.mAirSupplierID == 8 && (this.mCarType == 127 || this.mCarType == 198 || this.mCarType == 126)) {
                    fragmentPajieluoTpms = new FragmentCamryAmp();
                    break;
                } else {
                    if ((this.mAirSupplierID == 5 || this.mAirSupplierID == 12) && (this.mCarType == 127 || this.mCarType == 198 || this.mCarType == 126)) {
                        fragmentPajieluoTpms = new FragmentPajieluoAmp();
                    } else {
                        fragmentPajieluoTpms = new FragmentSanlingAmp();
                    }
                    break;
                }
                break;
            case "CarSet":
                fragmentPajieluoTpms = new FragmentSanlingSet();
                break;
            default:
                fragmentPajieluoTpms = new FragmentSanlingAmp();
                break;
        }
        if (fragmentManager.getFragments().size() > 1) {
            fragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentPajieluoTpms, this.mCurrentTag);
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
        map.put("CarAmp", Integer.valueOf(R.id.ImgBtnAMP));
        map.put("CarSet", Integer.valueOf(R.id.btnOulandeSetting));
        map.put(FRAGMENT_TAG_TD_CARAMP, Integer.valueOf(R.id.ImgBtnAMP));
        map.put(FRAGMENT_TAG_CURFUEL, Integer.valueOf(R.id.btnPaJieluoFuel));
        map.put("CarTpms", Integer.valueOf(R.id.btnPaJieluoTpms));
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
