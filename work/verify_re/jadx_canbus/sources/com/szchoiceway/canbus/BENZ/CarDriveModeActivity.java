package com.szchoiceway.canbus.BENZ;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.widget.TextView;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.ChUIUtil;
import com.szchoiceway.utils.MultipleUtils;
import com.szchoiceway.view.DayNightImageButton;

/* JADX INFO: loaded from: classes.dex */
public class CarDriveModeActivity extends Activity {
    public static final String drivingMode = "drivingMode";
    private Handler handler;
    private Runnable runnable = new Runnable() { // from class: com.szchoiceway.canbus.BENZ.CarDriveModeActivity.1
        @Override // java.lang.Runnable
        public void run() {
            CarDriveModeActivity.this.finish();
        }
    };
    private int mUINumber = 0;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mUINumber = ((CanApp) getApplication()).getmUINumber();
        Log.i("atmosphereActivity", "onCreate:mUINumber =  " + this.mUINumber);
        if (this.mUINumber != 108) {
            if (Build.VERSION.SDK_INT > 29) {
                MultipleUtils.setCustomDensity2(this, getResources(), 1);
            }
        } else {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        this.handler = new Handler(Looper.getMainLooper());
        setContentView(R.layout.activity_car_drivemode);
        if (this.mUINumber == 108) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            Display defaultDisplay = getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            attributes.width = point.x;
            attributes.height = -2;
            getWindow().setAttributes(attributes);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        TextView textView = (TextView) findViewById(R.id.tvInfo);
        int intExtra = getIntent().getIntExtra(drivingMode, 0);
        if (intExtra == 0) {
            refreshView(R.id.ivNomal);
            textView.setText(getResources().getString(R.string.lbl_nomal));
        } else if (intExtra == 1) {
            refreshView(R.id.ivXuedi);
            textView.setText(getResources().getString(R.string.lbl_snow_drive));
        } else if (intExtra == 2) {
            refreshView(R.id.ivZhaoze);
            textView.setText(getResources().getString(R.string.lbl_swamp));
        } else if (intExtra == 3) {
            refreshView(R.id.ivShamo);
            textView.setText(getResources().getString(R.string.lbl_desert));
        } else if (intExtra == 4) {
            refreshView(R.id.ivXiepo);
            textView.setText(getResources().getString(R.string.lbl_slope_drive));
        } else if (intExtra == 5) {
            refreshView(R.id.ivLu);
            textView.setText(getResources().getString(R.string.lbl_highway));
        } else if (intExtra == 6) {
            refreshView(R.id.ivYudi);
            textView.setText(getResources().getString(R.string.lbl_rain));
        } else if (intExtra == 7) {
            refreshView(R.id.ivEco);
            textView.setText(getResources().getString(R.string.lbl_eco));
        }
        this.handler.removeCallbacks(this.runnable);
        this.handler.postDelayed(this.runnable, 6000L);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacks(this.runnable);
    }

    private void refreshView(int resId) {
        int[] iArr = {R.id.ivLu, R.id.ivEco, R.id.ivNomal, R.id.ivXuedi, R.id.ivZhaoze, R.id.ivShamo, R.id.ivXiepo, R.id.ivYudi};
        for (int i = 0; i < 8; i++) {
            int i2 = iArr[i];
            DayNightImageButton dayNightImageButton = (DayNightImageButton) findViewById(i2);
            if (dayNightImageButton != null) {
                dayNightImageButton.onBtnSelect(resId == i2);
            }
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mUINumber == 108) {
            ChUIUtil.setDensity(this);
            ChUIUtil.syncCustomDensity(this, super.getResources(), ChUIUtil.mDensity);
        }
        return super.getResources();
    }
}
