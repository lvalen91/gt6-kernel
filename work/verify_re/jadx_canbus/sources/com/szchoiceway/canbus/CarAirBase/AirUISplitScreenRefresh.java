package com.szchoiceway.canbus.CarAirBase;

import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.HorizonSeekBar;
import com.szchoiceway.view.TempView;
import com.szchoiceway.view.VerticalSeekBar;

/* JADX INFO: loaded from: classes.dex */
public class AirUISplitScreenRefresh {
    public static final int CAR_INNER_LOOP_TAG_WITH_A_TEXT = 100;
    private static AirUISplitScreenRefresh mInstance = new AirUISplitScreenRefresh();

    private AirUISplitScreenRefresh() {
    }

    public static AirUISplitScreenRefresh getInstance() {
        return mInstance;
    }

    public void OnRefreshCanAirInfo(CarAirState carAirState, FragmentCarAirSplitScreen baseCan) {
        refreshFrontAirUI(carAirState, baseCan);
        refreshCarLoop(carAirState, baseCan);
        refreshFanMode(carAirState, baseCan);
        refreshTemp(carAirState, baseCan);
        refreshSeat(carAirState, baseCan);
        refreshRearAirUI(carAirState, baseCan);
    }

    public void refreshFrontAirUI(CarAirState carAirState, FragmentCarAirSplitScreen baseCan) {
        baseCan.setAirBtnColor(R.id.btnAC, carAirState.bAcOn);
        View viewFindViewById = baseCan.getCarAirView().findViewById(R.id.tvAutoLo);
        if (carAirState.bAutoLOOn) {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            baseCan.setAirBtnColor(R.id.btnAuto, true);
        } else {
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            baseCan.setAirBtnColor(R.id.btnAuto, carAirState.bSmallAutoOn);
        }
        baseCan.setAirBtnColor(R.id.btnRightAuto, carAirState.bRightAuto);
        baseCan.setAirBtnColor(R.id.btnACMax, carAirState.bAcMax);
        baseCan.setAirBtnColor(R.id.btnRWnd, carAirState.bRearOn);
        baseCan.setAirBtnColor(R.id.btnPower, carAirState.bAirOn);
        baseCan.setAirBtnColor(R.id.btnFWndMaxDefrost, carAirState.bMaxFrontOn);
        baseCan.setAirBtnColor(R.id.btnDual, carAirState.bDualOn);
        baseCan.setAirBtnColor(R.id.btnSync, !carAirState.bDualOn);
        baseCan.setAirBtnColor(R.id.btnRearLock, carAirState.bRearLock);
        baseCan.setAirBtnColor(R.id.btnRearRearLock, carAirState.bRearLock);
        baseCan.setAirBtnColor(R.id.btnHuafen, carAirState.bHuaFenOn);
        baseCan.setAirBtnColor(R.id.btnNanoe, carAirState.bNanoeOn);
        baseCan.setAirBtnColor(R.id.btnFWndWiperHeat, carAirState.bFrontHotOn);
        baseCan.setAirBtnColor(R.id.btnAQS, carAirState.bAQSInCircle);
        baseCan.setAirBtnColor(R.id.btnION, carAirState.bAirPurifier);
        baseCan.setAirBtnColor(R.id.btnBaiDong, carAirState.bAutoBaiDong);
        baseCan.setAirBtnColor(R.id.btnRUpWnd, carAirState.bRUpWnd);
        baseCan.setAirBtnColor(R.id.btnWheelHot, carAirState.bWheelHeat);
        baseCan.setAirBtnColor(R.id.btnAirRest, carAirState.bRest);
        baseCan.setAirBtnColor(R.id.btnRightPower, carAirState.bRightAirOn);
        setAirFanLevel(carAirState, baseCan);
        setAirRightFanLevel(carAirState, baseCan);
    }

    public void refreshRearAirUI(CarAirState carAirState, FragmentCarAirSplitScreen baseCan) {
        Log.i("TAG", "refreshRearAirUI:bRearFunDirectLevel ==  " + carAirState.bRearFunDirectFoot + "," + carAirState.bRearFunDirectLevel);
        baseCan.setAirBtnColor(R.id.btnRearAuto, carAirState.bRearAutoOn);
        baseCan.setAirBtnColor(R.id.btnRearPower, carAirState.bRearAirOn);
        baseCan.setAirBtnColor(R.id.btnRearFanMid, carAirState.bRearFunDirectLevel);
        baseCan.setAirBtnColor(R.id.btnRearFanDown, carAirState.bRearFunDirectFoot);
        baseCan.setAirBtnColor(R.id.btnRearFWndDefrost, carAirState.bRearFunDirectHead);
        baseCan.setAirBtnColor(R.id.btnRearRearLock, carAirState.bRearRearLock);
        View carAirView = baseCan.getCarAirView();
        if (carAirView != null) {
            TextView textView = (TextView) carAirView.findViewById(R.id.tvRearFanAuto);
            if (carAirState.bRearLeftAuto) {
                if (textView != null) {
                    textView.setVisibility(0);
                }
            } else if (textView != null) {
                textView.setVisibility(8);
            }
        }
        setRearAirFanLevel(carAirState, baseCan);
    }

