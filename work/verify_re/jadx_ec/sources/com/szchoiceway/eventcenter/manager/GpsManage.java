package com.szchoiceway.eventcenter.manager;

import android.location.Criteria;
import android.location.GnssStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.SunTimesUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class GpsManage {
    public static final int GPS_SPEED_RANGE = 30;
    private static final String TAG = "GpsManage";
    private static GpsManage instance;
    private final LocationListener locationListener;
    private LocationManager locationManager;
    private EventService mContext;
    private GnssStatus mGnssStatus;
    private final GnssStatus.Callback mGnssStatusCallback;
    private Handler mHandler;
    double mLatitude;
    private LocationChangeListener mListener;
    double mLongitude;
    private boolean mPosition;
    private final float[] mRcRl;
    private final Runnable mRunnable;
    protected SysProviderOpt mSysProviderOpt;

    public interface LocationChangeListener {
        void onLocationChange(Location location);

        void onSatelliteStatusChanged(GnssStatus gnssStatus);

        void onStatusChanged(boolean z);
    }

    public static GpsManage getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (GpsManage.class) {
                if (instance == null) {
                    instance = new GpsManage(eventService);
                }
            }
        }
        return instance;
    }

    public GpsManage(EventService eventService) {
        this.mSysProviderOpt = null;
        this.mPosition = false;
        this.mLongitude = 0.0d;
        this.mLatitude = 0.0d;
        this.mRcRl = new float[]{7.0f, 19.0f};
        this.mRunnable = new Runnable() { // from class: com.szchoiceway.eventcenter.manager.GpsManage.1
            @Override // java.lang.Runnable
            public void run() {
                boolean z = false;
                if (GpsManage.this.mGnssStatus != null) {
                    for (int i = 0; i < GpsManage.this.mGnssStatus.getSatelliteCount(); i++) {
                        if (GpsManage.this.mGnssStatus.usedInFix(i)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (GpsManage.this.mPosition != z) {
                    GpsManage.this.mListener.onStatusChanged(z);
                    GpsManage.this.mPosition = z;
                }
                GpsManage.this.startTimer();
            }
        };
        this.locationListener = new LocationListener() { // from class: com.szchoiceway.eventcenter.manager.GpsManage.2
            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i, Bundle bundle) {
                Log.i(GpsManage.TAG, "onStatusChanged: status = " + i);
                if (i == 2) {
                    Log.d(GpsManage.TAG, "onStatusChanged.AVAILABLE");
                } else if (i == 0) {
                    Log.d(GpsManage.TAG, "onStatusChanged.OUT_OF_SERVICE");
                } else if (i == 1) {
                    Log.d(GpsManage.TAG, "onStatusChanged.TEMPORARILY_UNAVAILABLE");
                }
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
                Log.d(GpsManage.TAG, "onProviderEnabled");
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
                Log.d(GpsManage.TAG, "onProviderDisabled");
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                GpsManage.this.updateToNewLocation(location);
            }
        };
        this.mGnssStatusCallback = new GnssStatus.Callback() { // from class: com.szchoiceway.eventcenter.manager.GpsManage.3
            @Override // android.location.GnssStatus.Callback
            public void onFirstFix(int i) {
            }

            @Override // android.location.GnssStatus.Callback
            public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                GpsManage.this.mGnssStatus = gnssStatus;
                if (GpsManage.this.mListener != null) {
                    GpsManage.this.mListener.onSatelliteStatusChanged(gnssStatus);
                }
            }

            @Override // android.location.GnssStatus.Callback
            public void onStarted() {
                Log.i(GpsManage.TAG, "onStarted: ");
            }

            @Override // android.location.GnssStatus.Callback
            public void onStopped() {
                Log.i(GpsManage.TAG, "onStopped: ");
            }
        };
        this.mContext = eventService;
    }

    public GpsManage(EventService eventService, Handler handler) {
        this.mSysProviderOpt = null;
        this.mPosition = false;
        this.mLongitude = 0.0d;
        this.mLatitude = 0.0d;
        float[] fArr = {7.0f, 19.0f};
        this.mRcRl = fArr;
        this.mRunnable = new Runnable() { // from class: com.szchoiceway.eventcenter.manager.GpsManage.1
            @Override // java.lang.Runnable
            public void run() {
                boolean z = false;
                if (GpsManage.this.mGnssStatus != null) {
                    for (int i = 0; i < GpsManage.this.mGnssStatus.getSatelliteCount(); i++) {
                        if (GpsManage.this.mGnssStatus.usedInFix(i)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (GpsManage.this.mPosition != z) {
                    GpsManage.this.mListener.onStatusChanged(z);
                    GpsManage.this.mPosition = z;
                }
                GpsManage.this.startTimer();
            }
        };
        this.locationListener = new LocationListener() { // from class: com.szchoiceway.eventcenter.manager.GpsManage.2
            @Override // android.location.LocationListener
            public void onStatusChanged(String str, int i, Bundle bundle) {
                Log.i(GpsManage.TAG, "onStatusChanged: status = " + i);
                if (i == 2) {
                    Log.d(GpsManage.TAG, "onStatusChanged.AVAILABLE");
                } else if (i == 0) {
                    Log.d(GpsManage.TAG, "onStatusChanged.OUT_OF_SERVICE");
                } else if (i == 1) {
                    Log.d(GpsManage.TAG, "onStatusChanged.TEMPORARILY_UNAVAILABLE");
                }
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(String str) {
                Log.d(GpsManage.TAG, "onProviderEnabled");
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(String str) {
                Log.d(GpsManage.TAG, "onProviderDisabled");
            }

            @Override // android.location.LocationListener
            public void onLocationChanged(Location location) {
                GpsManage.this.updateToNewLocation(location);
            }
        };
        this.mGnssStatusCallback = new GnssStatus.Callback() { // from class: com.szchoiceway.eventcenter.manager.GpsManage.3
            @Override // android.location.GnssStatus.Callback
            public void onFirstFix(int i) {
            }

            @Override // android.location.GnssStatus.Callback
            public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                GpsManage.this.mGnssStatus = gnssStatus;
                if (GpsManage.this.mListener != null) {
                    GpsManage.this.mListener.onSatelliteStatusChanged(gnssStatus);
                }
            }

            @Override // android.location.GnssStatus.Callback
            public void onStarted() {
                Log.i(GpsManage.TAG, "onStarted: ");
            }

            @Override // android.location.GnssStatus.Callback
            public void onStopped() {
                Log.i(GpsManage.TAG, "onStopped: ");
            }
        };
        this.mContext = eventService;
        this.mHandler = handler;
        SysProviderOpt sysProviderOpt = eventService.getSysProviderOpt();
        this.mSysProviderOpt = sysProviderOpt;
        String[] strArrSplit = sysProviderOpt.getRecordValue(SysProviderOpt.SYS_RCRL_VALUE_KEY, "7,19").split(",");
        try {
            fArr[0] = Float.parseFloat(strArrSplit[0]);
            fArr[1] = Float.parseFloat(strArrSplit[1]);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Log.i(TAG, "GpsManage: rc值 = " + this.mRcRl[0] + ", rl值 = " + this.mRcRl[1]);
        initGPS();
    }

    public void initGPS() {
        Log.i(TAG, "initGPS: ");
        this.locationManager = (LocationManager) this.mContext.getSystemService("location");
        getLocation();
        startTimer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimer() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mRunnable);
            this.mHandler.postDelayed(this.mRunnable, 3000L);
        }
    }

    private void stopTimer() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mRunnable);
        }
    }

    public void reset() {
        stopTimer();
        this.mPosition = false;
        startTimer();
    }

    private void stopGPSLocListener() {
        LocationManager locationManager = this.locationManager;
        if (locationManager != null) {
            locationManager.removeUpdates(this.locationListener);
            this.locationManager.unregisterGnssStatusCallback(this.mGnssStatusCallback);
            this.locationManager = null;
        }
    }

    private void getLocation() {
        try {
            Log.i(TAG, "getLocation: ");
            Criteria criteria = new Criteria();
            criteria.setAccuracy(1);
            criteria.setAltitudeRequired(true);
            criteria.setBearingRequired(true);
            criteria.setCostAllowed(true);
            criteria.setPowerRequirement(1);
            criteria.setSpeedRequired(true);
            this.locationManager.getBestProvider(criteria, true);
            updateToNewLocation(this.locationManager.getLastKnownLocation("gps"));
            this.locationManager.requestLocationUpdates("gps", 1000L, 0.0f, this.locationListener);
            this.locationManager.registerGnssStatusCallback(this.mGnssStatusCallback, new Handler(Looper.getMainLooper()));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateToNewLocation(Location location) {
        if (location != null) {
            location.getSpeed();
            location.getAltitude();
            handlerRcRlEvent(location.getTime(), location.getLongitude(), location.getLatitude());
            LocationChangeListener locationChangeListener = this.mListener;
            if (locationChangeListener != null) {
                locationChangeListener.onLocationChange(location);
            }
        }
    }

    private void handlerRcRlEvent(long j, double d, double d2) {
        if (Math.abs(this.mLatitude - d2) > 0.8999999761581421d || Math.abs(this.mLongitude - d) > 0.8999999761581421d) {
            try {
                Log.i(TAG, "handlerRcRlEvent: positionChange...time = " + new SimpleDateFormat("yyyyMMdd", Locale.CHINESE).format(new Date(j)) + ", lon = " + d + ",lat = " + d2);
                HashMap<String, String> sunTimeAtDate = SunTimesUtil.getSunTimeAtDate(new Date(j), Double.valueOf(d), Double.valueOf(d2));
                String str = sunTimeAtDate.get("sunRise");
                String str2 = sunTimeAtDate.get("sunSet");
                Log.i(TAG, "handlerRcRlEvent: 日出时间：" + str + ",日落时间：" + str2);
                if (str.contains(":")) {
                    String[] strArrSplit = str.split(":");
                    this.mRcRl[0] = Integer.parseInt(strArrSplit[0].trim()) + (Integer.parseInt((strArrSplit[1].startsWith("0") ? strArrSplit[1].replaceFirst("0", "") : strArrSplit[1]).trim()) / 60.0f);
                }
                if (str2.contains(":")) {
                    String[] strArrSplit2 = str2.split(":");
                    this.mRcRl[1] = Integer.parseInt(strArrSplit2[0].trim()) + (Integer.parseInt((strArrSplit2[1].startsWith("0") ? strArrSplit2[1].replaceFirst("0", "") : strArrSplit2[1]).trim()) / 60.0f);
                }
                Log.i(TAG, "handlerRcRlEvent: 日出时间值：" + this.mRcRl[0] + ",日落时间值：" + this.mRcRl[1]);
                this.mSysProviderOpt.updateRecord(SysProviderOpt.SYS_RCRL_VALUE_KEY, this.mRcRl[0] + "," + this.mRcRl[1]);
                this.mLongitude = d;
                this.mLatitude = d2;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public float[] getRcRl() {
        return this.mRcRl;
    }

    public void unInitGps() {
        stopTimer();
        this.mPosition = false;
    }

    public void setLocationChangeListener(LocationChangeListener locationChangeListener) {
        this.mListener = locationChangeListener;
    }
}
