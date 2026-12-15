package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepSwc extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_jeep_swc_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        int[] iArr = {R.id.rdbSWC_NEW, R.id.rdbSWC_OLD, R.id.rdbSWC, R.id.rdbNO_SWC};
        for (int i = 0; i < 4; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
        OnRefreshXPCarSetInofo(this.mProvider.getRecordInteger(SysProviderOpt.CAN_CAR_GONGYANG_SWC_TYPE_KEY, 0));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        byte[] bArr;
        int id = v.getId();
        int i = 0;
        if (id != R.id.rdbNO_SWC) {
            switch (id) {
                case R.id.rdbSWC /* -1609953115 */:
                    bArr = new byte[]{-53, 1, 2};
                    i = 2;
                    break;
                case R.id.rdbSWC_NEW /* -1609953114 */:
                    bArr = new byte[]{-53, 1, 0};
                    break;
                case R.id.rdbSWC_OLD /* -1609953113 */:
                    bArr = new byte[]{-53, 1, 1};
                    i = 1;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = new byte[]{-53, 1, 3};
            i = 3;
        }
        if (bArr != null) {
            SendCmdLstToCanbus(bArr);
            this.mProvider.updateRecord(SysProviderOpt.CAN_CAR_GONGYANG_SWC_TYPE_KEY, i + "");
            OnRefreshXPCarSetInofo(i);
        }
    }

    public void OnRefreshXPCarSetInofo(int iSwcType) {
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        ((RadioButton) view.findViewById(R.id.rdbNO_SWC)).setChecked(iSwcType == 3);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbSWC)).setChecked(iSwcType == 2);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbSWC_OLD)).setChecked(iSwcType == 1);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbSWC_NEW)).setChecked(iSwcType == 0);
    }
}
