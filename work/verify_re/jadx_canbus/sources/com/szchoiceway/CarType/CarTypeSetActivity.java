package com.szchoiceway.CarType;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ChUIUtil;

/* JADX INFO: loaded from: classes.dex */
public class CarTypeSetActivity extends Activity implements FragmentCarTypeSet.CarTypeListener, View.OnClickListener {
    public static final String EXTRA_CARTYPE_ID = "com.szchoiceway.CarType.CarTypeSetActivity.CARTYPE_ID";
    public static final String EXTRA_CARYEAR_ID = "com.szchoiceway.CarType.CarTypeSetActivity.CARYEAR_ID";
    public static final int RETURNED_CAR_NAME = 100;
    protected static final String TAG = "CarTypeSetActivity";
    private static CanApp mApp;
    private CarFactoryUtils mCarUtils;
    private CarFactoryUtils.LogoInfo mLogoInfo;
    private SysProviderOpt mSysProvider = null;
    private BlobProvider mBlobProvider = null;
    private int mLogoType = 0;
    private int mCustomerType = 0;
    private boolean mRotateScreen = false;
    private int mAppVersion = 0;
    private int iCarYear = 0;
    private int mUINumber = 0;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mApp = (CanApp) getApplication().getApplicationContext();
        this.mSysProvider = ((CanApp) getApplication()).getProvider();
        this.mBlobProvider = ((CanApp) getApplication()).getBlobProvider();
        this.mCustomerType = this.mSysProvider.getRecordInteger("Sys_CustomerType", 0);
        this.mRotateScreen = this.mSysProvider.getRecordBoolean(SysProviderOpt.SYS_SCREENORIGIN_KEY, false);
        int i = ((CanApp) getApplication()).getmUINumber();
        this.mUINumber = i;
        if (i == 108) {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        setContentView(R.layout.activity_cartype_set_dialog);
        init();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        Log.d(TAG, "onDestroy");
        super.onDestroy();
    }

