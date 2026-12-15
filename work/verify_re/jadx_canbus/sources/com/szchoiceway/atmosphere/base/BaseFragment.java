package com.szchoiceway.atmosphere.base;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.szchoiceway.canbus.CanApp;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseFragment extends Fragment implements Handler.Callback {
    private static final String SAVE_STATE_TAG = "internalSavedViewState8954201239547";
    protected AppHandler appHandler;
    protected LifecycleHandler lifecycleHandler;
    protected View view;

    protected abstract int getLayoutId();

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.appHandler = AppHandler.getAppHandler();
        this.lifecycleHandler = new LifecycleHandler(Looper.getMainLooper(), this, this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View viewInflate = inflater.inflate(getLayoutId(), container, false);
        this.view = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.lifecycleHandler.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public View getView() {
        return this.view;
    }

    public void SendCmdLstToCanbus(CanApp mApp, byte[] czData) {
        if (czData == null || czData.length == 0) {
            return;
        }
        int length = czData.length + 2;
        byte[] bArr = new byte[length];
        bArr[0] = 46;
        int i = 0;
        while (i < czData.length) {
            int i2 = i + 1;
            bArr[i2] = czData[i];
            i = i2;
        }
        byte b = 0;
        for (int i3 = 1; i3 < czData.length + 1; i3++) {
            b = (byte) (b + bArr[i3]);
        }
        bArr[czData.length + 1] = (byte) (b ^ 255);
        Log.i(FragmentCanBase.TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        if (mApp != null) {
            try {
                if (mApp.getEvtService() != null) {
                    byte[] bArr2 = new byte[length + 2];
                    bArr2[0] = 13;
                    bArr2[1] = 8;
                    ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
                    mApp.getEvtService().sendCanbusData(bArr2);
                }
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }
}