    public void refreshCarLoop(CarAirState carAirState, FragmentCarAirSplitScreen baseCan) {
        int refreshTypeTagByKey = baseCan.getRefreshTypeTagByKey(12);
        View carAirView = baseCan.getCarAirView();
        if (refreshTypeTagByKey == 100) {
            View viewFindViewById = carAirView.findViewById(R.id.tvAutoCarInnerLoop);
            if (viewFindViewById != null) {
                if (carAirState.bAQSInCircle) {
                    viewFindViewById.setVisibility(0);
                    baseCan.setAirBtnColor(R.id.btnCarInnerLoop, true);
                } else {
                    viewFindViewById.setVisibility(8);
                    baseCan.setAirBtnColor(R.id.btnCarInnerLoop, carAirState.bOutCircleOn);
                }
            }
        } else {
            baseCan.setAirBtnColor(R.id.btnCarInnerLoop, carAirState.bOutCircleOn);
        }
        baseCan.setAirBtnColor(R.id.btnCarOutsideLoop, !carAirState.bOutCircleOn);
    }

    public void refreshFanMode(CarAirState carAirState, FragmentCarAirSplitScreen baseCan) {
        boolean z;
        baseCan.setAirBtnColor(R.id.btnFanMid, carAirState.bFunDirectLevel);
        baseCan.setAirBtnColor(R.id.btnFanDown, carAirState.bFunDirectFoot);
        baseCan.setAirBtnColor(R.id.btnFWndDefrost, carAirState.bFunDirectHead);
        baseCan.setAirBtnColor(R.id.btnDownUp, carAirState.bFunDirectHeadFoot);
        baseCan.setAirBtnColor(R.id.btnDownMid, carAirState.bFunDirectLevelFoot);
        baseCan.setAirBtnColor(R.id.btnFWndDefrostSub, carAirState.bFunDirectHead_Right);
        baseCan.setAirBtnColor(R.id.btnFanMidSub, carAirState.bFunDirectLevel_Right);
        baseCan.setAirBtnColor(R.id.btnFanDownSub, carAirState.bFunDirectFoot_Right);
        View carAirView = baseCan.getCarAirView();
        if (carAirView != null) {
            TextView textView = (TextView) carAirView.findViewById(R.id.tvFanAuto);
            if (carAirState.bFanDirection) {
                if (textView != null) {
                    textView.setVisibility(0);
                }
            } else if (textView != null) {
                textView.setVisibility(8);
            }
        }
        boolean z2 = true;
        if (baseCan.bFunHeadOld != carAirState.bFunDirectHead) {
            baseCan.bFunHeadOld = carAirState.bFunDirectHead;
            z = true;
        } else {
            z = false;
        }
        if (baseCan.bFunLevelOld != carAirState.bFunDirectLevel) {
            baseCan.bFunLevelOld = carAirState.bFunDirectLevel;
            z = true;
        }
        if (baseCan.bFunFootOld != carAirState.bFunDirectFoot) {
            baseCan.bFunFootOld = carAirState.bFunDirectFoot;
        } else {
            z2 = z;
        }
        if (z2) {
            baseCan.setAirWindModeAnimStart(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[Catch: Exception -> 0x003e, TRY_LEAVE, TryCatch #0 {Exception -> 0x003e, blocks: (B:9:0x0038, B:13:0x0042), top: B:22:0x0038 }] */
    public void refreshTemp(CarAirState carAirState, FragmentCarAirSplitScreen baseCan) {
        View carAirView = baseCan.getCarAirView();
        TempView tempView = (TempView) carAirView.findViewById(R.id.vwLeftTemp);
        TempView tempView2 = (TempView) carAirView.findViewById(R.id.vwRightTemp);
        if (tempView != null) {
            tempView.setText(carAirState.m_byLeftTemp);
        }
        if (tempView2 != null) {
            tempView2.setText(carAirState.m_byRighTemp);
        }
        TempView tempView3 = (TempView) carAirView.findViewById(R.id.vwRearLeftTemp);
        TempView tempView4 = (TempView) carAirView.findViewById(R.id.vwRearRightTemp);
        if (tempView3 != null) {
            try {
                tempView3.setText(carAirState.m_byRearLeftTemp);
                if (tempView4 != null) {
                    tempView4.setText(carAirState.m_byRearRighTemp);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (tempView4 != null) {
            tempView4.setText(carAirState.m_byRearRighTemp);
        }
        TextView textView = (TextView) carAirView.findViewById(R.id.tvRearLeftTemp);
        TextView textView2 = (TextView) carAirView.findViewById(R.id.tvRearRightTemp);
        if (textView != null) {
            textView.setText(carAirState.m_byRearLeftTemp);
        }
        if (textView2 != null) {
            textView2.setText(carAirState.m_byRearRighTemp);
        }
    }

    public void refreshSeat(CarAirState carAirState, FragmentCarAirSplitScreen baseCan) {
        View carAirView = baseCan.getCarAirView();
        int i = carAirState.bLeftSeatHotLevel;
        baseCan.setAirBtnColor(R.id.btnLeftSeatHot, carAirState.bLeftSeatHotLevel > 0);
        TextView textView = (TextView) carAirView.findViewById(R.id.tvLeftSeatHot);
        if (i != 0) {
            if ((i == 1 || i == 2 || i == 3 || i == 4) && textView != null) {
                textView.setText("" + i);
            }
        } else if (textView != null) {
            textView.setText("");
        }
        int i2 = carAirState.bRightSeatHotLevel;
        baseCan.setAirBtnColor(R.id.btnRightSeatHot, carAirState.bRightSeatHotLevel > 0);
        TextView textView2 = (TextView) carAirView.findViewById(R.id.tvRightSeatHot);
        if (i2 != 0) {
            if ((i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) && textView2 != null) {
                textView2.setText("" + i2);
            }
        } else if (textView2 != null) {
            textView2.setText("");
        }
        int i3 = carAirState.byLeftColdLevel;
        baseCan.setAirBtnColor(R.id.btnLeftSeatCold, carAirState.byLeftColdLevel > 0);
        TextView textView3 = (TextView) carAirView.findViewById(R.id.tvLeftSeatCold);
        if (i3 != 0) {
            if ((i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) && textView3 != null) {
                textView3.setText("" + i3);
            }
        } else if (textView3 != null) {
            textView3.setText("");
        }
        int i4 = carAirState.byRightColdLevel;
        baseCan.setAirBtnColor(R.id.btnRightSeatCold, carAirState.byRightColdLevel > 0);
        TextView textView4 = (TextView) carAirView.findViewById(R.id.tvRightSeatCold);
        if (i4 != 0) {
            if ((i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4) && textView4 != null) {
                textView4.setText("" + i4);
            }
        } else if (textView4 != null) {
            textView4.setText("");
        }
        int i5 = carAirState.iLeftSeatBackHot;
        baseCan.setAirBtnColor(R.id.btnLeftSeatBackHot, carAirState.iLeftSeatBackHot > 0);
        TextView textView5 = (TextView) carAirView.findViewById(R.id.tvLeftSeatBackHot);
        if (i5 != 0) {
            if ((i5 == 1 || i5 == 2 || i5 == 3) && textView5 != null) {
                textView5.setText("" + i5);
            }
        } else if (textView5 != null) {
            textView5.setText("");
        }
        int i6 = carAirState.iRightSeatBackHot;
        baseCan.setAirBtnColor(R.id.btnRightSeatBackHot, carAirState.iRightSeatBackHot > 0);
        TextView textView6 = (TextView) carAirView.findViewById(R.id.tvRightSeatBackHot);
        if (i6 != 0) {
            if ((i6 == 1 || i6 == 2 || i6 == 3) && textView6 != null) {
                textView6.setText("" + i6);
            }
        } else if (textView6 != null) {
            textView6.setText("");
        }
        ImageView imageView = (ImageView) carAirView.findViewById(R.id.imgLeftSeatHot);
        if (imageView != null && i <= 3) {
            imageView.setImageLevel(i);
        }
        ImageView imageView2 = (ImageView) carAirView.findViewById(R.id.imgRightSeatHot);
        if (imageView2 != null && i2 <= 3) {
            imageView2.setImageLevel(i2);
        }
        ImageView imageView3 = (ImageView) carAirView.findViewById(R.id.imgLeftSeatHotColdBig);
        ImageView imageView4 = (ImageView) carAirView.findViewById(R.id.imgRightSeatHotColdBig);
        if (imageView3 != null) {
            if (carAirState.bLeftSeatHotLevel == 0 && carAirState.byLeftColdLevel == 0) {
                imageView3.setVisibility(8);
            }
            if (carAirState.bLeftSeatHotLevel > 0 && carAirState.bLeftSeatHotLevel < 4) {
                imageView3.setVisibility(0);
                imageView3.setImageLevel(carAirState.bLeftSeatHotLevel - 1);
            }
            if (carAirState.byLeftColdLevel > 0 && carAirState.byLeftColdLevel < 4) {
                imageView3.setVisibility(0);
                imageView3.setImageLevel(carAirState.byLeftColdLevel + 2);
            }
        }
        if (imageView4 != null) {
            if (carAirState.bRightSeatHotLevel == 0 && carAirState.byRightColdLevel == 0) {
                imageView4.setVisibility(8);
            }
            if (carAirState.bRightSeatHotLevel > 0 && carAirState.bRightSeatHotLevel < 4) {
                imageView4.setVisibility(0);
                imageView4.setImageLevel(carAirState.bRightSeatHotLevel - 1);
            }
            if (carAirState.byRightColdLevel <= 0 || carAirState.byRightColdLevel >= 4) {
                return;
            }
            imageView4.setVisibility(0);
            imageView4.setImageLevel(carAirState.byRightColdLevel + 2);
        }
    }

    private void setAirFanLevel(CarAirState carAirState, FragmentCarAirSplitScreen baseCan) {
        View carAirView = baseCan.getCarAirView();
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) carAirView.findViewById(R.id.HZSbAirLevel);
        if (horizonSeekBar != null) {
            int i = carAirState.byMaxFunStrengthStall;
            if (horizonSeekBar != null) {
                horizonSeekBar.setMax(i);
            }
            int i2 = carAirState.byFunStrength;
            if (i2 > i || carAirState.bFunStrengthAuto) {
                horizonSeekBar.setDrawText("A");
            } else {
                horizonSeekBar.setDrawText("" + i2);
            }
            horizonSeekBar.setProgress(i2);
        }
        VerticalSeekBar verticalSeekBar = (VerticalSeekBar) carAirView.findViewById(R.id.VTSbAirLevel);
        if (verticalSeekBar != null) {
            int i3 = carAirState.byMaxFunStrengthStall;
            if (verticalSeekBar != null) {
                verticalSeekBar.setMax(i3);
            }
            int i4 = carAirState.byFunStrength;
            if (i4 > i3 || carAirState.bFunStrengthAuto) {
                verticalSeekBar.setDrawText("A");
            } else {
                verticalSeekBar.setDrawText("" + i4);
            }
            verticalSeekBar.setProgress(i4);
        }
        TextView textView = (TextView) carAirView.findViewById(R.id.tvFanLevel);
        if (textView != null) {
            int i5 = carAirState.byFunStrength;
            if (carAirState.bFunStrengthAuto) {
                textView.setText("A");
            } else {
                textView.setText(Integer.toString(i5));
            }
        }
    }

    private void setAirRightFanLevel(CarAirState carAirState, FragmentCarAirSplitScreen baseCan) {
        View carAirView = baseCan.getCarAirView();
        VerticalSeekBar verticalSeekBar = (VerticalSeekBar) carAirView.findViewById(R.id.VTSbRightAirLevel);
        if (verticalSeekBar != null) {
            int i = carAirState.byMaxFunStrengthStall;
            if (verticalSeekBar != null) {
                verticalSeekBar.setMax(i);
            }
            int i2 = carAirState.byRightFunStrength;
            if (i2 > i || carAirState.bFunStrengthAuto) {
                verticalSeekBar.setDrawText("A");
            } else {
                verticalSeekBar.setDrawText("" + i2);
            }
            verticalSeekBar.setProgress(i2);
        }
        TextView textView = (TextView) carAirView.findViewById(R.id.tvRightFanLevel);
        if (textView != null) {
            int i3 = carAirState.byRightFunStrength;
            if (carAirState.bFunStrengthAuto) {
                textView.setText("A");
            } else {
                textView.setText(Integer.toString(i3));
            }
        }
    }

    private void setRearAirFanLevel(CarAirState carAirState, FragmentCarAirSplitScreen baseCan) {
        HorizonSeekBar horizonSeekBar = (HorizonSeekBar) baseCan.getCarAirView().findViewById(R.id.HZSbRearAirLevel);
        if (horizonSeekBar == null) {
            return;
        }
        int i = carAirState.bRearMaxFanLevel;
        horizonSeekBar.setMax(i);
        int i2 = carAirState.byRearFunStrength;
        if (i2 > i) {
            horizonSeekBar.setDrawText("A");
        } else {
            horizonSeekBar.setDrawText("" + i2);
        }
        horizonSeekBar.setProgress(i2);
    }
}
