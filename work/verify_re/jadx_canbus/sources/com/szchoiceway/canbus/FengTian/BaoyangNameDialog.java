package com.szchoiceway.canbus.FengTian;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;

/* JADX INFO: loaded from: classes.dex */
public class BaoyangNameDialog extends Activity implements View.OnClickListener {
    public static final String EXTRA_baoyangName_key = "extra_baoyangName_key";
    public static final String TAG = "BaoyangNameDialog";
    protected CanApp mApp;
    private Button btnSavaCarPlateNum = null;
    private EditText etCarPlateNum = null;
    private int mBaoYang = 0;
    private SysProviderOpt mProvider = null;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CanApp canApp = (CanApp) getApplication();
        this.mApp = canApp;
        this.mProvider = canApp.getProvider();
        setContentView(R.layout.activity_baoyangname_dialog);
        Intent intent = getIntent();
        if (intent != null) {
            this.mBaoYang = intent.getIntExtra(EXTRA_baoyangName_key, 0);
        }
        String recordValue = this.mProvider.getRecordValue("item_baoyang_" + this.mBaoYang + "_b_name");
        EditText editText = (EditText) findViewById(R.id.etCarPlateNum);
        this.etCarPlateNum = editText;
        editText.setText(recordValue);
        this.etCarPlateNum.setSelection(recordValue.length());
        Button button = (Button) findViewById(R.id.btnSavaCarPlateNum);
        this.btnSavaCarPlateNum = button;
        if (button != null) {
            button.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        EditText editText;
        if (v.getId() == R.id.btnSavaCarPlateNum && (editText = this.etCarPlateNum) != null) {
            this.mProvider.updateRecord("item_baoyang_" + this.mBaoYang + "_b_name", editText.getText().toString());
            Intent intent = new Intent();
            intent.putExtra(EXTRA_baoyangName_key, this.mBaoYang);
            setResult(-1, intent);
            finish();
        }
    }
}
