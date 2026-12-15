package com.szchoiceway.canbus.BENZ;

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
public class FragmentBenzMLMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_CARSET = "CarSet";
    public static final String FRAGMENT_TAG_HEADSET = "HeadrestSet";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String TAG = "FragmentBenzMLMain";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.FragmentBenzMLMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_ml_main, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener();
        replaceFragment("CarSet");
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
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.FragmentBenzMLMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentBenzMLMain.TAG, "Thread run");
                    FragmentBenzMLMain.this.mhandler.sendEmptyMessageDelayed(0, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    private void initViewListener() {
        int[] iArr = {R.id.ImgBtnConsole, R.id.btnHeadrestSet};
        for (int i = 0; i < 2; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = this.mView.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        int[] iArr2 = {R.id.ImgBtnConsole, R.id.btnHeadrestSet};
        for (int i3 = 0; i3 < 2; i3++) {
            View viewFindViewById2 = this.mView.findViewById(iArr2[i3]);
            if (i3 == 2) {
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
            } else if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.ImgBtnConsole) {
            replaceFragment("CarSet");
        } else {
            if (id != R.id.btnHeadrestSet) {
                return;
            }
            replaceFragment("HeadrestSet");
        }
    }

    private void replaceFragment(String fragmentTag) {
        Fragment seatFragment;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        if (fragmentTag.equals("HeadrestSet")) {
            seatFragment = new SeatFragment();
        } else if (fragmentTag.equals("CarSet")) {
            seatFragment = new BenzMLCTSetFragment();
        } else {
            seatFragment = new BenzMLCTSetFragment();
        }
        if (fragmentManager.getFragments().size() > 1) {
            fragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, seatFragment, this.mCurrentTag);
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
        map.put("CarSet", Integer.valueOf(R.id.ImgBtnConsole));
        map.put("HeadrestSet", Integer.valueOf(R.id.btnHeadrestSet));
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
