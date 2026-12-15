package com.szchoiceway.canbus.FordCanbus;

import android.util.Log;
import android.view.View;
import com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFordF450XBSCarAirSplitScreen extends FragmentCarAirSplitScreen {
    public static final String TAG = "FragmentFordF450XBSCarAirSplitScreen";

    @Override // com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
    }

    @Override // com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen
    public int getAirLayoutId() {
        super.getAirLayoutId();
        Log.i(TAG, "getAirLayoutId() isInMultiWindowMode(): " + getActivity().isInMultiWindowMode());
        if (getActivity().isInMultiWindowMode()) {
            return R.layout.layout_fragment_air_split_screen_wheel_seat_hot_cold;
        }
        if (this.mCarType == 45) {
            return R.layout.activity_air_ford_f150_with_seathot_xbs;
        }
        if (this.mCarYear == 0 && this.mCarType == 4) {
            return R.layout.activity_air_ford_f150_with_seathot_xbs;
        }
        if (this.mCarType == 184 || this.mCarType == 185 || this.mCarType == 238 || this.mCarType == 237) {
            return R.layout.activity_air_focus_hi_seathot;
        }
        return this.mCarType == 291 ? R.layout.activity_f450_air : R.layout.activity_air_ford_f150_with_seathot_xbs;
    }

    @Override // com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen
    public void bindViewListern() {
        super.bindViewListern();
        if (this.bYouTai) {
            View viewFindViewById = this.mCarAirView.findViewById(R.id.btnLeftAirAdd);
            View viewFindViewById2 = this.mCarAirView.findViewById(R.id.btnLeftAirSub);
            View viewFindViewById3 = this.mCarAirView.findViewById(R.id.btnRightAirAdd);
            View viewFindViewById4 = this.mCarAirView.findViewById(R.id.btnRightAirSub);
            View viewFindViewById5 = this.mCarAirView.findViewById(R.id.tvLeftTemp);
            View viewFindViewById6 = this.mCarAirView.findViewById(R.id.tvRightTemp);
            if (viewFindViewById6 != null) {
                viewFindViewById6.setId(R.id.tvLeftTemp);
            }
            if (viewFindViewById != null) {
                viewFindViewById.setId(R.id.btnRightAirAdd);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setId(R.id.btnRightAirSub);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setId(R.id.btnLeftAirAdd);
            }
            if (viewFindViewById4 != null) {
                viewFindViewById4.setId(R.id.btnLeftAirSub);
            }
            if (viewFindViewById5 != null) {
                viewFindViewById5.setId(R.id.tvRightTemp);
            }
        }
        if (this.mCarType == 184 || this.mCarType == 185) {
            displayView(120, true);
            displayView(121, true);
        }
    }
}
