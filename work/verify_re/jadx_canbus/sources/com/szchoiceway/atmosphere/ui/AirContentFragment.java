package com.szchoiceway.atmosphere.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.szchoiceway.atmosphere.adapter.AppItemAdapter;
import com.szchoiceway.atmosphere.adapter.AppSelectItemAdapter;
import com.szchoiceway.atmosphere.base.BaseFragment;
import com.szchoiceway.canbus.BENZ.TDLandRoverCan;
import com.szchoiceway.canbus.BENZ.stBasicInfo;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.CacheMemoryUtils;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AirContentFragment extends BaseFragment implements AdapterView.OnItemClickListener {
    private static final String TAG = "AirContentFragment";
    private AppItemAdapter appItemAdapter;
    private AppSelectItemAdapter appSelectItemAdapter;
    private BroadcastReceiver mReceiver;
    private int pageId;

    public byte getCmdKey(int pageId) {
        switch (pageId) {
            case R.array.afterWindow /* -1610416127 */:
                return (byte) 2;
            case R.array.air /* -1610416126 */:
                return (byte) 6;
            case R.array.air_setting /* -1610416125 */:
                return (byte) -16;
            case R.array.airclean /* -1610416124 */:
                return (byte) 7;
            case R.array.bluetooth_type /* -1610416123 */:
            case R.array.carBrand /* -1610416122 */:
            case R.array.carType /* -1610416121 */:
            case R.array.carcool_protocol_type /* -1610416120 */:
            case R.array.lbl_air_style /* -1610416116 */:
            case R.array.logopath /* -1610416115 */:
            default:
                return (byte) 0;
            case R.array.frontWindow /* -1610416119 */:
                return (byte) 1;
            case R.array.induction /* -1610416118 */:
                return (byte) 8;
            case R.array.language_settings /* -1610416117 */:
                return (byte) -58;
            case R.array.power /* -1610416114 */:
                return (byte) 4;
            case R.array.powerSupply /* -1610416113 */:
                return (byte) 3;
            case R.array.rudder /* -1610416112 */:
                return (byte) -15;
            case R.array.ventilate /* -1610416111 */:
                return (byte) 9;
            case R.array.zone /* -1610416110 */:
                return (byte) 5;
        }
    }

    @Override // com.szchoiceway.atmosphere.base.BaseFragment
    protected int getLayoutId() {
        return R.layout.fragment_air_content;
    }

    public AirContentFragment(int pageId) {
        this.mReceiver = new BroadcastReceiver() { // from class: com.szchoiceway.atmosphere.ui.AirContentFragment.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AirContentFragment.this.lifecycleHandler.removeMessages(4096);
                AirContentFragment.this.lifecycleHandler.sendEmptyMessage(4096);
            }
        };
        this.pageId = pageId;
    }

    public AirContentFragment() {
        this.mReceiver = new BroadcastReceiver() { // from class: com.szchoiceway.atmosphere.ui.AirContentFragment.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                AirContentFragment.this.lifecycleHandler.removeMessages(4096);
                AirContentFragment.this.lifecycleHandler.sendEmptyMessage(4096);
            }
        };
        this.pageId = ((Integer) CacheMemoryUtils.getInstance().get("pageId")).intValue();
    }

    public static synchronized AirContentFragment getFragment(int pageId) {
        return new AirContentFragment(pageId);
    }

    @Override // com.szchoiceway.atmosphere.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ListView listView = (ListView) view.findViewById(R.id.lv_list);
        if (this.pageId != R.array.air_setting) {
            AppItemAdapter appItemAdapter = new AppItemAdapter(getContext(), this.pageId);
            this.appItemAdapter = appItemAdapter;
            listView.setAdapter((ListAdapter) appItemAdapter);
            this.appItemAdapter.setOnItemClickListener(this);
        } else {
            AppSelectItemAdapter appSelectItemAdapter = new AppSelectItemAdapter(getContext(), this.pageId);
            this.appSelectItemAdapter = appSelectItemAdapter;
            listView.setAdapter((ListAdapter) appSelectItemAdapter);
            this.appSelectItemAdapter.setOnItemClickListener(this);
        }
        onRefreshView();
        registerReceiver();
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter(CanUtils.CAN_CAR_AIR_SETTING_INFO_EVT);
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mReceiver, intentFilter);
    }

    @Override // com.szchoiceway.atmosphere.base.BaseFragment, android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        if (msg.what == 4096) {
            onRefreshView();
        }
        return super.handleMessage(msg);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void onRefreshView() {
        if (this.view == null || getActivity() == null || getContext() == null) {
            return;
        }
        stBasicInfo stbasicinfoGetstBasicInfo = TDLandRoverCan.GetstBasicInfo();
        if (this.pageId != R.array.air_setting && this.appItemAdapter != null) {
            Log.i(TAG, "onRefreshView: --------+++++++++------");
            int i = this.pageId;
            if (i == R.array.frontWindow) {
                this.appItemAdapter.setCheckPosition(stbasicinfoGetstBasicInfo.bAutoHeatedWindshieldFrontWindow ? 1 : 0);
            } else if (i == R.array.afterWindow) {
                this.appItemAdapter.setCheckPosition(stbasicinfoGetstBasicInfo.bAutoHeatedWindshieldRearWindow ? 1 : 0);
            } else if (i == R.array.powerSupply || i == R.array.power) {
                this.appItemAdapter.setCheckPosition(stbasicinfoGetstBasicInfo.iAutoSupplyElectricOrAutoPowerSupply);
            } else if (i == R.array.zone) {
                this.appItemAdapter.setCheckPosition(stbasicinfoGetstBasicInfo.iSensitivity);
            } else if (i == R.array.air) {
                this.appItemAdapter.setCheckPosition(stbasicinfoGetstBasicInfo.iAutoAirVolume);
            } else if (i == R.array.airclean || i == R.array.induction) {
                this.appItemAdapter.setCheckPosition(stbasicinfoGetstBasicInfo.iAirCleaningOrAutoSensing);
            } else if (i == R.array.ventilate) {
                this.appItemAdapter.setCheckPosition(stbasicinfoGetstBasicInfo.iAutoVentilation);
            } else if (i == R.array.rudder) {
                this.appItemAdapter.setCheckPosition(stbasicinfoGetstBasicInfo.iLeftRightRudder);
            } else if (i == R.array.language_settings) {
                this.appItemAdapter.setCheckPosition(stbasicinfoGetstBasicInfo.iLanguage);
            }
            this.appItemAdapter.notifyDataSetChanged();
            return;
        }
        if (this.appSelectItemAdapter != null) {
            Log.i(TAG, "onRefreshView: --------------");
            this.appSelectItemAdapter.setSelect(0, !stbasicinfoGetstBasicInfo.bFrontAirWindDirection);
            this.appSelectItemAdapter.setSelect(1, stbasicinfoGetstBasicInfo.bFrontAirWindDirection);
            this.appSelectItemAdapter.setSelect(2, stbasicinfoGetstBasicInfo.bFrontAirWindSeatHot);
            this.appSelectItemAdapter.setSelect(3, stbasicinfoGetstBasicInfo.bFrontAirWindSeatCold);
            this.appSelectItemAdapter.setSelect(4, stbasicinfoGetstBasicInfo.bFrontAirWindSeatMassage);
            this.appSelectItemAdapter.setSelect(5, stbasicinfoGetstBasicInfo.bRearAirConditioner);
            this.appSelectItemAdapter.setSelect(6, stbasicinfoGetstBasicInfo.bRearAirSeatHot);
            this.appSelectItemAdapter.setSelect(7, stbasicinfoGetstBasicInfo.bRearAirSeatCold);
            this.appSelectItemAdapter.setSelect(8, stbasicinfoGetstBasicInfo.bRearAirSeatMassage);
            this.appSelectItemAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.szchoiceway.atmosphere.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getContext().unregisterReceiver(this.mReceiver);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        CacheMemoryUtils.getInstance().put("pageId", Integer.valueOf(this.pageId));
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        if (parent.getAdapter() instanceof AppItemAdapter) {
            int i = this.pageId;
            if (i == R.array.language_settings) {
                setCarLanguage(position);
                return;
            } else {
                setCarCmdKey(getCmdKey(i), position);
                return;
            }
        }
        if (parent.getAdapter() instanceof AppSelectItemAdapter) {
            setCarCmdKey(getCmdKey(this.pageId), this.appSelectItemAdapter.getSelectMap());
        }
    }

    private void setCarLanguage(int position) {
        byte[] bArr = {-58, 2, 12, 0};
        bArr[3] = (byte) position;
        SendCmdLstToCanbus(CanApp.getInstance(), bArr);
    }

    private void setCarCmdKey(int cmdKey, int position) {
        byte[] bArr = {-31, 2, 0, 0};
        bArr[2] = (byte) cmdKey;
        bArr[3] = (byte) position;
        SendCmdLstToCanbus(CanApp.getInstance(), bArr);
    }

    private void setCarCmdKey(int cmdKey, Map<Integer, Boolean> isSelected) {
        int i;
        byte[] bArr = {-31, 2, 0, 0};
        bArr[2] = (byte) cmdKey;
        Iterator<Integer> it = isSelected.keySet().iterator();
        byte b = 0;
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            Boolean bool = isSelected.get(Integer.valueOf(iIntValue));
            if (iIntValue == 0 || iIntValue == 1) {
                if (iIntValue == 0) {
                    b = (byte) (bool.booleanValue() ? b & (-2) : b | 1);
                }
                if (iIntValue == 1) {
                    i = bool.booleanValue() ? b | 1 : b & (-2);
                }
            } else {
                i = bool.booleanValue() ? b | (1 << (iIntValue - 1)) : b & (~(1 << (iIntValue - 1)));
            }
            b = (byte) i;
        }
        bArr[3] = b;
        SendCmdLstToCanbus(CanApp.getInstance(), bArr);
    }
}
