package com.szchoiceway.eventcenter.utils;

import android.content.Context;
import android.os.AsyncTask;
import android.os.storage.StorageManager;
import android.os.storage.VolumeInfo;
import android.util.Log;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StorageUtils {
    private static final String TAG = "StorageUtils";

    public static void StorageUnMount(Context context) {
        List<VolumeInfo> volumes = ((StorageManager) context.getSystemService(StorageManager.class)).getVolumes();
        Collections.sort(volumes, VolumeInfo.getDescriptionComparator());
        for (VolumeInfo volumeInfo : volumes) {
            Log.i(TAG, "StorageUnMount: vol.getType() = " + volumeInfo.getType());
            if (volumeInfo.getType() == 1) {
                volumeInfo.getState();
            } else if (volumeInfo.getType() == 0 || volumeInfo.getType() == 5) {
                new UnmountTask(context, volumeInfo).execute(new Void[0]);
            }
        }
    }

    public static class UnmountTask extends AsyncTask<Void, Void, Exception> {
        private final Context mContext;
        private final String mDescription;
        private final StorageManager mStorageManager;
        private final String mVolumeId;

        public UnmountTask(Context context, VolumeInfo volumeInfo) {
            Context applicationContext = context.getApplicationContext();
            this.mContext = applicationContext;
            StorageManager storageManager = (StorageManager) applicationContext.getSystemService(StorageManager.class);
            this.mStorageManager = storageManager;
            this.mVolumeId = volumeInfo.getId();
            this.mDescription = storageManager.getBestVolumeDescription(volumeInfo);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Exception doInBackground(Void... voidArr) {
            try {
                this.mStorageManager.unmount(this.mVolumeId);
                return null;
            } catch (Exception e) {
                return e;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Exception exc) {
            if (exc == null) {
                Log.e(StorageUtils.TAG, "Success to unmount " + this.mVolumeId, exc);
            } else {
                Log.e(StorageUtils.TAG, "Failed to unmount " + this.mVolumeId, exc);
            }
        }
    }

    public static boolean getStorageUSBStatus(Context context) {
        List<VolumeInfo> volumes = ((StorageManager) context.getSystemService(StorageManager.class)).getVolumes();
        Collections.sort(volumes, VolumeInfo.getDescriptionComparator());
        for (VolumeInfo volumeInfo : volumes) {
            if (volumeInfo.getType() == 1) {
                volumeInfo.getState();
            } else if (volumeInfo.getType() == 0 && volumeInfo.isMountedReadable()) {
                return true;
            }
        }
        return false;
    }
}
