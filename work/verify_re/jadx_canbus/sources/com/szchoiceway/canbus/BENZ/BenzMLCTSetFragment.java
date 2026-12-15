package com.szchoiceway.canbus.BENZ;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class BenzMLCTSetFragment extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "BenzMLCTSetActivity";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private consoleModule mModule = new consoleModule();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.BENZ.BenzMLCTSetFragment.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4096) {
                BenzMLCTSetFragment.this.GetstBasicInfoInfo();
                BenzMLCTSetFragment.this.OnRefreshCarSetInofo();
            } else if (i != 4101) {
                if (i != 4102) {
                    return;
                }
                BenzMLCTSetFragment.this.setSysWndInTopState();
            } else {
                if (msg.arg1 == 1) {
                    return;
                }
                int i2 = msg.arg1;
            }
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mInitVar = true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_benz_gl_set, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mView = view;
        bindViewListener();
        setSysWndInTopState();
    }

    public void setSysWndInTopState() {
        View viewFindViewById = this.mView.findViewById(R.id.lytMainPage);
        if (viewFindViewById != null) {
            int height = getActivity().getWindowManager().getDefaultDisplay().getHeight() - this.mSystemTitleHeight;
            Log.d(TAG, "****height**** = " + height);
            if (!this.mProvider.getRecordBoolean("Sys_Wnd_In_Top", true)) {
                viewFindViewById.setY(height / 2);
                if (this.mUINumber > 0) {
                    WindowManager.LayoutParams attributes = getActivity().getWindow().getAttributes();
                    attributes.windowAnimations = R.style.sec_down;
                    getActivity().getWindow().setAttributes(attributes);
                    return;
                }
                return;
            }
            viewFindViewById.setY(0.0f);
            if (this.mUINumber == 1) {
                WindowManager.LayoutParams attributes2 = getActivity().getWindow().getAttributes();
                attributes2.windowAnimations = R.style.sec_up;
                getActivity().getWindow().setAttributes(attributes2);
            }
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.d(TAG, "****onResume****");
        super.onResume();
        if (this.mInitVar) {
            Log.d(TAG, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.BENZ.BenzMLCTSetFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(BenzMLCTSetFragment.TAG, "Thread run");
                    BenzMLCTSetFragment.this.registerReceiver();
                    BenzMLCTSetFragment.this.GetstBasicInfoInfo();
                    BenzMLCTSetFragment.this.mhandler.sendEmptyMessageDelayed(4096, 100L);
                }
            }).start();
            this.mInitVar = false;
        }
        if (this.mInitVar) {
            return;
        }
        setSysWndInTopState();
    }

    private void bindViewListener() {
        int[] iArr = {R.id.ImgCheDown, R.id.ImgCheUp, R.id.ImgAutoCheLeft, R.id.ImgAutoCheRight, R.id.chkSport, R.id.chkComf, R.id.chkDSR};
        for (int i = 0; i < 7; i++) {
            View viewFindViewById = this.mView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.d(TAG, "****onStop***");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        Log.d(TAG, "****onDestroy***");
        unregisterReceiver();
        super.onDestroy();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v instanceof CheckBox) {
            CheckBox checkBox = (CheckBox) v;
            checkBox.setChecked(!checkBox.isChecked());
        }
        switch (v.getId()) {
            case R.id.ImgAutoCheLeft /* -1609956235 */:
                sendBenchiCarKey(45, (byte) 1);
                sendBenchiCarKey(45, (byte) 0);
                break;
            case R.id.ImgAutoCheRight /* -1609956234 */:
                sendBenchiCarKey(44, (byte) 1);
                sendBenchiCarKey(44, (byte) 0);
                break;
            case R.id.ImgCheDown /* -1609956203 */:
                sendBenchiCarKey(43, (byte) 1);
                sendBenchiCarKey(43, (byte) 0);
                break;
            case R.id.ImgCheUp /* -1609956202 */:
                sendBenchiCarKey(42, (byte) 1);
                sendBenchiCarKey(42, (byte) 0);
                break;
            case R.id.chkComf /* -1609954246 */:
                sendBenchiCarKey(81, (byte) 1);
                sendBenchiCarKey(81, (byte) 0);
                break;
            case R.id.chkDSR /* -1609954243 */:
                sendBenchiCarKey(82, (byte) 1);
                sendBenchiCarKey(82, (byte) 0);
                break;
            case R.id.chkSport /* -1609954150 */:
                sendBenchiCarKey(80, (byte) 1);
                sendBenchiCarKey(80, (byte) 0);
                break;
        }
    }

    public void sendBenchiCarKey(int key, byte keyState) {
        SendCmdLstToCanbus(new byte[]{-108, 2, (byte) (key & 255), keyState});
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
            Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr2));
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT");
        getContext().registerReceiver(this.mModule, intentFilter);
    }

    public void unregisterReceiver() {
        getContext().unregisterReceiver(this.mModule);
    }

    class consoleModule extends BroadcastReceiver {
        consoleModule() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("com.choiceway.eventcenter.CanUtils.CAN_CAR_DATA_INFO_EVT")) {
                BenzMLCTSetFragment.this.mhandler.sendMessage(BenzMLCTSetFragment.this.mhandler.obtainMessage(4096, null));
            }
        }
    }

    public void WgtSetText(int iResID, String TextStr, View view) {
        TextView textView = (TextView) view.findViewById(iResID);
        if (textView != null) {
            textView.setText(TextStr);
        }
    }

    public void WgtChkSetValue(int iResID, boolean bChk) {
        CheckBox checkBox = (CheckBox) this.mView.findViewById(iResID);
        if (checkBox != null) {
            checkBox.setChecked(bChk);
        }
    }

    public void OnRefreshCarSetInofo() {
        int i = m_stBasicInfo.iDipanStauts;
        View viewFindViewById = this.mView.findViewById(R.id.imgButtonLevel0);
        View viewFindViewById2 = this.mView.findViewById(R.id.imgButtonLevel1);
        View viewFindViewById3 = this.mView.findViewById(R.id.imgButtonLevel2);
        if (i == 1) {
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(R.drawable.ct_level0_d);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundResource(R.drawable.ct_level0_n);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackgroundResource(R.drawable.ct_level0_n);
            }
        } else if (i == 2) {
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(R.drawable.ct_level0_d);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundResource(R.drawable.ct_level0_d);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackgroundResource(R.drawable.ct_level0_n);
            }
        } else if (i == 3) {
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(R.drawable.ct_level0_d);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundResource(R.drawable.ct_level0_d);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackgroundResource(R.drawable.ct_level0_d);
            }
        } else {
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundResource(R.drawable.ct_level0_n);
            }
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundResource(R.drawable.ct_level0_n);
            }
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackgroundResource(R.drawable.ct_level0_n);
            }
        }
        int i2 = m_stBasicInfo.iModeStauts;
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.chkCheAuto);
        if (checkBox != null) {
            checkBox.setChecked(i2 == 0);
        }
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.chkCheQianQu);
        if (checkBox2 != null) {
            checkBox2.setChecked(i2 == 1);
        }
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.chkCheSiQu);
        if (checkBox3 != null) {
            checkBox3.setChecked(i2 == 2);
        }
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.chkSport);
        CheckBox checkBox5 = (CheckBox) this.mView.findViewById(R.id.chkComf);
        int i3 = m_stBasicInfo.iSportComf;
        if (i3 == 1) {
            if (checkBox4 != null) {
                checkBox4.setChecked(true);
            }
            if (checkBox5 != null) {
                checkBox5.setChecked(false);
            }
        } else if (i3 != 2) {
            if (checkBox4 != null) {
                checkBox4.setChecked(false);
            }
            if (checkBox5 != null) {
                checkBox5.setChecked(false);
            }
        } else {
            if (checkBox4 != null) {
                checkBox4.setChecked(false);
            }
            if (checkBox5 != null) {
                checkBox5.setChecked(true);
            }
        }
        CheckBox checkBox6 = (CheckBox) this.mView.findViewById(R.id.chkDSR);
        if (m_stBasicInfo.bDSR) {
            if (checkBox6 != null) {
                checkBox6.setChecked(true);
            }
        } else if (checkBox6 != null) {
            checkBox6.setChecked(false);
        }
    }

    public void GetstBasicInfoInfo() {
        m_stBasicInfo = BenzGLSCan.GetstBasicInfo();
    }
}
