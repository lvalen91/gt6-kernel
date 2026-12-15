package com.szchoiceway.eventcenter;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class CarFactoryUtils {
    public static final String LOGO_PATH = "/dev/block/by-name/privdata2";
    private static final String TAG = "CarFactoryUtils";

    public static Bitmap getCarBootLogoBitmap(String str) {
        Bitmap bitmapDecodeStream = null;
        try {
            new File(str).exists();
            FileInputStream fileInputStream = new FileInputStream(str);
            bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
            fileInputStream.close();
            return bitmapDecodeStream;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return bitmapDecodeStream;
        } catch (IOException e2) {
            e2.printStackTrace();
            return bitmapDecodeStream;
        }
    }

    public static void saveLogoFile(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * 3;
        int i2 = ((width % 4) + i) * height;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(LOGO_PATH, "rw");
            randomAccessFile.seek(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            writeWord(randomAccessFile, 19778);
            writeDword(randomAccessFile, i2 + 54);
            writeWord(randomAccessFile, 0);
            writeWord(randomAccessFile, 0);
            writeDword(randomAccessFile, 54L);
            writeDword(randomAccessFile, 40L);
            writeLong(randomAccessFile, width);
            writeLong(randomAccessFile, height);
            writeWord(randomAccessFile, 1);
            writeWord(randomAccessFile, 24);
            writeDword(randomAccessFile, 0L);
            writeDword(randomAccessFile, 0L);
            writeLong(randomAccessFile, 0L);
            writeLong(randomAccessFile, 0L);
            writeDword(randomAccessFile, 0L);
            writeDword(randomAccessFile, 0L);
            byte[] bArr = new byte[i2];
            int i3 = i + (width % 4);
            int i4 = height - 1;
            int i5 = 0;
            while (i5 < height) {
                int i6 = 0;
                int i7 = 0;
                while (i6 < width) {
                    int pixel = bitmap.getPixel(i6, i5);
                    int i8 = (i4 * i3) + i7;
                    bArr[i8] = (byte) Color.blue(pixel);
                    bArr[i8 + 1] = (byte) Color.green(pixel);
                    bArr[i8 + 2] = (byte) Color.red(pixel);
                    i6++;
                    i7 += 3;
                }
                i5++;
                i4--;
            }
            randomAccessFile.write(bArr);
            randomAccessFile.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private static void writeWord(RandomAccessFile randomAccessFile, int i) throws IOException {
        randomAccessFile.write(new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255)});
    }

    private static void writeDword(RandomAccessFile randomAccessFile, long j) throws IOException {
        randomAccessFile.write(new byte[]{(byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)});
    }

    private static void writeLong(RandomAccessFile randomAccessFile, long j) throws IOException {
        randomAccessFile.write(new byte[]{(byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)});
    }

    public static Bitmap resizeImage(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static Bitmap rotateImage(Bitmap bitmap, float f) {
        if (bitmap == null) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setScale(bitmap.getWidth(), bitmap.getHeight());
        matrix.setRotate(f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }
}
