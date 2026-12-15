package com.szchoiceway.canbus.Base;

import android.util.Log;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ConsoleFragmentInfo {
    private static ConsoleFragmentInfo mInstance = new ConsoleFragmentInfo();
    FragmentBean fragmentBean = null;

    private ConsoleFragmentInfo() {
    }

    public static ConsoleFragmentInfo getInstance() {
        return mInstance;
    }

    public void init(int carType, int logoType, int carYear, int airSupplierID) {
        Log.i("TAG", "init: " + logoType + "  | " + carYear + "  |  " + airSupplierID);
        Integer numValueOf = Integer.valueOf(R.id.btnCarStatus);
        Integer numValueOf2 = Integer.valueOf(R.id.btnTPMS);
        Integer numValueOf3 = Integer.valueOf(R.id.btnCD);
        Integer numValueOf4 = Integer.valueOf(R.id.btnSeat);
        Integer numValueOf5 = Integer.valueOf(R.id.btnLamp);
        Integer numValueOf6 = Integer.valueOf(R.id.btnAMP);
        Integer numValueOf7 = Integer.valueOf(R.id.btnConsole);
        switch (logoType) {
            case 4:
            case EventUtils.CARTYPE_Ford_Everest_LO /* 228 */:
            case EventUtils.CARTYPE_Ford_Everest_HI /* 229 */:
            case 256:
                if (airSupplierID == 4 || airSupplierID == 12) {
                    FragmentBean fragmentBean = new FragmentBean();
                    this.fragmentBean = fragmentBean;
                    fragmentBean.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
                    linkedHashMap.put(numValueOf7, "com.szchoiceway.canbus.FocusCanbus.FragmentFordF150Set");
                    linkedHashMap.put(numValueOf5, "com.szchoiceway.canbus.FocusCanbus.FragmentFordXpLamp");
                    linkedHashMap.put(numValueOf4, "com.szchoiceway.canbus.FocusCanbus.FragmentFordXpSeat");
                    this.fragmentBean.setChildFragmet(linkedHashMap);
                } else if (airSupplierID == 18 || airSupplierID == 22) {
                    FragmentBean fragmentBean2 = new FragmentBean();
                    this.fragmentBean = fragmentBean2;
                    fragmentBean2.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap2 = new LinkedHashMap<>();
                    linkedHashMap2.put(numValueOf7, "com.szchoiceway.canbus.FordCanbus.FragmentTDFordSet");
                    linkedHashMap2.put(numValueOf5, "com.szchoiceway.canbus.FordCanbus.FragmentTDFordLamp");
                    this.fragmentBean.setChildFragmet(linkedHashMap2);
                }
                break;
            case 30:
            case 31:
            case 38:
            case 39:
            case 41:
            case EventUtils.CARTYPE_INFINITE_ESQ /* 265 */:
            case EventUtils.CARTYPE_INFINITE_QX70 /* 276 */:
                if (airSupplierID == 23) {
                    FragmentBean fragmentBean3 = new FragmentBean();
                    this.fragmentBean = fragmentBean3;
                    fragmentBean3.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap3 = new LinkedHashMap<>();
                    linkedHashMap3.put(Integer.valueOf(R.id.btnFule), "com.szchoiceway.canbus.RiChan.FragmentTuleFuel");
                    linkedHashMap3.put(numValueOf7, "com.szchoiceway.canbus.RiChan.FragmentInfiniteESQConsole");
                    linkedHashMap3.put(numValueOf6, "com.szchoiceway.canbus.RiChan.FragmentInfiniteESQAMP");
                    linkedHashMap3.put(numValueOf2, "com.szchoiceway.canbus.RiChan.FragmentTuleTpms");
                    this.fragmentBean.setChildFragmet(linkedHashMap3);
                }
                break;
            case 45:
            case 46:
                if (airSupplierID == 14) {
                    FragmentBean fragmentBean4 = new FragmentBean();
                    this.fragmentBean = fragmentBean4;
                    fragmentBean4.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap4 = new LinkedHashMap<>();
                    linkedHashMap4.put(numValueOf3, "com.szchoiceway.canbus.FordCanbus.FragmentRZCFordCD");
                    linkedHashMap4.put(numValueOf7, "com.szchoiceway.canbus.FordCanbus.FragmentRZCFordSet");
                    linkedHashMap4.put(numValueOf5, "com.szchoiceway.canbus.FordCanbus.FragmentRZCFordLamp");
                    this.fragmentBean.setChildFragmet(linkedHashMap4);
                }
                break;
            case 60:
            case 76:
            case 77:
                if (airSupplierID == 12 || airSupplierID == 4) {
                    FragmentBean fragmentBean5 = new FragmentBean();
                    this.fragmentBean = fragmentBean5;
                    fragmentBean5.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap5 = new LinkedHashMap<>();
                    linkedHashMap5.put(numValueOf6, "com.szchoiceway.canbus.XianDai.FragmentSonataAmpXP");
                    this.fragmentBean.setChildFragmet(linkedHashMap5);
                }
                break;
            case 71:
                FragmentBean fragmentBean6 = new FragmentBean();
                this.fragmentBean = fragmentBean6;
                fragmentBean6.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                LinkedHashMap<Integer, String> linkedHashMap6 = new LinkedHashMap<>();
                linkedHashMap6.put(numValueOf7, "com.szchoiceway.canbus.GS4.FragmentGS4Set");
                this.fragmentBean.setChildFragmet(linkedHashMap6);
                break;
            case 88:
            case 89:
            case 94:
            case 95:
                FragmentBean fragmentBean7 = new FragmentBean();
                this.fragmentBean = fragmentBean7;
                fragmentBean7.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                LinkedHashMap<Integer, String> linkedHashMap7 = new LinkedHashMap<>();
                linkedHashMap7.put(numValueOf6, "com.szchoiceway.canbus.carair.FragmentSLSAmp");
                linkedHashMap7.put(numValueOf7, "com.szchoiceway.canbus.carair.FragmentSLSSet");
                this.fragmentBean.setChildFragmet(linkedHashMap7);
                break;
            case 90:
            case 91:
            case EventUtils.CARTYPE_FORD_EXPEDITION_LO /* 237 */:
            case EventUtils.CARTYPE_FORD_EXPEDITION_HI /* 238 */:
                if (airSupplierID == 12) {
                    FragmentBean fragmentBean8 = new FragmentBean();
                    this.fragmentBean = fragmentBean8;
                    fragmentBean8.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap8 = new LinkedHashMap<>();
                    linkedHashMap8.put(numValueOf7, "com.szchoiceway.canbus.FocusCanbus.FragmentFordF150Set");
                    linkedHashMap8.put(numValueOf5, "com.szchoiceway.canbus.FocusCanbus.FragmentFordXpLamp");
                    this.fragmentBean.setChildFragmet(linkedHashMap8);
                }
                break;
            case 92:
            case 93:
                FragmentBean fragmentBean9 = new FragmentBean();
                this.fragmentBean = fragmentBean9;
                fragmentBean9.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                LinkedHashMap<Integer, String> linkedHashMap9 = new LinkedHashMap<>();
                if (airSupplierID == 17) {
                    linkedHashMap9.put(numValueOf7, "com.szchoiceway.canbus.BENZ.FragmentLZPorscheSet");
                } else if (airSupplierID == 3) {
                    linkedHashMap9.put(numValueOf7, "com.szchoiceway.canbus.BENZ.FragmentBgPorscheCayenneSet");
                }
                this.fragmentBean.setChildFragmet(linkedHashMap9);
                break;
            case 113:
            case 114:
                if (airSupplierID == 1 || airSupplierID == 6) {
                    FragmentBean fragmentBean10 = new FragmentBean();
                    this.fragmentBean = fragmentBean10;
                    fragmentBean10.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap10 = new LinkedHashMap<>();
                    linkedHashMap10.put(numValueOf, "com.szchoiceway.canbus.DaZhong.FragmentGolf7Main");
                    linkedHashMap10.put(numValueOf7, "com.szchoiceway.canbus.DaZhong.FragmentGolf7Set");
                    this.fragmentBean.setChildFragmet(linkedHashMap10);
                }
                break;
            case 123:
            case EventUtils.CARTYPE_XIANDAI_IX35_2018 /* 215 */:
                if (airSupplierID == 12 || airSupplierID == 14) {
                    FragmentBean fragmentBean11 = new FragmentBean();
                    this.fragmentBean = fragmentBean11;
                    fragmentBean11.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap11 = new LinkedHashMap<>();
                    linkedHashMap11.put(numValueOf6, "com.szchoiceway.canbus.XianDai.FragmentSonataAmpXP");
                    this.fragmentBean.setChildFragmet(linkedHashMap11);
                }
                break;
            case 124:
            case 125:
                if (airSupplierID == 8) {
                    FragmentBean fragmentBean12 = new FragmentBean();
                    this.fragmentBean = fragmentBean12;
                    fragmentBean12.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap12 = new LinkedHashMap<>();
                    linkedHashMap12.put(numValueOf6, "com.szchoiceway.canbus.FengTian.FragmentCrownOldAmp");
                    this.fragmentBean.setChildFragmet(linkedHashMap12);
                }
                break;
            case EventUtils.CARTYPE_GOLF7_LO /* 153 */:
            case EventUtils.CARTYPE_GOLF7_HI /* 154 */:
                if (airSupplierID == 9) {
                    FragmentBean fragmentBean13 = new FragmentBean();
                    this.fragmentBean = fragmentBean13;
                    fragmentBean13.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap13 = new LinkedHashMap<>();
                    linkedHashMap13.put(numValueOf, "com.szchoiceway.canbus.DaZhong.FragmentGolf7Main");
                    linkedHashMap13.put(numValueOf7, "com.szchoiceway.canbus.DaZhong.FragmentGolf7Set");
                    this.fragmentBean.setChildFragmet(linkedHashMap13);
                }
                break;
            case EventUtils.CARTYPE_F150_LO /* 161 */:
            case EventUtils.CARTYPE_F150_HI /* 162 */:
            case 250:
                if (airSupplierID == 11) {
                    FragmentBean fragmentBean14 = new FragmentBean();
                    this.fragmentBean = fragmentBean14;
                    fragmentBean14.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap14 = new LinkedHashMap<>();
                    linkedHashMap14.put(numValueOf4, "com.szchoiceway.canbus.carair.FragmentFordCarAirSeat");
                    linkedHashMap14.put(numValueOf5, "com.szchoiceway.canbus.carair.FragmentFordCarAirLamp");
                    linkedHashMap14.put(numValueOf7, "com.szchoiceway.canbus.FordCanbus.FragmentXBSFordSet");
                    this.fragmentBean.setChildFragmet(linkedHashMap14);
                } else if (airSupplierID == 14) {
                    FragmentBean fragmentBean15 = new FragmentBean();
                    this.fragmentBean = fragmentBean15;
                    fragmentBean15.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap15 = new LinkedHashMap<>();
                    linkedHashMap15.put(numValueOf3, "com.szchoiceway.canbus.FordCanbus.FragmentRZCFordCD");
                    linkedHashMap15.put(numValueOf7, "com.szchoiceway.canbus.FordCanbus.FragmentRZCFordSet");
                    linkedHashMap15.put(numValueOf5, "com.szchoiceway.canbus.FordCanbus.FragmentRZCFordLamp");
                    linkedHashMap15.put(numValueOf4, "com.szchoiceway.canbus.FordCanbus.FragmentRzcFordCarSeat");
                    this.fragmentBean.setChildFragmet(linkedHashMap15);
                } else if (airSupplierID == 19) {
                    FragmentBean fragmentBean16 = new FragmentBean();
                    this.fragmentBean = fragmentBean16;
                    fragmentBean16.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap16 = new LinkedHashMap<>();
                    linkedHashMap16.put(numValueOf7, "com.szchoiceway.canbus.FordCanbus.FragmentXichiFordAMP");
                    linkedHashMap16.put(numValueOf5, "com.szchoiceway.canbus.FordCanbus.FragmentXichiFordLamp");
                    linkedHashMap16.put(numValueOf4, "com.szchoiceway.canbus.FordCanbus.FragmentXichiFordSeat");
                    this.fragmentBean.setChildFragmet(linkedHashMap16);
                } else if (airSupplierID == 4 || airSupplierID == 12) {
                    FragmentBean fragmentBean17 = new FragmentBean();
                    this.fragmentBean = fragmentBean17;
                    fragmentBean17.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap17 = new LinkedHashMap<>();
                    linkedHashMap17.put(numValueOf7, "com.szchoiceway.canbus.FocusCanbus.FragmentFordF150Set");
                    linkedHashMap17.put(numValueOf5, "com.szchoiceway.canbus.FocusCanbus.FragmentFordXpLamp");
                    linkedHashMap17.put(numValueOf4, "com.szchoiceway.canbus.FocusCanbus.FragmentFordXpSeat");
                    this.fragmentBean.setChildFragmet(linkedHashMap17);
                } else if (airSupplierID == 18 || airSupplierID == 22) {
                    FragmentBean fragmentBean18 = new FragmentBean();
                    this.fragmentBean = fragmentBean18;
                    fragmentBean18.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap18 = new LinkedHashMap<>();
                    linkedHashMap18.put(numValueOf7, "com.szchoiceway.canbus.FordCanbus.FragmentTDFordSet");
                    linkedHashMap18.put(numValueOf5, "com.szchoiceway.canbus.FordCanbus.FragmentTDFordLamp");
                    this.fragmentBean.setChildFragmet(linkedHashMap18);
                }
                break;
            case EventUtils.CARTYPE_OLD_HUANGGUAN_LO /* 174 */:
            case EventUtils.CARTYPE_OLD_HUANGGUAN_HI /* 175 */:
                if (airSupplierID == 8) {
                    FragmentBean fragmentBean19 = new FragmentBean();
                    this.fragmentBean = fragmentBean19;
                    fragmentBean19.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap19 = new LinkedHashMap<>();
                    linkedHashMap19.put(numValueOf6, "com.szchoiceway.canbus.FengTian.FragmentCrownOldAmp");
                    this.fragmentBean.setChildFragmet(linkedHashMap19);
                }
                break;
            case EventUtils.CARTYPE_2016EXLORER_LO /* 184 */:
            case EventUtils.CARTYPE_2016EXLORER_HI /* 185 */:
            case EventUtils.CARTYPE_FORD_F450 /* 291 */:
                if (airSupplierID == 11) {
                    FragmentBean fragmentBean20 = new FragmentBean();
                    this.fragmentBean = fragmentBean20;
                    fragmentBean20.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap20 = new LinkedHashMap<>();
                    linkedHashMap20.put(numValueOf7, "com.szchoiceway.canbus.FordCanbus.FragmentXBSFordSet");
                    linkedHashMap20.put(numValueOf5, "com.szchoiceway.canbus.carair.FragmentFordCarAirLamp");
                    linkedHashMap20.put(numValueOf4, "com.szchoiceway.canbus.carair.FragmentFordCarAirSeat");
                    this.fragmentBean.setChildFragmet(linkedHashMap20);
                } else if (airSupplierID == 12) {
                    FragmentBean fragmentBean21 = new FragmentBean();
                    this.fragmentBean = fragmentBean21;
                    fragmentBean21.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap21 = new LinkedHashMap<>();
                    linkedHashMap21.put(numValueOf7, "com.szchoiceway.canbus.FocusCanbus.FragmentFordF150Set");
                    linkedHashMap21.put(numValueOf5, "com.szchoiceway.canbus.FocusCanbus.FragmentFordXpLamp");
                    this.fragmentBean.setChildFragmet(linkedHashMap21);
                } else if (airSupplierID == 14) {
                    FragmentBean fragmentBean22 = new FragmentBean();
                    this.fragmentBean = fragmentBean22;
                    fragmentBean22.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap22 = new LinkedHashMap<>();
                    linkedHashMap22.put(numValueOf3, "com.szchoiceway.canbus.FordCanbus.FragmentRZCFordCD");
                    linkedHashMap22.put(numValueOf7, "com.szchoiceway.canbus.FordCanbus.FragmentRZCFordSet");
                    linkedHashMap22.put(numValueOf5, "com.szchoiceway.canbus.FordCanbus.FragmentRZCFordLamp");
                    linkedHashMap22.put(numValueOf4, "com.szchoiceway.canbus.FordCanbus.FragmentRzcFordCarSeat");
                    this.fragmentBean.setChildFragmet(linkedHashMap22);
                }
                break;
            case EventUtils.CARTYPE_XIANDAI_IX45 /* 203 */:
            case EventUtils.CARTYPE_XIANDAI_IX45_HI /* 204 */:
                if (airSupplierID == 12 || airSupplierID == 14) {
                    FragmentBean fragmentBean23 = new FragmentBean();
                    this.fragmentBean = fragmentBean23;
                    fragmentBean23.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap23 = new LinkedHashMap<>();
                    linkedHashMap23.put(numValueOf6, "com.szchoiceway.canbus.XianDai.FragmentSonataAmpXP");
                    this.fragmentBean.setChildFragmet(linkedHashMap23);
                }
                break;
            case 248:
                if (airSupplierID == 11) {
                    FragmentBean fragmentBean24 = new FragmentBean();
                    this.fragmentBean = fragmentBean24;
                    fragmentBean24.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap24 = new LinkedHashMap<>();
                    linkedHashMap24.put(numValueOf6, "com.szchoiceway.canbus.M650.FragmentCUSPGMCAmp");
                    linkedHashMap24.put(numValueOf2, "com.szchoiceway.canbus.M650.FragmentEscaladeTpmsXBS");
                    linkedHashMap24.put(Integer.valueOf(R.id.btnCarHbrid), "com.szchoiceway.canbus.M650.FragmentEscaladeHybridXBS");
                    this.fragmentBean.setChildFragmet(linkedHashMap24);
                }
                break;
            case EventUtils.CARTYPE_NISSAN_PATHFINDER /* 251 */:
                FragmentBean fragmentBean25 = new FragmentBean();
                this.fragmentBean = fragmentBean25;
                fragmentBean25.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                if (airSupplierID != 21) {
                    if (airSupplierID == 19) {
                        LinkedHashMap<Integer, String> linkedHashMap25 = new LinkedHashMap<>();
                        if (carYear == 0) {
                            linkedHashMap25.put(numValueOf7, "com.szchoiceway.canbus.RiChan.FragmentXichiRichanAMP");
                            this.fragmentBean.setChildFragmet(linkedHashMap25);
                        } else {
                            linkedHashMap25.put(Integer.valueOf(R.id.btnFM), "com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderRadio");
                            linkedHashMap25.put(numValueOf3, "com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderCD");
                            linkedHashMap25.put(numValueOf7, "com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderSet");
                            this.fragmentBean.setChildFragmet(linkedHashMap25);
                        }
                    }
                } else if (carYear == 0) {
                    LinkedHashMap<Integer, String> linkedHashMap26 = new LinkedHashMap<>();
                    linkedHashMap26.put(numValueOf7, "com.szchoiceway.canbus.RiChan.FragmentXichiPathFinderSet");
                    this.fragmentBean.setChildFragmet(linkedHashMap26);
                }
                break;
            case EventUtils.CARTYPE_TITAN /* 254 */:
                if (airSupplierID == 25) {
                    FragmentBean fragmentBean26 = new FragmentBean();
                    this.fragmentBean = fragmentBean26;
                    fragmentBean26.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap27 = new LinkedHashMap<>();
                    linkedHashMap27.put(numValueOf6, "com.szchoiceway.canbus.RiChan.FragmentPATitan");
                    this.fragmentBean.setChildFragmet(linkedHashMap27);
                }
                break;
            case EventUtils.CARTYPE_INFINITE_FX /* 271 */:
                if (airSupplierID == 12) {
                    FragmentBean fragmentBean27 = new FragmentBean();
                    this.fragmentBean = fragmentBean27;
                    fragmentBean27.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap28 = new LinkedHashMap<>();
                    linkedHashMap28.put(numValueOf7, "com.szchoiceway.canbus.RiChan.FragmentXichiRichanAMP");
                    this.fragmentBean.setChildFragmet(linkedHashMap28);
                } else if (airSupplierID == 23) {
                    FragmentBean fragmentBean28 = new FragmentBean();
                    this.fragmentBean = fragmentBean28;
                    fragmentBean28.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap29 = new LinkedHashMap<>();
                    linkedHashMap29.put(Integer.valueOf(R.id.btnFule), "com.szchoiceway.canbus.RiChan.FragmentTuleFuel");
                    linkedHashMap29.put(numValueOf7, "com.szchoiceway.canbus.RiChan.FragmentInfiniteESQConsole");
                    linkedHashMap29.put(numValueOf6, "com.szchoiceway.canbus.RiChan.FragmentInfiniteESQAMP");
                    linkedHashMap29.put(numValueOf2, "com.szchoiceway.canbus.RiChan.FragmentTuleTpms");
                    this.fragmentBean.setChildFragmet(linkedHashMap29);
                }
                break;
            case EventUtils.CARTYPE_VERACRUZ /* 275 */:
                if (airSupplierID == 23) {
                    FragmentBean fragmentBean29 = new FragmentBean();
                    this.fragmentBean = fragmentBean29;
                    fragmentBean29.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap30 = new LinkedHashMap<>();
                    linkedHashMap30.put(numValueOf6, "com.szchoiceway.canbus.XianDai.FragmentSonataAmp");
                    this.fragmentBean.setChildFragmet(linkedHashMap30);
                }
                break;
            case EventUtils.CARTYPE_RENAULT_CLIO /* 281 */:
                if (airSupplierID == 9) {
                    FragmentBean fragmentBean30 = new FragmentBean();
                    this.fragmentBean = fragmentBean30;
                    fragmentBean30.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap31 = new LinkedHashMap<>();
                    linkedHashMap31.put(numValueOf7, "com.szchoiceway.canbus.Keleos.FragmentHiworldClioSet");
                    this.fragmentBean.setChildFragmet(linkedHashMap31);
                }
                break;
            case EventUtils.CARTYPE_LAND_ROVER /* 292 */:
                if (airSupplierID == 17) {
                    FragmentBean fragmentBean31 = new FragmentBean();
                    this.fragmentBean = fragmentBean31;
                    fragmentBean31.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap32 = new LinkedHashMap<>();
                    linkedHashMap32.put(numValueOf7, "com.szchoiceway.canbus.BENZ.FragmentLZLandRoverSet");
                    this.fragmentBean.setChildFragmet(linkedHashMap32);
                }
                break;
            case EventUtils.CARTYPE_LAOJUNYUE_LO /* 309 */:
            case EventUtils.CARTYPE_LAOJUNYUE_HI /* 310 */:
                if (airSupplierID == 14) {
                    FragmentBean fragmentBean32 = new FragmentBean();
                    this.fragmentBean = fragmentBean32;
                    fragmentBean32.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap33 = new LinkedHashMap<>();
                    linkedHashMap33.put(numValueOf, "com.szchoiceway.canbus.GMOld.FragmentGMMain");
                    linkedHashMap33.put(numValueOf7, "com.szchoiceway.canbus.GMOld.FragmentGMCarSet");
                    this.fragmentBean.setChildFragmet(linkedHashMap33);
                }
                break;
            case EventUtils.CARTYPE_XIMA /* 329 */:
                FragmentBean fragmentBean33 = new FragmentBean();
                this.fragmentBean = fragmentBean33;
                fragmentBean33.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                LinkedHashMap<Integer, String> linkedHashMap34 = new LinkedHashMap<>();
                linkedHashMap34.put(numValueOf7, "com.szchoiceway.canbus.RiChan.FragmentXimaSet");
                this.fragmentBean.setChildFragmet(linkedHashMap34);
                break;
            case EventUtils.CARTYPE_CS75 /* 332 */:
                FragmentBean fragmentBean34 = new FragmentBean();
                this.fragmentBean = fragmentBean34;
                fragmentBean34.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                LinkedHashMap<Integer, String> linkedHashMap35 = new LinkedHashMap<>();
                linkedHashMap35.put(numValueOf7, "com.szchoiceway.canbus.cs75.FragmentCS75Set");
                this.fragmentBean.setChildFragmet(linkedHashMap35);
                break;
            case EventUtils.CARTYPE_SUBARU_WRX /* 333 */:
                FragmentBean fragmentBean35 = new FragmentBean();
                this.fragmentBean = fragmentBean35;
                fragmentBean35.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                LinkedHashMap<Integer, String> linkedHashMap36 = new LinkedHashMap<>();
                linkedHashMap36.put(numValueOf6, "com.szchoiceway.canbus.FengTian.FragmentCamryAmp");
                this.fragmentBean.setChildFragmet(linkedHashMap36);
                break;
            case EventUtils.CARTYPE_RONGWEIRX5 /* 334 */:
                FragmentBean fragmentBean36 = new FragmentBean();
                this.fragmentBean = fragmentBean36;
                fragmentBean36.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                LinkedHashMap<Integer, String> linkedHashMap37 = new LinkedHashMap<>();
                if (airSupplierID == 14) {
                    linkedHashMap37.put(numValueOf7, "com.szchoiceway.canbus.FengTian.FragmentRZCRX5Set");
                } else {
                    linkedHashMap37.put(numValueOf7, "com.szchoiceway.canbus.FengTian.FragmentRX5Set");
                }
                this.fragmentBean.setChildFragmet(linkedHashMap37);
                break;
            case EventUtils.CARTYPE_CS95 /* 335 */:
                FragmentBean fragmentBean37 = new FragmentBean();
                this.fragmentBean = fragmentBean37;
                fragmentBean37.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                LinkedHashMap<Integer, String> linkedHashMap38 = new LinkedHashMap<>();
                linkedHashMap38.put(numValueOf7, "com.szchoiceway.canbus.cs75.FragmentCS75Set");
                this.fragmentBean.setChildFragmet(linkedHashMap38);
                break;
            case EventUtils.CARTYPE_GUANDAO /* 337 */:
                if (airSupplierID == 1) {
                    FragmentBean fragmentBean38 = new FragmentBean();
                    this.fragmentBean = fragmentBean38;
                    fragmentBean38.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap39 = new LinkedHashMap<>();
                    linkedHashMap39.put(numValueOf7, "com.szchoiceway.canbus.Bentian.FragmentHondaSiyu16Setting");
                    linkedHashMap39.put(numValueOf6, "com.szchoiceway.canbus.Bentian.FragmentHondaSiyuAmp");
                    this.fragmentBean.setChildFragmet(linkedHashMap39);
                } else if (airSupplierID == 12) {
                    FragmentBean fragmentBean39 = new FragmentBean();
                    this.fragmentBean = fragmentBean39;
                    fragmentBean39.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap40 = new LinkedHashMap<>();
                    linkedHashMap40.put(numValueOf7, "com.szchoiceway.canbus.Bentian.FragmentHondaSiyu16Setting");
                    this.fragmentBean.setChildFragmet(linkedHashMap40);
                }
                break;
            case EventUtils.CARTYPE_CADILLAC_SLR /* 350 */:
                if (airSupplierID == 11) {
                    FragmentBean fragmentBean40 = new FragmentBean();
                    this.fragmentBean = fragmentBean40;
                    fragmentBean40.setMainFragment("com.szchoiceway.canbus.FragmentMain");
                    LinkedHashMap<Integer, String> linkedHashMap41 = new LinkedHashMap<>();
                    linkedHashMap41.put(numValueOf6, "com.szchoiceway.canbus.FengTian.FragmentCamryAmp");
                    this.fragmentBean.setChildFragmet(linkedHashMap41);
                }
                break;
        }
    }

    public FragmentBean getFragmentBean() {
        return this.fragmentBean;
    }
}
