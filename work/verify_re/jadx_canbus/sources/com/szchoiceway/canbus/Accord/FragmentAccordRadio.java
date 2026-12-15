package com.szchoiceway.canbus.Accord;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.timepicker.TimeModel;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.ICallbackfn;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.lang.ref.WeakReference;
import java.util.Vector;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentAccordRadio extends FragmentCanBase implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener {
    public static final String TAG = "FragmentAccordRadio";
    public static stYageRadioInfo m_stYageRadioInfo = new stYageRadioInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private FreqRecAdapter mFileLstAdapter = null;
    private ListView mLvFreqRecLst = null;
    private Vector<stYageRadioInfo.FrequencyListHolder> mvtFreqRec = null;
    private PreSetStationRecAdapter mPreSetLstAdapter = null;
    private ListView mLvPreSetRecLst = null;
    private Vector<stYageRadioInfo.PresetStationListHolder> mvtPreSetRec = null;
    private TextView mTvSteroIcon = null;
    private TextView mTvAMSIcon = null;
    private RelativeLayout mViewPreSetStationLst = null;
    private EventUtils.LongClickThread mBtnDelLongClick = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.Accord.FragmentAccordRadio.2
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
            if (i == 4101) {
                if (msg.arg1 == 1) {
                    return;
                }
                int i2 = msg.arg1;
            }
            switch (i) {
                case 4096:
                    FragmentAccordRadio.this.GetCarRadioInfo();
                    FragmentAccordRadio.this.OnRefreshCarRadioInofo();
                    FragmentAccordRadio.this.setRadioInfor();
                    break;
                case 4097:
                    FragmentAccordRadio.this.getActivity().finish();
                    break;
                case 4098:
                    FragmentAccordRadio.this.OnKeyEvent((byte) (msg.arg1 & 255));
                    break;
            }
        }
    };
    private ICallbackfn.Stub mModeCallback = new ICallbackfn.Stub() { // from class: com.szchoiceway.canbus.Accord.FragmentAccordRadio.3
        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int iEvtMsgid, int wParam, int lParam, byte[] byData, String strData) throws RemoteException {
            if (iEvtMsgid == 4097) {
                FragmentAccordRadio.this.mhandler.sendEmptyMessage(iEvtMsgid);
                return;
            }
            if (iEvtMsgid == 4098) {
                Message messageObtainMessage = FragmentAccordRadio.this.mhandler.obtainMessage();
                messageObtainMessage.what = 4098;
                messageObtainMessage.arg1 = lParam;
                FragmentAccordRadio.this.mhandler.sendMessage(messageObtainMessage);
                return;
            }
            if (iEvtMsgid == 4101 || iEvtMsgid == 4102) {
                Message messageObtainMessage2 = FragmentAccordRadio.this.mhandler.obtainMessage();
                messageObtainMessage2.what = iEvtMsgid;
                messageObtainMessage2.arg1 = wParam;
                messageObtainMessage2.arg2 = lParam;
                FragmentAccordRadio.this.mhandler.sendMessage(messageObtainMessage2);
            }
        }
    };
    private Handler mhander = new FreqListHandler(this);
    AdapterView.OnItemClickListener mMyListOnItemClick = new AdapterView.OnItemClickListener() { // from class: com.szchoiceway.canbus.Accord.FragmentAccordRadio.4
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
            FragmentAccordRadio.this.mFileLstAdapter.setSelectedPosition(arg2);
            byte[] bArr = {-58, 3, 54, 1, 0};
            bArr[3] = (byte) (((byte) arg2) & 255);
            FragmentAccordRadio.this.SendCmdLstToCanbus(bArr);
            FragmentAccordRadio.this.mFileLstAdapter.notifyDataSetChanged();
        }
    };
    AdapterView.OnItemClickListener mPreSetOnItemClick = new AdapterView.OnItemClickListener() { // from class: com.szchoiceway.canbus.Accord.FragmentAccordRadio.5
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
            FragmentAccordRadio.this.mPreSetLstAdapter.setSelectedPosition(arg2);
            byte[] bArr = {-58, 3, 55, 1, 0};
            bArr[3] = (byte) (((byte) arg2) & 255);
            FragmentAccordRadio.this.SendCmdLstToCanbus(bArr);
            FragmentAccordRadio.this.mPreSetLstAdapter.notifyDataSetChanged();
        }
    };
    AdapterView.OnItemLongClickListener mPreSetLongOnItemClick = new AdapterView.OnItemLongClickListener() { // from class: com.szchoiceway.canbus.Accord.FragmentAccordRadio.6
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
            Log.i(FragmentAccordRadio.TAG, "onItemLongClick position = " + position);
            FragmentAccordRadio.this.mPreSetLstAdapter.setSelectedPosition(position);
            byte[] bArr = {-58, 3, 50, 1, 0};
            bArr[3] = (byte) (((byte) position) & 255);
            FragmentAccordRadio.this.SendCmdLstToCanbus(bArr);
            if (FragmentAccordRadio.this.mApp != null) {
                stYageRadioInfo.PresetStationListHolder presetStationListHolder = new stYageRadioInfo.PresetStationListHolder();
                presetStationListHolder.mPresetNum = (position + 1) + ".";
                if (FragmentAccordRadio.m_stYageRadioInfo.byBand == 0) {
                    presetStationListHolder.mPresetFrequency = (((double) FragmentAccordRadio.m_stYageRadioInfo.iFrequency) / 10.0d) + " MHz";
                } else if (FragmentAccordRadio.m_stYageRadioInfo.byBand == 16) {
                    presetStationListHolder.mPresetFrequency = FragmentAccordRadio.m_stYageRadioInfo.iFrequency + " KHz";
                }
                FragmentAccordRadio.this.mApp.addElePresetStationRecord(position, presetStationListHolder);
                FragmentAccordRadio fragmentAccordRadio = FragmentAccordRadio.this;
                fragmentAccordRadio.mvtPreSetRec = fragmentAccordRadio.mApp.getPresetStationRecord();
            }
            FragmentAccordRadio.this.mPreSetLstAdapter.notifyDataSetChanged();
            return true;
        }
    };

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
        this.mhandler.removeCallbacksAndMessages(null);
        stopConntectService();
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
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.Accord.FragmentAccordRadio.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentAccordRadio.TAG, "Thread run");
                    FragmentAccordRadio.this.startConnectService();
                    FragmentAccordRadio.this.GetCarRadioInfo();
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_yage_radio_main, (ViewGroup) null, false);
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
        int[] iArr = {R.id.BtnFMBand, R.id.BtnAMBand, R.id.BtnStationLst, R.id.BtnFreqUp, R.id.BtnFreqDown};
        for (int i = 0; i < 5; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        int[] iArr2 = {R.id.BtnNext, R.id.BtnPrev, R.id.BtnScan};
        for (int i2 = 0; i2 < 3; i2++) {
            View viewFindViewById2 = view.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnTouchListener(this);
            }
        }
        this.mTvSteroIcon = (TextView) view.findViewById(R.id.TvSteroIcon);
        this.mTvAMSIcon = (TextView) view.findViewById(R.id.TvAMSIcon);
        ListView listView = (ListView) view.findViewById(R.id.LvStationLst);
        this.mLvFreqRecLst = listView;
        if (listView != null) {
            this.mvtFreqRec = this.mApp.getFreqRecord();
            FreqRecAdapter freqRecAdapter = new FreqRecAdapter();
            this.mFileLstAdapter = freqRecAdapter;
            this.mLvFreqRecLst.setAdapter((ListAdapter) freqRecAdapter);
            this.mLvFreqRecLst.setOnItemClickListener(this.mMyListOnItemClick);
            this.mhander.sendEmptyMessage(0);
        }
        ListView listView2 = (ListView) this.mView.findViewById(R.id.LvPreSetStationLst);
        this.mLvPreSetRecLst = listView2;
        if (listView2 != null) {
            this.mvtPreSetRec = this.mApp.getPresetStationRecord();
            PreSetStationRecAdapter preSetStationRecAdapter = new PreSetStationRecAdapter();
            this.mPreSetLstAdapter = preSetStationRecAdapter;
            this.mLvPreSetRecLst.setAdapter((ListAdapter) preSetStationRecAdapter);
            this.mLvPreSetRecLst.setOnItemClickListener(this.mPreSetOnItemClick);
            this.mLvPreSetRecLst.setOnItemLongClickListener(this.mPreSetLongOnItemClick);
            this.mhander.sendEmptyMessage(1);
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.ViewRadioPreSetStationLst);
        this.mViewPreSetStationLst = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        OnRefreshCarRadioInofo();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startConnectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().setCurModeCallback(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), this.mModeCallback);
            this.mApp.getEvtService().sendMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue(), true);
            SendCmdLstToCanbus(new byte[]{-64, 8, 34, 0, 0, 0, 0, 0, 0, 0});
            byte[] bArr = {-112, 2, -47, 1};
            SendCmdLstToCanbus(bArr);
            bArr[3] = 2;
            SendCmdLstToCanbus(bArr);
            bArr[3] = 3;
            SendCmdLstToCanbus(bArr);
        } catch (Exception e) {
            Log.e(TAG, "onBindService error " + e.toString());
        }
    }

    private void stopConntectService() {
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().exitCurMode(EventUtils.eSrcMode.SRC_CARMEDIA.getIntValue());
        } catch (Exception e) {
            Log.e(TAG, "unbindService error " + e.toString());
        }
    }

    public void OnKeyEvent(byte key) {
        switch (key) {
            case 1:
                getActivity().finish();
                break;
            case 2:
                byte[] bArr = {-58, 3, 51, 1, 0};
                if (m_stYageRadioInfo.bScan) {
                    bArr[2] = 48;
                    bArr[3] = 3;
                }
                SendCmdLstToCanbus(bArr);
                break;
            case 3:
                byte[] bArr2 = {-58, 3, 51, 2, 0};
                if (m_stYageRadioInfo.bScan) {
                    bArr2[2] = 48;
                    bArr2[3] = 3;
                }
                SendCmdLstToCanbus(bArr2);
                break;
            case 4:
            case 5:
            case 6:
                byte[] bArr3 = {-58, 3, 49, 1, 0};
                if (m_stYageRadioInfo.bScan) {
                    bArr3[3] = 2;
                } else {
                    bArr3[3] = 1;
                }
                SendCmdLstToCanbus(bArr3);
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.BtnAMBand /* -1609957366 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 56, 2, 0});
                break;
            case R.id.BtnFMBand /* -1609957343 */:
                SendCmdLstToCanbus(new byte[]{-58, 3, 56, 1, 0});
                break;
            case R.id.BtnFreqDown /* -1609957341 */:
                byte[] bArr = {-58, 3, 53, 2, 0};
                bArr[3] = 1;
                SendCmdLstToCanbus(bArr);
                break;
            case R.id.BtnFreqUp /* -1609957340 */:
                byte[] bArr2 = {-58, 3, 53, 1, 0};
                bArr2[3] = 2;
                SendCmdLstToCanbus(bArr2);
                break;
            case R.id.BtnNext /* -1609957318 */:
                byte[] bArr3 = {-58, 3, 51, 1, 0};
                if (m_stYageRadioInfo.bScan) {
                    bArr3[2] = 48;
                    bArr3[3] = 3;
                }
                Log.d(TAG, "BtnNext");
                SendCmdLstToCanbus(bArr3);
                break;
            case R.id.BtnPrev /* -1609956842 */:
                byte[] bArr4 = {-58, 3, 51, 2, 0};
                if (m_stYageRadioInfo.bScan) {
                    bArr4[2] = 48;
                    bArr4[3] = 3;
                }
                SendCmdLstToCanbus(bArr4);
                break;
            case R.id.BtnScan /* -1609956363 */:
                byte[] bArr5 = {-58, 3, 49, 1, 0};
                if (m_stYageRadioInfo.bScan) {
                    bArr5[3] = 2;
                } else {
                    bArr5[3] = 1;
                }
                SendCmdLstToCanbus(bArr5);
                break;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (event.getAction() == 0) {
            EventUtils.LongClickThread longClickThread = this.mBtnDelLongClick;
            if (longClickThread != null) {
                longClickThread.exitThread();
                this.mBtnDelLongClick = null;
            }
            EventUtils.LongClickThread longClickThread2 = new EventUtils.LongClickThread();
            this.mBtnDelLongClick = longClickThread2;
            longClickThread2.setView(v, this, this);
            this.mBtnDelLongClick.onlyRunOnce();
            this.mBtnDelLongClick.start();
            this.mBtnDelLongClick.dispatchTouchEvent(event);
            return (v.getId() == R.id.BtnNext || v.getId() == R.id.BtnPrev || v.getId() == R.id.BtnScan) ? false : true;
        }
        EventUtils.LongClickThread longClickThread3 = this.mBtnDelLongClick;
        if (longClickThread3 != null) {
            return longClickThread3.dispatchTouchEvent(event);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v) {
        int id = v.getId();
        if (id == R.id.BtnNext) {
            byte[] bArr = {-58, 3, 48, 2, 0};
            if (m_stYageRadioInfo.bScan) {
                bArr[3] = 3;
            } else {
                bArr[3] = 2;
            }
            SendCmdLstToCanbus(bArr);
            return false;
        }
        if (id != R.id.BtnPrev) {
            return false;
        }
        byte[] bArr2 = {-58, 3, 48, 1, 0};
        if (m_stYageRadioInfo.bScan) {
            bArr2[3] = 3;
        } else {
            bArr2[3] = 1;
        }
        SendCmdLstToCanbus(bArr2);
        return false;
    }

    public void OnRefreshCarRadioInofo() {
        String str;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        TextView textView = (TextView) this.mView.findViewById(R.id.TvBandNumInfor);
        TextView textView2 = (TextView) this.mView.findViewById(R.id.TvCurrFreqUnit);
        TextView textView3 = this.mTvSteroIcon;
        if (textView3 != null) {
            textView3.setVisibility(m_stYageRadioInfo.bStereo ? 0 : 8);
        }
        TextView textView4 = this.mTvAMSIcon;
        if (textView4 != null) {
            textView4.setVisibility(m_stYageRadioInfo.bScan ? 0 : 8);
        }
        if (m_stYageRadioInfo.byBand == 0 || m_stYageRadioInfo.byBand == 1 || m_stYageRadioInfo.byBand == 2 || m_stYageRadioInfo.byBand == 3) {
            if (textView != null) {
                textView.setText("FM");
            }
            if (textView2 != null) {
                textView2.setText("MHz");
            }
        } else if (m_stYageRadioInfo.byBand == 16 || m_stYageRadioInfo.byBand == 17 || m_stYageRadioInfo.byBand == 18 || m_stYageRadioInfo.byBand == 19) {
            if (textView != null) {
                textView.setText("AM");
            }
            if (textView2 != null) {
                textView2.setText("KHz");
            }
        }
        TextView textView5 = (TextView) this.mView.findViewById(R.id.TvCurFreq);
        if (m_stYageRadioInfo.byStationValid == 1) {
            if (m_stYageRadioInfo.byBand == 0) {
                str = String.format("%d.%02d", Integer.valueOf(m_stYageRadioInfo.iFrequency / 10), Integer.valueOf((m_stYageRadioInfo.iFrequency % 10) * 10));
            } else {
                str = m_stYageRadioInfo.byBand == 16 ? String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(m_stYageRadioInfo.iFrequency)) : "";
            }
            if (textView5 != null) {
                textView5.setText(str);
            }
        }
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
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void GetCarRadioInfo() {
        m_stYageRadioInfo = YageCan.GetstYageRadioInfo();
    }

    private static class FreqListHandler extends Handler {
        WeakReference<FragmentAccordRadio> base;

        public FreqListHandler(FragmentAccordRadio page) {
            this.base = new WeakReference<>(page);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            FragmentAccordRadio fragmentAccordRadio = this.base.get();
            if (fragmentAccordRadio != null) {
                CanApp canApp = fragmentAccordRadio.mApp;
                if (canApp == null) {
                    sendEmptyMessageDelayed(0, 200L);
                    return;
                }
                if (msg.what == 0) {
                    if (fragmentAccordRadio.mvtFreqRec != null || canApp.getFreqRecCount() <= 0) {
                        if (fragmentAccordRadio.mvtFreqRec != null && fragmentAccordRadio.mvtFreqRec.size() != canApp.getFreqRecCount()) {
                            fragmentAccordRadio.mvtFreqRec.clear();
                            fragmentAccordRadio.mvtFreqRec = null;
                            fragmentAccordRadio.mvtFreqRec = canApp.getFreqRecord();
                            if (fragmentAccordRadio.mFileLstAdapter != null) {
                                fragmentAccordRadio.mFileLstAdapter.notifyDataSetChanged();
                            }
                        }
                    } else {
                        fragmentAccordRadio.mvtFreqRec = canApp.getFreqRecord();
                        if (fragmentAccordRadio.mFileLstAdapter != null) {
                            fragmentAccordRadio.mFileLstAdapter.notifyDataSetChanged();
                        }
                    }
                    sendEmptyMessageDelayed(0, 200L);
                    return;
                }
                if (msg.what == 1) {
                    if (fragmentAccordRadio.mvtPreSetRec != null || canApp.getPresetStationRecCount() <= 0) {
                        if (fragmentAccordRadio.mvtPreSetRec != null) {
                            fragmentAccordRadio.mvtPreSetRec.clear();
                            fragmentAccordRadio.mvtPreSetRec = null;
                            fragmentAccordRadio.mvtPreSetRec = canApp.getPresetStationRecord();
                            if (fragmentAccordRadio.mPreSetLstAdapter != null) {
                                fragmentAccordRadio.mPreSetLstAdapter.notifyDataSetChanged();
                            }
                        }
                    } else {
                        fragmentAccordRadio.mvtPreSetRec = canApp.getPresetStationRecord();
                        if (fragmentAccordRadio.mPreSetLstAdapter != null) {
                            fragmentAccordRadio.mPreSetLstAdapter.notifyDataSetChanged();
                        }
                    }
                    sendEmptyMessageDelayed(1, 200L);
                    return;
                }
                return;
            }
            sendEmptyMessageDelayed(0, 200L);
        }
    }

    private class FreqRecAdapter extends BaseAdapter {
        private int selectedPosition;

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        private FreqRecAdapter() {
            this.selectedPosition = -1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (FragmentAccordRadio.this.mvtFreqRec == null) {
                return 0;
            }
            return FragmentAccordRadio.this.mvtFreqRec.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (FragmentAccordRadio.this.mvtFreqRec == null || position < 0 || position >= FragmentAccordRadio.this.mvtFreqRec.size()) {
                return null;
            }
            return FragmentAccordRadio.this.mvtFreqRec.get(position);
        }

        public void setSelectedPosition(int position) {
            this.selectedPosition = position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = FragmentAccordRadio.this.getLayoutInflater().inflate(R.layout.bentian_car_freq_item, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(R.id.TvFreqCurrentNum);
            TextView textView2 = (TextView) convertView.findViewById(R.id.TvFrequency);
            if (FragmentAccordRadio.this.mvtFreqRec != null && position >= 0 && position < FragmentAccordRadio.this.mvtFreqRec.size()) {
                stYageRadioInfo.FrequencyListHolder frequencyListHolder = (stYageRadioInfo.FrequencyListHolder) FragmentAccordRadio.this.mvtFreqRec.get(position);
                if (textView != null) {
                    textView.setText(frequencyListHolder.miCurrentNum);
                }
                if (textView2 != null) {
                    textView2.setText(frequencyListHolder.mFrequency);
                }
            }
            if (this.selectedPosition == position) {
                convertView.setBackgroundColor(-12303292);
            } else {
                convertView.setBackgroundColor(0);
            }
            return convertView;
        }
    }

    private class PreSetStationRecAdapter extends BaseAdapter {
        private int selectedPosition;

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        private PreSetStationRecAdapter() {
            this.selectedPosition = -1;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            if (FragmentAccordRadio.this.mvtPreSetRec == null) {
                return 0;
            }
            return FragmentAccordRadio.this.mvtPreSetRec.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (FragmentAccordRadio.this.mvtPreSetRec == null || position < 0 || position >= FragmentAccordRadio.this.mvtPreSetRec.size()) {
                return null;
            }
            return FragmentAccordRadio.this.mvtPreSetRec.get(position);
        }

        public void setSelectedPosition(int position) {
            this.selectedPosition = position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = FragmentAccordRadio.this.getLayoutInflater().inflate(R.layout.bentian_car_preset_station_item, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(R.id.TvPreSetFreqNum);
            TextView textView2 = (TextView) convertView.findViewById(R.id.TvPreSetFrequency);
            if (FragmentAccordRadio.this.mvtPreSetRec != null && position >= 0 && position < FragmentAccordRadio.this.mvtPreSetRec.size()) {
                stYageRadioInfo.PresetStationListHolder presetStationListHolder = (stYageRadioInfo.PresetStationListHolder) FragmentAccordRadio.this.mvtPreSetRec.get(position);
                if (textView != null) {
                    if (presetStationListHolder == null) {
                        Log.e(FragmentAccordRadio.TAG, "data == null");
                    }
                    textView.setText(presetStationListHolder.mPresetNum);
                }
                if (textView2 != null) {
                    textView2.setText(presetStationListHolder.mPresetFrequency);
                }
            }
            return convertView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRadioInfor() {
        String str;
        if (this.mApp == null || this.mApp.getEvtService() == null) {
            return;
        }
        if (m_stYageRadioInfo.byBand == 0) {
            str = "FM " + (((double) m_stYageRadioInfo.iFrequency) / 10.0d) + " MHz";
        } else {
            str = m_stYageRadioInfo.byBand == 16 ? "AM " + m_stYageRadioInfo.iFrequency + " KHz" : "";
        }
        String str2 = "" + str;
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            this.mApp.getEvtService().setValidModeInfor(str2, "", true);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
