package com.szchoiceway.canbus.DaZhong;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.Service;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import android.widget.DatePicker;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class TimeService extends Service {
    private static final String TAG = "TimeService";
    private int dayOfMonth;
    private int hourOfDay;
    private int isecond;
    public CanApp mApp;
    private int minute;
    private int monthOfYear;
    private int year;
    public static stGolf7TimerInfo m_Golf7TimerInfo = new stGolf7TimerInfo();
    private static int HEAD_CHAR0 = 90;
    private static int HEAD_CHAR1 = EventUtils.CARTYPE_LKSS_ES240;
    private static boolean bGolf7Enable = false;
    private SysProviderOpt mProvider = null;
    private int mAirSupplierID = 0;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.mApp = (CanApp) getApplication();
        SysProviderOpt provider = ((CanApp) getApplication()).getProvider();
        this.mProvider = provider;
        this.mAirSupplierID = 0;
        int recordInteger = provider.getRecordInteger("Sys_camry_air_Supplier_id", 0);
        this.mAirSupplierID = recordInteger;
        if (recordInteger == 9) {
            bGolf7Enable = true;
        }
        showpicker();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        m_Golf7TimerInfo = (stGolf7TimerInfo) intent.getExtras().getSerializable("timeInfo");
        return super.onStartCommand(intent, flags, startId);
    }

    public void showpicker() {
        final Calendar calendar = Calendar.getInstance();
        this.year = calendar.get(1);
        this.monthOfYear = calendar.get(2);
        this.dayOfMonth = calendar.get(5);
        this.hourOfDay = calendar.get(11);
        this.minute = calendar.get(12);
        this.isecond = calendar.get(13);
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (getResources().getConfiguration().uiMode & 48) == 32 ? 2 : 3, new DatePickerDialog.OnDateSetListener() { // from class: com.szchoiceway.canbus.DaZhong.TimeService.1
            @Override // android.app.DatePickerDialog.OnDateSetListener
            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                Log.i(TimeService.TAG, "日期：" + year + "-" + (monthOfYear + 1) + "-" + dayOfMonth);
                calendar.set(11, TimeService.this.hourOfDay);
                calendar.set(12, TimeService.this.minute);
                calendar.set(1, year);
                calendar.set(2, monthOfYear);
                calendar.set(5, dayOfMonth);
                long timeInMillis = calendar.getTimeInMillis();
                if (timeInMillis / 1000 < 2147483647L) {
                    SystemClock.setCurrentTimeMillis(timeInMillis);
                }
            }
        }, this.year, this.monthOfYear, this.dayOfMonth);
        setSysWndInTopState(datePickerDialog, new int[0]);
        datePickerDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.szchoiceway.canbus.DaZhong.TimeService.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                TimeService.this.stopService(new Intent(TimeService.this, (Class<?>) TimeService.class));
            }
        });
        datePickerDialog.show();
    }

    public void setSysWndInTopState(Dialog v, int... extraParams) {
        Window window = v.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setGravity(17);
        attributes.type = 2003;
        window.setAttributes(attributes);
    }

    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        byte[] bArr = new byte[czData.length + 2];
        byte b = 0;
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        try {
            CanApp canApp = this.mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void sendVWCanData(byte[] bydata) {
        int length = bydata.length + 4;
        byte[] bArr = new byte[length];
        bArr[0] = (byte) HEAD_CHAR0;
        bArr[1] = (byte) HEAD_CHAR1;
        bArr[2] = (byte) (bydata.length - 1);
        byte b = bArr[2];
        for (int i = 0; i < bydata.length; i++) {
            bArr[i + 3] = bydata[i];
            b = (byte) (b + bydata[i]);
        }
        bArr[length - 1] = (byte) ((b & 255) - 1);
        Log.i(TAG, "sendVWCanData: " + EventUtils.bytesToHexString(bArr));
        try {
            CanApp canApp = this.mApp;
            if (canApp == null || canApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
}
