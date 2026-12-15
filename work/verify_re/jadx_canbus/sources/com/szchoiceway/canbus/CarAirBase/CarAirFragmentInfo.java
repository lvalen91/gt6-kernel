package com.szchoiceway.canbus.CarAirBase;

import android.util.Log;
import com.szchoiceway.canbus.Base.FragmentBean;
import com.szchoiceway.canbus.R;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class CarAirFragmentInfo {
    private static String TAG = "CarAirFragmentInfo";
    private static CarAirFragmentInfo mInstance = new CarAirFragmentInfo();
    FragmentBean fragmentBean = null;

    private CarAirFragmentInfo() {
    }

    public static CarAirFragmentInfo getInstance() {
        return mInstance;
    }

    public FragmentBean getFragmentBean() {
        return this.fragmentBean;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void init(int customerType, int carType, int logoType, int carYear, int airSupplierID) {
        Log.i(TAG, "init carType: " + carType + " | " + logoType + "  | " + carYear + "  |  " + airSupplierID);
        if (carType != 3 && carType != 4) {
            if (carType != 11 && carType != 12) {
                if (carType != 97 && carType != 98) {
                    if (carType != 161 && carType != 162) {
                        if (carType == 184 || carType == 185) {
                            if (airSupplierID == 11) {
                                FragmentBean fragmentBean = new FragmentBean();
                                this.fragmentBean = fragmentBean;
                                fragmentBean.setMainFragment("com.szchoiceway.canbus.CarAirBase.FragmentCarAirMain");
                                LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
                                if (carYear == 0 || carYear == 4) {
                                    linkedHashMap.put(Integer.valueOf(R.id.btnClimate), "com.szchoiceway.canbus.FordCanbus.FragmentFordF450XBSCarAirSplitScreen");
                                } else {
                                    linkedHashMap.put(Integer.valueOf(R.id.btnClimate), "com.szchoiceway.canbus.FocusCanbus.FragmentFordXBSCarAirSplitScreen");
                                }
                                this.fragmentBean.setChildFragmet(linkedHashMap);
                                return;
                            }
                            return;
                        }
                        if (carType != 282) {
                            if (carType == 291) {
                                if (airSupplierID == 11) {
                                    FragmentBean fragmentBean2 = new FragmentBean();
                                    this.fragmentBean = fragmentBean2;
                                    fragmentBean2.setMainFragment("com.szchoiceway.canbus.CarAirBase.FragmentCarAirMain");
                                    LinkedHashMap<Integer, String> linkedHashMap2 = new LinkedHashMap<>();
                                    linkedHashMap2.put(Integer.valueOf(R.id.btnClimate), "com.szchoiceway.canbus.FordCanbus.FragmentFordF450XBSCarAirSplitScreen");
                                    this.fragmentBean.setChildFragmet(linkedHashMap2);
                                    return;
                                }
                                return;
                            }
                            if (carType != 346) {
                                switch (carType) {
                                    case 14:
                                        break;
                                    case 15:
                                    case 16:
                                    case 17:
                                    case 18:
                                        if (customerType == 4 || customerType == 61) {
                                            FragmentBean fragmentBean3 = new FragmentBean();
                                            this.fragmentBean = fragmentBean3;
                                            fragmentBean3.setMainFragment("com.szchoiceway.canbus.CarAirBase.FragmentCarAirMain");
                                            LinkedHashMap<Integer, String> linkedHashMap3 = new LinkedHashMap<>();
                                            linkedHashMap3.put(Integer.valueOf(R.id.btnClimate), "com.szchoiceway.canbus.GMOld.FragmentBuickCarAirSplitScreen");
                                            this.fragmentBean.setChildFragmet(linkedHashMap3);
                                        }
                                        break;
                                    default:
                                        switch (carType) {
                                            case 45:
                                            case 46:
                                                break;
                                            case 47:
                                            case 48:
                                                break;
                                            default:
                                                FragmentBean fragmentBean4 = new FragmentBean();
                                                this.fragmentBean = fragmentBean4;
                                                fragmentBean4.setMainFragment("com.szchoiceway.canbus.CarAirBase.FragmentCarAirMain");
                                                LinkedHashMap<Integer, String> linkedHashMap4 = new LinkedHashMap<>();
                                                linkedHashMap4.put(Integer.valueOf(R.id.btnClimate), "com.szchoiceway.canbus.CarAirBase.FragmentCarAirSplitScreen");
                                                this.fragmentBean.setChildFragmet(linkedHashMap4);
                                                break;
                                        }
                                        break;
                                }
                            }
                        }
                    }
                }
                if (airSupplierID == 12) {
                    FragmentBean fragmentBean5 = new FragmentBean();
                    this.fragmentBean = fragmentBean5;
                    fragmentBean5.setMainFragment("com.szchoiceway.canbus.CarAirBase.FragmentCarAirMain");
                    LinkedHashMap<Integer, String> linkedHashMap5 = new LinkedHashMap<>();
                    linkedHashMap5.put(Integer.valueOf(R.id.btnClimate), "com.szchoiceway.canbus.Jeep.FragmentSPJeepCarAirSplitScreen");
                    this.fragmentBean.setChildFragmet(linkedHashMap5);
                    return;
                }
                return;
            }
            if (airSupplierID == 11) {
                FragmentBean fragmentBean6 = new FragmentBean();
                this.fragmentBean = fragmentBean6;
                fragmentBean6.setMainFragment("com.szchoiceway.canbus.CarAirBase.FragmentCarAirMain");
                LinkedHashMap<Integer, String> linkedHashMap6 = new LinkedHashMap<>();
                if (carYear == 0) {
                    linkedHashMap6.put(Integer.valueOf(R.id.btnClimate), "com.szchoiceway.canbus.FordCanbus.FragmentFordF450XBSCarAirSplitScreen");
                } else {
                    linkedHashMap6.put(Integer.valueOf(R.id.btnClimate), "com.szchoiceway.canbus.FocusCanbus.FragmentFordXBSCarAirSplitScreen");
                }
                this.fragmentBean.setChildFragmet(linkedHashMap6);
                return;
            }
            return;
        }
        if (airSupplierID == 11) {
            FragmentBean fragmentBean7 = new FragmentBean();
            this.fragmentBean = fragmentBean7;
            fragmentBean7.setMainFragment("com.szchoiceway.canbus.CarAirBase.FragmentCarAirMain");
            LinkedHashMap<Integer, String> linkedHashMap7 = new LinkedHashMap<>();
            if (carYear == 0 || carYear == 5 || carYear == 7 || carYear == 8) {
                linkedHashMap7.put(Integer.valueOf(R.id.btnClimate), "com.szchoiceway.canbus.FordCanbus.FragmentFordF450XBSCarAirSplitScreen");
            } else {
                linkedHashMap7.put(Integer.valueOf(R.id.btnClimate), "com.szchoiceway.canbus.FocusCanbus.FragmentFordXBSCarAirSplitScreen");
            }
            this.fragmentBean.setChildFragmet(linkedHashMap7);
        }
    }
}
