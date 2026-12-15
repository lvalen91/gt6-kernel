package com.szchoiceway.canbus.CanParase;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class AuthorMsg implements View.OnClickListener {
    private static final int EVENT_CHECK_HLMsg_VALID = 507;
    private static final int EVENT_DELAY_CODE_ADDED = 508;
    private static final String TAG = "AuthorMsg";
    private static CanApp mApp;
    private Context mContext;
    private boolean mInBackcarMode = false;
    private WindowManager wm = null;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private int mWidth = 0;
    private int mHeight = 0;
    private WindowManager.LayoutParams wmHLMsgParams = new WindowManager.LayoutParams();
    private View mHLMsgView = null;
    private boolean mIsHLMsgShow = false;
    private boolean mbFirstPowerOn = true;
    private TextView EtMiMa = null;
    String[] wcInitAuthorInfo = {"", "", "", "", ""};
    String[] wcEndAuthorInfo = {"", "", "", "", ""};
    public int iLineNum = 0;
    public int iAuthorInfoType = 0;
    public Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.CanParase.AuthorMsg.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != AuthorMsg.EVENT_CHECK_HLMsg_VALID) {
                return;
            }
            AuthorMsg.this.OnRefreshAuthorInfor();
            AuthorMsg.this.mhandler.removeMessages(AuthorMsg.EVENT_CHECK_HLMsg_VALID);
        }
    };

    private void RefreshMsgCtrl() {
    }

    public AuthorMsg(Context context) {
        this.mContext = null;
        this.mContext = context;
        mApp = (CanApp) context.getApplicationContext();
        initHLMsgWnd();
    }

    public void startBackcar() {
        if (this.mInBackcarMode) {
            return;
        }
        Log.i(TAG, "startBackcar");
    }

    public boolean isBackcarMode() {
        return this.mInBackcarMode;
    }

    public void endBackcar() {
        if (this.mInBackcarMode) {
            this.mInBackcarMode = false;
            Log.i(TAG, "endBackcar");
        }
    }

    private void initHLMsgWnd() {
        if (this.wm == null) {
            this.wm = (WindowManager) this.mContext.getSystemService("window");
        }
        this.mWidth = this.wm.getDefaultDisplay().getWidth();
        this.mHeight = this.wm.getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
        this.mHLMsgView = View.inflate(this.mContext, R.layout.author_msg, null);
        this.wmHLMsgParams.type = 2008;
        this.wmHLMsgParams.format = 1;
        this.wmHLMsgParams.flags = EventUtils.CARTYPE_LC70_LC76;
        this.wmHLMsgParams.gravity = 51;
        this.wmHLMsgParams.x = 57;
        this.wmHLMsgParams.width = 666;
        this.wmHLMsgParams.y = EventUtils.CARTYPE_BENZ_ML_HI;
        this.wmHLMsgParams.height = EventUtils.CARTYPE_Polo2016_LO;
        InitHLMsgView();
    }

    private void InitHLMsgView() {
        int[] iArr = {R.id.btnAuthorAllow, R.id.btnAuthorCancel};
        if (this.mHLMsgView != null) {
            for (int i = 0; i < 2; i++) {
                View viewFindViewById = this.mHLMsgView.findViewById(iArr[i]);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(this);
                }
            }
        }
    }

    public void showHLMsgWnd() {
        WindowManager windowManager;
        View view;
        if (this.mIsHLMsgShow || (windowManager = this.wm) == null || (view = this.mHLMsgView) == null) {
            return;
        }
        windowManager.addView(view, this.wmHLMsgParams);
        this.mIsHLMsgShow = true;
    }

    private void hideHLMsgWnd() {
        WindowManager windowManager;
        View view;
        if (!this.mIsHLMsgShow || (windowManager = this.wm) == null || (view = this.mHLMsgView) == null) {
            return;
        }
        windowManager.removeView(view);
        this.mIsHLMsgShow = false;
    }

    public boolean isHLMsgShowMode() {
        return this.mIsHLMsgShow;
    }

    private boolean checkHLMsgDataIsValid(byte[] data) {
        if (this.mInBackcarMode) {
            return true;
        }
        if ((data[0] & 1) == 0) {
            return false;
        }
        for (int i = 1; i < data.length; i++) {
            if ((data[i] & 255) < 80) {
                return true;
            }
        }
        return false;
    }

    public void setNotiyCarSetData(byte[] data) {
        Log.i(TAG, "setNotiyCarSetData:" + EventUtils.bytesToHexString(data));
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView = (TextView) this.mHLMsgView.findViewById(iResID);
        if (textView != null) {
            Log.i(TAG, "WgtSetText:" + textView);
            textView.setText(TextStr);
        }
    }

    public void setNotiyData(byte[] data) {
        if (data == null) {
            return;
        }
        Log.i(TAG, "setNotiyData: out = " + EventUtils.bytesToHexString(data));
        this.iAuthorInfoType = data[2];
        this.iLineNum = data[3];
        Log.i(TAG, "setNotiyData: iLineNum = " + this.iLineNum);
        Log.i(TAG, "setNotiyData: iAuthorInfoType = " + this.iAuthorInfoType);
        int i = data[1] - 4;
        byte[] bArr = new byte[i];
        ArrayCopyUtil.arraycopy(data, 6, bArr, 0, i);
        int i2 = this.iAuthorInfoType;
        if (i2 == 1) {
            try {
                this.wcInitAuthorInfo[this.iLineNum] = new String(bArr, 0, i, "unicode");
                Log.i(TAG, "wcInitAuthorInfo: " + this.wcInitAuthorInfo[this.iLineNum]);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        } else if (i2 == 2) {
            try {
                this.wcEndAuthorInfo[this.iLineNum] = new String(bArr, 0, i, "unicode");
                Log.i(TAG, "wcEndAuthorInfo: " + this.wcEndAuthorInfo[this.iLineNum]);
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
        this.mhandler.sendEmptyMessageDelayed(EVENT_CHECK_HLMsg_VALID, 200L);
    }

    public void setHLMsgData(byte[] data) {
        if (this.mHLMsgView == null || data == null || data.length < 2) {
            return;
        }
        Log.d(TAG, "setHLMsgData = " + EventUtils.bytesToHexString(data));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnAuthorAllow /* -1609955033 */:
                SendCmdLstToCanbusGRadio(new byte[]{-115, 1, 65});
                hideHLMsgWnd();
                break;
            case R.id.btnAuthorCancel /* -1609955032 */:
                SendCmdLstToCanbusGRadio(new byte[]{-115, 1, 66});
                hideHLMsgWnd();
                break;
        }
    }

    public void OnRefreshAuthorInfor() {
        Log.i(TAG, "StrTmp 00000 : ");
        Log.i(TAG, "StrTmp 00000 iAuthorInfoType : " + this.iAuthorInfoType);
        int i = this.iAuthorInfoType;
        if (i == 1) {
            Log.i(TAG, "StrTmp 22222222 : ");
            String str = this.wcInitAuthorInfo[0] + this.mContext.getString(R.string.lbl_init_author_msg_info);
            Log.i(TAG, "StrTmp 3333333 : " + str);
            WgtSetText(R.id.TvAuthorInfo0, str);
            Log.i(TAG, "StrTmp: " + str);
            WgtSetText(R.id.TvAuthorInfo1, this.wcInitAuthorInfo[1]);
            WgtSetText(R.id.TvAuthorInfo2, this.wcInitAuthorInfo[2]);
        } else if (i == 2) {
            WgtSetText(R.id.TvAuthorInfo0, this.wcEndAuthorInfo[0] + this.mContext.getString(R.string.lbl_end_author_msg_info));
            WgtSetText(R.id.TvAuthorInfo1, this.wcEndAuthorInfo[1]);
            WgtSetText(R.id.TvAuthorInfo2, this.wcEndAuthorInfo[2]);
        }
        if (this.iAuthorInfoType == 0) {
            hideHLMsgWnd();
        } else {
            showHLMsgWnd();
        }
    }

    public void SendCmdLstToCanbusGRadio(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        byte[] bArr = new byte[czData.length + 3];
        byte b = 0;
        bArr[0] = -1;
        bArr[1] = 85;
        for (int i = 0; i < czData.length; i++) {
            bArr[i + 2] = czData[i];
        }
        for (int i2 = 2; i2 < czData.length + 2; i2++) {
            b = (byte) (b + bArr[i2]);
        }
        bArr[czData.length + 2] = b;
        Log.i(TAG, "SendCmdLstToCanbusGRadio: " + EventUtils.bytesToHexString(bArr));
        sendCanbusData(bArr);
    }

    public void sendCanbusData(byte[] byData) {
        if (byData == null) {
            return;
        }
        byte[] bArr = new byte[byData.length + 2];
        bArr[0] = 13;
        bArr[1] = 8;
        ArrayCopyUtil.arraycopy(byData, 0, bArr, 2, byData.length);
        try {
            CanApp canApp = mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
