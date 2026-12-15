package com.szchoiceway.canbus.Base;

import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class AirButtonMap {
    public int getBtnIdByKey(int key) {
        if (key == 12) {
            return R.id.btnCarInnerLoop;
        }
        if (key == 40) {
            return R.id.btnECO;
        }
        if (key == 37) {
            return R.id.btnWheelHot;
        }
        if (key == 38) {
            return R.id.lytHighLanderRearAir;
        }
        switch (key) {
            case 0:
                return R.id.btnPower;
            case 1:
                return R.id.btnFanAdd;
            case 2:
                return R.id.btnFanSub;
            case 3:
                return R.id.btnLeftAirAdd;
            case 4:
                return R.id.btnLeftAirSub;
            case 5:
                return R.id.btnRightAirAdd;
            case 6:
                return R.id.btnRightAirSub;
            case 7:
                return R.id.btnAuto;
            case 8:
                return R.id.btnAC;
            case 9:
                return R.id.btnACMax;
            case 10:
                return R.id.btnDual;
            default:
                switch (key) {
                    case 14:
                        return R.id.btnAQS;
                    case 15:
                        return R.id.btnFWndMaxDefrost;
                    case 16:
                        return R.id.btnRWnd;
                    case 17:
                        return R.id.btnLeftSeatCold;
                    case 18:
                        return R.id.btnLeftSeatHot;
                    case 19:
                        return R.id.btnRightSeatCold;
                    case 20:
                        return R.id.btnRightSeatHot;
                    case 21:
                        return R.id.btnManIcon;
                    case 22:
                        return R.id.btnFWndDefrost;
                    case 23:
                        return R.id.btnFanMid;
                    case 24:
                        return R.id.btnFanDown;
                    case 25:
                        return R.id.btnDownUp;
                    default:
                        switch (key) {
                            case 27:
                                return R.id.btnDownMid;
                            case 28:
                                return R.id.btnRearFanAdd;
                            case 29:
                                return R.id.btnRearFanSub;
                            case 30:
                                return R.id.btnRearLeftAirAdd;
                            case 31:
                                return R.id.btnRearLeftAirSub;
                            case 32:
                                return R.id.btnRearRightAirAdd;
                            case 33:
                                return R.id.btnRearRightAirSub;
                            case 34:
                                return R.id.btnHuafen;
                            default:
                                switch (key) {
                                    case 42:
                                        return R.id.btnNanoe;
                                    case 43:
                                        return R.id.btnFWndWiperHeat;
                                    case 44:
                                        return R.id.btnRearviewMirrorHot;
                                    case 45:
                                        return R.id.btnRearHI_LO;
                                    case 46:
                                        return R.id.btnManIconSub;
                                    case 47:
                                        return R.id.btnION;
                                    case 48:
                                        return R.id.btnBaiDong;
                                    case 49:
                                        return R.id.btnRearLock;
                                    case 50:
                                        return R.id.btnRearRearLock;
                                    case 51:
                                        return R.id.btnLeftSeatBackHot;
                                    case 52:
                                        return R.id.btnRightSeatBackHot;
                                    case 53:
                                        return R.id.btnRUpWnd;
                                    case 54:
                                        return R.id.btnAirRest;
                                    case 55:
                                        return R.id.btnRightAuto;
                                    case 56:
                                        return R.id.btnRightPower;
                                    case 57:
                                        return R.id.btnRightFanAdd;
                                    case 58:
                                        return R.id.btnRightFanSub;
                                    case 59:
                                        return R.id.btnFWndDefrostSub;
                                    case 60:
                                        return R.id.btnFanMidSub;
                                    case 61:
                                        return R.id.btnFanDownSub;
                                    case 62:
                                        return R.id.btnSync;
                                    default:
                                        switch (key) {
                                            case 100:
                                                return R.id.btnRearPower;
                                            case 101:
                                                return R.id.btnRearAuto;
                                            case 102:
                                                return R.id.btnRearFanMid;
                                            case 103:
                                                return R.id.btnRearFanDown;
                                            case 104:
                                                return R.id.btnRearManIcon;
                                            case 105:
                                                return R.id.btnRearFWndDefrost;
                                            default:
                                                switch (key) {
                                                    case 120:
                                                        return R.id.btnRearAir;
                                                    case 121:
                                                        return R.id.tvFrontSeatControl;
                                                    case 122:
                                                        return R.id.btnModeAdd;
                                                    case 123:
                                                        return R.id.btnModeSub;
                                                    default:
                                                        return 0;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    public int getKeyByBtnId(int id) {
        switch (id) {
            case R.id.btnAC /* -1609955064 */:
                return 8;
            case R.id.btnACMax /* -1609955063 */:
                return 9;
            case R.id.btnAQS /* -1609955061 */:
                return 14;
            case R.id.btnAirRest /* -1609955055 */:
                return 54;
            case R.id.btnAuto /* -1609955031 */:
                return 7;
            case R.id.btnBaiDong /* -1609955014 */:
                return 48;
            case R.id.btnCarInnerLoop /* -1609954992 */:
                return 12;
            case R.id.btnDownMid /* -1609954847 */:
                return 27;
            case R.id.btnDownUp /* -1609954846 */:
                return 25;
            case R.id.btnDual /* -1609954843 */:
                return 10;
            case R.id.btnECO /* -1609954841 */:
                return 40;
            case R.id.btnFWndDefrost /* -1609954827 */:
                return 22;
            case R.id.btnFWndDefrostSub /* -1609954826 */:
                return 59;
            case R.id.btnFWndMaxDefrost /* -1609954823 */:
                return 15;
            case R.id.btnFWndWiperHeat /* -1609954822 */:
                return 43;
            case R.id.btnFanAdd /* -1609954818 */:
                return 1;
            case R.id.btnFanDown /* -1609954817 */:
                return 24;
            case R.id.btnFanDownSub /* -1609954816 */:
                return 61;
            case R.id.btnFanMid /* -1609954815 */:
                return 23;
            case R.id.btnFanMidSub /* -1609954814 */:
                return 60;
            case R.id.btnFanSub /* -1609954813 */:
                return 2;
            case R.id.btnHuafen /* -1609954775 */:
                return 34;
            case R.id.btnION /* -1609954774 */:
                return 47;
            case R.id.btnLeftAirAdd /* -1609954741 */:
                return 3;
            case R.id.btnLeftAirSub /* -1609954740 */:
                return 4;
            case R.id.btnLeftSeatBackHot /* -1609954732 */:
                return 51;
            case R.id.btnLeftSeatCold /* -1609954731 */:
                return 17;
            case R.id.btnLeftSeatHot /* -1609954730 */:
                return 18;
            case R.id.btnManIcon /* -1609954713 */:
                return 21;
            case R.id.btnManIconSub /* -1609954712 */:
                return 46;
            case R.id.btnModeAdd /* -1609954698 */:
                return 122;
            case R.id.btnModeSub /* -1609954697 */:
                return 123;
            case R.id.btnNanoe /* -1609954692 */:
                return 42;
            case R.id.btnPower /* -1609954624 */:
            default:
                return 0;
            case R.id.btnRUpWnd /* -1609954546 */:
                return 53;
            case R.id.btnRWnd /* -1609954545 */:
                return 16;
            case R.id.btnRearAir /* -1609954537 */:
                return 120;
            case R.id.btnRearAuto /* -1609954536 */:
                return 101;
            case R.id.btnRearFWndDefrost /* -1609954532 */:
                return 105;
            case R.id.btnRearFanAdd /* -1609954531 */:
                return 28;
            case R.id.btnRearFanDown /* -1609954530 */:
                return 103;
            case R.id.btnRearFanMid /* -1609954529 */:
                return 102;
            case R.id.btnRearFanSub /* -1609954528 */:
                return 29;
            case R.id.btnRearHI_LO /* -1609954527 */:
                return 45;
            case R.id.btnRearLeftAirAdd /* -1609954526 */:
                return 30;
            case R.id.btnRearLeftAirSub /* -1609954525 */:
                return 31;
            case R.id.btnRearLock /* -1609954522 */:
                return 49;
            case R.id.btnRearManIcon /* -1609954521 */:
                return 104;
            case R.id.btnRearPower /* -1609954518 */:
                return 100;
            case R.id.btnRearRearLock /* -1609954514 */:
                return 50;
            case R.id.btnRearRightAirAdd /* -1609954513 */:
                return 32;
            case R.id.btnRearRightAirSub /* -1609954512 */:
                return 33;
            case R.id.btnRearviewMirrorHot /* -1609954502 */:
                return 44;
            case R.id.btnRightAirAdd /* -1609954486 */:
                return 5;
            case R.id.btnRightAirSub /* -1609954485 */:
                return 6;
            case R.id.btnRightAuto /* -1609954484 */:
                return 55;
            case R.id.btnRightFanAdd /* -1609954482 */:
                return 57;
            case R.id.btnRightFanSub /* -1609954479 */:
                return 58;
            case R.id.btnRightPower /* -1609954477 */:
                return 56;
            case R.id.btnRightSeatBackHot /* -1609954471 */:
                return 52;
            case R.id.btnRightSeatCold /* -1609954470 */:
                return 19;
            case R.id.btnRightSeatHot /* -1609954469 */:
                return 20;
            case R.id.btnSync /* -1609954411 */:
                return 62;
            case R.id.btnWheelHot /* -1609954376 */:
                return 37;
            case R.id.lytHighLanderRearAir /* -1609953399 */:
                return 38;
            case R.id.tvFrontSeatControl /* -1609952554 */:
                return 121;
        }
    }
}
