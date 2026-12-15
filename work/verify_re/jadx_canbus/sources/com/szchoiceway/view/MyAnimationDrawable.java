package com.szchoiceway.view;

import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MyAnimationDrawable extends AnimationDrawable {
    Handler mAnimationHandler;

    public abstract void onAnimationFinish();

    public abstract void onAnimationStart();

    public MyAnimationDrawable(AnimationDrawable aniDrawable) {
        if (aniDrawable == null) {
            return;
        }
        for (int i = 0; i < aniDrawable.getNumberOfFrames(); i++) {
            addFrame(aniDrawable.getFrame(i), aniDrawable.getDuration(i));
        }
    }

    @Override // android.graphics.drawable.AnimationDrawable, android.graphics.drawable.Animatable
    public void start() {
        super.start();
        Handler handler = new Handler();
        this.mAnimationHandler = handler;
        handler.post(new Runnable() { // from class: com.szchoiceway.view.MyAnimationDrawable.1
            @Override // java.lang.Runnable
            public void run() {
                MyAnimationDrawable.this.onAnimationStart();
            }
        });
        this.mAnimationHandler.postDelayed(new Runnable() { // from class: com.szchoiceway.view.MyAnimationDrawable.2
            @Override // java.lang.Runnable
            public void run() {
                MyAnimationDrawable.this.onAnimationFinish();
            }
        }, getTotalDuration());
    }

    public long getTotalDuration() {
        int duration = 0;
        for (int i = 0; i < getNumberOfFrames(); i++) {
            duration += getDuration(i);
        }
        return duration;
    }
}
