package com.szchoiceway.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes2.dex */
public class CustomCanbusItemView extends RelativeLayout {
    public OnCustomerItemClickListener listener;
    private int mContentTextWidth;
    private int mLeftButtonMarginLeft;
    private boolean mNeedHideButton;
    private String mTvStr;
    private String mTvStr1;
    private TextView tvContent;
    private TextView tvItem;
    private int tvItemPaddingLeft;

    public interface OnCustomerItemClickListener {
        void onLeftButtonClick(View view);

        void onRightButtonClick(View view);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public /* bridge */ /* synthetic */ ViewOverlay getOverlay() {
        return super.getOverlay();
    }

    public CustomCanbusItemView(Context context) {
        super(context);
        this.mTvStr = "";
        this.mTvStr1 = "";
        this.mLeftButtonMarginLeft = 0;
        this.mContentTextWidth = 0;
        this.tvItem = null;
        this.tvContent = null;
        this.mNeedHideButton = false;
        this.tvItemPaddingLeft = 0;
    }

    public CustomCanbusItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mTvStr = "";
        this.mTvStr1 = "";
        this.mLeftButtonMarginLeft = 0;
        this.mContentTextWidth = 0;
        this.tvItem = null;
        this.tvContent = null;
        this.mNeedHideButton = false;
        this.tvItemPaddingLeft = 0;
        init(context, attrs);
    }

    public CustomCanbusItemView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mTvStr = "";
        this.mTvStr1 = "";
        this.mLeftButtonMarginLeft = 0;
        this.mContentTextWidth = 0;
        this.tvItem = null;
        this.tvContent = null;
        this.mNeedHideButton = false;
        this.tvItemPaddingLeft = 0;
    }

    public void init(Context context, AttributeSet attrs) {
        View viewInflate = View.inflate(context, R.layout.customer_button_item, this);
        this.tvItem = (TextView) viewInflate.findViewById(R.id.itemName);
        this.tvContent = (TextView) viewInflate.findViewById(R.id.itemContent);
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(R.id.btnLeft);
        ImageButton imageButton2 = (ImageButton) viewInflate.findViewById(R.id.btnRight);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R.styleable.canbus_item, 0, 0);
        try {
            this.tvItemPaddingLeft = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
            this.mTvStr = typedArrayObtainStyledAttributes.getString(2);
            this.mTvStr1 = typedArrayObtainStyledAttributes.getString(0);
            this.mLeftButtonMarginLeft = (int) typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            this.mContentTextWidth = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.mNeedHideButton = typedArrayObtainStyledAttributes.getBoolean(9, false);
            typedArrayObtainStyledAttributes.recycle();
            if (this.mNeedHideButton) {
                if (imageButton != null) {
                    imageButton.setVisibility(4);
                }
                if (imageButton2 != null) {
                    imageButton2.setVisibility(4);
                }
            }
            TextView textView = this.tvItem;
            if (textView != null) {
                textView.setPadding(this.tvItemPaddingLeft, 0, 0, 0);
                this.tvItem.setText(this.mTvStr);
            }
            TextView textView2 = this.tvContent;
            if (textView2 != null) {
                textView2.setWidth(this.mContentTextWidth);
                this.tvContent.setText(this.mTvStr1);
            }
            if (imageButton != null) {
                imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.widget.CustomCanbusItemView.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        if (CustomCanbusItemView.this.listener != null) {
                            CustomCanbusItemView.this.listener.onLeftButtonClick(CustomCanbusItemView.this);
                        }
                    }
                });
            }
            if (imageButton2 != null) {
                imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.widget.CustomCanbusItemView.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        if (CustomCanbusItemView.this.listener != null) {
                            CustomCanbusItemView.this.listener.onRightButtonClick(CustomCanbusItemView.this);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public void setContentText(String str) {
        TextView textView = this.tvContent;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setOnCustomerItemClickListener(OnCustomerItemClickListener listener) {
        this.listener = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (this.mNeedHideButton) {
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }
}
