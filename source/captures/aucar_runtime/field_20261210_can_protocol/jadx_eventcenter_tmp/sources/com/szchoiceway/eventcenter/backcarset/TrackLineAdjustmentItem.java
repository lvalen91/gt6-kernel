package com.szchoiceway.eventcenter.backcarset;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.ChUIUtil;
import com.szchoiceway.view.ReverseCarTrackView;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TrackLineAdjustmentItem extends ItemBase implements View.OnClickListener {
    private static final String TAG = "TrackLineAdjustmentItem";
    TextView mAngleValue;
    TextView mCalculateOffsetValue;
    TextView mCanvasRotationValue;
    Context mContext;
    TextView mDrawOffsetValue;
    View mItemView;
    SysProviderOpt mProvider;
    TextView mRedLineAdjustmentValue;
    ReverseCarTrackView mReverseCarTrackView;
    TextView mTranslationOffsetValue;

    private void init() {
        int[] iArr = {R.id.btnAngleSub, R.id.btnAngleAdd, R.id.btnCalculateOffsetSub, R.id.btnCalculateOffsetAdd, R.id.btnDrawOffsetSub, R.id.btnDrawOffsetAdd, R.id.btnTranslationOffsetSub, R.id.btnTranslationOffsetAdd, R.id.btnCanvasRotationSub, R.id.btnCanvasRotationAdd, R.id.btnRedLineAdjustmentSub, R.id.btnRedLineAdjustmentAdd, R.id.btnRestoreDefault};
        for (int i = 0; i < 13; i++) {
            View viewFindViewById = this.mItemView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mAngleValue = (TextView) this.mItemView.findViewById(R.id.angleValue);
        this.mCalculateOffsetValue = (TextView) this.mItemView.findViewById(R.id.calculateOffsetValue);
        this.mDrawOffsetValue = (TextView) this.mItemView.findViewById(R.id.drawOffsetValue);
        this.mTranslationOffsetValue = (TextView) this.mItemView.findViewById(R.id.translationOffsetValue);
        this.mCanvasRotationValue = (TextView) this.mItemView.findViewById(R.id.canvasRotationValue);
        this.mRedLineAdjustmentValue = (TextView) this.mItemView.findViewById(R.id.redLineAdjustmentValue);
    }

    private void saveVale(String str, String str2) {
        SysProviderOpt sysProviderOpt = this.mProvider;
        if (sysProviderOpt != null) {
            sysProviderOpt.updateRecord(str, str2);
            this.mProvider.updateRecord(SysProviderOpt.SET_CUSTOMER_TRACK_LINE_PARMETER_Set, "1");
        }
    }

    @Override // com.szchoiceway.eventcenter.backcarset.ItemBase
    public View getSetView(Context context) {
        this.mContext = context;
        this.mItemView = LayoutInflater.from(context).inflate(R.layout.track_line_set_item, (ViewGroup) null);
        this.mProvider = ((EventService) this.mContext).getSysProviderOpt();
        init();
        return this.mItemView;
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
                Context context = this.mContext;
                if (context != null && this.mReverseCarTrackView != null) {
                    Resources resources = context.getResources();
                    int integer = resources.getInteger(R.integer.backcar_layout_trackline_camera_angle);
                    float f = resources.getFloat(R.dimen.backcar_layout_trackline_calculation_offset);
                    float f2 = resources.getFloat(R.dimen.backcar_layout_trackline_draw_offset);
                    int integer2 = resources.getInteger(R.integer.backcar_layout_trackline_translate_offset);
                    int integer3 = resources.getInteger(R.integer.backcar_layout_trackline_rotate_offset);
                    int integer4 = resources.getInteger(R.integer.backcar_layout_trackline_first_point);
                    ChUIUtil.TrackLineBean defaultTrackLineParmeter = ChUIUtil.getDefaultTrackLineParmeter();
                    if (defaultTrackLineParmeter != null) {
                        integer = defaultTrackLineParmeter.angle;
                        f = defaultTrackLineParmeter.calculateOffsetValue;
                        f2 = defaultTrackLineParmeter.drawOffsetValue;
                        integer2 = defaultTrackLineParmeter.translationOffsetValue;
                        integer3 = defaultTrackLineParmeter.canvasRotationValue;
                        integer4 = defaultTrackLineParmeter.redLineAdjustmentValue;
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
                    int i3 = this.mReverseCarTrackView.getxOffset();
                    TextView textView11 = this.mTranslationOffsetValue;
                    if (textView11 != null) {
                        textView11.setText(String.valueOf(i3));
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_TranslationOffset_Set, "" + i3);
                    break;
                }
                break;
            case R.id.btnTranslationOffsetSub /* 1879638169 */:
                ReverseCarTrackView reverseCarTrackView12 = this.mReverseCarTrackView;
                if (reverseCarTrackView12 != null) {
                    int i4 = reverseCarTrackView12.getxOffset();
                    if (i4 > -150) {
                        this.mReverseCarTrackView.changexOffset(false);
                        this.mReverseCarTrackView.changexOffsetR(false);
                        i4 = this.mReverseCarTrackView.getxOffset();
                        TextView textView12 = this.mTranslationOffsetValue;
                        if (textView12 != null) {
                            textView12.setText(String.valueOf(i4));
                        }
                    }
                    saveVale(SysProviderOpt.SET_TRACK_LINE_TranslationOffset_Set, "" + i4);
                }
                break;
        }
    }

    public void refreshText() {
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
}
