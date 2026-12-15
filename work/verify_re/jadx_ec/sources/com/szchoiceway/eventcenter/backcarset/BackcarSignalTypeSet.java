package com.szchoiceway.eventcenter.backcarset;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import com.szchoiceway.camera.CamerasSignalDetection;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class BackcarSignalTypeSet extends ItemBase implements View.OnClickListener {
    private static final String TAG = "BackcarSignalTypeSet";
    Context mContext;
    View mItemView;
    SysProviderOpt mProvider;

    @Override // com.szchoiceway.eventcenter.backcarset.ItemBase
    public View getSetView(Context context) {
        this.mContext = context;
        this.mItemView = LayoutInflater.from(context).inflate(R.layout.backcar_signal_type_item, (ViewGroup) null);
        this.mProvider = ((EventService) this.mContext).getSysProviderOpt();
        init();
        return this.mItemView;
    }

    private void init() {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
        int[] iArr = {R.id.chkAuto, R.id.chkNtsc, R.id.chkPal, R.id.chk720P_25HZ, R.id.chk1080P_25HZ, R.id.chk720P_60HZ, R.id.chk1080P_30HZ, R.id.chk720P_30HZ, R.id.chkPal_60, R.id.chkAHD_720P_50HZ, R.id.chkTVI_720P_25HZ, R.id.chkTVI_720P_30HZ, R.id.chkTVI_1080P_25HZ, R.id.chkTVI_1080P_30HZ};
        for (int i = 0; i < 14; i++) {
            CheckBox checkBox = (CheckBox) this.mItemView.findViewById(iArr[i]);
            if (checkBox != null) {
                checkBox.setOnClickListener(this);
                if (recordInteger < 14) {
                    if (recordInteger == i) {
                        checkBox.setChecked(true);
                    } else {
                        checkBox.setChecked(false);
                    }
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        int i = 1;
        if (view instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) view;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (view.getId()) {
            case R.id.chk1080P_25HZ /* 1879638199 */:
                i = 4;
                break;
            case R.id.chk1080P_30HZ /* 1879638200 */:
                i = 6;
                break;
            case R.id.chk720P_25HZ /* 1879638201 */:
                i = 3;
                break;
            case R.id.chk720P_30HZ /* 1879638202 */:
                i = 7;
                break;
            case R.id.chk720P_60HZ /* 1879638203 */:
                i = 5;
                break;
            case R.id.chkAHD_720P_50HZ /* 1879638204 */:
                i = 9;
                break;
            case R.id.chkAuto /* 1879638205 */:
            case R.id.chkCameraMirrorOff /* 1879638206 */:
            case R.id.chkCameraMirrorOn /* 1879638207 */:
            case R.id.chkOpenBluetooth /* 1879638209 */:
            case R.id.chkSpeed30 /* 1879638212 */:
            case R.id.chkSpeed50 /* 1879638213 */:
            case R.id.chkSpeed80 /* 1879638214 */:
            case R.id.chkSpeedClose /* 1879638215 */:
            default:
                i = 0;
                break;
            case R.id.chkNtsc /* 1879638208 */:
                break;
            case R.id.chkPal /* 1879638210 */:
                i = 2;
                break;
            case R.id.chkPal_60 /* 1879638211 */:
                i = 8;
                break;
            case R.id.chkTVI_1080P_25HZ /* 1879638216 */:
                i = 12;
                break;
            case R.id.chkTVI_1080P_30HZ /* 1879638217 */:
                i = 13;
                break;
            case R.id.chkTVI_720P_25HZ /* 1879638218 */:
                i = 10;
                break;
            case R.id.chkTVI_720P_30HZ /* 1879638219 */:
                i = 11;
                break;
        }
        this.mProvider.updateRecord(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, i + "");
        refresh();
    }

    public void refresh() throws Throwable {
        int recordInteger = this.mProvider.getRecordInteger(SysProviderOpt.SYS_BACKCAR_VIDEO_TYPE, 0);
        int[] iArr = {R.id.chkAuto, R.id.chkNtsc, R.id.chkPal, R.id.chk720P_25HZ, R.id.chk1080P_25HZ, R.id.chk720P_60HZ, R.id.chk1080P_30HZ, R.id.chk720P_30HZ, R.id.chkPal_60, R.id.chkAHD_720P_50HZ, R.id.chkTVI_720P_25HZ, R.id.chkTVI_720P_30HZ, R.id.chkTVI_1080P_25HZ, R.id.chkTVI_1080P_30HZ};
        for (int i = 0; i < 14; i++) {
            CheckBox checkBox = (CheckBox) this.mItemView.findViewById(iArr[i]);
            if (checkBox != null && recordInteger < 14) {
                if (recordInteger == i) {
                    checkBox.setChecked(true);
                } else {
                    checkBox.setChecked(false);
                }
            }
        }
        setSignalState("v" + recordInteger);
    }

    /* JADX INFO: Removed unreachable split cross block B:48:0x008c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.FileOutputStream] */
    private void setSignalState(String str) throws Throwable {
        Log.i(TAG, "setSignalState = " + str);
        File file = new File(CamerasSignalDetection.PATH_PR2000);
        if (file.exists()) {
            ?? r0 = 0;
            FileOutputStream fileOutputStream = null;
            FileOutputStream fileOutputStream2 = null;
            FileOutputStream fileOutputStream3 = null;
            r0 = 0;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream4 = new FileOutputStream(file);
                        try {
                            String strValueOf = String.valueOf(str);
                            String str2 = "write status = " + strValueOf;
                            Log.d(TAG, str2);
                            fileOutputStream4.write(strValueOf.getBytes());
                            fileOutputStream4.close();
                            r0 = str2;
                        } catch (FileNotFoundException e) {
                            e = e;
                            fileOutputStream = fileOutputStream4;
                            e.printStackTrace();
                            r0 = fileOutputStream;
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                                r0 = fileOutputStream;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStream2 = fileOutputStream4;
                            e.printStackTrace();
                            r0 = fileOutputStream2;
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                                r0 = fileOutputStream2;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream3 = fileOutputStream4;
                            e.printStackTrace();
                            r0 = fileOutputStream3;
                            if (fileOutputStream3 != null) {
                                fileOutputStream3.close();
                                r0 = fileOutputStream3;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r0 = fileOutputStream4;
                            if (r0 != 0) {
                                try {
                                    r0.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e5) {
                    e = e5;
                } catch (IOException e6) {
                    e = e6;
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (IOException e8) {
                e8.printStackTrace();
            }
        }
    }
}
