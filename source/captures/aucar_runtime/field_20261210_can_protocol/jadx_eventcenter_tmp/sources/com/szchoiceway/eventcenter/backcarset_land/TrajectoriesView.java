package com.szchoiceway.eventcenter.backcarset_land;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.ChUIUtil;
import com.szchoiceway.view.ReverseCarTrackView;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TrajectoriesView extends BaseView implements View.OnClickListener {
    private static final String TAG = "TrackLineAdjustmentItem";
    private static TrajectoriesView trajectoriesView;
    TextView mAngleValue;
    TextView mCalculateOffsetValue;
    TextView mCanvasRotationValue;
    TextView mDrawOffsetValue;
    TextView mRedLineAdjustmentValue;
    ReverseCarTrackView mReverseCarTrackView;
    TextView mTranslationOffsetValue;

    private TrajectoriesView(Context context) {
        super(context);
    }

    public static synchronized TrajectoriesView getInstance(Context context) {
        return new TrajectoriesView(context);
    }

    private void saveVale(String str, String str2) {
        if (this.mProvider != null) {
            this.mProvider.updateRecord(str, str2);
            this.mProvider.updateRecord(SysProviderOpt.SET_CUSTOMER_TRACK_LINE_PARMETER_Set, "1");
        }
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public int getViewId() {
        return R.id.view_track;
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void initView() {
        int[] iArr = {R.id.btnAngleSub, R.id.btnAngleAdd, R.id.btnCalculateOffsetSub, R.id.btnCalculateOffsetAdd, R.id.btnDrawOffsetSub, R.id.btnDrawOffsetAdd, R.id.btnTranslationOffsetSub, R.id.btnTranslationOffsetAdd, R.id.btnCanvasRotationSub, R.id.btnCanvasRotationAdd, R.id.btnRedLineAdjustmentSub, R.id.btnRedLineAdjustmentAdd, R.id.btnRestoreDefault};
        for (int i = 0; i < 13; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mAngleValue = (TextView) this.mView.findViewById(R.id.angleValue);
        this.mCalculateOffsetValue = (TextView) this.mView.findViewById(R.id.calculateOffsetValue);
        this.mDrawOffsetValue = (TextView) this.mView.findViewById(R.id.drawOffsetValue);
        this.mTranslationOffsetValue = (TextView) this.mView.findViewById(R.id.translationOffsetValue);
        this.mCanvasRotationValue = (TextView) this.mView.findViewById(R.id.canvasRotationValue);
        this.mRedLineAdjustmentValue = (TextView) this.mView.findViewById(R.id.redLineAdjustmentValue);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnAngleAdd /* 1879638125 */:
                ReverseCarTrackView reverseCarTrackView = this.mReverseCarTrackView;
                if (reverseCarTrackView != null && reverseCarTrackView.getmCameraAngle() < 115) {
                    this.mReverseCarTrackView.changeCameraAngle(true);
                    int i = this.mReverseCarTrackView.getmCameraAngle();
                    TextView textView = this.mAngleValue;
                    if (textView != null) {
                        textView.setText(String.valueOf(i));
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_Angle_Set, "" + i);
                    break;
                }
                break;
            case R.id.btnAngleSub /* 1879638126 */:
                ReverseCarTrackView reverseCarTrackView2 = this.mReverseCarTrackView;
                if (reverseCarTrackView2 != null && reverseCarTrackView2.getmCameraAngle() > 20) {
                    this.mReverseCarTrackView.changeCameraAngle(false);
                    int i2 = this.mReverseCarTrackView.getmCameraAngle();
                    TextView textView2 = this.mAngleValue;
                    if (textView2 != null) {
                        textView2.setText(String.valueOf(i2));
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_Angle_Set, "" + i2);
                    break;
                }
                break;
            case R.id.btnCalculateOffsetAdd /* 1879638132 */:
                ReverseCarTrackView reverseCarTrackView3 = this.mReverseCarTrackView;
                if (reverseCarTrackView3 != null && reverseCarTrackView3.getCc() < 10.0f) {
                    this.mReverseCarTrackView.changeCc(true);
                    String str = String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getCc()));
                    TextView textView3 = this.mCalculateOffsetValue;
                    if (textView3 != null) {
                        textView3.setText(str);
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_CalculateOffset_Set, str);
                    break;
                }
                break;
            case R.id.btnCalculateOffsetSub /* 1879638133 */:
                ReverseCarTrackView reverseCarTrackView4 = this.mReverseCarTrackView;
                if (reverseCarTrackView4 != null && reverseCarTrackView4.getCc() > 0.1f) {
                    this.mReverseCarTrackView.changeCc(false);
                    String str2 = String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getCc()));
                    TextView textView4 = this.mCalculateOffsetValue;
                    if (textView4 != null) {
                        textView4.setText(str2);
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_CalculateOffset_Set, str2);
                    break;
                }
                break;
            case R.id.btnCanvasRotationAdd /* 1879638136 */:
                ReverseCarTrackView reverseCarTrackView5 = this.mReverseCarTrackView;
                if (reverseCarTrackView5 != null) {
                    int canvasRotate = reverseCarTrackView5.getCanvasRotate();
                    if (canvasRotate > -15) {
                        this.mReverseCarTrackView.changeCanvasRotate(true);
                        canvasRotate = this.mReverseCarTrackView.getCanvasRotate();
                        TextView textView5 = this.mCanvasRotationValue;
                        if (textView5 != null) {
                            textView5.setText(String.valueOf(canvasRotate));
                        }
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_CanvasRotation_Set, "" + canvasRotate);
                }
                break;
            case R.id.btnCanvasRotationSub /* 1879638137 */:
                ReverseCarTrackView reverseCarTrackView6 = this.mReverseCarTrackView;
                if (reverseCarTrackView6 != null && reverseCarTrackView6.getCanvasRotate() < 15) {
                    this.mReverseCarTrackView.changeCanvasRotate(false);
                    int canvasRotate2 = this.mReverseCarTrackView.getCanvasRotate();
                    TextView textView6 = this.mCanvasRotationValue;
                    if (textView6 != null) {
                        textView6.setText(String.valueOf(canvasRotate2));
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_CanvasRotation_Set, "" + canvasRotate2);
                    break;
                }
                break;
            case R.id.btnDrawOffsetAdd /* 1879638141 */:
                ReverseCarTrackView reverseCarTrackView7 = this.mReverseCarTrackView;
                if (reverseCarTrackView7 != null && reverseCarTrackView7.getDd() < 10.0f) {
                    this.mReverseCarTrackView.changeDd(true);
                    String str3 = String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getDd()));
                    TextView textView7 = this.mDrawOffsetValue;
                    if (textView7 != null) {
                        textView7.setText(str3);
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_DrawOffset_Set, str3);
                    break;
                }
                break;
            case R.id.btnDrawOffsetSub /* 1879638142 */:
                ReverseCarTrackView reverseCarTrackView8 = this.mReverseCarTrackView;
                if (reverseCarTrackView8 != null && reverseCarTrackView8.getDd() > 0.1f) {
                    this.mReverseCarTrackView.changeDd(false);
                    String str4 = String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getDd()));
                    TextView textView8 = this.mDrawOffsetValue;
                    if (textView8 != null) {
                        textView8.setText(str4);
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_DrawOffset_Set, str4);
                    break;
                }
                break;
            case R.id.btnRedLineAdjustmentAdd /* 1879638159 */:
                ReverseCarTrackView reverseCarTrackView9 = this.mReverseCarTrackView;
                if (reverseCarTrackView9 != null && reverseCarTrackView9.getFirstP() < 12) {
                    this.mReverseCarTrackView.changeFirstP(true);
                    int firstP = this.mReverseCarTrackView.getFirstP();
                    TextView textView9 = this.mRedLineAdjustmentValue;
                    if (textView9 != null) {
                        textView9.setText(String.valueOf(firstP));
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_RedLineAdjustment_Set, "" + firstP);
                    break;
                }
                break;
            case R.id.btnRedLineAdjustmentSub /* 1879638160 */:
                ReverseCarTrackView reverseCarTrackView10 = this.mReverseCarTrackView;
                if (reverseCarTrackView10 != null && reverseCarTrackView10.getFirstP() > 1) {
                    this.mReverseCarTrackView.changeFirstP(false);
                    int firstP2 = this.mReverseCarTrackView.getFirstP();
                    TextView textView10 = this.mRedLineAdjustmentValue;
                    if (textView10 != null) {
                        textView10.setText(String.valueOf(firstP2));
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_RedLineAdjustment_Set, "" + firstP2);
                    break;
                }
                break;
            case R.id.btnRestoreDefault /* 1879638161 */:
                Log.e("refreshText", "mReverseCarTrackView=" + this.mReverseCarTrackView + "====" + this.context);
                if (this.context != null && this.mReverseCarTrackView != null) {
                    Resources resources = this.context.getResources();
                    int integer = resources.getInteger(R.integer.backcar_layout_trackline_camera_angle);
                    float f = resources.getFloat(R.dimen.backcar_layout_trackline_calculation_offset);
                    float f2 = resources.getFloat(R.dimen.backcar_layout_trackline_draw_offset);
                    int integer2 = resources.getInteger(R.integer.backcar_layout_trackline_translate_offset);
                    int integer3 = resources.getInteger(R.integer.backcar_layout_trackline_rotate_offset);
                    int integer4 = resources.getInteger(R.integer.backcar_layout_trackline_first_point);
                    ChUIUtil.TrackLineBean defaultTrackLineParmeter = ChUIUtil.getDefaultTrackLineParmeter();
                    if (defaultTrackLineParmeter != null) {
                        int i3 = defaultTrackLineParmeter.angle;
                        f = defaultTrackLineParmeter.calculateOffsetValue;
                        f2 = defaultTrackLineParmeter.drawOffsetValue;
                        integer2 = defaultTrackLineParmeter.translationOffsetValue;
                        integer3 = defaultTrackLineParmeter.canvasRotationValue;
                        integer4 = defaultTrackLineParmeter.redLineAdjustmentValue;
                        saveVale(SysProviderOpt.SET_TRACK_LINE_Angle_Set, "" + i3);
                        saveVale(SysProviderOpt.SET_TRACK_LINE_CalculateOffset_Set, String.format(Locale.US, "%.1f", Float.valueOf(f)));
                        saveVale(SysProviderOpt.SET_TRACK_LINE_DrawOffset_Set, String.format(Locale.US, "%.1f", Float.valueOf(f2)));
                        saveVale(SysProviderOpt.SET_TRACK_LINE_TranslationOffset_Set, "" + integer2);
                        saveVale(SysProviderOpt.SET_TRACK_LINE_CanvasRotation_Set, "" + integer3);
                        saveVale(SysProviderOpt.SET_TRACK_LINE_RedLineAdjustment_Set, "" + integer4);
                        integer = i3;
                    }
                    this.mReverseCarTrackView.setmCameraAngle(integer);
                    this.mReverseCarTrackView.setCc(f);
                    this.mReverseCarTrackView.setDd(f2);
                    this.mReverseCarTrackView.setxOffset(integer2);
                    this.mReverseCarTrackView.setxOffsetR(-integer2);
                    this.mReverseCarTrackView.setCanvasRotate(integer3);
                    this.mReverseCarTrackView.setFirstP(integer4);
                    this.mReverseCarTrackView.postInvalidate();
                    this.mProvider.updateRecord(SysProviderOpt.SET_CUSTOMER_TRACK_LINE_PARMETER_Set, "0");
                    refreshText();
                    break;
                }
                break;
            case R.id.btnTranslationOffsetAdd /* 1879638168 */:
                ReverseCarTrackView reverseCarTrackView11 = this.mReverseCarTrackView;
                if (reverseCarTrackView11 != null && reverseCarTrackView11.getxOffset() < 150) {
                    this.mReverseCarTrackView.changexOffset(true);
                    this.mReverseCarTrackView.changexOffsetR(true);
                    int i4 = this.mReverseCarTrackView.getxOffset();
                    TextView textView11 = this.mTranslationOffsetValue;
                    if (textView11 != null) {
                        textView11.setText(String.valueOf(i4));
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_TranslationOffset_Set, "" + i4);
                    break;
                }
                break;
            case R.id.btnTranslationOffsetSub /* 1879638169 */:
                ReverseCarTrackView reverseCarTrackView12 = this.mReverseCarTrackView;
                if (reverseCarTrackView12 != null) {
                    int i5 = reverseCarTrackView12.getxOffset();
                    if (i5 > -150) {
                        this.mReverseCarTrackView.changexOffset(false);
                        this.mReverseCarTrackView.changexOffsetR(false);
                        i5 = this.mReverseCarTrackView.getxOffset();
                        TextView textView12 = this.mTranslationOffsetValue;
                        if (textView12 != null) {
                            textView12.setText(String.valueOf(i5));
                        }
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_TranslationOffset_Set, "" + i5);
                }
                break;
        }
    }

    public void refreshText() {
        Log.e("refreshText", "mReverseCarTrackView=" + this.mReverseCarTrackView.getFirstP());
        ReverseCarTrackView reverseCarTrackView = this.mReverseCarTrackView;
        if (reverseCarTrackView != null) {
            TextView textView = this.mAngleValue;
            if (textView != null) {
                textView.setText(String.valueOf(reverseCarTrackView.getmCameraAngle()));
            }
            TextView textView2 = this.mCalculateOffsetValue;
            if (textView2 != null) {
                textView2.setText(String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getCc())));
            }
            TextView textView3 = this.mDrawOffsetValue;
            if (textView3 != null) {
                textView3.setText(String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getDd())));
            }
            TextView textView4 = this.mTranslationOffsetValue;
            if (textView4 != null) {
                textView4.setText(String.valueOf(this.mReverseCarTrackView.getxOffset()));
            }
            TextView textView5 = this.mCanvasRotationValue;
            if (textView5 != null) {
                textView5.setText(String.valueOf(this.mReverseCarTrackView.getCanvasRotate()));
            }
            TextView textView6 = this.mRedLineAdjustmentValue;
            if (textView6 != null) {
                textView6.setText(String.valueOf(this.mReverseCarTrackView.getFirstP()));
            }
        }
    }

    public void setmReverseCarTrackView(ReverseCarTrackView reverseCarTrackView) {
        this.mReverseCarTrackView = reverseCarTrackView;
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void updateDayLayout() {
        this.mView.setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line6).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line2).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line3).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line4).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line5).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line7).setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line8).setBackgroundColor(this.context.getColor(R.color.night_bg));
        TextView textView = (TextView) this.mView.findViewById(R.id.tvangle);
        TextView textView2 = (TextView) this.mView.findViewById(R.id.angleValue);
        TextView textView3 = (TextView) this.mView.findViewById(R.id.calculateOffsetValue);
        TextView textView4 = (TextView) this.mView.findViewById(R.id.tvoffset);
        TextView textView5 = (TextView) this.mView.findViewById(R.id.tvdraw_offset);
        TextView textView6 = (TextView) this.mView.findViewById(R.id.drawOffsetValue);
        TextView textView7 = (TextView) this.mView.findViewById(R.id.translation);
        TextView textView8 = (TextView) this.mView.findViewById(R.id.translationOffsetValue);
        TextView textView9 = (TextView) this.mView.findViewById(R.id.tvcanvas_rotation);
        TextView textView10 = (TextView) this.mView.findViewById(R.id.canvasRotationValue);
        TextView textView11 = (TextView) this.mView.findViewById(R.id.tvadjustment);
        TextView textView12 = (TextView) this.mView.findViewById(R.id.redLineAdjustmentValue);
        TextView textView13 = (TextView) this.mView.findViewById(R.id.btnRestoreDefault);
        textView.setTextColor(this.context.getColor(R.color.night_bg));
        textView2.setTextColor(this.context.getColor(R.color.night_bg));
        textView3.setTextColor(this.context.getColor(R.color.night_bg));
        textView4.setTextColor(this.context.getColor(R.color.night_bg));
        textView5.setTextColor(this.context.getColor(R.color.night_bg));
        textView6.setTextColor(this.context.getColor(R.color.night_bg));
        textView7.setTextColor(this.context.getColor(R.color.night_bg));
        textView8.setTextColor(this.context.getColor(R.color.night_bg));
        textView9.setTextColor(this.context.getColor(R.color.night_bg));
        textView10.setTextColor(this.context.getColor(R.color.night_bg));
        textView11.setTextColor(this.context.getColor(R.color.night_bg));
        textView12.setTextColor(this.context.getColor(R.color.night_bg));
        textView13.setTextColor(this.context.getColor(R.color.night_bg));
        ImageView imageView = (ImageView) this.mView.findViewById(R.id.btnAngleSub);
        ImageView imageView2 = (ImageView) this.mView.findViewById(R.id.btnAngleAdd);
        ImageView imageView3 = (ImageView) this.mView.findViewById(R.id.btnCalculateOffsetSub);
        ImageView imageView4 = (ImageView) this.mView.findViewById(R.id.btnCalculateOffsetAdd);
        ImageView imageView5 = (ImageView) this.mView.findViewById(R.id.btnDrawOffsetSub);
        ImageView imageView6 = (ImageView) this.mView.findViewById(R.id.btnDrawOffsetAdd);
        ImageView imageView7 = (ImageView) this.mView.findViewById(R.id.btnTranslationOffsetSub);
        ImageView imageView8 = (ImageView) this.mView.findViewById(R.id.btnTranslationOffsetAdd);
        ImageView imageView9 = (ImageView) this.mView.findViewById(R.id.btnRedLineAdjustmentSub);
        ImageView imageView10 = (ImageView) this.mView.findViewById(R.id.btnRedLineAdjustmentAdd);
        ImageView imageView11 = (ImageView) this.mView.findViewById(R.id.btnCanvasRotationSub);
        ImageView imageView12 = (ImageView) this.mView.findViewById(R.id.btnCanvasRotationAdd);
        Drawable drawable = this.context.getDrawable(R.drawable.arrow);
        imageView.setImageDrawable(drawable);
        imageView2.setImageDrawable(drawable);
        imageView3.setImageDrawable(drawable);
        imageView4.setImageDrawable(drawable);
        imageView5.setImageDrawable(drawable);
        imageView6.setImageDrawable(drawable);
        imageView7.setImageDrawable(drawable);
        imageView8.setImageDrawable(drawable);
        imageView11.setImageDrawable(drawable);
        imageView10.setImageDrawable(drawable);
        imageView12.setImageDrawable(drawable);
        imageView9.setImageDrawable(drawable);
    }

    @Override // com.szchoiceway.eventcenter.backcarset_land.BaseView
    public void updateNightLayout() {
        if (this.mView == null) {
            return;
        }
        this.mView.setBackgroundColor(this.context.getColor(R.color.night_bg));
        this.mView.findViewById(R.id.line6).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line2).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line3).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line4).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line5).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line7).setBackgroundColor(this.context.getColor(R.color.day_bg));
        this.mView.findViewById(R.id.line8).setBackgroundColor(this.context.getColor(R.color.day_bg));
        TextView textView = (TextView) this.mView.findViewById(R.id.tvangle);
        TextView textView2 = (TextView) this.mView.findViewById(R.id.angleValue);
        TextView textView3 = (TextView) this.mView.findViewById(R.id.calculateOffsetValue);
        TextView textView4 = (TextView) this.mView.findViewById(R.id.tvoffset);
        TextView textView5 = (TextView) this.mView.findViewById(R.id.tvdraw_offset);
        TextView textView6 = (TextView) this.mView.findViewById(R.id.drawOffsetValue);
        TextView textView7 = (TextView) this.mView.findViewById(R.id.translation);
        TextView textView8 = (TextView) this.mView.findViewById(R.id.translationOffsetValue);
        TextView textView9 = (TextView) this.mView.findViewById(R.id.tvcanvas_rotation);
        TextView textView10 = (TextView) this.mView.findViewById(R.id.canvasRotationValue);
        TextView textView11 = (TextView) this.mView.findViewById(R.id.tvadjustment);
        TextView textView12 = (TextView) this.mView.findViewById(R.id.redLineAdjustmentValue);
        TextView textView13 = (TextView) this.mView.findViewById(R.id.btnRestoreDefault);
        textView.setTextColor(this.context.getColor(R.color.day_bg));
        textView2.setTextColor(this.context.getColor(R.color.day_bg));
        textView3.setTextColor(this.context.getColor(R.color.day_bg));
        textView4.setTextColor(this.context.getColor(R.color.day_bg));
        textView5.setTextColor(this.context.getColor(R.color.day_bg));
        textView6.setTextColor(this.context.getColor(R.color.day_bg));
        textView7.setTextColor(this.context.getColor(R.color.day_bg));
        textView8.setTextColor(this.context.getColor(R.color.day_bg));
        textView9.setTextColor(this.context.getColor(R.color.day_bg));
        textView10.setTextColor(this.context.getColor(R.color.day_bg));
        textView11.setTextColor(this.context.getColor(R.color.day_bg));
        textView12.setTextColor(this.context.getColor(R.color.day_bg));
        textView13.setTextColor(this.context.getColor(R.color.day_bg));
        ImageView imageView = (ImageView) this.mView.findViewById(R.id.btnAngleSub);
        ImageView imageView2 = (ImageView) this.mView.findViewById(R.id.btnAngleAdd);
        ImageView imageView3 = (ImageView) this.mView.findViewById(R.id.btnCalculateOffsetSub);
        ImageView imageView4 = (ImageView) this.mView.findViewById(R.id.btnCalculateOffsetAdd);
        ImageView imageView5 = (ImageView) this.mView.findViewById(R.id.btnDrawOffsetSub);
        ImageView imageView6 = (ImageView) this.mView.findViewById(R.id.btnDrawOffsetAdd);
        ImageView imageView7 = (ImageView) this.mView.findViewById(R.id.btnTranslationOffsetSub);
        ImageView imageView8 = (ImageView) this.mView.findViewById(R.id.btnTranslationOffsetAdd);
        ImageView imageView9 = (ImageView) this.mView.findViewById(R.id.btnRedLineAdjustmentSub);
        ImageView imageView10 = (ImageView) this.mView.findViewById(R.id.btnRedLineAdjustmentAdd);
        ImageView imageView11 = (ImageView) this.mView.findViewById(R.id.btnCanvasRotationSub);
        ImageView imageView12 = (ImageView) this.mView.findViewById(R.id.btnCanvasRotationAdd);
        Drawable drawable = this.context.getDrawable(R.drawable.arrow_night);
        imageView.setImageDrawable(drawable);
        imageView2.setImageDrawable(drawable);
        imageView3.setImageDrawable(drawable);
        imageView4.setImageDrawable(drawable);
        imageView5.setImageDrawable(drawable);
        imageView6.setImageDrawable(drawable);
        imageView7.setImageDrawable(drawable);
        imageView8.setImageDrawable(drawable);
        imageView11.setImageDrawable(drawable);
        imageView10.setImageDrawable(drawable);
        imageView12.setImageDrawable(drawable);
        imageView9.setImageDrawable(drawable);
    }
}
