package com.szchoiceway.canbus.jly.views;

import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.data.DataEntity;
import com.szchoiceway.canbus.jly.sevice.OnCanServiceInit;
import com.szchoiceway.eventcenter.EventUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class BackCar360PagePresenter implements OnCanServiceInit, IBackCar360PagePresenter {
    private static final String TAG = "BackCar360PagePresenter";
    private Handler handler;
    private IBackCar360PageView iBackCar360PageView;
    private IJLYService ijlyService;
    private int otherCameraIndex = 1;

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PagePresenter
    public void customQuanhouEvt() {
    }

    @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
    public String geSaveFileName() {
        return TAG;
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

    public BackCar360PagePresenter(IBackCar360PageView iBackCar360PageView, Handler mainHandler) {
        this.iBackCar360PageView = iBackCar360PageView;
        this.handler = mainHandler;
    }

    private void requestCameraData() {
        IJLYService iJLYService = this.ijlyService;
        if (iJLYService != null) {
            try {
                iJLYService.SendCmdLstToCanbus(new byte[]{-112, 1, 2});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
    public void onReceiveData(final byte[] bytes) {
        Log.e(TAG, "=====onReceiveData=======" + EventUtils.bytesToHexString(bytes));
        final int i = bytes[1] & 255;
        this.handler.post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.BackCar360PagePresenter.1
            @Override // java.lang.Runnable
            public void run() {
                if (i == 2) {
                    int i2 = bytes[3] & 255;
                    BackCar360PagePresenter.this.otherCameraIndex = i2;
                    switch (i2) {
                        case 1:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt01();
                            }
                            break;
                        case 2:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt02();
                            }
                            break;
                        case 3:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt03();
                            }
                            break;
                        case 4:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt04();
                            }
                            break;
                        case 5:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt05();
                            }
                            break;
                        case 6:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt06();
                            }
                            break;
                        case 7:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt07();
                            }
                            break;
                        case 8:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt08();
                            }
                            break;
                        case 9:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt09();
                            }
                            break;
                        case 10:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt10();
                            }
                            break;
                        case 11:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt11();
                            }
                            break;
                        case 12:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt12();
                            }
                            break;
                        case 13:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt13();
                            }
                            break;
                        case 14:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt14();
                            }
                            break;
                        case 15:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt15();
                            }
                            break;
                        case 16:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt16();
                            }
                            break;
                        case 17:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt17();
                            }
                            break;
                        case 18:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt18();
                            }
                            break;
                        case 19:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt19();
                            }
                            break;
                        case 20:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt20();
                            }
                            break;
                        case 21:
                            if (BackCar360PagePresenter.this.iBackCar360PageView != null) {
                                BackCar360PagePresenter.this.iBackCar360PageView.notify360StateEvt21();
                            }
                            break;
                    }
                }
            }
        });
    }

    @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
    public void onConnectCanBus(IJLYService ijryService) {
        this.ijlyService = ijryService;
        requestCameraData();
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PagePresenter
    public void customQuanjingEvt() {
        IJLYService iJLYService = this.ijlyService;
        if (iJLYService != null) {
            try {
                iJLYService.SendCmdLstToCanbus(new byte[]{2, 1, 11});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PagePresenter
    public void customQuanEvt() {
        IJLYService iJLYService = this.ijlyService;
        if (iJLYService != null) {
            try {
                iJLYService.SendCmdLstToCanbus(new byte[]{2, 1, 6});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PagePresenter
    public void customShuxianEvt() {
        IJLYService iJLYService = this.ijlyService;
        if (iJLYService != null) {
            try {
                iJLYService.SendCmdLstToCanbus(new byte[]{2, 1, 7});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PagePresenter
    public void customQianshiEvt() {
        IJLYService iJLYService = this.ijlyService;
        if (iJLYService != null) {
            try {
                iJLYService.SendCmdLstToCanbus(new byte[]{2, 1, 17});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PagePresenter
    public void customHoushiEvt() {
        IJLYService iJLYService = this.ijlyService;
        if (iJLYService != null) {
            try {
                iJLYService.SendCmdLstToCanbus(new byte[]{2, 1, 18});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PagePresenter
    public void customHengxianEvt() {
        IJLYService iJLYService = this.ijlyService;
        if (iJLYService != null) {
            try {
                iJLYService.SendCmdLstToCanbus(new byte[]{2, 1, 7});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PagePresenter
    public void customOtherEvt() {
        IJLYService iJLYService = this.ijlyService;
        if (iJLYService != null) {
            try {
                int i = this.otherCameraIndex + 1;
                this.otherCameraIndex = i;
                if (i > 20) {
                    this.otherCameraIndex = 1;
                }
                iJLYService.SendCmdLstToCanbus(new byte[]{2, 1, (byte) this.otherCameraIndex});
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PagePresenter
    public int getCurCameraType() {
        return this.otherCameraIndex;
    }
}
