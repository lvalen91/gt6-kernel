package com.szchoiceway.canbus.jly.views;

import android.os.RemoteException;
import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.data.DataEntity;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class PowerAmpPresenter implements IPowerAmpPresenter {
    private ConcurrentHashMap<Integer, DataEntity> dataEntityConcurrentHashMap;
    private IPowerAmpView iPowerAmpView;
    private IJLYService ijlyService;
    private Runnable setupRun = new Runnable() { // from class: com.szchoiceway.canbus.jly.views.PowerAmpPresenter.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                PowerAmpPresenter.this.ijlyService.SendCmdLstToCanbus(new byte[]{-112, 1, 11});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void onCustomClickMiaoBiao() {
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void onCustomClickVol() {
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void onCustomClickYinxiao() {
    }

    public PowerAmpPresenter(IPowerAmpView iPowerAmpView) {
        this.iPowerAmpView = iPowerAmpView;
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void onCustomChangeSeek0(int progress) {
        ConcurrentHashMap<Integer, DataEntity> concurrentHashMap;
        if (this.ijlyService == null || (concurrentHashMap = this.dataEntityConcurrentHashMap) == null) {
            return;
        }
        try {
            concurrentHashMap.get(0).value = progress;
            this.ijlyService.SendCmdLstToCanbus(new byte[]{11, 2, (byte) this.dataEntityConcurrentHashMap.get(0).id, (byte) this.dataEntityConcurrentHashMap.get(0).value});
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void onCustomChangeSeek1(int progress) {
        ConcurrentHashMap<Integer, DataEntity> concurrentHashMap;
        if (this.ijlyService == null || (concurrentHashMap = this.dataEntityConcurrentHashMap) == null) {
            return;
        }
        try {
            concurrentHashMap.get(1).value = progress;
            this.ijlyService.SendCmdLstToCanbus(new byte[]{11, 2, (byte) this.dataEntityConcurrentHashMap.get(1).id, (byte) this.dataEntityConcurrentHashMap.get(1).value});
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void onCustomChangeSeek2(int progress) {
        ConcurrentHashMap<Integer, DataEntity> concurrentHashMap;
        if (this.ijlyService == null || (concurrentHashMap = this.dataEntityConcurrentHashMap) == null) {
            return;
        }
        try {
            concurrentHashMap.get(2).value = progress;
            this.ijlyService.SendCmdLstToCanbus(new byte[]{11, 2, (byte) this.dataEntityConcurrentHashMap.get(2).id, (byte) this.dataEntityConcurrentHashMap.get(2).value});
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void onCustomClickHuanYao(boolean isCheck) {
        ConcurrentHashMap<Integer, DataEntity> concurrentHashMap;
        if (this.ijlyService == null || (concurrentHashMap = this.dataEntityConcurrentHashMap) == null) {
            return;
        }
        try {
            concurrentHashMap.get(5).value = isCheck ? 1 : 0;
            this.iPowerAmpView.onRefreshHuanyao(isCheck);
            this.ijlyService.SendCmdLstToCanbus(new byte[]{11, 2, (byte) this.dataEntityConcurrentHashMap.get(5).id, (byte) this.dataEntityConcurrentHashMap.get(5).value});
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void sendToCan(int id, int value) {
        ConcurrentHashMap<Integer, DataEntity> concurrentHashMap;
        if (this.ijlyService == null || (concurrentHashMap = this.dataEntityConcurrentHashMap) == null) {
            return;
        }
        try {
            concurrentHashMap.get(Integer.valueOf(id)).value = value;
            this.ijlyService.SendCmdLstToCanbus(new byte[]{11, 2, (byte) id, (byte) value});
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void onCustomClickReset() {
        sendToCan(0, 20);
        sendToCan(1, 15);
        sendToCan(2, 15);
        sendToCan(5, 0);
        sendToCan(3, 15);
        sendToCan(4, 15);
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void setData(ConcurrentHashMap<Integer, DataEntity> showItems) {
        if (showItems == null || showItems.size() == 0) {
            return;
        }
        this.dataEntityConcurrentHashMap = showItems;
        DataEntity dataEntity = showItems.get(0);
        DataEntity dataEntity2 = this.dataEntityConcurrentHashMap.get(1);
        DataEntity dataEntity3 = this.dataEntityConcurrentHashMap.get(2);
        DataEntity dataEntity4 = this.dataEntityConcurrentHashMap.get(5);
        DataEntity dataEntity5 = this.dataEntityConcurrentHashMap.get(3);
        DataEntity dataEntity6 = this.dataEntityConcurrentHashMap.get(4);
        this.iPowerAmpView.onRefreshSeek0(dataEntity.value, dataEntity.maxValue);
        this.iPowerAmpView.onRefreshSeek1(dataEntity2.value, dataEntity2.maxValue);
        this.iPowerAmpView.onRefreshSeek2(dataEntity3.value, dataEntity3.maxValue);
        this.iPowerAmpView.onRefreshHuanyao(dataEntity4.value > 0);
        this.iPowerAmpView.onRefreshBalance(dataEntity5.value, dataEntity6.value);
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void onBindCanbus(IJLYService ijryService) {
        this.ijlyService = ijryService;
        this.setupRun.run();
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpPresenter
    public void customBalanceChange(int bal, int fad) {
        ConcurrentHashMap<Integer, DataEntity> concurrentHashMap = this.dataEntityConcurrentHashMap;
        if (concurrentHashMap == null) {
            return;
        }
        concurrentHashMap.get(3).value = bal;
        this.dataEntityConcurrentHashMap.get(4).value = fad;
        sendToCan(3, bal);
        sendToCan(4, fad);
    }
}
