package com.szchoiceway.canbus.RiChan;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.utils.ArrayCopyUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentXHTuleTpms extends FragmentCanBase implements View.OnClickListener {
    public static final String TAG = "FragmentXHTuleTpms";
    public static stBasicInfo m_stBasicInfo = new stBasicInfo();
    private View mView = null;
    private boolean mInitVar = false;
    private int mSystemTitleHeight = EventUtils.CARTYPE_GOLF7_HI;
    private TextView mtvLeftFrontInfor = null;
    private TextView mtvLeftRearInfor = null;
    private TextView mtvRightFrontInfor = null;
    private TextView mtvRightRearInfor = null;
    private ImageView mtvLeftFrontLowInfor = null;
    private ImageView mtvLeftRearLowInfor = null;
    private ImageView mtvRightFrontLowInfor = null;
    private ImageView mtvRightRearLowInfor = null;
    private TextView mTvLeftFrontPressure = null;
    private TextView mTvLeftRearPressure = null;
    private TextView mTvRightFrontPressure = null;
    private TextView mTvRightRearPressure = null;
    private ImageView mvwLeftFrontState = null;
    private ImageView mvwRightFrontState = null;
    private ImageView mvwLeftRearState = null;
    private ImageView mvwRightRearState = null;
    private int mWidth = 0;
    private int mHeight = 0;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.RiChan.FragmentXHTuleTpms.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentXHTuleTpms.this.GetstBasicInfo();
            FragmentXHTuleTpms.this.OnRefreshCarSetInofo();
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
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Log.i(TAG, "onCreateView");
        View viewInflate = inflater.inflate(R.layout.fragment_tule_tpms, (ViewGroup) null, false);
        this.mView = viewInflate;
        return viewInflate;
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Log.i(TAG, "onViewCreated");
        bindViewListern(view);
    }

    private void bindViewListern(View view) {
        if (view == null) {
            return;
        }
        this.mtvLeftFrontInfor = (TextView) view.findViewById(R.id.tvLeftFrontInfor);
        this.mtvLeftRearInfor = (TextView) view.findViewById(R.id.tvLeftRearInfor);
        this.mtvRightFrontInfor = (TextView) view.findViewById(R.id.tvRightFrontInfor);
        this.mtvRightRearInfor = (TextView) view.findViewById(R.id.tvRightRearInfor);
        this.mtvLeftFrontLowInfor = (ImageView) view.findViewById(R.id.tvLeftFrontLowInfor);
        this.mtvLeftRearLowInfor = (ImageView) view.findViewById(R.id.tvLeftRearLowInfor);
        this.mtvRightFrontLowInfor = (ImageView) view.findViewById(R.id.tvRightFrontLowInfor);
        this.mtvRightRearLowInfor = (ImageView) view.findViewById(R.id.tvRightRearLowInfor);
        this.mTvLeftFrontPressure = (TextView) view.findViewById(R.id.tvLeftFrontPressure);
        this.mTvLeftRearPressure = (TextView) view.findViewById(R.id.tvLeftRearPressure);
        this.mTvRightFrontPressure = (TextView) view.findViewById(R.id.tvRightFrontPressure);
        this.mTvRightRearPressure = (TextView) view.findViewById(R.id.tvRightRearPressure);
        this.mvwLeftFrontState = (ImageView) view.findViewById(R.id.vwLeftFrontState);
        this.mvwRightFrontState = (ImageView) view.findViewById(R.id.vwRightFrontState);
        this.mvwLeftRearState = (ImageView) view.findViewById(R.id.vwLeftRearState);
        this.mvwRightRearState = (ImageView) view.findViewById(R.id.vwRightRearState);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        m_stBasicInfo = RichanXHCan.GetstBasicInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0273  */
    /* JADX WARN: Code duplicated, block: B:103:0x0282  */
    /* JADX WARN: Code duplicated, block: B:105:0x0287  */
    /* JADX WARN: Code duplicated, block: B:107:0x028b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0292  */
    /* JADX WARN: Code duplicated, block: B:111:0x0299  */
    /* JADX WARN: Code duplicated, block: B:113:0x029d  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:121:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:123:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:124:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:127:0x02da  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:135:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:136:0x0309  */
    /* JADX WARN: Code duplicated, block: B:138:0x0312  */
    /* JADX WARN: Code duplicated, block: B:139:0x0339  */
    /* JADX WARN: Code duplicated, block: B:142:0x0348  */
    /* JADX WARN: Code duplicated, block: B:144:0x034d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0351  */
    /* JADX WARN: Code duplicated, block: B:149:0x0358  */
    /* JADX WARN: Code duplicated, block: B:150:0x035f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0363  */
    /* JADX WARN: Code duplicated, block: B:155:0x036a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0378  */
    /* JADX WARN: Code duplicated, block: B:160:0x0380  */
    /* JADX WARN: Code duplicated, block: B:162:0x0388  */
    /* JADX WARN: Code duplicated, block: B:163:0x038d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0395  */
    /* JADX WARN: Code duplicated, block: B:166:0x039d  */
    /* JADX WARN: Code duplicated, block: B:168:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:169:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:171:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:172:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:174:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:175:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:177:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:178:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:181:0x0405  */
    /* JADX WARN: Code duplicated, block: B:183:0x040a  */
    /* JADX WARN: Code duplicated, block: B:185:0x040e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0415  */
    /* JADX WARN: Code duplicated, block: B:189:0x041c  */
    /* JADX WARN: Code duplicated, block: B:191:0x0420  */
    /* JADX WARN: Code duplicated, block: B:194:0x0427  */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x01be  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01da  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0200  */
    /* JADX WARN: Code duplicated, block: B:85:0x0205  */
    /* JADX WARN: Code duplicated, block: B:87:0x020d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0216  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0223  */
    /* JADX WARN: Code duplicated, block: B:93:0x022b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0230  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:97:0x0244  */
    /* JADX WARN: Code duplicated, block: B:99:0x024d  */
    public void OnRefreshCarSetInofo() {
        stBasicInfo stbasicinfo;
        String str;
        String str2;
        String str3;
        String str4;
        String string;
        int i;
        boolean z;
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        String string2;
        int i2;
        boolean z2;
        TextView textView2;
        ImageView imageView3;
        ImageView imageView4;
        String string3;
        int i3;
        boolean z3;
        TextView textView3;
        ImageView imageView5;
        ImageView imageView6;
        String string4;
        int i4;
        TextView textView4;
        ImageView imageView7;
        ImageView imageView8;
        ImageView imageView9;
        ImageView imageView10;
        ImageView imageView11;
        ImageView imageView12;
        ImageView imageView13;
        ImageView imageView14;
        ImageView imageView15;
        ImageView imageView16;
        if (this.mView == null || getActivity() == null || (stbasicinfo = m_stBasicInfo) == null) {
            return;
        }
        int i5 = stbasicinfo.pressure_unit;
        boolean z4 = true;
        if (m_stBasicInfo.iTirePressure[0] == 65535) {
            str = "** KPa";
        } else {
            str = m_stBasicInfo.iTirePressure[0] + " KPa";
        }
        TextView textView5 = this.mTvLeftFrontPressure;
        if (textView5 != null) {
            textView5.setText(str);
        }
        if (m_stBasicInfo.iTirePressure[1] == 65535) {
            str2 = "** KPa";
        } else {
            str2 = m_stBasicInfo.iTirePressure[1] + " KPa";
        }
        TextView textView6 = this.mTvRightFrontPressure;
        if (textView6 != null) {
            textView6.setText(str2);
        }
        if (m_stBasicInfo.iTirePressure[2] == 65535) {
            str3 = "** KPa";
        } else {
            str3 = m_stBasicInfo.iTirePressure[2] + " KPa";
        }
        TextView textView7 = this.mTvLeftRearPressure;
        if (textView7 != null) {
            textView7.setText(str3);
        }
        if (m_stBasicInfo.iTirePressure[3] == 65535) {
            str4 = "** KPa";
        } else {
            str4 = m_stBasicInfo.iTirePressure[3] + " KPa";
        }
        TextView textView8 = this.mTvRightRearPressure;
        if (textView8 != null) {
            textView8.setText(str4);
        }
        if (m_stBasicInfo.byTireStatus[0] == 1) {
            string = getString(R.string.lbl_pressure_hi);
        } else if (m_stBasicInfo.byTireStatus[0] == 2) {
            string = getString(R.string.lbl_pressure_lo);
        } else {
            if (m_stBasicInfo.byTireStatus[0] == 3) {
                string = getString(R.string.lbl_Rapid_leak);
                z = true;
                i = R.drawable.mx6_louqi;
            } else if (m_stBasicInfo.byTireStatus[0] == 4) {
                string = getString(R.string.lbl_abnormal_signal);
            } else if (m_stBasicInfo.byTireStatus[0] == 5) {
                string = getString(R.string.lbl_Low_battery_warning);
            } else if (m_stBasicInfo.byTireStatus[0] == 6) {
                string = getString(R.string.lb_fault_warning);
            } else if (m_stBasicInfo.byTireStatus[0] == 7) {
                string = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
            } else {
                string = getString(R.string.lbl_normal);
                i = R.drawable.mx6_taiya;
                z = false;
            }
            textView = this.mtvLeftFrontInfor;
            if (textView != null) {
                textView.setText(string);
            }
            if (z) {
                imageView15 = this.mtvLeftFrontLowInfor;
                if (imageView15 != null) {
                    imageView15.setBackgroundResource(i);
                }
                imageView16 = this.mvwLeftFrontState;
                if (imageView16 != null) {
                    imageView16.setBackgroundResource(R.drawable.zuoqian_tire_d);
                }
            } else {
                imageView = this.mtvLeftFrontLowInfor;
                if (imageView != null) {
                    imageView.setBackground(null);
                }
                imageView2 = this.mvwLeftFrontState;
                if (imageView2 != null) {
                    imageView2.setBackgroundResource(R.drawable.zuoqian_tire_n);
                }
            }
            if (m_stBasicInfo.byTireStatus[1] == 1) {
                string2 = getString(R.string.lbl_pressure_hi);
            } else if (m_stBasicInfo.byTireStatus[1] == 2) {
                string2 = getString(R.string.lbl_pressure_lo);
            } else {
                if (m_stBasicInfo.byTireStatus[1] == 3) {
                    string2 = getString(R.string.lbl_Rapid_leak);
                    z2 = true;
                    i2 = R.drawable.mx6_louqi;
                } else if (m_stBasicInfo.byTireStatus[1] == 4) {
                    string2 = getString(R.string.lbl_abnormal_signal);
                } else if (m_stBasicInfo.byTireStatus[1] == 5) {
                    string2 = getString(R.string.lbl_Low_battery_warning);
                } else if (m_stBasicInfo.byTireStatus[1] == 6) {
                    string2 = getString(R.string.lb_fault_warning);
                    i2 = R.drawable.mx6_taiya;
                    z2 = true;
                } else if (m_stBasicInfo.byTireStatus[1] == 7) {
                    string2 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                } else {
                    string2 = getString(R.string.lbl_normal);
                    i2 = R.drawable.mx6_taiya;
                    z2 = false;
                }
                textView2 = this.mtvRightFrontInfor;
                if (textView2 != null) {
                    textView2.setText(string2);
                }
                if (z2) {
                    imageView13 = this.mtvRightFrontLowInfor;
                    if (imageView13 != null) {
                        imageView13.setBackgroundResource(i2);
                    }
                    imageView14 = this.mvwRightFrontState;
                    if (imageView14 != null) {
                        imageView14.setBackgroundResource(R.drawable.youqian_tire_d);
                    }
                } else {
                    imageView3 = this.mtvRightFrontLowInfor;
                    if (imageView3 != null) {
                        imageView3.setBackground(null);
                    }
                    imageView4 = this.mvwRightFrontState;
                    if (imageView4 != null) {
                        imageView4.setBackgroundResource(R.drawable.youqian_tire_n);
                    }
                }
                if (m_stBasicInfo.byTireStatus[2] == 1) {
                    string3 = getString(R.string.lbl_pressure_hi);
                } else if (m_stBasicInfo.byTireStatus[2] == 2) {
                    string3 = getString(R.string.lbl_pressure_lo);
                } else {
                    if (m_stBasicInfo.byTireStatus[2] == 3) {
                        string3 = getString(R.string.lbl_Rapid_leak);
                        z3 = true;
                        i3 = R.drawable.mx6_louqi;
                    } else if (m_stBasicInfo.byTireStatus[2] == 4) {
                        string3 = getString(R.string.lbl_abnormal_signal);
                    } else if (m_stBasicInfo.byTireStatus[2] == 5) {
                        string3 = getString(R.string.lbl_Low_battery_warning);
                    } else if (m_stBasicInfo.byTireStatus[2] == 6) {
                        string3 = getString(R.string.lb_fault_warning);
                        i3 = R.drawable.mx6_taiya;
                        z3 = true;
                    } else if (m_stBasicInfo.byTireStatus[2] == 7) {
                        string3 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                    } else {
                        string3 = getString(R.string.lbl_normal);
                        i3 = R.drawable.mx6_taiya;
                        z3 = false;
                    }
                    textView3 = this.mtvLeftRearInfor;
                    if (textView3 != null) {
                        textView3.setText(string3);
                    }
                    if (z3) {
                        imageView11 = this.mtvLeftRearLowInfor;
                        if (imageView11 != null) {
                            imageView11.setBackgroundResource(i3);
                        }
                        imageView12 = this.mvwLeftRearState;
                        if (imageView12 != null) {
                            imageView12.setBackgroundResource(R.drawable.zuohou_tire_d);
                        }
                    } else {
                        imageView5 = this.mtvLeftRearLowInfor;
                        if (imageView5 != null) {
                            imageView5.setBackground(null);
                        }
                        imageView6 = this.mvwLeftRearState;
                        if (imageView6 != null) {
                            imageView6.setBackgroundResource(R.drawable.zuohou_tire_n);
                        }
                    }
                    if (m_stBasicInfo.byTireStatus[3] == 1) {
                        string4 = getString(R.string.lbl_pressure_hi);
                    } else if (m_stBasicInfo.byTireStatus[3] == 2) {
                        string4 = getString(R.string.lbl_pressure_lo);
                    } else {
                        if (m_stBasicInfo.byTireStatus[3] == 3) {
                            string4 = getString(R.string.lbl_Rapid_leak);
                            i4 = R.drawable.mx6_louqi;
                        } else if (m_stBasicInfo.byTireStatus[3] == 4) {
                            string4 = getString(R.string.lbl_abnormal_signal);
                        } else if (m_stBasicInfo.byTireStatus[3] == 5) {
                            string4 = getString(R.string.lbl_Low_battery_warning);
                        } else if (m_stBasicInfo.byTireStatus[3] == 6) {
                            string4 = getString(R.string.lb_fault_warning);
                        } else if (m_stBasicInfo.byTireStatus[3] == 7) {
                            string4 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                        } else {
                            string4 = getString(R.string.lbl_normal);
                            i4 = R.drawable.mx6_taiya;
                            z4 = false;
                        }
                        textView4 = this.mtvRightRearInfor;
                        if (textView4 != null) {
                            textView4.setText(string4);
                        }
                        if (z4) {
                            imageView9 = this.mtvRightRearLowInfor;
                            if (imageView9 != null) {
                                imageView9.setBackgroundResource(i4);
                            }
                            imageView10 = this.mvwRightRearState;
                            if (imageView10 != null) {
                                imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                                return;
                            }
                            return;
                        }
                        imageView7 = this.mtvRightRearLowInfor;
                        if (imageView7 != null) {
                            imageView7.setBackground(null);
                        }
                        imageView8 = this.mvwRightRearState;
                        if (imageView8 != null) {
                            imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                        }
                    }
                    i4 = R.drawable.mx6_taiya;
                    textView4 = this.mtvRightRearInfor;
                    if (textView4 != null) {
                        textView4.setText(string4);
                    }
                    if (z4) {
                        imageView9 = this.mtvRightRearLowInfor;
                        if (imageView9 != null) {
                            imageView9.setBackgroundResource(i4);
                        }
                        imageView10 = this.mvwRightRearState;
                        if (imageView10 != null) {
                            imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                            return;
                        }
                        return;
                    }
                    imageView7 = this.mtvRightRearLowInfor;
                    if (imageView7 != null) {
                        imageView7.setBackground(null);
                    }
                    imageView8 = this.mvwRightRearState;
                    if (imageView8 != null) {
                        imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                    }
                }
                z3 = true;
                i3 = R.drawable.mx6_taiya;
                textView3 = this.mtvLeftRearInfor;
                if (textView3 != null) {
                    textView3.setText(string3);
                }
                if (z3) {
                    imageView11 = this.mtvLeftRearLowInfor;
                    if (imageView11 != null) {
                        imageView11.setBackgroundResource(i3);
                    }
                    imageView12 = this.mvwLeftRearState;
                    if (imageView12 != null) {
                        imageView12.setBackgroundResource(R.drawable.zuohou_tire_d);
                    }
                } else {
                    imageView5 = this.mtvLeftRearLowInfor;
                    if (imageView5 != null) {
                        imageView5.setBackground(null);
                    }
                    imageView6 = this.mvwLeftRearState;
                    if (imageView6 != null) {
                        imageView6.setBackgroundResource(R.drawable.zuohou_tire_n);
                    }
                }
                if (m_stBasicInfo.byTireStatus[3] == 1) {
                    string4 = getString(R.string.lbl_pressure_hi);
                } else if (m_stBasicInfo.byTireStatus[3] == 2) {
                    string4 = getString(R.string.lbl_pressure_lo);
                } else {
                    if (m_stBasicInfo.byTireStatus[3] == 3) {
                        string4 = getString(R.string.lbl_Rapid_leak);
                        i4 = R.drawable.mx6_louqi;
                    } else if (m_stBasicInfo.byTireStatus[3] == 4) {
                        string4 = getString(R.string.lbl_abnormal_signal);
                    } else if (m_stBasicInfo.byTireStatus[3] == 5) {
                        string4 = getString(R.string.lbl_Low_battery_warning);
                    } else if (m_stBasicInfo.byTireStatus[3] == 6) {
                        string4 = getString(R.string.lb_fault_warning);
                    } else if (m_stBasicInfo.byTireStatus[3] == 7) {
                        string4 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                    } else {
                        string4 = getString(R.string.lbl_normal);
                        i4 = R.drawable.mx6_taiya;
                        z4 = false;
                    }
                    textView4 = this.mtvRightRearInfor;
                    if (textView4 != null) {
                        textView4.setText(string4);
                    }
                    if (z4) {
                        imageView9 = this.mtvRightRearLowInfor;
                        if (imageView9 != null) {
                            imageView9.setBackgroundResource(i4);
                        }
                        imageView10 = this.mvwRightRearState;
                        if (imageView10 != null) {
                            imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                            return;
                        }
                        return;
                    }
                    imageView7 = this.mtvRightRearLowInfor;
                    if (imageView7 != null) {
                        imageView7.setBackground(null);
                    }
                    imageView8 = this.mvwRightRearState;
                    if (imageView8 != null) {
                        imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                    }
                }
                i4 = R.drawable.mx6_taiya;
                textView4 = this.mtvRightRearInfor;
                if (textView4 != null) {
                    textView4.setText(string4);
                }
                if (z4) {
                    imageView9 = this.mtvRightRearLowInfor;
                    if (imageView9 != null) {
                        imageView9.setBackgroundResource(i4);
                    }
                    imageView10 = this.mvwRightRearState;
                    if (imageView10 != null) {
                        imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                        return;
                    }
                    return;
                }
                imageView7 = this.mtvRightRearLowInfor;
                if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = this.mvwRightRearState;
                if (imageView8 != null) {
                    imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                }
            }
            z2 = true;
            i2 = R.drawable.mx6_taiya;
            textView2 = this.mtvRightFrontInfor;
            if (textView2 != null) {
                textView2.setText(string2);
            }
            if (z2) {
                imageView13 = this.mtvRightFrontLowInfor;
                if (imageView13 != null) {
                    imageView13.setBackgroundResource(i2);
                }
                imageView14 = this.mvwRightFrontState;
                if (imageView14 != null) {
                    imageView14.setBackgroundResource(R.drawable.youqian_tire_d);
                }
            } else {
                imageView3 = this.mtvRightFrontLowInfor;
                if (imageView3 != null) {
                    imageView3.setBackground(null);
                }
                imageView4 = this.mvwRightFrontState;
                if (imageView4 != null) {
                    imageView4.setBackgroundResource(R.drawable.youqian_tire_n);
                }
            }
            if (m_stBasicInfo.byTireStatus[2] == 1) {
                string3 = getString(R.string.lbl_pressure_hi);
            } else if (m_stBasicInfo.byTireStatus[2] == 2) {
                string3 = getString(R.string.lbl_pressure_lo);
            } else {
                if (m_stBasicInfo.byTireStatus[2] == 3) {
                    string3 = getString(R.string.lbl_Rapid_leak);
                    z3 = true;
                    i3 = R.drawable.mx6_louqi;
                } else if (m_stBasicInfo.byTireStatus[2] == 4) {
                    string3 = getString(R.string.lbl_abnormal_signal);
                } else if (m_stBasicInfo.byTireStatus[2] == 5) {
                    string3 = getString(R.string.lbl_Low_battery_warning);
                } else if (m_stBasicInfo.byTireStatus[2] == 6) {
                    string3 = getString(R.string.lb_fault_warning);
                    i3 = R.drawable.mx6_taiya;
                    z3 = true;
                } else if (m_stBasicInfo.byTireStatus[2] == 7) {
                    string3 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                } else {
                    string3 = getString(R.string.lbl_normal);
                    i3 = R.drawable.mx6_taiya;
                    z3 = false;
                }
                textView3 = this.mtvLeftRearInfor;
                if (textView3 != null) {
                    textView3.setText(string3);
                }
                if (z3) {
                    imageView11 = this.mtvLeftRearLowInfor;
                    if (imageView11 != null) {
                        imageView11.setBackgroundResource(i3);
                    }
                    imageView12 = this.mvwLeftRearState;
                    if (imageView12 != null) {
                        imageView12.setBackgroundResource(R.drawable.zuohou_tire_d);
                    }
                } else {
                    imageView5 = this.mtvLeftRearLowInfor;
                    if (imageView5 != null) {
                        imageView5.setBackground(null);
                    }
                    imageView6 = this.mvwLeftRearState;
                    if (imageView6 != null) {
                        imageView6.setBackgroundResource(R.drawable.zuohou_tire_n);
                    }
                }
                if (m_stBasicInfo.byTireStatus[3] == 1) {
                    string4 = getString(R.string.lbl_pressure_hi);
                } else if (m_stBasicInfo.byTireStatus[3] == 2) {
                    string4 = getString(R.string.lbl_pressure_lo);
                } else {
                    if (m_stBasicInfo.byTireStatus[3] == 3) {
                        string4 = getString(R.string.lbl_Rapid_leak);
                        i4 = R.drawable.mx6_louqi;
                    } else if (m_stBasicInfo.byTireStatus[3] == 4) {
                        string4 = getString(R.string.lbl_abnormal_signal);
                    } else if (m_stBasicInfo.byTireStatus[3] == 5) {
                        string4 = getString(R.string.lbl_Low_battery_warning);
                    } else if (m_stBasicInfo.byTireStatus[3] == 6) {
                        string4 = getString(R.string.lb_fault_warning);
                    } else if (m_stBasicInfo.byTireStatus[3] == 7) {
                        string4 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                    } else {
                        string4 = getString(R.string.lbl_normal);
                        i4 = R.drawable.mx6_taiya;
                        z4 = false;
                    }
                    textView4 = this.mtvRightRearInfor;
                    if (textView4 != null) {
                        textView4.setText(string4);
                    }
                    if (z4) {
                        imageView9 = this.mtvRightRearLowInfor;
                        if (imageView9 != null) {
                            imageView9.setBackgroundResource(i4);
                        }
                        imageView10 = this.mvwRightRearState;
                        if (imageView10 != null) {
                            imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                            return;
                        }
                        return;
                    }
                    imageView7 = this.mtvRightRearLowInfor;
                    if (imageView7 != null) {
                        imageView7.setBackground(null);
                    }
                    imageView8 = this.mvwRightRearState;
                    if (imageView8 != null) {
                        imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                    }
                }
                i4 = R.drawable.mx6_taiya;
                textView4 = this.mtvRightRearInfor;
                if (textView4 != null) {
                    textView4.setText(string4);
                }
                if (z4) {
                    imageView9 = this.mtvRightRearLowInfor;
                    if (imageView9 != null) {
                        imageView9.setBackgroundResource(i4);
                    }
                    imageView10 = this.mvwRightRearState;
                    if (imageView10 != null) {
                        imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                        return;
                    }
                    return;
                }
                imageView7 = this.mtvRightRearLowInfor;
                if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = this.mvwRightRearState;
                if (imageView8 != null) {
                    imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                }
            }
            z3 = true;
            i3 = R.drawable.mx6_taiya;
            textView3 = this.mtvLeftRearInfor;
            if (textView3 != null) {
                textView3.setText(string3);
            }
            if (z3) {
                imageView11 = this.mtvLeftRearLowInfor;
                if (imageView11 != null) {
                    imageView11.setBackgroundResource(i3);
                }
                imageView12 = this.mvwLeftRearState;
                if (imageView12 != null) {
                    imageView12.setBackgroundResource(R.drawable.zuohou_tire_d);
                }
            } else {
                imageView5 = this.mtvLeftRearLowInfor;
                if (imageView5 != null) {
                    imageView5.setBackground(null);
                }
                imageView6 = this.mvwLeftRearState;
                if (imageView6 != null) {
                    imageView6.setBackgroundResource(R.drawable.zuohou_tire_n);
                }
            }
            if (m_stBasicInfo.byTireStatus[3] == 1) {
                string4 = getString(R.string.lbl_pressure_hi);
            } else if (m_stBasicInfo.byTireStatus[3] == 2) {
                string4 = getString(R.string.lbl_pressure_lo);
            } else {
                if (m_stBasicInfo.byTireStatus[3] == 3) {
                    string4 = getString(R.string.lbl_Rapid_leak);
                    i4 = R.drawable.mx6_louqi;
                } else if (m_stBasicInfo.byTireStatus[3] == 4) {
                    string4 = getString(R.string.lbl_abnormal_signal);
                } else if (m_stBasicInfo.byTireStatus[3] == 5) {
                    string4 = getString(R.string.lbl_Low_battery_warning);
                } else if (m_stBasicInfo.byTireStatus[3] == 6) {
                    string4 = getString(R.string.lb_fault_warning);
                } else if (m_stBasicInfo.byTireStatus[3] == 7) {
                    string4 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                } else {
                    string4 = getString(R.string.lbl_normal);
                    i4 = R.drawable.mx6_taiya;
                    z4 = false;
                }
                textView4 = this.mtvRightRearInfor;
                if (textView4 != null) {
                    textView4.setText(string4);
                }
                if (z4) {
                    imageView9 = this.mtvRightRearLowInfor;
                    if (imageView9 != null) {
                        imageView9.setBackgroundResource(i4);
                    }
                    imageView10 = this.mvwRightRearState;
                    if (imageView10 != null) {
                        imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                        return;
                    }
                    return;
                }
                imageView7 = this.mtvRightRearLowInfor;
                if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = this.mvwRightRearState;
                if (imageView8 != null) {
                    imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                }
            }
            i4 = R.drawable.mx6_taiya;
            textView4 = this.mtvRightRearInfor;
            if (textView4 != null) {
                textView4.setText(string4);
            }
            if (z4) {
                imageView9 = this.mtvRightRearLowInfor;
                if (imageView9 != null) {
                    imageView9.setBackgroundResource(i4);
                }
                imageView10 = this.mvwRightRearState;
                if (imageView10 != null) {
                    imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                    return;
                }
                return;
            }
            imageView7 = this.mtvRightRearLowInfor;
            if (imageView7 != null) {
                imageView7.setBackground(null);
            }
            imageView8 = this.mvwRightRearState;
            if (imageView8 != null) {
                imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
            }
        }
        z = true;
        i = R.drawable.mx6_taiya;
        textView = this.mtvLeftFrontInfor;
        if (textView != null) {
            textView.setText(string);
        }
        if (z) {
            imageView15 = this.mtvLeftFrontLowInfor;
            if (imageView15 != null) {
                imageView15.setBackgroundResource(i);
            }
            imageView16 = this.mvwLeftFrontState;
            if (imageView16 != null) {
                imageView16.setBackgroundResource(R.drawable.zuoqian_tire_d);
            }
        } else {
            imageView = this.mtvLeftFrontLowInfor;
            if (imageView != null) {
                imageView.setBackground(null);
            }
            imageView2 = this.mvwLeftFrontState;
            if (imageView2 != null) {
                imageView2.setBackgroundResource(R.drawable.zuoqian_tire_n);
            }
        }
        if (m_stBasicInfo.byTireStatus[1] == 1) {
            string2 = getString(R.string.lbl_pressure_hi);
        } else if (m_stBasicInfo.byTireStatus[1] == 2) {
            string2 = getString(R.string.lbl_pressure_lo);
        } else {
            if (m_stBasicInfo.byTireStatus[1] == 3) {
                string2 = getString(R.string.lbl_Rapid_leak);
                z2 = true;
                i2 = R.drawable.mx6_louqi;
            } else if (m_stBasicInfo.byTireStatus[1] == 4) {
                string2 = getString(R.string.lbl_abnormal_signal);
            } else if (m_stBasicInfo.byTireStatus[1] == 5) {
                string2 = getString(R.string.lbl_Low_battery_warning);
            } else if (m_stBasicInfo.byTireStatus[1] == 6) {
                string2 = getString(R.string.lb_fault_warning);
                i2 = R.drawable.mx6_taiya;
                z2 = true;
            } else if (m_stBasicInfo.byTireStatus[1] == 7) {
                string2 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
            } else {
                string2 = getString(R.string.lbl_normal);
                i2 = R.drawable.mx6_taiya;
                z2 = false;
            }
            textView2 = this.mtvRightFrontInfor;
            if (textView2 != null) {
                textView2.setText(string2);
            }
            if (z2) {
                imageView13 = this.mtvRightFrontLowInfor;
                if (imageView13 != null) {
                    imageView13.setBackgroundResource(i2);
                }
                imageView14 = this.mvwRightFrontState;
                if (imageView14 != null) {
                    imageView14.setBackgroundResource(R.drawable.youqian_tire_d);
                }
            } else {
                imageView3 = this.mtvRightFrontLowInfor;
                if (imageView3 != null) {
                    imageView3.setBackground(null);
                }
                imageView4 = this.mvwRightFrontState;
                if (imageView4 != null) {
                    imageView4.setBackgroundResource(R.drawable.youqian_tire_n);
                }
            }
            if (m_stBasicInfo.byTireStatus[2] == 1) {
                string3 = getString(R.string.lbl_pressure_hi);
            } else if (m_stBasicInfo.byTireStatus[2] == 2) {
                string3 = getString(R.string.lbl_pressure_lo);
            } else {
                if (m_stBasicInfo.byTireStatus[2] == 3) {
                    string3 = getString(R.string.lbl_Rapid_leak);
                    z3 = true;
                    i3 = R.drawable.mx6_louqi;
                } else if (m_stBasicInfo.byTireStatus[2] == 4) {
                    string3 = getString(R.string.lbl_abnormal_signal);
                } else if (m_stBasicInfo.byTireStatus[2] == 5) {
                    string3 = getString(R.string.lbl_Low_battery_warning);
                } else if (m_stBasicInfo.byTireStatus[2] == 6) {
                    string3 = getString(R.string.lb_fault_warning);
                    i3 = R.drawable.mx6_taiya;
                    z3 = true;
                } else if (m_stBasicInfo.byTireStatus[2] == 7) {
                    string3 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                } else {
                    string3 = getString(R.string.lbl_normal);
                    i3 = R.drawable.mx6_taiya;
                    z3 = false;
                }
                textView3 = this.mtvLeftRearInfor;
                if (textView3 != null) {
                    textView3.setText(string3);
                }
                if (z3) {
                    imageView11 = this.mtvLeftRearLowInfor;
                    if (imageView11 != null) {
                        imageView11.setBackgroundResource(i3);
                    }
                    imageView12 = this.mvwLeftRearState;
                    if (imageView12 != null) {
                        imageView12.setBackgroundResource(R.drawable.zuohou_tire_d);
                    }
                } else {
                    imageView5 = this.mtvLeftRearLowInfor;
                    if (imageView5 != null) {
                        imageView5.setBackground(null);
                    }
                    imageView6 = this.mvwLeftRearState;
                    if (imageView6 != null) {
                        imageView6.setBackgroundResource(R.drawable.zuohou_tire_n);
                    }
                }
                if (m_stBasicInfo.byTireStatus[3] == 1) {
                    string4 = getString(R.string.lbl_pressure_hi);
                } else if (m_stBasicInfo.byTireStatus[3] == 2) {
                    string4 = getString(R.string.lbl_pressure_lo);
                } else {
                    if (m_stBasicInfo.byTireStatus[3] == 3) {
                        string4 = getString(R.string.lbl_Rapid_leak);
                        i4 = R.drawable.mx6_louqi;
                    } else if (m_stBasicInfo.byTireStatus[3] == 4) {
                        string4 = getString(R.string.lbl_abnormal_signal);
                    } else if (m_stBasicInfo.byTireStatus[3] == 5) {
                        string4 = getString(R.string.lbl_Low_battery_warning);
                    } else if (m_stBasicInfo.byTireStatus[3] == 6) {
                        string4 = getString(R.string.lb_fault_warning);
                    } else if (m_stBasicInfo.byTireStatus[3] == 7) {
                        string4 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                    } else {
                        string4 = getString(R.string.lbl_normal);
                        i4 = R.drawable.mx6_taiya;
                        z4 = false;
                    }
                    textView4 = this.mtvRightRearInfor;
                    if (textView4 != null) {
                        textView4.setText(string4);
                    }
                    if (z4) {
                        imageView9 = this.mtvRightRearLowInfor;
                        if (imageView9 != null) {
                            imageView9.setBackgroundResource(i4);
                        }
                        imageView10 = this.mvwRightRearState;
                        if (imageView10 != null) {
                            imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                            return;
                        }
                        return;
                    }
                    imageView7 = this.mtvRightRearLowInfor;
                    if (imageView7 != null) {
                        imageView7.setBackground(null);
                    }
                    imageView8 = this.mvwRightRearState;
                    if (imageView8 != null) {
                        imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                    }
                }
                i4 = R.drawable.mx6_taiya;
                textView4 = this.mtvRightRearInfor;
                if (textView4 != null) {
                    textView4.setText(string4);
                }
                if (z4) {
                    imageView9 = this.mtvRightRearLowInfor;
                    if (imageView9 != null) {
                        imageView9.setBackgroundResource(i4);
                    }
                    imageView10 = this.mvwRightRearState;
                    if (imageView10 != null) {
                        imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                        return;
                    }
                    return;
                }
                imageView7 = this.mtvRightRearLowInfor;
                if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = this.mvwRightRearState;
                if (imageView8 != null) {
                    imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                }
            }
            z3 = true;
            i3 = R.drawable.mx6_taiya;
            textView3 = this.mtvLeftRearInfor;
            if (textView3 != null) {
                textView3.setText(string3);
            }
            if (z3) {
                imageView11 = this.mtvLeftRearLowInfor;
                if (imageView11 != null) {
                    imageView11.setBackgroundResource(i3);
                }
                imageView12 = this.mvwLeftRearState;
                if (imageView12 != null) {
                    imageView12.setBackgroundResource(R.drawable.zuohou_tire_d);
                }
            } else {
                imageView5 = this.mtvLeftRearLowInfor;
                if (imageView5 != null) {
                    imageView5.setBackground(null);
                }
                imageView6 = this.mvwLeftRearState;
                if (imageView6 != null) {
                    imageView6.setBackgroundResource(R.drawable.zuohou_tire_n);
                }
            }
            if (m_stBasicInfo.byTireStatus[3] == 1) {
                string4 = getString(R.string.lbl_pressure_hi);
            } else if (m_stBasicInfo.byTireStatus[3] == 2) {
                string4 = getString(R.string.lbl_pressure_lo);
            } else {
                if (m_stBasicInfo.byTireStatus[3] == 3) {
                    string4 = getString(R.string.lbl_Rapid_leak);
                    i4 = R.drawable.mx6_louqi;
                } else if (m_stBasicInfo.byTireStatus[3] == 4) {
                    string4 = getString(R.string.lbl_abnormal_signal);
                } else if (m_stBasicInfo.byTireStatus[3] == 5) {
                    string4 = getString(R.string.lbl_Low_battery_warning);
                } else if (m_stBasicInfo.byTireStatus[3] == 6) {
                    string4 = getString(R.string.lb_fault_warning);
                } else if (m_stBasicInfo.byTireStatus[3] == 7) {
                    string4 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                } else {
                    string4 = getString(R.string.lbl_normal);
                    i4 = R.drawable.mx6_taiya;
                    z4 = false;
                }
                textView4 = this.mtvRightRearInfor;
                if (textView4 != null) {
                    textView4.setText(string4);
                }
                if (z4) {
                    imageView9 = this.mtvRightRearLowInfor;
                    if (imageView9 != null) {
                        imageView9.setBackgroundResource(i4);
                    }
                    imageView10 = this.mvwRightRearState;
                    if (imageView10 != null) {
                        imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                        return;
                    }
                    return;
                }
                imageView7 = this.mtvRightRearLowInfor;
                if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = this.mvwRightRearState;
                if (imageView8 != null) {
                    imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                }
            }
            i4 = R.drawable.mx6_taiya;
            textView4 = this.mtvRightRearInfor;
            if (textView4 != null) {
                textView4.setText(string4);
            }
            if (z4) {
                imageView9 = this.mtvRightRearLowInfor;
                if (imageView9 != null) {
                    imageView9.setBackgroundResource(i4);
                }
                imageView10 = this.mvwRightRearState;
                if (imageView10 != null) {
                    imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                    return;
                }
                return;
            }
            imageView7 = this.mtvRightRearLowInfor;
            if (imageView7 != null) {
                imageView7.setBackground(null);
            }
            imageView8 = this.mvwRightRearState;
            if (imageView8 != null) {
                imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
            }
        }
        z2 = true;
        i2 = R.drawable.mx6_taiya;
        textView2 = this.mtvRightFrontInfor;
        if (textView2 != null) {
            textView2.setText(string2);
        }
        if (z2) {
            imageView13 = this.mtvRightFrontLowInfor;
            if (imageView13 != null) {
                imageView13.setBackgroundResource(i2);
            }
            imageView14 = this.mvwRightFrontState;
            if (imageView14 != null) {
                imageView14.setBackgroundResource(R.drawable.youqian_tire_d);
            }
        } else {
            imageView3 = this.mtvRightFrontLowInfor;
            if (imageView3 != null) {
                imageView3.setBackground(null);
            }
            imageView4 = this.mvwRightFrontState;
            if (imageView4 != null) {
                imageView4.setBackgroundResource(R.drawable.youqian_tire_n);
            }
        }
        if (m_stBasicInfo.byTireStatus[2] == 1) {
            string3 = getString(R.string.lbl_pressure_hi);
        } else if (m_stBasicInfo.byTireStatus[2] == 2) {
            string3 = getString(R.string.lbl_pressure_lo);
        } else {
            if (m_stBasicInfo.byTireStatus[2] == 3) {
                string3 = getString(R.string.lbl_Rapid_leak);
                z3 = true;
                i3 = R.drawable.mx6_louqi;
            } else if (m_stBasicInfo.byTireStatus[2] == 4) {
                string3 = getString(R.string.lbl_abnormal_signal);
            } else if (m_stBasicInfo.byTireStatus[2] == 5) {
                string3 = getString(R.string.lbl_Low_battery_warning);
            } else if (m_stBasicInfo.byTireStatus[2] == 6) {
                string3 = getString(R.string.lb_fault_warning);
                i3 = R.drawable.mx6_taiya;
                z3 = true;
            } else if (m_stBasicInfo.byTireStatus[2] == 7) {
                string3 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
            } else {
                string3 = getString(R.string.lbl_normal);
                i3 = R.drawable.mx6_taiya;
                z3 = false;
            }
            textView3 = this.mtvLeftRearInfor;
            if (textView3 != null) {
                textView3.setText(string3);
            }
            if (z3) {
                imageView11 = this.mtvLeftRearLowInfor;
                if (imageView11 != null) {
                    imageView11.setBackgroundResource(i3);
                }
                imageView12 = this.mvwLeftRearState;
                if (imageView12 != null) {
                    imageView12.setBackgroundResource(R.drawable.zuohou_tire_d);
                }
            } else {
                imageView5 = this.mtvLeftRearLowInfor;
                if (imageView5 != null) {
                    imageView5.setBackground(null);
                }
                imageView6 = this.mvwLeftRearState;
                if (imageView6 != null) {
                    imageView6.setBackgroundResource(R.drawable.zuohou_tire_n);
                }
            }
            if (m_stBasicInfo.byTireStatus[3] == 1) {
                string4 = getString(R.string.lbl_pressure_hi);
            } else if (m_stBasicInfo.byTireStatus[3] == 2) {
                string4 = getString(R.string.lbl_pressure_lo);
            } else {
                if (m_stBasicInfo.byTireStatus[3] == 3) {
                    string4 = getString(R.string.lbl_Rapid_leak);
                    i4 = R.drawable.mx6_louqi;
                } else if (m_stBasicInfo.byTireStatus[3] == 4) {
                    string4 = getString(R.string.lbl_abnormal_signal);
                } else if (m_stBasicInfo.byTireStatus[3] == 5) {
                    string4 = getString(R.string.lbl_Low_battery_warning);
                } else if (m_stBasicInfo.byTireStatus[3] == 6) {
                    string4 = getString(R.string.lb_fault_warning);
                } else if (m_stBasicInfo.byTireStatus[3] == 7) {
                    string4 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
                } else {
                    string4 = getString(R.string.lbl_normal);
                    i4 = R.drawable.mx6_taiya;
                    z4 = false;
                }
                textView4 = this.mtvRightRearInfor;
                if (textView4 != null) {
                    textView4.setText(string4);
                }
                if (z4) {
                    imageView9 = this.mtvRightRearLowInfor;
                    if (imageView9 != null) {
                        imageView9.setBackgroundResource(i4);
                    }
                    imageView10 = this.mvwRightRearState;
                    if (imageView10 != null) {
                        imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                        return;
                    }
                    return;
                }
                imageView7 = this.mtvRightRearLowInfor;
                if (imageView7 != null) {
                    imageView7.setBackground(null);
                }
                imageView8 = this.mvwRightRearState;
                if (imageView8 != null) {
                    imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
                }
            }
            i4 = R.drawable.mx6_taiya;
            textView4 = this.mtvRightRearInfor;
            if (textView4 != null) {
                textView4.setText(string4);
            }
            if (z4) {
                imageView9 = this.mtvRightRearLowInfor;
                if (imageView9 != null) {
                    imageView9.setBackgroundResource(i4);
                }
                imageView10 = this.mvwRightRearState;
                if (imageView10 != null) {
                    imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                    return;
                }
                return;
            }
            imageView7 = this.mtvRightRearLowInfor;
            if (imageView7 != null) {
                imageView7.setBackground(null);
            }
            imageView8 = this.mvwRightRearState;
            if (imageView8 != null) {
                imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
            }
        }
        z3 = true;
        i3 = R.drawable.mx6_taiya;
        textView3 = this.mtvLeftRearInfor;
        if (textView3 != null) {
            textView3.setText(string3);
        }
        if (z3) {
            imageView11 = this.mtvLeftRearLowInfor;
            if (imageView11 != null) {
                imageView11.setBackgroundResource(i3);
            }
            imageView12 = this.mvwLeftRearState;
            if (imageView12 != null) {
                imageView12.setBackgroundResource(R.drawable.zuohou_tire_d);
            }
        } else {
            imageView5 = this.mtvLeftRearLowInfor;
            if (imageView5 != null) {
                imageView5.setBackground(null);
            }
            imageView6 = this.mvwLeftRearState;
            if (imageView6 != null) {
                imageView6.setBackgroundResource(R.drawable.zuohou_tire_n);
            }
        }
        if (m_stBasicInfo.byTireStatus[3] == 1) {
            string4 = getString(R.string.lbl_pressure_hi);
        } else if (m_stBasicInfo.byTireStatus[3] == 2) {
            string4 = getString(R.string.lbl_pressure_lo);
        } else {
            if (m_stBasicInfo.byTireStatus[3] == 3) {
                string4 = getString(R.string.lbl_Rapid_leak);
                i4 = R.drawable.mx6_louqi;
            } else if (m_stBasicInfo.byTireStatus[3] == 4) {
                string4 = getString(R.string.lbl_abnormal_signal);
            } else if (m_stBasicInfo.byTireStatus[3] == 5) {
                string4 = getString(R.string.lbl_Low_battery_warning);
            } else if (m_stBasicInfo.byTireStatus[3] == 6) {
                string4 = getString(R.string.lb_fault_warning);
            } else if (m_stBasicInfo.byTireStatus[3] == 7) {
                string4 = getString(R.string.lbl_undervoltage) + " & " + getString(R.string.lbl_gas_leak);
            } else {
                string4 = getString(R.string.lbl_normal);
                i4 = R.drawable.mx6_taiya;
                z4 = false;
            }
            textView4 = this.mtvRightRearInfor;
            if (textView4 != null) {
                textView4.setText(string4);
            }
            if (z4) {
                imageView9 = this.mtvRightRearLowInfor;
                if (imageView9 != null) {
                    imageView9.setBackgroundResource(i4);
                }
                imageView10 = this.mvwRightRearState;
                if (imageView10 != null) {
                    imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                    return;
                }
                return;
            }
            imageView7 = this.mtvRightRearLowInfor;
            if (imageView7 != null) {
                imageView7.setBackground(null);
            }
            imageView8 = this.mvwRightRearState;
            if (imageView8 != null) {
                imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
            }
        }
        i4 = R.drawable.mx6_taiya;
        textView4 = this.mtvRightRearInfor;
        if (textView4 != null) {
            textView4.setText(string4);
        }
        if (z4) {
            imageView9 = this.mtvRightRearLowInfor;
            if (imageView9 != null) {
                imageView9.setBackgroundResource(i4);
            }
            imageView10 = this.mvwRightRearState;
            if (imageView10 != null) {
                imageView10.setBackgroundResource(R.drawable.youhou_tire_d);
                return;
            }
            return;
        }
        imageView7 = this.mtvRightRearLowInfor;
        if (imageView7 != null) {
            imageView7.setBackground(null);
        }
        imageView8 = this.mvwRightRearState;
        if (imageView8 != null) {
            imageView8.setBackgroundResource(R.drawable.youhou_tire_n);
        }
    }

    public void WgtSetText(int iResID, String TextStr) {
        TextView textView;
        View view = this.mView;
        if (view == null || (textView = (TextView) view.findViewById(iResID)) == null) {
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
}
