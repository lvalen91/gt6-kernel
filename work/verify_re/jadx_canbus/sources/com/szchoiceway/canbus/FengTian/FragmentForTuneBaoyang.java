package com.szchoiceway.canbus.FengTian;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.DatePicker;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentForTuneBaoyang extends FragmentCanBase implements View.OnClickListener {
    private static final int REQUEST_BAOYANG_KEY = 0;
    public static final String TAG = "FragmentForTuneBaoyang";
    private View mView = null;
    private TextView tv_tixing_zongshu = null;
    private TextView mTvCurTime = null;
    private String StrStartTime = "2017-08-08";
    private String StrEndTime = "2017-08-08";
    private int mBaoYang = 0;
    private TextView mTvBaoYang = null;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentForTuneBaoyang.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentForTuneBaoyang.this.GetstBasicInfo();
            FragmentForTuneBaoyang.this.refreshView();
            FragmentForTuneBaoyang.this.set_tv_juli_view();
            FragmentForTuneBaoyang.this.set_tv_out_juli_value_view();
            FragmentForTuneBaoyang.this.set_tv_shijian_view();
            FragmentForTuneBaoyang.this.set_tv_out_shijan_value_view();
            FragmentForTuneBaoyang.this.set_tv_tixing_zongshu();
        }
    };
    DatePickerDialog.OnDateSetListener d = new DatePickerDialog.OnDateSetListener() { // from class: com.szchoiceway.canbus.FengTian.FragmentForTuneBaoyang.2
        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
            Log.i(FragmentForTuneBaoyang.TAG, "year = " + year + "-" + monthOfYear + "-" + dayOfMonth);
            FragmentCanBase.m_stBasicInfo.item_baoyang[FragmentForTuneBaoyang.this.mBaoYang].i_end_year = year;
            FragmentCanBase.m_stBasicInfo.item_baoyang[FragmentForTuneBaoyang.this.mBaoYang].i_end_month = monthOfYear + 1;
            FragmentCanBase.m_stBasicInfo.item_baoyang[FragmentForTuneBaoyang.this.mBaoYang].i_end_day = dayOfMonth;
            if (FragmentForTuneBaoyang.this.mProvider != null) {
                FragmentForTuneBaoyang.this.mProvider.updateRecord("item_baoyang_" + FragmentForTuneBaoyang.this.mBaoYang + "_i_end_year", "" + FragmentCanBase.m_stBasicInfo.item_baoyang[FragmentForTuneBaoyang.this.mBaoYang].i_end_year);
                FragmentForTuneBaoyang.this.mProvider.updateRecord("item_baoyang_" + FragmentForTuneBaoyang.this.mBaoYang + "_i_end_month", "" + FragmentCanBase.m_stBasicInfo.item_baoyang[FragmentForTuneBaoyang.this.mBaoYang].i_end_month);
                FragmentForTuneBaoyang.this.mProvider.updateRecord("item_baoyang_" + FragmentForTuneBaoyang.this.mBaoYang + "_i_end_day", "" + FragmentCanBase.m_stBasicInfo.item_baoyang[FragmentForTuneBaoyang.this.mBaoYang].i_end_day);
            }
            FragmentForTuneBaoyang.this.set_tv_tixing_zongshu();
            FragmentForTuneBaoyang.this.set_tv_shijian_view();
            FragmentForTuneBaoyang.this.set_tv_out_shijan_value_view();
        }
    };

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstance) {
        super.onCreate(savedInstance);
        Log.i(TAG, "onCreate()");
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.i(TAG, "onDestroy()");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        Log.i(TAG, "onStop()");
        super.onStop();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onResume() {
        Log.i(TAG, "onResume()");
        super.onResume();
        SendCmdLstToCanbus(new byte[]{-112, 2, 52, 1});
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        return inflater.inflate(R.layout.fragment_fortunerecords_activity_baoyangjilu, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        this.mView = view;
        initView(view);
    }

    private void initView(View view) {
        if (this.mView == null) {
            return;
        }
        int[] iArr = {R.id.Btn_juli_Prev, R.id.Btn_juli_Next, R.id.show_shijian, R.id.btn_reset, R.id.btnleft, R.id.btnRight, R.id.tvBaoYang};
        for (int i = 0; i < 7; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.mTvBaoYang = (TextView) view.findViewById(R.id.tvBaoYang);
        this.tv_tixing_zongshu = (TextView) view.findViewById(R.id.tv_tixing_zongshu);
        initBaoYangName();
        refreshView();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = CamryCan.GetstBasicInfo();
        refreshView();
        set_tv_juli_view();
        set_tv_out_juli_value_view();
        set_tv_shijian_view();
        set_tv_out_shijan_value_view();
    }

    public void initBaoYangName() {
        this.mProvider.setRecordDefaultValue("item_baoyang_0_b_name", "Engine oil");
        this.mProvider.setRecordDefaultValue("item_baoyang_1_b_name", "Oil filter");
        this.mProvider.setRecordDefaultValue("item_baoyang_2_b_name", "Rotation");
        this.mProvider.setRecordDefaultValue("item_baoyang_3_b_name", "Tyres");
        this.mProvider.setRecordDefaultValue("item_baoyang_4_b_name", "Air filter");
        this.mProvider.setRecordDefaultValue("item_baoyang_5_b_name", "Brake pad");
        this.mProvider.setRecordDefaultValue("item_baoyang_6_b_name", "V-belt");
        this.mProvider.setRecordDefaultValue("item_baoyang_7_b_name", "Coolant");
        this.mProvider.setRecordDefaultValue("item_baoyang_8_b_name", "Brake oil");
        this.mProvider.setRecordDefaultValue("item_baoyang_9_b_name", "Trans.fluid");
        this.mProvider.setRecordDefaultValue("item_baoyang_10_b_name", "Optional entry");
        this.mProvider.setRecordDefaultValue("item_baoyang_11_b_name", "Optional entry");
        this.mProvider.setRecordDefaultValue("item_baoyang_12_b_name", "Optional entry");
        this.mProvider.setRecordDefaultValue("item_baoyang_13_b_name", "Optional entry");
        this.mProvider.setRecordDefaultValue("item_baoyang_14_b_name", "Optional entry");
        if (this.mProvider != null) {
            m_stBasicInfo.item_baoyang[this.mBaoYang].b_name = this.mProvider.getRecordValue("item_baoyang_" + this.mBaoYang + "_b_name");
            m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_year = this.mProvider.getRecordInteger("item_baoyang_" + this.mBaoYang + "_i_start_year", m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_year);
            m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_month = this.mProvider.getRecordInteger("item_baoyang_" + this.mBaoYang + "_i_start_month", m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_month);
            m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_day = this.mProvider.getRecordInteger("item_baoyang_" + this.mBaoYang + "_i_start_day", m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_day);
            m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_year = this.mProvider.getRecordInteger("item_baoyang_" + this.mBaoYang + "_i_end_year", m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_year);
            m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_month = this.mProvider.getRecordInteger("item_baoyang_" + this.mBaoYang + "_i_end_month", m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_month);
            m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_day = this.mProvider.getRecordInteger("item_baoyang_" + this.mBaoYang + "_i_end_day", m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_day);
            m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng = this.mProvider.getRecordInteger("item_baoyang_" + this.mBaoYang + "_i_licheng", m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng);
            m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng_start = this.mProvider.getRecordInteger("item_baoyang_" + this.mBaoYang + "_i_licheng_start", m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng_start);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.Btn_juli_Next /* -1609956349 */:
                set_juli_add();
                update_juli_prev_next();
                break;
            case R.id.Btn_juli_Prev /* -1609956348 */:
                set_juli_sub();
                update_juli_prev_next();
                break;
            case R.id.btnRight /* -1609954487 */:
                int i = this.mBaoYang + 1;
                this.mBaoYang = i;
                if (i > 14) {
                    this.mBaoYang = 0;
                }
                refreshBaoYangInfoView();
                break;
            case R.id.btn_reset /* -1609954336 */:
                update_reset();
                break;
            case R.id.btnleft /* -1609954329 */:
                int i2 = this.mBaoYang - 1;
                this.mBaoYang = i2;
                if (i2 < 0) {
                    this.mBaoYang = 14;
                }
                refreshBaoYangInfoView();
                break;
            case R.id.show_shijian /* -1609952859 */:
                onSetDatePicker();
                break;
            case R.id.tvBaoYang /* -1609952637 */:
                Log.i(TAG, "onClick: mBaoYang = " + this.mBaoYang);
                if (this.mBaoYang > 9) {
                    Intent intent = new Intent(getContext(), (Class<?>) BaoyangNameDialog.class);
                    intent.putExtra(BaoyangNameDialog.EXTRA_baoyangName_key, this.mBaoYang);
                    startActivityForResult(intent, 0);
                }
                break;
        }
    }

    private void update_reset() {
        if (this.mProvider == null) {
            return;
        }
        m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng = 20000;
        m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng_start = m_stBasicInfo.iODOMileage;
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(1);
        int i2 = calendar.get(2) + 1;
        int i3 = calendar.get(5);
        m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_year = i;
        m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_month = i2;
        m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_day = i3;
        m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_year = i;
        m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_month = i2;
        m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_day = i3;
        this.mProvider.updateRecord("item_baoyang_" + this.mBaoYang + "_i_start_year", "" + m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_year);
        this.mProvider.updateRecord("item_baoyang_" + this.mBaoYang + "_i_start_month", "" + m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_month);
        this.mProvider.updateRecord("item_baoyang_" + this.mBaoYang + "_i_start_day", "" + m_stBasicInfo.item_baoyang[this.mBaoYang].i_start_day);
        this.mProvider.updateRecord("item_baoyang_" + this.mBaoYang + "_i_end_year", "" + m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_year);
        this.mProvider.updateRecord("item_baoyang_" + this.mBaoYang + "_i_end_month", "" + m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_month);
        this.mProvider.updateRecord("item_baoyang_" + this.mBaoYang + "_i_end_day", "" + m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_day);
        this.mProvider.updateRecord("item_baoyang_" + this.mBaoYang + "_i_licheng", "" + m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng);
        this.mProvider.updateRecord("item_baoyang_" + this.mBaoYang + "_i_licheng_start", "" + m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng_start);
        set_tv_juli_view();
        set_tv_out_juli_value_view();
        set_tv_shijian_view();
        set_tv_out_shijan_value_view();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshView() {
        String str;
        if (m_stBasicInfo.iODOMileage == 16777215) {
            str = getString(R.string.lbl_odo_mileage) + ": ----";
        } else {
            str = getString(R.string.lbl_odo_mileage) + ": " + m_stBasicInfo.iODOMileage + " Km";
        }
        WgtSetText(R.id.TvODOMileageInfo, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void set_tv_tixing_zongshu() {
        m_stBasicInfo.i_baoyang_tixing_zongshu = 0;
        for (int i = 0; i <= 12; i++) {
            if (m_stBasicInfo.item_baoyang[this.mBaoYang].b_tixing_enable) {
                boolean z = m_stBasicInfo.iODOMileage - (m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng_start + m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng) > 0;
                Calendar calendar = Calendar.getInstance();
                if (diffDays(String.format("%d-%02d-%02d", Integer.valueOf(m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_year), Integer.valueOf(m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_month), Integer.valueOf(m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_day)), String.format("%d-%02d-%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)))) < 0) {
                    z = true;
                }
                if (z) {
                    m_stBasicInfo.i_baoyang_tixing_zongshu++;
                }
            }
        }
        if (this.tv_tixing_zongshu != null) {
            if (m_stBasicInfo.i_baoyang_tixing_zongshu > 0) {
                this.tv_tixing_zongshu.setTextColor(SupportMenu.CATEGORY_MASK);
            } else {
                this.tv_tixing_zongshu.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
        WgtSetText(R.id.tv_tixing_zongshu, "" + m_stBasicInfo.i_baoyang_tixing_zongshu);
    }

    private void set_juli_sub() {
        m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng -= 500;
        if (m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng < 0) {
            m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng = 0;
        }
        set_tv_juli_view();
        set_tv_out_juli_value_view();
    }

    private void set_juli_add() {
        m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng += 500;
        set_tv_juli_view();
        set_tv_out_juli_value_view();
    }

    private void update_juli_prev_next() {
        if (this.mProvider == null) {
            return;
        }
        this.mProvider.updateRecord("item_baoyang_" + this.mBaoYang + "_i_licheng", "" + m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng);
    }

    public void set_tv_juli_view() {
        View view;
        TextView textView;
        if (getActivity() == null || (view = this.mView) == null || (textView = (TextView) view.findViewById(R.id.tv_juli)) == null) {
            return;
        }
        textView.setText("" + m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void set_tv_out_juli_value_view() {
        View view;
        if (getActivity() == null || (view = this.mView) == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.tv_out_juli_value);
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tv_out_juli_txt);
        if (textView == null || textView2 == null) {
            return;
        }
        int i = m_stBasicInfo.iODOMileage - (m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng_start + m_stBasicInfo.item_baoyang[this.mBaoYang].i_licheng);
        if (i > 0) {
            textView.setText("" + i);
            textView.setTextColor(SupportMenu.CATEGORY_MASK);
            textView2.setText(getString(R.string.lbl_qx30_Overdue_kilometers));
            textView2.setTextColor(SupportMenu.CATEGORY_MASK);
            return;
        }
        textView.setText("" + (-i));
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView2.setText(getString(R.string.lbl_qx30_Remaining_miles));
        textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void set_tv_shijian_view() {
        View view;
        TextView textView;
        if (getActivity() == null || (view = this.mView) == null || (textView = (TextView) view.findViewById(R.id.tv_shijian)) == null) {
            return;
        }
        this.StrEndTime = String.format("%d-%02d-%02d", Integer.valueOf(m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_year), Integer.valueOf(m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_month), Integer.valueOf(m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_day));
        textView.setText("" + this.StrEndTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void set_tv_out_shijan_value_view() {
        View view;
        if (getActivity() == null || (view = this.mView) == null) {
            return;
        }
        TextView textView = (TextView) view.findViewById(R.id.tv_out_shijian_value);
        TextView textView2 = (TextView) this.mView.findViewById(R.id.tv_out_shijian_txt);
        if (textView == null || textView2 == null) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        long jDiffDays = diffDays(this.StrEndTime, String.format("%d-%02d-%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))));
        if (jDiffDays >= 0) {
            textView.setText("" + jDiffDays);
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            textView2.setText(getString(R.string.lbl_qx30_Remaining_days));
            textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            return;
        }
        textView.setText("" + (-jDiffDays));
        textView.setTextColor(SupportMenu.CATEGORY_MASK);
        textView2.setText(getString(R.string.lbl_qx30_Days_Overdue));
        textView2.setTextColor(SupportMenu.CATEGORY_MASK);
    }

    private void onSetDatePicker() {
        if (getActivity() == null || this.mView == null) {
            return;
        }
        DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(), 1, this.d, m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_year, m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_month - 1, m_stBasicInfo.item_baoyang[this.mBaoYang].i_end_day);
        DatePicker datePicker = datePickerDialog.getDatePicker();
        datePicker.setCalendarViewShown(false);
        datePicker.setSpinnersShown(true);
        datePicker.setDescendantFocusability(393216);
        Window window = datePickerDialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 49;
        int height = getActivity().getWindowManager().getDefaultDisplay().getHeight() - this.mApp.getStatusBarHeight();
        Log.d(TAG, "****height**** = " + height);
        attributes.x = 0;
        if (!this.mProvider.getRecordBoolean("Sys_Wnd_In_Top", true)) {
            attributes.y = height / 2;
        } else {
            attributes.y = 0;
        }
        attributes.width = 100;
        attributes.height = 100;
        window.setAttributes(attributes);
        datePickerDialog.show();
    }

    public void refreshBaoYangInfoView() {
        initBaoYangName();
        TextView textView = this.mTvBaoYang;
        if (textView != null) {
            textView.setText(m_stBasicInfo.item_baoyang[this.mBaoYang].b_name);
        }
        set_tv_tixing_zongshu();
        refreshView();
        set_tv_juli_view();
        set_tv_out_juli_value_view();
        set_tv_shijian_view();
        set_tv_out_shijan_value_view();
    }

    private long diffDays(String endTime, String startTime) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yy-MM-dd");
        try {
            return (simpleDateFormat.parse(endTime).getTime() - simpleDateFormat.parse(startTime).getTime()) / 86400000;
        } catch (ParseException e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        View view;
        TextView textView;
        if (getActivity() == null || (view = this.mView) == null || (textView = (TextView) view.findViewById(iResID)) == null) {
            return;
        }
        textView.setText(TextStr);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void SendCmdLstToCanbus(byte[] czData) {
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
        Log.i(TAG, "SendCmdLstToCanbus: " + EventUtils.bytesToHexString(bArr));
        try {
            if (this.mApp == null || this.mApp.getEvtService() == null) {
                return;
            }
            byte[] bArr2 = new byte[length + 2];
            bArr2[0] = 13;
            bArr2[1] = 8;
            ArrayCopyUtil.arraycopy(bArr, 0, bArr2, 2, length);
            this.mApp.getEvtService().sendCanbusData(bArr2);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 0 && resultCode == -1) {
            refreshBaoYangInfoView();
        }
    }
}
