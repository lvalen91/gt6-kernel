package com.szchoiceway.canbus.jly.views;

import android.os.RemoteException;
import android.util.Log;
import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.data.DataEntity;
import com.szchoiceway.canbus.jly.data.MainItemData;
import com.szchoiceway.canbus.jly.sevice.OnCanServiceInit;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class MainPresenter implements IMainPresenter, OnCanServiceInit {
    private static final String TAG = "MainPresenter";
    private IMainView iMainView;
    private IJLYService ijryService;
    private Runnable setupRun = new Runnable() { // from class: com.szchoiceway.canbus.jly.views.MainPresenter.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                MainPresenter.this.ijryService.SendCmdLstToCanbus(new byte[]{-112, 1, 0});
                MainPresenter.this.ijryService.SendCmdLstToCanbus(new byte[]{-112, 1, -10});
                MainPresenter.this.ijryService.SendCmdLstToCanbus(new byte[]{-112, 1, 19});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private IMainModel iMainModel = new MainModel(this);

    @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
    public String geSaveFileName() {
        return null;
    }

    @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
    public String getReceiveCallBackTag() {
        return TAG;
    }

    @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
    public ConcurrentHashMap<Integer, DataEntity> getSaveData() {
        return null;
    }

    @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
    public void onGetCacheFinish(String jsopStr) {
    }

    @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
    public void onReceiveUpdateData(byte[] bytes) {
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainPresenter
    public void start() {
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainPresenter
    public void stop() {
    }

    public MainPresenter(IMainView iMainView) {
        this.iMainView = iMainView;
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainPresenter
    public void sendCmdToCanbus(MainItemData mainItemData) {
        byte[] bArr = mainItemData.bytesToSendCan;
        bArr[3] = (byte) mainItemData.value;
        IJLYService iJLYService = this.ijryService;
        if (iJLYService != null) {
            try {
                iJLYService.SendCmdLstToCanbus(bArr);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
    public void onReceiveData(byte[] bytes) {
        Log.e(TAG, "========onReceiveData==========" + EventUtils.bytesToHexString(bytes));
        if (bytes == null) {
            return;
        }
        try {
            byte b = (byte) (bytes[1] & 255);
            if (b == -10) {
                this.iMainView.listDataChange1(this.iMainModel.getResfreshExtra(bytes));
            } else if (b == 19) {
                this.iMainView.listDataChange0(this.iMainModel.getResfresh(bytes));
            } else if (b == 0) {
                this.iMainView.listDataChange1(this.iMainModel.getResfresh1(bytes));
                this.iMainView.listDataChange2(this.iMainModel.getResfresh2(bytes));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
    public void onConnectCanBus(IJLYService ijryService) {
        this.ijryService = ijryService;
        this.setupRun.run();
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainPresenter
    public void getInitData() {
        IMainView iMainView = this.iMainView;
        iMainView.listDataChange0(this.iMainModel.getInitData0(iMainView.getContext()));
        IMainView iMainView2 = this.iMainView;
        iMainView2.listDataChange1(this.iMainModel.getInitData1(iMainView2.getContext()));
        IMainView iMainView3 = this.iMainView;
        iMainView3.listDataChange2(this.iMainModel.getInitData2(iMainView3.getContext()));
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainPresenter
    public void sendResetCmd() {
        IJLYService iJLYService = this.ijryService;
        if (iJLYService != null) {
            try {
                iJLYService.SendCmdLstToCanbus(new byte[]{0, 2, 17, 0});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IMainPresenter
    public IJLYService getCanService() {
        return this.ijryService;
    }
}
