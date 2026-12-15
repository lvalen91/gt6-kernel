package com.szchoiceway.canbus.Bentley;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.UserHandle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.szchoiceway.canbus.Maserati.AtmosphereMainActivity;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.utils.ShareUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class BentleyTireModelDialog extends Activity implements RadioGroup.OnCheckedChangeListener, View.OnClickListener {
    public static final String EXTRA_TIRE_MODEL_SELECTION = "extra_tire_model_set";
    public static final String TAG = "BentleyTireModelDialog";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private int iModel = -1;
    private int iModelOld = -1;
    private String mModelName = "";
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Bentley.BentleyTireModelDialog.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            BentleyTireModelDialog.this.GetstBasicInfo();
            BentleyTireModelDialog.this.onRefreshTireModel();
        }
    };
    public TextWatcher textWatcher = new TextWatcher() { // from class: com.szchoiceway.canbus.Bentley.BentleyTireModelDialog.3
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Log.i(BentleyTireModelDialog.TAG, "beforeTextChanged s: " + ((Object) s));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            Log.i(BentleyTireModelDialog.TAG, "onTextChanged content: " + s.toString());
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            Log.i(BentleyTireModelDialog.TAG, "afterTextChanged s: " + ((Object) s));
            BentleyTireModelDialog.this.setTireModelString(s.toString());
        }
    };
    public InputFilter[] inputFilters = {new InputFilter() { // from class: com.szchoiceway.canbus.Bentley.BentleyTireModelDialog.4
        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            while (start < end) {
                BentleyTireModelDialog.this.unableLetterOrDigit(source.charAt(start));
                start++;
            }
            return null;
        }
    }, new InputFilter.LengthFilter(60)};

    private boolean isLetterOrDigit(char ch) {
        return (ch >= '0' && ch <= '9') || (ch >= 'a' && ch <= 'z') || ((ch >= 'A' && ch <= 'Z') || ch == '_' || ch == '-' || ch == '.' || ch == ' ' || ch == '/');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean unableLetterOrDigit(char ch) {
        return ch == ',';
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bentley_tire_model_dialog);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        Intent intent = getIntent();
        if (intent != null) {
            this.iModel = intent.getIntExtra(EXTRA_TIRE_MODEL_SELECTION, 0);
        }
        int[] iArr = {R.id.rdb19Tire, R.id.rdb20Tire, R.id.rdb21Tire, R.id.rdbWinterTire, R.id.rdb21WinterTire};
        for (int i = 0; i < 5; i++) {
        }
        RadioGroup radioGroup = (RadioGroup) findViewById(R.id.groupTire);
        if (radioGroup != null) {
            radioGroup.setOnCheckedChangeListener(this);
        }
        View viewFindViewById = findViewById(R.id.btn_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.Bentley.BentleyTireModelDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BentleyTireModelDialog.this.finish();
                }
            });
        }
        bindViewListern();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    private void bindViewListern() {
        int[] iArr = {R.id.BtnPrev_TireModel, R.id.BtnNext_TireModel};
        for (int i = 0; i < 2; i++) {
            View viewFindViewById = findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
        EditText editText = (EditText) findViewById(R.id.TvTireModel);
        if (editText != null) {
            editText.setFilters(this.inputFilters);
            Log.i(TAG, "bindViewListern retValue: " + editText.getText().toString());
            editText.addTextChangedListener(this.textWatcher);
        }
    }

    public void setTireModelString(String strModelName) {
        Log.i(TAG, "setTireModelString strModelName: " + strModelName);
        switch (m_stBasicInfo.bTireModel) {
            case 0:
                ShareUtil.putString(ShareUtil.CAN_BENTLEY_TIRE_MODEL0_NAME, strModelName);
                break;
            case 1:
                ShareUtil.putString(ShareUtil.CAN_BENTLEY_TIRE_MODEL1_NAME, strModelName);
                break;
            case 2:
                ShareUtil.putString(ShareUtil.CAN_BENTLEY_TIRE_MODEL2_NAME, strModelName);
                break;
            case 3:
                ShareUtil.putString(ShareUtil.CAN_BENTLEY_TIRE_MODEL3_NAME, strModelName);
                break;
            case 4:
                ShareUtil.putString(ShareUtil.CAN_BENTLEY_TIRE_MODEL4_NAME, strModelName);
                break;
            case 5:
                ShareUtil.putString(ShareUtil.CAN_BENTLEY_TIRE_MODEL5_NAME, strModelName);
                break;
            case 6:
                ShareUtil.putString(ShareUtil.CAN_BENTLEY_TIRE_MODEL6_NAME, strModelName);
                break;
            case 7:
                ShareUtil.putString(ShareUtil.CAN_BENTLEY_TIRE_MODEL7_NAME, strModelName);
                break;
            case 8:
                ShareUtil.putString(ShareUtil.CAN_BENTLEY_TIRE_MODEL8_NAME, strModelName);
                break;
            case 9:
                ShareUtil.putString(ShareUtil.CAN_BENTLEY_TIRE_MODEL9_NAME, strModelName);
                break;
        }
    }

    public String getTireModelString() {
        Log.i(TAG, "getTireModelString strModelName: ");
        switch (m_stBasicInfo.bTireModel) {
            case 0:
                return ShareUtil.getString(ShareUtil.CAN_BENTLEY_TIRE_MODEL0_NAME, AtmosphereMainActivity.FRAGMENT_COLOR_PAGE);
            case 1:
                return ShareUtil.getString(ShareUtil.CAN_BENTLEY_TIRE_MODEL1_NAME, AtmosphereMainActivity.FRAGMENT_HOME_PAGE);
            case 2:
                return ShareUtil.getString(ShareUtil.CAN_BENTLEY_TIRE_MODEL2_NAME, AtmosphereMainActivity.FRAGMENT_SETTINGS_PAGE);
            case 3:
                return ShareUtil.getString(ShareUtil.CAN_BENTLEY_TIRE_MODEL3_NAME, "3");
            case 4:
                return ShareUtil.getString(ShareUtil.CAN_BENTLEY_TIRE_MODEL4_NAME, "4");
            case 5:
                return ShareUtil.getString(ShareUtil.CAN_BENTLEY_TIRE_MODEL5_NAME, "5");
            case 6:
                return ShareUtil.getString(ShareUtil.CAN_BENTLEY_TIRE_MODEL6_NAME, "6");
            case 7:
                return ShareUtil.getString(ShareUtil.CAN_BENTLEY_TIRE_MODEL7_NAME, "7");
            case 8:
                return ShareUtil.getString(ShareUtil.CAN_BENTLEY_TIRE_MODEL8_NAME, "8");
            case 9:
                return ShareUtil.getString(ShareUtil.CAN_BENTLEY_TIRE_MODEL9_NAME, "9");
            default:
                return "";
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.BtnNext_TireModel) {
            sendCarCmd(101, 1);
        } else if (id == R.id.BtnPrev_TireModel) {
            sendCarCmd(101, 0);
        }
        if (this.iModel != -1) {
            Intent intent = new Intent();
            intent.putExtra(EXTRA_TIRE_MODEL_SELECTION, this.iModel);
            setResult(-1, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRefreshTireModel() {
        this.iModel = m_stBasicInfo.bTireModel;
        String str = TAG;
        Log.i(str, "onRefreshTireModel m_stBasicInfo.bTireModel: " + m_stBasicInfo.bTireModel);
        int i = this.iModelOld;
        int i2 = this.iModel;
        if (i == i2) {
            return;
        }
        this.iModelOld = i2;
        if (i2 <= 9) {
            this.mModelName = getTireModelString();
        } else {
            this.mModelName = this.iModel + "";
        }
        Log.i(str, "onRefreshTireModel mModelName: " + this.mModelName);
        try {
            WgtSetText(R.id.TvTireModel, this.mModelName);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView = (TextView) findViewById(iResID);
        if (textView != null) {
            textView.setText(TextStr);
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if (checkedId != R.id.rdbWinterTire) {
            switch (checkedId) {
                case R.id.rdb19Tire /* -1609953249 */:
                    this.iModel = 0;
                    break;
                case R.id.rdb20Tire /* -1609953248 */:
                    this.iModel = 1;
                    break;
                case R.id.rdb21Tire /* -1609953247 */:
                    this.iModel = 2;
                    break;
                case R.id.rdb21WinterTire /* -1609953246 */:
                    this.iModel = 4;
                    break;
            }
        } else {
            this.iModel = 3;
        }
        if (this.iModel != -1) {
            Intent intent = new Intent();
            intent.putExtra(EXTRA_TIRE_MODEL_SELECTION, this.iModel);
            setResult(-1, intent);
            finish();
        }
    }

    public void GetstBasicInfo() {
        m_stBasicInfo = BentleyXBSCan.GetstBasicInfo();
    }

    private void sendCarCmd(int cmd, int data) {
        SendCmdLstToCanbus(new byte[]{-58, 2, (byte) cmd, (byte) data});
    }

    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = 13;
        bArr2[1] = 8;
        ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr2);
        sendBroadcastAsUser(intent, UserHandle.ALL);
    }
}
