package com.szchoiceway.eventcenter.Dialog;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.szchoiceway.eventcenter.CarFactoryUtils;
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.IniFile;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.MultipleUtils;
import com.szchoiceway.ziputils.Zip4jUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import net.lingala.zip4j.util.InternalZipConstants;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class LoadScreenCfgDialog {
    private static final int MAX_COUNT = 15;
    private static final String TAG = "LoadScreenCfgDialog";
    private Callback mCallBack;
    private Context mContext;
    private EventApp mEvtApp;
    private String mPath;
    private TextView mTextView;
    private AlertDialog mTipsDialog;
    private boolean isDialogShow = false;
    private int mCount = 15;
    private String mOrientation = "1";
    private String mWidth = "0";
    private String mHeight = "0";
    private String mChip = "0";
    private String mPanelType = "0";
    private String mCurParam = "";
    private boolean bSamefile = false;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.eventcenter.Dialog.LoadScreenCfgDialog.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            LoadScreenCfgDialog.access$110(LoadScreenCfgDialog.this);
            if (LoadScreenCfgDialog.this.mCount == 0) {
                if (LoadScreenCfgDialog.this.mCallBack != null) {
                    if (!LoadScreenCfgDialog.this.bSamefile) {
                        LoadScreenCfgDialog.this.mCallBack.onOkClicked();
                    }
                    LoadScreenCfgDialog.this.hideDialog();
                }
            } else {
                sendEmptyMessageDelayed(0, 1000L);
            }
            LoadScreenCfgDialog.this.mTextView.setText(LoadScreenCfgDialog.this.getStrText());
        }
    };
    private String zxwScreenConfigPath = "/data/local/.zxwScreenConfig/";

    public interface Callback {
        void onOkClicked();
    }

    static /* synthetic */ int access$110(LoadScreenCfgDialog loadScreenCfgDialog) {
        int i = loadScreenCfgDialog.mCount;
        loadScreenCfgDialog.mCount = i - 1;
        return i;
    }

    public LoadScreenCfgDialog(Context context) {
        this.mContext = context;
        this.mEvtApp = (EventApp) context.getApplicationContext();
    }

    public void showDialog() {
        Window window;
        if (this.isDialogShow) {
            return;
        }
        if (this.mTipsDialog == null) {
            MultipleUtils.setCustomDensity(null, this.mContext.getResources(), EventApp.getOrientation());
            AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
            builder.setTitle(R.string.lbl_import_configuration_tips);
            this.mTipsDialog = builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.Dialog.LoadScreenCfgDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    LoadScreenCfgDialog.this.hideDialog();
                }
            }).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.Dialog.LoadScreenCfgDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (LoadScreenCfgDialog.this.mCallBack != null) {
                        LoadScreenCfgDialog.this.mCallBack.onOkClicked();
                    }
                    LoadScreenCfgDialog.this.hideDialog();
                }
            }).create();
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            TextView textView = new TextView(this.mContext);
            this.mTextView = textView;
            textView.setTextSize(20.0f);
            this.mTextView.setLayoutParams(layoutParams);
            this.mTipsDialog.setView(this.mTextView);
            this.mTextView.setGravity(17);
            this.mTextView.setText(getStrText());
            this.mTipsDialog.setCancelable(false);
            this.mTipsDialog.setCanceledOnTouchOutside(false);
            this.mTipsDialog.setIcon(R.drawable.radar_tanhao);
            this.mTipsDialog.getWindow().setType(2038);
        }
        this.mTipsDialog.show();
        this.isDialogShow = true;
        this.mHandler.sendEmptyMessageDelayed(0, 1000L);
        if (EventApp.getOrientation() != 1 || (window = this.mTipsDialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = (int) (((double) EventApp.getScreenWidth()) * 0.95d);
        window.setAttributes(attributes);
    }

    public void hideDialog() {
        if (this.isDialogShow) {
            this.mHandler.removeMessages(0);
            this.mCount = 15;
            this.mTipsDialog.dismiss();
        }
    }

    public void setCallBack(Callback callback) {
        this.mCallBack = callback;
    }

    public void setPath(String str) {
        this.mPath = str;
    }

    public String getPath() {
        return this.mPath;
    }

    public String getStrText() {
        return this.mCount + "s\r\n" + this.mCurParam;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02df  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void getScreenConfig(String str) {
        String str2;
        byte b;
        if (str == null) {
            return;
        }
        try {
            String[] strArr = {"zxwScreenConfig_1920x1080.zip", "zxwScreenConfig_1080x1920.zip", "zxwScreenConfig_768x1024.zip", "zxwScreenConfig_1024x768.zip", "zxwScreenConfig_1200x1600.zip", "zxwScreenConfig_1280x800.zip", "zxwScreenConfig_1920x1200.zip", "zxwScreenConfig_1920x720.zip", "zxwScreenConfig_1280x480.zip", "zxwScreenConfig_update.zip"};
            String str3 = null;
            for (int i = 0; i < 10; i++) {
                String str4 = strArr[i];
                if (new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + str4).exists()) {
                    str3 = str + InternalZipConstants.ZIP_FILE_SEPARATOR + str4;
                }
            }
            Log.i(TAG, "getScreenConfig mFilePathName = " + str3);
            if (str3 == null) {
                return;
            }
            int iUncompressZip4j = new Zip4jUtils(this.mContext).uncompressZip4j(str3, this.zxwScreenConfigPath, "GT6168169");
            Log.i(TAG, "getScreenConfig iResult = " + iUncompressZip4j);
            if (iUncompressZip4j == 0) {
                Log.i(TAG, "getScreenConfig: Copy successfully");
                this.bSamefile = false;
                this.mCurParam = "";
                if (new File(this.zxwScreenConfigPath + "zxwScreenConfig.xml").exists()) {
                    Map<String, String> mapLoadXmlFile = loadXmlFile(this.zxwScreenConfigPath + "zxwScreenConfig.xml");
                    String str5 = mapLoadXmlFile.get("orientation");
                    Log.i(TAG, "getScreenConfig: orientation = " + str5);
                    String str6 = mapLoadXmlFile.get(SysProviderOpt.SYS_SCREEN_WIDTH_KEY);
                    String str7 = mapLoadXmlFile.get(SysProviderOpt.SYS_SCREEN_HEIGHT_KEY);
                    String str8 = mapLoadXmlFile.get(SysProviderOpt.SYS_SCREEN_CHIP_KEY);
                    String str9 = mapLoadXmlFile.get(SysProviderOpt.SYS_SCREEN_PANELTYPE_KEY);
                    Log.i(TAG, "getScreenConfig start: strWidth = " + str6 + ", strHeight = " + str7);
                    mapLoadXmlFile.get("Sys_Touch_Type");
                    mapLoadXmlFile.get("Sys_Touch_Width");
                    mapLoadXmlFile.get("Sys_Touch_Height");
                    mapLoadXmlFile.get("Sys_ScreenRotation");
                    String str10 = mapLoadXmlFile.get("Sys_Screen_ChipType_Name");
                    String str11 = mapLoadXmlFile.get("Sys_Screen_PanelType_Name");
                    if (str5 == null || str5.length() <= 0) {
                        str2 = "";
                    } else {
                        str2 = str5.equals("2") ? "1" : "0";
                        if (str5.equals("1")) {
                            this.mOrientation = this.mContext.getString(R.string.lbl_screen_portrait);
                        } else if (str5.equals("2")) {
                            this.mOrientation = this.mContext.getString(R.string.lbl_screen_landscape);
                        }
                    }
                    if (str9 == null || str9.length() <= 0) {
                        str9 = "";
                    } else if (str9.equals("1")) {
                        this.mPanelType = "SANXING";
                    } else if (str9.equals("2")) {
                        this.mPanelType = "1920x1080 dual lvds";
                    } else if (str9.equals("3")) {
                        this.mPanelType = "1200x1600dual lvds";
                    } else if (str9.equals("4")) {
                        this.mPanelType = "Boe LVDS";
                    } else if (str9.equals("5")) {
                        this.mPanelType = "IVO dual lvds";
                    } else if (str9.equals("6")) {
                        this.mPanelType = "chw signal lvds";
                    } else {
                        this.mPanelType = "No";
                    }
                    if (str11 != null && str11.length() > 0) {
                        this.mPanelType = str11;
                    }
                    if (str8 != null && str8.length() > 0) {
                        int iHashCode = str8.hashCode();
                        switch (iHashCode) {
                            case 49:
                                if (str8.equals("1")) {
                                    b = 0;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 50:
                                if (str8.equals("2")) {
                                    b = 1;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 51:
                                if (str8.equals("3")) {
                                    b = 2;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 52:
                                if (str8.equals("4")) {
                                    b = 3;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 53:
                                if (str8.equals("5")) {
                                    b = 5;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 54:
                                if (str8.equals("6")) {
                                    b = 6;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 55:
                                if (str8.equals("7")) {
                                    b = 7;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 56:
                                if (str8.equals("8")) {
                                    b = 4;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 57:
                                if (str8.equals("9")) {
                                    b = 8;
                                } else {
                                    b = -1;
                                }
                                break;
                            default:
                                switch (iHashCode) {
                                    case 1567:
                                        if (str8.equals("10")) {
                                            b = 9;
                                        } else {
                                            b = -1;
                                        }
                                        break;
                                    case 1568:
                                        if (str8.equals("11")) {
                                            b = 12;
                                        } else {
                                            b = -1;
                                        }
                                        break;
                                    case 1569:
                                        if (str8.equals("12")) {
                                            b = 13;
                                        } else {
                                            b = -1;
                                        }
                                        break;
                                    case EventUtils.CARTYPE_Langdong_HI_2015 /* 1570 */:
                                        if (str8.equals("13")) {
                                            b = 14;
                                        } else {
                                            b = -1;
                                        }
                                        break;
                                    case 1571:
                                        if (str8.equals("14")) {
                                            b = 15;
                                        } else {
                                            b = -1;
                                        }
                                        break;
                                    case 1572:
                                        if (str8.equals("15")) {
                                            b = 10;
                                        } else {
                                            b = -1;
                                        }
                                        break;
                                    case 1573:
                                        if (str8.equals("16")) {
                                            b = 11;
                                        } else {
                                            b = -1;
                                        }
                                        break;
                                    case 1574:
                                        if (str8.equals("17")) {
                                            b = 16;
                                        } else {
                                            b = -1;
                                        }
                                        break;
                                    case 1575:
                                        if (str8.equals("18")) {
                                            b = 17;
                                        } else {
                                            b = -1;
                                        }
                                        break;
                                    default:
                                        b = -1;
                                        break;
                                }
                                break;
                        }
                        switch (b) {
                            case 0:
                                this.mChip = "TC358775";
                                break;
                            case 1:
                                this.mChip = "ICN6202";
                                break;
                            case 2:
                                this.mChip = "JMY MIPI";
                                break;
                            case 3:
                            case 4:
                                this.mChip = "YT MIPI";
                                break;
                            case 5:
                                this.mChip = "YC MIPI";
                                break;
                            case 6:
                                this.mChip = "GM8775";
                                break;
                            case 7:
                                this.mChip = "GM8775_ZF";
                                break;
                            case 8:
                                this.mChip = "BOE DUAL LVDS";
                                break;
                            case 9:
                            case 10:
                            case 11:
                                this.mChip = "SATOZ MIPI";
                                break;
                            case 12:
                                this.mChip = "YT MIPI 8394";
                                break;
                            case 13:
                                this.mChip = "YT MIPI JD9366AB";
                                break;
                            case 14:
                                this.mChip = "YT MIPI 8201IC";
                                break;
                            case 15:
                                this.mChip = "CHWY MIPI";
                                break;
                            case 16:
                                this.mChip = "SATOZ ICFL7705N";
                                break;
                            case 17:
                                this.mChip = "LCNL9707AC";
                                break;
                            default:
                                this.mChip = "LT8911EXB";
                                break;
                        }
                    } else {
                        str8 = "";
                    }
                    if (str10 != null && str10.length() > 0) {
                        this.mChip = str10;
                    }
                    if (str6 != null && str6.length() > 0) {
                        this.mWidth = str6;
                    }
                    if (str7 != null && str7.length() > 0) {
                        this.mHeight = str7;
                    }
                    if (initScreenDesity(str2, str9, str8, this.mWidth, this.mHeight)) {
                        this.mCurParam = "U盘配置文件与机器的配置一致，无需再导入！\r\n" + this.mOrientation + "\r\n" + this.mContext.getString(R.string.lbl_chip_type) + ": " + this.mChip + "\r\n" + this.mContext.getString(R.string.lbl_screen_type) + ": " + this.mPanelType + "\r\n" + this.mContext.getString(R.string.lbl_resolution) + ": " + this.mWidth + "x" + this.mHeight;
                    }
                    this.mCurParam = this.mOrientation + "\r\n" + this.mContext.getString(R.string.lbl_chip_type) + ": " + this.mChip + "\r\n" + this.mContext.getString(R.string.lbl_screen_type) + ": " + this.mPanelType + "\r\n" + this.mContext.getString(R.string.lbl_resolution) + ": " + this.mWidth + "x" + this.mHeight;
                    return;
                }
                return;
            }
            Log.e(TAG, "getScreenConfig: Copy failed");
            this.mCurParam = "Read Param failed";
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean initScreenDesity(String str, String str2, String str3, String str4, String str5) {
        try {
            IniFile iniFile = new IniFile(CarFactoryUtils.LOGO_PATH);
            String str6 = iniFile.get("zxw_Config", "PanelType", "0");
            Log.d(TAG, "initScreenDesity PanelType " + str6);
            boolean zEquals = str6.equals(str2);
            String str7 = iniFile.get("zxw_Config", "ScreenChip", "0");
            Log.d(TAG, "initScreenDesity Chip " + str7);
            if (!str7.equals(str3)) {
                zEquals = false;
            }
            String str8 = iniFile.get("zxw_Config", "ScreenWidth", "-1");
            Log.d(TAG, "initScreenDesity Width " + str8);
            if (!str8.equals(str4)) {
                zEquals = false;
            }
            String str9 = iniFile.get("zxw_Config", "ScreenHeight", "-1");
            Log.d(TAG, "initScreenDesity Height " + str9);
            if (!str9.equals(str5)) {
                zEquals = false;
            }
            String str10 = iniFile.get("zxw_Config", "isLandScreen", "0");
            Log.d(TAG, "initScreenDesity isLandScreen " + str10);
            if (str10.equals(str)) {
                return zEquals;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    private Map<String, String> loadXmlFile(String str) {
        DocumentBuilder documentBuilderNewDocumentBuilder;
        HashMap map = new HashMap();
        FileInputStream fileInputStream = null;
        try {
            documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
            documentBuilderNewDocumentBuilder = null;
        }
        try {
            fileInputStream = new FileInputStream(str);
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        if (fileInputStream != null && documentBuilderNewDocumentBuilder != null) {
            try {
                NodeList elementsByTagName = documentBuilderNewDocumentBuilder.parse(fileInputStream).getElementsByTagName("customer");
                if (elementsByTagName.getLength() > 0) {
                    NodeList elementsByTagName2 = ((Element) elementsByTagName.item(0)).getElementsByTagName("item");
                    for (int i = 0; i < elementsByTagName2.getLength(); i++) {
                        Element element = (Element) elementsByTagName2.item(i);
                        map.put(element.getAttribute("name"), element.getAttribute("value"));
                    }
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            } catch (SAXException e4) {
                e4.printStackTrace();
            }
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
        return map;
    }
}
