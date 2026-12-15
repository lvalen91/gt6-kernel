package com.szchoiceway.canbus.DaZhong;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes.dex */
public class FragmentTuGuanCarInfo extends FragmentCanBase {
    private static final int REFRESH_WC_CARINFO = 4369;
    private static final int REQUEST_INFO = 4370;
    private static String TAG = "FragmentTuGuanCarInfo";
    public static CarAirStruct mCarAirStruct;
    private View mView = null;
    private boolean mInitVar = false;
    private CarSetModule mModule = new CarSetModule();
    private TextView mBSafetybelt = null;
    private TextView mBTrunk = null;
    private TextView mBHandBrake = null;
    private TextView mBLeaner = null;
    private TextView mBOilMass = null;
    private TextView mBOutTemp = null;
    private TextView mBVoltage = null;
    private TextView mBSpeed = null;
    private TextView mBLiquid = null;
    private TextView mBOilWarning = null;
    private TextView mBVWarning = null;
    private ImageView mBZuoQian = null;
    private ImageView mBZuoHou = null;
    private ImageView mBYouQian = null;
    private ImageView mBYouHou = null;
    private ImageView mBHouGai = null;
    private ImageView mBQianGai = null;
    private ImageView mImageSafetybelt = null;
    private ImageView mImageHandBrake = null;
    private ImageView mImageLeaner = null;
    private ImageView mImageOil = null;
    private ImageView mImageV = null;
    private boolean[] b = null;
    private byte[] speedAndTmp = null;
    private int mWidth = 0;
    private int mHeight = 0;
    private boolean bYouTaiCar = false;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.FragmentTuGuanCarInfo.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4096) {
                FragmentTuGuanCarInfo.this.OnRefreshCarSetInofo();
                return;
            }
            if (i == 4369) {
                FragmentTuGuanCarInfo.this.onRefreshWcCarInfo();
                FragmentTuGuanCarInfo.this.mhandler.removeMessages(4369);
                FragmentTuGuanCarInfo.this.mhandler.sendEmptyMessageDelayed(4369, 500L);
            } else {
                if (i != FragmentTuGuanCarInfo.REQUEST_INFO) {
                    return;
                }
                FragmentTuGuanCarInfo.this.SendCmdLstToCanbus(new byte[]{-112, 2, 65, 1});
                FragmentTuGuanCarInfo.this.SendCmdLstToCanbus(new byte[]{-112, 2, 65, 2});
                FragmentTuGuanCarInfo.this.SendCmdLstToCanbus(new byte[]{-112, 2, 65, 3});
                FragmentTuGuanCarInfo.this.mhandler.removeMessages(FragmentTuGuanCarInfo.REQUEST_INFO);
                FragmentTuGuanCarInfo.this.mhandler.sendEmptyMessageDelayed(FragmentTuGuanCarInfo.REQUEST_INFO, 1000L);
            }
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        registerReceiver();
        this.mInitVar = true;
        mCarAirStruct = Golf7CanService.getmCarAirStruct();
        if (this.mCustomerType == 1 && (this.mLogoType == 19 || this.mLogoType == 131 || this.mLogoType == 132 || this.mLogoType == 129 || this.mLogoType == 128)) {
            this.mhandler.sendEmptyMessageDelayed(4369, 1000L);
        } else {
            this.mhandler.sendEmptyMessageDelayed(REQUEST_INFO, 1000L);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        unregisterReceiver();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.d(TAG, "****onResume****");
        super.onResume();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.FragmentTuGuanCarInfo.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentTuGuanCarInfo.TAG, "Thread run");
                    FragmentTuGuanCarInfo.this.registerReceiver();
                    FragmentTuGuanCarInfo.this.OnRefreshCarSetInofo();
                    FragmentTuGuanCarInfo.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_car_info_main_tuguan, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        this.mBSafetybelt = (TextView) view.findViewById(R.id.bSafetybelt);
        this.mBTrunk = (TextView) view.findViewById(R.id.bTrunk);
        this.mBHandBrake = (TextView) view.findViewById(R.id.bHandBrake);
        this.mBLeaner = (TextView) view.findViewById(R.id.bLeaner);
        this.mBOilMass = (TextView) view.findViewById(R.id.bOilMass);
        this.mBVoltage = (TextView) view.findViewById(R.id.bVoltage);
        this.mBOutTemp = (TextView) view.findViewById(R.id.bOutTemp);
        this.mBLiquid = (TextView) view.findViewById(R.id.bLeanerT);
        this.mBOilWarning = (TextView) view.findViewById(R.id.bOilWarning);
        this.mBVWarning = (TextView) view.findViewById(R.id.bTextV);
        this.mImageLeaner = (ImageView) view.findViewById(R.id.bImageLeaner);
        this.mImageOil = (ImageView) view.findViewById(R.id.bImageOil);
        this.mImageV = (ImageView) view.findViewById(R.id.bImageV);
        this.mImageHandBrake = (ImageView) view.findViewById(R.id.imageHandBrake);
        this.mImageSafetybelt = (ImageView) view.findViewById(R.id.imageSafetybelt);
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.MCU_TUGUAN_CAR_BODY_CAN_INFO);
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class CarSetModule extends BroadcastReceiver {
        CarSetModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals(EventUtils.MCU_TUGUAN_CAR_BODY_CAN_INFO)) {
                FragmentTuGuanCarInfo.this.speedAndTmp = intent.getByteArrayExtra(EventUtils.TUGUAN_CAR_BODY_CAN_INFO);
                FragmentTuGuanCarInfo.this.OnRefreshCarSetInofo();
                FragmentTuGuanCarInfo.this.mhandler.sendEmptyMessage(4096);
            }
        }
    }

    void OnRefreshCarSetInofo() {
        int i;
        int i2;
        byte[] bArr = this.speedAndTmp;
        if (bArr == null) {
            return;
        }
        byte b = bArr[3];
        if (b != 1) {
            if (b == 2) {
                float f = (int) (((bArr[7] & 255) | ((bArr[6] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) * 0.01f);
                TextView textView = this.mBSpeed;
                if (textView != null) {
                    textView.setText(String.format("%.2f", Float.valueOf(f)) + "Km/h");
                }
                byte[] bArr2 = this.speedAndTmp;
                float f2 = ((bArr2[9] & 255) | ((bArr2[8] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) * 0.01f;
                TextView textView2 = this.mBVoltage;
                if (textView2 != null) {
                    textView2.setText(String.format("%.2f", Float.valueOf(f2)) + "V");
                }
                byte[] bArr3 = this.speedAndTmp;
                if ((bArr3[10] & 128) > 0) {
                    i = (bArr3[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK;
                    i2 = (bArr3[11] & 255) - SupportMenu.USER_MASK;
                } else {
                    i = (bArr3[10] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK;
                    i2 = bArr3[11] & 255;
                }
                float f3 = (i2 | i) * 0.1f;
                TextView textView3 = this.mBOutTemp;
                if (textView3 != null) {
                    textView3.setText(String.format("%.1f", Float.valueOf(f3)) + "℃");
                }
                byte[] bArr4 = this.speedAndTmp;
                float f4 = ((bArr4[12] & 255) * 65536) + ((bArr4[13] & 255) * 256) + (bArr4[14] & 255);
                TextView textView4 = this.mBLeaner;
                if (textView4 != null) {
                    textView4.setText(f4 + "km");
                }
                float f5 = this.speedAndTmp[15] & 255;
                TextView textView5 = this.mBOilMass;
                if (textView5 != null) {
                    textView5.setText(f5 + "L");
                    return;
                }
                return;
            }
            if (b != 3) {
                return;
            }
            if ((bArr[4] & 128) > 0) {
                TextView textView6 = this.mBOilWarning;
                if (textView6 != null) {
                    textView6.setTextColor(SupportMenu.CATEGORY_MASK);
                    this.mBOilWarning.setText(R.string.lbl_oil_low);
                }
                ImageView imageView = this.mImageOil;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.tuguan_oil_d);
                }
            } else {
                TextView textView7 = this.mBOilWarning;
                if (textView7 != null) {
                    if (this.mWidth == 1920 && this.mHeight == 1080) {
                        textView7.setTextColor(-1);
                    } else {
                        textView7.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                    this.mBOilWarning.setText(R.string.lbl_normal);
                }
                ImageView imageView2 = this.mImageOil;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.tuguan_oil_n);
                }
            }
            if ((this.speedAndTmp[4] & 64) > 0) {
                TextView textView8 = this.mBVWarning;
                if (textView8 != null) {
                    textView8.setTextColor(SupportMenu.CATEGORY_MASK);
                    this.mBVWarning.setText(R.string.lbl_volftage_low);
                }
                ImageView imageView3 = this.mImageV;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.tuguan_dian_d);
                    return;
                }
                return;
            }
            TextView textView9 = this.mBVWarning;
            if (textView9 != null) {
                if (this.mWidth == 1920 && this.mHeight == 1080) {
                    textView9.setTextColor(-1);
                } else {
                    textView9.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
                this.mBVWarning.setText(R.string.lbl_normal);
            }
            ImageView imageView4 = this.mImageV;
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.tuguan_dian_n);
                return;
            }
            return;
        }
        if ((bArr[4] & 128) > 0) {
            TextView textView10 = this.mBSafetybelt;
            if (textView10 != null) {
                textView10.setTextColor(SupportMenu.CATEGORY_MASK);
                this.mBSafetybelt.setText(R.string.lbl_not_seatbelt);
            }
            this.mImageSafetybelt.setImageResource(R.drawable.dz_yc_anquandai_d);
        } else {
            TextView textView11 = this.mBSafetybelt;
            if (textView11 != null) {
                if (this.mWidth == 1920 && this.mHeight == 1080) {
                    textView11.setTextColor(-1);
                } else {
                    textView11.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
                this.mBSafetybelt.setText(R.string.lbl_normal);
            }
            ImageView imageView5 = this.mImageSafetybelt;
            if (imageView5 != null) {
                imageView5.setImageResource(R.drawable.dz_yc_anquandai_n);
            }
        }
        if ((this.speedAndTmp[4] & 64) > 0) {
            TextView textView12 = this.mBLiquid;
            if (textView12 != null) {
                textView12.setTextColor(SupportMenu.CATEGORY_MASK);
                this.mBLiquid.setText(R.string.lbl_leaner_low);
            }
            ImageView imageView6 = this.mImageLeaner;
            if (imageView6 != null) {
                imageView6.setImageResource(R.drawable.tuguan_qxy_d);
            }
        } else {
            TextView textView13 = this.mBLiquid;
            if (textView13 != null) {
                if (this.mWidth == 1920 && this.mHeight == 1080) {
                    textView13.setTextColor(-1);
                } else {
                    textView13.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
                this.mBLiquid.setText(R.string.lbl_normal);
            }
            ImageView imageView7 = this.mImageLeaner;
            if (imageView7 != null) {
                imageView7.setImageResource(R.drawable.dz_yc_qingxiye_n);
            }
        }
        if ((this.speedAndTmp[4] & 32) > 0) {
            TextView textView14 = this.mBHandBrake;
            if (textView14 != null) {
                textView14.setTextColor(SupportMenu.CATEGORY_MASK);
                this.mBHandBrake.setText(R.string.lbl_not_down);
            }
            ImageView imageView8 = this.mImageHandBrake;
            if (imageView8 != null) {
                imageView8.setImageResource(R.drawable.dz_yc_shousha_d);
            }
        } else {
            TextView textView15 = this.mBHandBrake;
            if (textView15 != null) {
                if (this.mWidth == 1920 && this.mHeight == 1080) {
                    textView15.setTextColor(-1);
                } else {
                    textView15.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
                this.mBHandBrake.setText(R.string.lbl_normal);
            }
            ImageView imageView9 = this.mImageHandBrake;
            if (imageView9 != null) {
                imageView9.setImageResource(R.drawable.dz_yc_shousha_n);
            }
        }
        if ((this.speedAndTmp[4] & 16) > 0) {
            TextView textView16 = this.mBTrunk;
            if (textView16 != null) {
                textView16.setText(R.string.lb_on);
            }
            ImageView imageView10 = this.mBHouGai;
            if (imageView10 != null) {
                imageView10.setVisibility(0);
            }
        } else {
            TextView textView17 = this.mBTrunk;
            if (textView17 != null) {
                textView17.setText(R.string.lb_off);
            }
            ImageView imageView11 = this.mBHouGai;
            if (imageView11 != null) {
                imageView11.setVisibility(8);
            }
        }
        if ((this.speedAndTmp[4] & 8) > 0) {
            ImageView imageView12 = this.mBYouHou;
            if (imageView12 != null) {
                imageView12.setVisibility(0);
            }
        } else {
            ImageView imageView13 = this.mBYouHou;
            if (imageView13 != null) {
                imageView13.setVisibility(8);
            }
        }
        if ((this.speedAndTmp[4] & 4) > 0) {
            ImageView imageView14 = this.mBZuoHou;
            if (imageView14 != null) {
                imageView14.setVisibility(0);
            }
        } else {
            ImageView imageView15 = this.mBZuoHou;
            if (imageView15 != null) {
                imageView15.setVisibility(8);
            }
        }
        if (this.bYouTaiCar) {
            if ((this.speedAndTmp[4] & 1) > 0) {
                ImageView imageView16 = this.mBYouQian;
                if (imageView16 != null) {
                    imageView16.setVisibility(0);
                }
            } else {
                ImageView imageView17 = this.mBYouQian;
                if (imageView17 != null) {
                    imageView17.setVisibility(8);
                }
            }
            if ((this.speedAndTmp[4] & 2) > 0) {
                ImageView imageView18 = this.mBZuoQian;
                if (imageView18 != null) {
                    imageView18.setVisibility(0);
                    return;
                }
                return;
            }
            ImageView imageView19 = this.mBZuoQian;
            if (imageView19 != null) {
                imageView19.setVisibility(8);
                return;
            }
            return;
        }
        if ((this.speedAndTmp[4] & 2) > 0) {
            ImageView imageView20 = this.mBYouQian;
            if (imageView20 != null) {
                imageView20.setVisibility(0);
            }
        } else {
            ImageView imageView21 = this.mBYouQian;
            if (imageView21 != null) {
                imageView21.setVisibility(8);
            }
        }
        if ((this.speedAndTmp[4] & 1) > 0) {
            ImageView imageView22 = this.mBZuoQian;
            if (imageView22 != null) {
                imageView22.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView23 = this.mBZuoQian;
        if (imageView23 != null) {
            imageView23.setVisibility(8);
        }
    }

    void onRefreshWcCarInfo() {
        if (mCarAirStruct == null || this.mCustomerType != 1) {
            return;
        }
        if (this.mLogoType == 19 || this.mLogoType == 131 || this.mLogoType == 132 || this.mLogoType == 128 || this.mLogoType == 129) {
            if (mCarAirStruct.bNotDrivingBelt) {
                TextView textView = this.mBSafetybelt;
                if (textView != null) {
                    textView.setTextColor(SupportMenu.CATEGORY_MASK);
                    this.mBSafetybelt.setText(R.string.lbl_not_seatbelt);
                }
                this.mImageSafetybelt.setImageResource(R.drawable.dz_yc_anquandai_d);
            } else {
                TextView textView2 = this.mBSafetybelt;
                if (textView2 != null) {
                    if (this.mWidth == 1920 && this.mHeight == 1080) {
                        textView2.setTextColor(-1);
                    } else {
                        textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                    this.mBSafetybelt.setText(R.string.lbl_normal);
                }
                ImageView imageView = this.mImageSafetybelt;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.dz_yc_anquandai_n);
                }
            }
            if (mCarAirStruct.bLowCleaning_Solution) {
                TextView textView3 = this.mBLiquid;
                if (textView3 != null) {
                    textView3.setTextColor(SupportMenu.CATEGORY_MASK);
                    this.mBLiquid.setText(R.string.lbl_leaner_low);
                }
                ImageView imageView2 = this.mImageLeaner;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.tuguan_qxy_d);
                }
            } else {
                TextView textView4 = this.mBLiquid;
                if (textView4 != null) {
                    if (this.mWidth == 1920 && this.mHeight == 1080) {
                        textView4.setTextColor(-1);
                    } else {
                        textView4.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                    this.mBLiquid.setText(R.string.lbl_normal);
                }
                ImageView imageView3 = this.mImageLeaner;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.dz_yc_qingxiye_n);
                }
            }
            if (mCarAirStruct.bHandbrakeOn) {
                TextView textView5 = this.mBHandBrake;
                if (textView5 != null) {
                    textView5.setTextColor(SupportMenu.CATEGORY_MASK);
                    this.mBHandBrake.setText(R.string.lbl_not_down);
                }
                ImageView imageView4 = this.mImageHandBrake;
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.dz_yc_shousha_d);
                }
            } else {
                TextView textView6 = this.mBHandBrake;
                if (textView6 != null) {
                    if (this.mWidth == 1920 && this.mHeight == 1080) {
                        textView6.setTextColor(-1);
                    } else {
                        textView6.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                    this.mBHandBrake.setText(R.string.lbl_normal);
                }
                ImageView imageView5 = this.mImageHandBrake;
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.dz_yc_shousha_n);
                }
            }
            if (mCarAirStruct.bFrontCoverOn) {
                TextView textView7 = this.mBTrunk;
                if (textView7 != null) {
                    textView7.setText(R.string.lb_on);
                }
                ImageView imageView6 = this.mBQianGai;
                if (imageView6 != null) {
                    imageView6.setVisibility(0);
                }
            } else {
                TextView textView8 = this.mBTrunk;
                if (textView8 != null) {
                    textView8.setText(R.string.lb_off);
                }
                ImageView imageView7 = this.mBQianGai;
                if (imageView7 != null) {
                    imageView7.setVisibility(8);
                }
            }
            if (mCarAirStruct.bRearCoverOn) {
                TextView textView9 = this.mBTrunk;
                if (textView9 != null) {
                    textView9.setText(R.string.lb_on);
                }
                ImageView imageView8 = this.mBHouGai;
                if (imageView8 != null) {
                    imageView8.setVisibility(0);
                }
            } else {
                TextView textView10 = this.mBTrunk;
                if (textView10 != null) {
                    textView10.setText(R.string.lb_off);
                }
                ImageView imageView9 = this.mBHouGai;
                if (imageView9 != null) {
                    imageView9.setVisibility(8);
                }
            }
            if (mCarAirStruct.bRightRearOn) {
                ImageView imageView10 = this.mBYouHou;
                if (imageView10 != null) {
                    imageView10.setVisibility(0);
                }
            } else {
                ImageView imageView11 = this.mBYouHou;
                if (imageView11 != null) {
                    imageView11.setVisibility(8);
                }
            }
            if (mCarAirStruct.bLeftRearOn) {
                ImageView imageView12 = this.mBZuoHou;
                if (imageView12 != null) {
                    imageView12.setVisibility(0);
                }
            } else {
                ImageView imageView13 = this.mBZuoHou;
                if (imageView13 != null) {
                    imageView13.setVisibility(8);
                }
            }
            if (mCarAirStruct.bRightFrontOn) {
                ImageView imageView14 = this.mBYouQian;
                if (imageView14 != null) {
                    imageView14.setVisibility(0);
                }
            } else {
                ImageView imageView15 = this.mBYouQian;
                if (imageView15 != null) {
                    imageView15.setVisibility(8);
                }
            }
            if (mCarAirStruct.bLeftFrontOn) {
                ImageView imageView16 = this.mBZuoQian;
                if (imageView16 != null) {
                    imageView16.setVisibility(0);
                }
            } else {
                ImageView imageView17 = this.mBZuoQian;
                if (imageView17 != null) {
                    imageView17.setVisibility(8);
                }
            }
            TextView textView11 = this.mBVoltage;
            if (textView11 != null) {
                textView11.setText(String.format("%.2f", Float.valueOf(mCarAirStruct.dwBatteryVoltage)) + "V");
            }
            TextView textView12 = this.mBOutTemp;
            if (textView12 != null) {
                textView12.setText(String.format("%.0f", Float.valueOf(mCarAirStruct.outsideTemp)) + "℃");
            }
            TextView textView13 = this.mBLeaner;
            if (textView13 != null) {
                textView13.setText(mCarAirStruct.dwmileage + "km");
            }
            TextView textView14 = this.mBOilMass;
            if (textView14 != null) {
                textView14.setText(mCarAirStruct.dwResidualOilContent + "L");
            }
            if (mCarAirStruct.bLowResidualOilContent) {
                TextView textView15 = this.mBOilWarning;
                if (textView15 != null) {
                    textView15.setTextColor(SupportMenu.CATEGORY_MASK);
                    this.mBOilWarning.setText(R.string.lbl_oil_low);
                }
                ImageView imageView18 = this.mImageOil;
                if (imageView18 != null) {
                    imageView18.setImageResource(R.drawable.tuguan_oil_d);
                }
            } else {
                TextView textView16 = this.mBOilWarning;
                if (textView16 != null) {
                    if (this.mWidth == 1920 && this.mHeight == 1080) {
                        textView16.setTextColor(-1);
                    } else {
                        textView16.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                    this.mBOilWarning.setText(R.string.lbl_normal);
                }
                ImageView imageView19 = this.mImageOil;
                if (imageView19 != null) {
                    imageView19.setImageResource(R.drawable.tuguan_oil_n);
                }
            }
            if (mCarAirStruct.bLowBatteryVoltage) {
                TextView textView17 = this.mBVWarning;
                if (textView17 != null) {
                    textView17.setTextColor(SupportMenu.CATEGORY_MASK);
                    this.mBVWarning.setText(R.string.lbl_volftage_low);
                }
                ImageView imageView20 = this.mImageV;
                if (imageView20 != null) {
                    imageView20.setImageResource(R.drawable.tuguan_dian_d);
                    return;
                }
                return;
            }
            TextView textView18 = this.mBVWarning;
            if (textView18 != null) {
                if (this.mWidth == 1920 && this.mHeight == 1080) {
                    textView18.setTextColor(-1);
                } else {
                    textView18.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
                this.mBVWarning.setText(R.string.lbl_normal);
            }
            ImageView imageView21 = this.mImageV;
            if (imageView21 != null) {
                imageView21.setImageResource(R.drawable.tuguan_dian_n);
            }
        }
    }
}
