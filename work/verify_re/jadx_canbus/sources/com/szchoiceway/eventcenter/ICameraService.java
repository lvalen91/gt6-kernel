package com.szchoiceway.eventcenter;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface ICameraService extends IInterface {

    public static class Default implements ICameraService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public int checkEncryptIC() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public int checkLandscapeEncryptIC() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public void closeCamera() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public void closeCameraNotDelay() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public void closeDvd() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public void enableBackmode(boolean enable) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public int getSignalState() throws RemoteException {
            return 0;
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public boolean isCameraOpen() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public boolean isDvdOpen() throws RemoteException {
            return false;
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public void openCamera() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public void openDvd() throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public void setCameraRect(int x, int y, int width, int height) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public void setColorKey(int color) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public void setRoteta(int ro) throws RemoteException {
        }

        @Override // com.szchoiceway.eventcenter.ICameraService
        public void setSignalChannal(int ch) throws RemoteException {
        }
    }

    int checkEncryptIC() throws RemoteException;

    int checkLandscapeEncryptIC() throws RemoteException;

    void closeCamera() throws RemoteException;

    void closeCameraNotDelay() throws RemoteException;

    void closeDvd() throws RemoteException;

    void enableBackmode(boolean enable) throws RemoteException;

    int getSignalState() throws RemoteException;

    boolean isCameraOpen() throws RemoteException;

    boolean isDvdOpen() throws RemoteException;

    void openCamera() throws RemoteException;

    void openDvd() throws RemoteException;

    void setCameraRect(int x, int y, int width, int height) throws RemoteException;

    void setColorKey(int color) throws RemoteException;

    void setRoteta(int ro) throws RemoteException;

    void setSignalChannal(int ch) throws RemoteException;

    public static abstract class Stub extends Binder implements ICameraService {
        private static final String DESCRIPTOR = "com.szchoiceway.eventcenter.ICameraService";
        static final int TRANSACTION_checkEncryptIC = 8;
        static final int TRANSACTION_checkLandscapeEncryptIC = 11;
        static final int TRANSACTION_closeCamera = 3;
        static final int TRANSACTION_closeCameraNotDelay = 15;
        static final int TRANSACTION_closeDvd = 6;
        static final int TRANSACTION_enableBackmode = 10;
        static final int TRANSACTION_getSignalState = 4;
        static final int TRANSACTION_isCameraOpen = 14;
        static final int TRANSACTION_isDvdOpen = 13;
        static final int TRANSACTION_openCamera = 2;
        static final int TRANSACTION_openDvd = 5;
        static final int TRANSACTION_setCameraRect = 1;
        static final int TRANSACTION_setColorKey = 12;
        static final int TRANSACTION_setRoteta = 9;
        static final int TRANSACTION_setSignalChannal = 7;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICameraService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = obj.queryLocalInterface(DESCRIPTOR);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof ICameraService)) {
                return (ICameraService) iInterfaceQueryLocalInterface;
            }
            return new Proxy(obj);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(DESCRIPTOR);
                    setCameraRect(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(DESCRIPTOR);
                    openCamera();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(DESCRIPTOR);
                    closeCamera();
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(DESCRIPTOR);
                    int signalState = getSignalState();
                    parcel2.writeNoException();
                    parcel2.writeInt(signalState);
                    return true;
                case 5:
                    parcel.enforceInterface(DESCRIPTOR);
                    openDvd();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(DESCRIPTOR);
                    closeDvd();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(DESCRIPTOR);
                    setSignalChannal(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iCheckEncryptIC = checkEncryptIC();
                    parcel2.writeNoException();
                    parcel2.writeInt(iCheckEncryptIC);
                    return true;
                case 9:
                    parcel.enforceInterface(DESCRIPTOR);
                    setRoteta(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface(DESCRIPTOR);
                    enableBackmode(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface(DESCRIPTOR);
                    int iCheckLandscapeEncryptIC = checkLandscapeEncryptIC();
                    parcel2.writeNoException();
                    parcel2.writeInt(iCheckLandscapeEncryptIC);
                    return true;
                case 12:
                    parcel.enforceInterface(DESCRIPTOR);
                    setColorKey(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsDvdOpen = isDvdOpen();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsDvdOpen ? 1 : 0);
                    return true;
                case 14:
                    parcel.enforceInterface(DESCRIPTOR);
                    boolean zIsCameraOpen = isCameraOpen();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsCameraOpen ? 1 : 0);
                    return true;
                case 15:
                    parcel.enforceInterface(DESCRIPTOR);
                    closeCameraNotDelay();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        private static class Proxy implements ICameraService {
            public static ICameraService sDefaultImpl;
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

            @Override // com.szchoiceway.eventcenter.ICameraService
            public void setCameraRect(int x, int y, int width, int height) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(x);
                    parcelObtain.writeInt(y);
                    parcelObtain.writeInt(width);
                    parcelObtain.writeInt(height);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setCameraRect(x, y, width, height);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public void openCamera() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().openCamera();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public void closeCamera() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().closeCamera();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public int getSignalState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getSignalState();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public void openDvd() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().openDvd();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public void closeDvd() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().closeDvd();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public void setSignalChannal(int ch) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(ch);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setSignalChannal(ch);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public int checkEncryptIC() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().checkEncryptIC();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public void setRoteta(int ro) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(ro);
                    if (!this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setRoteta(ro);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public void enableBackmode(boolean enable) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(enable ? 1 : 0);
                    if (!this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().enableBackmode(enable);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public int checkLandscapeEncryptIC() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().checkLandscapeEncryptIC();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public void setColorKey(int color) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeInt(color);
                    if (!this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().setColorKey(color);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public boolean isDvdOpen() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isDvdOpen();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public boolean isCameraOpen() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isCameraOpen();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.szchoiceway.eventcenter.ICameraService
            public void closeCameraNotDelay() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (!this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().closeCameraNotDelay();
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static boolean setDefaultImpl(ICameraService impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl == null) {
                return false;
            }
            Proxy.sDefaultImpl = impl;
            return true;
        }

        public static ICameraService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }
    }
}
