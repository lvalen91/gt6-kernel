package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.os.Handler;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Toast;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.adapter.BaseAdapter;
import com.szchoiceway.canbus.jly.adapter.OnButtonClick;
import com.szchoiceway.canbus.jly.adapter.OnCheckBoxClick;
import com.szchoiceway.canbus.jly.adapter.OnPopupItemClick;
import com.szchoiceway.canbus.jly.adapter.OnSeekBarChange;
import com.szchoiceway.canbus.jly.adapter.OnSpinnerItemClick;
import com.szchoiceway.canbus.jly.adapter.RecyclerViewAdapter;
import com.szchoiceway.canbus.jly.data.DataEntity;
import com.szchoiceway.canbus.jly.data.DataFormatFactory;
import com.szchoiceway.canbus.jly.data.OnDataProduce;
import com.szchoiceway.canbus.jly.sevice.OnCanServiceInit;
import com.szchoiceway.eventcenter.EventUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class CarSetView extends BaseViewImpl {
    private static final String RESET_STROKE_DATA = "RESET_STROKE_DATA";
    public static final String TAG = "CarSetView";
    private static final String TAG_CAN_UPDATE = "TAG_CAN_UPDATE";
    private static final String TAG_PMP_CONTROL = "TAG_PMP_CONTROL";
    protected BaseAdapter<Integer, DataEntity> mAdapter;

    public CarSetView(Context context) {
        super(context);
    }

    public CarSetView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public CarSetView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseView
    protected View onViewCreated() {
        View view = getView(R.layout.jly_share_car_set_view_child);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerViewAdapter recyclerViewAdapter = new RecyclerViewAdapter(this.mContext);
        this.mAdapter = recyclerViewAdapter;
        recyclerView.setAdapter(recyclerViewAdapter);
        return view;
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseViewImpl
    protected OnCanServiceInit bindCanService() {
        return new OnCanServiceInitImpl(this);
    }

    private static final class OnCanServiceInitImpl implements OnCanServiceInit {
        private IJLYService ijryService;
        private ConcurrentHashMap<Integer, DataEntity> items = new ConcurrentHashMap<>();
        private final WeakReference<CarSetView> weakReference;

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public String geSaveFileName() {
            return CarSetView.TAG;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public String getReceiveCallBackTag() {
            return CarSetView.TAG;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onReceiveUpdateData(byte[] bytes) {
        }

        OnCanServiceInitImpl(CarSetView carSetView) {
            this.weakReference = new WeakReference<>(carSetView);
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
            getShowData(false, bytes, null);
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onConnectCanBus(final IJLYService ijryService) {
            this.ijryService = ijryService;
        }

        private void getShowData(boolean isInit, final byte[] bytes, String cacheJson) {
            DataFormatFactory.getInstance().build().setCacheJsonStr(cacheJson).produce(this.items, isInit, "carSet.json", geContext(), new AnonymousClass1(bytes));
        }

        /* JADX INFO: renamed from: com.szchoiceway.canbus.jly.views.CarSetView$OnCanServiceInitImpl$1, reason: invalid class name */
        class AnonymousClass1 implements OnDataProduce<Integer, DataEntity> {
            final /* synthetic */ byte[] val$bytes;

            AnonymousClass1(final byte[] val$bytes) {
                this.val$bytes = val$bytes;
            }

            @Override // com.szchoiceway.canbus.jly.data.OnDataProduce
            public void onFinish(final ConcurrentHashMap<Integer, DataEntity> showItems) {
                OnCanServiceInitImpl.this.setData(showItems);
            }

            @Override // com.szchoiceway.canbus.jly.data.OnDataProduce
            public void onItemAdd(final DataEntity dataEntity) {
                if (dataEntity.type == 4) {
                    dataEntity.onButtonClick = new OnButtonClick() { // from class: com.szchoiceway.canbus.jly.views.CarSetView.OnCanServiceInitImpl.1.1
                        @Override // com.szchoiceway.canbus.jly.adapter.OnButtonClick
                        public void onClick(int id, View itemView) {
                            if (dataEntity.strValue != null && dataEntity.strValue.equals(CarSetView.TAG_CAN_UPDATE)) {
                                final CustomPopupWindow customPopupWindow = new CustomPopupWindow(OnCanServiceInitImpl.this.geContext(), 500, 400);
                                showPopuWin(itemView, customPopupWindow, new OnPopupItemClick() { // from class: com.szchoiceway.canbus.jly.views.CarSetView.OnCanServiceInitImpl.1.1.1
                                    @Override // com.szchoiceway.canbus.jly.adapter.OnPopupItemClick
                                    public void onItemClick(int position) {
                                        if (position != 0) {
                                            if (position == 1 && OnCanServiceInitImpl.this.getCarSetView() != null) {
                                                OnCanServiceInitImpl.this.getCarSetView().clearCache();
                                                Toast.makeText(OnCanServiceInitImpl.this.geContext(), "清除缓存成功", 0).show();
                                            }
                                        } else {
                                            EventUtils.startActivityIfNotRuning(OnCanServiceInitImpl.this.geContext(), "com.frank.canbus.ui", "com.frank.canbus.ui.CanUpdateActivity");
                                        }
                                        customPopupWindow.dismiss();
                                    }
                                });
                            } else if (dataEntity.strValue != null && dataEntity.strValue.equals(CarSetView.TAG_PMP_CONTROL)) {
                                EventUtils.startActivityIfNotRuning(OnCanServiceInitImpl.this.geContext(), "com.frank.canbus.ui", "com.frank.canbus.ui.PowerApmActivity");
                            } else {
                                if (dataEntity.strValue == null || !dataEntity.strValue.equals(CarSetView.RESET_STROKE_DATA)) {
                                    return;
                                }
                                final CustomPopupWindow customPopupWindow2 = new CustomPopupWindow(OnCanServiceInitImpl.this.geContext(), EventUtils.CARTYPE_Xtrail_OLD, 200);
                                showPopuWin(itemView, customPopupWindow2, new OnPopupItemClick() { // from class: com.szchoiceway.canbus.jly.views.CarSetView.OnCanServiceInitImpl.1.1.2
                                    @Override // com.szchoiceway.canbus.jly.adapter.OnPopupItemClick
                                    public void onItemClick(int position) {
                                        if (OnCanServiceInitImpl.this.getCarSetView() != null) {
                                            try {
                                                OnCanServiceInitImpl.this.getCanService().SendCmdLstToCanbus(new byte[]{(byte) dataEntity.canCmd, 2, (byte) dataEntity.canSubCmd, (byte) position});
                                                Toast.makeText(OnCanServiceInitImpl.this.geContext(), "重置成功", 0).show();
                                            } catch (RemoteException e) {
                                                e.printStackTrace();
                                            }
                                        }
                                        customPopupWindow2.dismiss();
                                    }
                                });
                            }
                        }

                        private void showPopuWin(View itemView, CustomPopupWindow popupWindow, OnPopupItemClick onPopupItemClick) {
                            popupWindow.setData(new ArrayList(dataEntity.valueArr)).setCusTomOutsideTouchable(true).setCustomBackgroundDrawable(itemView.getContext().getResources().getDrawable(R.drawable.jly_spinner_dropdown_bg)).showCustomAsDropDown(itemView, 0, 0, GravityCompat.END).setOnPopupItemClick(onPopupItemClick);
                        }
                    };
                    return;
                }
                if (dataEntity.type == 2) {
                    dataEntity.onSeekBarChange = new OnSeekBarChange() { // from class: com.szchoiceway.canbus.jly.views.CarSetView.OnCanServiceInitImpl.1.2
                        @Override // com.szchoiceway.canbus.jly.adapter.OnSeekBarChange
                        public void change(int value) {
                            try {
                                OnCanServiceInitImpl.this.getCanService().SendCmdLstToCanbus(new byte[]{(byte) dataEntity.canCmd, 2, (byte) dataEntity.canSubCmd, (byte) value});
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }
                    };
                } else if (dataEntity.type == 7) {
                    dataEntity.onSpinnerItemClick = new OnSpinnerItemClick() { // from class: com.szchoiceway.canbus.jly.views.CarSetView.OnCanServiceInitImpl.1.3
                        @Override // com.szchoiceway.canbus.jly.adapter.OnSpinnerItemClick
                        public void onClick(int position) {
                            try {
                                OnCanServiceInitImpl.this.getCanService().SendCmdLstToCanbus(dataEntity.canSubCmd >= 0 ? new byte[]{(byte) dataEntity.canCmd, 2, (byte) dataEntity.canSubCmd, (byte) position} : new byte[]{(byte) dataEntity.canCmd, 1, (byte) position});
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }
                    };
                } else if (dataEntity.type == 3) {
                    dataEntity.onCheckBoxClick = new OnCheckBoxClick() { // from class: com.szchoiceway.canbus.jly.views.CarSetView.OnCanServiceInitImpl.1.4
                        @Override // com.szchoiceway.canbus.jly.adapter.OnCheckBoxClick
                        public void onClick(int value) {
                            try {
                                OnCanServiceInitImpl.this.getCanService().SendCmdLstToCanbus(new byte[]{(byte) dataEntity.canCmd, 2, (byte) dataEntity.canSubCmd, (byte) value});
                            } catch (RemoteException e) {
                                e.printStackTrace();
                            }
                        }
                    };
                }
            }

            @Override // com.szchoiceway.canbus.jly.data.OnDataProduce
            public void onItemRefresh(ConcurrentHashMap<Integer, DataEntity> showItems) {
                byte[] bArr = this.val$bytes;
                if (bArr == null) {
                    return;
                }
                try {
                    int i = bArr[1] & 255;
                    if (i == 0) {
                        showItems.get(Integer.valueOf((bArr[3] & 255) + 2)).value = this.val$bytes[4] & 255;
                        return;
                    }
                    if (i == 2) {
                        showItems.get(15).value = this.val$bytes[3] & 255;
                        return;
                    }
                    if (i == 1) {
                        showItems.get(13).value = this.val$bytes[3] & 255;
                        showItems.get(14).value = this.val$bytes[4] & 255;
                        return;
                    }
                    if (i == 3) {
                        int i2 = bArr[3] & 255;
                        int i3 = ((bArr[4] & 255) * 256) + (bArr[5] & 255);
                        if (i2 > 0) {
                            i3 = -i3;
                        }
                        showItems.get(16).strValue = (((double) i3) * 0.1d) + "";
                        return;
                    }
                    if (i == 20) {
                        showItems.get(17).value = this.val$bytes[3] & 255;
                        return;
                    }
                    if (i == 51) {
                        showItems.get(18).value = this.val$bytes[3] & 255;
                        return;
                    }
                    if (i == 52) {
                        showItems.get(19).value = this.val$bytes[3] & 255;
                        return;
                    }
                    if (i == 53) {
                        int i4 = ((bArr[3] & 255) * 256) + (bArr[4] & 255);
                        if (i4 == 4095) {
                            showItems.get(20).strValue = "---";
                        }
                        showItems.get(20).value = i4;
                        byte[] bArr2 = this.val$bytes;
                        showItems.get(21).value = ((bArr2[5] & 255) * 256) + (bArr2[6] & 255);
                        byte[] bArr3 = this.val$bytes;
                        showItems.get(22).value = ((bArr3[7] & 255) * 256) + (bArr3[8] & 255);
                        byte[] bArr4 = this.val$bytes;
                        showItems.get(23).value = ((bArr4[9] & 255) * 256) + (bArr4[10] & 255);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(final ConcurrentHashMap<Integer, DataEntity> showItems) {
            if (getAdapter() == null || getMainHandler() == null) {
                return;
            }
            getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.CarSetView.OnCanServiceInitImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    OnCanServiceInitImpl.this.items.putAll(showItems);
                    OnCanServiceInitImpl.this.getAdapter().setData(OnCanServiceInitImpl.this.items);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Context geContext() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get().mContext;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public CarSetView getCarSetView() {
            if (this.weakReference.get() != null) {
                return this.weakReference.get();
            }
            return null;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public ConcurrentHashMap<Integer, DataEntity> getSaveData() {
            return this.items;
        }

        @Override // com.szchoiceway.canbus.jly.sevice.OnCanServiceInit
        public void onGetCacheFinish(String jsonStr) {
            getShowData(true, null, jsonStr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public IJLYService getCanService() {
            return this.ijryService;
        }
    }
}
