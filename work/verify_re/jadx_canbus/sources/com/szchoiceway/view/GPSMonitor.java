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

/* JADX INFO: loaded from: classes2.dex */
public abstract class GPSMonitor {
    private static final int MSG_REFRESH_COMPASS = 0;
    protected static final String TAG = "GPSMonitor";
    private static final int maxSatellites = 12;
    private GpsStatus gpsStatus;
    private Location location;
    private LocationManager locationManager;
    private float mAltitude = 0.0f;
    private float mCurrentDegree = 360.0f;
    private float mSpeed = 0.0f;
    private float mLongitude = 0.0f;
    private float mLatitude = 0.0f;
    private float mGPSTimer = 0.0f;
    private float mBearing = 360.0f;
    private final LocationListener locationListener = new LocationListener() { // from class: com.szchoiceway.view.GPSMonitor.1
        @Override // android.location.LocationListener
        public void onProviderEnabled(String provider) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String provider, int status, Bundle extras) {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String provider) {
            Log.d(GPSMonitor.TAG, "onProviderDisabled");
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            GPSMonitor.this.updateToNewLocation(location);
        }
    };
    private final GpsStatus.Listener statusListener = new GpsStatus.Listener() { // from class: com.szchoiceway.view.GPSMonitor.2
        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int event) {
            if (GPSMonitor.this.locationManager != null && event == 4) {
                try {
                    GPSMonitor gPSMonitor = GPSMonitor.this;
                    gPSMonitor.gpsStatus = gPSMonitor.locationManager.getGpsStatus(null);
                } catch (Exception e) {
                    Log.e(GPSMonitor.TAG, e.toString());
                }
            }
        }
    };
    private final GpsStatus.NmeaListener nmeaListener = new GpsStatus.NmeaListener() { // from class: com.szchoiceway.view.GPSMonitor.3
        @Override // android.location.GpsStatus.NmeaListener
        public void onNmeaReceived(long timestamp, String nmea) {
            if (nmea.contains("GNRMC")) {
                String[] strArrSplit = nmea.split(",");
                Message messageObtainMessage = GPSMonitor.this.mHandler.obtainMessage();
                if (strArrSplit.length <= 8 || strArrSplit[8].isEmpty()) {
                    return;
                }
                messageObtainMessage.obj = strArrSplit[8];
                messageObtainMessage.what = 0;
                GPSMonitor.this.mHandler.sendMessage(messageObtainMessage);
                Log.i(GPSMonitor.TAG, "Gpsbear 方向=" + strArrSplit[8]);
            }
        }
    };
    private final OnNmeaMessageListener onNmeaListener = new OnNmeaMessageListener() { // from class: com.szchoiceway.view.GPSMonitor.4
        @Override // android.location.OnNmeaMessageListener
        public void onNmeaMessage(String nmea, long timestamp) {
            if (nmea.contains("GNRMC")) {
                String[] strArrSplit = nmea.split(",");
                Message messageObtainMessage = GPSMonitor.this.mHandler.obtainMessage();
                if (strArrSplit.length <= 8 || strArrSplit[8].isEmpty()) {
                    return;
                }
                messageObtainMessage.obj = strArrSplit[8];
                messageObtainMessage.what = 0;
                GPSMonitor.this.mHandler.sendMessage(messageObtainMessage);
                Log.i(GPSMonitor.TAG, "Gpsbear 方向=" + strArrSplit[8]);
            }
        }
    };
    private Handler mHandler = new Handler() { // from class: com.szchoiceway.view.GPSMonitor.5
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 0) {
                return;
            }
            try {
                GPSMonitor.this.mCurrentDegree = Float.valueOf((String) msg.obj).floatValue();
                GPSMonitor gPSMonitor = GPSMonitor.this;
                gPSMonitor.setCurrentDegree(gPSMonitor.mCurrentDegree);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    };

    public static int getMaxSatellites() {
        return 12;
    }

    public abstract void setCurAltitude(float Altitude);

    public abstract void setCurLatitude(float Latitude);

    public abstract void setCurLongitude(float Longitude);

    public abstract void setCurrentDegree(float degree);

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
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        this.locationManager = locationManager;
        locationManager.isProviderEnabled("gps");
        getLocation();
    }

    public void releaseGPSResource() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(null);
        }
        LocationManager locationManager = this.locationManager;
        if (locationManager != null) {
            locationManager.removeUpdates(this.locationListener);
            this.locationManager.removeNmeaListener(this.onNmeaListener);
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
        this.locationManager.requestLocationUpdates("gps", 1500L, 0.0f, this.locationListener);
        this.locationManager.addNmeaListener(this.onNmeaListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateToNewLocation(Location location) {
        if (location != null) {
            this.mBearing = location.getBearing();
            this.mLatitude = (float) location.getLatitude();
            this.mLongitude = (float) location.getLongitude();
            this.mSpeed = location.getSpeed() * 3.7f;
            float altitude = (float) location.getAltitude();
            this.mAltitude = altitude;
            setCurAltitude(altitude);
            setCurLatitude(this.mLatitude);
            setCurLongitude(this.mLongitude);
        }
    }
}
