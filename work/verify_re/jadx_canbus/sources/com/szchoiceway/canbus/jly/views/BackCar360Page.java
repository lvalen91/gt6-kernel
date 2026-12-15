package com.szchoiceway.canbus.jly.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.jly.sevice.OnCanServiceInit;

/* JADX INFO: loaded from: classes.dex */
public class BackCar360Page extends BaseViewImpl implements View.OnClickListener, IBackCar360PageView {
    private static final String TAG = "BackCar360Page";
    protected IBackCar360PagePresenter iBackCar360PagePresenter;
    private View jly_iv_center_car;
    private View jly_iv_left_car;
    private RadioButton jly_rb_hengxian;
    private RadioButton jly_rb_houshi;
    private RadioButton jly_rb_other;
    private RadioButton jly_rb_qianshi;
    private RadioButton jly_rb_quan;
    private RadioButton jly_rb_quanhou;
    private RadioButton jly_rb_quanjing;
    private RadioButton jly_rb_shuxian;

    public BackCar360Page(Context context) {
        this(context, null);
    }

    public BackCar360Page(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BackCar360Page(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public BackCar360Page(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseViewImpl
    protected OnCanServiceInit bindCanService() {
        return (OnCanServiceInit) this.iBackCar360PagePresenter;
    }

    @Override // com.szchoiceway.canbus.jly.views.BaseView
    protected View onViewCreated() {
        View view = getView(R.layout.jly_backcar_360_page_view_child);
        this.iBackCar360PagePresenter = new BackCar360PagePresenter(this, getMainHandler());
        initView(view);
        return view;
    }

    protected void initView(View v) {
        this.jly_rb_quanjing = (RadioButton) v.findViewById(R.id.jly_rb_quanjing);
        this.jly_rb_quan = (RadioButton) v.findViewById(R.id.jly_rb_quan);
        this.jly_rb_quanhou = (RadioButton) v.findViewById(R.id.jly_rb_quanhou);
        this.jly_rb_shuxian = (RadioButton) v.findViewById(R.id.jly_rb_shuxian);
        this.jly_rb_qianshi = (RadioButton) v.findViewById(R.id.jly_rb_qianshi);
        this.jly_rb_houshi = (RadioButton) v.findViewById(R.id.jly_rb_houshi);
        this.jly_rb_hengxian = (RadioButton) v.findViewById(R.id.jly_rb_hengxian);
        this.jly_iv_left_car = v.findViewById(R.id.jly_iv_left_car);
        this.jly_iv_center_car = v.findViewById(R.id.jly_iv_center_car);
        this.jly_rb_other = (RadioButton) v.findViewById(R.id.jly_rb_other);
        reSetDrawable(this.jly_rb_quanjing);
        reSetDrawable(this.jly_rb_quan);
        reSetDrawable(this.jly_rb_quanhou);
        reSetDrawable(this.jly_rb_shuxian);
        reSetDrawable(this.jly_rb_qianshi);
        reSetDrawable(this.jly_rb_houshi);
        reSetDrawable(this.jly_rb_hengxian);
        reSetDrawable(this.jly_rb_other);
        this.jly_rb_quanjing.setOnClickListener(this);
        this.jly_rb_quan.setOnClickListener(this);
        this.jly_rb_quanhou.setOnClickListener(this);
        this.jly_rb_shuxian.setOnClickListener(this);
        this.jly_rb_qianshi.setOnClickListener(this);
        this.jly_rb_houshi.setOnClickListener(this);
        this.jly_rb_hengxian.setOnClickListener(this);
        this.jly_rb_other.setOnClickListener(this);
    }

    public void reSetDrawable(RadioButton rb) {
        if (rb != null) {
            Drawable[] compoundDrawables = rb.getCompoundDrawables();
            Log.i(TAG, "reSetDrawable:-------- " + (compoundDrawables == null));
            if (compoundDrawables != null) {
                Drawable drawable = compoundDrawables[2];
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.jly_360_btn_icon_width);
                Log.i(TAG, "reSetDrawable: " + dimensionPixelSize + " | " + (drawable == null));
                if (drawable != null) {
                    drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                }
                rb.setCompoundDrawables(null, null, drawable, null);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v instanceof RadioButton) {
            RadioButton radioButton = (RadioButton) v;
            radioButton.setChecked(!radioButton.isChecked());
        }
        switch (v.getId()) {
            case R.id.jly_rb_hengxian /* -1609953630 */:
                IBackCar360PagePresenter iBackCar360PagePresenter = this.iBackCar360PagePresenter;
                if (iBackCar360PagePresenter != null) {
                    iBackCar360PagePresenter.customHengxianEvt();
                }
                break;
            case R.id.jly_rb_houshi /* -1609953629 */:
                IBackCar360PagePresenter iBackCar360PagePresenter2 = this.iBackCar360PagePresenter;
                if (iBackCar360PagePresenter2 != null) {
                    iBackCar360PagePresenter2.customHoushiEvt();
                }
                break;
            case R.id.jly_rb_other /* -1609953628 */:
                IBackCar360PagePresenter iBackCar360PagePresenter3 = this.iBackCar360PagePresenter;
                if (iBackCar360PagePresenter3 != null) {
                    iBackCar360PagePresenter3.customOtherEvt();
                }
                break;
            case R.id.jly_rb_qianshi /* -1609953627 */:
                IBackCar360PagePresenter iBackCar360PagePresenter4 = this.iBackCar360PagePresenter;
                if (iBackCar360PagePresenter4 != null) {
                    iBackCar360PagePresenter4.customQianshiEvt();
                }
                break;
            case R.id.jly_rb_quan /* -1609953626 */:
                IBackCar360PagePresenter iBackCar360PagePresenter5 = this.iBackCar360PagePresenter;
                if (iBackCar360PagePresenter5 != null) {
                    iBackCar360PagePresenter5.customQuanEvt();
                }
                break;
            case R.id.jly_rb_quanhou /* -1609953625 */:
                IBackCar360PagePresenter iBackCar360PagePresenter6 = this.iBackCar360PagePresenter;
                if (iBackCar360PagePresenter6 != null) {
                    iBackCar360PagePresenter6.customQuanhouEvt();
                }
                break;
            case R.id.jly_rb_quanjing /* -1609953624 */:
                IBackCar360PagePresenter iBackCar360PagePresenter7 = this.iBackCar360PagePresenter;
                if (iBackCar360PagePresenter7 != null) {
                    iBackCar360PagePresenter7.customQuanjingEvt();
                }
                break;
            case R.id.jly_rb_shuxian /* -1609953623 */:
                IBackCar360PagePresenter iBackCar360PagePresenter8 = this.iBackCar360PagePresenter;
                if (iBackCar360PagePresenter8 != null) {
                    iBackCar360PagePresenter8.customShuxianEvt();
                }
                break;
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt01() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    private void clearCheck() {
        this.jly_rb_quanjing.setChecked(false);
        this.jly_rb_quan.setChecked(false);
        this.jly_rb_quanhou.setChecked(false);
        this.jly_rb_shuxian.setChecked(false);
        this.jly_rb_qianshi.setChecked(false);
        this.jly_rb_houshi.setChecked(false);
        this.jly_rb_hengxian.setChecked(false);
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt02() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt03() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt04() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt05() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt06() {
        check(R.id.jly_rb_quan);
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(0);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    private void check(int checkID) {
        RadioButton radioButton = this.jly_rb_quanjing;
        radioButton.setChecked(radioButton.getId() == checkID);
        RadioButton radioButton2 = this.jly_rb_quan;
        radioButton2.setChecked(radioButton2.getId() == checkID);
        RadioButton radioButton3 = this.jly_rb_quanhou;
        radioButton3.setChecked(radioButton3.getId() == checkID);
        RadioButton radioButton4 = this.jly_rb_shuxian;
        radioButton4.setChecked(radioButton4.getId() == checkID);
        RadioButton radioButton5 = this.jly_rb_qianshi;
        radioButton5.setChecked(radioButton5.getId() == checkID);
        RadioButton radioButton6 = this.jly_rb_houshi;
        radioButton6.setChecked(radioButton6.getId() == checkID);
        RadioButton radioButton7 = this.jly_rb_hengxian;
        radioButton7.setChecked(radioButton7.getId() == checkID);
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt07() {
        check(R.id.jly_rb_shuxian);
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(0);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt08() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(0);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt09() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(0);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt10() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(0);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt11() {
        check(R.id.jly_rb_quanjing);
        this.jly_iv_left_car.setVisibility(0);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt12() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt13() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(0);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt14() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(0);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt15() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(0);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt16() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(0);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt17() {
        check(R.id.jly_rb_qianshi);
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt18() {
        check(R.id.jly_rb_houshi);
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt19() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt20() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IBackCar360PageView
    public void notify360StateEvt21() {
        clearCheck();
        this.jly_iv_left_car.setVisibility(8);
        this.jly_iv_center_car.setVisibility(8);
        this.jly_rb_other.setText(this.iBackCar360PagePresenter.getCurCameraType() + "");
    }
}
