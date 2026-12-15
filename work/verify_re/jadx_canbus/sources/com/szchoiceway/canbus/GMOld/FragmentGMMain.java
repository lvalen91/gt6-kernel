package com.szchoiceway.canbus.GMOld;

import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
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
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.CacheMemoryUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class FragmentGMMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_GM_CAR_SET = "GM_CAR_SET";
    public static final String FRAGMENT_TAG_GM_NAVISYSSET = "GM_NAVISYSSET";
    public static final String FRAGMENT_TAG_GM_ONESTAR_INFO = "GM_ONESTAR_INFO";
    public static final String FRAGMENT_TAG_GM_TPMS = "GM_TPMS";
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String TAG = "FragmentGMMain";
    public static final int WHAT_INIT_UI = 0;
    private boolean mNightMode;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurPage = FRAGMENT_TAG_GM_CAR_SET;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.GMOld.FragmentGMMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentGMMain fragmentGMMain = FragmentGMMain.this;
            fragmentGMMain.replaceFragment(fragmentGMMain.mCurPage);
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
            if ("GM_ONE_STAR_INFO".equals(string)) {
                this.mCurPage = FRAGMENT_TAG_GM_ONESTAR_INFO;
                this.mInitVar = true;
            }
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.GMOld.FragmentGMMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentGMMain.TAG, "Thread run");
                    FragmentGMMain.this.mhandler.sendEmptyMessage(0);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mLogoType == 194 || this.mLogoType == 295 || this.mLogoType == 195) {
            return inflater.inflate(R.layout.fragment_gm_kepaqi_main, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_gm_main, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener(view);
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.BtnGMTpms, R.id.ImgGMSet, R.id.ImgOneStarInfo, R.id.ImgNaviSysSet};
        for (int i = 0; i < 4; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        if (this.mCustomerType == 4) {
            if (this.mProvider != null ? this.mProvider.getRecordBoolean(SysProviderOpt.SYS_ANJI_STAR_KEY, false) : false) {
                this.mCurPage = FRAGMENT_TAG_GM_ONESTAR_INFO;
            } else {
                this.mCurPage = FRAGMENT_TAG_GM_CAR_SET;
                ShowWgt(R.id.layGMTitale, false);
            }
        } else if (this.mAirSupplierID == 1 && (this.mLogoType == 310 || this.mLogoType == 309)) {
            Log.i(TAG, "startModeActivity: mCarYear" + this.mCarYear + "| " + this.mLogoType);
            if (this.mLogoType == 310 && this.mCarYear == 2) {
                SendCmdLstToCanbus(new byte[]{46, -25, 1, 2, 21});
            }
            this.mCurPage = FRAGMENT_TAG_GM_CAR_SET;
            ShowWgt(R.id.layGMTitale, false);
        } else if (this.mLogoType == 194 || this.mLogoType == 295 || this.mLogoType == 195) {
            this.mCurPage = FRAGMENT_TAG_GM_CAR_SET;
        } else if (this.mCarType == 16 && (this.mCarYear == 3 || this.mCarYear == 4 || this.mCarYear == 5)) {
            if (this.mCarYear == 4 || this.mCarYear == 5) {
                this.mCurPage = FRAGMENT_TAG_GM_CAR_SET;
                ShowWgt(R.id.layGMTitale, false);
            } else {
                this.mCurPage = FRAGMENT_TAG_GM_ONESTAR_INFO;
            }
        } else {
            this.mCurPage = FRAGMENT_TAG_GM_ONESTAR_INFO;
        }
        if (this.mAirSupplierID == 12 && this.mCarType == 220) {
            ShowWgt(R.id.BtnGMTpms, true);
        }
        if (this.mAirSupplierID == 18 && this.mLogoType == 221) {
            ShowWgt(R.id.ImgNaviSysSet, false);
        }
        String str = (String) CacheMemoryUtils.getInstance().get("currentFrag");
        if (str != null) {
            this.mCurPage = str;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.BtnGMTpms /* -1609957329 */:
                replaceFragment(FRAGMENT_TAG_GM_TPMS);
                break;
            case R.id.ImgGMSet /* -1609956187 */:
                replaceFragment(FRAGMENT_TAG_GM_CAR_SET);
                break;
            case R.id.ImgNaviSysSet /* -1609956175 */:
                replaceFragment(FRAGMENT_TAG_GM_NAVISYSSET);
                break;
            case R.id.ImgOneStarInfo /* -1609956170 */:
                replaceFragment(FRAGMENT_TAG_GM_ONESTAR_INFO);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentOneStarInfo;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "GM_ONESTAR_INFO":
                fragmentOneStarInfo = new FragmentOneStarInfo();
                break;
            case "GM_CAR_SET":
                fragmentOneStarInfo = new FragmentGMCarSet();
                break;
            case "GM_TPMS":
                if (this.mAirSupplierID == 12 && this.mCarType == 220) {
                    fragmentOneStarInfo = new FragmentGMCTpms();
                    break;
                } else {
                    fragmentOneStarInfo = new FragmentKepaqiTpms();
                    break;
                }
                break;
            case "GM_NAVISYSSET":
                fragmentOneStarInfo = new FragmentRouteInfo();
                break;
            default:
                fragmentOneStarInfo = new FragmentGMCarSet();
                break;
        }
        if (fragmentManager.getFragments().size() > 1) {
            fragmentManager.popBackStackImmediate();
        }
        fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentOneStarInfo, this.mCurrentTag);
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
        map.put(FRAGMENT_TAG_GM_TPMS, Integer.valueOf(R.id.BtnGMTpms));
        map.put(FRAGMENT_TAG_GM_CAR_SET, Integer.valueOf(R.id.ImgGMSet));
        map.put(FRAGMENT_TAG_GM_ONESTAR_INFO, Integer.valueOf(R.id.ImgOneStarInfo));
        map.put(FRAGMENT_TAG_GM_NAVISYSSET, Integer.valueOf(R.id.ImgNaviSysSet));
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

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 25) {
                if ((this.mCarYear == 3 || this.mCarYear == 4 || this.mCarYear == 5) && (this.mLogoType == 7 || this.mLogoType == 8)) {
                    bArr = new byte[length + 1];
                    bArr[0] = 48;
                    ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
                } else {
                    bArr = new byte[length + 2];
                    bArr[0] = 13;
                    bArr[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
                }
                this.mApp.getEvtService().sendCanbusData(bArr);
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
