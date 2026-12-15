package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.szchoiceway.canbus.jly.data.DataEntity;
import com.szchoiceway.canbus.jly.data.DataFormatFactory;
import com.szchoiceway.canbus.jly.data.OnGetCache;
import com.szchoiceway.canbus.jly.sevice.BindCanServiceProxy;
import com.szchoiceway.canbus.jly.sevice.OnCanServiceInit;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseViewImpl extends BaseView {
    private BindCanServiceProxy mBindCanServiceProxy;
    private OnCanServiceInit onCanServiceInit;

    protected abstract OnCanServiceInit bindCanService();

    public BaseViewImpl(Context context) {
        this(context, null, 0, 0);
    }

    public BaseViewImpl(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0);
    }

    public BaseViewImpl(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public BaseViewImpl(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    private void saveCacheLocal(final String saveFileName) {
        ConcurrentHashMap<Integer, DataEntity> saveData = this.onCanServiceInit.getSaveData();
        if (saveData == null) {
            return;
        }
        DataFormatFactory.getInstance().build().saveCache(this.mContext, saveFileName, new ArrayList(saveData.values()));
    }

    private void getCacheLocal(final String saveFileName) {
        DataFormatFactory.getInstance().build().getCache(this.mContext, saveFileName, new OnGetCache() { // from class: com.szchoiceway.canbus.jly.views.BaseViewImpl.1
            @Override // com.szchoiceway.canbus.jly.data.OnGetCache
            public void finish(String json) {
                BaseViewImpl.this.onCanServiceInit.onGetCacheFinish(json);
            }
        });
    }

    protected void canServiceInit(OnCanServiceInit onCanServiceInit) {
        if (this.mBindCanServiceProxy == null) {
            this.mBindCanServiceProxy = new BindCanServiceProxy();
        }
        this.mBindCanServiceProxy.bind(this.mContext, onCanServiceInit);
    }

    void clearCache() {
        DataFormatFactory.getInstance().build().clearCache(this.mContext);
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseView
    public void init() {
        super.init();
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Log.e(TAG, "====onDetachedFromWindow========");
        super.onDetachedFromWindow();
        BindCanServiceProxy bindCanServiceProxy = this.mBindCanServiceProxy;
        if (bindCanServiceProxy != null) {
            bindCanServiceProxy.unBind();
            this.mBindCanServiceProxy = null;
        }
        OnCanServiceInit onCanServiceInit = this.onCanServiceInit;
        if (onCanServiceInit != null) {
            saveCacheLocal(onCanServiceInit.geSaveFileName());
            this.onCanServiceInit = null;
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Log.e(TAG, "====onAttachedToWindow========");
        super.onAttachedToWindow();
        if (this.onCanServiceInit == null) {
            OnCanServiceInit onCanServiceInitBindCanService = bindCanService();
            this.onCanServiceInit = onCanServiceInitBindCanService;
            if (onCanServiceInitBindCanService != null) {
                canServiceInit(onCanServiceInitBindCanService);
            }
        }
        OnCanServiceInit onCanServiceInit = this.onCanServiceInit;
        if (onCanServiceInit != null) {
            getCacheLocal(onCanServiceInit.geSaveFileName());
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseView
    protected View getView(int resLayoutID) {
        return super.getView(resLayoutID);
    }
}
