package com.szchoiceway.eventcenter.backcarset;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.view.ReverseCarTrackView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BackcarSet implements View.OnClickListener {
    Context mContext;
    private SysProviderOpt mPrivater;
    RelativeLayout mReSetItem;
    RelativeLayout mReSetItemInfo;
    ReverseCarTrackView mReverseCarTrackView;
    FrameLayout mSetItemInfoContainer;
    ListView mSetItemList;
    SetListAdapter mSetListAdapter;
    View mSetView;
    List<Integer> mItemList = new ArrayList();
    List<Integer> mResList = new ArrayList();
    Map<Integer, ItemBase> mItemMap = new HashMap();
    boolean mHasOut = true;
    boolean firstClick = true;
    private int mUINumber = 0;

    private class SetListAdapter extends BaseAdapter implements AdapterView.OnItemClickListener {

        class ViewHolder {
            ImageView imageItem;
            TextView textItem;

            ViewHolder() {
            }
        }

        private SetListAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return BackcarSet.this.mItemList.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return BackcarSet.this.mItemList.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            View viewInflate;
            if (view == null) {
                ViewHolder viewHolder2 = new ViewHolder();
                if (BackcarSet.this.mUINumber == 71 || BackcarSet.this.mUINumber == 72) {
                    viewInflate = LayoutInflater.from(BackcarSet.this.mContext).inflate(R.layout.set_item_sy, (ViewGroup) null);
                    viewHolder2.imageItem = (ImageView) viewInflate.findViewById(R.id.imageItem);
                } else {
                    viewInflate = LayoutInflater.from(BackcarSet.this.mContext).inflate(R.layout.set_item, (ViewGroup) null);
                }
                viewHolder2.textItem = (TextView) viewInflate.findViewById(R.id.textItem);
                viewInflate.setTag(viewHolder2);
                View view2 = viewInflate;
                viewHolder = viewHolder2;
                view = view2;
            } else {
                viewHolder = (ViewHolder) view.getTag();
            }
            Log.i("TAG", "getView: initBackcarWnd");
            if (BackcarSet.this.mUINumber == 71 || BackcarSet.this.mUINumber == 72) {
                viewHolder.imageItem.setImageResource(BackcarSet.this.mResList.get(i).intValue());
            }
            viewHolder.textItem.setText(BackcarSet.this.mItemList.get(i).intValue());
            return view;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (BackcarSet.this.mSetItemInfoContainer != null) {
                BackcarSet.this.mSetItemInfoContainer.removeAllViews();
                BackcarSet.this.mReSetItemInfo.setVisibility(0);
                ItemBase itemBase = BackcarSet.this.mItemMap.get(BackcarSet.this.mItemList.get(i));
                View setView = itemBase.getSetView(BackcarSet.this.mContext);
                if (itemBase instanceof TrackLineAdjustmentItem) {
                    TrackLineAdjustmentItem trackLineAdjustmentItem = (TrackLineAdjustmentItem) itemBase;
                    trackLineAdjustmentItem.setmReverseCarTrackView(BackcarSet.this.mReverseCarTrackView);
                    trackLineAdjustmentItem.refreshText();
                }
                BackcarSet.this.mSetItemInfoContainer.addView(setView);
            }
        }
    }

    private void init() {
        initItemList();
        int[] iArr = {R.id.close, R.id.btnSet, R.id.exit};
        for (int i = 0; i < 3; i++) {
            View viewFindViewById = this.mSetView.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mSetItemInfoContainer = (FrameLayout) this.mSetView.findViewById(R.id.setItemInfoContainer);
        this.mSetItemList = (ListView) this.mSetView.findViewById(R.id.setItemList);
        SetListAdapter setListAdapter = new SetListAdapter();
        this.mSetListAdapter = setListAdapter;
        this.mSetItemList.setAdapter((ListAdapter) setListAdapter);
        this.mSetItemList.setOnItemClickListener(this.mSetListAdapter);
        this.mSetListAdapter.notifyDataSetChanged();
        RelativeLayout relativeLayout = (RelativeLayout) this.mSetView.findViewById(R.id.reSetItemInfo);
        this.mReSetItemInfo = relativeLayout;
        relativeLayout.setVisibility(8);
        RelativeLayout relativeLayout2 = (RelativeLayout) this.mSetView.findViewById(R.id.reSetItem);
        this.mReSetItem = relativeLayout2;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        if (this.mUINumber == 108) {
            View viewFindViewById2 = this.mSetView.findViewById(R.id.btnSet);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewFindViewById2.getLayoutParams();
            layoutParams.bottomMargin = EventUtils.HANDLER_CHECK_CARPLAY;
            viewFindViewById2.setLayoutParams(layoutParams);
        }
    }

    private void initItemList() {
        this.mItemList.clear();
        List<Integer> list = this.mItemList;
        Integer numValueOf = Integer.valueOf(R.string.lbl_speed_threshold_without_entering_the_reverse_interface);
        list.add(numValueOf);
        this.mItemMap.put(numValueOf, new BackcarSpeedItem());
        List<Integer> list2 = this.mItemList;
        Integer numValueOf2 = Integer.valueOf(R.string.lbl_color_adjustment);
        list2.add(numValueOf2);
        this.mItemMap.put(numValueOf2, new ColorAdjustmentItem());
        List<Integer> list3 = this.mItemList;
        Integer numValueOf3 = Integer.valueOf(R.string.lbl_reverse_track_line_adjustment);
        list3.add(numValueOf3);
        this.mItemMap.put(numValueOf3, new TrackLineAdjustmentItem());
        List<Integer> list4 = this.mItemList;
        Integer numValueOf4 = Integer.valueOf(R.string.lbl_signal_type);
        list4.add(numValueOf4);
        this.mItemMap.put(numValueOf4, new BackcarSignalTypeSet());
        List<Integer> list5 = this.mItemList;
        Integer numValueOf5 = Integer.valueOf(R.string.lbl_mirror_setting);
        list5.add(numValueOf5);
        this.mItemMap.put(numValueOf5, new BackcarCameraMirrorSet());
        int i = this.mUINumber;
        if (i == 71 || i == 72) {
            this.mResList.clear();
            this.mResList.add(Integer.valueOf(R.drawable.backcar_sy_speed));
            this.mResList.add(Integer.valueOf(R.drawable.backcar_sy_color));
            this.mResList.add(Integer.valueOf(R.drawable.backcar_sy_track));
            this.mResList.add(Integer.valueOf(R.drawable.backcar_sy_signal));
        }
    }

    public void animate(boolean z, int i) {
        if (this.mHasOut == z) {
            return;
        }
        this.mHasOut = z;
        int height = this.mReSetItem.getHeight();
        AnimatorSet animatorSet = new AnimatorSet();
        RelativeLayout relativeLayout = this.mReSetItem;
        float[] fArr = new float[2];
        fArr[0] = z ? height : 0.0f;
        fArr[1] = z ? 0.0f : height;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "translationY", fArr);
        objectAnimatorOfFloat.setDuration(i);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.start();
        RelativeLayout relativeLayout2 = this.mReSetItemInfo;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
    }

    public View getSetView(Context context) {
        this.mContext = context;
        SysProviderOpt sysProviderOpt = new SysProviderOpt(this.mContext);
        this.mPrivater = sysProviderOpt;
        int recordInteger = sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_UI_NUMBER_KEY, this.mUINumber);
        this.mUINumber = recordInteger;
        if (recordInteger == 71 || recordInteger == 72) {
            this.mSetView = LayoutInflater.from(context).inflate(R.layout.set_layout_sy, (ViewGroup) null);
        } else {
            this.mSetView = LayoutInflater.from(context).inflate(R.layout.set_layout, (ViewGroup) null);
        }
        init();
        return this.mSetView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btnSet) {
            RelativeLayout relativeLayout = this.mReSetItem;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            animate(true, 200);
            return;
        }
        if (id != R.id.close) {
            if (id != R.id.exit) {
                return;
            }
            animate(false, 200);
        } else {
            RelativeLayout relativeLayout2 = this.mReSetItemInfo;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
        }
    }

    public void setmReverseCarTrackView(ReverseCarTrackView reverseCarTrackView) {
        this.mReverseCarTrackView = reverseCarTrackView;
    }
}
