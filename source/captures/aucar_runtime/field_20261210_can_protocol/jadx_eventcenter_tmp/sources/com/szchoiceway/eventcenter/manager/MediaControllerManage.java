package com.szchoiceway.eventcenter.manager;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.RemoteControlClient;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.szchoiceway.eventcenter.EventService;

/* JADX INFO: loaded from: classes.dex */
public class MediaControllerManage {
    private static final String TAG = "MediaControllerManage";
    private static MediaControllerManage instance;
    private EventService mContext;
    private View mMediaManageView;
    private MediaSession mSession = null;
    private ComponentName mbCN;
    private MediaController mediaController;
    private CustomMediaButtonReceiver wireControlReceiver;

    public MediaControllerManage(EventService eventService) {
        this.mContext = eventService;
        registerMediaBtnReceiver();
    }

    public static MediaControllerManage getInstance(EventService eventService) {
        if (instance == null) {
            synchronized (MediaControllerManage.class) {
                if (instance == null) {
                    instance = new MediaControllerManage(eventService);
                }
            }
        }
        return instance;
    }

    private void initMediaBtnReceiverConst() {
        if (this.mbCN == null) {
            this.mbCN = new ComponentName(this.mContext.getPackageName(), CustomMediaButtonReceiver.class.getName());
        }
        if (this.wireControlReceiver == null) {
            this.wireControlReceiver = new CustomMediaButtonReceiver();
        }
    }

    public void registerMediaBtnReceiver() {
        initMediaBtnReceiverConst();
        if (Build.VERSION.SDK_INT >= 21) {
            if (this.mSession == null) {
                this.mSession = new MediaSession(this.mContext, TAG);
            }
            this.mSession.setCallback(new MediaSession.Callback() { // from class: com.szchoiceway.eventcenter.manager.MediaControllerManage.1
                @Override // android.media.session.MediaSession.Callback
                public boolean onMediaButtonEvent(Intent intent) {
                    Log.i(MediaControllerManage.TAG, "onMediaButtonEvent mediaButtonIntent: " + intent);
                    MediaControllerManage.this.wireControlReceiver.onReceive(MediaControllerManage.this.mContext, intent);
                    return true;
                }
            });
            this.mSession.setFlags(3);
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setComponent(new ComponentName(this.mContext, (Class<?>) CustomMediaButtonReceiver.class));
            this.mSession.setMediaButtonReceiver(PendingIntent.getBroadcast(this.mContext.getApplicationContext(), 0, intent, 201326592));
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setUsage(1).setContentType(2);
            this.mSession.setPlaybackToLocal(builder.build());
            this.mSession.setActive(true);
            this.mSession.setPlaybackState(new PlaybackState.Builder().setActions(1590L).setState(3, 0L, 1.0f, SystemClock.elapsedRealtime()).build());
        }
        this.mediaController = new MediaController(this.mContext, this.mSession.getSessionToken());
        AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
        audioManager.registerMediaButtonEventReceiver(this.mbCN);
        Log.i(TAG, "registerMediaBtnReceiver: ");
        Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent2.setComponent(this.mbCN);
        RemoteControlClient remoteControlClient = new RemoteControlClient(PendingIntent.getBroadcast(this.mContext, 0, intent2, 201326592));
        audioManager.registerRemoteControlClient(remoteControlClient);
        remoteControlClient.setTransportControlFlags(669);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_BUTTON");
        intentFilter.setPriority(10000);
        this.mContext.registerReceiver(this.wireControlReceiver, intentFilter);
        Intent intent3 = new Intent("android.intent.action.MEDIA_BUTTON");
        intent3.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, 79));
        this.mContext.sendBroadcast(intent3);
    }
}
