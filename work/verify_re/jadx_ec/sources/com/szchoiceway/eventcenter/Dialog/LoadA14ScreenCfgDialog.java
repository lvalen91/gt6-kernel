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
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class LoadA14ScreenCfgDialog {
    private static final int MAX_COUNT = 15;
    private static final String PASSWORD = "zxw168169";
    private static final String TAG = "LoadA14ScreenCfgDialog";
    public static final String TIMING_CONFIG = "\\[timing_Config]";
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
    private String targetPath = "/mnt/privdata1/zxw_lcd.zip";
    private String lcdPath = "/mnt/privdata1/zxw_lcd.ini";
    private String mLcdZipName = "zxw_lcd.zip";
    private String mPrivdata1Path = "/mnt/privdata1";
    private String zxwLcdPath = "/data/local/zxw_lcd/";
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.eventcenter.Dialog.LoadA14ScreenCfgDialog.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            LoadA14ScreenCfgDialog.access$110(LoadA14ScreenCfgDialog.this);
            if (LoadA14ScreenCfgDialog.this.mCount == 0) {
                if (LoadA14ScreenCfgDialog.this.mCallBack != null) {
                    LoadA14ScreenCfgDialog.this.mCallBack.onOkClicked();
                    LoadA14ScreenCfgDialog.this.hideDialog();
                }
            } else {
                sendEmptyMessageDelayed(0, 1000L);
            }
            LoadA14ScreenCfgDialog.this.mTextView.setText(LoadA14ScreenCfgDialog.this.getStrText());
        }
    };

    public interface Callback {
        void onOkClicked();
    }

    static /* synthetic */ int access$110(LoadA14ScreenCfgDialog loadA14ScreenCfgDialog) {
        int i = loadA14ScreenCfgDialog.mCount;
        loadA14ScreenCfgDialog.mCount = i - 1;
        return i;
    }

    public LoadA14ScreenCfgDialog(Context context) {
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
            this.mTipsDialog = builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.Dialog.LoadA14ScreenCfgDialog.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    LoadA14ScreenCfgDialog.this.hideDialog();
                }
            }).setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.Dialog.LoadA14ScreenCfgDialog.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (LoadA14ScreenCfgDialog.this.mCallBack != null) {
                        LoadA14ScreenCfgDialog.this.mCallBack.onOkClicked();
                    }
                    LoadA14ScreenCfgDialog.this.hideDialog();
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

    public void getScreenConfig(String str) throws Throwable {
        if (str == null) {
            return;
        }
        try {
            String str2 = str + InternalZipConstants.ZIP_FILE_SEPARATOR + this.mLcdZipName;
            Log.i(TAG, "getScreenConfig mFilePathName = " + str2);
            if (str2 == null) {
                return;
            }
            int iUncompressZip4j = new Zip4jUtils(this.mContext).uncompressZip4j(str2, this.zxwLcdPath, PASSWORD);
            Log.i(TAG, "getScreenConfig iResult = " + iUncompressZip4j);
            if (iUncompressZip4j == 0) {
                Log.i(TAG, "getScreenConfig: Copy successfully");
                this.mCurParam = "";
                String str3 = readerConfig(this.zxwLcdPath + "zxw_lcd.ini");
                Log.i(TAG, "getScreenConfig config: " + str3);
                Log.i(TAG, "getScreenConfig zxwConfig: " + str3.split("\\[timing_Config]")[0].trim());
                String str4 = get(str3, "isLandScreen", "0");
                Log.i(TAG, "getScreenConfig: LandScreen = " + str4);
                String str5 = get(str3, "ScreenWidth", "1280");
                String str6 = get(str3, "ScreenHeight", "720");
                String str7 = get(str3, "ScreenChip", "0");
                String str8 = get(str3, "PanelType", "0");
                Log.i(TAG, "getScreenConfig start: strWidth = " + str5 + ", strHeight = " + str6);
                get(str3, "TouchType", "1");
                get(str3, "TouchWidth", "");
                get(str3, "TouchHeight", "");
                get(str3, "Rotation", "");
                String str9 = get(str3, "ScreenChipName", "");
                String str10 = get(str3, "PanelName", "");
                Log.i(TAG, "getScreenConfig strChipName: " + str9 + ", strPanelTypeName: " + str10);
                if (str4 != null && str4.length() > 0) {
                    if (str4.equals("1")) {
                        this.mOrientation = this.mContext.getString(R.string.lbl_screen_landscape);
                    } else {
                        this.mOrientation = this.mContext.getString(R.string.lbl_screen_portrait);
                    }
                }
                if (str8 != null) {
                    str8.length();
                }
                if (str10 != null && str10.length() > 0) {
                    this.mPanelType = str10;
                }
                if (str7 != null) {
                    str7.length();
                }
                if (str9 != null && str9.length() > 0) {
                    this.mChip = str9;
                }
                if (str5 != null && str5.length() > 0) {
                    this.mWidth = str5;
                }
                if (str6 != null && str6.length() > 0) {
                    this.mHeight = str6;
                }
                this.mCurParam = this.mOrientation + "\r\n" + this.mContext.getString(R.string.lbl_chip_type) + ": " + this.mChip + "\r\n" + this.mContext.getString(R.string.lbl_screen_type) + ": " + this.mPanelType + "\r\n" + this.mContext.getString(R.string.lbl_resolution) + ": " + this.mWidth + "x" + this.mHeight;
                return;
            }
            Log.e(TAG, "getScreenConfig: Copy failed");
            this.mCurParam = "Read Param failed";
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void save(File file, File file2) throws Throwable {
        copeFile(file, file2);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0065 A[Catch: IOException -> 0x0061, TRY_LEAVE, TryCatch #3 {IOException -> 0x0061, blocks: (B:41:0x005d, B:45:0x0065), top: B:49:0x005d }] */
    public void copeFile(File file, File file2) throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    if (file.exists()) {
                        fileInputStream = new FileInputStream(file);
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                            try {
                                byte[] bArr = new byte[3145728];
                                while (true) {
                                    int i = fileInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        fileOutputStream2.write(bArr, 0, i);
                                    }
                                }
                                fileOutputStream2.flush();
                                fileOutputStream2.close();
                                fileInputStream.close();
                                fileOutputStream = fileOutputStream2;
                            } catch (Exception e) {
                                e = e;
                                fileOutputStream = fileOutputStream2;
                                e.printStackTrace();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                        }
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                        throw th;
                                    }
                                } else if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } else {
                        fileInputStream = null;
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e4) {
                e = e4;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }

    public String readerConfig(String str) throws Throwable {
        String string = "";
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    if (new File(str).exists()) {
                        StringBuilder sb = new StringBuilder();
                        BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
                        while (true) {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    break;
                                }
                                System.out.println(line);
                                sb.append(line).append("\n");
                            } catch (IOException e) {
                                e = e;
                                bufferedReader = bufferedReader2;
                                e.printStackTrace();
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return string;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                        bufferedReader2.close();
                        string = sb.toString();
                        bufferedReader = bufferedReader2;
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (IOException e4) {
                e = e4;
            }
            return string;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public String get(String str, String str2, String str3) {
        try {
            String str4 = str2 + "=";
            if (str.contains(str4)) {
                return str.split(str4)[1].split("\\n")[0];
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str3;
    }
}
