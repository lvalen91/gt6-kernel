package com.szchoiceway.eventcenter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface ICallbackfn extends IInterface {

    public static class Default implements ICallbackfn {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public boolean checkIsActive() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICallbackfn
        public void notifyEvt(int i, int i2, int i3, byte[] bArr, String str) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ICallbackfn {
        private static final String DESCRIPTOR = "com.szchoiceway.eventcenter.ICallbackfn";
        static final int TRANSACTION_checkIsActive = 2;
        static final int TRANSACTION_notifyEvt = 1;

        private static class Proxy implements ICallbackfn {
            public static ICallbackfn sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.szchoiceway.eventcenter.ICallbackfn
            public boolean checkIsActive() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().checkIsActive();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.szchoiceway.eventcenter.ICallbackfn
            public void notifyEvt(int i, int i2, int i3, byte[] bArr, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().notifyEvt(i, i2, i3, bArr, str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICallbackfn asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ICallbackfn)) ? new Proxy(iBinder) : (ICallbackfn) iInterfaceQueryLocalInterface;
        }

        public static ICallbackfn getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICallbackfn iCallbackfn) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iCallbackfn == null) {
                return false;
            }
            Proxy.sDefaultImpl = iCallbackfn;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                notifyEvt(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.createByteArray(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            boolean zCheckIsActive = checkIsActive();
            parcel2.writeNoException();
            parcel2.writeInt(zCheckIsActive ? 1 : 0);
            return true;
        }
    }

    boolean checkIsActive() throws RemoteException;

    void notifyEvt(int i, int i2, int i3, byte[] bArr, String str) throws RemoteException;
}
