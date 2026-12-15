package com.szchoiceway.canbus.Bentley;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class BentleyTpmsDialog extends Activity implements RadioGroup.OnCheckedChangeListener {
    public static final String EXTRA_TPMS_SELECTION = "extra_tpms_set";
    public static final String TAG = "BentleyTpmsDialog";
    private int iTireMonitor = -1;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bentley_tire_monitor_dialog);
        Intent intent = getIntent();
        if (intent != null) {
            this.iTireMonitor = intent.getIntExtra(EXTRA_TPMS_SELECTION, 0);
        }
        Log.i(TAG, "onCreate: iTireMonitor = " + this.iTireMonitor);
        int[] iArr = {R.id.rdbOff, R.id.rdbOn};
        int i = 0;
        while (i < 2) {
            RadioButton radioButton = (RadioButton) findViewById(iArr[i]);
            if (radioButton != null) {
                radioButton.setChecked(this.iTireMonitor == i);
            }
            i++;
        }
        ((RadioGroup) findViewById(R.id.groupSpeed)).setOnCheckedChangeListener(this);
        View viewFindViewById = findViewById(R.id.btn_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.Bentley.BentleyTpmsDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BentleyTpmsDialog.this.finish();
                }
            });
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        switch (checkedId) {
            case R.id.rdbOff /* -1609953139 */:
                this.iTireMonitor = 0;
                break;
            case R.id.rdbOn /* -1609953138 */:
                this.iTireMonitor = 1;
                break;
        }
        if (this.iTireMonitor != -1) {
            Intent intent = new Intent();
            intent.putExtra(EXTRA_TPMS_SELECTION, this.iTireMonitor);
            setResult(-1, intent);
            finish();
        }
    }
}
