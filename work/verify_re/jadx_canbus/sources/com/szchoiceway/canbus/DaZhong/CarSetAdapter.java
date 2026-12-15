package com.szchoiceway.canbus.DaZhong;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CarSetAdapter extends BaseAdapter {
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
    public static stGolf7CarBodyStatusInfo m_stCarBodyStatusInfo = new stGolf7CarBodyStatusInfo();
    public static stGolf7TimerInfo m_Golf7TimerInfo = new stGolf7TimerInfo();
    public static stServiceInfo m_stServiceInfo = new stServiceInfo();
    private List<String> contentList = new ArrayList();
    private List<String> tagThreeList = new ArrayList();
    private List<String> names = new ArrayList();
    private List<String> tagOnlyText = new ArrayList();
    private int index = -1;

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

    public CarSetAdapter(Context context, boolean bHiworld) {
        this.bGolf7Enable = false;
        this.issFistInit = true;
        this.context = context;
        this.bGolf7Enable = bHiworld;
        if (1 != 0) {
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
        String string;
        int i;
        String string2;
        addData(R.string.lb_esc_system, "title");
        if (stGolf7CarBodyStatusInfo.byESCsystemOn == 1) {
            string = getString(R.string.lb_activated);
        } else if (stGolf7CarBodyStatusInfo.byESCsystemOn == 2) {
            string = getString(R.string.lbl_esc_movement_mode);
        } else {
            string = getString(R.string.lb_off);
        }
        addData(R.string.lb_esc_system, string);
        addData(R.string.lb_tire, "title");
        addData(R.string.lbl_indirect_tire_pressure_calibration, "SET", true, true);
        addData(R.string.lb_speed_warning, stGolf7CarBodyStatusInfo.bSpeedwarningOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        String string3 = stGolf7CarBodyStatusInfo.iSpeed + " km/h";
        addData(R.string.lb_speed, string3);
        addData(R.string.lb_driver_guidance_system, "title");
        String string4 = "";
        if (this.bGolf7Enable) {
            if (stGolf7CarBodyStatusInfo.byACCDriveprogram == 0) {
                string4 = getString(R.string.lb_eco);
            } else if (stGolf7CarBodyStatusInfo.byACCDriveprogram == 1) {
                string4 = getString(R.string.lb_normal);
            } else if (stGolf7CarBodyStatusInfo.byACCDriveprogram == 2) {
                string4 = getString(R.string.lb_sport);
            }
        } else if (stGolf7CarBodyStatusInfo.byACCDriveprogram == 2) {
            string4 = getString(R.string.lb_sport);
        } else if (stGolf7CarBodyStatusInfo.byACCDriveprogram == 3) {
            string4 = getString(R.string.lb_eco);
        } else {
            string4 = getString(R.string.lb_normal);
        }
        addData(R.string.lb_travel_program, string4);
        addData(R.string.lb_last_selected_distance_between_vehicles, stGolf7CarBodyStatusInfo.bLastdistanceOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        if (stGolf7CarBodyStatusInfo.byACCDistance == 0) {
            string3 = getString(R.string.lb_veryclose);
        } else if (stGolf7CarBodyStatusInfo.byACCDistance == 1) {
            string3 = getString(R.string.lb_close);
        } else if (stGolf7CarBodyStatusInfo.byACCDistance == 2) {
            string3 = getString(R.string.lb_medium);
        } else if (stGolf7CarBodyStatusInfo.byACCDistance == 3) {
            string3 = getString(R.string.lb_far_large);
        } else if (stGolf7CarBodyStatusInfo.byACCDistance == 4) {
            string3 = getString(R.string.lb_veryfar);
        }
        addData(R.string.lb_vehicle_distance, string3);
        addData(R.string.lb_front_auxiliary_system, stGolf7CarBodyStatusInfo.bFrontAssistActiveOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_driver_fatigue_recognition_system, stGolf7CarBodyStatusInfo.bDriverAlertSystemOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_factory_parking_manoeuvring, "title");
        addData(R.string.lb_automatic_activation, stGolf7CarBodyStatusInfo.bActivateautomaticallyOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_front_valume, ((int) stGolf7CarBodyStatusInfo.byFrontvolume) + "");
        addData(R.string.lb_front_tone, ((int) stGolf7CarBodyStatusInfo.byFronttonesetting) + "");
        addData(R.string.lb_rear_valume, ((int) stGolf7CarBodyStatusInfo.byRearvolume) + "");
        String string5 = ((int) stGolf7CarBodyStatusInfo.byReartonesetting) + "";
        addData(R.string.lb_rear_tone, string5);
        addData(R.string.lb_factory_light, "title");
        addData(R.string.lb_light_in_rain, stGolf7CarBodyStatusInfo.bAutomatic_headlight_control_in_rain ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_Lane_change_flash, stGolf7CarBodyStatusInfo.bLanechangeflash ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        if (stGolf7CarBodyStatusInfo.iSwitchontime == 0) {
            string5 = getString(R.string.lb_early);
        } else if (stGolf7CarBodyStatusInfo.iSwitchontime == 1) {
            string5 = getString(R.string.lb_medium_light);
        } else if (stGolf7CarBodyStatusInfo.iSwitchontime == 2) {
            string5 = getString(R.string.lb_late);
        }
        addData(R.string.lb_switch_on_time, string5);
        String string6 = "";
        if (this.bGolf7Enable) {
            if (stGolf7CarBodyStatusInfo.byTravelmode == 1) {
                string6 = getString(R.string.lb_right_traffic);
            } else if (stGolf7CarBodyStatusInfo.byTravelmode == 0) {
                string6 = getString(R.string.lb_left_traffic);
            }
        } else if (stGolf7CarBodyStatusInfo.byTravelmode == 0) {
            string6 = getString(R.string.lb_right_traffic);
        } else if (stGolf7CarBodyStatusInfo.byTravelmode == 1) {
            string6 = getString(R.string.lb_left_traffic);
        }
        addData(R.string.lb_travel_mode, string6);
        addData(R.string.lb_interior_switch_lighting, ((int) stGolf7CarBodyStatusInfo.byInstrument_or_switch_lighting) + "%");
        String string7 = ((int) stGolf7CarBodyStatusInfo.byDoor_ambient_light) + "%";
        addData(R.string.lb_door_ambient_light, string7);
        addData(R.string.lb_footwell_light, ((int) stGolf7CarBodyStatusInfo.byFootwell_light) + "%");
        addData(R.string.lb_coming_home, ((int) stGolf7CarBodyStatusInfo.byComing_home_function) + " s");
        addData(R.string.lb_leaving_home, ((int) stGolf7CarBodyStatusInfo.byLeaving_home_Function) + " s");
        addData(R.string.lb_rearview_mirror, "title");
        addData(R.string.lb_synchronous_adjustment, stGolf7CarBodyStatusInfo.bSynchronous_adjustment ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_lower_while_reversing, stGolf7CarBodyStatusInfo.bLower_while_reversing ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_window_wiper, "title");
        addData(R.string.lb_automatic_wiping_in_rain, stGolf7CarBodyStatusInfo.bAutomatic_wiping_in_rain ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_rear_window_wiping_in_reverse_gear, stGolf7CarBodyStatusInfo.bRear_window_wiping_in_reverse_gear ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_factory_opening_closing, "title");
        String string8 = "";
        if (this.bGolf7Enable) {
            if (stGolf7CarBodyStatusInfo.byConvOpening == 2) {
                string8 = getString(R.string.lb_off);
            } else if (stGolf7CarBodyStatusInfo.byConvOpening == 1) {
                string8 = getString(R.string.lb_driver_window);
            } else if (stGolf7CarBodyStatusInfo.byConvOpening == 0) {
                string8 = getString(R.string.lb_all_window);
            }
        } else if (stGolf7CarBodyStatusInfo.byConvOpening == 0) {
            string8 = getString(R.string.lb_off);
        } else if (stGolf7CarBodyStatusInfo.byConvOpening == 1) {
            string8 = getString(R.string.lb_driver_window);
        } else if (stGolf7CarBodyStatusInfo.byConvOpening == 2) {
            string8 = getString(R.string.lb_all_window);
        }
        addData(R.string.lb_conv_opening, string8);
        if (this.bGolf7Enable) {
            if (stGolf7CarBodyStatusInfo.byDoor_unlocking == 2) {
                string7 = getString(R.string.lb_vehicle_side);
            } else if (stGolf7CarBodyStatusInfo.byDoor_unlocking == 1) {
                string7 = getString(R.string.lb_single_door);
            } else if (stGolf7CarBodyStatusInfo.byDoor_unlocking == 0) {
                string7 = getString(R.string.lb_all_doors_);
            }
        } else if (stGolf7CarBodyStatusInfo.byDoor_unlocking == 0) {
            string7 = getString(R.string.lb_vehicle_side);
        } else if (stGolf7CarBodyStatusInfo.byDoor_unlocking == 1) {
            string7 = getString(R.string.lb_single_door);
        } else if (stGolf7CarBodyStatusInfo.byDoor_unlocking == 2) {
            string7 = getString(R.string.lb_all_doors_);
        }
        addData(R.string.lb_door_unlocking, string7);
        addData(R.string.lb_automatic_locking, stGolf7CarBodyStatusInfo.bAutomatic_locking ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_factory_multifunction_display, "title");
        addData(R.string.lb_current_consumption, stGolf7CarBodyStatusInfo.bCurrentconsumptionOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_average_consumption, stGolf7CarBodyStatusInfo.bAverageconsumptionOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_convenience_consumers, stGolf7CarBodyStatusInfo.bConvenience_consumersOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_eco_tips, stGolf7CarBodyStatusInfo.bEco_tipsOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_travelling_time, stGolf7CarBodyStatusInfo.bTravellingtimeOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_distance_traveled, stGolf7CarBodyStatusInfo.bDistance_traveledOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_average_speed, stGolf7CarBodyStatusInfo.bAveragespeedOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_digital_speed_display, stGolf7CarBodyStatusInfo.bDigital_speed_displayOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_speed_warning, stGolf7CarBodyStatusInfo.bSpeed_warningOn ? getString(R.string.lb_activated) : getString(R.string.lb_off));
        addData(R.string.lb_reset_since_start, "", true);
        addData(R.string.lb_reset_long_term, "", true);
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(11);
        int i3 = calendar.get(12);
        calendar.get(13);
        int i4 = calendar.get(1);
        int i5 = calendar.get(2);
        int i6 = calendar.get(5);
        addData(R.string.lb_date_time_set, "title");
        String string9 = "";
        if (stGolf7TimerInfo.iFormat == 0) {
            string5 = String.format("%02d.%02d.%04d", Integer.valueOf(i6), Integer.valueOf(i5 + 1), Integer.valueOf(i4));
            string9 = getString(R.string.lb_dmy);
        } else if (stGolf7TimerInfo.iFormat == 1) {
            string5 = String.format("%04d-%02d-%02d", Integer.valueOf(i4), Integer.valueOf(i5 + 1), Integer.valueOf(i6));
            string9 = getString(R.string.lb_ymd);
        } else if (stGolf7TimerInfo.iFormat == 2) {
            string5 = String.format("%02d-%02d-%04d", Integer.valueOf(i5 + 1), Integer.valueOf(i6), Integer.valueOf(i4));
            string9 = getString(R.string.lb_mdy);
        }
        addData(R.string.lb_format, string9, true, true);
        addData(R.string.lb_date, string5, true, true);
        addData(R.string.lb_timer, String.format("%02d:%02d", Integer.valueOf(i2), Integer.valueOf(i3)), true, true);
        calendar.set(11, i2);
        calendar.set(12, i3);
        calendar.set(1, i4);
        calendar.set(2, i5);
        calendar.set(5, i6);
        long timeInMillis = calendar.getTimeInMillis();
        if (timeInMillis / 1000 < 2147483647L) {
            SystemClock.setCurrentTimeMillis(timeInMillis);
        }
        addData(R.string.lb_unit, "title");
        if (this.bGolf7Enable) {
            if (stGolf7CarBodyStatusInfo.iDistanceUnit == 0) {
                string8 = "mi";
            } else if (stGolf7CarBodyStatusInfo.iDistanceUnit == 1) {
                string8 = "km";
            }
        } else if (stGolf7CarBodyStatusInfo.iDistanceUnit == 0) {
            string8 = "km";
        } else if (stGolf7CarBodyStatusInfo.iDistanceUnit == 1) {
            string8 = "mi";
        }
        addData(R.string.lb_distance, string8);
        if (this.bGolf7Enable) {
            if (stGolf7CarBodyStatusInfo.iSpeedUnit == 0) {
                string8 = "m/h";
            } else if (stGolf7CarBodyStatusInfo.iSpeedUnit == 1) {
                string8 = "km/h";
            }
        } else if (stGolf7CarBodyStatusInfo.iSpeedUnit == 0) {
            string8 = "km/h";
        } else if (stGolf7CarBodyStatusInfo.iSpeedUnit == 1) {
            string8 = "mph";
        }
        addData(R.string.lb_speed, string8);
        if (this.bGolf7Enable) {
            if (stGolf7CarBodyStatusInfo.iTemperatureUnit == 0) {
                string8 = "°F";
            } else if (stGolf7CarBodyStatusInfo.iTemperatureUnit == 1) {
                string8 = "°C";
            }
        } else if (stGolf7CarBodyStatusInfo.iTemperatureUnit == 0) {
            string8 = "°C";
        } else if (stGolf7CarBodyStatusInfo.iTemperatureUnit == 1) {
            string8 = "°F";
        }
        addData(R.string.lb_temperature, string8);
        if (this.bGolf7Enable) {
            if (stGolf7CarBodyStatusInfo.iVolumeUnit == 0) {
                string8 = "L";
            } else if (stGolf7CarBodyStatusInfo.iVolumeUnit == 1) {
                string8 = "gal(US)";
            } else if (stGolf7CarBodyStatusInfo.iVolumeUnit == 2) {
                string8 = "gal(UK)";
            }
        } else if (stGolf7CarBodyStatusInfo.iVolumeUnit == 0) {
            string8 = "L";
        } else if (stGolf7CarBodyStatusInfo.iVolumeUnit == 1) {
            string8 = "gal(UK)";
        } else if (stGolf7CarBodyStatusInfo.iVolumeUnit == 2) {
            string8 = "gal(US)";
        }
        addData(R.string.lb_volume, string8);
        if (this.bGolf7Enable) {
            if (stGolf7CarBodyStatusInfo.iConsumptionUnit == 0) {
                string8 = "L/100km";
            } else if (stGolf7CarBodyStatusInfo.iConsumptionUnit == 1) {
                string8 = "km/L";
            } else if (stGolf7CarBodyStatusInfo.iConsumptionUnit == 2) {
                string8 = "mpg(US)";
            } else if (stGolf7CarBodyStatusInfo.iConsumptionUnit == 3) {
                string8 = "mpg(UK)";
            }
        } else if (stGolf7CarBodyStatusInfo.iConsumptionUnit == 0) {
            string8 = "mpg(UK)";
        } else if (stGolf7CarBodyStatusInfo.iConsumptionUnit == 1) {
            string8 = "L/100km";
        } else if (stGolf7CarBodyStatusInfo.iConsumptionUnit == 2) {
            string8 = "mpg(US)";
        } else if (stGolf7CarBodyStatusInfo.iConsumptionUnit == 3) {
            string8 = "km/L";
        }
        addData(R.string.lb_fuel_consumption, string8);
        if (this.bGolf7Enable) {
            if (stGolf7CarBodyStatusInfo.iPressureUnit == 0) {
                string8 = "kPa";
            } else if (stGolf7CarBodyStatusInfo.iPressureUnit == 1) {
                string8 = "bar";
            } else if (stGolf7CarBodyStatusInfo.iPressureUnit == 2) {
                string8 = "psi";
            }
        } else if (stGolf7CarBodyStatusInfo.iPressureUnit == 0) {
            string8 = "bar";
        } else if (stGolf7CarBodyStatusInfo.iPressureUnit == 1) {
            string8 = "psi";
        } else if (stGolf7CarBodyStatusInfo.iPressureUnit == 2) {
            string8 = "kPa";
        }
        addData(R.string.lb_pressure, string8);
        addData(R.string.lb_maintenance, "title");
        addData(R.string.lb_vehicle_no, stServiceInfo.cVehicleNO, true, true);
        addData(R.string.lb_volkswagenin_spection, getCheckCarState(), true, true);
        addData(R.string.lb_oil_change_service, replaceJIYOU(), true, true);
        addData(R.string.lbl_restore_factory_settings, "title");
        addData(R.string.lb_driver_guidance_system, " ", true);
        addData(R.string.lb_factory_parking_manoeuvring, " ", true);
        addData(R.string.lb_factory_light, " ", true);
        addData(R.string.lb_factory_mirrors_wipers, " ", true);
        addData(R.string.lb_factory_opening_closing, " ", true);
        addData(R.string.lb_factory_multifunction_display, " ", true);
        addData(R.string.lb_factory_all_settings, " ", true);
        addData(R.string.lb_light_info2, "title");
        addData(R.string.lb_Dynamic_Light_Assist, stGolf7CarBodyStatusInfo.bDynamic_Light_Assist ? getString(R.string.lb_on) : getString(R.string.lb_off));
        if (stGolf7CarBodyStatusInfo.bDynamic_Bend_Light) {
            string2 = getString(R.string.lb_on);
            i = R.string.lb_off;
        } else {
            i = R.string.lb_off;
            string2 = getString(R.string.lb_off);
        }
        addData(R.string.lb_Dynamic_Bend_Light, string2);
        if (stGolf7CarBodyStatusInfo.byAmbient_lighting_color == 0) {
            string8 = getString(i);
        } else if (stGolf7CarBodyStatusInfo.byAmbient_lighting_color == 1) {
            string8 = getString(R.string.lb_white);
        } else if (stGolf7CarBodyStatusInfo.byAmbient_lighting_color == 2) {
            string8 = getString(R.string.lb_Orange);
        } else if (stGolf7CarBodyStatusInfo.byAmbient_lighting_color == 3) {
            string8 = getString(R.string.lb_blue);
        }
        addData(R.string.lb_Ambient_lighting_color, string8);
        addData(R.string.lbl_ambient_lighting, ((int) stGolf7CarBodyStatusInfo.byMood_lighting) + "%");
        addData(R.string.lb_Right_front_room_lighting_adjustment, ((int) stGolf7CarBodyStatusInfo.byRight_front_room_lighting_adjustment) + "%");
        addData(R.string.lb_rearview_mirror2, "title");
        addData(R.string.lb_Parking_inside_the_car, stGolf7CarBodyStatusInfo.bParking_inside_the_car ? getString(R.string.lb_on) : getString(R.string.lb_off));
        addData(R.string.lbl_languange_setting, stGolf7CarBodyStatusInfo.byLang == 23 ? getString(R.string.lbl_chinese) : getString(R.string.lbl_english));
    }

    private String replaceJIYOU() {
        String str;
        byte b = stServiceInfo.byOil_change_service_DaysMode;
        String str2 = "--";
        if (b == 0) {
            str = "--";
        } else if (b == 1) {
            str = stServiceInfo.iOil_change_service_Days + " Days";
        } else {
            str = b != 2 ? "" : "Over " + stServiceInfo.iOil_change_service_Days + " Days";
        }
        byte b2 = stServiceInfo.byOil_change_service_DistanceMode;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    str2 = "";
                } else if (stServiceInfo.byOil_change_service_DistanceUnit == 1) {
                    str2 = "Over " + stServiceInfo.iOil_change_service_Distance + " mi";
                } else {
                    str2 = "Over " + stServiceInfo.iOil_change_service_Distance + " km";
                }
            } else if (stServiceInfo.byOil_change_service_DistanceUnit == 1) {
                str2 = stServiceInfo.iOil_change_service_Distance + " mi";
            } else {
                str2 = stServiceInfo.iOil_change_service_Distance + " km";
            }
        }
        return getString(R.string.lb_to) + " " + str + " " + getString(R.string.lb_or) + " " + str2;
    }

    private String getCheckCarState() {
        String str;
        byte b = stServiceInfo.byVolkswageninspectionDaysMode;
        String str2 = "--";
        if (b == 0) {
            str = "--";
        } else if (b == 1) {
            str = stServiceInfo.iVolkswageninspectionDays + " Days";
        } else {
            str = b != 2 ? "" : "Over " + stServiceInfo.iVolkswageninspectionDays + " Days";
        }
        byte b2 = stServiceInfo.byVolkswageninspectionDistanceMode;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    str2 = "";
                } else if (stServiceInfo.byVolkswageninspectionDistanceUnit == 1) {
                    str2 = "Over " + stServiceInfo.iVolkswageninspectionDistance + " mi";
                } else {
                    str2 = "Over " + stServiceInfo.iVolkswageninspectionDistance + " km";
                }
            } else if (stServiceInfo.byVolkswageninspectionDistanceUnit == 1) {
                str2 = stServiceInfo.iVolkswageninspectionDistance + " mi";
            } else {
                str2 = stServiceInfo.iVolkswageninspectionDistance + " km";
            }
        }
        return getString(R.string.lb_to) + " " + str + " " + getString(R.string.lb_or) + " " + str2;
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

    public void updateData(stGolf7CarBodyStatusInfo m_stCarBodyStatusInfo2, stGolf7TimerInfo m_Golf7TimerInfo2, stServiceInfo m_stServiceInfo2) {
        m_stCarBodyStatusInfo = m_stCarBodyStatusInfo2;
        m_Golf7TimerInfo = m_Golf7TimerInfo2;
        m_stServiceInfo = m_stServiceInfo2;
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
                convertView = LayoutInflater.from(this.context).inflate(R.layout.car_set_item_layout, (ViewGroup) null);
                comViewHolder = new ComViewHolder();
                comViewHolder.f3com = (TextView) convertView.findViewById(R.id.tv_item_name);
                comViewHolder.icon = (TextView) convertView.findViewById(R.id.tv_item_content);
                comViewHolder.next = (ImageButton) convertView.findViewById(R.id.BtnNext_ZhongkongSet0);
                comViewHolder.pre = (ImageButton) convertView.findViewById(R.id.BtnPrev_ZhongkongSet0);
                convertView.setTag(comViewHolder);
            } else {
                comViewHolder = (ComViewHolder) convertView.getTag();
            }
            comViewHolder.next.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.CarSetAdapter.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CarSetAdapter.this.nextClick(position);
                }
            });
            comViewHolder.pre.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.CarSetAdapter.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CarSetAdapter.this.preClick(position);
                }
            });
            comViewHolder.f3com.setText(this.names.get(position));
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
            item2ViewHolder.key.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.CarSetAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CarSetAdapter.this.nextClick(position);
                }
            });
            item2ViewHolder.value.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.CarSetAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CarSetAdapter.this.preClick(position);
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
            item2ViewHolder2.key.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.CarSetAdapter.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CarSetAdapter.this.nextClick(position);
                }
            });
            item2ViewHolder2.value.setOnClickListener(new View.OnClickListener() { // from class: com.szchoiceway.canbus.DaZhong.CarSetAdapter.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CarSetAdapter.this.preClick(position);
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
        TextView f3com;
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
