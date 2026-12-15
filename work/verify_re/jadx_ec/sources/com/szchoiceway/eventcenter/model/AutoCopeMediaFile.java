package com.szchoiceway.eventcenter.model;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.CountDownTimer;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.utils.CopyUtils;
import com.szchoiceway.eventcenter.utils.MediaUtils;
import com.szchoiceway.eventcenter.utils.ThreadUtil;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: loaded from: classes.dex */
public class AutoCopeMediaFile {
    private static final String TAG = "AutoCopeMediaFile";
    private DownTimer downTimer;
    private AlertDialog.Builder mAlertDialog;
    private final Context mContext;
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.eventcenter.model.AutoCopeMediaFile.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            Toast.makeText(AutoCopeMediaFile.this.mContext, AutoCopeMediaFile.this.mContext.getString(R.string.lbl_Automatic_import_media_files) + " " + AutoCopeMediaFile.this.mContext.getString(R.string.lbl_Import_complete), 1).show();
        }
    };
    private File[] mListFiles;
    private AlertDialog showAlertDialog;
    private TextView tvTime;

    static /* synthetic */ void lambda$showAlertDialog$1(DialogInterface dialogInterface, int i) {
    }

    public AutoCopeMediaFile(Context context, String str) {
        Log.i(TAG, "AutoPullConfig: path = " + str);
        this.mContext = context;
        File file = new File(str + "/ZXW_Media");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            this.mListFiles = fileArrListFiles;
            int length = fileArrListFiles.length;
            Log.i(TAG, "AutoCopeMediaFile:  fileSize = " + length);
            if (length > 0) {
                showAlertDialog(context);
            }
        }
    }

    private void showAlertDialog(Context context) {
        this.mAlertDialog = new AlertDialog.Builder(context);
        TextView textView = new TextView(context);
        this.tvTime = textView;
        textView.setTextSize(24.0f);
        this.tvTime.setPadding(20, 20, 20, 20);
        this.mAlertDialog.setView(this.tvTime);
        this.mAlertDialog.setTitle(this.mContext.getString(R.string.lbl_Automatic_import_media_files));
        this.mAlertDialog.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.model.AutoCopeMediaFile$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m21x233ba1ae(dialogInterface, i);
            }
        });
        this.mAlertDialog.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.eventcenter.model.AutoCopeMediaFile$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AutoCopeMediaFile.lambda$showAlertDialog$1(dialogInterface, i);
            }
        });
        this.mAlertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.szchoiceway.eventcenter.model.AutoCopeMediaFile$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.m22x3db104b0(dialogInterface);
            }
        });
        AlertDialog alertDialogCreate = this.mAlertDialog.create();
        this.showAlertDialog = alertDialogCreate;
        alertDialogCreate.getWindow().setType(2026);
        this.showAlertDialog.show();
        DownTimer downTimer = new DownTimer();
        this.downTimer = downTimer;
        downTimer.start();
    }

    /* JADX INFO: renamed from: lambda$showAlertDialog$0$com-szchoiceway-eventcenter-model-AutoCopeMediaFile, reason: not valid java name */
    public /* synthetic */ void m21x233ba1ae(DialogInterface dialogInterface, int i) {
        autoUpdate();
    }

    /* JADX INFO: renamed from: lambda$showAlertDialog$2$com-szchoiceway-eventcenter-model-AutoCopeMediaFile, reason: not valid java name */
    public /* synthetic */ void m22x3db104b0(DialogInterface dialogInterface) {
        DownTimer downTimer = this.downTimer;
        if (downTimer != null) {
            downTimer.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void autoUpdate() {
        String path = Environment.getExternalStorageDirectory().getPath();
        Log.i(TAG, "autoUpdate: path = " + path);
        final File file = new File(path + "/Music");
        if (!file.exists()) {
            file.mkdirs();
        }
        final File file2 = new File(path + "/Movies");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File[] fileArr = this.mListFiles;
        if (fileArr != null) {
            final int length = fileArr.length;
            final AtomicInteger atomicInteger = new AtomicInteger();
            Context context = this.mContext;
            Toast.makeText(context, context.getString(R.string.lbl_Start_Import), 1).show();
            for (final File file3 : this.mListFiles) {
                ThreadUtil.runInThread(new Runnable() { // from class: com.szchoiceway.eventcenter.model.AutoCopeMediaFile$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f$0.m20x7f1bd49c(file3, file, file2, atomicInteger, length);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: lambda$autoUpdate$3$com-szchoiceway-eventcenter-model-AutoCopeMediaFile, reason: not valid java name */
    public /* synthetic */ void m20x7f1bd49c(File file, File file2, File file3, AtomicInteger atomicInteger, int i) throws Throwable {
        String name = file.getName();
        Log.i(TAG, "autoUpdate: name = " + name);
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf != -1 && !file.isDirectory()) {
            int iMatch = MediaUtils.match(name.substring(iLastIndexOf));
            Log.i(TAG, "autoUpdate: type = " + iMatch);
            if (iMatch == 0) {
                CopyUtils.copyFile(file, file2 + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
            } else if (iMatch == 1) {
                CopyUtils.copyFile(file, file3 + InternalZipConstants.ZIP_FILE_SEPARATOR + name);
            }
        }
        atomicInteger.getAndIncrement();
        if (atomicInteger.get() == i) {
            this.mHandler.sendEmptyMessage(0);
        }
    }

    private class DownTimer extends CountDownTimer {
        private DownTimer() {
            super(30000L, 500L);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            if (AutoCopeMediaFile.this.tvTime != null) {
                AutoCopeMediaFile.this.tvTime.setText(AutoCopeMediaFile.this.mContext.getString(R.string.lbl_auto_update_tip).replace("|time|", (j / 1000) + ""));
            }
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Log.i(AutoCopeMediaFile.TAG, "onFinish: ");
            if (AutoCopeMediaFile.this.showAlertDialog != null) {
                AutoCopeMediaFile.this.showAlertDialog.dismiss();
            }
            AutoCopeMediaFile.this.autoUpdate();
        }
    }
}
