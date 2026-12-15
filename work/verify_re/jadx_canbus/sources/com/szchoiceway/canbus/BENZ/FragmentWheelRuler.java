package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.szchoiceway.canbus.CanUtils;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.utils.MultipleUtils;

/* JADX INFO: loaded from: classes.dex */
public class FragmentWheelRuler extends FragmentCanBase implements Handler.Callback {
    private Handler handler;
    private ImageView ivFourLun;
    private ImageView ivOneLun;
    private ImageView ivThirdLun;
    private ImageView ivTwoLun;
    private BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.szchoiceway.canbus.BENZ.FragmentWheelRuler.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            FragmentWheelRuler.this.handler.sendEmptyMessage(4096);
        }
    };
    private View mView;

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.handler = new Handler(Looper.getMainLooper(), this);
        if (Build.VERSION.SDK_INT > 29) {
            MultipleUtils.setCustomDensity2(getActivity(), getResources(), 1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(R.layout.fragment_wheel_ruler, container, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.ivFourLun = (ImageView) view.findViewById(R.id.ivFourLun);
        this.ivOneLun = (ImageView) view.findViewById(R.id.ivOneLun);
        this.ivTwoLun = (ImageView) view.findViewById(R.id.ivTwoLun);
        this.ivThirdLun = (ImageView) view.findViewById(R.id.ivThirdLun);
        registerReceiver();
        onRefreshView();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getContext().unregisterReceiver(this.mReceiver);
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        intentFilter.addAction(CanUtils.CAN_WHEEL_TRACK_EVT);
        getContext().registerReceiver(this.mReceiver, intentFilter);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        if (msg.what != 4096) {
            return false;
        }
        onRefreshView();
        return false;
    }

    private void onRefreshView() {
        if (this.mView == null || getActivity() == null) {
            return;
        }
        stBasicInfo stbasicinfoGetstBasicInfo = TDLandRoverCan.GetstBasicInfo();
        ImageView imageView = (ImageView) this.mView.findViewById(R.id.ivOneLun);
        if (imageView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.topMargin = stbasicinfoGetstBasicInfo.iTire1iDistance + 370;
            imageView.setLayoutParams(layoutParams);
            Log.i(TAG, "onRefreshView: top=" + layoutParams.topMargin);
        }
        ImageView imageView2 = (ImageView) this.mView.findViewById(R.id.ivTwoLun);
        if (imageView2 != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
            layoutParams2.topMargin = stbasicinfoGetstBasicInfo.iTire2iDistance + 370;
            imageView2.setLayoutParams(layoutParams2);
        }
        ImageView imageView3 = (ImageView) this.mView.findViewById(R.id.ivThirdLun);
        if (imageView3 != null) {
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) imageView3.getLayoutParams();
            layoutParams3.topMargin = stbasicinfoGetstBasicInfo.iTire3iDistance + 478;
            imageView3.setLayoutParams(layoutParams3);
            Log.i(TAG, "onRefreshView: top=" + layoutParams3.topMargin);
        }
        ImageView imageView4 = (ImageView) this.mView.findViewById(R.id.ivFourLun);
        if (imageView4 != null) {
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) imageView4.getLayoutParams();
            layoutParams4.topMargin = stbasicinfoGetstBasicInfo.iTire4iDistance + 478;
            imageView4.setLayoutParams(layoutParams4);
        }
        ImageView imageView5 = (ImageView) this.mView.findViewById(R.id.ivWheelRead);
        Log.i(TAG, "onRefreshView: m_stBasicInfo.mWheelReal" + stbasicinfoGetstBasicInfo.mWheelReal);
        if (imageView5 != null) {
            if (stbasicinfoGetstBasicInfo.isLeftWheel) {
                imageView5.setImageResource(R.drawable.chwy_ui4_wheel_left_info);
            } else {
                imageView5.setImageResource(R.drawable.chwy_ui4_wheel_right_info);
            }
            int i = stbasicinfoGetstBasicInfo.mWheelReal / 27;
            if (i > 19) {
                i = 19;
            }
            imageView5.setImageLevel(i);
        }
    }
}
