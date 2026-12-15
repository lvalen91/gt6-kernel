package com.szchoiceway.eventcenter;

import android.content.Context;
import android.util.Xml;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class LoadConfig {
    private static String ACTIVITY_TAG = "activity";
    private static String AIR_TAG = "air";
    private static String APPLIST_TAG = "applist";
    private static String AUX_TAG = "aux";
    private static String BT_TAG = "bt";
    private static String CAMERA_360_TAG = "camera_360";
    private static String CAMERA_TAG = "cam";
    private static String CARBTMUSIC_TAG = "CarBTMusic";
    private static String CARBT_TAG = "CarBluetooth";
    private static String CARCD_TAG = "carCD";
    private static String CARINFORR_TAG = "carInfor";
    private static String CARRADIO_TAG = "CarRadio";
    private static String CARSOUND_TAG = "carsound";
    private static String CARTYPE_TAG = "carType";
    private static String CAR_ORIGINAL_SOUND_TAG = "carOriginalSound";
    private static String CAR_SERVICE_TAG = "carAirService";
    public static String CONFIG_FILE_PATH = "/mnt/privdata1/config.xml";
    public static String CONFIG_FILE_PATH2 = "/data/local/config.xml";
    private static String CONSOLE_ACTIVITY_TAG = "carConsoleActivity";
    private static String CONSOLE_TAG = "console";
    private static String CUSTOMERTYPE_MENU_TAG = "Customermenu";
    private static String DVD_TAG = "dvd";
    private static String DVR_TAG = "dvr";
    private static String EXPLORER_TAG = "explorer";
    private static String FILEMANAGER_TAG = "filemanager";
    private static String MENU_TAG = "menu";
    private static String MOVIE_TAG = "movie";
    private static String MUSIC_TAG = "music";
    private static String NAVIBAR_TAG = "navibar";
    public static final int NAVI_BAR_TYPE_BIDIRECTIONAL = 1;
    public static final int NAVI_BAR_TYPE_NO_AIR = 0;
    public static final int NAVI_BAR_TYPE_UNIDIRECTIONAL = 2;
    private static String NAVI_TAG = "navi";
    private static String PHONELINK_TAG = "phone";
    private static String PICTURE_TAG = "picture";
    private static String RADIO_TAG = "radio";
    private static String SETTING_TAG = "setting";
    private static final String TAG = "LoadConfig";
    private static String TPMS_TAG = "tpms";
    private static String TV_TAG = "tv";
    private Context mContext;
    private boolean isMenuAirAvailable = false;
    private boolean isMenuConsoleAvailable = false;
    private boolean isRadioAvailable = true;
    private int mNaviBarType = 0;
    private boolean isNaviAvailable = true;
    private boolean isMusicAvailable = true;
    private boolean isBluetoothAvailable = true;
    private boolean isMovieAvailable = true;
    private boolean isAuxAvailable = true;
    private boolean isExplorerAvailable = true;
    private boolean isPhoneAppAvailable = true;
    private boolean isSettingAvailable = true;
    private boolean isApplistAvailable = true;
    private boolean isDVRAvailable = true;
    private boolean isDVDAvailable = true;
    private boolean isCarCamAvailable = true;
    private boolean isFileManagerAvailable = true;
    private boolean isTVAvailable = false;
    private boolean isPicAvailable = false;
    private boolean is360CamAvailable = false;
    private boolean isTPMSAvailable = false;
    private int mCarSoundType = 0;
    private boolean isCarCDAvailable = false;
    private boolean isCarRadioAvailable = false;
    private boolean isBTAvailable = false;
    private boolean isBTMusicAvailable = false;
    private String mCanService = "com.szchoiceway.canbus.RiChan.RichanCanService";
    private String mConsoleActivity = CanUtils.CAMRY_AIR_CLASS_NAME;
    private String mConsolePackage = "com.szchoiceway.canbus";

    public LoadConfig(Context context) {
        this.mContext = context;
    }

    public boolean isMenuAirAvailable() {
        return this.isMenuAirAvailable;
    }

    public boolean isCarCDAvailable() {
        return this.isCarCDAvailable;
    }

    public boolean isMenuConsoleAvailable() {
        return this.isMenuConsoleAvailable;
    }

    public boolean isRadioAvailable() {
        return this.isRadioAvailable;
    }

    public int getNaviBarType() {
        return this.mNaviBarType;
    }

    public boolean isNaviAvailable() {
        return this.isNaviAvailable;
    }

    public boolean isMusicAvailable() {
        return this.isMusicAvailable;
    }

    public boolean isBluetoothAvailable() {
        return this.isBluetoothAvailable;
    }

    public boolean isMovieAvailable() {
        return this.isMovieAvailable;
    }

    public boolean isAuxAvailable() {
        return this.isAuxAvailable;
    }

    public boolean isExplorerAvailable() {
        return this.isExplorerAvailable;
    }

    public boolean isPhoneAppAvailable() {
        return this.isPhoneAppAvailable;
    }

    public boolean isSettingAvailable() {
        return this.isSettingAvailable;
    }

    public boolean isApplistAvailable() {
        return this.isApplistAvailable;
    }

    public boolean isDVRAvailable() {
        return this.isDVRAvailable;
    }

    public boolean isDVDAvailable() {
        return this.isDVDAvailable;
    }

    public boolean isCarCamAvailable() {
        return this.isCarCamAvailable;
    }

    public boolean isFileManagerAvailable() {
        return this.isFileManagerAvailable;
    }

    public boolean isTVAvailable() {
        return this.isTVAvailable;
    }

    public boolean isPicAvailable() {
        return this.isPicAvailable;
    }

    public boolean is360CamAvailable() {
        return this.is360CamAvailable;
    }

    public boolean isTPMSAvailable() {
        return this.isTPMSAvailable;
    }

    public int getCarSoundType() {
        return this.mCarSoundType;
    }

    public boolean isCarRadioAvailable() {
        return this.isCarRadioAvailable;
    }

    public boolean isBTAvailable() {
        return this.isBTAvailable;
    }

    public boolean isBTMusicAvailable() {
        return this.isBTMusicAvailable;
    }

    public String getCanService() {
        return this.mCanService;
    }

    public String getConsoleActivity() {
        return this.mConsoleActivity;
    }

    public String getConsolePackage() {
        return this.mConsolePackage;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0073 A[Catch: IOException -> 0x0077, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0077, blocks: (B:31:0x0067, B:38:0x0073), top: B:50:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public void loadConfig(int carType, int airId, int CustomerType, int inforId) throws Throwable {
        XmlPullParser xMLPullPaeser;
        File file = new File(CONFIG_FILE_PATH);
        if (!file.exists()) {
            file = new File(CONFIG_FILE_PATH2);
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    if (file.exists()) {
                        FileInputStream fileInputStream2 = new FileInputStream(file);
                        try {
                            xMLPullPaeser = Xml.newPullParser();
                            xMLPullPaeser.setInput(fileInputStream2, "utf-8");
                            fileInputStream = fileInputStream2;
                        } catch (Exception e) {
                            e = e;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            if (fileInputStream == null) {
                                return;
                            } else {
                                fileInputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } else {
                        xMLPullPaeser = getXMLPullPaeser(CustomerType);
                    }
                    for (int eventType = xMLPullPaeser.getEventType(); eventType != 1; eventType = xMLPullPaeser.next()) {
                        if (2 == eventType) {
                            if (CARTYPE_TAG.equals(xMLPullPaeser.getName()) && xMLPullPaeser.getAttributeCount() > 0 && Integer.parseInt(xMLPullPaeser.getAttributeValue(0)) == carType) {
                                parseCarInfo(xMLPullPaeser, airId, CustomerType, inforId);
                                break;
                            }
                            e.printStackTrace();
                            if (fileInputStream == null) {
                                fileInputStream.close();
                            }
                            return;
                        }
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    void parseCarInfo(XmlPullParser xmlPullParser, int airId, int CustomerType, int carInforId) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (MENU_TAG.equals(name)) {
                    parseMenuTag(xmlPullParser, airId, carInforId);
                } else if (NAVIBAR_TAG.equals(name)) {
                    parseNavibarTag(xmlPullParser, airId, carInforId);
                } else if (CAR_SERVICE_TAG.equals(name)) {
                    parseCarServiceTag(xmlPullParser, airId);
                } else if (CONSOLE_ACTIVITY_TAG.equals(name)) {
                    parseConsoleActivityTag(xmlPullParser, airId);
                } else if (CAR_ORIGINAL_SOUND_TAG.equals(name)) {
                    parseOriginalCarSoundTag(xmlPullParser, airId, carInforId);
                } else if (CUSTOMERTYPE_MENU_TAG.equals(name)) {
                    parseCustomerTypeTag(xmlPullParser, CustomerType);
                }
            } else if (eventType == 3 && xmlPullParser.getName().equals(CARTYPE_TAG)) {
                return;
            }
            eventType = xmlPullParser.next();
        }
    }

    private void parseMenuTag(XmlPullParser xmlPullParser, int airId, int carInforId) throws XmlPullParserException, IOException {
        String strNextText;
        String strNextText2;
        String strNextText3;
        String strNextText4;
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (AIR_TAG.equals(name)) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId && (strNextText4 = xmlPullParser.nextText()) != null && !strNextText4.equals("")) {
                            this.isMenuAirAvailable = Integer.parseInt(strNextText4) == 1;
                        }
                    } else {
                        String strNextText5 = xmlPullParser.nextText();
                        if (strNextText5 != null && !strNextText5.equals("")) {
                            this.isMenuAirAvailable = Integer.parseInt(strNextText5) == 1;
                        }
                    }
                } else if (RADIO_TAG.equals(name)) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId) {
                            xmlPullParser.next();
                            if (RADIO_TAG.equals(xmlPullParser.getName())) {
                                if (xmlPullParser.getAttributeCount() > 0) {
                                    if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == carInforId && (strNextText3 = xmlPullParser.nextText()) != null && !strNextText3.equals("")) {
                                        this.isRadioAvailable = Integer.parseInt(strNextText3) == 1;
                                    }
                                } else {
                                    String strNextText6 = xmlPullParser.nextText();
                                    if (strNextText6 != null && !strNextText6.equals("")) {
                                        this.isRadioAvailable = Integer.parseInt(strNextText6) == 1;
                                    }
                                }
                            } else {
                                String text = xmlPullParser.getText();
                                if (text != null && !text.equals("")) {
                                    this.isRadioAvailable = Integer.parseInt(text) == 1;
                                }
                            }
                        } else {
                            xmlPullParser.next();
                            xmlPullParser.getName();
                        }
                    } else {
                        String strNextText7 = xmlPullParser.nextText();
                        if (strNextText7 != null && !strNextText7.equals("")) {
                            this.isRadioAvailable = Integer.parseInt(strNextText7) == 1;
                        }
                    }
                } else if (CONSOLE_TAG.equals(name)) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId) {
                            xmlPullParser.next();
                            if (CONSOLE_TAG.equals(xmlPullParser.getName())) {
                                if (xmlPullParser.getAttributeCount() > 0) {
                                    if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == carInforId && (strNextText2 = xmlPullParser.nextText()) != null && !strNextText2.equals("")) {
                                        this.isMenuConsoleAvailable = Integer.parseInt(strNextText2) == 1;
                                    }
                                } else {
                                    String strNextText8 = xmlPullParser.nextText();
                                    if (strNextText8 != null && !strNextText8.equals("")) {
                                        this.isMenuConsoleAvailable = Integer.parseInt(strNextText8) == 1;
                                    }
                                }
                            } else {
                                String text2 = xmlPullParser.getText();
                                if (text2 != null && !text2.equals("")) {
                                    this.isMenuConsoleAvailable = Integer.parseInt(text2) == 1;
                                }
                            }
                        } else {
                            xmlPullParser.next();
                            xmlPullParser.getName();
                        }
                    } else {
                        String strNextText9 = xmlPullParser.nextText();
                        if (strNextText9 != null && !strNextText9.equals("")) {
                            this.isMenuConsoleAvailable = Integer.parseInt(strNextText9) == 1;
                        }
                    }
                } else if (NAVI_TAG.equals(name)) {
                    String strNextText10 = xmlPullParser.nextText();
                    if (strNextText10 == null || strNextText10.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isNaviAvailable = false;
                    } else {
                        this.isNaviAvailable = true;
                    }
                } else if (MUSIC_TAG.equals(name)) {
                    String strNextText11 = xmlPullParser.nextText();
                    if (strNextText11 == null || strNextText11.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isMusicAvailable = false;
                    } else {
                        this.isMusicAvailable = true;
                    }
                } else if (BT_TAG.equals(name)) {
                    String strNextText12 = xmlPullParser.nextText();
                    if (strNextText12 == null || strNextText12.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isBluetoothAvailable = false;
                    } else {
                        this.isBluetoothAvailable = true;
                    }
                } else if (MOVIE_TAG.equals(name)) {
                    String strNextText13 = xmlPullParser.nextText();
                    if (strNextText13 == null || strNextText13.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isMovieAvailable = false;
                    } else {
                        this.isMovieAvailable = true;
                    }
                } else if (AUX_TAG.equals(name)) {
                    String strNextText14 = xmlPullParser.nextText();
                    if (strNextText14 == null || strNextText14.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isAuxAvailable = false;
                    } else {
                        this.isAuxAvailable = true;
                    }
                } else if (EXPLORER_TAG.equals(name)) {
                    String strNextText15 = xmlPullParser.nextText();
                    if (strNextText15 == null || strNextText15.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isExplorerAvailable = false;
                    } else {
                        this.isExplorerAvailable = true;
                    }
                } else if (PHONELINK_TAG.equals(name)) {
                    String strNextText16 = xmlPullParser.nextText();
                    if (strNextText16 == null || strNextText16.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isPhoneAppAvailable = false;
                    } else {
                        this.isPhoneAppAvailable = true;
                    }
                } else if (SETTING_TAG.equals(name)) {
                    String strNextText17 = xmlPullParser.nextText();
                    if (strNextText17 == null || strNextText17.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isSettingAvailable = false;
                    } else {
                        this.isSettingAvailable = true;
                    }
                } else if (APPLIST_TAG.equals(name)) {
                    String strNextText18 = xmlPullParser.nextText();
                    if (strNextText18 == null || strNextText18.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isApplistAvailable = false;
                    } else {
                        this.isApplistAvailable = true;
                    }
                } else if (DVR_TAG.equals(name)) {
                    String strNextText19 = xmlPullParser.nextText();
                    if (strNextText19 == null || strNextText19.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isDVRAvailable = false;
                    } else {
                        this.isDVRAvailable = true;
                    }
                } else if (DVD_TAG.equals(name)) {
                    String strNextText20 = xmlPullParser.nextText();
                    if (strNextText20 == null || strNextText20.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isDVDAvailable = false;
                    } else {
                        this.isDVDAvailable = true;
                    }
                } else if (CAMERA_TAG.equals(name)) {
                    String strNextText21 = xmlPullParser.nextText();
                    if (strNextText21 == null || strNextText21.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isCarCamAvailable = false;
                    } else {
                        this.isCarCamAvailable = true;
                    }
                } else if (FILEMANAGER_TAG.equals(name)) {
                    String strNextText22 = xmlPullParser.nextText();
                    if (strNextText22 == null || strNextText22.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isFileManagerAvailable = false;
                    } else {
                        this.isFileManagerAvailable = true;
                    }
                } else if (TV_TAG.equals(name)) {
                    String strNextText23 = xmlPullParser.nextText();
                    if (strNextText23 == null || strNextText23.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isTVAvailable = false;
                    } else {
                        this.isTVAvailable = true;
                    }
                } else if (PICTURE_TAG.equals(name)) {
                    String strNextText24 = xmlPullParser.nextText();
                    if (strNextText24 == null || strNextText24.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isPicAvailable = false;
                    } else {
                        this.isPicAvailable = true;
                    }
                } else if (TPMS_TAG.equals(name)) {
                    String strNextText25 = xmlPullParser.nextText();
                    if (strNextText25 == null || strNextText25.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isTPMSAvailable = false;
                    } else {
                        this.isTPMSAvailable = true;
                    }
                } else if (CAMERA_360_TAG.equals(name)) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId) {
                            xmlPullParser.next();
                            if (CAMERA_360_TAG.equals(xmlPullParser.getName())) {
                                if (xmlPullParser.getAttributeCount() > 0) {
                                    if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == carInforId && (strNextText = xmlPullParser.nextText()) != null && !strNextText.equals("")) {
                                        this.is360CamAvailable = Integer.parseInt(strNextText) == 1;
                                    }
                                } else {
                                    String strNextText26 = xmlPullParser.nextText();
                                    if (strNextText26 != null && !strNextText26.equals("")) {
                                        this.is360CamAvailable = Integer.parseInt(strNextText26) == 1;
                                    }
                                }
                            } else {
                                String text3 = xmlPullParser.getText();
                                if (text3 != null && !text3.equals("")) {
                                    this.is360CamAvailable = Integer.parseInt(text3) == 1;
                                }
                            }
                        } else {
                            xmlPullParser.next();
                            xmlPullParser.getName();
                        }
                    } else {
                        String strNextText27 = xmlPullParser.nextText();
                        if (strNextText27 != null && !strNextText27.equals("")) {
                            this.is360CamAvailable = Integer.parseInt(strNextText27) == 1;
                        } else {
                            this.is360CamAvailable = false;
                        }
                    }
                }
            } else if (eventType == 3 && xmlPullParser.getName().equals(MENU_TAG)) {
                return;
            }
            eventType = xmlPullParser.next();
        }
    }

    private void parseNavibarTag(XmlPullParser xmlPullParser, int airId, int carInforId) throws XmlPullParserException, IOException {
        String strNextText;
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                if (AIR_TAG.equals(xmlPullParser.getName())) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId) {
                            xmlPullParser.next();
                            if (AIR_TAG.equals(xmlPullParser.getName())) {
                                if (xmlPullParser.getAttributeCount() > 0) {
                                    if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == carInforId && (strNextText = xmlPullParser.nextText()) != null && !strNextText.equals("")) {
                                        this.mNaviBarType = Integer.parseInt(strNextText);
                                    }
                                } else {
                                    String strNextText2 = xmlPullParser.nextText();
                                    if (strNextText2 != null && !strNextText2.equals("")) {
                                        this.mNaviBarType = Integer.parseInt(strNextText2);
                                    }
                                }
                            } else {
                                String text = xmlPullParser.getText();
                                if (text != null && !text.equals("")) {
                                    this.mNaviBarType = Integer.parseInt(text);
                                }
                            }
                        } else {
                            xmlPullParser.next();
                            xmlPullParser.getName();
                        }
                    } else {
                        String strNextText3 = xmlPullParser.nextText();
                        if (strNextText3 != null && !strNextText3.equals("")) {
                            this.mNaviBarType = Integer.parseInt(strNextText3);
                        }
                    }
                }
            } else if (eventType == 3 && xmlPullParser.getName().equals(NAVIBAR_TAG)) {
                return;
            }
            eventType = xmlPullParser.next();
        }
    }

    private void parseCarServiceTag(XmlPullParser xmlPullParser, int airId) throws XmlPullParserException, IOException {
        String strNextText;
        String strNextText2;
        int eventType = xmlPullParser.getEventType();
        boolean z = false;
        while (true) {
            if (eventType == 2) {
                if (AIR_TAG.equals(xmlPullParser.getName())) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId && (strNextText2 = xmlPullParser.nextText()) != null && !strNextText2.equals("") && !strNextText2.equals("")) {
                            this.mCanService = strNextText2;
                            z = true;
                        }
                    } else if (!z && (strNextText = xmlPullParser.nextText()) != null && !strNextText.equals("")) {
                        this.mCanService = strNextText;
                    }
                }
            } else if (eventType == 3 && xmlPullParser.getName().equals(CAR_SERVICE_TAG)) {
                return;
            }
            eventType = xmlPullParser.next();
        }
    }

    private void parseConsoleActivityTag(XmlPullParser xmlPullParser, int airId) throws XmlPullParserException, IOException {
        String strNextText;
        String strNextText2;
        int eventType = xmlPullParser.getEventType();
        if (xmlPullParser.getAttributeCount() > 0) {
            this.mConsolePackage = xmlPullParser.getAttributeValue(0);
        }
        boolean z = false;
        while (true) {
            if (eventType == 2) {
                if (ACTIVITY_TAG.equals(xmlPullParser.getName())) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId && (strNextText2 = xmlPullParser.nextText()) != null && !strNextText2.equals("")) {
                            this.mConsoleActivity = strNextText2;
                            z = true;
                        }
                    } else if (!z && (strNextText = xmlPullParser.nextText()) != null && !strNextText.equals("")) {
                        this.mConsoleActivity = strNextText;
                    }
                }
            } else if (eventType == 3 && xmlPullParser.getName().equals(CONSOLE_ACTIVITY_TAG)) {
                return;
            }
            eventType = xmlPullParser.next();
        }
    }

    private void parseOriginalCarSoundTag(XmlPullParser xmlPullParser, int airId, int carInforId) throws XmlPullParserException, IOException {
        String strNextText;
        String strNextText2;
        String strNextText3;
        String strNextText4;
        String strNextText5;
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (CARSOUND_TAG.equals(name)) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId) {
                            xmlPullParser.next();
                            if (CARSOUND_TAG.equals(xmlPullParser.getName())) {
                                if (xmlPullParser.getAttributeCount() > 0) {
                                    if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == carInforId && (strNextText5 = xmlPullParser.nextText()) != null && !strNextText5.equals("")) {
                                        this.mCarSoundType = Integer.parseInt(strNextText5);
                                    }
                                } else {
                                    String strNextText6 = xmlPullParser.nextText();
                                    if (strNextText6 != null && !strNextText6.equals("")) {
                                        this.mCarSoundType = Integer.parseInt(strNextText6);
                                    }
                                }
                            } else {
                                String text = xmlPullParser.getText();
                                if (text != null && !text.equals("")) {
                                    this.mCarSoundType = Integer.parseInt(text);
                                }
                            }
                        } else {
                            xmlPullParser.next();
                            xmlPullParser.getName();
                        }
                    } else {
                        String strNextText7 = xmlPullParser.nextText();
                        if (strNextText7 != null && !strNextText7.equals("")) {
                            this.mCarSoundType = Integer.parseInt(strNextText7);
                        } else {
                            this.mCarSoundType = 0;
                        }
                    }
                } else if (CARRADIO_TAG.equals(name)) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId) {
                            xmlPullParser.next();
                            if (CARRADIO_TAG.equals(xmlPullParser.getName())) {
                                if (xmlPullParser.getAttributeCount() > 0) {
                                    if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == carInforId && (strNextText4 = xmlPullParser.nextText()) != null && !strNextText4.equals("")) {
                                        this.isCarRadioAvailable = Integer.parseInt(strNextText4) == 1;
                                    }
                                } else {
                                    String strNextText8 = xmlPullParser.nextText();
                                    if (strNextText8 != null && !strNextText8.equals("")) {
                                        this.isCarRadioAvailable = Integer.parseInt(strNextText8) == 1;
                                    }
                                }
                            } else {
                                String text2 = xmlPullParser.getText();
                                if (text2 != null && !text2.equals("")) {
                                    this.isCarRadioAvailable = Integer.parseInt(text2) == 1;
                                }
                            }
                        } else {
                            xmlPullParser.next();
                            xmlPullParser.getName();
                        }
                    } else {
                        String strNextText9 = xmlPullParser.nextText();
                        if (strNextText9 != null && !strNextText9.equals("")) {
                            this.isCarRadioAvailable = Integer.parseInt(strNextText9) == 1;
                        }
                    }
                } else if (CARBT_TAG.equals(name)) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId) {
                            xmlPullParser.next();
                            if (CARBT_TAG.equals(xmlPullParser.getName())) {
                                if (xmlPullParser.getAttributeCount() > 0) {
                                    if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == carInforId && (strNextText3 = xmlPullParser.nextText()) != null && !strNextText3.equals("")) {
                                        this.isBTAvailable = Integer.parseInt(strNextText3) == 1;
                                    }
                                } else {
                                    String strNextText10 = xmlPullParser.nextText();
                                    if (strNextText10 != null && !strNextText10.equals("")) {
                                        this.isBTAvailable = Integer.parseInt(strNextText10) == 1;
                                    }
                                }
                            } else {
                                String text3 = xmlPullParser.getText();
                                if (text3 != null && !text3.equals("")) {
                                    this.isBTAvailable = Integer.parseInt(text3) == 1;
                                }
                            }
                        } else {
                            xmlPullParser.next();
                            xmlPullParser.getName();
                        }
                    } else {
                        String strNextText11 = xmlPullParser.nextText();
                        if (strNextText11 != null && !strNextText11.equals("")) {
                            this.isBTAvailable = Integer.parseInt(strNextText11) == 1;
                        }
                    }
                } else if (CARBTMUSIC_TAG.equals(name)) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId) {
                            xmlPullParser.next();
                            if (CARBTMUSIC_TAG.equals(xmlPullParser.getName())) {
                                if (xmlPullParser.getAttributeCount() > 0) {
                                    if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == carInforId && (strNextText2 = xmlPullParser.nextText()) != null && !strNextText2.equals("")) {
                                        this.isBTMusicAvailable = Integer.parseInt(strNextText2) == 1;
                                    }
                                } else {
                                    String strNextText12 = xmlPullParser.nextText();
                                    if (strNextText12 != null && !strNextText12.equals("")) {
                                        this.isBTMusicAvailable = Integer.parseInt(strNextText12) == 1;
                                    }
                                }
                            } else {
                                String text4 = xmlPullParser.getText();
                                if (text4 != null && !text4.equals("")) {
                                    this.isBTMusicAvailable = Integer.parseInt(text4) == 1;
                                }
                            }
                        }
                    } else {
                        String strNextText13 = xmlPullParser.nextText();
                        if (strNextText13 != null && !strNextText13.equals("")) {
                            this.isBTMusicAvailable = Integer.parseInt(strNextText13) == 1;
                        }
                    }
                } else if (CARCD_TAG.equals(name)) {
                    if (xmlPullParser.getAttributeCount() > 0) {
                        if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == airId && (strNextText = xmlPullParser.nextText()) != null && !strNextText.equals("")) {
                            this.isCarCDAvailable = AtmosphereMainActivity.FRAGMENT_HOME_PAGE.equals(strNextText);
                        }
                    } else {
                        String strNextText14 = xmlPullParser.nextText();
                        if (strNextText14 != null && !strNextText14.equals("")) {
                            this.isCarCDAvailable = AtmosphereMainActivity.FRAGMENT_HOME_PAGE.equals(strNextText14);
                        }
                    }
                }
            } else if (eventType == 3 && xmlPullParser.getName().equals(CAR_ORIGINAL_SOUND_TAG)) {
                return;
            }
            eventType = xmlPullParser.next();
        }
    }

    private void parseCustomerTypeTag(XmlPullParser xmlPullParser, int CustomerType) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                if (CONSOLE_TAG.equals(xmlPullParser.getName()) && xmlPullParser.getAttributeCount() > 0 && Integer.parseInt(xmlPullParser.getAttributeValue(0)) == CustomerType) {
                    String strNextText = xmlPullParser.nextText();
                    if (strNextText == null || strNextText.equals(AtmosphereMainActivity.FRAGMENT_COLOR_PAGE)) {
                        this.isMenuConsoleAvailable = false;
                    } else {
                        this.isMenuConsoleAvailable = true;
                    }
                }
            } else if (eventType == 3 && xmlPullParser.getName().equals(CUSTOMERTYPE_MENU_TAG)) {
                return;
            }
            eventType = xmlPullParser.next();
        }
    }

    private XmlPullParser getXMLPullPaeser(int customer) {
        if (customer == 1) {
            return this.mContext.getResources().getXml(R.xml.config_ocar);
        }
        return this.mContext.getResources().getXml(R.xml.config);
    }
}