    private void init() {
        CarFactoryUtils carFactoryUtils = new CarFactoryUtils(this);
        this.mCarUtils = carFactoryUtils;
        carFactoryUtils.loadCarType();
        this.mLogoType = getIntent().getIntExtra(EXTRA_CARTYPE_ID, 0);
        this.iCarYear = getIntent().getIntExtra(EXTRA_CARYEAR_ID, 0);
        this.mLogoInfo = this.mCarUtils.getCarLogoInfo(this.mLogoType, this.mCustomerType);
        if (this.mUINumber == 108) {
            int i = (int) ((ChUIUtil.mDensity + 0.5f) * 81.0f);
            Log.i("TAG", "onCreate:side size=  " + i);
            View viewFindViewById = findViewById(R.id.vwDialogBackground);
            if (viewFindViewById != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewFindViewById.getLayoutParams();
                layoutParams.leftMargin = i;
                layoutParams.rightMargin = i;
                viewFindViewById.setLayoutParams(layoutParams);
            }
        }
        String str = getResources().getStringArray(R.array.carType).length > getLogoType() ? getResources().getStringArray(R.array.carType)[getLogoType()] : "";
        if (getCarInfos().length > 0) {
            String currCarInfo = getCurrCarInfo();
            Log.i("TAG", "strInfo = " + currCarInfo);
            str = str + currCarInfo;
        }
        TextView textView = (TextView) findViewById(R.id.TvSelectCarInfo);
        Log.i(TAG, "init: strCarInfo = " + str);
        if (textView != null) {
            textView.setText(str);
        }
        int[] iArr = {R.id.BtnYes, R.id.BtnNo, R.id.btnReturn};
        for (int i2 = 0; i2 < 3; i2++) {
            View viewFindViewById2 = findViewById(iArr[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int id = v.getId();
        if (id != R.id.BtnNo) {
            if (id == R.id.BtnYes) {
                Log.i(TAG, "onClick: R.id.BtnYes");
                try {
                    new Thread(new Runnable() { // from class: com.szchoiceway.CarType.CarTypeSetActivity.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CarTypeSetActivity carTypeSetActivity = CarTypeSetActivity.this;
                            carTypeSetActivity.setCarAirInfo(carTypeSetActivity.getCurCarYear());
                            CarTypeSetActivity.this.setCarType();
                            CarTypeSetActivity.this.setResult(-1);
                            CarTypeSetActivity.this.finish();
                            CarTypeSetActivity.mApp.rebootSystem();
                        }
                    }).start();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (id != R.id.btnReturn) {
                return;
            }
        }
        finish();
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public boolean setLogo(String filename) {
        Log.d(TAG, "setLogo " + filename);
        Bitmap carBootLogoBitmap = this.mCarUtils.getCarBootLogoBitmap("/product/Logo/" + filename);
        if (carBootLogoBitmap == null) {
            return false;
        }
        int i = Integer.parseInt(SystemProperties.get("ro.sf.hwrotation")) % EventUtils.CARTYPE_RAV4 == 0 ? 90 : 0;
        if (this.mRotateScreen) {
            i += EventUtils.CARTYPE_RAV4;
        }
        CarFactoryUtils.saveLogoFile(CarFactoryUtils.rotateImage(carBootLogoBitmap, i));
        return true;
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public boolean setLogo(Bitmap bitmap) {
        if (bitmap == null) {
            return false;
        }
        int i = Integer.parseInt(SystemProperties.get("ro.sf.hwrotation")) % EventUtils.CARTYPE_RAV4 == 0 ? 90 : 0;
        if (this.mRotateScreen) {
            i += EventUtils.CARTYPE_RAV4;
        }
        CarFactoryUtils.saveLogoFile(CarFactoryUtils.rotateImage(bitmap, i));
        return true;
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public String getLogoPath(int index) {
        if (index >= this.mLogoInfo.getLogoPath().length) {
            return null;
        }
        return this.mLogoInfo.getLogoPath()[index];
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public int getAirSupply() {
        return this.mSysProvider.getRecordInteger("Sys_camry_air_Supplier_id", 0);
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public int getCarLogoPathCount() {
        return this.mLogoInfo.getLogoPath().length;
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public String getCarInfo(int index) {
        if (index >= this.mLogoInfo.getCarInfo().length) {
            return null;
        }
        return this.mLogoInfo.getCarInfo()[index];
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public String[] getCarInfos() {
        return this.mLogoInfo.getCarInfo();
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public String getCurrCarInfo() {
        if (this.iCarYear >= this.mLogoInfo.getCarInfo().length) {
            return null;
        }
        return this.mLogoInfo.getCarInfo()[this.iCarYear];
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public void setCarAirInfo(int infoId) {
        if (this.mLogoInfo.getKeyName() != null) {
            this.mSysProvider.updateRecord(this.mLogoInfo.getKeyName(), "" + infoId);
            this.mSysProvider.updateRecord("Sys_CarInfor_ID", "" + infoId);
        } else {
            this.mSysProvider.updateRecord("Sys_CarInfor_ID", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
        }
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public String getCarAirInfo() {
        if (this.mLogoInfo.getKeyName() != null) {
            return this.mSysProvider.getRecordValue(this.mLogoInfo.getKeyName());
        }
        return null;
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public int getLogoType() {
        return this.mLogoType;
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public int getCurCarYear() {
        return this.iCarYear;
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public Bitmap getCarBootLogoBitmap(int index) {
        if (index >= this.mLogoInfo.getLogoPath().length) {
            return null;
        }
        return this.mCarUtils.getCarBootLogoBitmap("/product/Logo/" + this.mLogoInfo.getLogoPath()[index]);
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public Bitmap getCarMainPageLogoBitmap(int index) {
        if (index >= this.mLogoInfo.getLogoPath().length) {
            return null;
        }
        return this.mCarUtils.getCarMainPageLogoBitmap(this.mLogoInfo.getLogoPath()[index].replace("jpg", "png").replace("JPG", "png"));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:140:0x015c  */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:5:0x0031  */
    /* JADX WARN: Code duplicated, block: B:6:0x0034  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public void setCarType() {
        int recordInteger = this.mSysProvider.getRecordInteger("Sys_camry_air_Supplier_id", 0);
        int recordInteger2 = this.mSysProvider.getRecordInteger("Sys_CustomerType", 0);
        int i = this.mLogoType;
        if (i != 327) {
            if (i == 328) {
                if (recordInteger2 != 2) {
                    i = 55;
                }
            } else if (i == 319) {
                i = 111;
            } else if (i == 320) {
                i = 112;
            } else if (i == 115) {
                i = 97;
            } else if (i == 116) {
                i = 98;
            } else if (i == 210 || i == 212) {
                i = 97;
            } else if (i == 211 || i == 213) {
                i = 98;
            } else if (i == 57) {
                i = 66;
            } else if (i == 117) {
                i = 84;
            } else if (i == 118) {
                i = 85;
            } else if (i == 171) {
                i = EventUtils.CARTYPE_KOLEOS_LO;
            } else if (i == 2130) {
                i = 62;
            } else if (i == 314) {
                i = 65;
            } else if (i != 2260 && i != 120 && i != 2520 && i != 159 && i != 160 && i != 3500 && i != 3510) {
                if (i == 2250 || i == 119) {
                    i = 42;
                } else if (i == 125) {
                    i = 175;
                } else if (i == 124) {
                    i = EventUtils.CARTYPE_OLD_HUANGGUAN_LO;
                } else if (i == 32) {
                    i = 31;
                } else if (i == 2320 || i == 316) {
                    i = 332;
                } else if (i == 19 || i == 132 || i == 131 || i == 130) {
                    i = 112;
                } else if (i == 128) {
                    i = 111;
                } else if (i == 129) {
                    i = 112;
                } else if (i == 321) {
                    i = 111;
                } else if (i == 322) {
                    i = 112;
                } else if (i == 2390 || i == 2400) {
                    i = 71;
                } else if (i == 324) {
                    i = 87;
                } else if (i == 147) {
                    i = 44;
                } else if (i == 148 || i == 157 || i == 158) {
                    i = 175;
                } else if (i == 149 || i == 153) {
                    i = 113;
                } else if (i == 154) {
                    i = 114;
                } else if (i == 155) {
                    i = 105;
                } else if (i == 156) {
                    i = 106;
                } else if (i == 163) {
                    i = 45;
                } else if (i == 309 || i == 310) {
                    if (recordInteger == 1) {
                        i = 106;
                    }
                } else if (i == 305) {
                    if (recordInteger == 10) {
                    }
                } else if (i == 186) {
                    i = 29;
                } else if (i == 187) {
                    i = 27;
                } else if (i == 166) {
                    i = EventUtils.CARTYPE_Badao_LO_Old;
                } else if (i == 167) {
                    i = EventUtils.CARTYPE_Badao_HI_Old;
                } else if (i == 189) {
                    i = EventUtils.CARTYPE_LKSS_ES240;
                } else if (i == 297) {
                    i = EventUtils.CARTYPE_RAV4;
                } else if (i == 3310) {
                    i = 144;
                } else if (i == 192) {
                    i = 42;
                } else if (i != 193) {
                    if (i == 11) {
                        if (recordInteger == 18) {
                            i = 1;
                        }
                    } else if (i == 199) {
                        i = EventUtils.CARTYPE_PAJIELUO_SPORT;
                    }
                }
            }
            i = 43;
        } else if (recordInteger2 == 2) {
            i = 42;
        } else {
            i = 55;
        }
        this.mSysProvider.updateRecord("Sys_CarType", "" + i);
        this.mSysProvider.updateRecord("Sys_LogoType", "" + this.mLogoType);
        this.mSysProvider.updateRecord(SysProviderOpt.SYS_CARINFOR_NAME, getCurrCarInfo());
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public void setIsBootLogoLoaded(boolean isLoaded) {
        this.mSysProvider.updateRecord(SysProviderOpt.SYS_IS_BOOT_LOGO_LOADED, isLoaded ? AtmosphereMainActivity.FRAGMENT_HOME_PAGE : AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public String getLogoSourceDir() {
        return this.mCarUtils.getLogoSourceDir();
    }

    @Override // com.szchoiceway.CarType.FragmentCarTypeSet.CarTypeListener
    public boolean saveMainPageLogo(Bitmap bitmap) {
        byte[] bArrBmpToByteArray = BlobProvider.bmpToByteArray(bitmap, Bitmap.CompressFormat.PNG);
        if (bArrBmpToByteArray == null) {
            return false;
        }
        this.mBlobProvider.updateRecord(BlobProvider.MAIN_PAGE_LOGO_IMAGE, bArrBmpToByteArray);
        sendBroadcastAsUser(new Intent(EventUtils.ACTION_SET_MAINPAGE_LOGO), UserHandle.ALL);
        return true;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mUINumber == 108) {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        return super.getResources();
    }
}
