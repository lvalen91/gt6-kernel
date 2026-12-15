package com.szchoiceway.view;

import android.content.Context;
import android.location.Criteria;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.OnNmeaMessageListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import java.sql.Date;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GPSMonitor_siyi {
    private static final int MSG_REFRESH_COMPASS = 0;
    protected static final String TAG = "GPSMonitor";
    private static final int maxSatellites = 12;
    private GpsStatus gpsStatus;
    private Location location;
    private LocationManager locationManager;
    private Context mContext;
    private float mAltitude = 0.0f;
    private float mSpeed = 0.0f;
    private float mLongitude = 0.0f;
    private float mLatitude = 0.0f;
    private float mGPSTimer = 0.0f;
    private float mBearing = 360.0f;
    private float mLongitudeOld = 0.0f;
    private float mLatitudeOld = 0.0f;
    private float mAltitudeOld = 0.0f;
    private float mSpeedOld = 0.0f;
    private String[] mNeedPermission = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
    private final LocationListener locationListener = new LocationListener() { // from class: com.szchoiceway.view.GPSMonitor_siyi.2
        @Override // android.location.LocationListener
        public void onProviderEnabled(String provider) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String provider, int status, Bundle extras) {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String provider) {
            Log.d(GPSMonitor_siyi.TAG, "onProviderDisabled");
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            GPSMonitor_siyi.this.updateToNewLocation(location);
        }
    };
    private final GpsStatus.Listener statusListener = new GpsStatus.Listener() { // from class: com.szchoiceway.view.GPSMonitor_siyi.3
        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int event) {
            if (GPSMonitor_siyi.this.locationManager != null && event == 4) {
                try {
                    GPSMonitor_siyi gPSMonitor_siyi = GPSMonitor_siyi.this;
                    gPSMonitor_siyi.gpsStatus = gPSMonitor_siyi.locationManager.getGpsStatus(null);
                } catch (Exception e) {
                    Log.e(GPSMonitor_siyi.TAG, e.toString());
                }
            }
        }
    };
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.view.GPSMonitor_siyi.4
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            GPSMonitor_siyi.this.mBearing = Float.valueOf((String) msg.obj).floatValue();
            GPSMonitor_siyi gPSMonitor_siyi = GPSMonitor_siyi.this;
            gPSMonitor_siyi.setGpsBear(gPSMonitor_siyi.mBearing);
        }
    };

    public static int getMaxSatellites() {
        return 12;
    }

    public abstract void setGpsAltitude(float Altitude);

    public abstract void setGpsBear(float Bear);

    public abstract void setGpsSpeed(float Speed);

    public abstract void setGpslatitude(float latitude);

    public abstract void setGpslongitude(float longitude);

    public GpsStatus getGpsStatus() {
        return this.gpsStatus;
    }

    public float getmAltitude() {
        return this.mAltitude;
    }

    public float getmSpeed() {
        return this.mSpeed;
    }

    public float getmLongitude() {
        return this.mLongitude;
    }

    public float getmLatitude() {
        return this.mLatitude;
    }

    public float getmGPSTimer() {
        return this.mGPSTimer;
    }

    public float getmBearing() {
        return this.mBearing;
    }

    public void GPSMonitor(Context context) {
        this.mContext = context;
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        this.locationManager = locationManager;
        locationManager.isProviderEnabled("gps");
        getLocation();
    }

    public void releaseGPSResource() {
        LocationManager locationManager = this.locationManager;
        if (locationManager != null) {
            locationManager.removeUpdates(this.locationListener);
            this.locationManager.removeGpsStatusListener(this.statusListener);
            this.locationManager = null;
        }
    }

    private void getLocation() {
        Criteria criteria = new Criteria();
        criteria.setAccuracy(1);
        criteria.setAltitudeRequired(true);
        criteria.setBearingRequired(true);
        criteria.setCostAllowed(true);
        criteria.setPowerRequirement(1);
        criteria.setSpeedRequired(true);
        this.locationManager.getBestProvider(criteria, true);
        Location lastKnownLocation = this.locationManager.getLastKnownLocation("gps");
        this.location = lastKnownLocation;
        updateToNewLocation(lastKnownLocation);
        this.locationManager.requestLocationUpdates("gps", 2000L, 0.0f, this.locationListener);
        if (ActivityCompat.checkSelfPermission(this.mContext, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            return;
        }
        this.locationManager.addNmeaListener(new OnNmeaMessageListener() { // from class: com.szchoiceway.view.GPSMonitor_siyi.1
            @Override // android.location.OnNmeaMessageListener
            public void onNmeaMessage(String message, long timestamp) {
                if (message.contains("GNRMC")) {
                    String[] strArrSplit = message.split(",");
                    if (strArrSplit.length <= 8 || strArrSplit[8].isEmpty()) {
                        return;
                    }
                    Message message2 = new Message();
                    message2.obj = strArrSplit[8];
                    message2.what = 0;
                    GPSMonitor_siyi.this.mHandler.sendMessage(message2);
                    Log.i("GPGGA2", "方向=" + strArrSplit[8]);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateToNewLocation(Location location) {
        if (location != null) {
            this.mLatitude = (float) location.getLatitude();
            this.mLongitude = (float) location.getLongitude();
            this.mSpeed = location.getSpeed() * 3.7f;
            new Date(location.getTime());
            new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            this.mAltitude = (float) location.getAltitude();
            float f = this.mLongitude;
            this.mLongitudeOld = f;
            setGpslongitude(f);
            float f2 = this.mLatitude;
            this.mLatitudeOld = f2;
            setGpslatitude(f2);
            float f3 = this.mAltitude;
            this.mAltitudeOld = f3;
            setGpsAltitude(f3);
            float f4 = this.mSpeedOld;
            float f5 = this.mSpeed;
            if (f4 != f5) {
                this.mSpeedOld = f5;
                setGpsSpeed(f5);
            }
        }
    }
}
