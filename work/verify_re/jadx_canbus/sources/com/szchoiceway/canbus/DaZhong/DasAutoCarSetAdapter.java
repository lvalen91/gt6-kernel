package com.szchoiceway.canbus.DaZhong;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DasAutoCarSetAdapter extends BaseAdapter {
    public static final int Onlyfont = 3;
    private static final int THREE = 2;
    public static final String TITLE = "title";
    public static final int TYPE_COMPANY = 1;
    public static final int TYPE_TITLE = 0;
    private boolean bGolf7Enable;
    private CarSetClickListener carSetClickListener;
    private Context context;
    public int dayOfMonth;
    public int hourOfDay;
    private boolean issFistInit;
    public int minute;
    public int monthOfYear;
    public int year;
    private List<String> contentList = new ArrayList();
    private List<String> tagThreeList = new ArrayList();
    private List<String> names = new ArrayList();
    private List<String> tagOnlyText = new ArrayList();
    private DateAndTimeEntity mDateAndTimeEntity = new DateAndTimeEntity();
    private int index = -1;
    DasAutoEntity mDasAutoEntity = new DasAutoEntity();

    public interface CarSetClickListener {
        void onItemClick(int position, boolean isNext);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 4;
    }

    public DasAutoCarSetAdapter(Context context, boolean bHiworld) {
        this.bGolf7Enable = false;
        this.issFistInit = true;
        this.context = context;
        this.bGolf7Enable = bHiworld;
        if (this.issFistInit) {
            initData();
        }
        this.issFistInit = false;
    }

    String getString(int id) {
        return this.context.getResources().getString(id);
    }

    public void SetAdapterTime(int year, int monthOfYear, int dayOfMonth, int hourOfDay, int minute) {
        this.year = year;
        this.monthOfYear = monthOfYear;
        this.dayOfMonth = dayOfMonth;
        this.hourOfDay = hourOfDay;
        this.minute = minute;
    }

    private synchronized void initData() {
        addData(getString(R.string.lbl_tyres_set_or_assist_system), "title");
        addData("Winter Tyres/Speed Warning", this.mDasAutoEntity.tyre_ags2 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData("Warning at(km/h)", this.mDasAutoEntity.tyre_ags3 + "km/h");
        addData(getString(R.string.lbl_rain_sensor), this.mDasAutoEntity.assist_ags2 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lbl_light_set), "title");
        addData(getString(R.string.lb_datetime_running_lights), this.mDasAutoEntity.light_args9 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lbl_footpath_light), this.mDasAutoEntity.light_args12 + "%");
        String[] strArr = {"10s", "20s", "30s"};
        if (this.mDasAutoEntity.light_args10 > 1) {
            addData(getString(R.string.lbl_home_lighting_function), strArr[this.mDasAutoEntity.light_args10 - 1]);
        } else {
            addData(getString(R.string.lbl_home_lighting_function), "10s");
        }
        if (this.mDasAutoEntity.light_args11 > 1) {
            addData(getString(R.string.lbl_function_of_lighting_up_from_home), strArr[this.mDasAutoEntity.light_args11 - 1]);
        } else {
            addData(getString(R.string.lbl_function_of_lighting_up_from_home), "10s");
        }
        addData(getString(R.string.lbl_interior_lamp_brightness_value), this.mDasAutoEntity.light_args13 + "%");
        addData(getString(R.string.lbl_drive_on_the_left), this.mDasAutoEntity.light_args7 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lbl_smart_headlight), this.mDasAutoEntity.light_args8 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lbl_windows_and_central_control_enable), "title");
        addData(getString(R.string.lbl_front_window), this.mDasAutoEntity.winAndConsole_args8 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lbl_rear_window), this.mDasAutoEntity.winAndConsole_args9 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lbl_sliding_top_skylight), this.mDasAutoEntity.winAndConsole_args10 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lb_automatic_locking), this.mDasAutoEntity.winAndConsole_args11 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lbl_turn_the_rearview_mirror), this.mDasAutoEntity.winAndConsole_args12 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lb_door_unlocking), this.mDasAutoEntity.winAndConsole_args13 ? getString(R.string.lbl_all) : getString(R.string.lbl_only_drivers_door));
        addData(getString(R.string.lbl_unlock_the_suitcase_separately), this.mDasAutoEntity.winAndConsole_args14 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lbl_park_distance_control), "title");
        addData(getString(R.string.lb_automatic_activation), this.mDasAutoEntity.mealugeWainings_args2 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lb_front_valume), this.mDasAutoEntity.mealugeWainings_args3 + "");
        addData(getString(R.string.lb_front_tone), this.mDasAutoEntity.mealugeWainings_args4 + "");
        addData(getString(R.string.lb_rear_valume), this.mDasAutoEntity.mealugeWainings_args5 + "");
        addData(getString(R.string.lb_rear_tone), this.mDasAutoEntity.mealugeWainings_args6 + "");
        addData(getString(R.string.lbl_units_setting), "title");
        addData(getString(R.string.lbl_distance_unit), this.mDasAutoEntity.unit_args7 > 0 ? "km" : "m");
        addData(getString(R.string.lbl_speed_units), this.mDasAutoEntity.unit_args8 > 0 ? "km/h" : "m/h");
        addData(getString(R.string.lbl_temperature_unit), this.mDasAutoEntity.unit_args9 > 0 ? "℃" : "℉");
        addData(getString(R.string.lbl_unit_of_capacity), new String[]{"l", "gal(us)", "gal(uk)"}[this.mDasAutoEntity.unit_args10]);
        addData(getString(R.string.lbl_energy_consumption_unit), new String[]{"l/100km", "km/l", "mpg(us)", "mpg(uk)"}[this.mDasAutoEntity.unit_args11]);
        addData(getString(R.string.lbl_pressure_unit), new String[]{"kPa", "bar", "psi"}[this.mDasAutoEntity.unit_args12]);
        addData(getString(R.string.lbl_mileage_and_maintenance_information_settings), "title");
        addData(getString(R.string.lbl_oil_level), this.mDasAutoEntity.mealugeAndMaintain_args1 + getString(R.string.lbl_case), true);
        addData(getString(R.string.lbl_Mileage_unit), this.mDasAutoEntity.mealugeAndMaintain_args2 > 0 ? "m" : "km", true);
        addData(getString(R.string.lbl_Maintenance_inspection_mile), this.mDasAutoEntity.mealugeAndMaintain_args3 + "", true);
        addData(getString(R.string.lbl_maintenance_period_mile), this.mDasAutoEntity.mealugeAndMaintain_args5 + "", true);
        addData(getString(R.string.lbl_maintenance_period), this.mDasAutoEntity.mealugeAndMaintain_args6 + "", true);
        addData(getString(R.string.lbl_motor_speed), this.mDasAutoEntity.machineRoundSpeed_args2 + "r/min", true);
        addData(getString(R.string.lb_Maintenance_inspection), this.mDasAutoEntity.mealugeAndMaintain_args4 + "", true);
        addData(getString(R.string.lb_total_distance), this.mDasAutoEntity.machineRoundSpeed_args1 + "", true);
        addData(getString(R.string.lb_wiper_is_in_maintenance_position), this.mDasAutoEntity.mealugeAndMaintain_args7 ? getString(R.string.lb_in) : getString(R.string.lb_be_not_in));
        addData(getString(R.string.lbl_reset_maintenance_information), "", true);
        addData(R.string.lb_date_time_set, "title");
        addData(getString(R.string.lb_clock_source), this.mDateAndTimeEntity.dataAndTime_args1 != 0 ? "manual" : "gps");
        addData(getString(R.string.lb_daylight_saving_time), this.mDateAndTimeEntity.dataAndTime_args4 != 0 ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(getString(R.string.lb_timer_format), this.mDateAndTimeEntity.dataAndTime_args6 != 0 ? "24h" : "12h");
        addData(getString(R.string.lb_format), new String[]{"", "DD.MM.YYYY", "YYYY.MM.DD", "MM.DD.YYYY"}[Math.abs(this.mDateAndTimeEntity.dataAndTime_args10)]);
        String str = "";
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(11);
        int i2 = calendar.get(12);
        int i3 = calendar.get(13);
        int i4 = calendar.get(1);
        int i5 = calendar.get(2);
        int i6 = calendar.get(5);
        if (this.mDateAndTimeEntity.dataAndTime_args10 == 1) {
            str = String.format("%02d.%02d.%04d", Integer.valueOf(i6), Integer.valueOf(i5), Integer.valueOf(i4));
        } else if (this.mDateAndTimeEntity.dataAndTime_args10 == 2) {
            str = String.format("%04d-%02d-%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
        } else if (this.mDateAndTimeEntity.dataAndTime_args10 == 3) {
            str = String.format("%02d-%02d-%04d", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i4));
        }
        addData(getString(R.string.lb_date), str, true, true);
        addData(getString(R.string.lb_timer), this.mDateAndTimeEntity.dataAndTime_args6 == 0 ? new SimpleDateFormat("hh:mm:ss").format(new Date()) : String.format("%02d:%02d:%02d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)), true, true);
    }

    private void addData(String key, String content, boolean isThree, boolean bOnlyfont) {
        int i = this.index + 1;
        this.index = i;
        if (this.issFistInit) {
            this.contentList.add(i, content);
            this.names.add(this.index, key);
        } else {
            this.contentList.set(i, content);
            this.names.set(this.index, key);
        }
        if (isThree && bOnlyfont && this.issFistInit) {
            this.tagOnlyText.add(key);
        }
    }

    private void addData(int key, String content) {
        int i = this.index + 1;
        this.index = i;
        if (this.issFistInit) {
            this.names.add(i, getString(key));
            this.contentList.add(this.index, content);
        } else {
            this.names.set(i, getString(key));
            this.contentList.set(this.index, content);
        }
    }

    private void addData(String key, String content) {
        int i = this.index + 1;
        this.index = i;
        if (this.issFistInit) {
            this.names.add(i, key);
            this.contentList.add(this.index, content);
        } else {
            this.names.set(i, key);
            this.contentList.set(this.index, content);
        }
    }

    private void addData(int key, String content, boolean isThree) {
        int i = this.index + 1;
        this.index = i;
        if (this.issFistInit) {
            this.contentList.add(i, content);
            this.names.add(this.index, getString(key));
        } else {
            this.contentList.set(i, content);
            this.names.set(this.index, getString(key));
        }
        if (isThree && this.issFistInit) {
            this.tagThreeList.add(getString(key));
        }
    }

    private void addData(String key, String content, boolean isThree) {
        int i = this.index + 1;
        this.index = i;
        if (this.issFistInit) {
            this.contentList.add(i, content);
            this.names.add(this.index, key);
        } else {
            this.contentList.set(i, content);
            this.names.set(this.index, key);
        }
        if (isThree && this.issFistInit) {
            this.tagThreeList.add(key);
        }
    }

    private void addData(int key, String content, boolean isThree, boolean bOnlyfont) {
        int i = this.index + 1;
        this.index = i;
        if (this.issFistInit) {
            this.contentList.add(i, content);
            this.names.add(this.index, getString(key));
        } else {
            this.contentList.set(i, content);
            this.names.set(this.index, getString(key));
        }
        if (isThree && bOnlyfont && this.issFistInit) {
            this.tagOnlyText.add(getString(key));
        }
    }

    public void updateData(DasAutoEntity dasAutoEntity, DateAndTimeEntity mDateAndTimeEntity) {
        this.mDasAutoEntity = dasAutoEntity;
        this.mDateAndTimeEntity = mDateAndTimeEntity;
        this.index = -1;
        initData();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.names.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (this.contentList.get(position).equals("title") || position == 0) {
            return 0;
        }
        if (this.tagThreeList.contains(this.names.get(position))) {
            return 2;
        }
        return this.tagOnlyText.contains(this.names.get(position)) ? 3 : 1;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup viewGroup) {
        TitleViewHolder titleViewHolder;
        ComViewHolder comViewHolder;
        Item2ViewHolder item2ViewHolder;
        Item2ViewHolder item2ViewHolder2;
        int itemViewType = getItemViewType(position);
        if (itemViewType == 0) {
            if (convertView == null) {
                convertView = LayoutInflater.from(this.context).inflate(R.layout.car_set_itemtitle_layout, (ViewGroup) null);
                titleViewHolder = new TitleViewHolder();
                titleViewHolder.title = (TextView) convertView.findViewById(R.id.tv_car_set_title);
                convertView.setBackground(null);
                convertView.setTag(titleViewHolder);
            } else {
                titleViewHolder = (TitleViewHolder) convertView.getTag();
            }
            titleViewHolder.title.setText(this.names.get(position));
        } else if (itemViewType == 1) {
            if (convertView == null) {
                convertView = LayoutInflater.from(this.context).inflate(R.layout.customer_button_item, (ViewGroup) null);
                comViewHolder = new ComViewHolder();
                comViewHolder.f4com = (TextView) convertView.findViewById(R.id.itemName);
                comViewHolder.icon = (TextView) convertView.findViewById(R.id.itemContent);
                comViewHolder.next = (ImageButton) convertView.findViewById(R.id.btnRight);
                comViewHolder.pre = (ImageButton) convertView.findViewById(R.id.btnLeft);
                convertView.setTag(comViewHolder);
            } else {
                comViewHolder = (ComViewHolder) convertView.getTag();
            }
            comViewHolder.next.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.DasAutoCarSetAdapter.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DasAutoCarSetAdapter.this.nextClick(position);
                }
            });
            comViewHolder.pre.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.DasAutoCarSetAdapter.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DasAutoCarSetAdapter.this.preClick(position);
                }
            });
            comViewHolder.f4com.setText(this.names.get(position));
            comViewHolder.icon.setText(this.contentList.get(position));
        } else if (itemViewType == 2) {
            if (convertView == null) {
                convertView = LayoutInflater.from(this.context).inflate(R.layout.car_set_item2_layout, (ViewGroup) null);
                item2ViewHolder = new Item2ViewHolder();
                item2ViewHolder.key = (TextView) convertView.findViewById(R.id.tv_item2_name);
                item2ViewHolder.value = (TextView) convertView.findViewById(R.id.tv_item2_content);
                convertView.setBackground(null);
                convertView.setTag(item2ViewHolder);
            } else {
                item2ViewHolder = (Item2ViewHolder) convertView.getTag();
            }
            item2ViewHolder.key.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.DasAutoCarSetAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DasAutoCarSetAdapter.this.nextClick(position);
                }
            });
            item2ViewHolder.value.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.DasAutoCarSetAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DasAutoCarSetAdapter.this.preClick(position);
                }
            });
            item2ViewHolder.key.setText(this.names.get(position));
            item2ViewHolder.value.setText(this.contentList.get(position));
        } else if (itemViewType == 3) {
            if (convertView == null) {
                convertView = LayoutInflater.from(this.context).inflate(R.layout.golf7_set_item_layout_onlyfont, (ViewGroup) null);
                item2ViewHolder2 = new Item2ViewHolder();
                item2ViewHolder2.key = (TextView) convertView.findViewById(R.id.tv_item_name_onlyfont);
                item2ViewHolder2.value = (TextView) convertView.findViewById(R.id.tv_item_content_onlyfont);
                convertView.setBackground(null);
                convertView.setTag(item2ViewHolder2);
            } else {
                item2ViewHolder2 = (Item2ViewHolder) convertView.getTag();
            }
            item2ViewHolder2.key.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.DasAutoCarSetAdapter.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DasAutoCarSetAdapter.this.nextClick(position);
                }
            });
            item2ViewHolder2.value.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.DasAutoCarSetAdapter.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DasAutoCarSetAdapter.this.preClick(position);
                }
            });
            item2ViewHolder2.key.setText(this.names.get(position));
            item2ViewHolder2.value.setText(this.contentList.get(position));
        }
        return convertView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nextClick(int position) {
        this.carSetClickListener.onItemClick(position, true);
    }

    public void setOnCarSetListener(CarSetClickListener carSetClickListener) {
        this.carSetClickListener = carSetClickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void preClick(int position) {
        this.carSetClickListener.onItemClick(position, false);
    }

    private class TitleViewHolder {
        TextView title;

        private TitleViewHolder() {
        }
    }

    private class ComViewHolder {

        /* JADX INFO: renamed from: com, reason: collision with root package name */
        TextView f4com;
        TextView icon;
        ImageButton next;
        ImageButton pre;

        private ComViewHolder() {
        }
    }

    private class Item2ViewHolder {
        TextView key;
        TextView value;

        private Item2ViewHolder() {
        }
    }
}
