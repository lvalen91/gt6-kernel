package com.szchoiceway.fattouchkey;

import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.NodeList;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
public class TouchKeyConfig {
    public static final String TAG = "TouchKeyConfig";
    private FatTouchKeyPara m_FatTouchKeyPara = new FatTouchKeyPara();

    public TouchKeyConfig() {
        Log.i(TAG, "***SysVarConfig***");
    }

    public void init() {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Log.i(TAG, "****sd_path*****=== " + externalStorageDirectory);
        Log.i(TAG, "****sd_path.getPath()*****=== " + externalStorageDirectory.getPath());
        File file = new File("/data/local/");
        if (!file.exists() && !file.isDirectory()) {
            System.out.println("配置文件夹Touch_Key不存�?");
            if (file.mkdirs()) {
                System.out.println("创建文件夹成�?");
            } else {
                System.out.println("创建文件夹失�?");
            }
        }
        File file2 = new File(file.getPath(), "touchkeycfg.xml");
        Log.i(TAG, "****file_cfg_dir.getPath()1*****=== " + file.getPath());
        if (!file2.exists()) {
            System.out.println("配置文件touchkeycfg.xml不存?");
            try {
                file2.createNewFile();
                System.out.println("创建文件touchkeycfg.xml成功!");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    this.m_FatTouchKeyPara.InitPara();
                    fileOutputStream.write(produce_xml_string(this.m_FatTouchKeyPara).getBytes());
                    fileOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            try {
                Runtime.getRuntime().exec("chmod 777 /data/local/touchkeycfg.xml");
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        try {
            NodeList childNodes = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new FileInputStream(file2)).getDocumentElement().getChildNodes();
            FatTouchKeyPara.iKeyPosType = Integer.parseInt(childNodes.item(0).getFirstChild().getNodeValue());
            FatTouchKeyPara.StrTouchKeyPowerRt = childNodes.item(1).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyHomeRt = childNodes.item(2).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyrReturnRt = childNodes.item(3).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyVolUpRt = childNodes.item(4).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyVolDownRt = childNodes.item(5).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyNextRt = childNodes.item(6).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyPrevRt = childNodes.item(7).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyBndRt = childNodes.item(8).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyMuteRt = childNodes.item(9).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyTalkRt = childNodes.item(10).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyHungUpRt = childNodes.item(11).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyNaviRt = childNodes.item(12).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyModeRt = childNodes.item(13).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyFanAddRt = childNodes.item(14).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyFanSubRt = childNodes.item(15).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyACRt = childNodes.item(16).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyOFFRt = childNodes.item(17).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyLoopRt = childNodes.item(18).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyMaxFrontRt = childNodes.item(19).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyReatRt = childNodes.item(20).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyAutoRt = childNodes.item(21).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyLeftTempAddRt = childNodes.item(22).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyLeftTempSubRt = childNodes.item(23).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyRightTempAddRt = childNodes.item(24).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyRightTempSubRt = childNodes.item(25).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyMaxACRt = childNodes.item(26).getFirstChild().getNodeValue();
            FatTouchKeyPara.StrTouchKeyHeadDownModeRt = childNodes.item(27).getFirstChild().getNodeValue();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private String produce_xml_string(FatTouchKeyPara fatTouchKeyPara) {
        StringWriter stringWriter;
        StringWriter stringWriter2 = new StringWriter();
        try {
            XmlSerializer xmlSerializerNewSerializer = XmlPullParserFactory.newInstance().newSerializer();
            xmlSerializerNewSerializer.setOutput(stringWriter2);
            stringWriter = stringWriter2;
            try {
                xmlSerializerNewSerializer.startDocument("utf-8", true);
                xmlSerializerNewSerializer.startTag(null, "config");
                xmlSerializerNewSerializer.startTag(null, "KeyPosType");
                xmlSerializerNewSerializer.text(Integer.toString(FatTouchKeyPara.iKeyPosType));
                xmlSerializerNewSerializer.endTag(null, "KeyPosType");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyPowerRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyPowerRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyPowerRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyHomeRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyHomeRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyHomeRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyrReturnRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyrReturnRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyrReturnRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyVolUpRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyVolUpRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyVolUpRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyVolDownRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyVolDownRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyVolDownRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyNextRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyNextRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyNextRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyPrevRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyPrevRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyPrevRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyBndRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyBndRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyBndRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyMuteRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyMuteRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyMuteRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyTalkRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyTalkRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyTalkRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyHungUpRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyHungUpRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyHungUpRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyNaviRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyNaviRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyNaviRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyModeRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyModeRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyModeRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyFanAddRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyFanAddRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyFanAddRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyFanSubRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyFanSubRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyFanSubRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyAcRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyACRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyAcRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyOFFRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyOFFRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyOFFRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyLoopRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyLoopRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyLoopRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyMaxFrontRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyMaxFrontRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyMaxFrontRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyReatRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyReatRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyReatRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyAutoRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyAutoRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyAutoRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyLeftTempAddRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyLeftTempAddRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyLeftTempAddRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyLeftTempSubRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyLeftTempSubRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyLeftTempSubRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyRightTempAddRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyRightTempAddRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyRightTempAddRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyRightTempSubRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyRightTempSubRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyRightTempSubRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyMaxACRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyMaxACRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyMaxACRt");
                xmlSerializerNewSerializer.startTag(null, "TouchKeyHeadDownModeRt");
                xmlSerializerNewSerializer.text(FatTouchKeyPara.StrTouchKeyHeadDownModeRt);
                xmlSerializerNewSerializer.endTag(null, "TouchKeyHeadDownModeRt");
                xmlSerializerNewSerializer.endTag(null, "config");
                xmlSerializerNewSerializer.endDocument();
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            stringWriter = stringWriter2;
        }
        return stringWriter.toString();
    }

    public FatTouchKeyPara GetFatTouchConfig() {
        return this.m_FatTouchKeyPara;
    }

    public void SaveTouchKeyPara(FatTouchKeyPara fatTouchKeyPara) {
        Log.i(TAG, "****SaveFatPara****");
        this.m_FatTouchKeyPara = fatTouchKeyPara;
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Log.i(TAG, "****sd_path***** 2=== " + externalStorageDirectory);
        Log.i(TAG, "****sd_path.getPath()2*****=== " + externalStorageDirectory.getPath());
        File file = new File("/data/local/");
        if (!file.exists() && !file.isDirectory()) {
            System.out.println("配置文件夹Touch_Key不存�?");
            if (file.mkdirs()) {
                System.out.println("创建文件夹成�?");
            } else {
                System.out.println("创建文件夹失�?");
            }
        }
        File file2 = new File(file.getPath(), "touchkeycfg.xml");
        Log.i(TAG, "****file_cfg_dir.getPath()2*****=== " + file.getPath());
        if (!file2.exists()) {
            System.out.println("配置文件touchkeycfg.xml不存�?");
            try {
                file2.createNewFile();
                System.out.println("创建文件touchkeycfg.xml成功!");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    String strProduce_xml_string = produce_xml_string(this.m_FatTouchKeyPara);
                    Log.i(TAG, "****SaveFatPara****");
                    fileOutputStream.write(strProduce_xml_string.getBytes());
                    fileOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } else {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                fileOutputStream2.write(produce_xml_string(this.m_FatTouchKeyPara).getBytes());
                fileOutputStream2.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        try {
            Runtime.getRuntime().exec("chmod 777 /data/local/touchkeycfg.xml");
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }
}
