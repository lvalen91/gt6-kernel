package com.szchoiceway.canbus.jly;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface OnCanDataReceive extends IInterface {

    public static class Default implements OnCanDataReceive {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.OnCanDataReceive
        public void onReceiveCanData(byte[] bytes) throws RemoteException {
        }

        @Override // com.szchoiceway.canbus.jly.OnCanDataReceive
        public void onReceiveUpdateData(byte[] bytes) throws RemoteException {
        }
    }

    void onReceiveCanData(byte[] bytes) throws RemoteException;

    void onReceiveUpdateData(byte[] bytes) throws RemoteException;

    public static abstract class Stub extends Binder implements OnCanDataReceive {
        private static final String DESCRIPTOR = "com.szchoiceway.canbus.jly.OnCanDataReceive";
        static final int TRANSACTION_onReceiveCanData = 2;
        static final int TRANSACTION_onReceiveUpdateData = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static OnCanDataReceive asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof OnCanDataReceive)) {
                return (OnCanDataReceive) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1) {
                data.enforceInterface(DESCRIPTOR);
                onReceiveUpdateData(data.createByteArray());
                reply.writeNoException();
                return true;
            }
            if (code != 2) {
                if (code == 1598968902) {
                    reply.writeString(DESCRIPTOR);
                    return true;
                }
                return super.onTransact(code, data, reply, flags);
            }
            data.enforceInterface(DESCRIPTOR);
            onReceiveCanData(data.createByteArray());
            reply.writeNoException();
            return true;
        }

        private static class Proxy implements OnCanDataReceive {
            public static OnCanDataReceive sDefaultImpl;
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

            @Override // com.szchoiceway.canbus.jly.OnCanDataReceive
            public void onReceiveUpdateData(byte[] bytes) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bytes);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onReceiveUpdateData(bytes);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.OnCanDataReceive
            public void onReceiveCanData(byte[] bytes) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bytes);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onReceiveCanData(bytes);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(OnCanDataReceive impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            Proxy.sDefaultImpl = impl;
            return true;
        }

        public static OnCanDataReceive getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
