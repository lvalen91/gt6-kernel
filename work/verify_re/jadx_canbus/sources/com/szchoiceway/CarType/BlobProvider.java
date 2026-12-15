package com.szchoiceway.CarType;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class BlobProvider {
    private static final String CONTENT_NAME = "content://com.szchoiceway.eventcenter.BlobVarProvider/BlobVar";
    public static final String MAIN_PAGE_LOGO_IMAGE = "MAIN_PAGE_LOGO_IMAGE";
    private ContentResolver mCntResolver;
    private Context mContext;
    private Uri mUri = Uri.parse(CONTENT_NAME);

    public BlobProvider(Context context) {
        this.mContext = context;
        this.mCntResolver = context.getContentResolver();
    }

    public Uri insertRecord(String keyName, byte[] keyValue) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("keyname", keyName);
        contentValues.put("keyvalue", keyValue);
        try {
            return this.mCntResolver.insert(this.mUri, contentValues);
        } catch (Exception unused) {
            return null;
        }
    }

    public byte[] getRecordValue(String str) {
        byte[] bArr;
        String[] strArr = {str};
        Cursor cursor = null;
        blob = null;
        blob = null;
        blob = null;
        byte[] blob = null;
        try {
            Cursor cursorQuery = this.mCntResolver.query(this.mUri, null, "keyname=?", strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0 && cursorQuery.moveToNext()) {
                        blob = cursorQuery.getBlob(cursorQuery.getColumnIndex("keyvalue"));
                    }
                } catch (Exception unused) {
                    bArr = blob;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    return bArr;
                }
            }
            if (cursorQuery == null) {
                return blob;
            }
            cursorQuery.close();
            return blob;
        } catch (Exception unused2) {
            bArr = null;
        }
    }

    public void updateRecord(String keyName, byte[] keyValue) {
        updateRecord(keyName, keyValue, true);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x003d A[Catch: Exception -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0039, blocks: (B:5:0x001c, B:7:0x0022, B:9:0x002c, B:16:0x003d), top: B:25:0x001c }] */
    public void updateRecord(String keyName, byte[] keyValue, boolean insertIfNotRecord) {
        String[] strArr = {keyName};
        Cursor cursor = null;
        try {
            Cursor cursorQuery = this.mCntResolver.query(this.mUri, new String[]{"keyvalue"}, "keyname=?", strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("keyvalue", keyValue);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        } else {
                            cursor = cursorQuery;
                        }
                        this.mCntResolver.update(this.mUri, contentValues, "keyname=?", strArr);
                    } else {
                        if (insertIfNotRecord) {
                            insertRecord(keyName, keyValue);
                        }
                        cursor = cursorQuery;
                    }
                } catch (Exception unused) {
                    cursor = cursorQuery;
                }
            } else {
                if (insertIfNotRecord) {
                    insertRecord(keyName, keyValue);
                }
                cursor = cursorQuery;
            }
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        } catch (Exception unused2) {
        }
        if (cursor != null) {
            cursor.close();
        }
    }

    public boolean checkRecordExist(String keyName) {
        boolean z = false;
        String[] strArr = {keyName};
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.mCntResolver.query(this.mUri, new String[]{"keyvalue"}, "keyname=?", strArr, null);
            boolean z2 = cursorQuery != null && cursorQuery.getCount() > 0;
            if (cursorQuery == null) {
                return z2;
            }
            try {
                cursorQuery.close();
                return z2;
            } catch (Exception unused) {
                z = z2;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return z;
            }
        } catch (Exception unused2) {
        }
    }

    public static byte[] bmpToByteArray(Bitmap bmp, Bitmap.CompressFormat format) {
        if (bmp == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bmp.compress(format, 100, byteArrayOutputStream);
            byteArrayOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }
}
