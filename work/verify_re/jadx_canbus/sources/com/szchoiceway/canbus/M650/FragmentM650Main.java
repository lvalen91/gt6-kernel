package com.szchoiceway.canbus.M650;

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
public class FragmentM650Main extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_F150_AMP = "F150Amp";
    public static final String FRAGMENT_TAG_GMC_AMP = "GMCAmp";
    public static final String FRAGMENT_TAG_M650_OIL = "M650Oil";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String TAG = "FragmentM650Main";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurrentPage = FRAGMENT_TAG_M650_OIL;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.M650.FragmentM650Main.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentM650Main fragmentM650Main = FragmentM650Main.this;
            fragmentM650Main.replaceFragment(fragmentM650Main.mCurrentPage);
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.M650.FragmentM650Main.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentM650Main.TAG, "Thread run");
                    FragmentM650Main.this.mhandler.sendEmptyMessageDelayed(0, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_m650_main, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener(view);
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.ImgBtnAMP, R.id.btnOulandeSetting};
        for (int i = 0; i < 2; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        View viewFindViewById2 = root.findViewById(R.id.layShowTitle);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        if (this.mCarType == 205) {
            this.mCurrentPage = FRAGMENT_TAG_M650_OIL;
            return;
        }
        if (this.mCarType == 247 || this.mCarType == 248 || this.mCarType == 127 || this.mCarType == 126) {
            this.mCurrentPage = FRAGMENT_TAG_GMC_AMP;
            return;
        }
        if (this.mCarType != 162 && this.mCarType != 250 && this.mCarType != 161) {
            if (this.mAirSupplierID != 15) {
                return;
            }
            if (this.mCarYear != 0 || (this.mCarType != 202 && this.mCarType != 201)) {
                if (this.mCarYear != 0) {
                    return;
                }
                if (this.mCarType != 237 && this.mCarType != 238) {
                    return;
                }
            }
        }
        this.mCurrentPage = FRAGMENT_TAG_F150_AMP;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentCUSPF150Amp;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "F150Amp":
                fragmentCUSPF150Amp = new FragmentCUSPF150Amp();
                break;
            case "M650Oil":
                fragmentCUSPF150Amp = new FragmentM650Oil();
                break;
            case "GMCAmp":
                fragmentCUSPF150Amp = new FragmentCUSPGMCAmp();
                break;
            default:
                fragmentCUSPF150Amp = new FragmentM650Oil();
                break;
        }
        if (fragmentManager.getFragments().size() > 1) {
            fragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentCUSPF150Amp, this.mCurrentTag);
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
        map.put(FRAGMENT_TAG_M650_OIL, Integer.valueOf(R.id.btnOulandeSetting));
        map.put(FRAGMENT_TAG_F150_AMP, Integer.valueOf(R.id.btnOulandeSetting));
        map.put(FRAGMENT_TAG_GMC_AMP, Integer.valueOf(R.id.btnOulandeSetting));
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
