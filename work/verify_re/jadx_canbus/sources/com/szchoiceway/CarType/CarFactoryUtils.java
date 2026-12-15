package com.szchoiceway.CarType;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.Log;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public class CarFactoryUtils {
    private static final String AIR_PROTOCOL_TYPE_CONFIG = "/product/app/AirProtocol.xml";
    private static final String CAR_TYPE_CONFIG_DIR = "/product/app/carType.xml";
    public static final String CUSTOMIZED_AIR_PROTOCOL_TYPE_CONFIG = "/data/local/AirProtocol.xml";
    public static final String CUSTOMIZED_CAR_TYPE_CONFIG_DIR = "/data/local/carType.xml";
    private static final String LOGO_PATH = "/dev/block/by-name/privdata2";
    private static final String LOGO_PATH_DIR = "/system/app/";
    private static final String NODE_NAME_CAR = "car";
    private static final String NODE_NAME_CUSTOMER = "Customer";
    private static final String NODE_NAME_LOGOPATH = "LogoPath";
    private static final String TAG = "CarFactoryUtils";
    private String mContentDir;
    private Context mContext;
    String[] mCarTypeNameList = null;
    int[] mCarTypeIDNum = null;
    private CarGroupInfo[] mCarGroupInfo = null;
    private AirProtocolGroupInfo[] mAirProGroupInfo = null;
    private CarYearInfo[] mCarYearInfo = null;

    public int[] getCarTypeIDNum() {
        return this.mCarTypeIDNum;
    }

    public String[] getCarTypeNameList() {
        return this.mCarTypeNameList;
    }

    public CarGroupInfo[] getCarGroupInfo() {
        return this.mCarGroupInfo;
    }

    public AirProtocolGroupInfo[] getAirProGroupInfo() {
        return this.mAirProGroupInfo;
    }

    public CarYearInfo[] getCarYearInfo() {
        return this.mCarYearInfo;
    }

    public CarFactoryUtils(Context context) {
        this.mContentDir = null;
        this.mContext = context;
        this.mContentDir = context.getDir("logo", 0) + "/";
    }

    public class LogoInfo {
        private String[] mCarInfo;
        private String mKeyName;
        private String[] mLogoPath;

        public LogoInfo() {
        }

        public String[] getLogoPath() {
            return this.mLogoPath;
        }

        public String[] getCarInfo() {
            return this.mCarInfo;
        }

        public String getKeyName() {
            return this.mKeyName;
        }
    }

    public LogoInfo getCarLogoInfo(int carType, int customer) {
        XmlPullParser localXmlFile = getLocalXmlFile();
        if (customer == 4 || customer == 61) {
            if (localXmlFile == null) {
                localXmlFile = this.mContext.getResources().getXml(R.xml.carlogo_kw);
            }
        } else if (localXmlFile == null) {
            localXmlFile = this.mContext.getResources().getXml(R.xml.carlogo);
        }
        XmlPullParser xmlPullParser = localXmlFile;
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList<String> arrayList2 = new ArrayList<>();
        LogoInfo logoInfo = new LogoInfo();
        try {
            for (int eventType = xmlPullParser.getEventType(); eventType != 1; eventType = xmlPullParser.next()) {
                if (eventType == 2 && xmlPullParser.getName().equals(NODE_NAME_CAR) && xmlPullParser.getAttributeValue(0).equals("" + carType)) {
                    logoInfo.mKeyName = xmlPullParser.getAttributeValue(null, "keyname");
                    if (NODE_NAME_CAR.equals(xmlPullParser.getName()) && xmlPullParser.getAttributeCount() > 0 && Integer.parseInt(xmlPullParser.getAttributeValue(0)) == carType) {
                        parseCarInfo(xmlPullParser, carType, customer, arrayList, arrayList2);
                        break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
        String[] strArr = new String[arrayList2.size()];
        String[] strArr2 = new String[arrayList.size()];
        this.mCarYearInfo = new CarYearInfo[arrayList2.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            strArr2[i] = arrayList.get(i);
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            strArr[i2] = arrayList2.get(i2);
            this.mCarYearInfo[i2] = new CarYearInfo();
            this.mCarYearInfo[i2].mCarInfo = arrayList2.get(i2);
        }
        logoInfo.mLogoPath = strArr2;
        logoInfo.mCarInfo = strArr;
        return logoInfo;
    }

    private XmlPullParser getLocalXmlFile() {
        File file = new File("product/app/carlogo.xml");
        try {
            if (file.exists()) {
                XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                xmlPullParserFactoryNewInstance.setNamespaceAware(true);
                XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                try {
                    xmlPullParserNewPullParser.setInput(new FileInputStream(file), null);
                    return xmlPullParserNewPullParser;
                } catch (XmlPullParserException e) {
                    Log.w(TAG, "Error while reading XML file from ", e);
                }
            }
            return null;
        } catch (FileNotFoundException | XmlPullParserException e2) {
            Log.w(TAG, "Error while new XML file from ", e2);
            return null;
        }
    }

    public class CarGroupInfo {
        private int[] carGroupId;
        public boolean[] isCarSelected;
        private int mBrandId = 0;
        public boolean isBrandIdSelected = false;

        public CarGroupInfo() {
        }

        public int getBrandId() {
            return this.mBrandId;
        }

        public int[] getCarGroupId() {
            return this.carGroupId;
        }
    }

    public class CarYearInfo {
        private String mCarInfo;
        private String mKeyName;

        public CarYearInfo() {
        }

        public String getCarInfo() {
            return this.mCarInfo;
        }

        public String getKeyName() {
            return this.mKeyName;
        }
    }

    public class AirProtocolGroupInfo {
        private int mAirProtocolID = 0;
        public boolean isAirIDSelected = false;

        public AirProtocolGroupInfo() {
        }

        public int getAirProtocolId() {
            return this.mAirProtocolID;
        }
    }

    public void loadCarType() {
        DocumentBuilder documentBuilderNewDocumentBuilder;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
            documentBuilderNewDocumentBuilder = null;
        }
        File file = new File(CUSTOMIZED_CAR_TYPE_CONFIG_DIR);
        try {
            if (file.exists() && file.length() > 0) {
                fileInputStream = new FileInputStream(CUSTOMIZED_CAR_TYPE_CONFIG_DIR);
            } else {
                fileInputStream = new FileInputStream(CAR_TYPE_CONFIG_DIR);
            }
            fileInputStream2 = fileInputStream;
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        if (fileInputStream2 != null && documentBuilderNewDocumentBuilder != null) {
            try {
                Document document = documentBuilderNewDocumentBuilder.parse(fileInputStream2);
                NodeList elementsByTagName = document.getElementsByTagName("item");
                int[] iArr = new int[elementsByTagName.getLength()];
                this.mCarTypeIDNum = iArr;
                this.mCarTypeNameList = new String[iArr.length];
                int length = elementsByTagName.getLength();
                int length2 = this.mContext.getResources().getStringArray(R.array.carType).length;
                if (elementsByTagName.getLength() > 0) {
                    for (int i = 0; i < length && i < length2; i++) {
                        this.mCarTypeIDNum[i] = Integer.valueOf(((Element) elementsByTagName.item(i)).getAttribute("id")).intValue();
                        this.mCarTypeNameList[i] = this.mContext.getResources().getStringArray(R.array.carType)[this.mCarTypeIDNum[i]];
                    }
                }
                NodeList elementsByTagName2 = document.getElementsByTagName("brand");
                Log.i(TAG, "loadCarType: " + elementsByTagName2.getLength());
                this.mCarGroupInfo = new CarGroupInfo[elementsByTagName2.getLength()];
                int i2 = 0;
                while (true) {
                    CarGroupInfo[] carGroupInfoArr = this.mCarGroupInfo;
                    if (i2 >= carGroupInfoArr.length) {
                        break;
                    }
                    carGroupInfoArr[i2] = new CarGroupInfo();
                    Element element = (Element) elementsByTagName2.item(i2);
                    this.mCarGroupInfo[i2].mBrandId = Integer.valueOf(element.getAttribute("id")).intValue();
                    NodeList elementsByTagName3 = element.getElementsByTagName("item");
                    this.mCarGroupInfo[i2].carGroupId = new int[elementsByTagName3.getLength()];
                    this.mCarGroupInfo[i2].isCarSelected = new boolean[elementsByTagName3.getLength()];
                    for (int i3 = 0; i3 < this.mCarGroupInfo[i2].carGroupId.length; i3++) {
                        this.mCarGroupInfo[i2].carGroupId[i3] = Integer.valueOf(((Element) elementsByTagName3.item(i3)).getAttribute("id")).intValue();
                        this.mCarGroupInfo[i2].isCarSelected[i3] = false;
                    }
                    i2++;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (fileInputStream2 != null) {
            try {
                fileInputStream2.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }
    }

    public void loadAirProtocolType() {
        DocumentBuilder documentBuilderNewDocumentBuilder;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            documentBuilderNewDocumentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
            documentBuilderNewDocumentBuilder = null;
        }
        File file = new File(CUSTOMIZED_AIR_PROTOCOL_TYPE_CONFIG);
        try {
            if (file.exists() && file.length() > 0) {
                fileInputStream = new FileInputStream(CUSTOMIZED_AIR_PROTOCOL_TYPE_CONFIG);
            } else {
                fileInputStream = new FileInputStream(AIR_PROTOCOL_TYPE_CONFIG);
            }
            fileInputStream2 = fileInputStream;
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        if (fileInputStream2 != null && documentBuilderNewDocumentBuilder != null) {
            try {
                NodeList elementsByTagName = documentBuilderNewDocumentBuilder.parse(fileInputStream2).getElementsByTagName("item");
                Log.i(TAG, "loadAirProtocolType: " + elementsByTagName.getLength());
                this.mAirProGroupInfo = new AirProtocolGroupInfo[elementsByTagName.getLength()];
                int i = 0;
                while (true) {
                    AirProtocolGroupInfo[] airProtocolGroupInfoArr = this.mAirProGroupInfo;
                    if (i >= airProtocolGroupInfoArr.length) {
                        break;
                    }
                    airProtocolGroupInfoArr[i] = new AirProtocolGroupInfo();
                    this.mAirProGroupInfo[i].mAirProtocolID = Integer.valueOf(((Element) elementsByTagName.item(i)).getAttribute("id")).intValue();
                    i++;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        if (fileInputStream2 != null) {
            try {
                fileInputStream2.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }
    }

    public String getLogoSourceDir() {
        for (String str : this.mContext.getResources().getStringArray(R.array.logopath)) {
            File file = new File(str);
            if (file.exists()) {
                return file.getPath();
            }
        }
        return null;
    }

    public Bitmap getCarBootLogoBitmap(String filename) {
        Bitmap bitmapDecodeStream = null;
        try {
            String str = this.mContentDir + filename;
            if (new File(str).exists()) {
                filename = str;
            }
            FileInputStream fileInputStream = new FileInputStream(filename);
            bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
            fileInputStream.close();
            return bitmapDecodeStream;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return bitmapDecodeStream;
        } catch (IOException e2) {
            e2.printStackTrace();
            return bitmapDecodeStream;
        }
    }

    public Bitmap getCarMainPageLogoBitmap(String filename) {
        return getCarBootLogoBitmap("/product/Logo/main/" + filename);
    }

    public static void saveLogoFile(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * 3;
        int i2 = ((width % 4) + i) * height;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(LOGO_PATH, "rw");
            randomAccessFile.seek(1048576L);
            writeWord(randomAccessFile, 19778);
            writeDword(randomAccessFile, i2 + 54);
            writeWord(randomAccessFile, 0);
            writeWord(randomAccessFile, 0);
            writeDword(randomAccessFile, 54L);
            writeDword(randomAccessFile, 40L);
            writeLong(randomAccessFile, width);
            writeLong(randomAccessFile, height);
            writeWord(randomAccessFile, 1);
            writeWord(randomAccessFile, 24);
            writeDword(randomAccessFile, 0L);
            writeDword(randomAccessFile, 0L);
            writeLong(randomAccessFile, 0L);
            writeLong(randomAccessFile, 0L);
            writeDword(randomAccessFile, 0L);
            writeDword(randomAccessFile, 0L);
            byte[] bArr = new byte[i2];
            int i3 = i + (width % 4);
            int i4 = height - 1;
            int i5 = 0;
            while (i5 < height) {
                int i6 = 0;
                int i7 = 0;
                while (i6 < width) {
                    int pixel = bitmap.getPixel(i6, i5);
                    int i8 = (i4 * i3) + i7;
                    bArr[i8] = (byte) Color.blue(pixel);
                    bArr[i8 + 1] = (byte) Color.green(pixel);
                    bArr[i8 + 2] = (byte) Color.red(pixel);
                    i6++;
                    i7 += 3;
                }
                i5++;
                i4--;
            }
            randomAccessFile.write(bArr);
            randomAccessFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private static void writeWord(RandomAccessFile randomAccessFile, int value) throws IOException {
        randomAccessFile.write(new byte[]{(byte) (value & 255), (byte) ((value >> 8) & 255)});
    }

    private static void writeDword(RandomAccessFile randomAccessFile, long value) throws IOException {
        randomAccessFile.write(new byte[]{(byte) (value & 255), (byte) ((value >> 8) & 255), (byte) ((value >> 16) & 255), (byte) ((value >> 24) & 255)});
    }

    private static void writeLong(RandomAccessFile randomAccessFile, long value) throws IOException {
        randomAccessFile.write(new byte[]{(byte) (value & 255), (byte) ((value >> 8) & 255), (byte) ((value >> 16) & 255), (byte) ((value >> 24) & 255)});
    }

    public static Bitmap resizeImage(Bitmap bitmap, int w, int h) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(w / width, h / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static Bitmap rotateImage(Bitmap origBitmap, float degree) {
        if (origBitmap == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(origBitmap.getWidth(), origBitmap.getHeight());
        matrix.setRotate(degree);
        return Bitmap.createBitmap(origBitmap, 0, 0, origBitmap.getWidth(), origBitmap.getHeight(), matrix, true);
    }

    void parseCarInfo(XmlPullParser xmlPullParser, int carType, int customer, ArrayList<String> logoPath, ArrayList<String> carInfo) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (NODE_NAME_CUSTOMER.equals(name)) {
                    parseCustomerTag(xmlPullParser, carType, customer, logoPath, carInfo);
                } else if (NODE_NAME_LOGOPATH.equals(name) && xmlPullParser.getName().equals(NODE_NAME_LOGOPATH)) {
                    while (xmlPullParser.getName().equals(NODE_NAME_LOGOPATH)) {
                        if (xmlPullParser.getAttributeCount() > 0) {
                            carInfo.add(xmlPullParser.getAttributeValue(0));
                        }
                        logoPath.add(xmlPullParser.nextText());
                        xmlPullParser.nextTag();
                    }
                    return;
                }
            } else if (eventType == 3 && xmlPullParser.getName().equals(NODE_NAME_CAR)) {
                return;
            }
            eventType = xmlPullParser.next();
        }
    }

    private void parseCustomerTag(XmlPullParser xmlPullParser, int carType, int customer, ArrayList<String> logoPath, ArrayList<String> carInfo) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                if (!NODE_NAME_CUSTOMER.equals(xmlPullParser.getName())) {
                    continue;
                } else if (xmlPullParser.getAttributeCount() > 0) {
                    if (Integer.parseInt(xmlPullParser.getAttributeValue(0)) == customer) {
                        xmlPullParser.next();
                        if (NODE_NAME_LOGOPATH.equals(xmlPullParser.getName())) {
                            carInfo.clear();
                            logoPath.clear();
                            while (xmlPullParser.getName().equals(NODE_NAME_LOGOPATH)) {
                                if (xmlPullParser.getAttributeCount() > 0) {
                                    carInfo.add(xmlPullParser.getAttributeValue(0));
                                }
                                logoPath.add(xmlPullParser.nextText());
                                xmlPullParser.nextTag();
                            }
                            return;
                        }
                    } else {
                        continue;
                    }
                } else {
                    xmlPullParser.next();
                    carInfo.clear();
                    logoPath.clear();
                    while (xmlPullParser.getName().equals(NODE_NAME_LOGOPATH)) {
                        if (xmlPullParser.getAttributeCount() > 0) {
                            carInfo.add(xmlPullParser.getAttributeValue(0));
                        }
                        logoPath.add(xmlPullParser.nextText());
                        xmlPullParser.nextTag();
                    }
                    return;
                }
            } else if (eventType == 3 && xmlPullParser.getName().equals(NODE_NAME_CUSTOMER)) {
                return;
            }
            eventType = xmlPullParser.next();
        }
    }

    public static Bitmap createReflectedImage(Bitmap originalImage) {
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();
        Matrix matrix = new Matrix();
        matrix.preScale(1.0f, -1.0f);
        int i = height / 2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(originalImage, 0, i, width, i, matrix, false);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, i + height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        canvas.drawBitmap(originalImage, 0.0f, 0.0f, (Paint) null);
        float f = height;
        float f2 = width;
        float f3 = height + 4;
        canvas.drawRect(0.0f, f, f2, f3, new Paint());
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, f3, (Paint) null);
        Paint paint = new Paint();
        paint.setShader(new LinearGradient(0.0f, originalImage.getHeight(), 0.0f, bitmapCreateBitmap2.getHeight() + 4, 1895825407, ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawRect(0.0f, f, f2, bitmapCreateBitmap2.getHeight() + 4, paint);
        return bitmapCreateBitmap2;
    }
}
