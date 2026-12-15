package com.szchoiceway.canbus.BZ3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.CacheMemoryUtils;
import com.szchoiceway.utils.MessageEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentVehicleBZ3 extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_AIR = "Air";
    public static final String FRAGMENT_TAG_DOOR_WINDOW = "DoorWindow";
    public static final String FRAGMENT_TAG_EXTERIOR_MIRROR = "ExteriorMirror";
    public static final String FRAGMENT_TAG_LIGHT = "Light";
    public static final String FRAGMENT_TAG_WIPER = "Wiper";
    public static final String TAG = "FragmentVehicleBZ3";
    public static final int WHAT_INIT_UI = 0;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurPage = FRAGMENT_TAG_DOOR_WINDOW;
    private String mShowFragment = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.BZ3.FragmentVehicleBZ3.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentVehicleBZ3 fragmentVehicleBZ3 = FragmentVehicleBZ3.this;
            fragmentVehicleBZ3.replaceFragment(fragmentVehicleBZ3.mCurPage);
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        EventBus.getDefault().unregister(this);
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
            if (FRAGMENT_TAG_DOOR_WINDOW.equals(string)) {
                this.mCurPage = FRAGMENT_TAG_DOOR_WINDOW;
                this.mInitVar = true;
                this.mShowFragment = FRAGMENT_TAG_DOOR_WINDOW;
            }
            setArguments(null);
        } else {
            this.mShowFragment = null;
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BZ3.FragmentVehicleBZ3.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentVehicleBZ3.TAG, "Thread run");
                    FragmentVehicleBZ3.this.mHandler.sendEmptyMessage(0);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_vehicle_set, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        initViewListener(view);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(MessageEvent message) {
        Log.i(TAG, "onMessageEvent: onMessageEvent == " + message);
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.tvDoorWindow, R.id.tvAir, R.id.tvExteriorMirror, R.id.tvWiper, R.id.tvLight};
        for (int i = 0; i < 5; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        String str = (String) CacheMemoryUtils.getInstance().get("current");
        if (str != null) {
            this.mCurPage = str;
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
        switch (v.getId()) {
            case R.id.tvAir /* -1609952679 */:
                replaceFragment(FRAGMENT_TAG_AIR);
                break;
            case R.id.tvDoorWindow /* -1609952585 */:
                replaceFragment(FRAGMENT_TAG_DOOR_WINDOW);
                break;
            case R.id.tvExteriorMirror /* -1609952574 */:
                replaceFragment(FRAGMENT_TAG_EXTERIOR_MIRROR);
                break;
            case R.id.tvLight /* -1609952421 */:
                replaceFragment(FRAGMENT_TAG_LIGHT);
                break;
            case R.id.tvWiper /* -1609952237 */:
                replaceFragment(FRAGMENT_TAG_WIPER);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentMirror;
        if (this.mCurrentPageOld.equals(fragmentTag) && this.mShowFragment == null) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "ExteriorMirror":
                fragmentMirror = new FragmentMirror();
                break;
            case "Air":
                fragmentMirror = new FragmentVehicleAir();
                break;
            case "Light":
                fragmentMirror = new FragmentLight();
                break;
            case "Wiper":
                fragmentMirror = new FragmentWiper();
                break;
            case "DoorWindow":
                fragmentMirror = new FragmentDoorWindowLock();
                Log.i(TAG, "replaceFragment mShowFragment: " + this.mShowFragment);
                if (this.mShowFragment != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("FragmentNum", this.mShowFragment);
                    fragmentMirror.setArguments(bundle);
                    this.mShowFragment = null;
                    break;
                }
                break;
            default:
                fragmentMirror = new FragmentDoorWindowLock();
                break;
        }
        if (fragmentMirror != null) {
            if (fragmentManager.getFragments().size() > 1) {
                fragmentManager.popBackStackImmediate();
            }
            fragmentTransactionBeginTransaction.replace(R.id.fragmentPage1, fragmentMirror, fragmentTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.mCurrentTag = fragmentTag;
        this.mCurrentPageOld = fragmentTag;
        setPageSelected();
        CacheMemoryUtils.getInstance().put("current", fragmentTag);
    }

    private void setPageSelected() {
        if (this.mView == null) {
            return;
        }
        HashMap map = new HashMap(7);
        map.put(FRAGMENT_TAG_DOOR_WINDOW, Integer.valueOf(R.id.tvDoorWindow));
        map.put(FRAGMENT_TAG_AIR, Integer.valueOf(R.id.tvAir));
        map.put(FRAGMENT_TAG_EXTERIOR_MIRROR, Integer.valueOf(R.id.tvExteriorMirror));
        map.put(FRAGMENT_TAG_WIPER, Integer.valueOf(R.id.tvWiper));
        map.put(FRAGMENT_TAG_LIGHT, Integer.valueOf(R.id.tvLight));
        Iterator<Integer> it = this.mBtnIDList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue != -1) {
                View viewFindViewById = this.mView.findViewById(iIntValue);
                if (iIntValue == ((Integer) map.get(this.mCurrentTag)).intValue()) {
                    if (viewFindViewById != null) {
                        viewFindViewById.setSelected(true);
                    }
                } else if (viewFindViewById != null) {
                    viewFindViewById.setSelected(false);
                }
            }
        }
    }
}
