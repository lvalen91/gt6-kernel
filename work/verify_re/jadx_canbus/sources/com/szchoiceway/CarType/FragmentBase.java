package com.szchoiceway.CarType;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.IEventService;

/* JADX INFO: loaded from: classes.dex */
public class FragmentBase extends Fragment {
    protected IMainView iMainView;
    protected CanApp mApp;
    protected int mCustomerType;
    protected SysProviderOpt mProvider;
    protected int mUINumber;
    IMainView mainActivity = null;
    protected int mCarType = 0;
    protected int mLogoType = 0;
    protected boolean mIsPortrait = true;
    protected boolean mInit = true;
    protected int mAirSupplierID = 0;

    public void NotifyServiceConntected(IEventService service) {
    }

    protected void bindViewListener(View v) {
    }

    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof IMainView) {
            this.iMainView = (IMainView) activity;
        }
        this.mApp = (CanApp) getActivity().getApplication();
        SysProviderOpt sysProviderOpt = new SysProviderOpt(getContext());
        this.mProvider = sysProviderOpt;
        this.mUINumber = sysProviderOpt.getRecordInteger("Sys_UINumber", 0);
        this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", 0);
        this.mCarType = this.mProvider.getRecordInteger("Sys_CarType", 0);
        this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", 0);
        this.mIsPortrait = getResources().getConfiguration().orientation == 1;
        this.mAirSupplierID = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mInit) {
            initViewListener();
            this.mInit = false;
        }
    }

    protected void initViewListener() {
        if (getView() == null) {
        }
    }

    protected void onReturnKey() {
        IMainView iMainView = this.mainActivity;
        if (iMainView != null) {
            iMainView.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof IMainView) {
            this.mainActivity = (IMainView) activity;
        }
    }

    public void showHideView(boolean show) {
        this.mainActivity.onBackPressed();
    }
}
