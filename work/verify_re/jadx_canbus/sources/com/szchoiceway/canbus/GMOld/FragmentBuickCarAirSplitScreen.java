package com.szchoiceway.canbus.GMOld;

import android.util.Log;
import com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen;

/* JADX INFO: loaded from: classes.dex */
public class FragmentBuickCarAirSplitScreen extends FragmentCarAirSplitScreen {
    public static final String TAG = "FragmentBuickCarAirSplitScreen";

    @Override // com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x015c, code lost:
    
        if (r17.mCarYear != 8) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0194, code lost:
    
        if (r17.mCarYear != 10) goto L130;
     */
    @Override // com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getAirLayoutId() {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.szchoiceway.canbus.GMOld.FragmentBuickCarAirSplitScreen.getAirLayoutId():int");
    }

    @Override // com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen
    public void bindViewListern() {
        super.bindViewListern();
        if (this.mCarType == 7 || this.mCarType == 8 || this.mCarType == 15 || this.mCarType == 16 || this.mCarType == 17 || this.mCarType == 18 || this.mCarType == 1470 || this.mCarType == 1460 || this.mCarType == 176 || this.mCarType == 177) {
            return;
        }
        if (this.mCarType == 19) {
            initVWView();
        } else {
            initCanView();
        }
    }

    private void initVWView() {
        Log.i(TAG, "initView");
    }

    private void initCanView() {
        Log.i(TAG, "initCanView");
        if (this.mCarType == 5 || this.mCarType == 6 || this.mCarType == 91 || this.mCarType == 90 || this.mLogoType == 20 || this.mLogoType == 184 || this.mLogoType == 185 || this.mLogoType == 200 || this.mCarType == 289) {
            displayView(120, true);
            displayView(121, true);
        }
    }
}
