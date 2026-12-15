package com.szchoiceway.canbus.SanLing;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.szchoiceway.canbus.FengTian.CamryCan;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public class FragmentSanlingAmp extends FragmentCanBase implements MyAdapter.OnItemClick, View.OnClickListener {
    public static final String TAG = "FragmentSanlingAmp";
    private static PowerEntity powerEntity = new PowerEntity();
    private ListView lv_list;
    private View mView = null;
    MyAdapter myAdapter = null;
    MyReciever myReciever = new MyReciever();

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        this.myAdapter = new MyAdapter(getContext());
        getContext().registerReceiver(this.myReciever, new IntentFilter("com.szchoiceway.canbus.test.PowerEntity"));
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        getContext().unregisterReceiver(this.myReciever);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
        byte[] bArr = {-112, 2, 23, 0};
        SendCmdLstToCanbus(bArr);
        bArr[2] = 64;
        SendCmdLstToCanbus(bArr);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_sanling_amp, (ViewGroup) null, false);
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
        ListView listView = (ListView) view.findViewById(R.id.lv_list);
        this.lv_list = listView;
        if (listView != null) {
            listView.setAdapter((ListAdapter) this.myAdapter);
            this.myAdapter.setItemClick(this);
        }
    }

    @Override // com.szchoiceway.canbus.SanLing.MyAdapter.OnItemClick
    public void onItemClic(int position, boolean isPre) {
        switch (position) {
            case 0:
                if (isPre) {
                    powerEntity.currentFAD--;
                    Log.e("phj", "---p---" + powerEntity.currentFAD);
                    if (powerEntity.currentFAD < -11) {
                        powerEntity.currentFAD = 11;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) (powerEntity.currentFAD + 11)});
                } else {
                    powerEntity.currentFAD++;
                    Log.e("phj", "---n---" + powerEntity.currentFAD);
                    if (powerEntity.currentFAD > 11) {
                        powerEntity.currentFAD = -11;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 1, (byte) (powerEntity.currentFAD + 11)});
                }
                break;
            case 1:
                if (isPre) {
                    powerEntity.currentBAL--;
                    if (powerEntity.currentBAL < -11) {
                        powerEntity.currentBAL = 11;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 2, (byte) (powerEntity.currentBAL + 11)});
                } else {
                    powerEntity.currentBAL++;
                    if (powerEntity.currentBAL > 11) {
                        powerEntity.currentBAL = -11;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 2, (byte) (powerEntity.currentBAL + 11)});
                }
                break;
            case 2:
                if (isPre) {
                    powerEntity.equalizer--;
                    if (powerEntity.equalizer < 0) {
                        powerEntity.equalizer = 4;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 3, (byte) powerEntity.equalizer});
                } else {
                    powerEntity.equalizer++;
                    if (powerEntity.equalizer > 4) {
                        powerEntity.equalizer = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 3, (byte) powerEntity.equalizer});
                }
                break;
            case 3:
                if (isPre) {
                    powerEntity.currentBASS--;
                    if (powerEntity.currentBASS < -5) {
                        powerEntity.currentBASS = 5;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 4, (byte) (powerEntity.currentBASS + 7)});
                } else {
                    powerEntity.currentBASS++;
                    if (powerEntity.currentBASS > 5) {
                        powerEntity.currentBASS = -5;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 4, (byte) (powerEntity.currentBASS + 7)});
                }
                break;
            case 4:
                if (isPre) {
                    powerEntity.currentTRE--;
                    if (powerEntity.currentTRE < -5) {
                        powerEntity.currentTRE = 5;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 5, (byte) (powerEntity.currentTRE + 7)});
                } else {
                    powerEntity.currentTRE++;
                    if (powerEntity.currentTRE > 5) {
                        powerEntity.currentTRE = -5;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 5, (byte) (powerEntity.currentTRE + 7)});
                }
                break;
            case 5:
                if (isPre) {
                    powerEntity.currentMTD--;
                    if (powerEntity.currentMTD < -5) {
                        powerEntity.currentMTD = 5;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 6, (byte) (powerEntity.currentMTD + 7)});
                } else {
                    powerEntity.currentMTD++;
                    if (powerEntity.currentMTD > 5) {
                        powerEntity.currentMTD = -5;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 6, (byte) (powerEntity.currentMTD + 7)});
                }
                break;
            case 6:
                if (isPre) {
                    powerEntity.currentPUNCH--;
                    if (powerEntity.currentPUNCH < -3) {
                        powerEntity.currentPUNCH = 3;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) (powerEntity.currentPUNCH + 5)});
                } else {
                    powerEntity.currentPUNCH++;
                    if (powerEntity.currentPUNCH > 3) {
                        powerEntity.currentPUNCH = -3;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 7, (byte) (powerEntity.currentPUNCH + 5)});
                }
                break;
            case 7:
                if (isPre) {
                    powerEntity.vol--;
                    if (powerEntity.vol < 0) {
                        powerEntity.vol = 45;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 8, (byte) powerEntity.vol});
                } else {
                    powerEntity.vol++;
                    if (powerEntity.vol > 45) {
                        powerEntity.vol = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 8, (byte) powerEntity.vol});
                }
                break;
            case 8:
                if (isPre) {
                    powerEntity.currentSurrondType--;
                    if (powerEntity.currentSurrondType < 0) {
                        powerEntity.currentSurrondType = 2;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 10, (byte) powerEntity.currentSurrondType});
                } else {
                    powerEntity.currentSurrondType++;
                    if (powerEntity.currentSurrondType > 2) {
                        powerEntity.currentSurrondType = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 10, (byte) powerEntity.currentSurrondType});
                }
                break;
            case 9:
                if (isPre) {
                    powerEntity.currentListenPosition--;
                    if (powerEntity.currentListenPosition < 0) {
                        powerEntity.currentListenPosition = 2;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 11, (byte) powerEntity.currentListenPosition});
                } else {
                    powerEntity.currentListenPosition++;
                    if (powerEntity.currentListenPosition > 2) {
                        powerEntity.currentListenPosition = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 11, (byte) powerEntity.currentListenPosition});
                }
                break;
            case 10:
                if (isPre) {
                    powerEntity.currentPrimidiaHD--;
                    if (powerEntity.currentPrimidiaHD < 0) {
                        powerEntity.currentPrimidiaHD = 2;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 12, (byte) powerEntity.currentPrimidiaHD});
                } else {
                    powerEntity.currentPrimidiaHD++;
                    if (powerEntity.currentPrimidiaHD > 2) {
                        powerEntity.currentPrimidiaHD = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 12, (byte) powerEntity.currentPrimidiaHD});
                }
                break;
            case 11:
                if (isPre) {
                    powerEntity.currentSCV--;
                    if (powerEntity.currentSCV < 0) {
                        powerEntity.currentSCV = 3;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 13, (byte) powerEntity.currentSCV});
                } else {
                    powerEntity.currentSCV++;
                    if (powerEntity.currentSCV > 3) {
                        powerEntity.currentSCV = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 13, (byte) powerEntity.currentSCV});
                }
                break;
            case 12:
                if (isPre) {
                    powerEntity.currentDolbyVolume--;
                    if (powerEntity.currentDolbyVolume < 0) {
                        powerEntity.currentDolbyVolume = 3;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 14, (byte) powerEntity.currentDolbyVolume});
                } else {
                    powerEntity.currentDolbyVolume++;
                    if (powerEntity.currentDolbyVolume > 3) {
                        powerEntity.currentDolbyVolume = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 14, (byte) powerEntity.currentDolbyVolume});
                }
                break;
            case 13:
                if (isPre) {
                    powerEntity.powerState--;
                    if (powerEntity.powerState < 0) {
                        powerEntity.powerState = 1;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 9, (byte) powerEntity.powerState});
                } else {
                    powerEntity.powerState++;
                    if (powerEntity.powerState > 1) {
                        powerEntity.powerState = 0;
                    }
                    SendCmdLstToCanbus(new byte[]{-124, 2, 9, (byte) powerEntity.powerState});
                }
                break;
        }
        this.myAdapter.update(powerEntity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
    }

    class MyReciever extends BroadcastReceiver {
        MyReciever() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (FragmentSanlingAmp.this.mAirSupplierID == 5) {
                PowerEntity unused = FragmentSanlingAmp.powerEntity = CamryCan.getpowerEntity();
            } else {
                PowerEntity unused2 = FragmentSanlingAmp.powerEntity = OutLanderCan.getpowerEntity();
            }
            FragmentSanlingAmp.this.myAdapter.update(FragmentSanlingAmp.powerEntity);
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
        byte[] bArr;
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr2 = new byte[length];
        bArr2[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr2[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr2[i3]);
        }
        bArr2[czData.length + 1] = (byte) (b ^ 255);
        Log.e("pj", "---------------------" + EventUtils.bytesToHexString(bArr2));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 25) {
                if (this.mAirSupplierID == 5 && this.mCustomerType == 5) {
                    bArr = new byte[length + 1];
                    bArr[0] = 48;
                    ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 1, length);
                } else {
                    bArr = new byte[length + 2];
                    bArr[0] = 13;
                    bArr[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr2, 0, bArr, 2, length);
                }
                this.mApp.getEvtService().sendCanbusData(bArr);
                return;
            }
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
