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
import com.szchoiceway.eventcenter.EventApp;
import com.szchoiceway.eventcenter.R;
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
public class LoadCustomerCfgDialog {
    private static final int MAX_COUNT = 15;
    private static final String TAG = "LoadCustomerCfgDialog";
    private LoadScreenCfgDialog.Callback mCallBack;
    private Context mContext;
    private EventApp mEvtApp;
    private String mPath;
    private TextView mTextView;
    private AlertDialog mTipsDialog;
    private boolean isDialogShow = false;
    private int mCount = 15;
    private String mOrientation = "1";
    private String mCustomerType = "0";
    private String mUIStyle = "0";
    private String mUIStyleNum = "0";
    private String mNavBarStyle = "0";
    private String mNavBarStyleNum = "0";
    private String mCurParam = "";
    private boolean bSamefile = false;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.eventcenter.Dialog.LoadCustomerCfgDialog.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            LoadCustomerCfgDialog.access$210(LoadCustomerCfgDialog.this);
            if (LoadCustomerCfgDialog.this.mCount == 0) {
                if (LoadCustomerCfgDialog.this.mCallBack != null) {
                    if (!LoadCustomerCfgDialog.this.bSamefile) {
                        LoadCustomerCfgDialog.this.mCallBack.onOkClicked();
                    }
                    LoadCustomerCfgDialog.this.hideDialog();
                }
            } else {
                sendEmptyMessageDelayed(0, 1000L);
            }
            LoadCustomerCfgDialog.this.mTextView.setText(LoadCustomerCfgDialog.this.getStrText());
        }
    };
    private String zxwCustomerConfigPath = "/data/local/.zxwCustomerConfig/";

    public interface Callback {
        void onOkClicked();
    }

    static /* synthetic */ int access$210(LoadCustomerCfgDialog loadCustomerCfgDialog) {
        int i = loadCustomerCfgDialog.mCount;
        loadCustomerCfgDialog.mCount = i - 1;
        return i;
    }

    public LoadCustomerCfgDialog(Context context) {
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
            this.mTipsDialog = builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.Dialog.LoadCustomerCfgDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    LoadCustomerCfgDialog.this.hideDialog();
                }
            }).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.Dialog.LoadCustomerCfgDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (LoadCustomerCfgDialog.this.mCallBack != null) {
                        if (!LoadCustomerCfgDialog.this.bSamefile) {
                            LoadCustomerCfgDialog.this.mCallBack.onOkClicked();
                        }
                        LoadCustomerCfgDialog.this.mCallBack.onOkClicked();
                    }
                    LoadCustomerCfgDialog.this.hideDialog();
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

    public void setCallBack(LoadScreenCfgDialog.Callback callback) {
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

    public void getScreenConfig(String str) {
        if (str == null) {
            return;
        }
        try {
            String[] strArr = {"zxwCustomerConfig_user.zip", "zxwCustomerConfig_factory.zip"};
            String str2 = null;
            for (int i = 0; i < 2; i++) {
                String str3 = strArr[i];
                if (new File(str + InternalZipConstants.ZIP_FILE_SEPARATOR + str3).exists()) {
                    str2 = str + InternalZipConstants.ZIP_FILE_SEPARATOR + str3;
                }
            }
            Log.i(TAG, "getScreenConfig mFilePathName = " + str2);
            if (str2 == null) {
                return;
            }
            int iUncompressZip4j = new Zip4jUtils(this.mContext).uncompressZip4j(str2, this.zxwCustomerConfigPath, "GT6168169");
            Log.i(TAG, "getScreenConfig iResult = " + iUncompressZip4j);
            if (iUncompressZip4j == 0) {
                Log.i(TAG, "getScreenConfig: Copy successfully");
                this.bSamefile = false;
                this.mCurParam = "";
                if (new File(this.zxwCustomerConfigPath + "zxwCustomer_Config.xml").exists()) {
                    Map<String, String> mapLoadXmlFile = loadXmlFile(this.zxwCustomerConfigPath + "zxwCustomer_Config.xml");
                    String str4 = mapLoadXmlFile.get("orientation");
                    Log.i(TAG, "getScreenConfig: orientation = " + str4);
                    if (str4 != null && str4.length() > 0) {
                        str4.equals("2");
                        if (str4.equals("1")) {
                            this.mOrientation = this.mContext.getString(R.string.lbl_screen_portrait);
                        } else if (str4.equals("2")) {
                            this.mOrientation = this.mContext.getString(R.string.lbl_screen_landscape);
                        }
                    }
                    String str5 = mapLoadXmlFile.get("CustomerNum");
                    if (str5 != null && str5.length() > 0) {
                        this.mCustomerType = str5;
                    }
                    String str6 = mapLoadXmlFile.get("UIStyleStrList");
                    if (str6 != null && str6.length() > 0) {
                        this.mUIStyle = str6;
                    }
                    String str7 = mapLoadXmlFile.get("UIStyleNumList");
                    if (str7 != null && str7.length() > 0) {
                        this.mUIStyleNum = str7;
                    }
                    String str8 = mapLoadXmlFile.get("NavBarStypeStrList");
                    if (str8 != null && str8.length() > 0) {
                        this.mNavBarStyle = str8;
                    }
                    String str9 = mapLoadXmlFile.get("NavBarStypeNumList");
                    if (str9 != null && str9.length() > 0) {
                        this.mNavBarStyleNum = str9;
                    }
                    this.mCurParam = this.mOrientation + "\r\nCustomerUI: " + this.mCustomerType + "\r\nUIStyle: " + this.mUIStyle + "\r\nUIStyleNum: " + this.mUIStyleNum + "\r\nNavBarStyle: " + this.mNavBarStyle + "\r\nNavBarStyleNum: " + this.mNavBarStyleNum + "\r\n";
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
