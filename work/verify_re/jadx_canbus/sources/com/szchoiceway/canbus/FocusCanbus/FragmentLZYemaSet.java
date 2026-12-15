package com.szchoiceway.canbus.FocusCanbus;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.M650.M650CUSPCan;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import com.szchoiceway.widget.CustomCanbusItemView;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentLZYemaSet extends FragmentCanBase implements View.OnClickListener, CustomCanbusItemView.OnCustomerItemClickListener {
    public static final String TAG = "FragmentLZYemaSet";
    private View mView = null;
    private boolean mInitVar = false;
    public stBasicInfo m_stBasicInfo = new stBasicInfo();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentLZYemaSet.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentLZYemaSet.this.GetstBasicInfo();
            FragmentLZYemaSet.this.OnRefreshCarSetInofo();
        }
    };
    int FWDlighteness = 0;
    int FWDColor = 0;

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mInitVar = true;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        sendQToCan((byte) 36, (byte) 0);
        sendQToCan((byte) 39, (byte) 0);
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.FocusCanbus.FragmentLZYemaSet.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentLZYemaSet.TAG, "Thread run");
                    FragmentLZYemaSet.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_lz_yema_set, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        int[] iArr = {R.id.item1, R.id.item2, R.id.item3, R.id.item4, R.id.item5, R.id.item6, R.id.item7, R.id.item8};
        for (int i = 0; i < 8; i++) {
            CustomCanbusItemView customCanbusItemView = (CustomCanbusItemView) view.findViewById(iArr[i]);
            if (customCanbusItemView != null) {
                customCanbusItemView.setOnCustomerItemClickListener(this);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0070  */
    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onLeftButtonClick(View view) {
        byte[] bArr = {-58, 2, 0, 0};
        int i = 18;
        switch (view.getId()) {
            case R.id.item1 /* -1609953734 */:
                bArr[2] = M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD;
                bArr[3] = 14;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item2 /* -1609953723 */:
                bArr[2] = -85;
                bArr[3] = 17;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item3 /* -1609953712 */:
                bArr[2] = -85;
                bArr[3] = 18;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item4 /* -1609953705 */:
                int i2 = this.m_stBasicInfo.bLanguage;
                if (i2 < 14) {
                    i = i2 - 1;
                    if (i < 2) {
                        i = 2;
                    }
                } else if (i2 == 14) {
                    i = 12;
                } else if (i2 == 18) {
                    i = 14;
                } else if (i2 != 22) {
                    if (i2 == 23) {
                        i = 22;
                    } else if (i2 == 27) {
                        i = 23;
                    } else if (i2 == 28) {
                        i = 27;
                    } else {
                        i = 2;
                    }
                }
                bArr[2] = -92;
                bArr[3] = (byte) i;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item5 /* -1609953704 */:
                bArr[2] = M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD;
                bArr[3] = 16;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item7 /* -1609953702 */:
                int i3 = this.FWDlighteness - 5;
                this.FWDlighteness = i3;
                if (i3 < 0) {
                    this.FWDlighteness = 0;
                }
                bArr[2] = -79;
                bArr[3] = (byte) this.FWDlighteness;
                SendCmdLstToCanbus(bArr);
                SaveCanSndSet();
                OnRefreshCarSetInofo();
                break;
            case R.id.item8 /* -1609953701 */:
                int i4 = this.FWDColor - 1;
                this.FWDColor = i4;
                if (i4 < 1) {
                    this.FWDColor = 1;
                }
                bArr[2] = -78;
                bArr[3] = (byte) this.FWDColor;
                SendCmdLstToCanbus(bArr);
                SaveCanSndSet();
                OnRefreshCarSetInofo();
                break;
        }
    }

    @Override // com.szchoiceway.widget.CustomCanbusItemView.OnCustomerItemClickListener
    public void onRightButtonClick(View view) {
        byte[] bArr = {-58, 2, 0, 0};
        switch (view.getId()) {
            case R.id.item1 /* -1609953734 */:
                bArr[2] = M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD;
                bArr[3] = 15;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item2 /* -1609953723 */:
                bArr[2] = -85;
                bArr[3] = 16;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item3 /* -1609953712 */:
                bArr[2] = -85;
                bArr[3] = 19;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item4 /* -1609953705 */:
                int i = this.m_stBasicInfo.bLanguage;
                int i2 = 27;
                if (i < 14) {
                    i2 = i + 1;
                    if (i2 > 12) {
                        i2 = 14;
                    } else if (i2 < 3) {
                        i2 = 3;
                    }
                } else if (i == 14) {
                    i2 = 18;
                } else if (i == 18) {
                    i2 = 22;
                } else if (i == 22) {
                    i2 = 23;
                } else if (i != 23) {
                    i2 = (i == 27 || i == 28) ? 28 : 2;
                }
                bArr[2] = -92;
                bArr[3] = (byte) i2;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item5 /* -1609953704 */:
                bArr[2] = M650CUSPCan.CAN_ORIGINAL_WARNING_INFO_CMD;
                bArr[3] = 17;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.item7 /* -1609953702 */:
                int i3 = this.FWDlighteness + 5;
                this.FWDlighteness = i3;
                if (i3 > 100) {
                    this.FWDlighteness = 100;
                }
                bArr[2] = -79;
                bArr[3] = (byte) this.FWDlighteness;
                SendCmdLstToCanbus(bArr);
                SaveCanSndSet();
                OnRefreshCarSetInofo();
                break;
            case R.id.item8 /* -1609953701 */:
                int i4 = this.FWDColor + 1;
                this.FWDColor = i4;
                if (i4 > 7) {
                    this.FWDColor = 7;
                }
                bArr[2] = -78;
                bArr[3] = (byte) this.FWDColor;
                SendCmdLstToCanbus(bArr);
                SaveCanSndSet();
                OnRefreshCarSetInofo();
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    public void WgtSetText(int iResID, String TextStr) {
        CustomCanbusItemView customCanbusItemView;
        if (this.mView == null || getActivity() == null || (customCanbusItemView = (CustomCanbusItemView) this.mView.findViewById(iResID)) == null) {
            return;
        }
        customCanbusItemView.setContentText(TextStr);
    }

    void ShowWgt(int resID, boolean bShow) {
        View viewFindViewById;
        if (this.mView == null || getActivity() == null || (viewFindViewById = this.mView.findViewById(resID)) == null) {
            return;
        }
        if (bShow) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    public void OnRefreshCarSetInofo() {
        String str;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        LoadCanSndSet();
        WgtSetText(R.id.item1, this.m_stBasicInfo.byMileageUnit == 0 ? "KM" : "MILE");
        WgtSetText(R.id.item2, getString(this.m_stBasicInfo.bEnhancedParkingAide ? R.string.lb_on : R.string.lb_off));
        WgtSetText(R.id.item3, getString(this.m_stBasicInfo.bReversingVideo ? R.string.lbl_amplification : R.string.lbl_reduction));
        int i = this.m_stBasicInfo.bLanguage;
        if (i == 14) {
            str = "Polski";
        } else if (i == 18) {
            str = "Svenska";
        } else if (i == 22) {
            str = "Português";
        } else if (i == 23) {
            str = "Português(Brasil)";
        } else if (i == 27) {
            str = "简体中文";
        } else if (i != 28) {
            switch (i) {
                case 3:
                    str = "English(US)";
                    break;
                case 4:
                    str = "Deutsch";
                    break;
                case 5:
                    str = "Italia";
                    break;
                case 6:
                    str = "Le français";
                    break;
                case 7:
                    str = "Le français(US)";
                    break;
                case 8:
                    str = "Español";
                    break;
                case 9:
                    str = "Español(US)";
                    break;
                case 10:
                    str = "Türk dili";
                    break;
                case 11:
                    str = "русский";
                    break;
                case 12:
                    str = "Nederlands";
                    break;
                default:
                    str = "English";
                    break;
            }
        } else {
            str = "繁體中文";
        }
        WgtSetText(R.id.item4, str);
        WgtSetText(R.id.item5, getString(this.m_stBasicInfo.bLightAutoAjust ? R.string.lbl_automatic : R.string.lbl_manual_operation));
        String string = "" + this.FWDlighteness;
        WgtSetText(R.id.item7, string);
        switch (this.FWDColor) {
            case 1:
                string = getString(R.string.lbl_cyan);
                break;
            case 2:
                string = getString(R.string.lb_Orange);
                break;
            case 3:
                string = getString(R.string.lbl_light_blue);
                break;
            case 4:
                string = getString(R.string.lbl_red_red);
                break;
            case 5:
                string = getString(R.string.lbl_green_green);
                break;
            case 6:
                string = getString(R.string.lbl_blue_blue);
                break;
            case 7:
                string = getString(R.string.lbl_violet);
                break;
        }
        WgtSetText(R.id.item8, string);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        this.m_stBasicInfo = LZYemaCan.GetstBasicInfoInfo();
    }

    public void SaveCanSndSet() {
        if (this.mProvider != null) {
            this.mProvider.updateRecord("FWDlighteness", "" + this.FWDlighteness);
            this.mProvider.updateRecord("FWDColor", "" + this.FWDColor);
        }
    }

    public void LoadCanSndSet() {
        if (this.mProvider != null) {
            this.FWDlighteness = this.mProvider.getRecordInteger("FWDlighteness", 0);
            this.FWDColor = this.mProvider.getRecordInteger("FWDColor", 1);
        }
    }

    public void sendQToCan(byte byItem, byte byCmd) {
        byte[] bArr = {-112, 2, 51, 1};
        bArr[2] = byItem;
        bArr[3] = byCmd;
        SendCmdLstToCanbus(bArr);
        Log.e(TAG, "****** sendQToCan ******");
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
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
