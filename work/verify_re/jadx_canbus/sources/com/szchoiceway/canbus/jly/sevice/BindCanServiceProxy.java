package com.szchoiceway.canbus.jly.sevice;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.UserHandle;
import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.OnCanDataReceive;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class BindCanServiceProxy {
    private SubConnection connection;
    private Context mContext;
    private IJLYService mIjryService;
    private OnCanReceiveImpl onCanDataReceive;
    private OnCanServiceInit onCanServiceInit;

    public void unBind() {
        OnCanServiceInit onCanServiceInit;
        IJLYService iJLYService = this.mIjryService;
        if (iJLYService != null && this.onCanDataReceive != null && (onCanServiceInit = this.onCanServiceInit) != null) {
            try {
                iJLYService.setOnReceiveCallBack(onCanServiceInit.getReceiveCallBackTag(), null);
                this.onCanDataReceive = null;
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
        SubConnection subConnection = this.connection;
        if (subConnection != null) {
            this.mContext.unbindService(subConnection);
            this.connection = null;
        }
    }

    public void bind(Context context, OnCanServiceInit onCanServiceInit) {
        this.onCanServiceInit = onCanServiceInit;
        this.mContext = context;
        if (this.onCanDataReceive == null) {
            this.onCanDataReceive = new OnCanReceiveImpl(this);
        }
        if (this.connection == null) {
            this.connection = new SubConnection(this);
        }
        context.bindServiceAsUser(new Intent("com.szchoiceway.canbus.jly.sevice.JLYPorscheService").setPackage("com.szchoiceway.canbus"), this.connection, 1, UserHandle.CURRENT);
    }

    private static final class OnCanReceiveImpl extends OnCanDataReceive.Stub {
        private static final String TAG = "OnCanReceiveImpl";
        private final WeakReference<BindCanServiceProxy> weakReference;

        OnCanReceiveImpl(BindCanServiceProxy bindCanServiceProxy) {
            this.weakReference = new WeakReference<>(bindCanServiceProxy);
        }

        @Override // com.szchoiceway.canbus.jly.OnCanDataReceive
        public void onReceiveUpdateData(byte[] bytes) throws RemoteException {
            if (this.weakReference.get() == null || this.weakReference.get().mIjryService == null || this.weakReference.get().onCanServiceInit == null) {
                return;
            }
            this.weakReference.get().onCanServiceInit.onReceiveUpdateData(bytes);
        }

        @Override // com.szchoiceway.canbus.jly.OnCanDataReceive
        public void onReceiveCanData(byte[] bytes) throws RemoteException {
            if (this.weakReference.get() == null || this.weakReference.get().mIjryService == null || this.weakReference.get().onCanServiceInit == null) {
                return;
            }
            this.weakReference.get().onCanServiceInit.onReceiveData(bytes);
        }
    }

    private static final class SubConnection implements ServiceConnection {
        private final WeakReference<BindCanServiceProxy> weakReference;

        SubConnection(BindCanServiceProxy bindCanServiceProxy) {
            this.weakReference = new WeakReference<>(bindCanServiceProxy);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            if (this.weakReference.get() == null) {
                return;
            }
            this.weakReference.get().mIjryService = IJLYService.Stub.asInterface(service);
            if (this.weakReference.get().onCanServiceInit != null) {
                this.weakReference.get().onCanServiceInit.onConnectCanBus(this.weakReference.get().mIjryService);
            }
            if (this.weakReference.get().mIjryService == null || this.weakReference.get().onCanDataReceive == null || this.weakReference.get().onCanServiceInit == null) {
                return;
            }
            try {
                this.weakReference.get().mIjryService.setOnReceiveCallBack(this.weakReference.get().onCanServiceInit.getReceiveCallBackTag(), this.weakReference.get().onCanDataReceive);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            if (this.weakReference.get() == null) {
                return;
            }
            this.weakReference.get().mIjryService = null;
        }
    }
}
