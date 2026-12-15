package com.szchoiceway.canbus.jly;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.szchoiceway.canbus.jly.entity.PhoneBook;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IJLYService extends IInterface {

    public static class Default implements IJLYService {
        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void SendCmdLstToCanbus(byte[] bytes) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void enterUpdateMode(boolean isUpdate) throws RemoteException {
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public String formatTemp(String resultStr) throws RemoteException {
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void notifyMediaInformChange(int curPlayIndex, boolean isPlay, List<String> strList) throws RemoteException {
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void sendBTPhoneBookToCanbus(List<PhoneBook> books) throws RemoteException {
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void sendCanUpdateData(byte[] bytes) throws RemoteException {
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void setMediaListSelectedListener(String strKey, OnMediaListSelectListener onMediaListSelectListener) throws RemoteException {
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void setOnReceiveCallBack(String id, OnCanDataReceive onCanDataReceive) throws RemoteException {
        }

        @Override // com.szchoiceway.canbus.jly.IJLYService
        public void setPhoneListSelectedListener(OnPhoneListSelectListener onPhoneListSelectListener) throws RemoteException {
        }
    }

    void SendCmdLstToCanbus(byte[] bytes) throws RemoteException;

    void enterUpdateMode(boolean isUpdate) throws RemoteException;

    String formatTemp(String resultStr) throws RemoteException;

    void notifyMediaInformChange(int curPlayIndex, boolean isPlay, List<String> strList) throws RemoteException;

    void sendBTPhoneBookToCanbus(List<PhoneBook> books) throws RemoteException;

    void sendCanUpdateData(byte[] bytes) throws RemoteException;

    void setMediaListSelectedListener(String strKey, OnMediaListSelectListener onMediaListSelectListener) throws RemoteException;

    void setOnReceiveCallBack(String id, OnCanDataReceive onCanDataReceive) throws RemoteException;

    void setPhoneListSelectedListener(OnPhoneListSelectListener onPhoneListSelectListener) throws RemoteException;

    public static abstract class Stub extends Binder implements IJLYService {
        private static final String DESCRIPTOR = "com.szchoiceway.canbus.jly.IJLYService";
        static final int TRANSACTION_SendCmdLstToCanbus = 1;
        static final int TRANSACTION_enterUpdateMode = 4;
        static final int TRANSACTION_formatTemp = 9;
        static final int TRANSACTION_notifyMediaInformChange = 5;
        static final int TRANSACTION_sendBTPhoneBookToCanbus = 8;
        static final int TRANSACTION_sendCanUpdateData = 3;
        static final int TRANSACTION_setMediaListSelectedListener = 6;
        static final int TRANSACTION_setOnReceiveCallBack = 2;
        static final int TRANSACTION_setPhoneListSelectedListener = 7;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IJLYService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IJLYService)) {
                return (IJLYService) iInterfaceQueryLocalInterface;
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
                    SendCmdLstToCanbus(data.createByteArray());
                    reply.writeNoException();
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    setOnReceiveCallBack(data.readString(), OnCanDataReceive.Stub.asInterface(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    sendCanUpdateData(data.createByteArray());
                    reply.writeNoException();
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    enterUpdateMode(data.readInt() != 0);
                    reply.writeNoException();
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    notifyMediaInformChange(data.readInt(), data.readInt() != 0, data.createStringArrayList());
                    reply.writeNoException();
                    return true;
                case 6:
                    data.enforceInterface(DESCRIPTOR);
                    setMediaListSelectedListener(data.readString(), OnMediaListSelectListener.Stub.asInterface(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 7:
                    data.enforceInterface(DESCRIPTOR);
                    setPhoneListSelectedListener(OnPhoneListSelectListener.Stub.asInterface(data.readStrongBinder()));
                    reply.writeNoException();
                    return true;
                case 8:
                    data.enforceInterface(DESCRIPTOR);
                    sendBTPhoneBookToCanbus(data.createTypedArrayList(PhoneBook.CREATOR));
                    reply.writeNoException();
                    return true;
                case 9:
                    data.enforceInterface(DESCRIPTOR);
                    String temp = formatTemp(data.readString());
                    reply.writeNoException();
                    reply.writeString(temp);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IJLYService {
            public static IJLYService sDefaultImpl;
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

            @Override // com.szchoiceway.canbus.jly.IJLYService
            public void SendCmdLstToCanbus(byte[] bytes) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bytes);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().SendCmdLstToCanbus(bytes);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.IJLYService
            public void setOnReceiveCallBack(String id, OnCanDataReceive onCanDataReceive) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(id);
                    parcelObtain.writeStrongBinder(onCanDataReceive != null ? onCanDataReceive.asBinder() : null);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setOnReceiveCallBack(id, onCanDataReceive);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.IJLYService
            public void sendCanUpdateData(byte[] bytes) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeByteArray(bytes);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendCanUpdateData(bytes);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.IJLYService
            public void enterUpdateMode(boolean isUpdate) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(isUpdate ? 1 : 0);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().enterUpdateMode(isUpdate);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.IJLYService
            public void notifyMediaInformChange(int curPlayIndex, boolean isPlay, List<String> strList) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(curPlayIndex);
                    parcelObtain.writeInt(isPlay ? 1 : 0);
                    parcelObtain.writeStringList(strList);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().notifyMediaInformChange(curPlayIndex, isPlay, strList);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.IJLYService
            public void setMediaListSelectedListener(String strKey, OnMediaListSelectListener onMediaListSelectListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(strKey);
                    parcelObtain.writeStrongBinder(onMediaListSelectListener != null ? onMediaListSelectListener.asBinder() : null);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setMediaListSelectedListener(strKey, onMediaListSelectListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.IJLYService
            public void setPhoneListSelectedListener(OnPhoneListSelectListener onPhoneListSelectListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(onPhoneListSelectListener != null ? onPhoneListSelectListener.asBinder() : null);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setPhoneListSelectedListener(onPhoneListSelectListener);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.IJLYService
            public void sendBTPhoneBookToCanbus(List<PhoneBook> books) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeTypedList(books);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().sendBTPhoneBookToCanbus(books);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.canbus.jly.IJLYService
            public String formatTemp(String resultStr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(resultStr);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().formatTemp(resultStr);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(IJLYService impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            Proxy.sDefaultImpl = impl;
            return true;
        }

        public static IJLYService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
