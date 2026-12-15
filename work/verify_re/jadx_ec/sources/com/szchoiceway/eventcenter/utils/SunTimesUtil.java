package com.szchoiceway.eventcenter.utils;

import android.util.Log;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class SunTimesUtil {
    private static Double Degrad = null;
    private static Double Inv360 = null;
    private static Double Radge = null;
    private static final String TAG = "SunTimesUtil";
    private static Double end;
    private static Double lon;
    private static Double sRA;
    private static Double sdec;
    private static Double sr;
    private static Double start;

    static {
        Double dValueOf = Double.valueOf(0.0d);
        start = dValueOf;
        end = dValueOf;
        sRA = dValueOf;
        sdec = dValueOf;
        sr = dValueOf;
        lon = dValueOf;
        Inv360 = Double.valueOf(0.002777777777777778d);
        Radge = Double.valueOf(57.29577951308232d);
        Degrad = Double.valueOf(0.017453292519943295d);
    }

    public static HashMap<String, String> getSunTimeAtDate(Date date, Double d, Double d2) {
        long jDays_since_2000_Jan_0 = Days_since_2000_Jan_0(date);
        HashMap<String, String> map = new HashMap<>(2);
        try {
            return GetSunTime(jDays_since_2000_Jan_0, d, d2);
        } catch (ParseException e) {
            e.printStackTrace();
            return map;
        }
    }

    public static HashMap<String, String> GetSunTime(long j, Double d, Double d2) throws ParseException {
        SunRiset(j, d, d2, Double.valueOf(-0.5833333333333334d), 1, start, end);
        String strToLocalTime = ToLocalTime(start);
        String strToLocalTime2 = ToLocalTime(end);
        HashMap<String, String> map = new HashMap<>(2);
        map.put("sunRise", strToLocalTime);
        map.put("sunSet", strToLocalTime2);
        return map;
    }

    private static String ToLocalTime(Double d) {
        Log.i(TAG, "ToLocalTime utTime: " + d);
        int iFloor = (int) Math.floor(d.doubleValue());
        Log.i(TAG, "ToLocalTime hour: " + iFloor);
        double dDoubleValue = d.doubleValue() - ((double) iFloor);
        TimeZone timeZone = TimeZone.getDefault();
        String id = timeZone.getID();
        String displayName = timeZone.getDisplayName();
        int rawOffset = timeZone.getRawOffset();
        int i = rawOffset / 3600000;
        boolean zInDaylightTime = timeZone.inDaylightTime(new Date());
        Log.i(TAG, "ToLocalTime timeZoneID: " + id + ", displayName: " + displayName);
        Log.i(TAG, "ToLocalTime rawOffset: " + rawOffset + ", isDst: " + zInDaylightTime + ", offsetHours: " + i);
        int i2 = iFloor + i;
        if (zInDaylightTime) {
            i2++;
        }
        int iFloor2 = (int) Math.floor(dDoubleValue * 60.0d);
        String str = iFloor2 + " ";
        if (iFloor2 < 10) {
            str = "0" + iFloor2;
        }
        return i2 + ":" + str;
    }

    private static void Sunpos(Double d, Double d2, Double d3) {
        Double dRevolution = Revolution(Double.valueOf((d.doubleValue() * 0.9856002585d) + 356.047d));
        Double dValueOf = Double.valueOf((d.doubleValue() * 4.70935E-5d) + 282.9404d);
        Double dValueOf2 = Double.valueOf(0.016709d - (d.doubleValue() * 1.151E-9d));
        Double dValueOf3 = Double.valueOf(dRevolution.doubleValue() + (dValueOf2.doubleValue() * Radge.doubleValue() * Sind(dRevolution).doubleValue() * ((dValueOf2.doubleValue() * Cosd(dRevolution).doubleValue()) + 1.0d)));
        Double dValueOf4 = Double.valueOf(Cosd(dValueOf3).doubleValue() - dValueOf2.doubleValue());
        Double dValueOf5 = Double.valueOf(Math.sqrt(1.0d - (dValueOf2.doubleValue() * dValueOf2.doubleValue())) * Sind(dValueOf3).doubleValue());
        setSr(Double.valueOf(Math.sqrt((dValueOf4.doubleValue() * dValueOf4.doubleValue()) + (dValueOf5.doubleValue() * dValueOf5.doubleValue()))));
        Double dValueOf6 = Double.valueOf(Atan2d(dValueOf5, dValueOf4).doubleValue() + dValueOf.doubleValue());
        setLon(dValueOf6);
        if (dValueOf6.doubleValue() >= 360.0d) {
            setLon(Double.valueOf(dValueOf6.doubleValue() - 360.0d));
        }
    }

    private static void Sun_RA_dec(Double d, Double d2, Double d3, Double d4) {
        Sunpos(d, lon, d4);
        Double dValueOf = Double.valueOf(sr.doubleValue() * Cosd(lon).doubleValue());
        Double dValueOf2 = Double.valueOf(sr.doubleValue() * Sind(lon).doubleValue());
        Double dValueOf3 = Double.valueOf(23.4393d - (d.doubleValue() * 3.563E-7d));
        Double dValueOf4 = Double.valueOf(dValueOf2.doubleValue() * Sind(dValueOf3).doubleValue());
        Double dValueOf5 = Double.valueOf(dValueOf2.doubleValue() * Cosd(dValueOf3).doubleValue());
        setsRA(Atan2d(dValueOf5, dValueOf));
        setSdec(Atan2d(dValueOf4, Double.valueOf(Math.sqrt((dValueOf.doubleValue() * dValueOf.doubleValue()) + (dValueOf5.doubleValue() * dValueOf5.doubleValue())))));
    }

    private static int SunRiset(long j, Double d, Double d2, Double d3, int i, Double d4, Double d5) {
        Double dValueOf;
        int i2;
        Double dValueOf2 = Double.valueOf((j + 0.5d) - (d.doubleValue() / 360.0d));
        Double dRevolution = Revolution(Double.valueOf(GMST0(dValueOf2).doubleValue() + 180.0d + d.doubleValue()));
        Sun_RA_dec(dValueOf2, sRA, sdec, sr);
        Double dValueOf3 = Double.valueOf(12.0d - (Rev180(Double.valueOf(dRevolution.doubleValue() - sRA.doubleValue())).doubleValue() / 15.0d));
        Double dValueOf4 = Double.valueOf(0.2666d / sr.doubleValue());
        if (i != 0) {
            d3 = Double.valueOf(d3.doubleValue() - dValueOf4.doubleValue());
        }
        Double dValueOf5 = Double.valueOf((Sind(d3).doubleValue() - (Sind(d2).doubleValue() * Sind(sdec).doubleValue())) / (Cosd(d2).doubleValue() * Cosd(sdec).doubleValue()));
        if (dValueOf5.doubleValue() >= 1.0d) {
            i2 = -1;
            dValueOf = Double.valueOf(0.0d);
        } else if (dValueOf5.doubleValue() <= -1.0d) {
            i2 = 1;
            dValueOf = Double.valueOf(12.0d);
        } else {
            dValueOf = Double.valueOf(Acosd(dValueOf5).doubleValue() / 15.0d);
            i2 = 0;
        }
        setStart(Double.valueOf(dValueOf3.doubleValue() - dValueOf.doubleValue()));
        setEnd(Double.valueOf(dValueOf3.doubleValue() + dValueOf.doubleValue()));
        return i2;
    }

    private static long Days_since_2000_Jan_0(Date date) {
        long time;
        try {
            time = date.getTime() - new SimpleDateFormat("yyyy-MM-dd").parse("2000-01-01").getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            time = 0;
        }
        return (((time / 1000) / 60) / 60) / 24;
    }

    private static Double Revolution(Double d) {
        return Double.valueOf(d.doubleValue() - (Math.floor(d.doubleValue() * Inv360.doubleValue()) * 360.0d));
    }

    private static Double Rev180(Double d) {
        return Double.valueOf(d.doubleValue() - (Math.floor((d.doubleValue() * Inv360.doubleValue()) + 0.5d) * 360.0d));
    }

    private static Double GMST0(Double d) {
        return Revolution(Double.valueOf((d.doubleValue() * 0.985647352d) + 818.9874d));
    }

    private static Double Sind(Double d) {
        return Double.valueOf(Math.sin(d.doubleValue() * Degrad.doubleValue()));
    }

    private static Double Cosd(Double d) {
        return Double.valueOf(Math.cos(d.doubleValue() * Degrad.doubleValue()));
    }

    private static Double Acosd(Double d) {
        return Double.valueOf(Radge.doubleValue() * Math.acos(d.doubleValue()));
    }

    private static Double Atan2d(Double d, Double d2) {
        return Double.valueOf(Radge.doubleValue() * Math.atan2(d.doubleValue(), d2.doubleValue()));
    }

    public static Double getStart() {
        return start;
    }

    public static void setStart(Double d) {
        start = d;
    }

    public static Double getsRA() {
        return sRA;
    }

    public static void setsRA(Double d) {
        sRA = d;
    }

    public static Double getSdec() {
        return sdec;
    }

    public static void setSdec(Double d) {
        sdec = d;
    }

    public static Double getSr() {
        return sr;
    }

    public static void setSr(Double d) {
        sr = d;
    }

    public static Double getLon() {
        return lon;
    }

    public static void setLon(Double d) {
        lon = d;
    }

    public static Double getEnd() {
        return end;
    }

    public static void setEnd(Double d) {
        end = d;
    }
}
