package com.szchoiceway.canbus;

import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.Base.ConsoleFragmentInfo;
import com.szchoiceway.canbus.Base.FragmentBean;
import com.szchoiceway.utils.CacheMemoryUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class FragmentMain extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentMain";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    private String mFirstFragment = "";
    private LinkedHashMap<Integer, String> mChildFragmentMap = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FragmentMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what == 0 && !TextUtils.isEmpty(FragmentMain.this.mFirstFragment)) {
                FragmentMain fragmentMain = FragmentMain.this;
                fragmentMain.replaceFragment(fragmentMain.mFirstFragment);
            }
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
        FragmentBean fragmentBean = ConsoleFragmentInfo.getInstance().getFragmentBean();
        if (fragmentBean != null) {
            LinkedHashMap<Integer, String> childFragmet = fragmentBean.getChildFragmet();
            this.mChildFragmentMap = childFragmet;
            if (childFragmet == null || childFragmet.size() <= 0) {
                return;
            }
            if (CacheMemoryUtils.getInstance().get("currentFrag") == null) {
                Iterator<String> it = this.mChildFragmentMap.values().iterator();
                if (it.hasNext()) {
                    CacheMemoryUtils.getInstance().put("currentFrag", it.next());
                }
            }
            this.mFirstFragment = (String) CacheMemoryUtils.getInstance().get("currentFrag");
        }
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
            if (!TextUtils.isEmpty(string)) {
                Log.e(str, "onResume: " + string);
                replaceFragment(string);
                this.mInitVar = false;
                return;
            }
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FragmentMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentMain.TAG, "Thread run");
                    FragmentMain.this.mhandler.sendEmptyMessageDelayed(0, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_main, (ViewGroup) null, false);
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
        int[] iArr = {R.id.btnFule, R.id.btnConsole, R.id.btnTPMS, R.id.btnAMP, R.id.btnHeadrestSet, R.id.btnHeadrestShow, R.id.btnFM, R.id.btnCD, R.id.btnLamp, R.id.btnSeat, R.id.btnCarStatus, R.id.btnCarHbrid};
        for (int i = 0; i < 12; i++) {
            View viewFindViewById = root.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        LinkedHashMap<Integer, String> linkedHashMap = this.mChildFragmentMap;
        if (linkedHashMap != null) {
            if (linkedHashMap.size() == 1) {
                View viewFindViewById2 = root.findViewById(R.id.liTopButton);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                    return;
                }
                return;
            }
            Iterator<Integer> it = this.mChildFragmentMap.keySet().iterator();
            while (it.hasNext()) {
                ShowWgt(it.next().intValue(), true);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        LinkedHashMap<Integer, String> linkedHashMap = this.mChildFragmentMap;
        if (linkedHashMap != null) {
            String str = linkedHashMap.get(Integer.valueOf(id));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            replaceFragment(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        if (getActivity() == null || this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentCanBase fragmentCanBase = null;
        if (this.mChildFragmentMap != null) {
            try {
                Class<?> cls = Class.forName(fragmentTag);
                if (cls != null) {
                    fragmentCanBase = (FragmentCanBase) cls.newInstance();
                }
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
            } catch (InstantiationException e3) {
                e3.printStackTrace();
            }
        }
        if (fragmentCanBase == null) {
            return;
        }
        try {
            FragmentManager childFragmentManager = getChildFragmentManager();
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            if (childFragmentManager.getFragments().size() > 1) {
                childFragmentManager.popBackStackImmediate();
            }
            fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentCanBase, this.mCurrentTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.mCurrentTag = fragmentTag;
            CacheMemoryUtils.getInstance().put("currentFrag", fragmentTag);
            this.mCurrentPageOld = this.mCurrentTag;
            setPageSelected();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private void setPageSelected() {
        LinkedHashMap<Integer, String> linkedHashMap;
        if (this.mView == null || (linkedHashMap = this.mChildFragmentMap) == null) {
            return;
        }
        Iterator<Integer> it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            String str = this.mChildFragmentMap.get(Integer.valueOf(iIntValue));
            View viewFindViewById = this.mView.findViewById(iIntValue);
            if (!this.mCurrentTag.equals(str)) {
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
