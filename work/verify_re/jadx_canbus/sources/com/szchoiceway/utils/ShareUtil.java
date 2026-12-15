package com.szchoiceway.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class ShareUtil {
    public static final String CANBUS_VERION_NAME = "canbus_VerionName";
    public static final String CAN_BENTLEY_TIRE_MODEL0_NAME = "Can_Bentley_Tire_Model0_Name";
    public static final String CAN_BENTLEY_TIRE_MODEL1_NAME = "Can_Bentley_Tire_Model1_Name";
    public static final String CAN_BENTLEY_TIRE_MODEL2_NAME = "Can_Bentley_Tire_Model2_Name";
    public static final String CAN_BENTLEY_TIRE_MODEL3_NAME = "Can_Bentley_Tire_Model3_Name";
    public static final String CAN_BENTLEY_TIRE_MODEL4_NAME = "Can_Bentley_Tire_Model4_Name";
    public static final String CAN_BENTLEY_TIRE_MODEL5_NAME = "Can_Bentley_Tire_Model5_Name";
    public static final String CAN_BENTLEY_TIRE_MODEL6_NAME = "Can_Bentley_Tire_Model6_Name";
    public static final String CAN_BENTLEY_TIRE_MODEL7_NAME = "Can_Bentley_Tire_Model7_Name";
    public static final String CAN_BENTLEY_TIRE_MODEL8_NAME = "Can_Bentley_Tire_Model8_Name";
    public static final String CAN_BENTLEY_TIRE_MODEL9_NAME = "Can_Bentley_Tire_Model9_Name";
    private static SharedPreferences.Editor editor;
    private static SharedPreferences sharedPreferences;

    public static void init(Context context) {
        if (sharedPreferences == null) {
            sharedPreferences = context.getSharedPreferences("data", 0);
        }
        if (editor == null) {
            editor = sharedPreferences.edit();
        }
    }

    public static void init(Context context, String fileName) {
        SharedPreferences sharedPreferences2;
        if (sharedPreferences == null) {
            synchronized (ShareUtil.class) {
                if (sharedPreferences == null) {
                    sharedPreferences = context.getSharedPreferences(fileName, 0);
                }
            }
        }
        if (editor == null) {
            synchronized (ShareUtil.class) {
                if (editor == null && (sharedPreferences2 = sharedPreferences) != null) {
                    editor = sharedPreferences2.edit();
                }
            }
        }
    }

    public static void clearData() {
        editor.clear().commit();
    }

    public static void clearData(Context context, String fileName) {
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(fileName, 0);
        sharedPreferences = sharedPreferences2;
        sharedPreferences2.edit().clear().commit();
    }

    public static void putString(String key, String value) {
        editor.putString(key, value);
        editor.commit();
    }

    public static String getString(String key, String defult) {
        return sharedPreferences.getString(key, defult);
    }

    public static String getString(String key) {
        return sharedPreferences.getString(key, "");
    }

    public static void putInt(String key, int value) {
        editor.putInt(key, value);
        editor.commit();
    }

    public static int getInt(String key) {
        return sharedPreferences.getInt(key, 0);
    }

    public static boolean getBoolean(String key) {
        return getBoolean(key, false);
    }

    public static boolean getBoolean(String key, boolean defult) {
        return sharedPreferences.getBoolean(key, defult);
    }

    public static void putBoolean(String key, boolean value) {
        editor.putBoolean(key, value);
        editor.commit();
    }

    public static void putLong(String key, long value) {
        editor.putLong(key, value);
        editor.commit();
    }

    public static long getLong(String key) {
        return sharedPreferences.getLong(key, 0L);
    }
}
