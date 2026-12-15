package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.Xmodem.OnCanMcuUpdateEvt;
import com.szchoiceway.canbus.jly.Xmodem.Xmodem;
import com.szchoiceway.canbus.jly.sevice.JLYPorscheService;
import com.szchoiceway.canbus.jly.sevice.OnCanServiceInit;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class CanUpdateView extends BaseViewImpl {
    private static final String TAG = "CanUpdateView";
    private static String gpscard_dir;
    private static String mediacard_dir;
    private static String usb_dir;
    public static String usb_dir1;
    public static String usb_dir2;
    public static String usb_dir3;
    private View btn_startUpdate;
    private View ll_progress;
    private ProgressBar pbUpdate;
    private View rl_show_tip;
    private TextView tv_update_progress;

    public CanUpdateView(Context context) {
        super(context);
    }

    public CanUpdateView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public CanUpdateView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public CanUpdateView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showProgress(boolean isShow) {
        if (isShow) {
            View view = this.ll_progress;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.rl_show_tip;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = this.ll_progress;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        View view4 = this.rl_show_tip;
        if (view4 != null) {
            view4.setVisibility(0);
        }
    }

    private void initView(View view) {
        this.pbUpdate = (ProgressBar) view.findViewById(R.id.pbUpdate);
        this.btn_startUpdate = view.findViewById(R.id.btn_startUpdate);
        this.ll_progress = view.findViewById(R.id.ll_progress);
        this.rl_show_tip = view.findViewById(R.id.rl_show_tip);
        this.tv_update_progress = (TextView) view.findViewById(R.id.tv_update_progress);
        View viewFindViewById = view.findViewById(R.id.btn_CancelUpdate);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.jly.views.CanUpdateView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    CanUpdateView.this.callBackEvt();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callBackEvt() {
        JLYPorscheService.sendBroadcastCanKeyExtra(this.mContext, "com.choiceway.eventcenter.EventUtils.ZXW_CAN_KEY_EVT", 85);
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseView
    protected View onViewCreated() {
        View view = getView(R.layout.jly_can_update_view_child);
        initView(view);
        return view;
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseViewImpl
    protected OnCanServiceInit bindCanService() {
        return new OnCanServiceInitImpl(this);
    }

    private static final class OnCanServiceInitImpl implements OnCanServiceInit {
        private Xmodem.IXmodemState iXmodemState;
        private IJLYService ijryService;
        private OnCanMcuUpdateEvt onCanMcuUpdateEvt;
        private final WeakReference<CanUpdateView> weakReference;
        private Xmodem xmodem;

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public String geSaveFileName() {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public String getReceiveCallBackTag() {
            return CanUpdateView.TAG;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public ConcurrentHashMap getSaveData() {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onGetCacheFinish(String strJson) {
        }

        OnCanServiceInitImpl(CanUpdateView canUpdateView) {
            this.weakReference = new WeakReference<>(canUpdateView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Handler getMainHandler() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().getMainHandler();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public File getUpdateFile() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().getUpdateFile();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Context getContext() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().getContext();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Xmodem getXmodem() {
            if (this.weakReference.get() != null) {
                return this.xmodem;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ProgressBar getUpdateSeek() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().pbUpdate;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public TextView getUpdateText() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().tv_update_progress;
            }
            return null;
        }

        private View getBtnUpdate() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().btn_startUpdate;
            }
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onReceiveData(final byte[] bytes) {
            if ((bytes[1] & 255) != 254 || getMainHandler() == null) {
                return;
            }
            getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.CanUpdateView.OnCanServiceInitImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    byte[] bArr = bytes;
                    if (bArr.length <= 3 || (bArr[3] & 255) != 1) {
                        return;
                    }
                    if (OnCanServiceInitImpl.this.getUpdateFile() == null) {
                        Toast.makeText(OnCanServiceInitImpl.this.getContext(), "File not exist!!", 0).show();
                    } else if (OnCanServiceInitImpl.this.getXmodem() != null) {
                        OnCanServiceInitImpl.this.getXmodem().send(OnCanServiceInitImpl.this.getUpdateFile().getAbsolutePath());
                    }
                }
            });
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onReceiveUpdateData(byte[] bytes) {
            try {
                if (getXmodem() != null) {
                    getXmodem().onReceive(bytes);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onConnectCanBus(IJLYService ijryService) {
            this.ijryService = ijryService;
            if (this.onCanMcuUpdateEvt == null) {
                this.onCanMcuUpdateEvt = new OnCanMcuUpdateEvt() { // from class: com.szchoiceway.canbus.jly.views.CanUpdateView.OnCanServiceInitImpl.2
                    @Override // com.szchoiceway.canbus.jly.Xmodem.OnCanMcuUpdateEvt
                    public void onUpdate(byte[] bytes) {
                        try {
                            if (OnCanServiceInitImpl.this.getCanService() != null) {
                                OnCanServiceInitImpl.this.getCanService().sendCanUpdateData(bytes);
                            }
                        } catch (RemoteException e) {
                            e.printStackTrace();
                        }
                    }
                };
            }
            if (this.iXmodemState == null) {
                this.iXmodemState = new Xmodem.IXmodemState() { // from class: com.szchoiceway.canbus.jly.views.CanUpdateView.OnCanServiceInitImpl.3
                    @Override // com.szchoiceway.canbus.jly.Xmodem.Xmodem.IXmodemState
                    public void start() {
                        if (OnCanServiceInitImpl.this.getMainHandler() != null) {
                            OnCanServiceInitImpl.this.getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.CanUpdateView.OnCanServiceInitImpl.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Toast.makeText(OnCanServiceInitImpl.this.getContext(), "升级开始，请勿退出当前界面或断开电源。。", 0).show();
                                    if (OnCanServiceInitImpl.this.xmodem != null && OnCanServiceInitImpl.this.getCanService() != null) {
                                        try {
                                            OnCanServiceInitImpl.this.getCanService().enterUpdateMode(true);
                                        } catch (RemoteException e) {
                                            e.printStackTrace();
                                        }
                                    }
                                    if (OnCanServiceInitImpl.this.getUpdateSeek() != null) {
                                        OnCanServiceInitImpl.this.getUpdateSeek().setProgress(0);
                                        OnCanServiceInitImpl.this.getUpdateSeek().setMax(100);
                                    }
                                    if (OnCanServiceInitImpl.this.getUpdateText() != null) {
                                        OnCanServiceInitImpl.this.getUpdateText().setText("wait can response..");
                                    }
                                    if (getCarSetView() != null) {
                                        getCarSetView().showProgress(true);
                                    }
                                }
                            });
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public CanUpdateView getCarSetView() {
                        if (OnCanServiceInitImpl.this.weakReference.get() != null) {
                            return (CanUpdateView) OnCanServiceInitImpl.this.weakReference.get();
                        }
                        return null;
                    }

                    @Override // com.szchoiceway.canbus.jly.Xmodem.Xmodem.IXmodemState
                    public void success() {
                        if (getCarSetView() != null) {
                            getCarSetView().callBackEvt();
                        }
                        if (OnCanServiceInitImpl.this.getMainHandler() != null) {
                            OnCanServiceInitImpl.this.getMainHandler().postDelayed(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.CanUpdateView.OnCanServiceInitImpl.3.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    Toast.makeText(OnCanServiceInitImpl.this.getContext(), "升级成功", 0).show();
                                    if (OnCanServiceInitImpl.this.xmodem == null || OnCanServiceInitImpl.this.getCanService() == null) {
                                        return;
                                    }
                                    try {
                                        OnCanServiceInitImpl.this.getCanService().enterUpdateMode(false);
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                }
                            }, 0L);
                        }
                    }

                    @Override // com.szchoiceway.canbus.jly.Xmodem.Xmodem.IXmodemState
                    public void error() {
                        if (OnCanServiceInitImpl.this.getMainHandler() != null) {
                            OnCanServiceInitImpl.this.getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.CanUpdateView.OnCanServiceInitImpl.3.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    Toast.makeText(OnCanServiceInitImpl.this.getContext(), "升级错误", 0).show();
                                    if (OnCanServiceInitImpl.this.xmodem != null && OnCanServiceInitImpl.this.getCanService() != null) {
                                        try {
                                            OnCanServiceInitImpl.this.getCanService().enterUpdateMode(false);
                                        } catch (RemoteException e) {
                                            e.printStackTrace();
                                        }
                                    }
                                    if (getCarSetView() != null) {
                                        getCarSetView().showProgress(false);
                                    }
                                }
                            });
                        }
                    }

                    @Override // com.szchoiceway.canbus.jly.Xmodem.Xmodem.IXmodemState
                    public void timeOut() {
                        if (OnCanServiceInitImpl.this.getMainHandler() != null) {
                            OnCanServiceInitImpl.this.getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.CanUpdateView.OnCanServiceInitImpl.3.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    Toast.makeText(OnCanServiceInitImpl.this.getContext(), "Can响应超时！！", 0).show();
                                    if (OnCanServiceInitImpl.this.xmodem != null && OnCanServiceInitImpl.this.getCanService() != null) {
                                        try {
                                            OnCanServiceInitImpl.this.getCanService().enterUpdateMode(false);
                                        } catch (RemoteException e) {
                                            e.printStackTrace();
                                        }
                                    }
                                    if (getCarSetView() != null) {
                                        getCarSetView().showProgress(false);
                                    }
                                }
                            });
                        }
                    }

                    @Override // com.szchoiceway.canbus.jly.Xmodem.Xmodem.IXmodemState
                    public void progress(final byte value) {
                        if (OnCanServiceInitImpl.this.getMainHandler() != null) {
                            OnCanServiceInitImpl.this.getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.CanUpdateView.OnCanServiceInitImpl.3.5
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (OnCanServiceInitImpl.this.getUpdateSeek() != null) {
                                        OnCanServiceInitImpl.this.getUpdateSeek().setProgress(value, true);
                                    }
                                    if (OnCanServiceInitImpl.this.getUpdateText() != null) {
                                        OnCanServiceInitImpl.this.getUpdateText().setText("during upgrade...\t\t\t" + ((int) value) + "\t%");
                                    }
                                }
                            });
                        }
                    }
                };
            }
            if (this.xmodem == null) {
                this.xmodem = new Xmodem(this.onCanMcuUpdateEvt, this.iXmodemState);
            }
            if (getBtnUpdate() != null) {
                getBtnUpdate().setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.jly.views.CanUpdateView.OnCanServiceInitImpl.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        File updateFile = OnCanServiceInitImpl.this.getUpdateFile();
                        if (updateFile == null) {
                            Toast.makeText(OnCanServiceInitImpl.this.getContext(), "升级文件不存在！！", 0).show();
                            return;
                        }
                        if (OnCanServiceInitImpl.this.getCanService() != null) {
                            try {
                                byte[] bArrIntToBytes2 = ((CanUpdateView) OnCanServiceInitImpl.this.weakReference.get()).intToBytes2((int) updateFile.length());
                                OnCanServiceInitImpl.this.getCanService().SendCmdLstToCanbus(new byte[]{-1, 4, 1, bArrIntToBytes2[1], bArrIntToBytes2[2], bArrIntToBytes2[3]});
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }
                        if (OnCanServiceInitImpl.this.xmodem != null) {
                            OnCanServiceInitImpl.this.xmodem.send(updateFile.getAbsolutePath());
                        }
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public IJLYService getCanService() {
            return this.ijryService;
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 25) {
            gpscard_dir = "/mnt/external_sd1/";
            mediacard_dir = "/mnt/external_sd0/";
            usb_dir = "/mnt/usb_storage/";
            usb_dir1 = "/mnt/usb_storage1/";
            usb_dir2 = "/mnt/usb_storage2/";
            usb_dir3 = "/mnt/usb_storage3/";
        }
        int i = Build.VERSION.SDK_INT;
        gpscard_dir = "/storage/external_sd1/";
        mediacard_dir = "/storage/external_sd0/";
        usb_dir = "/storage/usb_storage/";
        usb_dir1 = "/storage/usb_storage1/";
        usb_dir2 = "/storage/usb_storage2/";
        usb_dir3 = "/storage/usb_storage3/";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] intToBytes2(int n) {
        byte[] bArr = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr[i] = (byte) (n >> (24 - (i * 8)));
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File getUpdateFile() {
        File file = new File(gpscard_dir + "jly_can_canupdate.bin");
        if (file.exists()) {
            return file;
        }
        File file2 = new File(mediacard_dir + "jly_can_canupdate.bin");
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(usb_dir + "jly_can_canupdate.bin");
        if (file3.exists()) {
            return file3;
        }
        File file4 = new File(usb_dir1 + "jly_can_canupdate.bin");
        if (file4.exists()) {
            return file4;
        }
        File file5 = new File("/data/local/jly_can_canupdate.bin");
        if (file5.exists()) {
            return file5;
        }
        Log.i(TAG, "not has simple can upgrade file exists.");
        return null;
    }
}
