package com.szchoiceway.canbus.Bentley;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class BentleyTireCalibDialog extends Activity implements RadioGroup.OnCheckedChangeListener {
    public static final String EXTRA_TIRE_CALIB_SELECTION = "extra_tirecalib_set";
    public static final String TAG = "BentleyTireCalibDialog";
    private int iTireCalib = -1;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bentley_tire_monitor_dialog);
        Intent intent = getIntent();
        if (intent != null) {
            this.iTireCalib = intent.getIntExtra(EXTRA_TIRE_CALIB_SELECTION, 0);
        }
        int[] iArr = {R.id.rdbOff, R.id.rdbOn};
        int i = 0;
        while (i < 2) {
            RadioButton radioButton = (RadioButton) findViewById(iArr[i]);
            if (radioButton != null) {
                radioButton.setChecked(this.iTireCalib == i);
            }
            i++;
        }
        ((RadioGroup) findViewById(R.id.groupSpeed)).setOnCheckedChangeListener(this);
        View viewFindViewById = findViewById(R.id.btn_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.Bentley.BentleyTireCalibDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BentleyTireCalibDialog.this.finish();
                }
            });
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        switch (checkedId) {
            case R.id.rdbOff /* -1609953139 */:
                this.iTireCalib = 0;
                break;
            case R.id.rdbOn /* -1609953138 */:
                this.iTireCalib = 1;
                break;
        }
        if (this.iTireCalib != -1) {
            Intent intent = new Intent();
            intent.putExtra(EXTRA_TIRE_CALIB_SELECTION, this.iTireCalib);
            setResult(-1, intent);
            finish();
        }
    }
}
