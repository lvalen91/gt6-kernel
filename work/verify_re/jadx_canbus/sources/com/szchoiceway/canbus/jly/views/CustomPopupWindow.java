package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.jly.adapter.BaseAdapter;
import com.szchoiceway.canbus.jly.adapter.OnPopupItemClick;
import com.szchoiceway.canbus.jly.adapter.OnRecyclerViewItemClick;
import com.szchoiceway.canbus.jly.adapter.PopupRecyclerViewPopupWinAdapter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CustomPopupWindow extends PopupWindow {
    private BaseAdapter<Integer, String> adapter;
    private List<String> data;
    private OnPopupItemClick onPopupItemClick;

    public void setOnPopupItemClick(OnPopupItemClick onPopupItemClick) {
        this.onPopupItemClick = onPopupItemClick;
    }

    public CustomPopupWindow(Context context, int width, int height) {
        super(width, height);
        this.data = new ArrayList();
        View viewInflate = View.inflate(context, R.layout.jly_power_amp_view_child, null);
        initView(context, viewInflate);
        setContentView(viewInflate);
    }

    public CustomPopupWindow setData(List<String> data) {
        this.data = data;
        BaseAdapter<Integer, String> baseAdapter = this.adapter;
        if (baseAdapter != null) {
            baseAdapter.setData(data);
        }
        return this;
    }

    public CustomPopupWindow setCusTomOutsideTouchable(boolean b) {
        setOutsideTouchable(b);
        return this;
    }

    public CustomPopupWindow setCustomBackgroundDrawable(Drawable drawable) {
        setBackgroundDrawable(drawable);
        return this;
    }

    public CustomPopupWindow showCustomAsDropDown(View v, int xOffset, int yOffset, int gravity) {
        showAsDropDown(v, xOffset, yOffset, gravity);
        return this;
    }

    private void initView(Context context, View v) {
        RecyclerView recyclerView = (RecyclerView) v.findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        PopupRecyclerViewPopupWinAdapter popupRecyclerViewPopupWinAdapter = new PopupRecyclerViewPopupWinAdapter(context);
        this.adapter = popupRecyclerViewPopupWinAdapter;
        recyclerView.setAdapter(popupRecyclerViewPopupWinAdapter);
        this.adapter.setOnRecyclerViewItemClick(new OnRecyclerViewItemClick() { // from class: com.szchoiceway.canbus.jly.views.CustomPopupWindow.1
            @Override // com.szchoiceway.canbus.jly.adapter.OnPopupItemClick
            public void onItemClick(int position) {
                if (CustomPopupWindow.this.onPopupItemClick != null) {
                    CustomPopupWindow.this.onPopupItemClick.onItemClick(position);
                }
            }
        });
    }
}
