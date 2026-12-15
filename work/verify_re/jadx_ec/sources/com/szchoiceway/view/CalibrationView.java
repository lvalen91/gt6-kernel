package com.szchoiceway.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemProperties;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class CalibrationView extends RelativeLayout implements View.OnClickListener {
    private static final int EVT_MESSAGE_RESTART = 0;
    private static final String TAG = "CalibrationView";
    private boolean isCalibrated;
    private boolean isLandscapeScreen;
    boolean isXCorrect;
    boolean isYCorrect;
    private Button mBtnExit;
    private CalibrationCallBack mCallBack;
    private Handler mHandler;
    private ImageView mImgBox;
    private ImageView mImgBox1;
    private ImageView mImgBox2;
    private ImageView mImgBox3;
    private ImageView mImgBoxCenter;
    private SysProviderOpt mProvider;
    private int mStep;
    private TextView mTips;
    private int mWindowHeight;
    private int mWindowWidth;

    public interface CalibrationCallBack {
        void exitProgram();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public /* bridge */ /* synthetic */ ViewOverlay getOverlay() {
        return super.getOverlay();
    }

    public CalibrationView(Context context) {
        super(context);
        this.isCalibrated = false;
        this.mStep = -1;
        this.mWindowHeight = 0;
        this.mWindowWidth = 0;
        this.isLandscapeScreen = true;
        this.isXCorrect = true;
        this.isYCorrect = true;
        this.mHandler = new Handler() { // from class: com.szchoiceway.view.CalibrationView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 0) {
                    return;
                }
                CalibrationView.this.mTips.setText(CalibrationView.this.getResources().getString(R.string.lbl_touch_calibration_start_tips));
                CalibrationView.this.mTips.setVisibility(0);
                CalibrationView.this.mBtnExit.setVisibility(8);
                CalibrationView.this.mImgBox.setVisibility(8);
                CalibrationView.this.mImgBoxCenter.setVisibility(0);
                CalibrationView.this.isCalibrated = false;
                CalibrationView.this.mStep = -1;
                CalibrationView.this.setTouchInfor("9");
            }
        };
        View.inflate(context, R.layout.layout_calibration, this);
        this.mBtnExit = (Button) findViewById(R.id.btnExit);
        this.mImgBox = (ImageView) findViewById(R.id.imgBox);
        this.mImgBox1 = (ImageView) findViewById(R.id.imgBox1);
        this.mImgBox2 = (ImageView) findViewById(R.id.imgBox2);
        this.mImgBox3 = (ImageView) findViewById(R.id.imgBox3);
        this.mImgBoxCenter = (ImageView) findViewById(R.id.imgBoxCenter);
        this.mTips = (TextView) findViewById(R.id.tvTips);
        this.mBtnExit.setOnClickListener(this);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        this.mWindowHeight = displayMetrics.heightPixels;
        this.mWindowWidth = displayMetrics.widthPixels;
        this.mProvider = SysProviderOpt.createInstantProvider(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTouchInfor("9");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.isCalibrated && motionEvent.getActionMasked() == 0) {
            Log.d(TAG, "event.getX() " + motionEvent.getX() + " event.getY() " + motionEvent.getY());
            Log.d(TAG, "mWindowHeight " + this.mWindowHeight);
            Log.d(TAG, "mWindowWidth " + this.mWindowWidth);
            Log.i(TAG, "dispatchTouchEvent event.getOrientation(): " + ((int) motionEvent.getOrientation()));
            int i = this.mStep;
            if (i == -1) {
                int width = (this.mWindowWidth / 2) - (this.mImgBoxCenter.getWidth() / 2);
                int width2 = (this.mWindowWidth / 2) + (this.mImgBoxCenter.getWidth() / 2);
                int height = (this.mWindowHeight / 2) - (this.mImgBoxCenter.getHeight() / 2);
                int height2 = (this.mWindowHeight / 2) + (this.mImgBoxCenter.getHeight() / 2);
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                this.isXCorrect = (x >= width && x <= width2) || (x <= width && x >= width2) || ((y >= width && y <= width2) || (y <= width && y >= width2));
                this.isYCorrect = (x >= height && x <= height2) || (x <= height && x >= height2) || ((y >= height && y <= height2) || (y <= height && y >= height2));
                if (x == 0 && y == 0) {
                    this.isXCorrect = true;
                    this.isYCorrect = true;
                }
                Log.i(TAG, "dispatchTouchEvent isXCorrect: " + this.isXCorrect + ", isYCorrect = " + this.isYCorrect);
                if (this.isXCorrect && this.isYCorrect) {
                    if (x == 0 && y == 0) {
                        if (this.mWindowWidth < this.mWindowHeight) {
                            this.isLandscapeScreen = true;
                            setTouchInfor("4");
                        } else {
                            this.isLandscapeScreen = false;
                            setTouchInfor("0");
                        }
                    } else if (motionEvent.getX() < motionEvent.getY()) {
                        this.isLandscapeScreen = false;
                        setTouchInfor("0");
                    } else {
                        this.isLandscapeScreen = true;
                        setTouchInfor("4");
                    }
                    this.mImgBoxCenter.setVisibility(8);
                    this.mTips.setText(getResources().getString(R.string.lbl_touch_calibration_start_tips));
                    this.mImgBox.setVisibility(0);
                    this.mStep = 0;
                } else {
                    TextView textView = this.mTips;
                    if (textView != null) {
                        textView.setText("Touch screen error, Please tap the red box in the screen");
                        this.mTips.setVisibility(0);
                    }
                    this.isCalibrated = true;
                    this.mImgBox.setVisibility(8);
                    this.mImgBoxCenter.setVisibility(8);
                    this.mStep = -1;
                    this.mHandler.sendEmptyMessageDelayed(0, 5000L);
                }
            } else if (i == 0) {
                this.isXCorrect = motionEvent.getX() <= ((float) this.mImgBox.getWidth());
                this.isYCorrect = motionEvent.getY() <= ((float) this.mImgBox.getHeight());
                this.mImgBox.setVisibility(8);
                this.mHandler.removeMessages(0);
                if (this.isXCorrect && this.isYCorrect) {
                    this.isCalibrated = true;
                    this.mStep = -1;
                    this.mHandler.sendEmptyMessageDelayed(0, 5000L);
                    this.mTips.setVisibility(8);
                    this.mBtnExit.setVisibility(0);
                } else {
                    this.mImgBox1.setVisibility(0);
                    if (!this.isLandscapeScreen) {
                        setTouchInfor("1");
                    } else {
                        setTouchInfor("5");
                    }
                    this.mStep = 1;
                }
            } else if (i == 1) {
                this.isXCorrect = motionEvent.getX() <= ((float) this.mImgBox1.getWidth());
                this.isYCorrect = motionEvent.getY() >= ((float) (this.mWindowHeight - this.mImgBox1.getHeight()));
                this.mImgBox1.setVisibility(8);
                if (this.isXCorrect && this.isYCorrect) {
                    this.isCalibrated = true;
                    this.mStep = -1;
                    this.mHandler.sendEmptyMessageDelayed(0, 5000L);
                    this.mTips.setVisibility(8);
                    this.mBtnExit.setVisibility(0);
                } else {
                    this.mImgBox2.setVisibility(0);
                    if (!this.isLandscapeScreen) {
                        setTouchInfor("2");
                    } else {
                        setTouchInfor("6");
                    }
                    this.mStep = 2;
                }
            } else if (i == 2) {
                this.isXCorrect = motionEvent.getX() >= ((float) (this.mWindowWidth - this.mImgBox2.getWidth()));
                this.isYCorrect = motionEvent.getY() >= ((float) (this.mWindowHeight - this.mImgBox2.getHeight()));
                this.mImgBox2.setVisibility(8);
                if (this.isXCorrect && this.isYCorrect) {
                    this.isCalibrated = true;
                    this.mStep = -1;
                    this.mHandler.sendEmptyMessageDelayed(0, 5000L);
                    this.mTips.setVisibility(8);
                    this.mBtnExit.setVisibility(0);
                } else {
                    this.mImgBox3.setVisibility(0);
                    if (!this.isLandscapeScreen) {
                        setTouchInfor("3");
                    } else {
                        setTouchInfor("7");
                    }
                    this.mStep = 3;
                }
            } else if (i == 3) {
                this.isXCorrect = motionEvent.getX() >= ((float) (this.mWindowWidth - this.mImgBox3.getWidth()));
                this.isYCorrect = motionEvent.getY() <= ((float) this.mImgBox3.getHeight());
                this.mImgBox3.setVisibility(8);
                this.isCalibrated = true;
                this.mStep = -1;
                this.mHandler.sendEmptyMessageDelayed(0, 5000L);
                this.mTips.setVisibility(8);
                this.mBtnExit.setVisibility(0);
            }
            Log.d(TAG, "isXCorrect " + this.isXCorrect);
            Log.d(TAG, "isYCorrect " + this.isYCorrect);
        }
        if (this.isCalibrated) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTouchInfor(String str) {
        File file = new File("/sys/touch_type/touch_type");
        try {
            Log.i(TAG, "setTouchInfor param: " + str);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(new String(str).getBytes());
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (!"9".equals(str)) {
            this.mProvider.updateRecord(SysProviderOpt.SYS_TOUCH_ORGIN_KEY, str);
        }
        SystemProperties.set("persist.touch_type", str);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.mCallBack != null) {
            this.mHandler.removeMessages(0);
            this.mCallBack.exitProgram();
        }
    }

    public void setCallBack(CalibrationCallBack calibrationCallBack) {
        this.mCallBack = calibrationCallBack;
    }
}
