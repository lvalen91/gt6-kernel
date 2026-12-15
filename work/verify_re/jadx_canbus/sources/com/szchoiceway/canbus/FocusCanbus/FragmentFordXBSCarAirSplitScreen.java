package com.szchoiceway.canbus.FocusCanbus;

import android.util.Log;
import com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentFordXBSCarAirSplitScreen extends FragmentCarAirSplitScreen {
    public static final String TAG = "FragmentFordXBSCarAirSplitScreen";

    @Override // com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
    }

    @Override // com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen
    public int getAirLayoutId() {
        super.getAirLayoutId();
        Log.i(TAG, "getAirLayoutId() isInMultiWindowMode(): " + getActivity().isInMultiWindowMode());
        if (!getActivity().isInMultiWindowMode()) {
            if (this.mCarType == 45) {
                if (this.mCarYear != 4 && this.mCarYear != 5) {
                    return R.layout.activity_yema_air_low;
                }
            } else if ((this.mCarYear != 7 && this.mCarYear != 8) || this.mCarType != 161) {
                return (this.mCarYear == 3 && this.mCarType == 4) ? R.layout.activity_yema_air_low : R.layout.activity_air_focus_hi_seathot;
            }
            return R.layout.activity_yema_air_hi;
        }
        if (this.mCarType == 45) {
            if (this.mCarYear != 4 && this.mCarYear != 5) {
                return R.layout.layout_fragment_air_split_screen_yema_air_low;
            }
        } else if ((this.mCarYear != 7 && this.mCarYear != 8) || this.mCarType != 161) {
            return (this.mCarYear == 3 && this.mCarType == 4) ? R.layout.layout_fragment_air_split_screen_yema_air_low : R.layout.layout_fragment_air_split_screen_wheel_seat_hot_cold;
        }
        return R.layout.layout_fragment_air_split_screen_yema_air_hi;
    }
}
