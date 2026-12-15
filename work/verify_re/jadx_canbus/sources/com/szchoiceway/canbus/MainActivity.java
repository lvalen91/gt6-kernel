package com.szchoiceway.canbus;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.Accord.FragmentAccordMain;
import com.szchoiceway.canbus.BENZ.FragmentBenzMLMain;
import com.szchoiceway.canbus.BENZ.FragmentLandRoverMain;
import com.szchoiceway.canbus.BZ3.FragmentBZ3Main;
import com.szchoiceway.canbus.Base.ConsoleFragmentInfo;
import com.szchoiceway.canbus.Base.FragmentBean;
import com.szchoiceway.canbus.Bentian.FragmentHondaMain;
import com.szchoiceway.canbus.Bentley.FragmentBentleyMain;
import com.szchoiceway.canbus.Chevrolet.FragmentChevroletMain;
import com.szchoiceway.canbus.DaZhong.FragmentDazhongMain;
import com.szchoiceway.canbus.FengTian.FragmentToyotaMain;
import com.szchoiceway.canbus.FengTian.FragmentToyotaMainHorizontal;
import com.szchoiceway.canbus.FocusCanbus.FragmentFocusMain;
import com.szchoiceway.canbus.GMOld.FragmentGMMain;
import com.szchoiceway.canbus.GS4.FragmentGS4Main;
import com.szchoiceway.canbus.Haval.FragmentHavalMain;
import com.szchoiceway.canbus.Keleos.FragmentKeleosMain;
import com.szchoiceway.canbus.M650.FragmentM650Main;
import com.szchoiceway.canbus.Maserati.FragmentMaseratiMain;
import com.szchoiceway.canbus.NeZha.FragmentAYAMain;
import com.szchoiceway.canbus.RiChan.FragmentRichanMain;
import com.szchoiceway.canbus.RiChan.FragmentRuiQiSet;
import com.szchoiceway.canbus.SanLing.FragmentSanlingMain;
import com.szchoiceway.canbus.XianDai.FragmentXiandaiMain;
import com.szchoiceway.canbus.carair.FragmentFordCarAirMain;
import com.szchoiceway.canbus.carcool.FragmentCarcoolMain;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.siyi.FragmentJeepMain;
import com.szchoiceway.siyi.FragmentJeepWranglerMain;
import com.szchoiceway.utils.ChUIUtil;
import com.szchoiceway.utils.MultipleUtils;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends AppCompatActivity {
    public static final String FRAGMENT_TAG_MAIN = "main";
    public static final String TAG = "MainActivity";
    private static CanApp mApp;
    private Fragment currentFragment;
    private boolean mInitVar = false;
    private SysProviderOpt mProvider = null;
    private int mUINumber = 0;
    private int mCarType = 0;
    private int mLogoType = 0;
    private int mCustomerType = 0;
    private int mAirSupplierID = 0;
    private int mCarYear = 0;
    private String mFragmentNum = null;
    private int iSrcMode = 0;
    private boolean autoClose = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.MainActivity.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            MainActivity.this.initFragment();
        }
    };

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @Subscribe
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mApp = (CanApp) getApplication();
        this.mProvider = ((CanApp) getApplication()).getProvider();
        this.mUINumber = ((CanApp) getApplication()).getmUINumber();
        this.mLogoType = mApp.getLogoType();
        this.mCarType = mApp.getCanCarType();
        this.mAirSupplierID = mApp.getAirSupplierID();
        this.mCustomerType = mApp.getmCustomerType();
        this.mCarYear = mApp.getCarYear();
        WindowManager windowManager = (WindowManager) getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        Log.i(TAG, "widthPixels = " + displayMetrics.widthPixels + ", heightPixels = " + displayMetrics.heightPixels);
        if (displayMetrics.widthPixels == 1440 && displayMetrics.heightPixels == 1920) {
            MultipleUtils.setCustomDensity(null, getResources(), 1);
        }
        setContentView(R.layout.activity_main);
        if (this.mCustomerType == 58) {
            startActivity(new Intent(this, (Class<?>) com.szchoiceway.canbus.jly.ui.MainActivity.class));
            finish();
            return;
        }
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mInitVar = true;
        Intent intent = getIntent();
        if (intent != null) {
            this.mFragmentNum = intent.getStringExtra("FragmentPageNum");
            this.iSrcMode = intent.getIntExtra("MODE", 0);
            this.autoClose = intent.getBooleanExtra("autoClose", false);
            Log.i(TAG, "onCreate: mFragmentNum = " + this.mFragmentNum);
            Log.i(TAG, "onCreate: iSrcMode = " + this.iSrcMode);
            this.mInitVar = true;
            if (this.mFragmentNum != null) {
                intent.removeExtra("FragmentPageNum");
                return;
            }
            return;
        }
        this.mFragmentNum = null;
        this.iSrcMode = 0;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Log.d(TAG, "****onNewIntent****fragmentByTag=");
        if (intent != null) {
            this.mFragmentNum = intent.getStringExtra("FragmentPageNum");
            this.iSrcMode = intent.getIntExtra("MODE", 0);
            Log.i(TAG, "onNewIntent: mFragmentNum = " + this.mFragmentNum);
            Log.i(TAG, "onNewIntent: iSrcMode = " + this.iSrcMode);
            this.autoClose = intent.getBooleanExtra("autoClose", false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        Log.d(TAG, "****onResume****");
        super.onResume();
        initFragment();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.MainActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(MainActivity.TAG, "Thread run");
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initFragment() {
        Bundle arguments;
        Fragment fragment = this.currentFragment;
        if (fragment != null && (arguments = fragment.getArguments()) != null) {
            String string = arguments.getString("FragmentNum");
            String str = this.mFragmentNum;
            if (str != null && str.equals(string)) {
                return;
            }
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        if (fragmentTransactionBeginTransaction == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("main");
        if (fragmentFindFragmentByTag != null) {
            if (supportFragmentManager.getFragments().size() > 1) {
                supportFragmentManager.popBackStackImmediate();
            }
            Log.i(TAG, "initFragment: mFragmentNum = " + this.mFragmentNum);
            Log.i(TAG, "initFragment: iSrcMode = " + this.iSrcMode);
            Bundle bundle = new Bundle();
            bundle.putString("FragmentNum", this.mFragmentNum);
            bundle.putInt("Mode", this.iSrcMode);
            fragmentFindFragmentByTag.setArguments(bundle);
            fragmentTransactionBeginTransaction.replace(R.id.subPage, fragmentFindFragmentByTag, "main");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        ConsoleFragmentInfo.getInstance().init(this.mCarType, this.mLogoType, this.mCarYear, this.mAirSupplierID);
        replaceFragment();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        FragmentManager supportFragmentManager;
        if (keyCode == 4 && (supportFragmentManager = getSupportFragmentManager()) != null) {
            FragmentCanBase fragmentCanBase = (FragmentCanBase) supportFragmentManager.findFragmentByTag("main");
            Log.i(TAG, "onKeyDown base: " + fragmentCanBase);
            if (fragmentCanBase != null) {
                fragmentCanBase.onBackPressed();
            }
        }
        return super.onKeyDown(keyCode, event);
    }

    private void replaceFragment() {
        FragmentCanBase fragmentFocusMain;
        int i;
        int i2;
        int i3;
        int i4;
        Bundle arguments;
        Log.e(TAG, "mCarType = " + this.mCarType + ",mUINumber=" + this.mUINumber + ",FragmentNum=" + this.mFragmentNum);
        Fragment fragment = this.currentFragment;
        if (fragment != null && (arguments = fragment.getArguments()) != null) {
            String string = arguments.getString("FragmentNum");
            String str = this.mFragmentNum;
            if (str != null && str.equals(string)) {
                return;
            }
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        FragmentCanBase fragmentToyotaMainHorizontal = null;
        FragmentBean fragmentBean = ConsoleFragmentInfo.getInstance().getFragmentBean();
        if (fragmentBean != null) {
            try {
                Class<?> cls = Class.forName(fragmentBean.getMainFragment());
                if (cls != null) {
                    FragmentCanBase fragmentCanBase = (FragmentCanBase) cls.newInstance();
                    try {
                        Bundle bundle = new Bundle();
                        bundle.putString("FragmentNum", this.mFragmentNum);
                        fragmentCanBase.setArguments(bundle);
                        fragmentToyotaMainHorizontal = fragmentCanBase;
                    } catch (ClassNotFoundException e) {
                        e = e;
                        fragmentToyotaMainHorizontal = fragmentCanBase;
                        e.printStackTrace();
                    } catch (IllegalAccessException e2) {
                        e = e2;
                        fragmentToyotaMainHorizontal = fragmentCanBase;
                        e.printStackTrace();
                    } catch (InstantiationException e3) {
                        e = e3;
                        fragmentToyotaMainHorizontal = fragmentCanBase;
                        e.printStackTrace();
                    }
                }
            } catch (ClassNotFoundException e4) {
                e = e4;
            } catch (IllegalAccessException e5) {
                e = e5;
            } catch (InstantiationException e6) {
                e = e6;
            }
        } else {
            Log.e(TAG, "carType = " + this.mCarType);
            int i5 = this.mUINumber;
            if (i5 == 108 || i5 == 127 || i5 == 126) {
                int i6 = this.mCarType;
                if (i6 == 279 || i6 == 253 || i6 == 75 || i6 == 23 || i6 == 164 || i6 == 165 || i6 == 189 || i6 == 223 || i6 == 231 || i6 == 246 || i6 == 255 || i6 == 285 || i6 == 73 || i6 == 74 || i6 == 72 || i6 == 24 || i6 == 21 || i6 == 22 || i6 == 27 || i6 == 243 || i6 == 242) {
                    fragmentToyotaMainHorizontal = new FragmentToyotaMainHorizontal();
                    Bundle bundle2 = new Bundle();
                    if (this.mFragmentNum == null) {
                        this.mFragmentNum = FragmentToyotaMainHorizontal.FRAGMENT_CUR_FUEL;
                    }
                    bundle2.putString("FragmentNum", this.mFragmentNum);
                    bundle2.putBoolean("autoClose", this.autoClose);
                    fragmentToyotaMainHorizontal.setArguments(bundle2);
                } else if (getLandRoverCarType()) {
                    fragmentToyotaMainHorizontal = new FragmentLandRoverMain();
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("FragmentNum", this.mFragmentNum);
                    fragmentToyotaMainHorizontal.setArguments(bundle3);
                }
            } else if (i5 == 44) {
                fragmentToyotaMainHorizontal = new FragmentCarcoolMain();
                Bundle bundle4 = new Bundle();
                bundle4.putString("FragmentNum", this.mFragmentNum);
                fragmentToyotaMainHorizontal.setArguments(bundle4);
            } else if (i5 == 128) {
                Log.i(TAG, "replaceFragment: Customer.UI_NUM_TLD == " + this.mLogoType);
                int i7 = this.mLogoType;
                if (i7 == 190 || i7 == 191) {
                    Log.i(TAG, "replaceFragment: EventUtils.CARTYPE_BENZ_ML_LO == 190");
                    fragmentToyotaMainHorizontal = new FragmentBenzMLMain();
                    Bundle bundle5 = new Bundle();
                    bundle5.putString("FragmentNum", this.mFragmentNum);
                    fragmentToyotaMainHorizontal.setArguments(bundle5);
                }
            } else if (getToyotaCarType()) {
                fragmentToyotaMainHorizontal = new FragmentToyotaMain();
            } else if (getRichanCarType()) {
                fragmentToyotaMainHorizontal = (this.mAirSupplierID == 11 && this.mLogoType == 351) ? new FragmentRuiQiSet() : new FragmentRichanMain();
            } else if (getJeepCarType()) {
                int i8 = this.mCustomerType;
                if (i8 == 53 && this.mAirSupplierID == 12 && ((i4 = this.mLogoType) == 210 || i4 == 213)) {
                    fragmentToyotaMainHorizontal = new FragmentJeepMain();
                } else if (i8 == 53 && this.mAirSupplierID == 12 && this.mLogoType == 282) {
                    fragmentToyotaMainHorizontal = new FragmentJeepWranglerMain();
                    if (this.mFragmentNum != null) {
                        Bundle bundle6 = new Bundle();
                        bundle6.putString("FragmentNum", this.mFragmentNum);
                        fragmentToyotaMainHorizontal.setArguments(bundle6);
                    }
                } else if ((i8 == 61 && this.mLogoType == 282) || (i8 == 4 && ((i3 = this.mLogoType) == 210 || i3 == 211 || i3 == 212 || i3 == 213 || i3 == 232 || i3 == 98))) {
                    fragmentToyotaMainHorizontal = new com.szchoiceway.canbus.Jeep.FragmentJeepWranglerMain();
                    if (this.mFragmentNum != null) {
                        Bundle bundle7 = new Bundle();
                        bundle7.putString("FragmentNum", this.mFragmentNum);
                        fragmentToyotaMainHorizontal.setArguments(bundle7);
                    }
                } else {
                    fragmentToyotaMainHorizontal = new com.szchoiceway.canbus.Jeep.FragmentJeepMain();
                }
            } else if (getBentleyCarType()) {
                fragmentToyotaMainHorizontal = new FragmentBentleyMain();
                Bundle bundle8 = new Bundle();
                bundle8.putString("FragmentNum", this.mFragmentNum);
                fragmentToyotaMainHorizontal.setArguments(bundle8);
            } else if (getGMCarType()) {
                fragmentToyotaMainHorizontal = new FragmentGMMain();
                Bundle bundle9 = new Bundle();
                bundle9.putString("FragmentNum", this.mFragmentNum);
                fragmentToyotaMainHorizontal.setArguments(bundle9);
            } else if (getGS4AndU6CarType()) {
                fragmentToyotaMainHorizontal = new FragmentGS4Main();
            } else if (getSanlingCarType()) {
                fragmentToyotaMainHorizontal = new FragmentSanlingMain();
            } else if (getMaseratiCarType()) {
                fragmentToyotaMainHorizontal = new FragmentMaseratiMain();
            } else if (getFocusCarType()) {
                int i9 = this.mAirSupplierID;
                if ((i9 == 0 && ((i2 = this.mCarType) == 5 || i2 == 6 || i2 == 90 || i2 == 91 || i2 == 184 || i2 == 185)) || (i9 == 11 && ((i = this.mCarType) == 162 || i == 161 || i == 3 || i == 4 || i == 184 || i == 185 || i == 45 || i == 46 || i == 291))) {
                    fragmentFocusMain = new FragmentFordCarAirMain();
                } else {
                    fragmentFocusMain = new FragmentFocusMain();
                }
                fragmentToyotaMainHorizontal = fragmentFocusMain;
                Bundle bundle10 = new Bundle();
                bundle10.putString("FragmentNum", this.mFragmentNum);
                fragmentToyotaMainHorizontal.setArguments(bundle10);
            } else if (getXiandaiCarType()) {
                fragmentToyotaMainHorizontal = new FragmentXiandaiMain();
                Bundle bundle11 = new Bundle();
                bundle11.putString("FragmentNum", this.mFragmentNum);
                fragmentToyotaMainHorizontal.setArguments(bundle11);
            } else if (getDazhongCarType()) {
                fragmentToyotaMainHorizontal = new FragmentDazhongMain();
            } else if (getAccordCCORDCarType()) {
                fragmentToyotaMainHorizontal = new FragmentAccordMain();
                Bundle bundle12 = new Bundle();
                bundle12.putInt("Mode", this.iSrcMode);
                fragmentToyotaMainHorizontal.setArguments(bundle12);
            } else if (getHavalCarType()) {
                fragmentToyotaMainHorizontal = new FragmentHavalMain();
            } else if (getHondaCarType()) {
                fragmentToyotaMainHorizontal = new FragmentHondaMain();
            } else if (getChevroletCarType()) {
                fragmentToyotaMainHorizontal = new FragmentChevroletMain();
                Bundle bundle13 = new Bundle();
                bundle13.putString("FragmentNum", this.mFragmentNum);
                fragmentToyotaMainHorizontal.setArguments(bundle13);
            } else if (getKeleosCarType()) {
                fragmentToyotaMainHorizontal = new FragmentKeleosMain();
            } else if (getLandRoverCarType()) {
                fragmentToyotaMainHorizontal = new FragmentLandRoverMain();
                Bundle bundle14 = new Bundle();
                bundle14.putString("FragmentNum", this.mFragmentNum);
                fragmentToyotaMainHorizontal.setArguments(bundle14);
            } else if (getM650CarType()) {
                fragmentToyotaMainHorizontal = new FragmentM650Main();
            } else {
                int i10 = this.mLogoType;
                if (i10 == 347) {
                    Log.i(TAG, "replaceFragment: EventUtils.CARTYPE_NEZHA_AYA == 347");
                    fragmentToyotaMainHorizontal = new FragmentAYAMain();
                    Bundle bundle15 = new Bundle();
                    bundle15.putString("FragmentNum", this.mFragmentNum);
                    fragmentToyotaMainHorizontal.setArguments(bundle15);
                } else if (i10 == 348) {
                    Log.i(TAG, "replaceFragment: EventUtils.CARTYPE_NEZHA_AYA == 348");
                    fragmentToyotaMainHorizontal = new FragmentBZ3Main();
                    Bundle bundle16 = new Bundle();
                    bundle16.putString("FragmentNum", this.mFragmentNum);
                    fragmentToyotaMainHorizontal.setArguments(bundle16);
                } else {
                    Toast.makeText(getApplicationContext(), getString(R.string.lbl_model_not_supported), 0).show();
                }
            }
        }
        if (fragmentToyotaMainHorizontal != null) {
            if (supportFragmentManager.getFragments().size() > 1) {
                supportFragmentManager.popBackStackImmediate();
            }
            this.currentFragment = fragmentToyotaMainHorizontal;
            fragmentTransactionBeginTransaction.replace(R.id.subPage, fragmentToyotaMainHorizontal, "main");
        }
        if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    private boolean getToyotaCarType() {
        int i;
        int i2;
        int i3 = this.mCarType;
        if (i3 != 23 && i3 != 21 && i3 != 22 && i3 != 169 && i3 != 168 && i3 != 167 && i3 != 166 && i3 != 25 && i3 != 24 && i3 != 43 && i3 != 42 && i3 != 74 && i3 != 73 && i3 != 75 && (i = this.mLogoType) != 255 && i != 239 && i != 174 && i != 175 && i3 != 80 && i3 != 81 && i != 223 && i != 226 && i != 227 && i != 84 && i != 85 && i != 44 && i3 != 180 && i3 != 84 && i3 != 85 && i3 != 240 && i3 != 252 && i3 != 249 && i3 != 241 && i3 != 243 && i3 != 242 && i3 != 234 && i3 != 233 && (((i2 = this.mAirSupplierID) != 17 || (i3 != 269 && i3 != 272)) && i3 != 279 && i3 != 267 && i3 != 277 && i3 != 164 && i3 != 165 && i3 != 272 && i3 != 269 && i3 != 285 && i != 192 && i != 193 && i3 != 182 && i3 != 183 && i3 != 222 && i3 != 136 && i3 != 138 && i3 != 137 && i3 != 231 && i3 != 246 && ((i2 != 11 || (i3 != 72 && i3 != 350)) && (i2 != 8 || (i3 != 202 && i3 != 201 && i3 != 216))))) {
            if (i2 != 0) {
                return false;
            }
            if (i3 != 31 && i3 != 30) {
                return false;
            }
        }
        return (this.mAirSupplierID == 6 && this.mLogoType == 160) ? false : true;
    }

    private boolean getRichanCarType() {
        int i = this.mCarType;
        if (i == 178 || i == 179) {
            return true;
        }
        int i2 = this.mAirSupplierID;
        if ((i2 == 4 || i2 == 12 || i2 == 14) && (i == 28 || i == 29)) {
            return true;
        }
        if (i2 == 18 && (i == 265 || i == 271 || i == 276 || i == 41)) {
            return true;
        }
        return i2 == 11 && i == 351;
    }

    private boolean getJeepCarType() {
        int i = this.mCarType;
        if (i == 47 || i == 48 || i == 97 || i == 98) {
            return true;
        }
        return (this.mAirSupplierID != 17 && i == 232) || i == 282 || i == 287;
    }

    private boolean getBentleyCarType() {
        return this.mCarType == 294;
    }

    private boolean getGMCarType() {
        int i = this.mCarType;
        return i == 49 || i == 50 || i == 105 || i == 106 || i == 20 || i == 306 || i == 176 || i == 177 || i == 5000 || i == 1530 || i == 66 || i == 67 || i == 63 || i == 107 || i == 108 || i == 110 || i == 109 || i == 220 || i == 7 || i == 8 || i == 15 || i == 16 || i == 17 || i == 18;
    }

    private boolean getGS4AndU6CarType() {
        int i = this.mCarType;
        return i == 71 || i == 82 || i == 83;
    }

    private boolean getSanlingCarType() {
        int i = this.mCarType;
        return i == 143 || i == 144 || i == 145 || i == 146 || i == 264 || i == 126 || i == 127 || i == 198;
    }

    public boolean getMaseratiCarType() {
        int i = this.mCarType;
        if (i == 218 || i == 230 || i == 288 || i == 311) {
            return true;
        }
        return this.mAirSupplierID == 17 && i == 232;
    }

    public boolean getFocusCarType() {
        int i = this.mCarType;
        if (i == 11 || i == 14) {
            return true;
        }
        int i2 = this.mAirSupplierID;
        if ((i2 == 17 && (i == 45 || i == 46)) || i == 184 || i == 185 || i == 91 || i == 90 || i == 162 || i == 161 || i == 238 || i == 237 || i == 3 || i == 4 || i == 45 || i == 46 || i == 291 || i == 208 || i == 209) {
            return true;
        }
        if (i2 == 12) {
            return i == 202 || i == 201 || i == 238 || i == 237;
        }
        return false;
    }

    public boolean getXiandaiCarType() {
        int i = this.mCarType;
        if (i == 204 || i == 77) {
            return true;
        }
        return this.mAirSupplierID == 6 && this.mLogoType == 160;
    }

    public boolean getDazhongCarType() {
        int i;
        int i2;
        int i3 = this.mAirSupplierID;
        return ((i3 == 9 || i3 == 14) && ((i = this.mCarType) == 142 || i == 141)) || (i2 = this.mCarType) == 112 || i2 == 111 || i2 == 113 || i2 == 114;
    }

    public boolean getAccordCCORDCarType() {
        int i = this.mCarType;
        return i == 9 || i == 13 || i == 10;
    }

    public boolean getHondaCarType() {
        int i = this.mCarType;
        return i == 55 || i == 56 || i == 86 || i == 323 || i == 87 || i == 325 || i == 326;
    }

    public boolean getChevroletCarType() {
        int i = this.mAirSupplierID;
        return (i == 11 || i == 17) && this.mCarType == 266;
    }

    public boolean getHavalCarType() {
        int i = this.mCarType;
        return i == 61 || i == 62;
    }

    public boolean getKeleosCarType() {
        int i = this.mCarType;
        return i == 244 || i == 172 || i == 173 || i == 171 || i == 102 || i == 101;
    }

    public boolean getLandRoverCarType() {
        return this.mCarType == 292 && this.mAirSupplierID != 11;
    }

    public boolean getM650CarType() {
        int i = this.mCarType;
        if (i == 205 || i == 247 || i == 248) {
            return true;
        }
        int i2 = this.mAirSupplierID;
        if (i2 == 15 && (i == 127 || i == 126)) {
            return true;
        }
        if (i2 == 15 && (i == 162 || i == 250 || i == 161)) {
            return true;
        }
        if (i2 == 15) {
            return i == 202 || i == 201 || i == 237 || i == 238;
        }
        return false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mUINumber == 108) {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        return super.getResources();
    }
}
