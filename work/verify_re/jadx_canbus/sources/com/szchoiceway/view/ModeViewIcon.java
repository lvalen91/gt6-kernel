package com.szchoiceway.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ModeViewIcon extends AppCompatImageView implements View.OnClickListener {
    public static final int SRC_AUX = 40;
    public static final int SRC_BT = 6;
    public static final int SRC_BTMUSIC = 7;
    public static final int SRC_CMMB = 8;
    public static final int SRC_DVD = 2;
    public static final int SRC_MOVIE = 10;
    public static final int SRC_MUSIC = 11;
    public static final int SRC_RADIO = 1;
    public static final int SRC_TV = 9;
    public static final int SRC_USB = 3;
    private Drawable mAuxIcon;
    private Drawable mBTIcon;
    private int mCurrentMode;
    private Drawable mDefaultIcon;
    private Drawable mMusicIcon;
    private Drawable mRadioIcon;
    private Drawable mVideoIcon;

    public ModeViewIcon(Context context) {
        super(context);
        this.mRadioIcon = null;
        this.mVideoIcon = null;
        this.mMusicIcon = null;
        this.mBTIcon = null;
        this.mAuxIcon = null;
        this.mDefaultIcon = null;
        this.mCurrentMode = 0;
    }

    public ModeViewIcon(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mRadioIcon = null;
        this.mVideoIcon = null;
        this.mMusicIcon = null;
        this.mBTIcon = null;
        this.mAuxIcon = null;
        this.mDefaultIcon = null;
        this.mCurrentMode = 0;
        init(context, attrs);
    }

    public ModeViewIcon(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mRadioIcon = null;
        this.mVideoIcon = null;
        this.mMusicIcon = null;
        this.mBTIcon = null;
        this.mAuxIcon = null;
        this.mDefaultIcon = null;
        this.mCurrentMode = 0;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.mode_type);
        this.mRadioIcon = typedArrayObtainStyledAttributes.getDrawable(4);
        this.mMusicIcon = typedArrayObtainStyledAttributes.getDrawable(3);
        this.mVideoIcon = typedArrayObtainStyledAttributes.getDrawable(2);
        this.mBTIcon = typedArrayObtainStyledAttributes.getDrawable(1);
        this.mAuxIcon = typedArrayObtainStyledAttributes.getDrawable(0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, com.android.internal.R.styleable.View);
        this.mDefaultIcon = typedArrayObtainStyledAttributes2.getDrawable(13);
        typedArrayObtainStyledAttributes2.recycle();
        setOnClickListener(this);
    }

    public void refreshView(int mode) {
        this.mCurrentMode = mode;
        if (mode == 1) {
            Drawable drawable = this.mRadioIcon;
            if (drawable == null) {
                setBackground(this.mDefaultIcon);
                return;
            } else {
                setBackground(drawable);
                return;
            }
        }
        if (mode == 40) {
            Drawable drawable2 = this.mAuxIcon;
            if (drawable2 == null) {
                setBackground(this.mDefaultIcon);
                return;
            } else {
                setBackground(drawable2);
                return;
            }
        }
        if (mode == 6 || mode == 7) {
            Drawable drawable3 = this.mBTIcon;
            if (drawable3 == null) {
                setBackground(this.mDefaultIcon);
                return;
            } else {
                setBackground(drawable3);
                return;
            }
        }
        if (mode == 10) {
            Drawable drawable4 = this.mVideoIcon;
            if (drawable4 == null) {
                setBackground(this.mDefaultIcon);
                return;
            } else {
                setBackground(drawable4);
                return;
            }
        }
        if (mode == 11) {
            Drawable drawable5 = this.mMusicIcon;
            if (drawable5 == null) {
                setBackground(this.mDefaultIcon);
                return;
            } else {
                setBackground(drawable5);
                return;
            }
        }
        setBackground(this.mDefaultIcon);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        int i = this.mCurrentMode;
        if (i <= 0 || i > 40) {
            return;
        }
        Intent intent = new Intent(EventUtils.ACTION_CHANGE_MODE_EVENT);
        intent.putExtra(EventUtils.ACTION_MODE_DATA, this.mCurrentMode);
        this.mContext.sendBroadcast(intent);
    }
}
