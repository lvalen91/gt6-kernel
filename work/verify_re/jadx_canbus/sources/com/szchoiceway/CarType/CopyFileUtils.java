package com.szchoiceway.CarType;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class CopyFileUtils {
    private Context mContext;
    private String mFromPath;
    private int mProcess = -1;
    private CopyTask mTask;
    private String mToPath;

    public void startCopy(String fromPath, String toPath) {
        if (this.mProcess >= 0) {
            return;
        }
        this.mProcess = 0;
        this.mFromPath = fromPath;
        this.mToPath = toPath;
        CopyTask copyTask = new CopyTask();
        this.mTask = copyTask;
        copyTask.execute(new Void[0]);
    }

    public int getProcess() {
        return this.mProcess;
    }

    class CopyTask extends AsyncTask<Void, Integer, Void> {
        private long currentFilesLength;
        private long filesLength;
        private InputStream is;
        private OutputStream os;

        CopyTask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... params) {
            try {
                this.filesLength = getFileSizes(new File(CopyFileUtils.this.mFromPath));
            } catch (Exception e) {
                e.printStackTrace();
            }
            copy(CopyFileUtils.this.mFromPath, CopyFileUtils.this.mToPath);
            return null;
        }

        private long getFileSize(File file) throws Exception {
            if (file.exists()) {
                return new FileInputStream(file).available();
            }
            file.createNewFile();
            Log.e("获取文件大小", "文件不存在!");
            return 0L;
        }

        private long getFileSizes(File f) throws Exception {
            long fileSize;
            File[] fileArrListFiles = f.listFiles();
            long j = 0;
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    fileSize = getFileSizes(fileArrListFiles[i]);
                } else {
                    fileSize = getFileSize(fileArrListFiles[i]);
                }
                j += fileSize;
            }
            return j;
        }

        private void copy(String fromFile, String toFile) {
            File file = new File(fromFile);
            File file2 = new File(toFile);
            if (file.exists()) {
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                File[] fileArrListFiles = file.listFiles();
                for (int i = 0; i < fileArrListFiles.length; i++) {
                    if (fileArrListFiles[i].isDirectory()) {
                        copy(fileArrListFiles[i].getPath() + "/", toFile + fileArrListFiles[i].getName() + "/");
                    } else {
                        copyFile(fileArrListFiles[i].getPath(), toFile + fileArrListFiles[i].getName());
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:49:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:64:? A[SYNTHETIC] */
        private void copyFile(String fromFile, String toFile) {
            OutputStream outputStream;
            InputStream inputStream;
            try {
                try {
                    try {
                        this.is = new FileInputStream(fromFile);
                        this.os = new FileOutputStream(toFile);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = this.is.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            this.os.write(bArr, 0, i);
                            this.os.flush();
                            long j = this.currentFilesLength + ((long) i);
                            this.currentFilesLength = j;
                            CopyFileUtils.this.mProcess = (int) ((j * 100) / this.filesLength);
                            outputStream = this.os;
                            if (outputStream != null) {
                                try {
                                    outputStream.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            inputStream = this.is;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                    throw th;
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                    throw th;
                                }
                            }
                            throw th;
                        }
                        OutputStream outputStream2 = this.os;
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        InputStream inputStream2 = this.is;
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        OutputStream outputStream3 = this.os;
                        if (outputStream3 != null) {
                            try {
                                outputStream3.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        InputStream inputStream3 = this.is;
                        if (inputStream3 != null) {
                            inputStream3.close();
                        }
                    }
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            } catch (Throwable th) {
                outputStream = this.os;
                if (outputStream != null) {
                    outputStream.close();
                }
                inputStream = this.is;
                if (inputStream != null) {
                    inputStream.close();
                    throw th;
                }
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onProgressUpdate(Integer... values) {
            super.onProgressUpdate((Object[]) values);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            CopyFileUtils.this.mProcess = -1;
        }
    }

    public static void deleteFileRecursive(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile() || file.list().length == 0) {
            file.delete();
        } else {
            for (File file2 : file.listFiles()) {
                deleteFileRecursive(file2);
                file2.delete();
            }
        }
        file.delete();
    }
}
