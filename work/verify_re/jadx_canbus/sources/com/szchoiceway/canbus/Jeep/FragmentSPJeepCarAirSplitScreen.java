package com.szchoiceway.canbus.Jeep;

import android.util.Log;
import com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentSPJeepCarAirSplitScreen extends FragmentCarAirSplitScreen {
    public static final String TAG = "FragmentSPJeepCarAirSplitScreen";

    @Override // com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen, com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
    }

    @Override // com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen
    public int getAirLayoutId() {
        super.getAirLayoutId();
        Log.i(TAG, "getAirLayoutId()");
        if (getActivity().isInMultiWindowMode()) {
            return (this.mLogoType == 210 || this.mLogoType == 212) ? R.layout.layout_fragment_air_split_screen_daoqi_lo : R.layout.layout_fragment_air_split_screen_wheel_seat_hot_cold;
        }
        if (this.mCarType == 97 || this.mCarType == 98) {
            if (this.mLogoType == 210 || this.mLogoType == 212) {
                if (this.mCustomerType != 53) {
                    return R.layout.zxw_air_daoqi_lo;
                }
                if (this.mAirSupplierID != 12) {
                    return R.layout.activity_daqie_air_lo_siyi;
                }
                if (this.mLogoType == 210 || this.mLogoType == 212) {
                    return this.mUINumber == 137 ? R.layout.activity_main_gongyang_xp_lo_siyi_ui4 : R.layout.activity_main_gongyang_xp_siyi_lo;
                }
                return this.mUINumber == 137 ? R.layout.activity_main_gongyang_xp_hi_siyi_ui4 : R.layout.activity_main_gongyang_xp_siyi_hi;
            }
            if (this.mLogoType == 261) {
                return R.layout.activity_durango_air_new;
            }
            if ((this.mCustomerType == 4 || this.mCustomerType == 61) && (this.mLogoType == 97 || this.mLogoType == 98)) {
                return R.layout.activity_durango_air_new;
            }
            if (this.mLogoType == 273) {
                return R.layout.zxw_air_daoqi_lo;
            }
            if (this.mAirSupplierID == 4 && (this.mLogoType == 97 || this.mLogoType == 98)) {
                return R.layout.zxw_air_daqie_air_hi_new;
            }
            if (this.mAirSupplierID == 18) {
                return R.layout.zxw_air_jeep_daqie_td;
            }
            if (this.mCustomerType != 53) {
                return R.layout.zxw_air_daqie_air_hi;
            }
            if (this.mAirSupplierID == 12 && (this.mLogoType == 211 || this.mLogoType == 213)) {
                if (this.mUINumber == 137) {
                    return this.mCarYear == 1 ? R.layout.activity_main_gongyang_xp_hi_19_siyi_ui4 : R.layout.activity_main_gongyang_xp_hi_siyi_ui4;
                }
                return this.mCarYear == 1 ? R.layout.activity_main_wrangler_xp_siyi : R.layout.activity_main_gongyang_xp_siyi_hi;
            }
            if (this.mLogoType == 98) {
                return this.mUINumber == 137 ? R.layout.activity_main_wrangler_xp_siyi_ui4 : R.layout.activity_main_wrangler_xp_siyi;
            }
            if (this.mLogoType == 97) {
                return this.mUINumber == 137 ? R.layout.activity_wrangler_air_lo_siyi_ui4 : R.layout.activity_wrangler_air_lo_siyi;
            }
            return R.layout.activity_daqie_air_hi_siyi;
        }
        if (this.mCarType == 47 || this.mCarType == 48) {
            return R.layout.zxw_air_daqie_air_hi_new;
        }
        if (this.mCarType != 282 && this.mCarType != 346) {
            return R.layout.zxw_air_daoqi_lo;
        }
        if (this.mAirSupplierID == 18) {
            return R.layout.zxw_air_jeep_wrangler_td;
        }
        if (this.mCustomerType == 5) {
            return R.layout.zxw_air_jeep_wrangler_ksp;
        }
        if (this.mCarYear == 1) {
            if (this.mCustomerType == 53) {
                return this.mUINumber == 137 ? R.layout.activity_main_wrangler_xp_siyi_ui4 : R.layout.activity_main_wrangler_xp_siyi;
            }
            return R.layout.zxw_air_daqie_air_hi;
        }
        if (this.mCustomerType == 53) {
            return this.mUINumber == 137 ? R.layout.activity_wrangler_air_lo_siyi_ui4 : R.layout.activity_wrangler_air_lo_siyi;
        }
        return R.layout.zxw_air_daoqi_lo;
    }
}
