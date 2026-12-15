package com.szchoiceway.canbus.Bentley;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class BentleySpeedDialog extends Activity implements RadioGroup.OnCheckedChangeListener {
    public static final String EXTRA_SPEED_SELECTION = "extra_speed_set";
    public static final String TAG = "BentleySpeedDialog";
    private int iSpeed = -1;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bentley_speed_dialog);
        Intent intent = getIntent();
        if (intent != null) {
            this.iSpeed = intent.getIntExtra(EXTRA_SPEED_SELECTION, 0);
        }
        int[] iArr = {R.id.rdbNormal, R.id.rdbHighSpeed, R.id.rdbMaxSpeed};
        int i = 0;
        while (i < 3) {
            RadioButton radioButton = (RadioButton) findViewById(iArr[i]);
            if (radioButton != null) {
                radioButton.setChecked(this.iSpeed == i);
            }
            i++;
        }
        ((RadioGroup) findViewById(R.id.groupSpeed)).setOnCheckedChangeListener(this);
        View viewFindViewById = findViewById(R.id.btn_ok);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.Bentley.BentleySpeedDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BentleySpeedDialog.this.finish();
                }
            });
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if (checkedId == R.id.rdbHighSpeed) {
            this.iSpeed = 1;
        } else if (checkedId == R.id.rdbMaxSpeed) {
            this.iSpeed = 2;
        } else if (checkedId == R.id.rdbNormal) {
            this.iSpeed = 0;
        }
        if (this.iSpeed != -1) {
            Intent intent = new Intent();
            intent.putExtra(EXTRA_SPEED_SELECTION, this.iSpeed);
            setResult(-1, intent);
            finish();
        }
    }
}
