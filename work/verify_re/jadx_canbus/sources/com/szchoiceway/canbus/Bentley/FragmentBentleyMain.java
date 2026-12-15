package com.szchoiceway.canbus.Bentley;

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
public class FragmentBentleyMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_BENTLEY_AMP = "BentleyAmp";
    public static final String FRAGMENT_TAG_BENTLEY_CD = "BentleyCD";
    public static final String FRAGMENT_TAG_BENTLEY_DAMPING = "BentleyDamping";
    public static final String FRAGMENT_TAG_BENTLEY_FUEL = "BentleyFuel";
    public static final String FRAGMENT_TAG_BENTLEY_GRADE = "Bentleygrade";
    public static final String FRAGMENT_TAG_BENTLEY_SET = "BentleySet";
    public static final String FRAGMENT_TAG_BENTLEY_TPMS = "BentleyTpms";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String TAG = "FragmentBentleyMain";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurPage = FRAGMENT_TAG_BENTLEY_CD;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentBentleyMain fragmentBentleyMain = FragmentBentleyMain.this;
            fragmentBentleyMain.replaceFragment(fragmentBentleyMain.mCurPage);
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
            if (FRAGMENT_TAG_BENTLEY_GRADE.equals(string)) {
                this.mCurPage = FRAGMENT_TAG_BENTLEY_GRADE;
                this.mInitVar = true;
            } else if (FRAGMENT_TAG_BENTLEY_DAMPING.equals(string)) {
                this.mCurPage = FRAGMENT_TAG_BENTLEY_DAMPING;
                this.mInitVar = true;
            } else {
                this.mCurPage = FRAGMENT_TAG_BENTLEY_CD;
            }
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Bentley.FragmentBentleyMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentBentleyMain.TAG, "Thread run");
                    FragmentBentleyMain.this.mhandler.sendEmptyMessage(0);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bentley_main, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener(view);
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.ImgBtnBentleyCD, R.id.BtnBentleyFuel, R.id.BtnBentleyTpms, R.id.BtnBentleyGongfang, R.id.ImgBtnBentleySet, R.id.ImgBtnBentleyGrade, R.id.ImgBtnBentleyDamping};
        for (int i = 0; i < 7; i++) {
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
        int id = v.getId();
        switch (id) {
            case R.id.BtnBentleyFuel /* -1609957364 */:
                replaceFragment(FRAGMENT_TAG_BENTLEY_FUEL);
                break;
            case R.id.BtnBentleyGongfang /* -1609957363 */:
                replaceFragment(FRAGMENT_TAG_BENTLEY_AMP);
                break;
            case R.id.BtnBentleyTpms /* -1609957362 */:
                replaceFragment(FRAGMENT_TAG_BENTLEY_TPMS);
                break;
            default:
                switch (id) {
                    case R.id.ImgBtnBentleyCD /* -1609956231 */:
                        replaceFragment(FRAGMENT_TAG_BENTLEY_CD);
                        break;
                    case R.id.ImgBtnBentleyDamping /* -1609956230 */:
                        replaceFragment(FRAGMENT_TAG_BENTLEY_DAMPING);
                        break;
                    case R.id.ImgBtnBentleyGrade /* -1609956229 */:
                        replaceFragment(FRAGMENT_TAG_BENTLEY_GRADE);
                        break;
                    case R.id.ImgBtnBentleySet /* -1609956228 */:
                        replaceFragment(FRAGMENT_TAG_BENTLEY_SET);
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentBentleyFuel;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "BentleyFuel":
                fragmentBentleyFuel = new FragmentBentleyFuel();
                break;
            case "BentleyTpms":
                fragmentBentleyFuel = new FragmentBentleyTpms();
                break;
            case "BentleyCD":
                fragmentBentleyFuel = new FragmentBentleyCD();
                break;
            case "BentleyAmp":
                fragmentBentleyFuel = new FragmentBentleyAmp();
                break;
            case "BentleySet":
                fragmentBentleyFuel = new FragmentBentleySet();
                break;
            case "Bentleygrade":
                fragmentBentleyFuel = new FragmentBentleyGrade();
                break;
            case "BentleyDamping":
                fragmentBentleyFuel = new FragmentBentleyDamping();
                break;
            default:
                fragmentBentleyFuel = new FragmentBentleyCD();
                break;
        }
        if (fragmentManager.getFragments().size() > 1) {
            fragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentBentleyFuel, this.mCurrentTag);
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
        map.put(FRAGMENT_TAG_BENTLEY_CD, Integer.valueOf(R.id.ImgBtnBentleyCD));
        map.put(FRAGMENT_TAG_BENTLEY_FUEL, Integer.valueOf(R.id.BtnBentleyFuel));
        map.put(FRAGMENT_TAG_BENTLEY_TPMS, Integer.valueOf(R.id.BtnBentleyTpms));
        map.put(FRAGMENT_TAG_BENTLEY_AMP, Integer.valueOf(R.id.BtnBentleyGongfang));
        map.put(FRAGMENT_TAG_BENTLEY_SET, Integer.valueOf(R.id.ImgBtnBentleySet));
        map.put(FRAGMENT_TAG_BENTLEY_GRADE, Integer.valueOf(R.id.ImgBtnBentleyGrade));
        map.put(FRAGMENT_TAG_BENTLEY_DAMPING, Integer.valueOf(R.id.ImgBtnBentleyDamping));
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
