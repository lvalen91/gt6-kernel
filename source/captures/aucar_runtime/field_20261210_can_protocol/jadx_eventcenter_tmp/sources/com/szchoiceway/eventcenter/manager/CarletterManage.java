package com.szchoiceway.eventcenter.manager;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.carletter.CarletterInterface;

/* JADX INFO: loaded from: classes.dex */
public class CarletterManage {
    private static final String TAG = "CarletterManage";
    private Callback mCallBack;
    private EventService mContext;
    private boolean mNightMode;
    private SettingsObserver mSettingsObserver;
    private int musicVolume = 0;
    private int callVolume = 0;
    private int systemVolume = 0;
    private int alarmVolume = 1;
    private int mConnectMode = 0;
    private int mConnectState = 0;
    private int mRunningState = -1;
    private int mMediaState = 0;
    private int mRecorderState = 0;
    private int mTelephoneState = 0;
    private final CarletterInterface letterInstance = CarletterInterface.getInstance();

    public interface Callback {
        void onCarletterConnectStateChanged(int i);

        void onCarletterMediaStateChanged(int i);

        void onCarletterTelephoneStateChanged(int i);
    }

    public class SettingsObserver extends ContentObserver {
        private Context mContext;

        public SettingsObserver(Context context, Handler handler) {
            super(handler);
            this.mContext = context;
        }

        public void observer() {
            ContentResolver contentResolver = this.mContext.getContentResolver();
            contentResolver.registerContentObserver(Settings.System.getUriFor(CarletterInterface.CL_CARLETTER_CONNECT_MODE), false, this);
            contentResolver.registerContentObserver(Settings.System.getUriFor(CarletterInterface.CL_CARLETTER_CONNECT_STATE), false, this);
            contentResolver.registerContentObserver(Settings.System.getUriFor(CarletterInterface.CL_CARLETTER_RUNNING_STATE), false, this);
            contentResolver.registerContentObserver(Settings.System.getUriFor(CarletterInterface.CL_CARLETTER_MEDIA_STATE), false, this);
            contentResolver.registerContentObserver(Settings.System.getUriFor(CarletterInterface.CL_CARLETTER_RECORDER_STATE), false, this);
            contentResolver.registerContentObserver(Settings.System.getUriFor(CarletterInterface.CL_CARLETTER_TELEPHONE_STATE), false, this);
        }

        public void onCarletterConnectModeChanged(int i) {
            Log.i(CarletterManage.TAG, "onCarletterConnectModeChanged mode: " + i);
        }

        public void onCarletterConnectStateChanged(int i) {
            Log.i(CarletterManage.TAG, "onCarletterConnectStateChanged mode: " + i);
            if (CarletterManage.this.mCallBack != null) {
                CarletterManage.this.mCallBack.onCarletterConnectStateChanged(i);
            }
        }

        public void onCarletterMediaStateChanged(int i) {
            Log.i(CarletterManage.TAG, "onCarletterMediaStateChanged status: " + i);
            if (CarletterManage.this.mCallBack != null) {
                CarletterManage.this.mCallBack.onCarletterMediaStateChanged(i);
            }
        }

        public void onCarletterRecorderStateChanged(int i) {
        }

        public void onCarletterRunningStateChanged(int i) {
            Log.d(CarletterManage.TAG, "onCarletterRunningStateChanged mode = " + i);
        }

