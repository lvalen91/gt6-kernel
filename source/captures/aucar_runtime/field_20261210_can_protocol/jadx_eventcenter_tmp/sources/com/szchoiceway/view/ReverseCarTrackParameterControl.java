package com.szchoiceway.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.szchoiceway.eventcenter.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ReverseCarTrackParameterControl implements View.OnClickListener {
    private TextView cameraAngle;
    View mParameterView;
    ReverseCarTrackView mReverseCarTrackView;
    private TextView p1;
    private TextView p2;
    private TextView p3;
    private TextView p4;

    private void init() {
        int[] iArr = {R.id.btnCameraAngleAdd, R.id.btnCameraAngleSub, R.id.btnP1Add, R.id.btnP1Sub, R.id.btnP2Add, R.id.btnP2Sub, R.id.btnP3Add, R.id.btnP3Sub, R.id.btnP4Add, R.id.btnP4Sub};
        for (int i = 0; i < 10; i++) {
            this.mParameterView.findViewById(iArr[i]).setOnClickListener(this);
        }
        this.cameraAngle = (TextView) this.mParameterView.findViewById(R.id.cameraAngle);
        this.p1 = (TextView) this.mParameterView.findViewById(R.id.p1);
        this.p2 = (TextView) this.mParameterView.findViewById(R.id.p2);
        this.p3 = (TextView) this.mParameterView.findViewById(R.id.p3);
        this.p4 = (TextView) this.mParameterView.findViewById(R.id.p4);
        this.cameraAngle.setText(String.valueOf(this.mReverseCarTrackView.getmCameraAngle()));
        this.p1.setText(String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getCc())));
        this.p2.setText(String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getDd())));
        this.p3.setText(String.valueOf(this.mReverseCarTrackView.getxOffset()));
        this.p4.setText(String.valueOf(this.mReverseCarTrackView.getCanvasRotate()));
    }

    public View getParameterView(Context context, ReverseCarTrackView reverseCarTrackView) {
        this.mReverseCarTrackView = reverseCarTrackView;
        this.mParameterView = LayoutInflater.from(context).inflate(R.layout.reverse_car_trackview_parameter, (ViewGroup) null);
        init();
        return this.mParameterView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        switch (id) {
            case R.id.btnCameraAngleAdd /* 1879638134 */:
                this.mReverseCarTrackView.changeCameraAngle(true);
                this.cameraAngle.setText(String.valueOf(this.mReverseCarTrackView.getmCameraAngle()));
                break;
            case R.id.btnCameraAngleSub /* 1879638135 */:
                this.mReverseCarTrackView.changeCameraAngle(false);
                this.cameraAngle.setText(String.valueOf(this.mReverseCarTrackView.getmCameraAngle()));
                break;
            default:
                switch (id) {
                    case R.id.btnP1Add /* 1879638151 */:
                        this.mReverseCarTrackView.changeCc(true);
                        this.p1.setText(String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getCc())));
                        break;
                    case R.id.btnP1Sub /* 1879638152 */:
                        this.mReverseCarTrackView.changeCc(false);
                        this.p1.setText(String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getCc())));
                        break;
                    case R.id.btnP2Add /* 1879638153 */:
                        this.mReverseCarTrackView.changeDd(true);
                        this.p2.setText(String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getDd())));
                        break;
                    case R.id.btnP2Sub /* 1879638154 */:
                        this.mReverseCarTrackView.changeDd(false);
                        this.p2.setText(String.format(Locale.US, "%.1f", Float.valueOf(this.mReverseCarTrackView.getDd())));
                        break;
                    case R.id.btnP3Add /* 1879638155 */:
                        this.mReverseCarTrackView.changexOffset(true);
                        this.mReverseCarTrackView.changexOffsetR(true);
                        this.p3.setText(String.valueOf(this.mReverseCarTrackView.getxOffset()));
                        break;
                    case R.id.btnP3Sub /* 1879638156 */:
                        this.mReverseCarTrackView.changexOffset(false);
                        this.mReverseCarTrackView.changexOffsetR(false);
                        this.p3.setText(String.valueOf(this.mReverseCarTrackView.getxOffset()));
                        break;
                    case R.id.btnP4Add /* 1879638157 */:
                        this.mReverseCarTrackView.changeCanvasRotate(true);
                        this.p4.setText(String.valueOf(this.mReverseCarTrackView.getCanvasRotate()));
                        break;
                    case R.id.btnP4Sub /* 1879638158 */:
                        this.mReverseCarTrackView.changeCanvasRotate(false);
                        this.p4.setText(String.valueOf(this.mReverseCarTrackView.getCanvasRotate()));
                        break;
                }
                break;
        }
    }
}
