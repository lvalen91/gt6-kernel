package com.szchoiceway.canbus.Bentian;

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
public class FragmentHondaMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_CARAMP = "CarAmp";
    public static final String FRAGMENT_TAG_CARMEDIA = "CarMedia";
    public static final String FRAGMENT_TAG_CARSET = "CarSet";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String TAG = "FragmentHondaMain";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurrentPage = "CarSet";
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentian.FragmentHondaMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentHondaMain fragmentHondaMain = FragmentHondaMain.this;
            fragmentHondaMain.replaceFragment(fragmentHondaMain.mCurrentPage);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Bentian.FragmentHondaMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentHondaMain.TAG, "Thread run");
                    FragmentHondaMain.this.mhandler.sendEmptyMessageDelayed(0, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_honda_main, (ViewGroup) null, false);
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
        int[] iArr = {R.id.btnSiyuCD, R.id.btnCarSet, R.id.ImgBtnAMP};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = view.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        if (this.mCarType == 55 || this.mCarType == 325 || this.mCarType == 326) {
            if (this.mAirSupplierID == 12 && this.mCarType == 55) {
                this.mCurrentPage = "CarSet";
                ShowWgt(R.id.layShowTitle, false);
            } else if (this.mCarType == 325 || this.mCarType == 326) {
                ShowWgt(R.id.ImgBtnAMP, false);
            } else {
                ShowWgt(R.id.layShowTitle, false);
                this.mCurrentPage = FRAGMENT_TAG_CARMEDIA;
            }
        } else if (this.mCarType == 56 || this.mCarType == 86 || this.mCarType == 323 || this.mCarType == 87) {
            this.mCurrentPage = "CarSet";
            ShowWgt(R.id.btnSiyuCD, false);
        } else if (this.mCarType == 337) {
            if (this.mAirSupplierID == 1 || this.mAirSupplierID == 12) {
                this.mCurrentPage = "CarSet";
                ShowWgt(R.id.btnSiyuCD, false);
                Log.i(TAG, "startModeActivity: GUANDAO");
            } else {
                this.mCurrentPage = "CarSet";
                ShowWgt(R.id.btnSiyuCD, false);
                Log.i(TAG, "startModeActivity: GUANDAO1111");
            }
        }
        if (this.mAirSupplierID == 12 || this.mAirSupplierID == 14) {
            ShowWgt(R.id.layShowTitle, false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.ImgBtnAMP) {
            replaceFragment("CarAmp");
        } else if (id == R.id.btnCarSet) {
            replaceFragment("CarSet");
        } else {
            if (id != R.id.btnSiyuCD) {
                return;
            }
            replaceFragment(FRAGMENT_TAG_CARMEDIA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentHondaSiyuMedia;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "CarMedia":
                fragmentHondaSiyuMedia = new FragmentHondaSiyuMedia();
                break;
            case "CarAmp":
                fragmentHondaSiyuMedia = new FragmentHondaSiyuAmp();
                break;
            case "CarSet":
                fragmentHondaSiyuMedia = new FragmentHondaSiyu16Setting();
                break;
            default:
                fragmentHondaSiyuMedia = new FragmentHondaSiyuMedia();
                break;
        }
        if (fragmentManager.getFragments().size() > 1) {
            fragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentHondaSiyuMedia, this.mCurrentTag);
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
        map.put(FRAGMENT_TAG_CARMEDIA, Integer.valueOf(R.id.btnSiyuCD));
        map.put("CarSet", Integer.valueOf(R.id.btnCarSet));
        map.put("CarAmp", Integer.valueOf(R.id.ImgBtnAMP));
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
