package com.szchoiceway.canbus.jly.views;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.szchoiceway.canbus.R;
import com.szchoiceway.canbus.jly.IJLYService;
import com.szchoiceway.canbus.jly.adapter.ViewPagerAdapter;
import com.szchoiceway.canbus.jly.data.DataEntity;
import com.szchoiceway.utils.ChUIUtil;
import com.szchoiceway.view.DayNightVerticalSeekBar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class PowerAmplifierView1 extends PowerAmplifierView implements View.OnClickListener, SeekBar.OnSeekBarChangeListener, View.OnLongClickListener, IPowerAmpView, BalanceSelector.OnBalanceChangeListener, DayNightVerticalSeekBar.OnSeekFreqListener {
    private static final int BALANCE_MAX_VALUE = 30;
    private BalanceSelector balance;
    private CheckBox chk_huanyao;
    IPowerAmpPresenter iPowerAmpPresenter;
    private DayNightVerticalSeekBar seekBar;
    private DayNightVerticalSeekBar seekBar1;
    private DayNightVerticalSeekBar seekBar2;
    private TextView tv_vol;
    private TextView tv_vol1;
    private TextView tv_vol2;
    private ViewPager viewPager;
    private static final int[] MIDDLE = {15, 15};
    private static final int[] FRONT_L = {7, 7};
    private static final int[] FRONT_R = {23, 7};
    private static final int[] READER_L = {7, 23};
    private static final int[] READER_R = {23, 23};

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }

    public PowerAmplifierView1(Context context) {
        super(context);
    }

    public PowerAmplifierView1(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public PowerAmplifierView1(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public PowerAmplifierView1(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override // com.szchoiceway.canbus.jly.views.PowerAmplifierView
    protected void onBindCanbus(IJLYService ijryService) {
        IPowerAmpPresenter iPowerAmpPresenter = this.iPowerAmpPresenter;
        if (iPowerAmpPresenter != null) {
            iPowerAmpPresenter.onBindCanbus(ijryService);
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.PowerAmplifierView
    public void setData(final ConcurrentHashMap<Integer, DataEntity> showItems) {
        getMainHandler().post(new Runnable() { // from class: com.szchoiceway.canbus.jly.views.PowerAmplifierView1.1
            @Override // java.lang.Runnable
            public void run() {
                if (PowerAmplifierView1.this.iPowerAmpPresenter != null) {
                    PowerAmplifierView1.this.iPowerAmpPresenter.setData(showItems);
                }
            }
        });
    }

    @Override // com.szchoiceway.canbus.jly.views.PowerAmplifierView
    protected void initView(View v) {
        initViewPage(v);
        this.iPowerAmpPresenter = new PowerAmpPresenter(this);
    }

    private void initViewPage(View v) {
        int[] iArr = {R.id.btn_miaobiao, R.id.btn_shengyin, R.id.btn_reset, R.id.btn_yinxiao};
        for (int i = 0; i < 4; i++) {
            View viewFindViewById = v.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.viewPager = (ViewPager) v.findViewById(R.id.viewPager);
        this.viewPager.setAdapter(new ViewPagerAdapter(createChildView(), this.mContext));
    }

    private List<View> createChildView() {
        ArrayList arrayList = new ArrayList();
        View viewInflate = View.inflate(this.mContext, R.layout.jly_power_amp_view_child1_page_item0, null);
        initPageItem0(viewInflate);
        arrayList.add(viewInflate);
        View viewInflate2 = View.inflate(this.mContext, R.layout.jly_power_amp_view_child1_page_item1, null);
        initPageItem1(viewInflate2);
        arrayList.add(viewInflate2);
        return arrayList;
    }

    private void initPageItem0(View v) {
        int[] iArr = {R.id.btnVolAdd, R.id.btnVolAdd1, R.id.btnVolAdd2, R.id.btnVolSub, R.id.btnVolSub1, R.id.btnVolSub2, R.id.chk_huanyao};
        int[] iArr2 = {R.id.btnVolAdd, R.id.btnVolAdd1, R.id.btnVolAdd2, R.id.btnVolSub, R.id.btnVolSub1, R.id.btnVolSub2};
        for (int i = 0; i < 7; i++) {
            View viewFindViewById = v.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            View viewFindViewById2 = v.findViewById(iArr2[i2]);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnLongClickListener(this);
            }
        }
        this.seekBar = (DayNightVerticalSeekBar) v.findViewById(R.id.sk_vol);
        this.seekBar1 = (DayNightVerticalSeekBar) v.findViewById(R.id.sk_vol1);
        this.seekBar2 = (DayNightVerticalSeekBar) v.findViewById(R.id.sk_vol2);
        this.tv_vol = (TextView) v.findViewById(R.id.tv_vol);
        this.tv_vol1 = (TextView) v.findViewById(R.id.tv_vol1);
        this.tv_vol2 = (TextView) v.findViewById(R.id.tv_vol2);
        this.chk_huanyao = (CheckBox) v.findViewById(R.id.chk_huanyao);
        this.seekBar.setOnSeekListener(this);
        this.seekBar1.setOnSeekListener(this);
        this.seekBar2.setOnSeekListener(this);
    }

    private void initPageItem1(View inflate) {
        int[] iArr = {R.id.btn_custom_set0, R.id.btn_custom_set1, R.id.btn_custom_set2, R.id.btn_custom_set3, R.id.btn_custom_set4};
        for (int i = 0; i < 5; i++) {
            View viewFindViewById = inflate.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        BalanceSelector balanceSelector = (BalanceSelector) inflate.findViewById(R.id.balance);
        this.balance = balanceSelector;
        balanceSelector.setMaxValue(30);
        this.balance.setOnBalanceChangeListener(this);
    }

    @Override // com.szchoiceway.canbus.jly.views.PowerAmplifierView
    protected View getView() {
        return getView(R.layout.jly_power_amp_view_child1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.btnVolAdd2 /* -1609954384 */:
                this.seekBar2.setTag(Integer.valueOf(v.getId()));
                break;
            case R.id.btnVolSub2 /* -1609954381 */:
                this.seekBar2.setTag(Integer.valueOf(v.getId()));
                break;
            case R.id.btn_custom_set0 /* -1609954351 */:
                BalanceSelector balanceSelector = this.balance;
                int[] iArr = MIDDLE;
                balanceSelector.setBalanceValueCustom(iArr[0], iArr[1]);
                break;
            case R.id.btn_custom_set1 /* -1609954350 */:
                BalanceSelector balanceSelector2 = this.balance;
                int[] iArr2 = FRONT_L;
                balanceSelector2.setBalanceValueCustom(iArr2[0], iArr2[1]);
                break;
            case R.id.btn_custom_set2 /* -1609954349 */:
                BalanceSelector balanceSelector3 = this.balance;
                int[] iArr3 = FRONT_R;
                balanceSelector3.setBalanceValueCustom(iArr3[0], iArr3[1]);
                break;
            case R.id.btn_custom_set3 /* -1609954348 */:
                BalanceSelector balanceSelector4 = this.balance;
                int[] iArr4 = READER_L;
                balanceSelector4.setBalanceValueCustom(iArr4[0], iArr4[1]);
                break;
            case R.id.btn_custom_set4 /* -1609954347 */:
                BalanceSelector balanceSelector5 = this.balance;
                int[] iArr5 = READER_R;
                balanceSelector5.setBalanceValueCustom(iArr5[0], iArr5[1]);
                break;
            case R.id.btn_miaobiao /* -1609954339 */:
                this.iPowerAmpPresenter.onCustomClickMiaoBiao();
                ViewPager viewPager = this.viewPager;
                if (viewPager != null) {
                    viewPager.setCurrentItem(1, true);
                }
                break;
            case R.id.btn_reset /* -1609954336 */:
                reset();
                break;
            case R.id.btn_shengyin /* -1609954335 */:
                this.iPowerAmpPresenter.onCustomClickVol();
                ViewPager viewPager2 = this.viewPager;
                if (viewPager2 != null) {
                    viewPager2.setCurrentItem(0, true);
                }
                break;
            case R.id.btn_yinxiao /* -1609954331 */:
                this.iPowerAmpPresenter.onCustomClickYinxiao();
                Intent intent = new Intent();
                intent.addCategory("android.intent.category.LAUNCHER");
                intent.setComponent(new ComponentName(ChUIUtil.DSP_PACKAGE_NAME, ChUIUtil.DSP_CLASS_NAME));
                intent.setFlags(270532608);
                try {
                    this.mContext.startActivity(intent);
                } catch (Exception unused) {
                    return;
                }
                break;
            case R.id.chk_huanyao /* -1609954130 */:
                if (v instanceof CheckBox) {
                    CheckBox checkBox = (CheckBox) v;
                    checkBox.setChecked(!checkBox.isChecked());
                    this.iPowerAmpPresenter.onCustomClickHuanYao(!checkBox.isChecked());
                }
                break;
        }
    }

    private void reset() {
        this.iPowerAmpPresenter.onCustomClickReset();
        this.chk_huanyao.setChecked(false);
        this.seekBar.setProgress(20);
        this.tv_vol.setText("20");
        this.seekBar1.setProgress(15);
        this.tv_vol1.setText("15");
        this.seekBar2.setProgress(15);
        this.tv_vol2.setText("15");
        this.balance.setBalanceValue(15, 15);
    }

    private boolean isCustomClick(SeekBar seekBar) {
        int[] iArr = {R.id.btnVolAdd, R.id.btnVolAdd1, R.id.btnVolAdd2, R.id.btnVolSub, R.id.btnVolSub1, R.id.btnVolSub2};
        Object tag = seekBar.getTag();
        if (tag != null) {
            seekBar.setTag(null);
            int iIntValue = ((Integer) tag).intValue();
            for (int i = 0; i < 6; i++) {
                if (iIntValue == iArr[i]) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(final View v) {
        v.getId();
        return true;
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpView
    public void onRefreshHuanyao(boolean b) {
        CheckBox checkBox = this.chk_huanyao;
        if (checkBox != null) {
            checkBox.setChecked(b);
        }
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpView
    public void onRefreshSeek0(int value, int max) {
        this.seekBar.setMax(max);
        this.seekBar.setProgress(value);
        this.tv_vol.setText(value + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpView
    public void onRefreshSeek1(int value, int max) {
        this.seekBar1.setMax(max);
        this.seekBar1.setProgress(value);
        this.tv_vol1.setText(value + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpView
    public void onRefreshSeek2(int value, int max) {
        this.seekBar2.setMax(max);
        this.seekBar2.setProgress(value);
        this.tv_vol2.setText(value + "");
    }

    @Override // com.szchoiceway.canbus.jly.views.IPowerAmpView
    public void onRefreshBalance(int value, int value1) {
        this.balance.setBalanceValue(value, value1);
    }

    @Override // com.szchoiceway.canbus.jly.views.BalanceSelector.OnBalanceChangeListener
    public void onBalanceChange(int bal, int fad) {
        Log.e(PowerAmplifierView.TAG, "=========bal===" + bal);
        Log.e(PowerAmplifierView.TAG, "=========fad===" + fad);
        this.iPowerAmpPresenter.customBalanceChange(bal, fad);
    }

    @Override // com.szchoiceway.view.DayNightVerticalSeekBar.OnSeekFreqListener
    public void onSeekStop(View v, float freq) {
        int i = (int) freq;
        switch (v.getId()) {
            case R.id.sk_vol /* -1609952857 */:
                this.tv_vol.setText(i + "");
                this.iPowerAmpPresenter.onCustomChangeSeek0(i);
                break;
            case R.id.sk_vol1 /* -1609952856 */:
                this.tv_vol1.setText(i + "");
                this.iPowerAmpPresenter.onCustomChangeSeek1(i);
                break;
            case R.id.sk_vol2 /* -1609952855 */:
                this.tv_vol2.setText(i + "");
                this.iPowerAmpPresenter.onCustomChangeSeek2(i);
                break;
        }
    }

    @Override // com.szchoiceway.view.DayNightVerticalSeekBar.OnSeekFreqListener
    public void onSeeking(View v, float freq) {
        Log.i(PowerAmplifierView.TAG, "onSeeking:    " + freq);
        int i = (int) freq;
        switch (v.getId()) {
            case R.id.sk_vol /* -1609952857 */:
                this.tv_vol.setText(i + "");
                this.iPowerAmpPresenter.onCustomChangeSeek0(i);
                break;
            case R.id.sk_vol1 /* -1609952856 */:
                this.tv_vol1.setText(i + "");
                this.iPowerAmpPresenter.onCustomChangeSeek1(i);
                break;
            case R.id.sk_vol2 /* -1609952855 */:
                this.tv_vol2.setText(i + "");
                this.iPowerAmpPresenter.onCustomChangeSeek2(i);
                break;
        }
    }

    private static final class LongClickThread extends Thread {
        boolean isAdd;
        private OnValueChange onValueChange;
        private final View v;
        int value;

        public interface OnValueChange {
            void change(int values);
        }

        public LongClickThread(int value, View view, boolean isAdd, OnValueChange onValueChange) {
            this.onValueChange = onValueChange;
            this.v = (View) new WeakReference(view).get();
            this.value = value;
            this.isAdd = isAdd;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.v.isPressed()) {
                SystemClock.sleep(100L);
                if (this.isAdd) {
                    this.value++;
                } else {
                    this.value--;
                }
                OnValueChange onValueChange = this.onValueChange;
                if (onValueChange != null) {
                    onValueChange.change(this.value);
                }
            }
        }
    }
}
