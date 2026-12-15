package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.os.Handler;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.adapter.BaseAdapter;
import com.szchoiceway.canbus.jly.adapter.OnCheckBoxClick;
import com.szchoiceway.canbus.jly.adapter.OnSeekBarChange;
import com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter;
import com.szchoiceway.canbus.jly.data.DataEntity;
import com.szchoiceway.canbus.jly.data.DataFormatFactory;
import com.szchoiceway.canbus.jly.data.OnDataProduce;
import com.szchoiceway.canbus.jly.sevice.OnCanServiceInit;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class PowerAmplifierView extends BaseViewImpl {
    public static final String TAG = "PowerAmplifierView";
    private BaseAdapter<Integer, DataEntity> mAdapter;

    protected void onBindCanbus(IJLYService ijryService) {
    }

    protected void setData(ConcurrentHashMap<Integer, DataEntity> showItems) {
    }

    public PowerAmplifierView(Context context) {
        super(context);
    }

    public PowerAmplifierView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public PowerAmplifierView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public PowerAmplifierView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseView
    protected View onViewCreated() {
        View view = getView();
        initView(view);
        return view;
    }

    protected View getView() {
        return getView(R.layout.jly_power_amp_view_child);
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseViewImpl
    protected OnCanServiceInit bindCanService() {
        return new OnCanServiceInitImpl(this);
    }

    private static final class OnCanServiceInitImpl implements OnCanServiceInit {
        private IJLYService ijryService;
        private ConcurrentHashMap<Integer, DataEntity> items = new ConcurrentHashMap<>();
        private final WeakReference<PowerAmplifierView> weakReference;

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public String geSaveFileName() {
            return PowerAmplifierView.TAG;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public String getReceiveCallBackTag() {
            return PowerAmplifierView.TAG;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onReceiveUpdateData(byte[] bytes) {
        }

        public OnCanServiceInitImpl(PowerAmplifierView powerAmplifierView) {
            this.weakReference = new WeakReference<>(powerAmplifierView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public IJLYService getCanService() {
            return this.ijryService;
        }

        private Context getContext() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().mContext;
            }
            return null;
        }

        private Handler getMainHandler() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().getMainHandler();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public BaseAdapter<Integer, DataEntity> getAdapter() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().mAdapter;
            }
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onReceiveData(byte[] bytes) {
            if ((bytes[1] & 255) != 11) {
                return;
            }
            getPowerPmpData(null, bytes);
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onConnectCanBus(IJLYService ijryService) {
            this.weakReference.get().onBindCanbus(ijryService);
            this.ijryService = ijryService;
        }

        private void initShowData(String sJson) {
            getPowerPmpData(sJson, null);
        }

        private void getPowerPmpData(String sJson, final byte[] bytes) {
            Log.i(PowerAmplifierView.TAG, "getPowerPmpData: ");
            DataFormatFactory.getInstance().build().setCacheJsonStr(sJson).produce(this.items, bytes == null, "powerPmp.json", getContext(), new OnDataProduce<Integer, DataEntity>() { // from class: com.szchoiceway.canbus.jly.views.PowerAmplifierView.OnCanServiceInitImpl.1
                @Override // com.szchoiceway.canbus.jly.data.OnDataProduce
                public void onFinish(final ConcurrentHashMap<Integer, DataEntity> showItems) {
                    OnCanServiceInitImpl.this.setData(showItems);
                }

                @Override // com.szchoiceway.canbus.jly.data.OnDataProduce
                public void onItemAdd(final DataEntity dataEntity) {
                    try {
                        if (dataEntity.type == 2) {
                            dataEntity.onSeekBarChange = new OnSeekBarChange() { // from class: com.szchoiceway.canbus.jly.views.PowerAmplifierView.OnCanServiceInitImpl.1.1
                                @Override // com.szchoiceway.canbus.jly.adapter.OnSeekBarChange
                                public void change(int value) {
                                    try {
                                        OnCanServiceInitImpl.this.getCanService().SendCmdLstToCanbus(new byte[]{11, 2, (byte) dataEntity.id, (byte) value});
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                }
                            };
                        } else if (dataEntity.type == 3) {
                            dataEntity.onCheckBoxClick = new OnCheckBoxClick() { // from class: com.szchoiceway.canbus.jly.views.PowerAmplifierView.OnCanServiceInitImpl.1.2
                                @Override // com.szchoiceway.canbus.jly.adapter.OnCheckBoxClick
                                public void onClick(int value) {
                                    try {
                                        OnCanServiceInitImpl.this.getCanService().SendCmdLstToCanbus(new byte[]{11, 2, (byte) dataEntity.id, (byte) value});
                                    } catch (RemoteException e) {
                                        e.printStackTrace();
                                    }
                                }
                            };
                        }
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }

                @Override // com.szchoiceway.canbus.jly.data.OnDataProduce
                public void onItemRefresh(ConcurrentHashMap<Integer, DataEntity> showItems) {
                    byte[] bArr = bytes;
                    if (bArr != null) {
                        showItems.get(Integer.valueOf(bArr[3] & 255)).value = bytes[4] & 255;
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(final ConcurrentHashMap<Integer, DataEntity> showItems) {
            this.weakReference.get().setData(showItems);
            if (getAdapter() == null || getMainHandler() == null) {
                return;
            }
            getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.PowerAmplifierView.OnCanServiceInitImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    OnCanServiceInitImpl.this.items.putAll(showItems);
                    OnCanServiceInitImpl.this.getAdapter().setData(OnCanServiceInitImpl.this.items);
                }
            });
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public ConcurrentHashMap<Integer, DataEntity> getSaveData() {
            return this.items;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onGetCacheFinish(String sJson) {
            initShowData(sJson);
        }
    }

    protected void initView(View v) {
        RecyclerView recyclerView = (RecyclerView) v.findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerViewAdapter recyclerViewAdapter = new RecyclerViewAdapter(this.mContext);
        this.mAdapter = recyclerViewAdapter;
        recyclerView.setAdapter(recyclerViewAdapter);
    }
}
