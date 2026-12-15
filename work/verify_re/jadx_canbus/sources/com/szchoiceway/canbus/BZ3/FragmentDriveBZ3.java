package com.szchoiceway.canbus.BZ3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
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
public class FragmentDriveBZ3 extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_DRIVE_CONTROL = "DriveControl";
    public static final String FRAGMENT_TAG_DRIVING_ASSISTANCE = "DrivingAssistance";
    public static final String FRAGMENT_TAG_TRAVEL_ASSISTANCE = "TravelAssistance";
    public static final String TAG = "FragmentDriveBZ3";
    public static final int WHAT_INIT_UI = 0;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    private RadioButton ImgBtnPowerFlow = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurPage = FRAGMENT_TAG_DRIVE_CONTROL;
    private String mShowFragment = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.canbus.BZ3.FragmentDriveBZ3.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentDriveBZ3 fragmentDriveBZ3 = FragmentDriveBZ3.this;
            fragmentDriveBZ3.replaceFragment(fragmentDriveBZ3.mCurPage);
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
            if (FRAGMENT_TAG_DRIVE_CONTROL.equals(string)) {
                this.mCurPage = FRAGMENT_TAG_DRIVE_CONTROL;
                this.mInitVar = true;
                this.mShowFragment = FRAGMENT_TAG_DRIVE_CONTROL;
            }
            setArguments(null);
        } else {
            this.mShowFragment = null;
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BZ3.FragmentDriveBZ3.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentDriveBZ3.TAG, "Thread run");
                    FragmentDriveBZ3.this.mHandler.sendEmptyMessage(0);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_drive_set, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        this.ImgBtnPowerFlow = (RadioButton) view.findViewById(R.id.ImgBtnPowerFlow);
        initViewListener(view);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(MessageEvent message) {
        Log.i(TAG, "onMessageEvent: onMessageEvent == " + message);
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.tvDriveControl, R.id.tvDrivingAssistance, R.id.tvTravelAssistance};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        String str = (String) CacheMemoryUtils.getInstance().get("");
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
        int id = v.getId();
        if (id == R.id.tvDriveControl) {
            replaceFragment(FRAGMENT_TAG_DRIVE_CONTROL);
        } else if (id == R.id.tvDrivingAssistance) {
            replaceFragment(FRAGMENT_TAG_DRIVING_ASSISTANCE);
        } else {
            if (id != R.id.tvTravelAssistance) {
                return;
            }
            replaceFragment(FRAGMENT_TAG_TRAVEL_ASSISTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentDrivingAssistance;
        if (this.mCurrentPageOld.equals(fragmentTag) && this.mShowFragment == null) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "DrivingAssistance":
                fragmentDrivingAssistance = new FragmentDrivingAssistance();
                break;
            case "TravelAssistance":
                fragmentDrivingAssistance = new FragmentSecureAssistance();
                break;
            case "DriveControl":
                fragmentDrivingAssistance = new FragmentDriveControl();
                Log.i(TAG, "replaceFragment mShowFragment: " + this.mShowFragment);
                if (this.mShowFragment != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("FragmentNum", this.mShowFragment);
                    fragmentDrivingAssistance.setArguments(bundle);
                    this.mShowFragment = null;
                    break;
                }
                break;
            default:
                fragmentDrivingAssistance = new FragmentDriveControl();
                break;
        }
        if (fragmentDrivingAssistance != null) {
            if (fragmentManager.getFragments().size() > 1) {
                fragmentManager.popBackStackImmediate();
            }
            fragmentTransactionBeginTransaction.replace(R.id.fragmentPage1, fragmentDrivingAssistance, fragmentTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.mCurrentTag = fragmentTag;
        this.mCurrentPageOld = fragmentTag;
        setPageSelected();
        CacheMemoryUtils.getInstance().put("", fragmentTag);
    }

    private void setPageSelected() {
        if (this.mView == null) {
            return;
        }
        HashMap map = new HashMap(7);
        map.put(FRAGMENT_TAG_DRIVE_CONTROL, Integer.valueOf(R.id.tvDriveControl));
        map.put(FRAGMENT_TAG_DRIVING_ASSISTANCE, Integer.valueOf(R.id.tvDrivingAssistance));
        map.put(FRAGMENT_TAG_TRAVEL_ASSISTANCE, Integer.valueOf(R.id.tvTravelAssistance));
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
