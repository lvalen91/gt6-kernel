package com.szchoiceway.siyi;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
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
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.CacheMemoryUtils;
import com.szchoiceway.utils.MessageEvent;
import com.szchoiceway.utils.ShareUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepWranglerMain extends FragmentCanBase implements View.OnClickListener {
    public static final String FRAGMENT_TAG_JEEPSET = "JeepSet";
    public static final String FRAGMENT_TAG_JEEP_OFFROAD = "OffRoad";
    public static final String FRAGMENT_TAG_JEEP_POWER_FLOW = "PowerFlow";
    public static final String TAG = "FragmentJeepWranglerMain";
    public static final int WHAT_INIT_UI = 0;
    private String mCurrentTag = null;
    private String mCurrentPageOld = "";
    private boolean mInitVar = false;
    private View mView = null;
    private RadioButton ImgBtnPowerFlow = null;
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    private String mCurPage = "OffRoad";
    private String mShowFragment = null;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.siyi.FragmentJeepWranglerMain.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            FragmentJeepWranglerMain fragmentJeepWranglerMain = FragmentJeepWranglerMain.this;
            fragmentJeepWranglerMain.replaceFragment(fragmentJeepWranglerMain.mCurPage);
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
            if ("FragmentJeep_Pitch_Roll".equals(string)) {
                this.mCurPage = "OffRoad";
                this.mInitVar = true;
                this.mShowFragment = "Pitch_Roll";
            }
            setArguments(null);
        } else {
            this.mShowFragment = null;
        }
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.siyi.FragmentJeepWranglerMain.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentJeepWranglerMain.TAG, "Thread run");
                    FragmentJeepWranglerMain.this.mHandler.sendEmptyMessage(0);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_jeep_main_mmr, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        this.ImgBtnPowerFlow = (RadioButton) view.findViewById(R.id.ImgBtnPowerFlow);
        setImgBtnPowerFlow();
        initViewListener(view);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(MessageEvent message) {
        Log.i(TAG, "onMessageEvent: onMessageEvent == " + message);
        setImgBtnPowerFlow();
    }

    public void setImgBtnPowerFlow() {
        String string = ShareUtil.getString(EventUtils.JEEP4XE_OFF_ON_INFO);
        if (!TextUtils.isEmpty(string)) {
            EventUtils.JEEP4XE_OFF_ON_NUM = Integer.parseInt(string.trim());
        }
        if (EventUtils.JEEP4XE_OFF_ON_NUM == 0) {
            this.ImgBtnPowerFlow.setVisibility(8);
        } else {
            this.ImgBtnPowerFlow.setVisibility(0);
        }
    }

    private void initViewListener(View root) {
        int[] iArr = {R.id.ImgBtnOffRoad, R.id.ImgBtnJeepSet, R.id.ImgBtnPowerFlow};
        for (int i = 0; i < 3; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = root.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        String str = (String) CacheMemoryUtils.getInstance().get("currentFrag");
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
        if (id == R.id.ImgBtnJeepSet) {
            replaceFragment("JeepSet");
        } else if (id == R.id.ImgBtnOffRoad) {
            replaceFragment("OffRoad");
        } else {
            if (id != R.id.ImgBtnPowerFlow) {
                return;
            }
            replaceFragment("PowerFlow");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceFragment(String fragmentTag) {
        Fragment fragmentJeepPowerFlow;
        if (this.mCurrentPageOld.equals(fragmentTag) && this.mShowFragment == null) {
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTag.hashCode();
        switch (fragmentTag) {
            case "PowerFlow":
                fragmentJeepPowerFlow = new FragmentJeepPowerFlow();
                break;
            case "JeepSet":
                fragmentJeepPowerFlow = new FragmentJeepMain();
                break;
            case "OffRoad":
                fragmentJeepPowerFlow = new FragmentJeepOffRoadMain();
                Log.i(TAG, "replaceFragment mShowFragment: " + this.mShowFragment);
                if (this.mShowFragment != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("FragmentNum", this.mShowFragment);
                    fragmentJeepPowerFlow.setArguments(bundle);
                    this.mShowFragment = null;
                    break;
                }
                break;
            default:
                fragmentJeepPowerFlow = new FragmentJeepOffRoadMain();
                break;
        }
        if (fragmentJeepPowerFlow != null) {
            if (fragmentManager.getFragments().size() > 1) {
                fragmentManager.popBackStackImmediate();
            }
            fragmentTransactionBeginTransaction.replace(R.id.fragmentPage, fragmentJeepPowerFlow, fragmentTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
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
        map.put("OffRoad", Integer.valueOf(R.id.ImgBtnOffRoad));
        map.put("PowerFlow", Integer.valueOf(R.id.ImgBtnPowerFlow));
        map.put("JeepSet", Integer.valueOf(R.id.ImgBtnJeepSet));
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
