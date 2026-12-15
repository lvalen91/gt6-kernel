package com.szchoiceway.atmosphere.ui;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.szchoiceway.atmosphere.base.BaseFragment;
import com.szchoiceway.atmosphere.factory.AtmosphereControlFactory;
import com.szchoiceway.atmosphere.factory.AtmosphereControllor;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.CacheMemoryUtils;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class AtmosphereFragment extends BaseFragment implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    private static String TAG = "AtmosphereFragment";
    private static AtmosphereFragment fragment;
    private AtmosphereControllor atmosphereControllor;
    private int brightness;
    private int pageType;

    @Override // com.szchoiceway.atmosphere.base.BaseFragment
    protected int getLayoutId() {
        return R.layout.fragment_atmosphere;
    }

    public AtmosphereFragment(int pageType) {
        this.pageType = pageType;
        this.atmosphereControllor = AtmosphereControlFactory.getInstance().getAtmosphereControllor(pageType);
    }

    public AtmosphereFragment(int pageType, int brightness) {
        this.pageType = pageType;
        this.brightness = brightness;
        this.atmosphereControllor = AtmosphereControlFactory.getInstance().getAtmosphereControllor(pageType);
    }

    public static AtmosphereFragment getFragment(int pageType) {
        if (fragment == null) {
            fragment = new AtmosphereFragment(pageType, 0);
        }
        AtmosphereFragment atmosphereFragment = fragment;
        atmosphereFragment.pageType = pageType;
        atmosphereFragment.brightness = 0;
        atmosphereFragment.atmosphereControllor = AtmosphereControlFactory.getInstance().getAtmosphereControllor(pageType);
        return fragment;
    }

    public static AtmosphereFragment getFragment(int pageType, int brightness) {
        if (fragment == null) {
            fragment = new AtmosphereFragment(pageType, brightness);
        }
        AtmosphereFragment atmosphereFragment = fragment;
        atmosphereFragment.pageType = pageType;
        atmosphereFragment.brightness = brightness;
        atmosphereFragment.atmosphereControllor = AtmosphereControlFactory.getInstance().getAtmosphereControllor(pageType);
        return fragment;
    }

    public AtmosphereFragment() {
        Object obj = CacheMemoryUtils.getInstance().get("pageType");
        if (obj != null) {
            this.pageType = ((Integer) obj).intValue();
            this.brightness = ((Integer) CacheMemoryUtils.getInstance().get("brightness")).intValue();
            this.atmosphereControllor = AtmosphereControlFactory.getInstance().getAtmosphereControllor(this.pageType);
        }
        fragment = this;
    }

    @Override // com.szchoiceway.atmosphere.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        AtmosphereControllor atmosphereControllor = this.atmosphereControllor;
        if (atmosphereControllor != null) {
            atmosphereControllor.initView(view);
            this.atmosphereControllor.initColor();
            this.atmosphereControllor.refreshColorValue(this.brightness);
        }
        view.findViewById(R.id.btnJian).setOnClickListener(this);
        view.findViewById(R.id.btnJia).setOnClickListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.view == null || getActivity() == null) {
            return;
        }
        ((TextView) this.view.findViewById(R.id.tvBiridess)).setText(this.brightness + "");
    }

    @Override // com.szchoiceway.atmosphere.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnJia /* -1609954759 */:
                Log.i(TAG, "onClick: atmosphereControllor=" + this.atmosphereControllor);
                AtmosphereControllor atmosphereControllor = this.atmosphereControllor;
                if (atmosphereControllor != null) {
                    atmosphereControllor.jia();
                }
                break;
            case R.id.btnJian /* -1609954758 */:
                Log.i(TAG, "onClick: atmosphereControllor=" + this.atmosphereControllor);
                AtmosphereControllor atmosphereControllor2 = this.atmosphereControllor;
                if (atmosphereControllor2 != null) {
                    atmosphereControllor2.jian();
                }
                break;
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        AtmosphereControllor atmosphereControllor = this.atmosphereControllor;
        if (atmosphereControllor != null) {
            atmosphereControllor.dynamicControl(isChecked);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        CacheMemoryUtils.getInstance().put("brightness", Integer.valueOf(this.brightness));
        CacheMemoryUtils.getInstance().put("pageType", Integer.valueOf(this.pageType));
    }

    public void onResh() {
        if (this.atmosphereControllor == null || this.view == null) {
            return;
        }
        this.atmosphereControllor.initView(this.view);
        this.atmosphereControllor.initColor();
        this.atmosphereControllor.refreshColorValue(this.brightness);
    }
}
