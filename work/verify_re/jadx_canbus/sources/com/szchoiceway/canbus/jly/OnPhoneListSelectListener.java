package com.szchoiceway.canbus.jly;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface OnPhoneListSelectListener extends IInterface {

    public static class Default implements OnPhoneListSelectListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
        public String getBTCurPlayMusic() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
        public String getBTDeviceName() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
        public String getCallingName() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
        public String getCallingNum() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
        public String getPhoneNum() throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
        public void onSelected(String strSelect, int playIndex) throws RemoteException {
        }
    }

    String getBTCurPlayMusic() throws RemoteException;

    String getBTDeviceName() throws RemoteException;

    String getCallingName() throws RemoteException;

    String getCallingNum() throws RemoteException;

    String getPhoneNum() throws RemoteException;

    void onSelected(String strSelect, int playIndex) throws RemoteException;

    public static abstract class Stub extends Binder implements OnPhoneListSelectListener {
        private static final String DESCRIPTOR = "com.szchoiceway.canbus.jly.OnPhoneListSelectListener";
        static final int TRANSACTION_getBTCurPlayMusic = 6;
        static final int TRANSACTION_getBTDeviceName = 2;
        static final int TRANSACTION_getCallingName = 3;
        static final int TRANSACTION_getCallingNum = 4;
        static final int TRANSACTION_getPhoneNum = 5;
        static final int TRANSACTION_onSelected = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static OnPhoneListSelectListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof OnPhoneListSelectListener)) {
                return (OnPhoneListSelectListener) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    onSelected(data.readString(), data.readInt());
                    reply.writeNoException();
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    String bTDeviceName = getBTDeviceName();
                    reply.writeNoException();
                    reply.writeString(bTDeviceName);
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    String callingName = getCallingName();
                    reply.writeNoException();
                    reply.writeString(callingName);
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    String callingNum = getCallingNum();
                    reply.writeNoException();
                    reply.writeString(callingNum);
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    String phoneNum = getPhoneNum();
                    reply.writeNoException();
                    reply.writeString(phoneNum);
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    String bTCurPlayMusic = getBTCurPlayMusic();
                    reply.writeNoException();
                    reply.writeString(bTCurPlayMusic);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements OnPhoneListSelectListener {
            public static OnPhoneListSelectListener sDefaultImpl;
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

            @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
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

            @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
            public String getBTDeviceName() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getBTDeviceName();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
            public String getCallingName() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCallingName();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
            public String getCallingNum() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getCallingNum();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
            public String getPhoneNum() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getPhoneNum();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.OnPhoneListSelectListener
            public String getBTCurPlayMusic() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getBTCurPlayMusic();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(OnPhoneListSelectListener impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            Proxy.sDefaultImpl = impl;
            return true;
        }

        public static OnPhoneListSelectListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
