package com.szchoiceway.canbus;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import com.szchoiceway.CarType.BlobProvider;
import com.szchoiceway.canbus.Accord.YageCan;
import com.szchoiceway.canbus.Accord.stYageRadioInfo;
import com.szchoiceway.canbus.BENZ.BenchiCan;
import com.szchoiceway.canbus.BENZ.BenzGLSCan;
import com.szchoiceway.canbus.BENZ.BgPorscheCayenneCan;
import com.szchoiceway.canbus.BENZ.KWLandRoverCan;
import com.szchoiceway.canbus.BENZ.LZBenzMLCan;
import com.szchoiceway.canbus.BENZ.LuZhengLandRoverCan;
import com.szchoiceway.canbus.BENZ.PorscheLZCan;
import com.szchoiceway.canbus.BENZ.TDLandRoverCan;
import com.szchoiceway.canbus.BENZ.TangduBenchiCan;
import com.szchoiceway.canbus.BENZ.XPBenchiCan;
import com.szchoiceway.canbus.BENZ.XPBenchiCan2;
import com.szchoiceway.canbus.BaoJun730.Baojun730Can;
import com.szchoiceway.canbus.Bentian.SiyuCan;
import com.szchoiceway.canbus.Bentley.BentleyXBSCan;
import com.szchoiceway.canbus.CanParase.BenzMLCanParase;
import com.szchoiceway.canbus.CanParase.BuickCanParase;
import com.szchoiceway.canbus.CanParase.CUSPCanParase;
import com.szchoiceway.canbus.CanParase.CamryCanParase;
import com.szchoiceway.canbus.CanParase.CytNewSylphyParase;
import com.szchoiceway.canbus.CanParase.CytXfyNewParase;
import com.szchoiceway.canbus.CanParase.DaoJunCanParase;
import com.szchoiceway.canbus.CanParase.DsBusCanParase;
import com.szchoiceway.canbus.CanParase.FordCanParase;
import com.szchoiceway.canbus.CanParase.MondeoLLowCanParase;
import com.szchoiceway.canbus.CanParase.OnCanParaseListener;
import com.szchoiceway.canbus.CanParase.RZCAtmosphereCan;
import com.szchoiceway.canbus.CanParase.RZCCanParase;
import com.szchoiceway.canbus.CanParase.ReceiveCanbusDataParase;
import com.szchoiceway.canbus.CanParase.SonataCanParase;
import com.szchoiceway.canbus.CanParase.VWCanParase;
import com.szchoiceway.canbus.CanParase.XFYCS35CanParase;
import com.szchoiceway.canbus.CanParase.XFYRichanCanParase;
import com.szchoiceway.canbus.CanParase.YemaCanParase;
import com.szchoiceway.canbus.Chevrolet.CamaroLZCan;
import com.szchoiceway.canbus.Chevrolet.CamaroOudiCan;
import com.szchoiceway.canbus.Chevrolet.XCCorvetteCan;
import com.szchoiceway.canbus.Chrysler.ChryslerCan;
import com.szchoiceway.canbus.DaZhong.DasAutoCan;
import com.szchoiceway.canbus.DaZhong.Golf7CanService;
import com.szchoiceway.canbus.DaZhong.TuGuanCan;
import com.szchoiceway.canbus.DaZhong.VWT6LZCan;
import com.szchoiceway.canbus.FengTian.CamryCan;
import com.szchoiceway.canbus.FengTian.CamryXPCan;
import com.szchoiceway.canbus.FengTian.LuZhengAlphaCan;
import com.szchoiceway.canbus.FengTian.RZCRongWeiRX5Can;
import com.szchoiceway.canbus.FocusCanbus.FocusCan;
import com.szchoiceway.canbus.FocusCanbus.FocusXBSCan;
import com.szchoiceway.canbus.FocusCanbus.FordF150Can;
import com.szchoiceway.canbus.FocusCanbus.FordTaurusCan;
import com.szchoiceway.canbus.FocusCanbus.FordXPCan;
import com.szchoiceway.canbus.FocusCanbus.FordYemaCan;
import com.szchoiceway.canbus.FocusCanbus.FordYemaDSCan;
import com.szchoiceway.canbus.FocusCanbus.FordYemaXPCan;
import com.szchoiceway.canbus.FocusCanbus.LZYemaCan;
import com.szchoiceway.canbus.FocusCanbus.MondeoZhiShengCan;
import com.szchoiceway.canbus.FordCanbus.FordF450Can;
import com.szchoiceway.canbus.FordCanbus.LuZhengFordMaxCan;
import com.szchoiceway.canbus.FordCanbus.PAFordCan;
import com.szchoiceway.canbus.FordCanbus.RZCFordCan;
import com.szchoiceway.canbus.FordCanbus.TDFordCan;
import com.szchoiceway.canbus.FordCanbus.TDMondeoZhiShengCan;
import com.szchoiceway.canbus.FordCanbus.XinChiFordCan;
import com.szchoiceway.canbus.GMC.GMCXPCan;
import com.szchoiceway.canbus.GMOld.BuickCanService;
import com.szchoiceway.canbus.GMOld.GMCanService;
import com.szchoiceway.canbus.GS4.GS4Service;
import com.szchoiceway.canbus.Haval.H2Service;
import com.szchoiceway.canbus.Haval.H6Service;
import com.szchoiceway.canbus.Haval.TDH6Service;
import com.szchoiceway.canbus.Infiniti.QX60Can;
import com.szchoiceway.canbus.Jeep.BGJeepCan;
import com.szchoiceway.canbus.Jeep.DodgeJcuvKwCan;
import com.szchoiceway.canbus.Jeep.JeepCan;
import com.szchoiceway.canbus.Jeep.SPJeepCan;
import com.szchoiceway.canbus.Jeep.stJeepCDInfo;
import com.szchoiceway.canbus.Keleos.CarCoolKeleos;
import com.szchoiceway.canbus.Keleos.KeleosCan;
import com.szchoiceway.canbus.Keleos.KoleosXpCan;
import com.szchoiceway.canbus.Keleos.RenaultHiworldCan;
import com.szchoiceway.canbus.Keleos.RenaultXpCan;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.Maserati.LZMaseratiCan;
import com.szchoiceway.canbus.Maserati.XBSMaseratiCan;
import com.szchoiceway.canbus.RiChan.OudiPathFinderCan;
import com.szchoiceway.canbus.RiChan.PARichanCan;
import com.szchoiceway.canbus.RiChan.PathFinderCan;
import com.szchoiceway.canbus.RiChan.RichanCan;
import com.szchoiceway.canbus.RiChan.RichanHiworldCan;
import com.szchoiceway.canbus.RiChan.RichanXBSCan;
import com.szchoiceway.canbus.RiChan.RichanXHCan;
import com.szchoiceway.canbus.RiChan.TDRichanCan;
import com.szchoiceway.canbus.RiChan.XBSRichanRuiQiCan;
import com.szchoiceway.canbus.RiChan.XCPathFinderCan;
import com.szchoiceway.canbus.RiChan.XCRichanCan;
import com.szchoiceway.canbus.RiChan.XCRichanTEANACan;
import com.szchoiceway.canbus.RiChan.XFYXimaCan;
import com.szchoiceway.canbus.SanLing.OutLanderCan;
import com.szchoiceway.canbus.SanLing.TdPajeroCan;
import com.szchoiceway.canbus.Subaru.SubaruXvCan;
import com.szchoiceway.canbus.VinFast.VinFastCan;
import com.szchoiceway.canbus.XianDai.BnrSonataCan;
import com.szchoiceway.canbus.XianDai.RZCIX45Can;
import com.szchoiceway.canbus.XianDai.SonataCan;
import com.szchoiceway.canbus.XianDai.XPXianDaiCan;
import com.szchoiceway.canbus.XianDai.XinChengXianDaiCan;
import com.szchoiceway.canbus.carair.CarAirService;
import com.szchoiceway.canbus.carair.CarSLSConsole;
import com.szchoiceway.canbus.carcool.CarCoolCanbus;
import com.szchoiceway.canbus.cs35.CS35Can;
import com.szchoiceway.canbus.cs75.BnrCS75Can;
import com.szchoiceway.canbus.wyd.WydCarInforCan;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.IEventService;
import com.szchoiceway.eventcenter.LoadConfig;
import com.szchoiceway.radarview.RadarPopWindow;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.utils.ShareUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class CanApp extends Application {
    public static final int ORIENTATION_HORIZONTAL = 0;
    public static final int ORIENTATION_VERTICAL = 1;
    public static final String TAG = "CanApp";
    private static CanApp mApp = null;
    private static LoadConfig mConfig = null;
    private static int mOrientation = 0;
    public static int screenHeight = 1080;
    public static int screenWidth = 1920;
    private static final String usb_otg_switch = "/sys/devices/platform/soc/4e00000.ssusb/mode";
    private DoorInfoWindow doorInfoWindow;
    private RadarPopWindow mRadarPopWindow;
    protected int mUINumber;
    private SysProviderOpt mProvider = null;
    private BlobProvider mBlobProvider = null;
    private int mCarType = 0;
    private IEventService mEvtService = null;
    protected Vector<stYageRadioInfo.FrequencyListHolder> mvtFreqRec = new Vector<>();
    protected Vector<stYageRadioInfo.PresetStationListHolder> mvtPresetRec = new Vector<>();
    protected Vector<stJeepCDInfo.CDInforListHolder> mvtCDLstRec = new Vector<>();
    protected Vector<stJeepCDInfo.DirPathInfo> mvtUSBFolderLstRec = new Vector<>();
    private int mAirSupplierID = 0;
    private int mCustomerType = 0;
    private byte[] mTPMSData = new byte[8];
    private byte[] mDriverData = new byte[8];
    private byte[] mCustomerData = new byte[8];
    private int mCurLamp = 0;
    private boolean mDriverDataInit = false;
    private boolean mCustomerDataInit = false;
    private int mCurSeat = 0;
    private int mLogoType = 0;
    private int mICadillacCarType = 0;
    private boolean bVerticalToHorizontal = false;
    private boolean bYouTaiCar = false;
    private int mCarYear = 0;
    private int mCarNissanWyd = 0;
    private OnCanParaseListener mCanParase = null;
    private ServiceConnection mEvtSc = new ServiceConnection() { // from class: com.szchoiceway.canbus.CanApp.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            Log.i(CanApp.TAG, "ServiceConnection");
            CanApp.this.mEvtService = IEventService.Stub.asInterface(service);
            if (CanApp.this.mEvtService != null) {
                CanApp.this.sendBroadcast(new Intent("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT"));
                CanApp.this.notifyEventServiceConnected();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Log.i(CanApp.TAG, "onServiceDisconnected");
            CanApp.this.mEvtService = null;
            CanApp.this.notifyEventServiceDisConnected();
        }
    };
    boolean mNeedBroadcastSendData = false;
    boolean mNeedBroadcastSendA6Data = false;
    boolean bCarPlayPhoneCall = false;
    private boolean isReboot = false;
    private Map<String, EventServiceConnectCallback> mEventServiceConnectCallbackMap = new HashMap();

    public interface EventServiceConnectCallback {
        void connected();

        void disConnected();
    }

    public static CanApp getInstance() {
        return mApp;
    }

    /* JADX WARN: Code duplicated, block: B:1063:0x0f56  */
    /* JADX WARN: Code duplicated, block: B:1065:0x0f5a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:1068:0x0f65  */
    /* JADX WARN: Code duplicated, block: B:1070:0x0f69 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:1073:0x0f74  */
    /* JADX WARN: Code duplicated, block: B:1075:0x0f78  */
    /* JADX WARN: Code duplicated, block: B:1078:0x0f7d  */
    /* JADX WARN: Code duplicated, block: B:1079:0x0f80 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1080:0x0f82 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:1093:0x0fa1  */
    /* JADX WARN: Code duplicated, block: B:1095:0x0fa5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:1101:0x0fb5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:1102:0x0fb7  */
    /* JADX WARN: Code duplicated, block: B:1103:0x0fb9  */
    /* JADX WARN: Code duplicated, block: B:1110:0x0fcc  */
    /* JADX WARN: Code duplicated, block: B:1112:0x0fd0  */
    /* JADX WARN: Code duplicated, block: B:1118:0x0fe6  */
    /* JADX WARN: Code duplicated, block: B:1120:0x0feb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:1121:0x0fed  */
    /* JADX WARN: Code duplicated, block: B:1128:0x1010  */
    /* JADX WARN: Code duplicated, block: B:1130:0x1013  */
    /* JADX WARN: Code duplicated, block: B:1132:0x1017  */
    /* JADX WARN: Code duplicated, block: B:1134:0x101b  */
    /* JADX WARN: Code duplicated, block: B:1135:0x1023  */
    /* JADX WARN: Code duplicated, block: B:1137:0x1027  */
    /* JADX WARN: Code duplicated, block: B:1326:0x132b  */
    /* JADX WARN: Code duplicated, block: B:1328:0x132f  */
    /* JADX WARN: Code duplicated, block: B:1335:0x1343  */
    /* JADX WARN: Code duplicated, block: B:1355:0x1383  */
    /* JADX WARN: Code duplicated, block: B:788:0x0aa8  */
    /* JADX WARN: Code duplicated, block: B:790:0x0aab A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:797:0x0ac0  */
    @Override // android.app.Application
    public void onCreate() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        super.onCreate();
        mApp = this;
        CrashHandler crashHandler = CrashHandler.getInstance();
        crashHandler.setCrashHanler(getApplicationContext());
        crashHandler.enableSystemProcess(false);
        ShareUtil.init(this);
        WindowManager windowManager = (WindowManager) getSystemService("window");
        if (windowManager != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            screenWidth = displayMetrics.widthPixels;
            screenHeight = displayMetrics.heightPixels;
        } else {
            DisplayMetrics displayMetrics2 = getResources().getDisplayMetrics();
            int i16 = displayMetrics2.widthPixels;
            int i17 = displayMetrics2.heightPixels;
            screenWidth = i16;
            screenHeight = i17;
        }
        Log.i(TAG, "screenWidth = " + screenWidth + ", screenHeight = " + screenHeight);
        mOrientation = screenWidth < screenHeight ? 1 : 0;
        MultipleUtils.setCustomDensity(null, getResources(), 1);
        Log.i(TAG, "onCreate: getVersionName() = " + getVersionName());
        String string = ShareUtil.getString(ShareUtil.CANBUS_VERION_NAME);
        Log.i(TAG, "onCreate: strVerName = " + string);
        File file = new File(LoadConfig.CONFIG_FILE_PATH);
        Log.i(TAG, "onCreate: file.exists() = " + file.exists());
        Log.i(TAG, "onCreate: file.length() = " + file.length());
        try {
            if (!getVersionName().equals(string) || !file.exists() || file.length() == 0) {
                if (file.exists()) {
                    file.delete();
                }
                writeConfigXml(LoadConfig.CONFIG_FILE_PATH);
                ShareUtil.putString(ShareUtil.CANBUS_VERION_NAME, getVersionName());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Intent intent = new Intent("com.szchoiceway.eventcenter.EventService");
            intent.setPackage("com.szchoiceway.eventcenter");
            bindService(intent, this.mEvtSc, 1);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        String str = SystemProperties.get("ro.software.support.screen.rotation", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
        Log.i(TAG, "bVerticalToHorizontal ret = " + str);
        if (AtmosphereMainActivity.FRAGMENT_HOME_PAGE.equals(str)) {
            this.bVerticalToHorizontal = true;
        } else {
            this.bVerticalToHorizontal = false;
        }
        Settings.System.putString(getContentResolver(), "can_data_header", "0x2E");
        this.mProvider = new SysProviderOpt(this);
        this.mBlobProvider = new BlobProvider(this);
        this.mCustomerType = this.mProvider.getRecordInteger("Sys_CustomerType", this.mCustomerType);
        this.mUINumber = this.mProvider.getRecordInteger("Sys_UINumber", 0);
        this.mLogoType = this.mProvider.getRecordInteger("Sys_LogoType", this.mLogoType);
        this.mCarType = this.mProvider.getRecordInteger("Sys_CarType", this.mCarType);
        this.mAirSupplierID = this.mProvider.getRecordInteger("Sys_camry_air_Supplier_id", this.mAirSupplierID);
        this.mICadillacCarType = this.mProvider.getRecordInteger(SysProviderOpt.SYS_CADILLAC_CAR_TYPE_KEY, this.mICadillacCarType);
        this.bYouTaiCar = this.mProvider.getRecordBoolean("Sys_YouTai_Car_Set", this.bYouTaiCar);
        this.mCarYear = this.mProvider.getRecordInteger("Sys_CarInfor_ID", this.mCarYear);
        this.mCarNissanWyd = this.mProvider.getRecordInteger(SysProviderOpt.SYS_NISSAN_CARTYPE_KEY, this.mCarNissanWyd);
        mConfig = new LoadConfig(this);
        Log.i(TAG, "onCreate mCustomerType: " + this.mCustomerType);
        this.doorInfoWindow = new DoorInfoWindow(this);
        setCarType(this.mCarYear);
        Log.i(TAG, "mCarType = " + this.mCarType + ", mLogoType = " + this.mLogoType);
        if (this.mCarType != this.mLogoType) {
            SystemClock.sleep(1200L);
        }
        this.mCarType = this.mProvider.getRecordInteger("Sys_CarType", this.mCarType);
        Log.i(TAG, "mCarType = " + this.mCarType + ", mAirSupplierID = " + this.mAirSupplierID);
        int i18 = this.mUINumber;
        if (i18 == 44 || i18 == 138) {
            this.mCanParase = new CarCoolCanbus(this);
        } else {
            int i19 = this.mCustomerType;
            if (i19 == 58) {
                Intent intent2 = new Intent("com.szchoiceway.canbus.jly.sevice.JLYPorscheService");
                intent2.setPackage("com.szchoiceway.canbus");
                startServiceAsUser(intent2, UserHandle.CURRENT);
                return;
            }
            int i20 = this.mCarType;
            if (i20 == 11 || i20 == 12 || i20 == 14) {
                int i21 = this.mAirSupplierID;
                int i22 = 11;
                if (i21 == 11) {
                    int i23 = this.mLogoType;
                    if (i23 != 11 && i23 != 14) {
                        i22 = 11;
                        if (i21 != i22) {
                            new FocusCan(this);
                        } else {
                            new FocusCan(this);
                        }
                    } else if (this.mCarYear == 0) {
                        new FordF450Can(this);
                    } else {
                        new FocusXBSCan(this);
                    }
                } else if (i21 != i22 && this.mLogoType == 12) {
                    if (this.mCarYear == 0) {
                        new FordF450Can(this);
                    } else {
                        new FocusXBSCan(this);
                    }
                } else {
                    new FocusCan(this);
                }
            } else {
                int i24 = this.mAirSupplierID;
                if (i24 == 14 && i20 == 334) {
                    new RZCRongWeiRX5Can(this);
                } else if (i20 == 44 || i20 == 21 || i20 == 23 || i20 == 168 || i20 == 169 || i20 == 182 || i20 == 183 || i20 == 222 || i20 == 73 || i20 == 74 || i20 == 75 || i20 == 99 || i20 == 100 || i20 == 84 || i20 == 85 || i20 == 80 || i20 == 81 || i20 == 226 || i20 == 227 || i20 == 24 || i20 == 22 || i20 == 170 || i20 == 25 || i20 == 334) {
                    if (i24 == 4 || i24 == 5 || i24 == 6) {
                        i = 10;
                    } else {
                        if (i24 == 10) {
                            i = 10;
                        } else if (i19 == 13) {
                            this.mCanParase = new ReceiveCanbusDataParase(this);
                        }
                        i2 = this.mAirSupplierID;
                        if (i2 != 5 && this.mLogoType == 167) {
                            new Intent("com.szchoiceway.canbus.FengTian.PradoService");
                        } else if (i2 != 17 && ((i3 = this.mCarType) == 73 || i3 == 74 || i3 == 75)) {
                            new LuZhengAlphaCan(this);
                        } else {
                            new CamryCan(this);
                        }
                    }
                    if (i24 != i || i20 == 99 || i20 == 100) {
                        this.mCanParase = new CytNewSylphyParase(this);
                    } else {
                        this.mCanParase = new CamryCanParase(this);
                    }
                    i2 = this.mAirSupplierID;
                    if (i2 != 5) {
                        if (i2 != 17) {
                            new CamryCan(this);
                        } else {
                            new CamryCan(this);
                        }
                    } else if (i2 != 17) {
                        new CamryCan(this);
                    } else {
                        new CamryCan(this);
                    }
                } else if (i20 == 164 || i20 == 165 || i20 == 272 || i20 == 269 || i20 == 285) {
                    if (i24 == 1 || i24 == 17 || i24 == 18) {
                        new CamryCan(this);
                    }
                } else if (i20 == 88 || i20 == 89 || i20 == 94 || i20 == 95 || i20 == 248) {
                    if (i20 == 248 && i24 == 21) {
                        new CamaroOudiCan(this);
                    } else if (i24 == 11) {
                        new M650CUSPCan(this);
                    } else {
                        this.mCanParase = new FordCanParase(this);
                        new CarSLSConsole(this);
                    }
                } else if (i20 == 180) {
                    if (i24 == 1 || i24 == 18 || i24 == 14) {
                        new CamryCan(this);
                    }
                } else if (i20 == 90 || i20 == 91 || i20 == 184 || i20 == 185 || i20 == 289) {
                    if (i24 == 12) {
                        new FordXPCan(this);
                    } else if (i24 == 11 && (i20 == 184 || i20 == 185)) {
                        int i25 = this.mCarYear;
                        if (i25 == 0 || i25 == 4) {
                            new FordF450Can(this);
                        } else {
                            new FocusXBSCan(this);
                        }
                    } else if (i24 == 14) {
                        new RZCFordCan(this);
                    } else {
                        this.mCanParase = new FordCanParase(this);
                        new CarAirService(this);
                    }
                } else if (i20 == 26 || i20 == 27) {
                    if (i24 == 5) {
                        this.mCanParase = new XFYRichanCanParase(this);
                        i4 = 9;
                    } else {
                        i4 = 9;
                        if (i24 != 9 && i24 != 12) {
                            this.mCanParase = new BuickCanParase(this);
                        }
                    }
                    int i26 = this.mAirSupplierID;
                    if (i26 == i4) {
                        Settings.System.putString(getContentResolver(), "can_data_header", "0xAA0x55");
                        new RichanHiworldCan(this);
                    } else if (i26 == 19) {
                        new Intent("com.szchoiceway.canbus.RiChan.XCRichanTEANACanService");
                    } else {
                        new RichanCan(this);
                    }
                    Log.i(TAG, "CARTYPE_Tianlai ");
                } else if (i20 == 31 || i20 == 30) {
                    if (i24 == 23) {
                        new XCRichanCan(this);
                    } else {
                        if (i24 != 11) {
                            this.mCanParase = new FordCanParase(this);
                        }
                        new CamryCan(this);
                        if (this.mCustomerType == 61) {
                            new WydCarInforCan(this);
                        }
                    }
                    Log.i(TAG, "CARTYPE_Infinint_QX50_HI HI");
                } else if (i20 == 178 || i20 == 179) {
                    if ((i24 == 1 || i24 == 18) && i20 == 178) {
                        new RichanCan(this);
                    } else if (i19 == 5 && i24 == 0) {
                        new RichanXHCan(this);
                    } else {
                        new RichanXBSCan(this);
                        if (this.mCustomerType == 61) {
                            new WydCarInforCan(this);
                        }
                    }
                    Log.i(TAG, "CARTYPE_TULE_LO ");
                } else if (i20 == 351) {
                    if (i24 == 11) {
                        new XBSRichanRuiQiCan(this);
                    }
                } else if (i20 == 233 || i20 == 234 || i20 == 223 || i20 == 231 || i20 == 246 || i20 == 241 || i20 == 249 || i20 == 252 || i20 == 240 || i20 == 267 || i20 == 279) {
                    new CamryCan(this);
                } else if (i20 == 277 || i20 == 72 || i20 == 333 || i20 == 339 || i20 == 350) {
                    if (i24 == 1 || i24 == 11) {
                        if (i20 == 350) {
                            this.mCanParase = new ReceiveCanbusDataParase(this);
                        }
                        new CamryCan(this);
                    } else if (i24 == 26) {
                        new CamryCan(this);
                        this.mCanParase = new DsBusCanParase(this);
                    } else {
                        new CamryCan(this);
                    }
                } else if (i20 == 47 || i20 == 48 || i20 == 97 || i20 == 98 || i20 == 282 || i20 == 346) {
                    if (i24 == 7 || i24 == 3) {
                        this.mCanParase = new CytNewSylphyParase(this);
                        new BGJeepCan(this);
                        Log.d(TAG, "CARTYPE_jeep Cherokee BG");
                    } else if ((i24 == 4 && ((i5 = this.mLogoType) == 97 || i5 == 98)) || i24 == 12 || i24 == 25 || i24 == 18 || i24 == 26) {
                        if (i19 == 53 && i24 == 12 && this.mLogoType == 282) {
                            this.mCanParase = new ReceiveCanbusDataParase(this);
                        } else {
                            this.mCanParase = new CytNewSylphyParase(this);
                        }
                        new SPJeepCan(this);
                        Log.i(TAG, "SPJeepService");
                    } else if (i24 == 5) {
                        new CamryCan(this);
                    } else if (i20 == 282 && i24 == 11) {
                        Log.i(TAG, "CARTYPE_JEEP_WRANGLER mAirSupplierID == 11");
                        new QX60Can(this);
                    } else {
                        new JeepCan(this);
                        Log.d(TAG, "CARTYPE_jeep Cherokee rzc");
                    }
                } else if (i20 == 294) {
                    new BentleyXBSCan(this);
                } else if (i20 == 45 || i20 == 46) {
                    if (i24 == 8) {
                        this.mCanParase = new YemaCanParase(this);
                        new FordYemaXPCan(this);
                        Log.d(TAG, "CARTYPE_yema_xp");
                    } else if (i24 == 11) {
                        if (this.mCarYear == 0 && (i20 == 45 || i20 == 46)) {
                            this.mCanParase = new YemaCanParase(this);
                            new FordF450Can(this);
                        } else {
                            this.mCanParase = new ReceiveCanbusDataParase(this);
                            new FocusXBSCan(this);
                        }
                    } else if (i24 == 14) {
                        new RZCFordCan(this);
                    } else if (i24 == 15) {
                        this.mCanParase = new CUSPCanParase(this);
                        new M650CUSPCan(this);
                    } else if (i24 == 17) {
                        this.mCanParase = new YemaCanParase(this);
                        new LZYemaCan(this);
                    } else {
                        if (i24 != 18) {
                            i6 = 22;
                            if (i24 != 22) {
                                if (i24 == 4) {
                                    this.mCanParase = new YemaCanParase(this);
                                    new FordF150Can(this);
                                } else if (i24 == 26) {
                                    new FordYemaDSCan(this);
                                } else {
                                    this.mCanParase = new YemaCanParase(this);
                                    new FordYemaCan(this);
                                }
                            }
                        } else {
                            i6 = 22;
                        }
                        if (i24 == i6) {
                            this.mCanParase = new YemaCanParase(this);
                        }
                        new TDFordCan(this);
                    }
                    Log.d(TAG, "CARTYPE_yema");
                } else if (i20 == 68 || i20 == 133) {
                    this.mCanParase = new MondeoLLowCanParase(this);
                } else if (i24 == 4 && (i20 == 162 || i20 == 161 || i20 == 3 || i20 == 4 || i20 == 208 || i20 == 209)) {
                    this.mCanParase = new YemaCanParase(this);
                    new FordF150Can(this);
                    Log.d(TAG, "CARTYPE_F150");
                } else if (i24 == 15 && (i20 == 162 || i20 == 250 || i20 == 161)) {
                    new M650CUSPCan(this);
                    Log.d(TAG, "CARTYPE_F150");
                } else if (i20 == 1 || i20 == 2 || i20 == 3 || i20 == 4 || i20 == 5 || i20 == 6 || i20 == 8 || i20 == 7 || i20 == 15 || i20 == 16 || i20 == 17 || i20 == 18 || i20 == 162 || i20 == 250 || i20 == 161 || i20 == 3020 || i20 == 3030) {
                    if (i24 == 1 && (i20 == 1 || i20 == 2)) {
                        new FocusCan(this);
                    } else if (i24 == 11 && (i20 == 162 || i20 == 161 || i20 == 3 || i20 == 4)) {
                        this.mCanParase = new YemaCanParase(this);
                        int i27 = this.mCarYear;
                        if (i27 == 0 || i27 == 5 || i27 == 7 || i27 == 8) {
                            new FordF450Can(this);
                        } else {
                            new FocusXBSCan(this);
                        }
                    } else {
                        int i28 = 12;
                        if (i24 != 12) {
                            if (i24 != i28 && (i20 == 162 || i20 == 161)) {
                                new FordF150Can(this);
                            } else if (i24 != 14 && (i20 == 162 || i20 == 161)) {
                                new RZCFordCan(this);
                            } else if (i24 != 19 && (i20 == 162 || i20 == 161)) {
                                new XinChiFordCan(this);
                            } else if (i24 != 18 || i24 == 22) {
                                if (i20 != 1 || i20 == 2 || i20 == 3 || i20 == 4 || i20 == 162 || i20 == 161 || i20 == 5) {
                                    i7 = 6;
                                } else if (i20 == 6) {
                                    i7 = 6;
                                } else if (i24 != 25 && (i20 == 162 || i20 == 161)) {
                                    new PAFordCan(this);
                                } else if (i24 != 21 && (i20 == 8 || i20 == 7)) {
                                    if (this.mCarYear == 1) {
                                        new GMCanService(this);
                                    }
                                } else {
                                    if (i19 == 4) {
                                        if (i20 != 15 && i20 != 16 && i20 != 17) {
                                            i9 = 18;
                                            if (i20 == 18) {
                                            }
                                        }
                                        new BuickCanService(this);
                                    } else {
                                        i9 = 18;
                                    }
                                    if (i24 != i9 && this.mLogoType == 221) {
                                        if (this.mCarYear == 1) {
                                            new GMCanService(this);
                                        } else {
                                            new BuickCanService(this);
                                        }
                                    } else {
                                        i10 = this.mLogoType;
                                        if ((i10 != 7 || i10 == 8) && ((i11 = this.mICadillacCarType) == 3 || i11 == 4 || i11 == 5)) {
                                            this.mCanParase = new BuickCanParase(this);
                                            new GMCanService(this);
                                        } else {
                                            this.mCanParase = new FordCanParase(this);
                                            new CarAirService(this);
                                        }
                                    }
                                }
                                if (i20 == i7) {
                                    i8 = 22;
                                    if (i24 == 22) {
                                        if (this.mCanParase == null) {
                                            this.mCanParase = new YemaCanParase(this);
                                        }
                                    }
                                    new TDFordCan(this);
                                } else {
                                    i8 = 22;
                                }
                                if (i24 == i8 && this.mCanParase == null) {
                                    this.mCanParase = new YemaCanParase(this);
                                }
                                new TDFordCan(this);
                            } else if (i24 != 25) {
                                if (i24 != 21) {
                                    if (i19 == 4) {
                                        if (i20 != 15) {
                                            i9 = 18;
                                            if (i20 == 18) {
                                            }
                                        }
                                        new BuickCanService(this);
                                    } else {
                                        i9 = 18;
                                    }
                                    if (i24 != i9) {
                                        i10 = this.mLogoType;
                                        if (i10 != 7) {
                                            this.mCanParase = new BuickCanParase(this);
                                            new GMCanService(this);
                                        } else {
                                            this.mCanParase = new BuickCanParase(this);
                                            new GMCanService(this);
                                        }
                                    } else {
                                        i10 = this.mLogoType;
                                        if (i10 != 7) {
                                            this.mCanParase = new BuickCanParase(this);
                                            new GMCanService(this);
                                        } else {
                                            this.mCanParase = new BuickCanParase(this);
                                            new GMCanService(this);
                                        }
                                    }
                                } else {
                                    if (i19 == 4) {
                                        if (i20 != 15) {
                                            i9 = 18;
                                            if (i20 == 18) {
                                            }
                                        }
                                        new BuickCanService(this);
                                    } else {
                                        i9 = 18;
                                    }
                                    if (i24 != i9) {
                                        i10 = this.mLogoType;
                                        if (i10 != 7) {
                                            this.mCanParase = new BuickCanParase(this);
                                            new GMCanService(this);
                                        } else {
                                            this.mCanParase = new BuickCanParase(this);
                                            new GMCanService(this);
                                        }
                                    } else {
                                        i10 = this.mLogoType;
                                        if (i10 != 7) {
                                            this.mCanParase = new BuickCanParase(this);
                                            new GMCanService(this);
                                        } else {
                                            this.mCanParase = new BuickCanParase(this);
                                            new GMCanService(this);
                                        }
                                    }
                                }
                            } else if (i24 != 21) {
                                if (i19 == 4) {
                                    if (i20 != 15) {
                                        i9 = 18;
                                        if (i20 == 18) {
                                        }
                                    }
                                    new BuickCanService(this);
                                } else {
                                    i9 = 18;
                                }
                                if (i24 != i9) {
                                    i10 = this.mLogoType;
                                    if (i10 != 7) {
                                        this.mCanParase = new BuickCanParase(this);
                                        new GMCanService(this);
                                    } else {
                                        this.mCanParase = new BuickCanParase(this);
                                        new GMCanService(this);
                                    }
                                } else {
                                    i10 = this.mLogoType;
                                    if (i10 != 7) {
                                        this.mCanParase = new BuickCanParase(this);
                                        new GMCanService(this);
                                    } else {
                                        this.mCanParase = new BuickCanParase(this);
                                        new GMCanService(this);
                                    }
                                }
                            } else {
                                if (i19 == 4) {
                                    if (i20 != 15) {
                                        i9 = 18;
                                        if (i20 == 18) {
                                        }
                                    }
                                    new BuickCanService(this);
                                } else {
                                    i9 = 18;
                                }
                                if (i24 != i9) {
                                    i10 = this.mLogoType;
                                    if (i10 != 7) {
                                        this.mCanParase = new BuickCanParase(this);
                                        new GMCanService(this);
                                    } else {
                                        this.mCanParase = new BuickCanParase(this);
                                        new GMCanService(this);
                                    }
                                } else {
                                    i10 = this.mLogoType;
                                    if (i10 != 7) {
                                        this.mCanParase = new BuickCanParase(this);
                                        new GMCanService(this);
                                    } else {
                                        this.mCanParase = new BuickCanParase(this);
                                        new GMCanService(this);
                                    }
                                }
                            }
                        } else if (i20 == 1 || i20 == 2 || i20 == 3 || i20 == 4) {
                            new FordXPCan(this);
                        } else {
                            i28 = 12;
                            if (i24 != i28) {
                                if (i24 != 14) {
                                    if (i24 != 19) {
                                        if (i24 != 18) {
                                            if (i20 != 1) {
                                                i7 = 6;
                                            } else {
                                                i7 = 6;
                                            }
                                            if (i20 == i7) {
                                                i8 = 22;
                                                if (i24 == 22) {
                                                    if (this.mCanParase == null) {
                                                        this.mCanParase = new YemaCanParase(this);
                                                    }
                                                }
                                                new TDFordCan(this);
                                            } else {
                                                i8 = 22;
                                            }
                                            if (i24 == i8) {
                                                this.mCanParase = new YemaCanParase(this);
                                            }
                                            new TDFordCan(this);
                                        } else {
                                            if (i20 != 1) {
                                                i7 = 6;
                                            } else {
                                                i7 = 6;
                                            }
                                            if (i20 == i7) {
                                                i8 = 22;
                                                if (i24 == 22) {
                                                    if (this.mCanParase == null) {
                                                        this.mCanParase = new YemaCanParase(this);
                                                    }
                                                }
                                                new TDFordCan(this);
                                            } else {
                                                i8 = 22;
                                            }
                                            if (i24 == i8) {
                                                this.mCanParase = new YemaCanParase(this);
                                            }
                                            new TDFordCan(this);
                                        }
                                    } else if (i24 != 18) {
                                        if (i20 != 1) {
                                            i7 = 6;
                                        } else {
                                            i7 = 6;
                                        }
                                        if (i20 == i7) {
                                            i8 = 22;
                                            if (i24 == 22) {
                                                if (this.mCanParase == null) {
                                                    this.mCanParase = new YemaCanParase(this);
                                                }
                                            }
                                            new TDFordCan(this);
                                        } else {
                                            i8 = 22;
                                        }
                                        if (i24 == i8) {
                                            this.mCanParase = new YemaCanParase(this);
                                        }
                                        new TDFordCan(this);
                                    } else {
                                        if (i20 != 1) {
                                            i7 = 6;
                                        } else {
                                            i7 = 6;
                                        }
                                        if (i20 == i7) {
                                            i8 = 22;
                                            if (i24 == 22) {
                                                if (this.mCanParase == null) {
                                                    this.mCanParase = new YemaCanParase(this);
                                                }
                                            }
                                            new TDFordCan(this);
                                        } else {
                                            i8 = 22;
                                        }
                                        if (i24 == i8) {
                                            this.mCanParase = new YemaCanParase(this);
                                        }
                                        new TDFordCan(this);
                                    }
                                } else if (i24 != 19) {
                                    if (i24 != 18) {
                                        if (i20 != 1) {
                                            i7 = 6;
                                        } else {
                                            i7 = 6;
                                        }
                                        if (i20 == i7) {
                                            i8 = 22;
                                            if (i24 == 22) {
                                                if (this.mCanParase == null) {
                                                    this.mCanParase = new YemaCanParase(this);
                                                }
                                            }
                                            new TDFordCan(this);
                                        } else {
                                            i8 = 22;
                                        }
                                        if (i24 == i8) {
                                            this.mCanParase = new YemaCanParase(this);
                                        }
                                        new TDFordCan(this);
                                    } else {
                                        if (i20 != 1) {
                                            i7 = 6;
                                        } else {
                                            i7 = 6;
                                        }
                                        if (i20 == i7) {
                                            i8 = 22;
                                            if (i24 == 22) {
                                                if (this.mCanParase == null) {
                                                    this.mCanParase = new YemaCanParase(this);
                                                }
                                            }
                                            new TDFordCan(this);
                                        } else {
                                            i8 = 22;
                                        }
                                        if (i24 == i8) {
                                            this.mCanParase = new YemaCanParase(this);
                                        }
                                        new TDFordCan(this);
                                    }
                                } else if (i24 != 18) {
                                    if (i20 != 1) {
                                        i7 = 6;
                                    } else {
                                        i7 = 6;
                                    }
                                    if (i20 == i7) {
                                        i8 = 22;
                                        if (i24 == 22) {
                                            if (this.mCanParase == null) {
                                                this.mCanParase = new YemaCanParase(this);
                                            }
                                        }
                                        new TDFordCan(this);
                                    } else {
                                        i8 = 22;
                                    }
                                    if (i24 == i8) {
                                        this.mCanParase = new YemaCanParase(this);
                                    }
                                    new TDFordCan(this);
                                } else {
                                    if (i20 != 1) {
                                        i7 = 6;
                                    } else {
                                        i7 = 6;
                                    }
                                    if (i20 == i7) {
                                        i8 = 22;
                                        if (i24 == 22) {
                                            if (this.mCanParase == null) {
                                                this.mCanParase = new YemaCanParase(this);
                                            }
                                        }
                                        new TDFordCan(this);
                                    } else {
                                        i8 = 22;
                                    }
                                    if (i24 == i8) {
                                        this.mCanParase = new YemaCanParase(this);
                                    }
                                    new TDFordCan(this);
                                }
                            } else if (i24 != 14) {
                                if (i24 != 19) {
                                    if (i24 != 18) {
                                        if (i20 != 1) {
                                            i7 = 6;
                                        } else {
                                            i7 = 6;
                                        }
                                        if (i20 == i7) {
                                            i8 = 22;
                                            if (i24 == 22) {
                                                if (this.mCanParase == null) {
                                                    this.mCanParase = new YemaCanParase(this);
                                                }
                                            }
                                            new TDFordCan(this);
                                        } else {
                                            i8 = 22;
                                        }
                                        if (i24 == i8) {
                                            this.mCanParase = new YemaCanParase(this);
                                        }
                                        new TDFordCan(this);
                                    } else {
                                        if (i20 != 1) {
                                            i7 = 6;
                                        } else {
                                            i7 = 6;
                                        }
                                        if (i20 == i7) {
                                            i8 = 22;
                                            if (i24 == 22) {
                                                if (this.mCanParase == null) {
                                                    this.mCanParase = new YemaCanParase(this);
                                                }
                                            }
                                            new TDFordCan(this);
                                        } else {
                                            i8 = 22;
                                        }
                                        if (i24 == i8) {
                                            this.mCanParase = new YemaCanParase(this);
                                        }
                                        new TDFordCan(this);
                                    }
                                } else if (i24 != 18) {
                                    if (i20 != 1) {
                                        i7 = 6;
                                    } else {
                                        i7 = 6;
                                    }
                                    if (i20 == i7) {
                                        i8 = 22;
                                        if (i24 == 22) {
                                            if (this.mCanParase == null) {
                                                this.mCanParase = new YemaCanParase(this);
                                            }
                                        }
                                        new TDFordCan(this);
                                    } else {
                                        i8 = 22;
                                    }
                                    if (i24 == i8) {
                                        this.mCanParase = new YemaCanParase(this);
                                    }
                                    new TDFordCan(this);
                                } else {
                                    if (i20 != 1) {
                                        i7 = 6;
                                    } else {
                                        i7 = 6;
                                    }
                                    if (i20 == i7) {
                                        i8 = 22;
                                        if (i24 == 22) {
                                            if (this.mCanParase == null) {
                                                this.mCanParase = new YemaCanParase(this);
                                            }
                                        }
                                        new TDFordCan(this);
                                    } else {
                                        i8 = 22;
                                    }
                                    if (i24 == i8) {
                                        this.mCanParase = new YemaCanParase(this);
                                    }
                                    new TDFordCan(this);
                                }
                            } else if (i24 != 19) {
                                if (i24 != 18) {
                                    if (i20 != 1) {
                                        i7 = 6;
                                    } else {
                                        i7 = 6;
                                    }
                                    if (i20 == i7) {
                                        i8 = 22;
                                        if (i24 == 22) {
                                            if (this.mCanParase == null) {
                                                this.mCanParase = new YemaCanParase(this);
                                            }
                                        }
                                        new TDFordCan(this);
                                    } else {
                                        i8 = 22;
                                    }
                                    if (i24 == i8) {
                                        this.mCanParase = new YemaCanParase(this);
                                    }
                                    new TDFordCan(this);
                                } else {
                                    if (i20 != 1) {
                                        i7 = 6;
                                    } else {
                                        i7 = 6;
                                    }
                                    if (i20 == i7) {
                                        i8 = 22;
                                        if (i24 == 22) {
                                            if (this.mCanParase == null) {
                                                this.mCanParase = new YemaCanParase(this);
                                            }
                                        }
                                        new TDFordCan(this);
                                    } else {
                                        i8 = 22;
                                    }
                                    if (i24 == i8) {
                                        this.mCanParase = new YemaCanParase(this);
                                    }
                                    new TDFordCan(this);
                                }
                            } else if (i24 != 18) {
                                if (i20 != 1) {
                                    i7 = 6;
                                } else {
                                    i7 = 6;
                                }
                                if (i20 == i7) {
                                    i8 = 22;
                                    if (i24 == 22) {
                                        if (this.mCanParase == null) {
                                            this.mCanParase = new YemaCanParase(this);
                                        }
                                    }
                                    new TDFordCan(this);
                                } else {
                                    i8 = 22;
                                }
                                if (i24 == i8) {
                                    this.mCanParase = new YemaCanParase(this);
                                }
                                new TDFordCan(this);
                            } else {
                                if (i20 != 1) {
                                    i7 = 6;
                                } else {
                                    i7 = 6;
                                }
                                if (i20 == i7) {
                                    i8 = 22;
                                    if (i24 == 22) {
                                        if (this.mCanParase == null) {
                                            this.mCanParase = new YemaCanParase(this);
                                        }
                                    }
                                    new TDFordCan(this);
                                } else {
                                    i8 = 22;
                                }
                                if (i24 == i8) {
                                    this.mCanParase = new YemaCanParase(this);
                                }
                                new TDFordCan(this);
                            }
                        }
                    }
                    Log.d(TAG, "CARTYPE_KUGA_HI");
                } else if (i24 == 12 && i20 == 220) {
                    new GMCanService(this);
                } else if (i20 == 291) {
                    new FordF450Can(this);
                } else if (i20 == 63 || i20 == 107 || i20 == 108 || i20 == 109 || i20 == 110 || i20 == 307) {
                    new GMCanService(this);
                    Log.d(TAG, "GMCanService CARTYPE_biekekaiyue_1376 CARTYPE_biekelaoyinglang_1376");
                } else if (i20 == 265 || i20 == 271 || i20 == 276) {
                    if (i24 == 18) {
                        new TDRichanCan(this);
                    } else if (i24 == 23) {
                        new XCRichanCan(this);
                    } else if (i24 == 12) {
                        new XCRichanTEANACan(this);
                    }
                } else if (i20 == 38 || i20 == 39 || i20 == 41) {
                    if (i24 == 23) {
                        new XCRichanCan(this);
                    } else if (i24 == 18) {
                        new TDRichanCan(this);
                    } else if (i24 != 25) {
                        new QX60Can(this);
                    }
                } else if (i20 == 82 || i20 == 83) {
                    if (i24 == 1) {
                        new Intent("com.szchoiceway.canbus.u6Service.U6CanService");
                    } else {
                        this.mCanParase = new CytXfyNewParase(this);
                        new GS4Service(this);
                    }
                    Log.d(TAG, "CARTYPE_U6_LO HI");
                } else if (i20 == 42 || i20 == 43 || i20 == 235 || i20 == 236) {
                    if (i24 == 4 || i24 == 5 || i24 == 6 || i24 == 10) {
                        this.mCanParase = new CamryCanParase(this);
                    }
                    int i29 = this.mLogoType;
                    if ((i29 == 137 || i29 == 136) && this.mCustomerType == 2) {
                        this.mCanParase = new CamryCanParase(this);
                    }
                    if (this.mAirSupplierID == 12) {
                        new CamryXPCan(this);
                    } else {
                        new CamryCan(this);
                    }
                    Log.i(TAG, "CARTYPE_Camery");
                } else if (i24 == 12 && ((i15 = this.mLogoType) == 136 || i15 == 138 || i15 == 137)) {
                    new CamryCan(this);
                } else if (i20 == 243 || i20 == 242) {
                    if (i24 == 17) {
                        new LuZhengAlphaCan(this);
                    } else if (i24 == 1 || i24 == 18) {
                        new CamryCan(this);
                    }
                } else if (i20 == 202 || i20 == 201 || i20 == 216 || i20 == 229 || i20 == 228) {
                    if (i24 == 8) {
                        new FordTaurusCan(this);
                    } else if (i24 == 4) {
                        this.mCanParase = new YemaCanParase(this);
                        new FordF150Can(this);
                    } else if (i24 == 12) {
                        new FordXPCan(this);
                    } else {
                        if (i24 != 18) {
                            i12 = 22;
                            if (i24 != 22) {
                                if (i24 == 15) {
                                    new M650CUSPCan(this);
                                }
                            }
                        } else {
                            i12 = 22;
                        }
                        if (i24 == i12) {
                            this.mCanParase = new YemaCanParase(this);
                        }
                        new TDFordCan(this);
                    }
                } else if (i20 == 238 || i20 == 237) {
                    if (i24 == 15) {
                        new M650CUSPCan(this);
                    } else if (i24 == 11) {
                        this.mCanParase = new YemaCanParase(this);
                        int i30 = this.mCarYear;
                    } else if (i24 == 12) {
                        new FordXPCan(this);
                    } else if (i24 == 18) {
                        new TDFordCan(this);
                    } else if (i24 == 4) {
                        this.mCanParase = new YemaCanParase(this);
                        new FordF150Can(this);
                    }
                } else if (i20 == 143 || i20 == 144 || i20 == 145 || i20 == 146 || i20 == 264) {
                    if (i24 == 4) {
                        this.mCanParase = new CytNewSylphyParase(this);
                        new OutLanderCan(this);
                    } else if (i24 == 5) {
                        if (i19 == 5) {
                            this.mCanParase = new ReceiveCanbusDataParase(this);
                        }
                        new CamryCan(this);
                    } else if (i24 == 12) {
                        new OutLanderCan(this);
                    }
                } else if (i20 == 126 || i20 == 127 || i20 == 198) {
                    if (i24 == 8 || i24 == 5 || i24 == 12) {
                        new CamryCan(this);
                    } else if (i24 == 15) {
                        new M650CUSPCan(this);
                    } else if (i24 == 18) {
                        new TdPajeroCan(this);
                    }
                } else if (i20 == 53 || i20 == 54) {
                    Log.i(TAG, "CARTYPE_Qashqai");
                    int i31 = this.mAirSupplierID;
                    if (i31 == 5 || i31 == 10) {
                        this.mCanParase = new CytXfyNewParase(this);
                    }
                    if (this.mAirSupplierID == 9) {
                        Settings.System.putString(getContentResolver(), "can_data_header", "0xAA0x55");
                        new RichanHiworldCan(this);
                    } else {
                        new RichanCan(this);
                    }
                } else if (i20 == 28 || i20 == 29) {
                    if (i24 == 5) {
                        this.mCanParase = new XFYRichanCanParase(this);
                    } else if (i24 == 10 || i24 == 4) {
                        this.mCanParase = new CytXfyNewParase(this);
                    } else if (i24 != 9 && i24 != 12) {
                        this.mCanParase = new XFYRichanCanParase(this);
                    }
                    if (this.mAirSupplierID == 9) {
                        Settings.System.putString(getContentResolver(), "can_data_header", "0xAA0x55");
                        new RichanHiworldCan(this);
                    } else {
                        new RichanCan(this);
                    }
                    Log.i(TAG, "CARTYPE_Xtrail ");
                } else if (i20 == 217) {
                    this.mCanParase = new CamryCanParase(this);
                    new VWT6LZCan(this);
                } else if (i20 == 218 || i20 == 232 || i20 == 288) {
                    if (i24 == 10) {
                        new Intent("com.szchoiceway.canbus.maserati.MaseratiCanService");
                    } else if (i24 == 12) {
                        new SPJeepCan(this);
                    } else if (i24 == 17) {
                        if (i19 == 55) {
                            new SPJeepCan(this);
                        } else {
                            new ChryslerCan(this);
                        }
                    }
                } else if (i20 == 230) {
                    if (i24 == 17) {
                        if (this.mCarYear == 1) {
                            new ChryslerCan(this);
                        } else {
                            this.mCanParase = new RZCAtmosphereCan(this);
                            new LZMaseratiCan(this);
                        }
                    }
                } else if (i24 == 18 && (i20 == 256 || i20 == 200)) {
                    new TDFordCan(this);
                } else if (i20 == 76 || i20 == 60 || i20 == 77) {
                    if (i24 == 1 || i24 == 18) {
                        new BnrSonataCan(this);
                        Log.d(TAG, " bnr CARTYPE_sonata8 ");
                    } else if (i24 == 6) {
                        this.mCanParase = new CytXfyNewParase(this);
                        new RichanCan(this);
                    } else if (i24 == 12) {
                        new XPXianDaiCan(this);
                    } else if (i24 == 14) {
                        Settings.System.putString(getContentResolver(), "can_data_header", "0xFD");
                        new RZCIX45Can(this);
                    } else {
                        if (i24 == 4) {
                            this.mCanParase = new CytXfyNewParase(this);
                        } else {
                            this.mCanParase = new SonataCanParase(this);
                        }
                        new SonataCan(this);
                        Log.d(TAG, " CARTYPE_sonata8 ");
                    }
                } else if (i20 == 123) {
                    if (i24 == 2) {
                        new BnrSonataCan(this);
                        Log.d(TAG, "CARTYPE_XIANDAI_IX35");
                    } else if (i24 == 12) {
                        new XPXianDaiCan(this);
                    } else if (i24 == 14) {
                        Settings.System.putString(getContentResolver(), "can_data_header", "0xFD");
                        new RZCIX45Can(this);
                    }
                } else if (i20 == 215 || i20 == 150) {
                    if (i24 == 1) {
                        new BnrSonataCan(this);
                        Log.d(TAG, "CARTYPE_XIANDAI_IX35");
                    } else if (i24 == 12) {
                        new XPXianDaiCan(this);
                    }
                } else if (i20 == 203 || i20 == 204) {
                    if (i24 == 14) {
                        Settings.System.putString(getContentResolver(), "can_data_header", "0xFD");
                        new RZCIX45Can(this);
                    } else if (i24 == 1) {
                        new BnrSonataCan(this);
                    } else if (i24 == 12) {
                        new XPXianDaiCan(this);
                    }
                } else if (i20 == 305) {
                    this.mCanParase = new VWCanParase(this);
                    new GS4Service(this);
                    Log.i(TAG, "CARTYPE_YAGE7");
                } else if (i20 == 9 || i20 == 13 || i20 == 10 || i20 == 58) {
                    new YageCan(this);
                } else if (i20 == 69 || i20 == 70) {
                    if (i24 == 1) {
                        new FocusCan(this);
                    } else if (i24 == 12) {
                        new FordXPCan(this);
                    } else if (i24 == 14) {
                        new RZCFordCan(this);
                    } else if (i24 == 18) {
                        new TDMondeoZhiShengCan(this);
                    } else {
                        this.mCanParase = new CamryCanParase(this);
                        new MondeoZhiShengCan(this);
                    }
                    Log.d(TAG, "MondeoZhiShengService 88888");
                } else if (i20 == 141 || i20 == 142) {
                    if (i24 == 14) {
                        new Golf7CanService(this);
                    } else {
                        new DasAutoCan(this);
                    }
                    Log.i(TAG, "CARTYPE_VW_TURUI_LO ");
                } else if (i20 == 20 || i20 == 306 || i20 == 176 || i20 == 177 || i20 == 49 || i20 == 50 || i20 == 105 || i20 == 106 || i20 == 66 || i20 == 67 || i20 == 309 || i20 == 310) {
                    new GMCanService(this);
                } else if (i20 == 103 || i20 == 104) {
                    if (i24 == 2) {
                        new BnrSonataCan(this);
                    } else if (i24 == 12) {
                        new XPXianDaiCan(this);
                    } else {
                        this.mCanParase = new CamryCanParase(this);
                        new CamryCan(this);
                    }
                    Log.i(TAG, "CARTYPE_K3_LO HI");
                } else if (i20 == 59) {
                    if (i24 == 12 || i24 == 17) {
                        if (i19 == 52 && i24 == 12) {
                            new XPBenchiCan2(this);
                        } else {
                            new XPBenchiCan(this);
                        }
                    } else if (i24 == 16) {
                        new XPBenchiCan2(this);
                    } else if (i24 == 1 || i24 == 18) {
                        new TangduBenchiCan(this);
                    } else {
                        if (i24 != 3) {
                            Settings.System.putString(getContentResolver(), "can_data_header", "0x5A0xA5");
                        }
                        new BenchiCan(this);
                    }
                    Log.d(TAG, "CARTYPE_BENCHIWEITING");
                } else if (i20 == 266) {
                    if (i24 == 17 || i24 == 11) {
                        new CamaroLZCan(this);
                    } else {
                        new CamaroOudiCan(this);
                    }
                } else if (i20 == 311) {
                    if (i24 == 11) {
                        new XBSMaseratiCan(this);
                    }
                } else if (i20 == 55 || i20 == 56 || i20 == 86 || i20 == 323 || i20 == 87) {
                    if (i24 == 11) {
                        new QX60Can(this);
                    } else {
                        if (i20 == 55 || i20 == 56) {
                            if (i24 == 20) {
                                this.mCanParase = new DaoJunCanParase(this);
                            } else {
                                this.mCanParase = new CamryCanParase(this);
                            }
                        }
                        new SiyuCan(this);
                    }
                    Log.d(TAG, "CARTYPE_Siyu2016_LO HI");
                } else if (i20 == 325 || i20 == 326) {
                    new SiyuCan(this);
                    Log.d(TAG, "CARTYPE_CRV2015_LO HI");
                } else if (i20 == 312 || i20 == 313) {
                    this.mCanParase = new CamryCanParase(this);
                    new H2Service(this);
                    Log.d(TAG, "CARTYPE_HavalH2_LO HI");
                } else if (i20 == 61 || i20 == 62) {
                    if (i24 == 5) {
                        this.mCanParase = new CamryCanParase(this);
                        new Intent("com.szchoiceway.canbus.Haval.XFYH6Service");
                    } else if (i24 == 18) {
                        new TDH6Service(this);
                    } else {
                        this.mCanParase = new CamryCanParase(this);
                        new H6Service(this);
                    }
                    Log.d(TAG, " XFYH6Service CARTYPE_HavalH6_LO HI");
                } else if (i20 == 244) {
                    if (i24 == 12) {
                        new RenaultXpCan(this);
                    } else {
                        new SubaruXvCan(this);
                    }
                } else if (i20 == 278) {
                    new GMCXPCan(this);
                } else if (i20 == 280 || i20 == 281) {
                    if (i24 == 9) {
                        Settings.System.putString(getContentResolver(), "can_data_header", "0x5A0xA5");
                        new RenaultHiworldCan(this);
                    } else {
                        new RenaultXpCan(this);
                    }
                } else if (i20 == 172 || i20 == 173 || i20 == 171) {
                    if (i24 == 5) {
                        this.mCanParase = new CamryCanParase(this);
                        new CarCoolKeleos(this);
                    } else if (i24 == 12) {
                        new KoleosXpCan(this);
                    } else {
                        new KeleosCan(this);
                    }
                    Log.d(TAG, "CARTYPE_KOLEOS_LO HI");
                } else if (i20 == 112 || i20 == 111) {
                    if (i24 != 1) {
                        i13 = 6;
                        if (i24 == 6) {
                            if (i24 != i13 || i24 == 4) {
                                this.mCanParase = new VWCanParase(this);
                            } else if (i24 == 14 && !getVerticalToHorizontal()) {
                                this.mCanParase = new RZCCanParase(this);
                            }
                            new TuGuanCan(this);
                        } else if (i24 == 12 || i24 == 14 || i24 == 4) {
                            i13 = 6;
                            if (i24 != i13) {
                                this.mCanParase = new VWCanParase(this);
                            } else {
                                this.mCanParase = new VWCanParase(this);
                            }
                            new TuGuanCan(this);
                        } else if (i24 == 9 && ((i14 = this.mLogoType) == 19 || i14 == 131 || i14 == 132 || i14 == 128 || i14 == 129)) {
                            this.mCanParase = new VWCanParase(this);
                            new Golf7CanService(this);
                        } else if (i24 == 5) {
                            this.mCanParase = new VWCanParase(this);
                            new CarAirService(this);
                        }
                    } else {
                        i13 = 6;
                        if (i24 != i13) {
                            this.mCanParase = new VWCanParase(this);
                        } else {
                            this.mCanParase = new VWCanParase(this);
                        }
                        new TuGuanCan(this);
                    }
                    Log.i(TAG, "TuGuanCanService ");
                } else if (i20 == 113 || i20 == 114) {
                    if (i24 == 5) {
                        this.mCanParase = new VWCanParase(this);
                        new CarAirService(this);
                    } else if (i24 == 14 && !getVerticalToHorizontal()) {
                        this.mCanParase = new RZCCanParase(this);
                        Intent intent3 = new Intent("com.szchoiceway.canbus.DaZhong.RZCGolf7CanService");
                        intent3.setPackage("com.szchoiceway.canbus");
                        startServiceAsUser(intent3, UserHandle.CURRENT);
                    } else {
                        int i32 = this.mAirSupplierID;
                        if (i32 == 9 || i32 == 1 || i32 == 4 || i32 == 6 || i32 == 12 || i32 == 14) {
                            this.mCanParase = new VWCanParase(this);
                        }
                        new Golf7CanService(this);
                    }
                    Log.i(TAG, "Golf7CanService ");
                } else if (i20 == 78 || i20 == 79) {
                    if (i24 == 5 || i24 == 1 || i24 == 18) {
                        if (i24 == 5 || i24 == 10) {
                            this.mCanParase = new CytXfyNewParase(this);
                        }
                        new RichanCan(this);
                    } else {
                        new CamryCan(this);
                    }
                    Log.d(TAG, "CARTYPE_Xuanyi_LO_NEW HI");
                } else if (i20 == 292) {
                    if (i24 == 8) {
                        new BenzGLSCan(this);
                    } else if (i24 == 17) {
                        new LuZhengLandRoverCan(this);
                    } else if (i24 == 18) {
                        new TDLandRoverCan(this);
                    } else {
                        new KWLandRoverCan(this);
                    }
                } else if (i20 == 205 || i20 == 247) {
                    if (i20 != 247) {
                        this.mCanParase = new CUSPCanParase(this);
                    }
                    if (this.mAirSupplierID == 12 && this.mCarType == 247) {
                        new Intent("com.szchoiceway.canbus.GMC.GMCXPCanService");
                    } else {
                        new M650CUSPCan(this);
                    }
                    Log.i(TAG, "CARTYPE_M650_LO");
                } else if (i20 == 206 || i20 == 207) {
                    this.mCanParase = new CytNewSylphyParase(this);
                    Log.i(TAG, "CARTYPE_M650_HI");
                } else if (i20 == 102 || i20 == 101) {
                    if (i24 == 5) {
                        new RichanCan(this);
                    } else {
                        new KeleosCan(this);
                    }
                } else if (i20 == 262) {
                    if (i24 == 17) {
                        new LuZhengFordMaxCan(this);
                    }
                } else if (i20 == 287) {
                    if (i24 != 20 && i24 == 11) {
                        new DodgeJcuvKwCan(this);
                    }
                } else if (i20 == 254) {
                    if (i24 == 25) {
                        new PARichanCan(this);
                    } else {
                        new RichanCan(this);
                    }
                } else if (i20 == 329) {
                    if (i24 == 5) {
                        this.mCanParase = new XFYRichanCanParase(this);
                    }
                    new XFYXimaCan(this);
                    Log.i(TAG, "CARTYPE_XIMA_LO HI ");
                } else if (i20 == 251) {
                    if (i24 == 19) {
                        if (this.mCarYear == 1) {
                            new XCPathFinderCan(this);
                        } else {
                            new XCRichanTEANACan(this);
                        }
                    } else if (this.mCarYear == 1) {
                        new PathFinderCan(this);
                    } else {
                        new OudiPathFinderCan(this);
                    }
                } else if (i20 == 181) {
                    new BenzGLSCan(this);
                    Log.d(TAG, "CARTYPE_BENZ_GLS");
                } else if (i20 == 190 || i20 == 191) {
                    if (i24 == 17) {
                        this.mCanParase = new BenzMLCanParase(this);
                        new LZBenzMLCan(this);
                    }
                    Log.d(TAG, "CARTYPE_BENZ_ML");
                } else if (i20 == 274) {
                    new VinFastCan(this);
                } else if (i20 == 275) {
                    new XinChengXianDaiCan(this);
                } else if (i20 == 71) {
                    new GS4Service(this);
                } else if (i20 == 331) {
                    this.mCanParase = new XFYCS35CanParase(this);
                    new CS35Can(this);
                    Log.d(TAG, "CARTYPE_CS35_LO HI");
                } else if (i20 == 332) {
                    if (i24 == 1 || i24 == 2 || i24 == 18) {
                        this.mCanParase = new BuickCanParase(this);
                        new BnrCS75Can(this);
                        Log.i(TAG, "Cs75AirPannelService CARTYPE_CS75 ");
                    } else {
                        new Intent("com.szchoiceway.canbus.CS75.CS75CanService");
                        Log.i(TAG, "CARTYPE_CS75 ");
                    }
                } else if (i20 == 174 || i20 == 175) {
                    new CamryCan(this);
                    Log.d(TAG, "CARTYPE_OLD_HUANGGUAN_LO HI");
                } else if (i20 == 337) {
                    if (i24 == 1 || i24 == 12) {
                        new SiyuCan(this);
                        Log.d(TAG, "mAirSupplierID == 1 CARTYPE_GUANDAO_LO HI");
                    } else {
                        Log.d(TAG, "mAirSupplierID == other  CARTYPE_GUANDAO_LO HI");
                    }
                } else if (i20 == 92 || i20 == 93) {
                    if (i24 == 3) {
                        new BgPorscheCayenneCan(this);
                        Log.i(TAG, "KSP CARTYPE_MACAN_LO HI");
                    } else if (i24 == 17) {
                        new PorscheLZCan(this);
                    }
                } else if (i20 == 2100 || i20 == 4900 || i20 == 3800 || i20 == 336) {
                    if (i24 != 9) {
                        new Baojun730Can(this);
                    }
                } else if (i20 != 340 && i20 != 341 && i20 != 347) {
                    new RichanCan(this);
                } else if (i24 == 23) {
                    this.mCanParase = new RZCAtmosphereCan(this);
                    new XCCorvetteCan(this);
                }
            }
        }
        Intent intent4 = new Intent("com.szchoiceway.canbus.CanbusRecDataService");
        intent4.setPackage("com.szchoiceway.canbus");
        startServiceAsUser(intent4, UserHandle.CURRENT);
        OnCanParaseListener onCanParaseListener = this.mCanParase;
        if (onCanParaseListener != null) {
            onCanParaseListener.initCanInfor();
        }
        this.mRadarPopWindow = new RadarPopWindow(this);
    }

    public void setCarType(int mCarYear) {
        Log.i(TAG, "setCarType mCarYear = " + mCarYear);
        int i = this.mLogoType;
        if (i == 35 || i == 34 || i == 33 || i == 36 || i == 37 || i == 40) {
            this.mCarType = 31;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 30 || i == 38) {
            if (this.mAirSupplierID == 11) {
                this.mCarType = EventUtils.CARTYPE_TULE_LO;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 31 || i == 39) {
            if (this.mAirSupplierID == 11) {
                this.mCarType = EventUtils.CARTYPE_TULE_HI;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 41) {
            int i2 = this.mAirSupplierID;
            if (i2 == 11 || i2 == 18 || i2 == 25) {
                return;
            }
            this.mCarType = 30;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 80 || i == 81) {
            if (mCarYear == 1 || mCarYear == 2) {
                this.mCarType = EventUtils.CARTYPE_LKSS;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            } else {
                if (mCarYear == 3) {
                    this.mCarType = EventUtils.CARTYPE_Cruiser_100_HI;
                    this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                    return;
                }
                return;
            }
        }
        int i3 = this.mAirSupplierID;
        if (i3 == 18 && i == 272) {
            this.mCarType = 23;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 293 || i == 338 || (i == 271 && i3 == 11)) {
            this.mCarType = EventUtils.CARTYPE_TULE_HI;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 214 || i == 253 || i == 255) {
            this.mCarType = 75;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 194 || i == 295 || i == 195) {
            this.mCarType = 110;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 188 || i == 219 || i == 254) {
            if (this.mCustomerType == 4) {
                if (i == 254 && mCarYear == 0) {
                    this.mCarType = 53;
                } else {
                    this.mCarType = 27;
                }
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 166) {
            if (i3 == 5) {
                this.mCarType = 42;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 233 || i == 234) {
            if (i3 == 11) {
                this.mCarType = 72;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 72) {
            if (i3 == 18) {
                this.mCarType = 74;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 198) {
            if (i3 == 4) {
                this.mCarType = EventUtils.CARTYPE_OULANDE_NEW_HI;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 208) {
            if (i3 != 4) {
                this.mCarType = 12;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 209) {
            if (i3 != 4) {
                this.mCarType = 11;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        int i4 = this.mCarType;
        if (i4 == 305) {
            if (i3 == 10) {
                this.mCarType = 43;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 137 || i == 138 || i == 136) {
            if (i3 == 0 || i3 == 25) {
                this.mCarType = 43;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            }
            if (this.mCustomerType == 4) {
                int i5 = this.mLogoType;
                if (i5 == 137) {
                    this.mCarType = 43;
                } else if (i5 == 136) {
                    this.mCarType = 42;
                }
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 179) {
            if (i3 == 18) {
                this.mCarType = EventUtils.CARTYPE_INFINITE_QX70;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 261 || i == 273) {
            this.mCarType = 98;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i4 == 327) {
            if (this.mCustomerType == 2) {
                this.mCarType = 42;
            } else {
                this.mCarType = 55;
            }
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i4 == 328) {
            if (this.mCustomerType == 2) {
                this.mCarType = 43;
            } else {
                this.mCarType = 55;
            }
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 159 || i == 160) {
            this.mCarType = 43;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 319) {
            this.mCarType = 111;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 320) {
            this.mCarType = 112;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 154) {
            this.mCarType = 114;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 153) {
            this.mCarType = 113;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 122 || i == 121 || i == 330) {
            this.mCarType = EventUtils.CARTYPE_KOLEOS_LO;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 8 || i == 7) {
            Log.i(TAG, "mICadillacCarType: " + this.mICadillacCarType);
            int i6 = this.mICadillacCarType;
            if (i6 == 3 || i6 == 4 || i6 == 5) {
                this.mCarType = 16;
                this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                return;
            }
            return;
        }
        if (i == 335) {
            if (i3 == 1 || i3 == 2 || i3 == 18) {
                this.mCarType = EventUtils.CARTYPE_CS75;
            } else if (mCarYear == 1) {
                this.mCarType = EventUtils.CARTYPE_OLD_HUANGGUAN_HI;
            } else {
                this.mCarType = EventUtils.CARTYPE_OLD_HUANGGUAN_LO;
            }
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if (i == 200) {
            if (i3 != 18) {
                if (mCarYear == 1) {
                    this.mCarType = 90;
                    this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                    return;
                } else {
                    this.mCarType = EventUtils.CARTYPE_2016EXLORER_LO;
                    this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
                    return;
                }
            }
            return;
        }
        if (i3 != 17 && (i == 190 || i == 191)) {
            this.mCarType = EventUtils.CARTYPE_BENZ_GLS;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
            return;
        }
        if ((i == 220 || i == 349 || i == 353 || i == 221 || i == 224 || i == 257 || i == 258 || i == 259 || i == 260) && i3 != 12) {
            this.mCarType = 16;
            this.mProvider.updateRecord("Sys_CarType", this.mCarType + "");
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        DoorInfoWindow doorInfoWindow = this.doorInfoWindow;
        if (doorInfoWindow != null) {
            doorInfoWindow.onDetachedFromWindow();
        }
        OnCanParaseListener onCanParaseListener = this.mCanParase;
        if (onCanParaseListener != null) {
            onCanParaseListener.uninCanInfor();
        }
        this.mCanParase = null;
        unbindService(this.mEvtSc);
        RadarPopWindow radarPopWindow = this.mRadarPopWindow;
        if (radarPopWindow != null) {
            radarPopWindow.onDestroy();
        }
    }

    public SysProviderOpt getProvider() {
        return this.mProvider;
    }

    public BlobProvider getBlobProvider() {
        return this.mBlobProvider;
    }

    public int getCanCarType() {
        return this.mCarType;
    }

    public int getLogoType() {
        return this.mLogoType;
    }

    public int getmCustomerType() {
        return this.mCustomerType;
    }

    public int getmUINumber() {
        return this.mUINumber;
    }

    public int getAirSupplierID() {
        return this.mAirSupplierID;
    }

    public int getCarYear() {
        return this.mCarYear;
    }

    public LoadConfig getConfig() {
        return mConfig;
    }

    public IEventService getEvtService() {
        if (this.mEvtService == null) {
            Intent intent = new Intent("com.szchoiceway.eventcenter.EventService");
            if (Build.VERSION.SDK_INT >= 25) {
                intent.setPackage("com.szchoiceway.eventcenter");
            }
            bindService(intent, this.mEvtSc, 1);
        }
        return this.mEvtService;
    }

    public void addFreqRecord(stYageRadioInfo.FrequencyListHolder rec) {
        synchronized (this.mvtFreqRec) {
            this.mvtFreqRec.add(rec);
        }
    }

    public void ClearFreqRecord() {
        synchronized (this.mvtFreqRec) {
            this.mvtFreqRec.clear();
        }
    }

    public int getFreqRecCount() {
        int size;
        synchronized (this.mvtFreqRec) {
            size = this.mvtFreqRec.size();
        }
        return size;
    }

    public Vector<stYageRadioInfo.FrequencyListHolder> getFreqRecord() {
        Vector<stYageRadioInfo.FrequencyListHolder> vector;
        synchronized (this.mvtFreqRec) {
            vector = (Vector) this.mvtFreqRec.clone();
        }
        return vector;
    }

    public void addPresetStationRecord(stYageRadioInfo.PresetStationListHolder rec) {
        synchronized (this.mvtPresetRec) {
            this.mvtPresetRec.add(rec);
        }
    }

    public void removePresetStationRecord(int iLocal) {
        synchronized (this.mvtPresetRec) {
            this.mvtPresetRec.remove(iLocal);
        }
    }

    public void ClearPresetStationRecord() {
        synchronized (this.mvtPresetRec) {
            this.mvtPresetRec.clear();
        }
    }

    public int getPresetStationRecCount() {
        int size;
        synchronized (this.mvtPresetRec) {
            size = this.mvtPresetRec.size();
        }
        return size;
    }

    public void setElement(stYageRadioInfo.PresetStationListHolder rec, int location) {
        synchronized (this.mvtPresetRec) {
            this.mvtPresetRec.setElementAt(rec, location);
        }
    }

    public void setPresetStationRecSize(int iSize) {
        synchronized (this.mvtPresetRec) {
            this.mvtPresetRec.setSize(iSize);
        }
    }

    public void addElePresetStationRecord(int i, stYageRadioInfo.PresetStationListHolder rec) {
        synchronized (this.mvtPresetRec) {
            this.mvtPresetRec.setElementAt(rec, i);
        }
    }

    public Vector<stYageRadioInfo.PresetStationListHolder> getPresetStationRecord() {
        Vector<stYageRadioInfo.PresetStationListHolder> vector;
        synchronized (this.mvtPresetRec) {
            vector = (Vector) this.mvtPresetRec.clone();
        }
        return vector;
    }

    public void addCDLstRecord(stJeepCDInfo.CDInforListHolder rec) {
        synchronized (this.mvtCDLstRec) {
            this.mvtCDLstRec.add(rec);
        }
    }

    public void removeCDLstRecord(int iLocal) {
        synchronized (this.mvtCDLstRec) {
            this.mvtCDLstRec.remove(iLocal);
        }
    }

    public void ClearCDLstRecord() {
        synchronized (this.mvtCDLstRec) {
            this.mvtCDLstRec.clear();
        }
    }

    public int getCDLstRecCount() {
        int size;
        synchronized (this.mvtCDLstRec) {
            size = this.mvtCDLstRec.size();
        }
        return size;
    }

    public void setElement(stJeepCDInfo.CDInforListHolder rec, int location) {
        synchronized (this.mvtCDLstRec) {
            this.mvtCDLstRec.setElementAt(rec, location);
        }
    }

    public void setCDLstRecSize(int iSize) {
        synchronized (this.mvtCDLstRec) {
            this.mvtCDLstRec.setSize(iSize);
        }
    }

    public void addEleCDLstRecord(int i, stJeepCDInfo.CDInforListHolder rec) {
        synchronized (this.mvtCDLstRec) {
            this.mvtCDLstRec.setElementAt(rec, i);
        }
    }

    public Vector<stJeepCDInfo.CDInforListHolder> getCDLstRecord() {
        Vector<stJeepCDInfo.CDInforListHolder> vector;
        synchronized (this.mvtCDLstRec) {
            vector = (Vector) this.mvtCDLstRec.clone();
        }
        return vector;
    }

    public void addUSBFolderLstRecord(stJeepCDInfo.DirPathInfo rec) {
        synchronized (this.mvtUSBFolderLstRec) {
            this.mvtUSBFolderLstRec.add(rec);
        }
    }

    public void removeUSBFolderLstRecord(int iLocal) {
        synchronized (this.mvtUSBFolderLstRec) {
            this.mvtUSBFolderLstRec.remove(iLocal);
        }
    }

    public void ClearUSBFolderLstRecord() {
        synchronized (this.mvtUSBFolderLstRec) {
            this.mvtUSBFolderLstRec.clear();
        }
    }

    public int getUSBFolderLstRecCount() {
        int size;
        synchronized (this.mvtUSBFolderLstRec) {
            size = this.mvtUSBFolderLstRec.size();
        }
        return size;
    }

    public Vector<stJeepCDInfo.DirPathInfo> getUSBFolderLstRecord() {
        Vector<stJeepCDInfo.DirPathInfo> vector;
        synchronized (this.mvtUSBFolderLstRec) {
            vector = (Vector) this.mvtUSBFolderLstRec.clone();
        }
        return vector;
    }

    public boolean getVerticalToHorizontal() {
        return this.bVerticalToHorizontal;
    }

    public boolean isHorizontal() {
        return getResources().getConfiguration().orientation == 2;
    }

    public int getStatusBarHeight() {
        Resources resources = getResources();
        if (resources.getConfiguration().orientation == 1) {
            return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        }
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height_landscape", "dimen", "android"));
    }

    public int getNavigationBarHeight() {
        Resources resources = getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    public void setNeedSendData(int needSendData) {
        if (needSendData == 1) {
            this.mNeedBroadcastSendData = true;
            this.mNeedBroadcastSendA6Data = false;
        } else if (needSendData == 2) {
            this.mNeedBroadcastSendData = false;
            this.mNeedBroadcastSendA6Data = true;
        } else {
            this.mNeedBroadcastSendData = false;
            this.mNeedBroadcastSendA6Data = false;
        }
    }

    public boolean getNeedSendData() {
        return this.mNeedBroadcastSendData;
    }

    public void setOutputData(byte[] byData) {
        if (getNeedSendData()) {
            Intent intent = new Intent("Senddata");
            intent.putExtra("Senddata_info", byData);
            sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public void setCarPlayPhoneCallStatus(boolean bStatus) {
        this.bCarPlayPhoneCall = bStatus;
    }

    public boolean getCarPlayPhoneCallStatus() {
        return this.bCarPlayPhoneCall;
    }

    public void setConfig(int carType, int airId, int CustomerType, int inforId) throws Throwable {
        if (mConfig != null) {
            Log.i(TAG, "carType = " + carType + ", airId = " + airId + ", inforId = " + inforId);
            mConfig.loadConfig(carType, airId, CustomerType, inforId);
            Log.i(TAG, "getConfig().getNaviBarType() = " + getConfig().getNaviBarType());
        }
    }

    private String getVersionName() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    private void writeConfigXml(String pathName) {
        try {
            InputStream inputStreamOpen = getResources().getAssets().open("config.xml");
            FileOutputStream fileOutputStream = new FileOutputStream(pathName);
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i <= 0) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i);
                }
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            inputStreamOpen.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            Runtime.getRuntime().exec("chmod 777 " + pathName);
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void rebootSystem() {
        Log.i(TAG, "rebootSystem: getUSBModeHost() = " + getUSBModeHost());
        if (this.isReboot || !getUSBModeHost()) {
            return;
        }
        this.isReboot = true;
        new Thread(new Runnable() { // from class: com.szchoiceway.canbus.CanApp.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Runtime.getRuntime().exec("sync\n");
                    Thread.sleep(500L);
                    CanApp.this.getEvtService().sendSoftWareReboot();
                    Thread.sleep(1000L);
                    CanApp.this.getEvtService().sendSystemReset();
                    ((PowerManager) CanApp.this.getSystemService("power")).reboot(null);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0047 -> B:30:0x005c). Please report as a decompilation issue!!! */
    private boolean getUSBModeHost() throws Throwable {
        File file = new File(usb_otg_switch);
        byte[] bArr = new byte[100];
        boolean z = false;
        if (!file.exists()) {
            return false;
        }
        ?? r2 = 0;
        FileInputStream fileInputStream = null;
        r2 = 0;
        try {
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        String str = new String(bArr, 0, fileInputStream2.read(bArr));
                        Log.d(TAG, "getUSBModeHost " + str);
                        z = !"peripheral\n".equals(str);
                        fileInputStream2.close();
                        r2 = str;
                    } catch (IOException e) {
                        e = e;
                        fileInputStream = fileInputStream2;
                        e.printStackTrace();
                        r2 = fileInputStream;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                            r2 = fileInputStream;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r2 = fileInputStream2;
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
            r2 = r2;
        }
        return z;
    }

    public void savaTPMSData(byte[] data) {
        if (data == null || data.length < 10) {
            return;
        }
        byte[] bArr = this.mTPMSData;
        ArrayCopyUtil.arraycopy(data, 2, bArr, 0, bArr.length);
    }

    public boolean savaDriverData(byte[] data) {
        boolean zCheckSeatState;
        if (data == null || data.length < 10) {
            return false;
        }
        boolean z = this.mDriverDataInit;
        if (!z) {
            this.mDriverDataInit = true;
        } else {
            if (z && this.mCustomerDataInit) {
                zCheckSeatState = checkSeatState(0, data[2]);
            }
            byte[] bArr = this.mDriverData;
            ArrayCopyUtil.arraycopy(data, 2, bArr, 0, bArr.length);
            return zCheckSeatState;
        }
        zCheckSeatState = false;
        byte[] bArr2 = this.mDriverData;
        ArrayCopyUtil.arraycopy(data, 2, bArr2, 0, bArr2.length);
        return zCheckSeatState;
    }

    public byte[] getDriverData() {
        return this.mDriverData;
    }

    public boolean savaCustomerData(byte[] data) {
        boolean zCheckSeatState;
        if (data == null || data.length < 10) {
            return false;
        }
        boolean z = this.mCustomerDataInit;
        if (!z) {
            this.mCustomerDataInit = true;
        } else {
            if (this.mDriverDataInit && z) {
                zCheckSeatState = checkSeatState(1, data[2]);
            }
            byte[] bArr = this.mCustomerData;
            ArrayCopyUtil.arraycopy(data, 2, bArr, 0, bArr.length);
            return zCheckSeatState;
        }
        zCheckSeatState = false;
        byte[] bArr2 = this.mCustomerData;
        ArrayCopyUtil.arraycopy(data, 2, bArr2, 0, bArr2.length);
        return zCheckSeatState;
    }

    private boolean checkSeatState(int curSeate, byte seatPos) {
        if (curSeate == 0) {
            if (seatPos != this.mDriverData[0]) {
                this.mCurSeat = 0;
                return true;
            }
        } else if (curSeate == 1 && seatPos != this.mCustomerData[0]) {
            this.mCurSeat = 1;
            return true;
        }
        return false;
    }

    public int getSeatState() {
        return this.mCurSeat;
    }

    public void setSeatState(int state) {
        this.mCurSeat = state;
    }

    public byte[] getCustomerData() {
        return this.mCustomerData;
    }

    public byte[] getTPMSData() {
        return this.mTPMSData;
    }

    public void setLampIndex(int index) {
        this.mCurLamp = index;
    }

    public int getLampIndex() {
        return this.mCurLamp;
    }

    public boolean getCarPlayCallStatus() {
        boolean zEquals = AtmosphereMainActivity.FRAGMENT_HOME_PAGE.equals(SystemProperties.get("CarplayCallStatus", AtmosphereMainActivity.FRAGMENT_COLOR_PAGE));
        Log.i(TAG, "setCarPlayCallStatus: isCall = " + zEquals);
        return zEquals;
    }

    public void sendBroadcastCanKeyExtra(Context context, String action, int iExtraData) {
        if (context == null) {
            return;
        }
        if (this.mProvider.getRecordBoolean(SysProviderOpt.SYS_BT_LAUNCH_SOUND_KEY, false) && (iExtraData == 3 || iExtraData == 2)) {
            return;
        }
        Intent intent = new Intent(action);
        intent.putExtra("com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT_EXTRA", iExtraData);
        context.sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void addEventServiceConnectCallback(String tag, EventServiceConnectCallback callback) {
        this.mEventServiceConnectCallbackMap.put(tag, callback);
    }

    public void removeEventServiceConnectCallback(String tag) {
        this.mEventServiceConnectCallbackMap.remove(tag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyEventServiceConnected() {
        Iterator<EventServiceConnectCallback> it = this.mEventServiceConnectCallbackMap.values().iterator();
        while (it.hasNext()) {
            it.next().connected();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyEventServiceDisConnected() {
        Iterator<EventServiceConnectCallback> it = this.mEventServiceConnectCallbackMap.values().iterator();
        while (it.hasNext()) {
            it.next().disConnected();
        }
    }

    public static int getOrientation() {
        return mOrientation;
    }

    public static int getScreenWidth() {
        return screenWidth;
    }

    public static int getScreenHeight() {
        return screenHeight;
    }
}
