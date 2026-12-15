package com.szchoiceway.canbus.jly;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface OnMediaListSelectListener extends IInterface {

    public static class Default implements OnMediaListSelectListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.OnMediaListSelectListener
        public void onSelected(String strSelect, int playIndex) throws RemoteException {
        }
    }

    void onSelected(String strSelect, int playIndex) throws RemoteException;

    public static abstract class Stub extends Binder implements OnMediaListSelectListener {
        private static final String DESCRIPTOR = "com.szchoiceway.canbus.jly.OnMediaListSelectListener";
        static final int TRANSACTION_onSelected = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static OnMediaListSelectListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof OnMediaListSelectListener)) {
                return (OnMediaListSelectListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code != 1) {
                if (code == 1598968902) {
                    reply.writeString(DESCRIPTOR);
                    return true;
                }
                return super.onTransact(code, data, reply, flags);
            }
            data.enforceInterface(DESCRIPTOR);
            onSelected(data.readString(), data.readInt());
            reply.writeNoException();
            return true;
        }

        private static class Proxy implements OnMediaListSelectListener {
            public static OnMediaListSelectListener sDefaultImpl;
            private IBinder mRemote;

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.szchoiceway.canbus.jly.OnMediaListSelectListener
            public void onSelected(String strSelect, int playIndex) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(strSelect);
                    parcelObtain.writeInt(playIndex);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onSelected(strSelect, playIndex);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(OnMediaListSelectListener impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            Proxy.sDefaultImpl = impl;
            return true;
        }

        public static OnMediaListSelectListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
