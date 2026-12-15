package com.szchoiceway.canbus.BZ3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.szchoiceway.canbus.CarAirState;
import com.szchoiceway.canbus.Chevrolet.XCCorvetteCan;
import com.szchoiceway.canbus.Chevrolet.stBasicInfo;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentMirror extends FragmentCanBase implements View.OnTouchListener, View.OnLongClickListener {
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    ArrayList<Integer> mBtnIDList = new ArrayList<>();
    public CarAirState mCarAirState = CarAirState.getCarAirStateInstance();
    private TextView tvMirror = null;
    private ImageView imgMirrorLeft = null;
    private ImageView imgMirrorRight = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BZ3.FragmentMirror.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentMirror.this.OnRefreshCarSetInofo();
        }
    };
    byte datatype = -22;
    byte data0 = 0;
    int data1 = 0;
    boolean send = false;
    boolean press = false;
    int bLeft = 0;

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        sendQToCan((byte) 50);
        this.mhandler.sendEmptyMessageDelayed(4096, 100L);
        OnMirrorImage();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_exterior_mirror, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.tvMirror = (TextView) view.findViewById(R.id.tvMirror);
        this.imgMirrorLeft = (ImageView) view.findViewById(R.id.imgMirrorLeft);
        this.imgMirrorRight = (ImageView) view.findViewById(R.id.imgMirrorRight);
        int[] iArr = {R.id.tvFold, R.id.tvSpread, R.id.RdBtnRearviewMirrorFollowUp, R.id.btnMirrorLeft, R.id.btnMirrorRight, R.id.btnMirrorUp, R.id.btnMirrorDown, R.id.tvMirrorLeft, R.id.tvMirrorRight};
        for (int i = 0; i < 9; i++) {
            int i2 = iArr[i];
            this.mBtnIDList.add(Integer.valueOf(i2));
            View viewFindViewById = view.findViewById(i2);
            if (viewFindViewById != null) {
                viewFindViewById.setOnTouchListener(this);
            }
        }
        int[] iArr2 = {R.id.btnMirrorLeft, R.id.btnMirrorRight, R.id.btnMirrorUp, R.id.btnMirrorDown};
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = iArr2[i3];
            this.mBtnIDList.add(Integer.valueOf(i4));
            View viewFindViewById2 = view.findViewById(i4);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnLongClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction();
        if (action == 0) {
            this.send = true;
            this.press = true;
            switch (v.getId()) {
                case R.id.RdBtnRearviewMirrorFollowUp /* -1609955963 */:
                    this.data0 = (byte) 65;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.btnMirrorDown /* -1609954705 */:
                    int i = this.bLeft;
                    if (i == 1) {
                        this.data0 = (byte) 22;
                    } else if (i == 2) {
                        this.data0 = (byte) 26;
                    }
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.btnMirrorLeft /* -1609954704 */:
                    int i2 = this.bLeft;
                    if (i2 == 1) {
                        this.data0 = (byte) 23;
                    } else if (i2 == 2) {
                        this.data0 = (byte) 27;
                    }
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.btnMirrorRight /* -1609954703 */:
                    int i3 = this.bLeft;
                    if (i3 == 1) {
                        this.data0 = (byte) 24;
                    } else if (i3 == 2) {
                        this.data0 = (byte) 28;
                    }
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.btnMirrorUp /* -1609954702 */:
                    int i4 = this.bLeft;
                    if (i4 == 1) {
                        this.data0 = (byte) 21;
                    } else if (i4 == 2) {
                        this.data0 = (byte) 25;
                    }
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.tvFold /* -1609952561 */:
                    this.data0 = (byte) 29;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
                case R.id.tvMirrorLeft /* -1609952402 */:
                    this.bLeft = 1;
                    break;
                case R.id.tvMirrorRight /* -1609952401 */:
                    this.bLeft = 2;
                    break;
                case R.id.tvSpread /* -1609952291 */:
                    this.data0 = (byte) 30;
                    this.data1 = 1;
                    this.datatype = (byte) -23;
                    break;
            }
            SendCmdLstToCanbus(new byte[]{this.datatype, 2, this.data0, (byte) this.data1});
            return true;
        }
        if (action == 1) {
            this.press = false;
            switch (v.getId()) {
                case R.id.RdBtnRearviewMirrorFollowUp /* -1609955963 */:
                    this.send = true;
                    this.data0 = (byte) 65;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.btnMirrorDown /* -1609954705 */:
                    this.send = true;
                    int i5 = this.bLeft;
                    if (i5 == 1) {
                        this.data0 = (byte) 22;
                    } else if (i5 == 2) {
                        this.data0 = (byte) 26;
                    }
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.btnMirrorLeft /* -1609954704 */:
                    this.send = true;
                    int i6 = this.bLeft;
                    if (i6 == 1) {
                        this.data0 = (byte) 23;
                    } else if (i6 == 2) {
                        this.data0 = (byte) 27;
                    }
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.btnMirrorRight /* -1609954703 */:
                    this.send = true;
                    int i7 = this.bLeft;
                    if (i7 == 1) {
                        this.data0 = (byte) 24;
                    } else if (i7 == 2) {
                        this.data0 = (byte) 28;
                    }
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.btnMirrorUp /* -1609954702 */:
                    this.send = true;
                    int i8 = this.bLeft;
                    if (i8 == 1) {
                        this.data0 = (byte) 21;
                    } else if (i8 == 2) {
                        this.data0 = (byte) 25;
                    }
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.tvFold /* -1609952561 */:
                    this.send = true;
                    this.data0 = (byte) 29;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
                case R.id.tvMirrorLeft /* -1609952402 */:
                    this.send = false;
                    this.bLeft = 1;
                    break;
                case R.id.tvMirrorRight /* -1609952401 */:
                    this.send = false;
                    this.bLeft = 2;
                    break;
                case R.id.tvSpread /* -1609952291 */:
                    this.send = true;
                    this.data0 = (byte) 30;
                    this.data1 = 0;
                    this.datatype = (byte) -23;
                    break;
            }
            if (this.send) {
                SendCmdLstToCanbus(new byte[]{this.datatype, 2, this.data0, (byte) this.data1});
            }
        }
        OnMirrorImage();
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = XCCorvetteCan.GetstBasicInfo();
    }

    private void OnMirrorImage() {
        int i = this.bLeft;
        if (i == 1) {
            this.tvMirror.setVisibility(4);
            this.imgMirrorLeft.setVisibility(0);
            this.imgMirrorRight.setVisibility(4);
            WgtSetSelect(R.id.tvMirrorLeft, true);
            WgtSetSelect(R.id.tvMirrorRight, false);
            return;
        }
        if (i == 2) {
            this.tvMirror.setVisibility(4);
            this.imgMirrorLeft.setVisibility(4);
            this.imgMirrorRight.setVisibility(0);
            WgtSetSelect(R.id.tvMirrorLeft, false);
            WgtSetSelect(R.id.tvMirrorRight, true);
            return;
        }
        this.tvMirror.setVisibility(0);
        this.imgMirrorLeft.setVisibility(4);
        this.imgMirrorRight.setVisibility(4);
        WgtSetSelect(R.id.tvMirrorLeft, false);
        WgtSetSelect(R.id.tvMirrorRight, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        if (getActivity() == null) {
            return;
        }
        WgtSetCheck(R.id.RdBtnRearviewMirrorFollowUp, m_stBasicInfo.bExteriorRearviewMirror);
    }

    public void sendQToCan(byte byItem) {
        byte[] bArr = {-112, 1, 50};
        if (this.mAirSupplierID == 15) {
            bArr[0] = -109;
        }
        bArr[2] = byItem;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
    }

    public void WgtSetSelect(int iResID, boolean TextStr) {
        TextView textView;
        if (getActivity() == null || (textView = (TextView) getView().findViewById(iResID)) == null) {
            return;
        }
        textView.setSelected(TextStr);
    }

    public void WgtSetCheck(int iResID, boolean TextStr) {
        RadioButton radioButton;
        if (getActivity() == null || (radioButton = (RadioButton) getView().findViewById(iResID)) == null) {
            return;
        }
        radioButton.setChecked(TextStr);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        switch (v.getId()) {
            case R.id.btnMirrorDown /* -1609954705 */:
                int i = this.bLeft;
                if (i == 1) {
                    this.data0 = (byte) 22;
                } else if (i == 2) {
                    this.data0 = (byte) 26;
                }
                this.data1 = 2;
                this.datatype = (byte) -23;
                break;
            case R.id.btnMirrorLeft /* -1609954704 */:
                int i2 = this.bLeft;
                if (i2 == 1) {
                    this.data0 = (byte) 23;
                } else if (i2 == 2) {
                    this.data0 = (byte) 27;
                }
                this.data1 = 2;
                this.datatype = (byte) -23;
                break;
            case R.id.btnMirrorRight /* -1609954703 */:
                int i3 = this.bLeft;
                if (i3 == 1) {
                    this.data0 = (byte) 24;
                } else if (i3 == 2) {
                    this.data0 = (byte) 28;
                }
                this.data1 = 2;
                this.datatype = (byte) -23;
                break;
            case R.id.btnMirrorUp /* -1609954702 */:
                int i4 = this.bLeft;
                if (i4 == 1) {
                    this.data0 = (byte) 21;
                } else if (i4 == 2) {
                    this.data0 = (byte) 25;
                }
                this.data1 = 2;
                this.datatype = (byte) -23;
                break;
        }
        SendCmdLstToCanbus(new byte[]{this.datatype, 2, this.data0, (byte) this.data1});
        return false;
    }
}
