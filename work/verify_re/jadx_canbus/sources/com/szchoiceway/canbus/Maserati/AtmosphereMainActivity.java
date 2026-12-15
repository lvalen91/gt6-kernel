package com.szchoiceway.canbus.Maserati;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.tabs.TabLayout;
import com.szchoiceway.CarType.FragmentBase;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.CacheMemoryUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class AtmosphereMainActivity extends AppCompatActivity implements View.OnClickListener {
    public static final String ACTION_VOICE_CTRL = "com.szchoiceway.ACTION_VOICE_CTRL";
    public static final String EXTRA_VOICE_KEY_WORD = "VoiceKeyWord";
    public static final String EXTRA_VOICE_PARAM = "VoiceParam";
    public static final String FRAGMENT_COLOR_PAGE = "0";
    public static final String FRAGMENT_HOME_PAGE = "1";
    public static final String FRAGMENT_NAV = "00";
    public static final String FRAGMENT_SETTINGS_PAGE = "2";
    public static final String FRAGMENT_TAG = "FragmentTag";
    public static final int MSG_INIT_VIEW_EVENT = 1;
    public static final int MSG_SELECT_EVENT = 0;
    public static final int REQUEST_CONFIRM_REBOOT = 0;
    private static final String TAG = "MainActivity";
    private static CanApp mApp;
    FragmentTransaction fragmentTransaction;
    private boolean mNightMode;
    private int mPosition;
    private TabLayout tab_title;
    private SysProviderOpt mProvider = null;
    private boolean mInitVar = false;
    private String mCurrentPage = FRAGMENT_NAV;
    private String mCurrentPageOld = "";
    private String mShowDialog = null;
    public int mWidthPixels = 0;
    public int mHeightPixels = 0;
    public SysProviderOpt sysProviderOpt = null;
    private int num = 0;
    private boolean isRegister = false;
    private boolean isDestroyed = false;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.Maserati.AtmosphereMainActivity.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 0) {
                AtmosphereMainActivity.this.setPageSelected();
            } else {
                if (i != 1) {
                    return;
                }
                AtmosphereMainActivity.this.initView();
            }
        }
    };
    private TabLayout.OnTabSelectedListener onTabSelectedListener = new TabLayout.OnTabSelectedListener() { // from class: com.szchoiceway.canbus.Maserati.AtmosphereMainActivity.3
        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            Log.i("MainActivity", "onTabSelected tab = " + tab.getPosition());
            AtmosphereMainActivity.this.mPosition = tab.getPosition();
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
            Log.i("MainActivity", "onTabUnselected tab = " + tab);
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
            Log.i("MainActivity", "onTabReselected tab = " + tab);
            AtmosphereMainActivity.this.mPosition = tab.getPosition();
            AtmosphereMainActivity.this.gotoPage(tab.getPosition());
        }
    };
    private BroadcastReceiver mModel = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.Maserati.AtmosphereMainActivity.4
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String stringExtra;
            String action = intent.getAction();
            if (action.equals(EventUtils.NAV_SET_GOTO_PAGE)) {
                if (AtmosphereMainActivity.this.isResumed()) {
                    String stringExtra2 = intent.getStringExtra("GotoPageNum");
                    AtmosphereMainActivity.this.mShowDialog = intent.getStringExtra("ShowDialog");
                    if (stringExtra2 != null) {
                        AtmosphereMainActivity.this.changePage(stringExtra2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!action.equals(EventUtils.WND_IN_TOP_EVENT) && action.equals("com.szchoiceway.ACTION_VOICE_CTRL") && (stringExtra = intent.getStringExtra("VoiceKeyWord")) != null && stringExtra.length() != 0) {
            }
        }
    };

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mApp = (CanApp) getApplication();
        this.mProvider = ((CanApp) getApplication()).getProvider();
        this.mCurrentPage = FRAGMENT_COLOR_PAGE;
        setContentView(R.layout.activity_atmosphere_zm_main);
        this.mInitVar = true;
        this.mNightMode = (getResources().getConfiguration().uiMode & 48) == 32;
        int[] iArr = {R.id.mode, R.id.color, R.id.connect};
        for (int i = 0; i < 3; i++) {
            findViewById(iArr[i]).setOnClickListener(this);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String stringExtra = intent.getStringExtra("GotoPageNum");
        if (stringExtra != null) {
            changePage(stringExtra);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        Log.i("MainActivity", "onResume");
        super.onResume();
        if (this.mInitVar) {
            initFragment();
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Maserati.AtmosphereMainActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d("MainActivity", "Thread run");
                    AtmosphereMainActivity.this.SendCmdLstToCanbus(new byte[]{-112, 2, 124, -113});
                    AtmosphereMainActivity.this.SendCmdLstToCanbus(new byte[]{-112, 1, 124});
                    AtmosphereMainActivity.this.mHandler.sendEmptyMessage(1);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Log.d("MainActivity", "onDestroy");
        super.onDestroy();
        destroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (isFinishing()) {
            destroy();
        }
    }

    public void destroy() {
        if (this.isDestroyed) {
            return;
        }
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandler = null;
        this.isDestroyed = true;
        Log.i("MainActivity", "+++++++destroy++++++++");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initView() {
        Object obj = CacheMemoryUtils.getInstance().get("position");
        if (obj != null) {
            Integer num = (Integer) obj;
            if (num.intValue() != 0) {
                TabLayout tabLayout = this.tab_title;
                tabLayout.selectTab(tabLayout.getTabAt(num.intValue()));
            }
        }
    }

    public void gotoPage(int fragmentIndex) {
        if (fragmentIndex == 0) {
            replaceFragment(FRAGMENT_COLOR_PAGE);
        } else if (fragmentIndex == 1) {
            replaceFragment(FRAGMENT_HOME_PAGE);
        } else {
            if (fragmentIndex != 2) {
                return;
            }
            replaceFragment(FRAGMENT_SETTINGS_PAGE);
        }
    }

    public void changePage(String pageNum) {
        Log.i("MainActivity", "changePage pageNum = " + pageNum);
        replaceFragment(pageNum);
        this.mHandler.sendEmptyMessage(0);
    }

    private void initFragment() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        if (fragmentTransactionBeginTransaction == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("FragmentTag");
        if (fragmentFindFragmentByTag != null) {
            fragmentTransactionBeginTransaction.replace(R.id.fragmentSet, fragmentFindFragmentByTag, "FragmentTag");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            if (fragmentFindFragmentByTag.toString().startsWith("FragmentSettings")) {
                this.mCurrentPage = FRAGMENT_SETTINGS_PAGE;
            } else if (fragmentFindFragmentByTag.toString().startsWith("FragmentColor")) {
                this.mCurrentPage = FRAGMENT_COLOR_PAGE;
            } else if (fragmentFindFragmentByTag.toString().startsWith("FragmentHomePage")) {
                this.mCurrentPage = FRAGMENT_HOME_PAGE;
            }
        } else {
            replaceFragment(this.mCurrentPage);
        }
        setPageSelected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageSelected() {
        TabLayout tabLayout;
        HashMap map = new HashMap(15);
        map.put(FRAGMENT_COLOR_PAGE, 0);
        map.put(FRAGMENT_HOME_PAGE, 1);
        map.put(FRAGMENT_SETTINGS_PAGE, 2);
        int[] iArr = {0, 1, 2};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            if (i2 != -1 && i2 == ((Integer) map.get(this.mCurrentPage)).intValue() && (tabLayout = this.tab_title) != null && tabLayout.getTabCount() > i2) {
                this.tab_title.setScrollPosition(i2, 0.0f, true);
            }
        }
    }

    public void replaceFragment(String fragmentTag) {
        Fragment fragmentColor;
        if (this.mCurrentPageOld.equals(fragmentTag)) {
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        this.fragmentTransaction = supportFragmentManager.beginTransaction();
        Log.i("MainActivity", "mShowDialog = " + this.mShowDialog);
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "0":
                fragmentColor = new FragmentColor();
                String str = this.mShowDialog;
                if (str != null && str.length() > 0) {
                    Bundle bundle = new Bundle();
                    bundle.putString("Dialog", this.mShowDialog);
                    fragmentColor.setArguments(bundle);
                    this.mShowDialog = null;
                    break;
                }
                break;
            case "1":
                fragmentColor = new FragmentHomePage();
                String str2 = this.mShowDialog;
                if (str2 != null && str2.length() > 0) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("Dialog", this.mShowDialog);
                    fragmentColor.setArguments(bundle2);
                    this.mShowDialog = null;
                    break;
                }
                break;
            case "2":
                fragmentColor = new FragmentSetting();
                String str3 = this.mShowDialog;
                if (str3 != null && str3.length() > 0) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("Dialog", this.mShowDialog);
                    fragmentColor.setArguments(bundle3);
                    this.mShowDialog = null;
                    break;
                }
                break;
            case "00":
                fragmentColor = new FragmentSetting();
                String str4 = this.mShowDialog;
                if (str4 != null && str4.length() > 0) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("Dialog", this.mShowDialog);
                    fragmentColor.setArguments(bundle4);
                    this.mShowDialog = null;
                    break;
                }
                break;
            default:
                fragmentColor = new FragmentColor();
                break;
        }
        if (supportFragmentManager.getFragments().size() > 1) {
            supportFragmentManager.popBackStackImmediate();
        }
        this.fragmentTransaction.replace(R.id.fragmentSet, fragmentColor, "FragmentTag");
        this.fragmentTransaction.commitAllowingStateLoss();
        this.mCurrentPage = fragmentTag;
        this.mCurrentPageOld = fragmentTag;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Log.i("MainActivity", "onClick V");
        int id = v.getId();
        if (id == R.id.color) {
            replaceFragment(FRAGMENT_COLOR_PAGE);
        } else if (id == R.id.connect) {
            replaceFragment(FRAGMENT_HOME_PAGE);
        } else {
            if (id != R.id.mode) {
                return;
            }
            replaceFragment(FRAGMENT_SETTINGS_PAGE);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        onBackPressd();
    }

    private void onBackPressd() {
        FragmentBase fragmentBase = (FragmentBase) getSupportFragmentManager().findFragmentByTag("FragmentTag");
        Log.i("MainActivity", "onBackPressd: base== " + fragmentBase);
        if (fragmentBase == null) {
            Log.i("MainActivity", "onBackPressd: base== null");
            finish();
        } else if (fragmentBase.onBackPressed()) {
            Log.i("MainActivity", "onBackPressd: base!= null" + fragmentBase.onBackPressed());
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        Log.d("MainActivity", "onConfigurationChanged(). uiMode = " + newConfig.uiMode);
        boolean z = (newConfig.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        CacheMemoryUtils.getInstance().put("position", Integer.valueOf(this.mPosition));
    }

    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 1];
            bArr2[0] = 48;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 1, length);
            mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
