package com.szchoiceway.canbus.wyd;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.CanbusRecDataService;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class WydCarInforCan extends View implements CanbusRecDataService.OnCanProcessCmd2 {
    public static final byte CAN_BASIC_INFO_CMD = -1;
    private static final String TAG = "WydCarInforCan";
    private static final int WHAT_REFRESH_BASIC_UI = 4133;
    private static CanApp mApp;
    private byte byEngineSpeedH;
    private byte byEngineSpeedL;
    public int consumption_unit;
    public int distance_unit;
    private int iCarSpeed;
    public int[] iTirePressure;
    private String mLFTirePressure;
    private String mOilConsumption;
    private String mOutsideTemp;
    protected Handler mProcessHandler;
    private String mRFTirePressure;
    private String mRLTirePressure;
    private String mRRTirePressure;
    private String mRange;
    private String mWaterTemper;
    public int pressure_unit;
    public int speed_unit;
    public int temperature_unit;

    public WydCarInforCan(Context context) {
        super(context);
        this.mProcessHandler = null;
        this.iCarSpeed = 0;
        this.byEngineSpeedH = (byte) 0;
        this.byEngineSpeedL = (byte) 0;
        this.mWaterTemper = "";
        this.mOutsideTemp = "";
        this.mOilConsumption = "";
        this.mRange = "";
        this.mLFTirePressure = "";
        this.mRFTirePressure = "";
        this.mRLTirePressure = "";
        this.mRRTirePressure = "";
        this.iTirePressure = new int[4];
        this.pressure_unit = 0;
        this.temperature_unit = 0;
        this.distance_unit = 0;
        this.consumption_unit = 0;
        this.speed_unit = -1;
        mApp = (CanApp) this.mContext.getApplicationContext();
        CanbusRecDataService.setOnCanProcessCmd2(this);
        startProcessCmdThread();
        Log.i(TAG, "*******WydCarInforCan*******");
    }

    @Override // com.szchoiceway.canbus.CanbusRecDataService.OnCanProcessCmd2
    public void processCmd2(byte[] bydata) {
        Log.i(TAG, "***processCmd***: " + EventUtils.bytesToHexString(bydata));
        try {
            Handler handler = this.mProcessHandler;
            if (handler != null) {
                this.mProcessHandler.sendMessage(handler.obtainMessage(0, bydata));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startProcessCmdThread() {
        if (this.mProcessHandler == null) {
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.wyd.WydCarInforCan.1
                @Override // java.lang.Runnable
                public void run() {
                    Looper.prepare();
                    WydCarInforCan.this.mProcessHandler = new Handler() { // from class: com.szchoiceway.canbus.wyd.WydCarInforCan.1.1
                        @Override // android.os.Handler
                        public void handleMessage(Message msg) {
                            if (msg.what == 256) {
                                Looper.myLooper().quit();
                                WydCarInforCan.this.mProcessHandler = null;
                                return;
                            }
                            byte[] bArr = (byte[]) msg.obj;
                            if (bArr == null || bArr.length <= 0) {
                                return;
                            }
                            try {
                                processCmd(bArr);
                            } catch (Exception e) {
                                Log.i(WydCarInforCan.TAG, "processCmd error: " + e.toString());
                            }
                        }

                        public void processCmd(byte[] bydata) {
                            if (bydata[1] != -1) {
                                return;
                            }
                            OnHandleCanCarInfoCmd(bydata);
                        }

                        public void OnHandleCanCarInfoCmd(byte[] byData) {
                            switch (byData[3]) {
                                case 1:
                                    OnHandleCanCarSpeedInfoCmd(byData);
                                    break;
                                case 2:
                                    OnHandleCanCarEngineSpeedCmd(byData);
                                    break;
                                case 3:
                                    int i = (byData[4] & 255) - 40;
                                    if ((byData[5] & 255) == 1) {
                                        WydCarInforCan.this.mWaterTemper = i + "°F";
                                    } else {
                                        WydCarInforCan.this.mWaterTemper = i + "°C";
                                    }
                                    if ((byData[4] & 255) == 255) {
                                        WydCarInforCan.this.mWaterTemper = "";
                                    }
                                    sendCarInforBroadcast();
                                    break;
                                case 4:
                                    int i2 = (byData[4] & 255) - 40;
                                    if ((byData[5] & 255) == 1) {
                                        WydCarInforCan.this.mOutsideTemp = i2 + "°F";
                                    } else {
                                        WydCarInforCan.this.mOutsideTemp = i2 + "°C";
                                    }
                                    if ((byData[4] & 255) == 255) {
                                        WydCarInforCan.this.mOutsideTemp = "";
                                    }
                                    sendCarInforBroadcast();
                                    break;
                                case 5:
                                    int i3 = ((byData[4] & 255) * 256) + (byData[5] & 255);
                                    int i4 = byData[6] & 255;
                                    if (i4 == 2) {
                                        WydCarInforCan.this.mOilConsumption = String.format(Locale.CHINA, "%.1f MPG", Double.valueOf(((double) i3) * 0.1d));
                                    } else if (i4 == 1) {
                                        WydCarInforCan.this.mOilConsumption = String.format(Locale.CHINA, "%.1f L/100KM", Double.valueOf(((double) i3) * 0.1d));
                                    } else {
                                        WydCarInforCan.this.mOilConsumption = String.format(Locale.CHINA, "%.1f km/L", Double.valueOf(((double) i3) * 0.1d));
                                    }
                                    if (i3 == 65535) {
                                        WydCarInforCan.this.mOilConsumption = "";
                                    }
                                    Log.i(WydCarInforCan.TAG, "OnHandleCanCarInfoCmd mOilConsumption: " + WydCarInforCan.this.mOilConsumption + ", iOilUnit = " + i4);
                                    sendCarInforBroadcast();
                                    break;
                                case 6:
                                    int i5 = ((byData[4] & 255) * 256) + (byData[5] & 255);
                                    int i6 = byData[6] & 255;
                                    if (i6 == 1) {
                                        WydCarInforCan.this.mRange = i5 + " mile";
                                    } else {
                                        WydCarInforCan.this.mRange = i5 + " km";
                                    }
                                    if (i5 == 65535) {
                                        WydCarInforCan.this.mRange = "";
                                    }
                                    Log.i(WydCarInforCan.TAG, "OnHandleCanCarInfoCmd mRange: " + WydCarInforCan.this.mRange + ", iRangeUnit" + i6);
                                    sendCarInforBroadcast();
                                    break;
                                case 7:
                                    OnHandleCanCarTmpsInforCmd(byData);
                                    break;
                            }
                        }

                        public void OnHandleCanCarSpeedInfoCmd(byte[] bydata) {
                            if (bydata.length < 5) {
                                return;
                            }
                            WydCarInforCan.this.iCarSpeed = ((bydata[4] & 255) * 256) + (bydata[5] & 255);
                            int i = bydata[6] & 255;
                            if (WydCarInforCan.this.speed_unit != i) {
                                WydCarInforCan.this.speed_unit = i;
                                SystemProperties.set("zxw.wyd.can.carspeed.unit", i == 1 ? "mph" : "km/h");
                            }
                            byte[] bArr = {(byte) WydCarInforCan.this.iCarSpeed, WydCarInforCan.this.byEngineSpeedH, WydCarInforCan.this.byEngineSpeedL};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            WydCarInforCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarEngineSpeedCmd(byte[] bydata) {
                            if (bydata.length < 5) {
                                return;
                            }
                            WydCarInforCan.this.byEngineSpeedH = (byte) (bydata[4] & 255);
                            WydCarInforCan.this.byEngineSpeedL = (byte) (bydata[5] & 255);
                            byte[] bArr = {(byte) WydCarInforCan.this.iCarSpeed, bydata[4], bydata[5]};
                            Intent intent = new Intent("com.szchoiceway.eventcenter.EventUtils.MCU_CAR_CAN_INFO");
                            intent.putExtra("EventUtils.CAR_CAN_DATA", bArr);
                            WydCarInforCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void OnHandleCanCarTmpsInforCmd(byte[] bydata) {
                            float f;
                            String str;
                            Log.i(WydCarInforCan.TAG, "OnHandleCanCarTmpsInforCmd: " + EventUtils.bytesToHexString(bydata));
                            if (bydata.length < 8) {
                                return;
                            }
                            WydCarInforCan.this.iTirePressure[0] = bydata[4] & 255;
                            WydCarInforCan.this.iTirePressure[1] = bydata[5] & 255;
                            WydCarInforCan.this.iTirePressure[2] = bydata[6] & 255;
                            WydCarInforCan.this.iTirePressure[3] = bydata[7] & 255;
                            WydCarInforCan.this.pressure_unit = bydata[8] & 255;
                            if (WydCarInforCan.this.pressure_unit == 2) {
                                f = 0.1f;
                                str = " bar";
                            } else if (WydCarInforCan.this.pressure_unit == 1) {
                                f = 0.2f;
                                str = " psi";
                            } else {
                                f = 5.0f;
                                str = " kpa";
                            }
                            if (WydCarInforCan.this.iTirePressure[0] == 255) {
                                WydCarInforCan.this.mLFTirePressure = "--";
                            } else if (WydCarInforCan.this.pressure_unit != 0) {
                                WydCarInforCan.this.mLFTirePressure = String.format(Locale.CHINA, "%.1f" + str, Float.valueOf(WydCarInforCan.this.iTirePressure[0] * f));
                            } else {
                                WydCarInforCan.this.mLFTirePressure = (WydCarInforCan.this.iTirePressure[0] * 5) + str;
                            }
                            if (WydCarInforCan.this.iTirePressure[1] == 255) {
                                WydCarInforCan.this.mRFTirePressure = "--";
                            } else if (WydCarInforCan.this.pressure_unit != 0) {
                                WydCarInforCan.this.mRFTirePressure = String.format(Locale.CHINA, "%.1f" + str, Float.valueOf(WydCarInforCan.this.iTirePressure[1] * f));
                            } else {
                                WydCarInforCan.this.mRFTirePressure = (WydCarInforCan.this.iTirePressure[1] * 5) + str;
                            }
                            if (WydCarInforCan.this.iTirePressure[2] == 255) {
                                WydCarInforCan.this.mRLTirePressure = "--";
                            } else if (WydCarInforCan.this.pressure_unit != 0) {
                                WydCarInforCan.this.mRLTirePressure = String.format(Locale.CHINA, "%.1f" + str, Float.valueOf(WydCarInforCan.this.iTirePressure[2] * f));
                            } else {
                                WydCarInforCan.this.mRLTirePressure = (WydCarInforCan.this.iTirePressure[2] * 5) + str;
                            }
                            if (WydCarInforCan.this.iTirePressure[3] == 255) {
                                WydCarInforCan.this.mRRTirePressure = "--";
                            } else if (WydCarInforCan.this.pressure_unit != 0) {
                                WydCarInforCan.this.mRRTirePressure = String.format(Locale.CHINA, "%.1f" + str, Float.valueOf(WydCarInforCan.this.iTirePressure[3] * f));
                            } else {
                                WydCarInforCan.this.mRRTirePressure = (WydCarInforCan.this.iTirePressure[3] * 5) + str;
                            }
                            Intent intent = new Intent(EventUtils.ACTION_WYD_CAN_TPMS_INFOR_EVT);
                            intent.putExtra(EventUtils.EXTRA_FL_TPMS_DATA, WydCarInforCan.this.mLFTirePressure);
                            intent.putExtra(EventUtils.EXTRA_FR_TPMS_DATA, WydCarInforCan.this.mRFTirePressure);
                            intent.putExtra(EventUtils.EXTRA_RL_TPMS_DATA, WydCarInforCan.this.mRLTirePressure);
                            intent.putExtra(EventUtils.EXTRA_RR_TPMS_DATA, WydCarInforCan.this.mRRTirePressure);
                            WydCarInforCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }

                        public void sendCarInforBroadcast() {
                            Intent intent = new Intent(EventUtils.ACTION_WYD_WIDGETS_CAR_INFOR_EVT);
                            intent.putExtra(EventUtils.EXTRA_Oil_Param, WydCarInforCan.this.mOilConsumption);
                            intent.putExtra(EventUtils.EXTRA_WaterTemp_Param, WydCarInforCan.this.mWaterTemper);
                            intent.putExtra(EventUtils.EXTRA_Outside_Temp_Param, WydCarInforCan.this.mOutsideTemp);
                            intent.putExtra(EventUtils.EXTRA_Range_Param, WydCarInforCan.this.mRange);
                            WydCarInforCan.this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
                        }
                    };
                    Looper.loop();
                }
            }).start();
        }
    }
}