        public void onCarletterTelephoneStateChanged(int i) {
            Log.d(CarletterManage.TAG, "telephoneStateChange sate = " + i);
            if (CarletterManage.this.mCallBack != null) {
                CarletterManage.this.mCallBack.onCarletterTelephoneStateChanged(i);
            }
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            Log.d("SettingsObserver", "selfChange = " + z);
            int i = Settings.System.getInt(this.mContext.getContentResolver(), CarletterInterface.CL_CARLETTER_CONNECT_MODE, 0);
            if (CarletterManage.this.mConnectMode != i) {
                CarletterManage.this.mConnectMode = i;
                Log.d(CarletterManage.TAG, "mConnectMode = " + CarletterManage.this.mConnectMode);
                onCarletterConnectModeChanged(CarletterManage.this.mConnectMode);
            }
            int i2 = Settings.System.getInt(this.mContext.getContentResolver(), CarletterInterface.CL_CARLETTER_CONNECT_STATE, 0);
            if (CarletterManage.this.mConnectState != i2) {
                CarletterManage.this.mConnectState = i2;
                onCarletterConnectStateChanged(CarletterManage.this.mConnectState);
            }
            int i3 = Settings.System.getInt(this.mContext.getContentResolver(), CarletterInterface.CL_CARLETTER_RUNNING_STATE, 0);
            if (CarletterManage.this.mRunningState != i3) {
                CarletterManage.this.mRunningState = i3;
                onCarletterRunningStateChanged(CarletterManage.this.mRunningState);
            }
            int i4 = Settings.System.getInt(this.mContext.getContentResolver(), CarletterInterface.CL_CARLETTER_MEDIA_STATE, 0);
            if (CarletterManage.this.mMediaState != i4) {
                CarletterManage.this.mMediaState = i4;
                onCarletterMediaStateChanged(CarletterManage.this.mMediaState);
            }
            int i5 = Settings.System.getInt(this.mContext.getContentResolver(), CarletterInterface.CL_CARLETTER_RECORDER_STATE, 0);
            if (CarletterManage.this.mRecorderState != i5) {
                CarletterManage.this.mRecorderState = i5;
                onCarletterRecorderStateChanged(CarletterManage.this.mRecorderState);
            }
            int i6 = Settings.System.getInt(this.mContext.getContentResolver(), CarletterInterface.CL_CARLETTER_TELEPHONE_STATE, 0);
            Log.d(CarletterManage.TAG, "mTelephoneState value = " + i6);
            if (CarletterManage.this.mTelephoneState != i6) {
                CarletterManage.this.mTelephoneState = i6;
                onCarletterTelephoneStateChanged(CarletterManage.this.mTelephoneState);
            }
        }
    }

    public CarletterManage(EventService eventService) {
        this.mContext = eventService;
        SettingsObserver settingsObserver = new SettingsObserver(this.mContext.getApplicationContext(), null);
        this.mSettingsObserver = settingsObserver;
        settingsObserver.observer();
    }

    public int getLetterConnectMode() {
        return this.mConnectMode;
    }

    public int getLetterConnectState() {
        return this.mConnectState;
    }

    public int getLetterMediaSatte() {
        return this.mMediaState;
    }

    public int getLetterRecorderState() {
        return this.mRecorderState;
    }

    public int getLetterRunningState() {
        return this.mRunningState;
    }

    public int getLetterTelephoneState() {
        return this.mTelephoneState;
    }

    public void sendAccState(int i) {
        CarletterInterface carletterInterface = this.letterInstance;
        if (carletterInterface != null) {
            carletterInterface.sendAccState(this.mContext.getApplicationContext(), i);
        }
    }

    public void sendLetterKeyCode(int i) {
        Log.d(TAG, "sendLetterKeyCode " + i);
        if (i == 87) {
            i = CarletterInterface.KEYCODE_MEDIA_NEXT;
        } else if (i == 88) {
            i = CarletterInterface.KEYCODE_MEDIA_PREV;
        } else if (i == 85) {
            i = CarletterInterface.KEYCODE_MEDIA_TOGGLE_PLAY_PAUSE;
        } else if (i == 5) {
            i = 512;
        } else if (i == 6) {
            i = 513;
        }
        CarletterInterface carletterInterface = this.letterInstance;
        if (carletterInterface != null) {
            carletterInterface.linkControl(this.mContext.getApplicationContext(), i);
        }
    }

    public void sendNightMode(int i) {
        CarletterInterface carletterInterface = this.letterInstance;
        if (carletterInterface != null) {
            carletterInterface.sendNightMode(this.mContext.getApplicationContext(), i);
        }
    }

    public void setCallBack(Callback callback) {
        this.mCallBack = callback;
    }
}
