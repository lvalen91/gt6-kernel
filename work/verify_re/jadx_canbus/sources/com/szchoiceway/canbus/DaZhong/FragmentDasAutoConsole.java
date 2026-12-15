package com.szchoiceway.canbus.DaZhong;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.SysProviderOpt;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentDasAutoConsole extends FragmentCanBase implements DasAutoCarSetAdapter.CarSetClickListener, View.OnClickListener {
    private static int HEAD_CHAR0 = 90;
    private static int HEAD_CHAR1 = 165;
    public static final String TAG = "FragmentDasAutoConsole";
    private static boolean bGolf7Enable = false;
    private static byte[] datesSendCan = {-53, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public static DasAutoEntity mDasAutoEntity = new DasAutoEntity();
    private View mView = null;
    private boolean mInitVar = false;
    private ListView mLvConsoleList = null;
    private DasAutoCarSetAdapter adapter = null;
    private DateAndTimeEntity mDateAndTimeEntity = new DateAndTimeEntity();
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.DaZhong.FragmentDasAutoConsole.3
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentDasAutoConsole.getmDasAutoEntity();
            FragmentDasAutoConsole.this.OnRefreshSetDataInfor();
            Log.i(FragmentDasAutoConsole.TAG, "action = " + EventUtils.bytesToHexString(FragmentDasAutoConsole.mDasAutoEntity.tyres));
        }
    };

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.mInitVar = true;
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        String str = TAG;
        Log.i(str, "onResume()");
        super.onResume();
        if (this.mInitVar) {
            Log.d(str, "mInitVar = true");
            new Thread(new Runnable() { // from class: com.szchoiceway.canbus.DaZhong.FragmentDasAutoConsole.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(FragmentDasAutoConsole.TAG, "Thread run");
                    byte[] bArr = {106, 5, 1, -61};
                    FragmentDasAutoConsole.this.sendVWCanData(bArr);
                    bArr[3] = 70;
                    FragmentDasAutoConsole.this.sendVWCanData(bArr);
                    bArr[3] = 72;
                    FragmentDasAutoConsole.this.sendVWCanData(bArr);
                    bArr[3] = 100;
                    FragmentDasAutoConsole.this.sendVWCanData(bArr);
                    bArr[3] = 113;
                    FragmentDasAutoConsole.this.sendVWCanData(bArr);
                    bArr[3] = Golf7CanService.DT_GOLF7_UNIT_INFOR;
                    FragmentDasAutoConsole.this.sendVWCanData(bArr);
                    FragmentDasAutoConsole.this.mhandler.sendEmptyMessageDelayed(4096, 0L);
                }
            }).start();
            this.mInitVar = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_das_auto_console, (ViewGroup) null, false);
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
        ListView listView = (ListView) view.findViewById(R.id.LvConsoleList);
        this.mLvConsoleList = listView;
        if (listView != null) {
            if (this.adapter == null) {
                this.adapter = new DasAutoCarSetAdapter(getContext(), bGolf7Enable);
            }
            this.adapter.setOnCarSetListener(this);
            this.mLvConsoleList.setAdapter((ListAdapter) this.adapter);
        }
        this.mDateAndTimeEntity.dataAndTime_args1 = this.mProvider.getRecordInteger(SysProviderOpt.dataAndTime_args1, 0);
        this.mDateAndTimeEntity.dataAndTime_args2 = this.mProvider.getRecordInteger(SysProviderOpt.dataAndTime_args2, 0);
        this.mDateAndTimeEntity.dataAndTime_args3 = this.mProvider.getRecordInteger(SysProviderOpt.dataAndTime_args3, 0);
        this.mDateAndTimeEntity.dataAndTime_args4 = this.mProvider.getRecordInteger(SysProviderOpt.dataAndTime_args4, 0);
        this.mDateAndTimeEntity.dataAndTime_args5 = this.mProvider.getRecordInteger(SysProviderOpt.dataAndTime_args5, 0);
        this.mDateAndTimeEntity.dataAndTime_args6 = this.mProvider.getRecordInteger(SysProviderOpt.dataAndTime_args6, 0);
        this.mDateAndTimeEntity.dataAndTime_args7 = this.mProvider.getRecordInteger(SysProviderOpt.dataAndTime_args7, 0);
        this.mDateAndTimeEntity.dataAndTime_args8 = this.mProvider.getRecordInteger(SysProviderOpt.dataAndTime_args8, 0);
        this.mDateAndTimeEntity.dataAndTime_args9 = this.mProvider.getRecordInteger(SysProviderOpt.dataAndTime_args9, 0);
        this.mDateAndTimeEntity.dataAndTime_args10 = this.mProvider.getRecordInteger(SysProviderOpt.dataAndTime_args10, 1);
        datesSendCan[1] = (byte) this.mDateAndTimeEntity.dataAndTime_args1;
        datesSendCan[2] = (byte) this.mDateAndTimeEntity.dataAndTime_args2;
        datesSendCan[3] = (byte) this.mDateAndTimeEntity.dataAndTime_args3;
        datesSendCan[4] = (byte) this.mDateAndTimeEntity.dataAndTime_args4;
        datesSendCan[6] = (byte) this.mDateAndTimeEntity.dataAndTime_args6;
        datesSendCan[7] = (byte) this.mDateAndTimeEntity.dataAndTime_args7;
        datesSendCan[8] = (byte) this.mDateAndTimeEntity.dataAndTime_args8;
        datesSendCan[9] = (byte) this.mDateAndTimeEntity.dataAndTime_args9;
        datesSendCan[10] = (byte) this.mDateAndTimeEntity.dataAndTime_args10;
    }

    public static void getmDasAutoEntity() {
        mDasAutoEntity = DasAutoCan.getmDasAutoEntity();
    }

    @Override // com.szchoiceway.canbus.DaZhong.DasAutoCarSetAdapter.CarSetClickListener
    public void onItemClick(int position, boolean isNext) {
        switch (position) {
            case 1:
                if (isNext) {
                    sendVWCanData(new byte[]{75, 2, 1});
                } else {
                    sendVWCanData(new byte[]{75, 2, 0});
                }
                break;
            case 2:
                if (isNext) {
                    mDasAutoEntity.tyre_ags3++;
                    if (mDasAutoEntity.tyre_ags3 > 250) {
                        mDasAutoEntity.tyre_ags3 = 250;
                    }
                    sendVWCanData(new byte[]{75, 3, (byte) mDasAutoEntity.tyre_ags3});
                } else {
                    mDasAutoEntity.tyre_ags3--;
                    if (mDasAutoEntity.tyre_ags3 < 0) {
                        mDasAutoEntity.tyre_ags3 = 0;
                    }
                    sendVWCanData(new byte[]{75, 3, (byte) mDasAutoEntity.tyre_ags3});
                }
                break;
            case 3:
                if (isNext) {
                    sendVWCanData(new byte[]{77, 1, 1});
                } else {
                    sendVWCanData(new byte[]{77, 1, 0});
                }
                break;
            case 5:
                if (isNext) {
                    sendVWCanData(new byte[]{109, 16, 1});
                } else {
                    sendVWCanData(new byte[]{109, 16, 0});
                }
                break;
            case 6:
                if (isNext) {
                    mDasAutoEntity.light_args12 += 10;
                    if (mDasAutoEntity.light_args12 > 100) {
                        mDasAutoEntity.light_args12 = 100;
                    }
                    sendVWCanData(new byte[]{109, 15, (byte) mDasAutoEntity.light_args12});
                } else {
                    mDasAutoEntity.light_args12 -= 10;
                    if (mDasAutoEntity.light_args12 < 0) {
                        mDasAutoEntity.light_args12 = 0;
                    }
                    sendVWCanData(new byte[]{109, 15, (byte) mDasAutoEntity.light_args12});
                }
                break;
            case 7:
                if (isNext) {
                    mDasAutoEntity.light_args10++;
                    if (mDasAutoEntity.light_args10 > 3) {
                        mDasAutoEntity.light_args10 = 3;
                    }
                    sendVWCanData(new byte[]{109, 13, (byte) mDasAutoEntity.light_args10});
                } else {
                    mDasAutoEntity.light_args10--;
                    if (mDasAutoEntity.light_args10 < 1) {
                        mDasAutoEntity.light_args10 = 1;
                    }
                    sendVWCanData(new byte[]{109, 13, (byte) mDasAutoEntity.light_args10});
                }
                break;
            case 8:
                if (isNext) {
                    mDasAutoEntity.light_args11++;
                    if (mDasAutoEntity.light_args11 > 3) {
                        mDasAutoEntity.light_args11 = 3;
                    }
                    sendVWCanData(new byte[]{109, 14, (byte) mDasAutoEntity.light_args11});
                } else {
                    mDasAutoEntity.light_args11--;
                    if (mDasAutoEntity.light_args11 < 1) {
                        mDasAutoEntity.light_args11 = 1;
                    }
                    sendVWCanData(new byte[]{109, 14, (byte) mDasAutoEntity.light_args11});
                }
                break;
            case 9:
                if (isNext) {
                    mDasAutoEntity.light_args13 += 10;
                    if (mDasAutoEntity.light_args13 > 100) {
                        mDasAutoEntity.light_args13 = 100;
                    }
                    sendVWCanData(new byte[]{109, 17, (byte) mDasAutoEntity.light_args13});
                } else {
                    mDasAutoEntity.light_args13 -= 10;
                    if (mDasAutoEntity.light_args13 < 0) {
                        mDasAutoEntity.light_args13 = 0;
                    }
                    sendVWCanData(new byte[]{109, 17, (byte) mDasAutoEntity.light_args13});
                }
                break;
            case 10:
                if (isNext) {
                    sendVWCanData(new byte[]{109, 19, 1});
                } else {
                    sendVWCanData(new byte[]{109, 19, 0});
                }
                break;
            case 11:
                if (isNext) {
                    sendVWCanData(new byte[]{109, 18, 1});
                } else {
                    sendVWCanData(new byte[]{109, 18, 0});
                }
                break;
            case 13:
                if (isNext) {
                    sendVWCanData(new byte[]{111, 1, 1});
                } else {
                    sendVWCanData(new byte[]{111, 1, 0});
                }
                break;
            case 14:
                if (isNext) {
                    sendVWCanData(new byte[]{111, 2, 1});
                } else {
                    sendVWCanData(new byte[]{111, 2, 0});
                }
                break;
            case 15:
                if (isNext) {
                    sendVWCanData(new byte[]{111, 3, 1});
                } else {
                    sendVWCanData(new byte[]{111, 3, 0});
                }
                break;
            case 16:
                if (isNext) {
                    sendVWCanData(new byte[]{111, 5, 1});
                } else {
                    sendVWCanData(new byte[]{111, 5, 0});
                }
                break;
            case 17:
                if (isNext) {
                    sendVWCanData(new byte[]{111, 6, 1});
                } else {
                    sendVWCanData(new byte[]{111, 6, 0});
                }
                break;
            case 18:
                if (isNext) {
                    sendVWCanData(new byte[]{111, 7, 1});
                } else {
                    sendVWCanData(new byte[]{111, 7, 0});
                }
                break;
            case 19:
                if (isNext) {
                    sendVWCanData(new byte[]{111, 8, 1});
                } else {
                    sendVWCanData(new byte[]{111, 8, 0});
                }
                break;
            case 21:
                if (isNext) {
                    sendVWCanData(new byte[]{122, 5, 1});
                } else {
                    sendVWCanData(new byte[]{122, 5, 0});
                }
                break;
            case 22:
                if (isNext) {
                    mDasAutoEntity.mealugeWainings_args3++;
                    if (mDasAutoEntity.mealugeWainings_args3 > 9) {
                        mDasAutoEntity.mealugeWainings_args3 = 9;
                    }
                    sendVWCanData(new byte[]{122, 1, (byte) mDasAutoEntity.mealugeWainings_args3});
                } else {
                    mDasAutoEntity.mealugeWainings_args3--;
                    if (mDasAutoEntity.mealugeWainings_args3 < 1) {
                        mDasAutoEntity.mealugeWainings_args3 = 1;
                    }
                    sendVWCanData(new byte[]{122, 1, (byte) mDasAutoEntity.mealugeWainings_args3});
                }
                break;
            case 23:
                if (isNext) {
                    mDasAutoEntity.mealugeWainings_args4++;
                    if (mDasAutoEntity.mealugeWainings_args4 > 9) {
                        mDasAutoEntity.mealugeWainings_args4 = 9;
                    }
                    sendVWCanData(new byte[]{122, 2, (byte) mDasAutoEntity.mealugeWainings_args4});
                } else {
                    mDasAutoEntity.mealugeWainings_args4--;
                    if (mDasAutoEntity.mealugeWainings_args4 < 1) {
                        mDasAutoEntity.mealugeWainings_args4 = 1;
                    }
                    sendVWCanData(new byte[]{122, 2, (byte) mDasAutoEntity.mealugeWainings_args4});
                }
                break;
            case 24:
                if (isNext) {
                    mDasAutoEntity.mealugeWainings_args5++;
                    if (mDasAutoEntity.mealugeWainings_args5 > 9) {
                        mDasAutoEntity.mealugeWainings_args5 = 9;
                    }
                    sendVWCanData(new byte[]{122, 3, (byte) mDasAutoEntity.mealugeWainings_args5});
                } else {
                    mDasAutoEntity.mealugeWainings_args5--;
                    if (mDasAutoEntity.mealugeWainings_args5 < 1) {
                        mDasAutoEntity.mealugeWainings_args5 = 1;
                    }
                    sendVWCanData(new byte[]{122, 3, (byte) mDasAutoEntity.mealugeWainings_args5});
                }
                break;
            case 25:
                if (isNext) {
                    mDasAutoEntity.mealugeWainings_args6++;
                    if (mDasAutoEntity.mealugeWainings_args6 > 9) {
                        mDasAutoEntity.mealugeWainings_args6 = 9;
                    }
                    sendVWCanData(new byte[]{122, 4, (byte) mDasAutoEntity.mealugeWainings_args6});
                } else {
                    mDasAutoEntity.mealugeWainings_args6--;
                    if (mDasAutoEntity.mealugeWainings_args6 < 1) {
                        mDasAutoEntity.mealugeWainings_args6 = 1;
                    }
                    sendVWCanData(new byte[]{122, 4, (byte) mDasAutoEntity.mealugeWainings_args6});
                }
                break;
            case 27:
                if (!isNext) {
                    mDasAutoEntity.unit_args7--;
                    if (mDasAutoEntity.unit_args7 < 0) {
                        mDasAutoEntity.unit_args7 = 0;
                    }
                } else {
                    mDasAutoEntity.unit_args7++;
                    if (mDasAutoEntity.unit_args7 > 1) {
                        mDasAutoEntity.unit_args7 = 1;
                    }
                }
                byte[] bArr = {-54, 1, 1};
                bArr[2] = (byte) (mDasAutoEntity.unit_args7 + 1);
                sendVWCanData(bArr);
                break;
            case 28:
                if (!isNext) {
                    mDasAutoEntity.unit_args8--;
                    if (mDasAutoEntity.unit_args8 < 0) {
                        mDasAutoEntity.unit_args8 = 0;
                    }
                } else {
                    mDasAutoEntity.unit_args8++;
                    if (mDasAutoEntity.unit_args8 > 1) {
                        mDasAutoEntity.unit_args8 = 1;
                    }
                }
                byte[] bArr2 = {-54, 2, 1};
                bArr2[2] = (byte) (mDasAutoEntity.unit_args8 + 1);
                sendVWCanData(bArr2);
                break;
            case 29:
                if (!isNext) {
                    mDasAutoEntity.unit_args9--;
                    if (mDasAutoEntity.unit_args9 < 0) {
                        mDasAutoEntity.unit_args9 = 0;
                    }
                } else {
                    mDasAutoEntity.unit_args9++;
                    if (mDasAutoEntity.unit_args9 > 1) {
                        mDasAutoEntity.unit_args9 = 1;
                    }
                }
                byte[] bArr3 = {-54, 3, 1};
                bArr3[2] = (byte) (mDasAutoEntity.unit_args9 + 1);
                sendVWCanData(bArr3);
                break;
            case 30:
                if (!isNext) {
                    mDasAutoEntity.unit_args10--;
                    if (mDasAutoEntity.unit_args10 < 0) {
                        mDasAutoEntity.unit_args10 = 2;
                    }
                } else {
                    mDasAutoEntity.unit_args10++;
                    if (mDasAutoEntity.unit_args10 > 2) {
                        mDasAutoEntity.unit_args10 = 0;
                    }
                }
                byte[] bArr4 = {-54, 4, 1};
                bArr4[2] = (byte) (mDasAutoEntity.unit_args10 + 1);
                sendVWCanData(bArr4);
                break;
            case 31:
                if (!isNext) {
                    mDasAutoEntity.unit_args11--;
                    if (mDasAutoEntity.unit_args11 < 0) {
                        mDasAutoEntity.unit_args11 = 3;
                    }
                } else {
                    mDasAutoEntity.unit_args11++;
                    if (mDasAutoEntity.unit_args11 > 3) {
                        mDasAutoEntity.unit_args11 = 0;
                    }
                }
                byte[] bArr5 = {-54, 5, 1};
                bArr5[2] = (byte) (mDasAutoEntity.unit_args11 + 1);
                sendVWCanData(bArr5);
                break;
            case 32:
                if (!isNext) {
                    mDasAutoEntity.unit_args12--;
                    if (mDasAutoEntity.unit_args12 < 0) {
                        mDasAutoEntity.unit_args12 = 2;
                    }
                } else {
                    mDasAutoEntity.unit_args12++;
                    if (mDasAutoEntity.unit_args12 > 2) {
                        mDasAutoEntity.unit_args12 = 0;
                    }
                }
                byte[] bArr6 = {-54, 6, 1};
                bArr6[2] = (byte) (mDasAutoEntity.unit_args12 + 1);
                sendVWCanData(bArr6);
                break;
            case 42:
                if (isNext) {
                    sendVWCanData(new byte[]{-52, 2, 1});
                } else {
                    sendVWCanData(new byte[]{-52, 2, 0});
                }
                break;
            case 43:
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext(), 3);
                builder.setMessage(getString(R.string.lbl_reset_maintenance_information));
                builder.setPositiveButton(R.string.lb_yes, new DialogInterface.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.FragmentDasAutoConsole.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialog, int which) {
                        FragmentDasAutoConsole.this.sendVWCanData(new byte[]{-52, 1, 1});
                    }
                });
                builder.setNegativeButton(R.string.lb_no, (DialogInterface.OnClickListener) null);
                break;
            case 45:
                if (isNext) {
                    datesSendCan[1] = -128;
                    this.mDateAndTimeEntity.dataAndTime_args1 = 128;
                } else {
                    datesSendCan[1] = 0;
                    this.mDateAndTimeEntity.dataAndTime_args1 = 0;
                }
                DasAutoCan.byCmdLst = datesSendCan;
                OnRefreshSetDataInfor();
                this.mProvider.updateRecord(SysProviderOpt.dataAndTime_args1, (datesSendCan[1] & 255) + "");
                break;
            case 46:
                if (isNext) {
                    datesSendCan[4] = -128;
                    this.mDateAndTimeEntity.dataAndTime_args4 = 128;
                } else {
                    datesSendCan[4] = 0;
                    this.mDateAndTimeEntity.dataAndTime_args4 = 0;
                }
                DasAutoCan.byCmdLst = datesSendCan;
                OnRefreshSetDataInfor();
                this.mProvider.updateRecord(SysProviderOpt.dataAndTime_args4, (datesSendCan[4] & 255) + "");
                break;
            case 47:
                if (isNext) {
                    datesSendCan[6] = 1;
                    this.mDateAndTimeEntity.dataAndTime_args6 = 1;
                } else {
                    datesSendCan[6] = 0;
                    this.mDateAndTimeEntity.dataAndTime_args6 = 0;
                }
                DasAutoCan.byCmdLst = datesSendCan;
                OnRefreshSetDataInfor();
                this.mProvider.updateRecord(SysProviderOpt.dataAndTime_args6, (datesSendCan[6] & 255) + "");
                break;
            case 48:
                if (!isNext) {
                    this.mDateAndTimeEntity.dataAndTime_args10--;
                    if (this.mDateAndTimeEntity.dataAndTime_args10 < 1) {
                        this.mDateAndTimeEntity.dataAndTime_args10 = 3;
                    }
                } else {
                    this.mDateAndTimeEntity.dataAndTime_args10++;
                    if (this.mDateAndTimeEntity.dataAndTime_args10 > 3) {
                        this.mDateAndTimeEntity.dataAndTime_args10 = 1;
                    }
                }
                datesSendCan[10] = (byte) this.mDateAndTimeEntity.dataAndTime_args10;
                DasAutoCan.byCmdLst = datesSendCan;
                this.mProvider.updateRecord(SysProviderOpt.dataAndTime_args10, (datesSendCan[10] & 255) + "");
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshSetDataInfor() {
        this.adapter.updateData(mDasAutoEntity, this.mDateAndTimeEntity);
    }

    public void sendVWCanData(byte[] bydata) {
        int length = bydata.length + 4;
        byte[] bArr = new byte[length];
        bArr[0] = (byte) HEAD_CHAR0;
        bArr[1] = (byte) HEAD_CHAR1;
        bArr[2] = (byte) (bydata.length - 1);
        byte b = bArr[2];
        for (int i = 0; i < bydata.length; i++) {
            bArr[i + 3] = bydata[i];
            b = (byte) (b + bydata[i]);
        }
        bArr[length - 1] = (byte) ((b & 255) - 1);
        Log.i(TAG, "sendVWCanData: " + EventUtils.bytesToHexString(bArr));
        try {
            if (this.mApp != null && this.mApp.getEvtService() != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    this.mApp.getEvtService().sendCanbusData(bArr2);
                } else {
                    this.mApp.getEvtService().sendCanbusData(bArr);
                }
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
