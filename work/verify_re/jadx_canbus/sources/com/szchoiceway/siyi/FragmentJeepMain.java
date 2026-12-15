package com.szchoiceway.siyi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.Jeep.SPJeepCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.CacheMemoryUtils;
import com.szchoiceway.utils.MessageEvent;
import com.szchoiceway.utils.ShareUtil;
import com.szchoiceway.view.NotoggleCheckBox;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepMain extends FragmentJeep implements View.OnClickListener {
    public static final String TAG = "FragmentJeepMain";
    private NotoggleCheckBox chkJEEP4XE;
    private String mCurrentTag = "";
    private String mCurrentPageOld = "";
    private String mCurPage = "";
    private consoleModule mModule = new consoleModule();
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepMain.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 0) {
                FragmentJeepMain fragmentJeepMain = FragmentJeepMain.this;
                fragmentJeepMain.replaceFragment(fragmentJeepMain.mCurPage);
            } else {
                if (i != 4096) {
                    return;
                }
                FragmentJeep.m_stBasicInfo = SPJeepCan.GetstBasicInfo();
                FragmentJeepMain.this.OnRefreshXPCarSetInofo();
            }
        }
    };

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_main_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_main_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
        this.mHandler.sendEmptyMessage(0);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        NotoggleCheckBox notoggleCheckBox = (NotoggleCheckBox) view.findViewById(R.id.chkJEEP4XE);
        this.chkJEEP4XE = notoggleCheckBox;
        if (notoggleCheckBox != null) {
            notoggleCheckBox.setOnClickListener(this);
        }
        setChkJEEP4XE();
        initViewListener(view);
        registerReceiver();
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.btnShowLanguage, R.id.btnShowUnits, R.id.btnShowSafetyDriving, R.id.btnShowMirrorsWipers, R.id.btnShowLights, R.id.btnShowDoorLock, R.id.btnShowEngineOff, R.id.btnShowCompass, R.id.btnShowBrake, R.id.btnShowSuspension, R.id.btnShowAudio, R.id.btnShowOther, R.id.btnShowAuxSwitches, R.id.btnShowTrailerBrake, R.id.btnShowSWC, R.id.btnShowESaving, R.id.btnShowRAWTheme};
        for (int i = 0; i < 17; i++) {
            View viewFindViewById = root.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        View viewFindViewById2 = root.findViewById(R.id.auxSwitches);
        View viewFindViewById3 = root.findViewById(R.id.swc);
        if (this.mLogoType == 282) {
            viewFindViewById2.setVisibility(0);
            viewFindViewById3.setVisibility(8);
        } else {
            viewFindViewById2.setVisibility(8);
            viewFindViewById3.setVisibility(0);
        }
        String str = (String) CacheMemoryUtils.getInstance().get("");
        String str2 = TAG;
        Log.d(str2, "initViewListener: mCurPage1 == " + this.mCurPage);
        if (str != null) {
            this.mCurPage = str;
            Log.d(str2, "initViewListener: mCurPage2 == " + this.mCurPage);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public boolean onBackPressed() {
        Log.i(TAG, "onBackPressed: ");
        this.mCurrentTag = "";
        CacheMemoryUtils.getInstance().put("", this.mCurrentTag);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id != R.id.chkJEEP4XE) {
            switch (id) {
                case R.id.btnShowAudio /* -1609954448 */:
                    replaceFragment(FragmentJeep.FRAGMENT_TAG_AUDIO);
                    break;
                case R.id.btnShowAuxSwitches /* -1609954447 */:
                    replaceFragment(FragmentJeep.FRAGMENT_TAG_AUX_SWITCHES);
                    break;
                case R.id.btnShowBrake /* -1609954446 */:
                    replaceFragment(FragmentJeep.FRAGMENT_TAG_BRAKE);
                    break;
                case R.id.btnShowCompass /* -1609954445 */:
                    replaceFragment(FragmentJeep.FRAGMENT_TAG_COMPASS);
                    break;
                case R.id.btnShowDoorLock /* -1609954444 */:
                    replaceFragment(FragmentJeep.FRAGMENT_TAG_DOOR_LOCK);
                    break;
                case R.id.btnShowESaving /* -1609954443 */:
                    replaceFragment(FragmentJeep.FRAGMENT_TAG_ESAVING);
                    break;
                case R.id.btnShowEngineOff /* -1609954442 */:
                    replaceFragment(FragmentJeep.FRAGMENT_TAG_ENGINE_Off);
                    break;
                case R.id.btnShowLanguage /* -1609954441 */:
                    replaceFragment(FragmentJeep.FRAGMENT_TAG_LANGUAGE);
                    break;
                case R.id.btnShowLights /* -1609954440 */:
                    replaceFragment(FragmentJeep.FRAGMENT_TAG_LIGHTS);
                    break;
                case R.id.btnShowMirrorsWipers /* -1609954439 */:
                    replaceFragment(FragmentJeep.FRAGMENT_TAG_MIRROR_WIPER);
                    break;
                default:
                    switch (id) {
                        case R.id.btnShowOther /* -1609954437 */:
                            replaceFragment(FragmentJeep.FRAGMENT_TAG_OTHER);
                            break;
                        case R.id.btnShowRAWTheme /* -1609954436 */:
                            replaceFragment(FragmentJeep.FRAGMENT_TAG_RAW_THEME);
                            break;
                        case R.id.btnShowSWC /* -1609954435 */:
                            replaceFragment(FragmentJeep.FRAGMENT_TAG_SWC);
                            break;
                        case R.id.btnShowSafetyDriving /* -1609954434 */:
                            replaceFragment(FragmentJeep.FRAGMENT_TAG_SAFETY_DRVING);
                            break;
                        case R.id.btnShowSuspension /* -1609954433 */:
                            replaceFragment(FragmentJeep.FRAGMENT_TAG_SUSPENSION);
                            break;
                        case R.id.btnShowTrailerBrake /* -1609954432 */:
                            replaceFragment(FragmentJeep.FRAGMENT_TAG_TRAILER_BRAKE);
                            break;
                        case R.id.btnShowUnits /* -1609954431 */:
                            replaceFragment(FragmentJeep.FRAGMENT_TAG_UNITS);
                            break;
                    }
                    break;
            }
        }
        if (EventUtils.JEEP4XE_OFF_ON_NUM == 0) {
            EventUtils.JEEP4XE_OFF_ON_NUM = 1;
        } else if (EventUtils.JEEP4XE_OFF_ON_NUM == 1) {
            EventUtils.JEEP4XE_OFF_ON_NUM = 0;
        }
        ShareUtil.putString(EventUtils.JEEP4XE_OFF_ON_INFO, String.valueOf(EventUtils.JEEP4XE_OFF_ON_NUM));
        setChkJEEP4XE();
        EventBus.getDefault().post(new MessageEvent("send"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        this.mCurrentPageOld.equals(fragmentTag);
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Fragment fragmentJeepLanguage = null;
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "language":
                fragmentJeepLanguage = new FragmentJeepLanguage();
                break;
            case "raw_theme":
                fragmentJeepLanguage = new FragmentJeepRamTheme();
                break;
            case "esaving":
                fragmentJeepLanguage = new FragmentJeepESaving();
                break;
            case "lights":
                fragmentJeepLanguage = new FragmentJeepLights();
                break;
            case "trailer_brake":
                fragmentJeepLanguage = new FragmentTrailerBrake();
                break;
            case "swc":
                fragmentJeepLanguage = new FragmentJeepSwc();
                break;
            case "door":
                fragmentJeepLanguage = new FragmentJeepDoorLock();
                break;
            case "suspension":
                fragmentJeepLanguage = new FragmentJeepSuspention();
                break;
            case "audio":
                fragmentJeepLanguage = new FragmentJeepAudio();
                break;
            case "brake":
                fragmentJeepLanguage = new FragmentJeepBrake();
                break;
            case "other":
                fragmentJeepLanguage = new FragmentJeepOther();
                break;
            case "units":
                fragmentJeepLanguage = new FragmentJeepUnits();
                break;
            case "compass":
                fragmentJeepLanguage = new FragmentJeepShowCompass();
                break;
            case "engine_off":
                fragmentJeepLanguage = new FragmentJeepEngineOff();
                break;
            case "mirror_wiper":
                fragmentJeepLanguage = new FragmentJeepMirrorsWipers();
                break;
            case "safety_driving":
                fragmentJeepLanguage = new FragmentJeepSafety();
                break;
            case "aux_switches":
                fragmentJeepLanguage = new FragmentJeepAuxSwitches();
                break;
        }
        if (fragmentJeepLanguage != null) {
            if (fragmentManager.getFragments().size() > 1) {
                fragmentManager.popBackStackImmediate();
            }
            if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
                fragmentTransactionBeginTransaction.add(R.id.fragmentPage, fragmentJeepLanguage, fragmentTag);
            } else if (this.mCustomerType == 53 && this.mAirSupplierID == 12 && (this.mLogoType == 212 || this.mLogoType == 211)) {
                fragmentTransactionBeginTransaction.add(R.id.fragmentPage, fragmentJeepLanguage, fragmentTag);
            } else {
                fragmentTransactionBeginTransaction.add(R.id.subPage, fragmentJeepLanguage, fragmentTag);
            }
            fragmentTransactionBeginTransaction.addToBackStack(this.mCurrentTag).commitAllowingStateLoss();
        }
        this.mCurrentTag = fragmentTag;
        Log.d(TAG, "replaceFragment: mCurrentTag == " + this.mCurrentTag);
        this.mCurrentPageOld = this.mCurrentTag;
        CacheMemoryUtils.getInstance().put("", fragmentTag);
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        FragmentJeep fragmentJeep = (FragmentJeep) fragmentManager.findFragmentByTag(this.mCurrentTag);
        if (this.mCurrentTag == null || fragmentJeep == null) {
            return;
        }
        fragmentJeep.OnRefreshXPCarSetInofo();
    }

    public void setChkJEEP4XE() {
        if (this.chkJEEP4XE != null) {
            String string = ShareUtil.getString(EventUtils.JEEP4XE_OFF_ON_INFO);
            if (!TextUtils.isEmpty(string)) {
                EventUtils.JEEP4XE_OFF_ON_NUM = Integer.parseInt(string.trim());
            }
            if (EventUtils.JEEP4XE_OFF_ON_NUM == 0) {
                this.chkJEEP4XE.setChecked(false);
            } else {
                this.chkJEEP4XE.setChecked(true);
            }
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getActivity().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getActivity().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.i(FragmentJeepMain.TAG, "onReceive action: " + action);
            if (action.equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                FragmentJeepMain.this.mHandler.sendMessage(FragmentJeepMain.this.mHandler.obtainMessage(4096, null));
            }
        }
    }
}
