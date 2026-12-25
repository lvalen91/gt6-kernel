package com.szchoiceway.eventcenter.floatingwindow;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Handler;
import android.os.UserHandle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SocketUtils;
import com.szchoiceway.eventcenter.base.BaseWindow;

/* JADX INFO: loaded from: classes.dex */
public class CustomStatusbar extends BaseWindow implements View.OnTouchListener, View.OnClickListener {
    private static final String TAG = "CustomStatusbar";
    public static final long time = 6000;

    public CustomStatusbar(Context context) {
        super(context);
        setAutoHide(true);
        setTime(time);
        this.mLayoutParams.type = 2017;
        this.mLayoutParams.width = -1;
        this.mLayoutParams.height = -2;
        this.mLayoutParams.gravity = 49;
        this.mLayoutParams.windowAnimations = R.style.sec_up;
        initCustomerView();
        Log.i(TAG, "*****CustomStatusbar******");
    }

    private void initCustomerView() {
        ImageButton imageButton;
        ImageButton imageButton2;
        ImageButton imageButton3;
        ImageButton imageButton4;
        ImageButton imageButton5;
        ImageButton imageButton6;
        ImageButton imageButton7;
        ImageButton imageButton8;
        View viewFindViewById;
        ImageView imageView;
        ImageButton imageButton9;
        ImageButton imageButton10;
        ImageButton imageButton11;
        if (this.remouteContext == null || this.mBaseView == null) {
            return;
        }
        Resources resources = this.remouteContext.getResources();
        String[] strArr = {"ibtscreenshot", SocketUtils.VIEW_BUTTON_HOME, "btnShowApp", "btnUp", "btnDown", "btnTask", "btnWifiStatus", "btnAirplanemode", "btnBTStatus", "btnCast", "btnHotspot", "btnBlackScreen", "btnDataroaming"};
        int identifier = resources.getIdentifier(strArr[0], "id", "com.szchoiceway.customerui");
        int identifier2 = resources.getIdentifier(strArr[1], "id", "com.szchoiceway.customerui");
        int identifier3 = resources.getIdentifier(strArr[2], "id", "com.szchoiceway.customerui");
        int identifier4 = resources.getIdentifier(strArr[3], "id", "com.szchoiceway.customerui");
        int identifier5 = resources.getIdentifier(strArr[4], "id", "com.szchoiceway.customerui");
        int identifier6 = resources.getIdentifier(strArr[5], "id", "com.szchoiceway.customerui");
        int identifier7 = resources.getIdentifier(strArr[6], "id", "com.szchoiceway.customerui");
        int identifier8 = resources.getIdentifier(strArr[7], "id", "com.szchoiceway.customerui");
        int identifier9 = resources.getIdentifier(strArr[8], "id", "com.szchoiceway.customerui");
        int identifier10 = resources.getIdentifier(strArr[9], "id", "com.szchoiceway.customerui");
        int identifier11 = resources.getIdentifier(strArr[10], "id", "com.szchoiceway.customerui");
        int identifier12 = resources.getIdentifier(strArr[11], "id", "com.szchoiceway.customerui");
        int identifier13 = resources.getIdentifier(strArr[12], "id", "com.szchoiceway.customerui");
        if (identifier != 0 && (imageButton11 = (ImageButton) this.mBaseView.findViewById(identifier)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageButton11);
            imageButton11.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Log.i(CustomStatusbar.TAG, "hideView:mView == false");
                    CustomStatusbar.this.hideView();
                }
            });
        }
        if (identifier2 != 0 && (imageButton10 = (ImageButton) this.mBaseView.findViewById(identifier2)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageButton10);
            imageButton10.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Log.i(CustomStatusbar.TAG, "hideView:mView == false");
                    CustomStatusbar.this.hideView();
                }
            });
        }
        if (identifier6 != 0 && (imageButton9 = (ImageButton) this.mBaseView.findViewById(identifier6)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageButton9);
            imageButton9.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Log.i(CustomStatusbar.TAG, "hideView:mView == false");
                    CustomStatusbar.this.hideView();
                }
            });
            imageButton9.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.4
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    new Intent();
                    CustomStatusbar.this.mContext.sendBroadcastAsUser(new Intent(EventUtils.ACTION_SPLITSCREEN), UserHandle.ALL);
                    CustomStatusbar.this.hideView();
                    return false;
                }
            });
        }
        if (identifier3 != 0) {
            ImageButton imageButton12 = (ImageButton) this.mBaseView.findViewById(identifier3);
            Log.i(TAG, "initCustomerView:mView== " + imageButton12);
            if (imageButton12 != null) {
                imageButton12.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        Log.i(CustomStatusbar.TAG, "hideView:mView == false");
                        CustomStatusbar.this.hideView();
                    }
                });
            }
        }
        if (identifier4 != 0 && (imageView = (ImageView) this.mBaseView.findViewById(identifier4)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageView);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Log.i(CustomStatusbar.TAG, "hideView:mView == false");
                    CustomStatusbar.this.hideView();
                }
            });
        }
        if (identifier5 != 0 && (viewFindViewById = this.mBaseView.findViewById(identifier5)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + viewFindViewById);
            viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.7
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    CustomStatusbar.this.showView();
                    return false;
                }
            });
        }
        new Handler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.8
            @Override // java.lang.Runnable
            public void run() {
            }
        }, 500L);
        if (identifier7 != 0 && (imageButton8 = (ImageButton) this.mBaseView.findViewById(identifier7)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageButton8);
            imageButton8.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.9
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    new Handler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CustomStatusbar.this.hideView();
                        }
                    }, 500L);
                    return false;
                }
            });
        }
        if (identifier8 != 0 && (imageButton7 = (ImageButton) this.mBaseView.findViewById(identifier8)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageButton7);
            imageButton7.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.10
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    new Handler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CustomStatusbar.this.hideView();
                        }
                    }, 500L);
                    return false;
                }
            });
        }
        if (identifier9 != 0 && (imageButton6 = (ImageButton) this.mBaseView.findViewById(identifier9)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageButton6);
            imageButton6.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.11
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    new Handler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.11.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CustomStatusbar.this.hideView();
                        }
                    }, 500L);
                    return false;
                }
            });
        }
        if (identifier10 != 0 && (imageButton5 = (ImageButton) this.mBaseView.findViewById(identifier10)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageButton5);
            imageButton5.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.12
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    new Handler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CustomStatusbar.this.hideView();
                        }
                    }, 500L);
                    return false;
                }
            });
        }
        if (identifier11 != 0 && (imageButton4 = (ImageButton) this.mBaseView.findViewById(identifier11)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageButton4);
            imageButton4.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.13
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    new Handler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.13.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CustomStatusbar.this.hideView();
                        }
                    }, 500L);
                    return false;
                }
            });
        }
        if (identifier12 != 0 && (imageButton3 = (ImageButton) this.mBaseView.findViewById(identifier12)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageButton3);
            imageButton3.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.14
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    new Handler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.14.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CustomStatusbar.this.hideView();
                        }
                    }, 500L);
                    return false;
                }
            });
        }
        if (identifier13 != 0 && (imageButton2 = (ImageButton) this.mBaseView.findViewById(identifier13)) != null) {
            Log.i(TAG, "initCustomerView:mView== " + imageButton2);
            imageButton2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.15
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view) {
                    new Handler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.15.1
                        @Override // java.lang.Runnable
                        public void run() {
                            CustomStatusbar.this.hideView();
                        }
                    }, 500L);
                    return false;
                }
            });
        }
        if (identifier == 0 || (imageButton = (ImageButton) this.mBaseView.findViewById(identifier)) == null) {
            return;
        }
        Log.i(TAG, "initCustomerView:mView== " + imageButton);
        imageButton.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.16
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                new Handler().postDelayed(new Runnable() { // from class: com.szchoiceway.eventcenter.floatingwindow.CustomStatusbar.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CustomStatusbar.this.hideView();
                    }
                }, 500L);
                return false;
            }
        });
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    public void hideView() {
        super.hideView();
        Log.i(TAG, "hideView: == false");
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    protected String inflateLayout() {
        return "layout_tool_custom_status_bar_zxw";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Log.i(TAG, "onClick: v = " + view);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        Log.i(TAG, "initEvent: ");
        motionEvent.getRawX();
        motionEvent.getRawY();
        if (this.mRtl) {
            int i = this.screenWidth;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            view.setAlpha(0.5f);
            return false;
        }
        if (action == 1) {
            view.setAlpha(1.0f);
            return false;
        }
        if (action == 2) {
            return false;
        }
        view.setAlpha(1.0f);
        return false;
    }

    @Override // com.szchoiceway.eventcenter.base.BaseWindow
    public void showView() {
        super.showView();
    }
}
