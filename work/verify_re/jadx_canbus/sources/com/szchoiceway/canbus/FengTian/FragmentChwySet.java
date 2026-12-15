package com.szchoiceway.canbus.FengTian;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.szchoiceway.canbus.FragmentCanBase;
import com.szchoiceway.canbus.R;
import com.szchoiceway.event.MessageWrap;
import com.szchoiceway.eventcenter.EventUtils;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes.dex */
public class FragmentChwySet extends FragmentCanBase implements View.OnClickListener {
    private View mView;
    private Handler mhandler = new Handler() { // from class: com.szchoiceway.canbus.FengTian.FragmentChwySet.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what != 4096) {
                return;
            }
            FragmentChwySet.this.GetstBasicInfo();
            FragmentChwySet.this.OnRefreshCarSetInofo();
        }
    };

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mUINumber == 127) {
            return inflater.inflate(R.layout.fragment_chwy_set_1600x720, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_chwy_set, (ViewGroup) null, false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(MessageWrap event) {
        Log.e(TAG, "onEventMainThread event.message = " + event.message);
        this.mhandler.sendEmptyMessageDelayed(4096, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void OnRefreshCarSetInofo() {
        String string;
        String string2;
        String string3;
        if (this.mView == null || getActivity() == null) {
            return;
        }
        CheckBox checkBox = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet0);
        CheckBox checkBox2 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet1);
        CheckBox checkBox3 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet2);
        CheckBox checkBox4 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet3);
        CheckBox checkBox5 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet4);
        CheckBox checkBox6 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet5);
        CheckBox checkBox7 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet9);
        CheckBox checkBox8 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet10);
        CheckBox checkBox9 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet11);
        CheckBox checkBox10 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet12);
        CheckBox checkBox11 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet13);
        CheckBox checkBox12 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet14);
        CheckBox checkBox13 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet15);
        CheckBox checkBox14 = (CheckBox) this.mView.findViewById(R.id.BtnPrev_ZhongkongSet18);
        TextView textView = (TextView) this.mView.findViewById(R.id.ZhongkongSet6);
        TextView textView2 = (TextView) this.mView.findViewById(R.id.ZhongkongSet7);
        TextView textView3 = (TextView) this.mView.findViewById(R.id.ZhongkongSet8);
        TextView textView4 = (TextView) this.mView.findViewById(R.id.ZhongkongSet16);
        TextView textView5 = (TextView) this.mView.findViewById(R.id.ZhongkongSet17);
        TextView textView6 = (TextView) this.mView.findViewById(R.id.ibpdVal);
        TextView textView7 = (TextView) this.mView.findViewById(R.id.ibpvVal);
        if (checkBox != null) {
            checkBox.setChecked(m_stBasicInfo.bAutoLockbySpeed == 1);
        }
        if (checkBox2 != null) {
            checkBox2.setChecked(m_stBasicInfo.bAutoLockbyshiftFromP == 1);
        }
        if (checkBox3 != null) {
            checkBox3.setChecked(m_stBasicInfo.bAutoLockbyshiftToP == 1);
        }
        if (checkBox4 != null) {
            checkBox4.setChecked(m_stBasicInfo.bRemotepressUnlock == 1);
        }
        if (checkBox5 != null) {
            checkBox5.setChecked(m_stBasicInfo.bDatimeRunninglights == 1);
        }
        if (checkBox6 != null) {
            checkBox6.setChecked(m_stBasicInfo.bBtnHybrid == 1);
        }
        if (checkBox7 != null) {
            checkBox7.setChecked(m_stBasicInfo.bZhiNengLockOnKeyRun == 1);
        }
        if (checkBox8 != null) {
            checkBox8.setChecked(m_stBasicInfo.bZhiNengDoorLock == 1);
        }
        if (checkBox9 != null) {
            checkBox9.setChecked(m_stBasicInfo.bDriverDoorUnLock == 1);
        }
        if (checkBox10 != null) {
            checkBox10.setChecked(m_stBasicInfo.bKeyPressUnlock == 1);
        }
        if (checkBox11 != null) {
            checkBox11.setChecked(m_stBasicInfo.bLockUnlockFeekBackByLights == 1);
        }
        if (checkBox12 != null) {
            checkBox12.setChecked(m_stBasicInfo.bAcAutoShift == 1);
        }
        if (checkBox13 != null) {
            checkBox13.setChecked(m_stBasicInfo.bIntOutAUTOshift == 1);
        }
        if (checkBox14 != null) {
            checkBox14.setChecked(m_stBasicInfo.bRadarShowOn == 1);
        }
        if (textView != null) {
            textView.setText(m_stBasicInfo.byLockUnlockFeekBackTone + "");
        }
        if (textView2 != null) {
            textView2.setText(m_stBasicInfo.byHeadLampsOnSensitivity + "");
        }
        if (textView3 != null) {
            int i = m_stBasicInfo.byHeadlampsAutotimer;
            if (i == 0) {
                string3 = getString(R.string.lb_off);
            } else if (i == 1) {
                string3 = getString(R.string.lb_30s);
            } else if (i == 2) {
                string3 = getString(R.string.lb_60s);
            } else if (i == 3) {
                string3 = getString(R.string.lb_90s);
            } else {
                string3 = getString(R.string.lb_off);
            }
            textView3.setText(string3);
        }
        if (textView4 != null) {
            int i2 = m_stBasicInfo.bySetCarlightofftime;
            if (i2 == 0) {
                string2 = getString(R.string.lb_off);
            } else if (i2 == 1) {
                string2 = getString(R.string.lb_7_5s);
            } else if (i2 == 2) {
                string2 = getString(R.string.lb_15s);
            } else if (i2 == 3) {
                string2 = getString(R.string.lb_30s);
            } else {
                string2 = getString(R.string.lb_off);
            }
            textView4.setText(string2);
        }
        if (textView5 != null) {
            String string4 = null;
            int i3 = m_stBasicInfo.byAutoRelockTimer;
            if (i3 == 0) {
                string4 = getString(R.string.lb_off);
            } else if (i3 == 1) {
                string4 = getString(R.string.lb_30s);
            } else if (i3 == 2) {
                string4 = getString(R.string.lb_60s);
            } else if (i3 == 3) {
                string4 = getString(R.string.lb_120s);
            }
            textView5.setText(string4);
        }
        if (textView6 != null) {
            if (m_stBasicInfo.bRadarDistanceFar == 1) {
                string = getString(R.string.lb_far);
            } else {
                string = getString(R.string.lb_near);
            }
            textView6.setText(string);
        }
        if (textView7 != null) {
            textView7.setText(m_stBasicInfo.byRadarVolVal + "");
        }
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase
    public void GetstBasicInfo() {
        if (this.mAirSupplierID == 12) {
            if (this.mLogoType == 136 || this.mLogoType == 137 || this.mLogoType == 138 || this.mLogoType == 182 || this.mLogoType == 183) {
                m_stBasicInfo = CamryCan.GetstBasicInfo();
                return;
            }
            return;
        }
        m_stBasicInfo = CamryCan.GetstBasicInfo();
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.mView = view;
        EventBus.getDefault().register(this);
        int[] iArr = {R.id.BtnPrev_ZhongkongSet0, R.id.BtnPrev_ZhongkongSet1, R.id.BtnPrev_ZhongkongSet2, R.id.BtnPrev_ZhongkongSet3, R.id.BtnPrev_ZhongkongSet4, R.id.BtnPrev_ZhongkongSet5, R.id.BtnPrev_ZhongkongSet6, R.id.BtnNext_ZhongkongSet6, R.id.BtnPrev_ZhongkongSet7, R.id.BtnNext_ZhongkongSet7, R.id.BtnPrev_ZhongkongSet8, R.id.BtnNext_ZhongkongSet8, R.id.BtnPrev_ZhongkongSet9, R.id.BtnPrev_ZhongkongSet10, R.id.BtnPrev_ZhongkongSet11, R.id.BtnPrev_ZhongkongSet12, R.id.BtnPrev_ZhongkongSet13, R.id.BtnPrev_ZhongkongSet14, R.id.BtnPrev_ZhongkongSet15, R.id.BtnPrev_ZhongkongSet16, R.id.BtnNext_ZhongkongSet16, R.id.BtnPrev_ZhongkongSet17, R.id.BtnNext_ZhongkongSet17, R.id.BtnPrev_ZhongkongSet18, R.id.btnDaySub, R.id.btnDayAdd, R.id.ibpvSub, R.id.ibpvAdd, R.id.btnSave};
        for (int i = 0; i < 29; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBus.getDefault().unregister(this);
    }

    /* JADX WARN: Code duplicated, block: B:147:0x02d8  */
    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        CheckBox checkBox = v instanceof CheckBox ? (CheckBox) v : null;
        int i = 7;
        switch (v.getId()) {
            case R.id.BtnNext_ZhongkongSet16 /* -1609956923 */:
                int i2 = m_stBasicInfo.bySetCarlightofftime + 1;
                if (i2 > 3) {
                    i2 = 3;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 12, (byte) i2});
                return;
            case R.id.BtnNext_ZhongkongSet17 /* -1609956922 */:
                int i3 = m_stBasicInfo.byAutoRelockTimer + 1;
                if (i3 > 3) {
                    i3 = 3;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 20, (byte) i3});
                return;
            case R.id.BtnNext_ZhongkongSet6 /* -1609956872 */:
                int i4 = m_stBasicInfo.byLockUnlockFeekBackTone + 1;
                if (this.mAirSupplierID == 25 && (this.mLogoType == 136 || this.mLogoType == 138 || this.mLogoType == 137)) {
                    if (i4 <= 7) {
                        i = i4;
                    }
                } else if (i4 > 6) {
                    i = 6;
                } else {
                    i = i4;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 5, (byte) i});
                return;
            case R.id.BtnNext_ZhongkongSet7 /* -1609956861 */:
                break;
            case R.id.BtnNext_ZhongkongSet8 /* -1609956851 */:
                int i5 = m_stBasicInfo.byHeadlampsAutotimer + 1;
                if (i5 > 3) {
                    i5 = 3;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 7, (byte) i5});
                return;
            case R.id.BtnPrev_ZhongkongSet0 /* -1609956467 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 0, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet1 /* -1609956465 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 1, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet10 /* -1609956464 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 15, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet11 /* -1609956463 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 14, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet12 /* -1609956462 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 13, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet13 /* -1609956461 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 17, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet14 /* -1609956460 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 18, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet15 /* -1609956459 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 19, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet16 /* -1609956458 */:
                int i6 = m_stBasicInfo.bySetCarlightofftime - 1;
                if (i6 < 0) {
                    i6 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 12, (byte) i6});
                return;
            case R.id.BtnPrev_ZhongkongSet17 /* -1609956457 */:
                int i7 = m_stBasicInfo.byAutoRelockTimer - 1;
                if (i7 < 0) {
                    i7 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 20, (byte) i7});
                return;
            case R.id.BtnPrev_ZhongkongSet18 /* -1609956456 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 22, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet2 /* -1609956453 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 2, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet3 /* -1609956441 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 3, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet4 /* -1609956429 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 4, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.BtnPrev_ZhongkongSet5 /* -1609956418 */:
                if (checkBox != null) {
                    checkBox.isChecked();
                    return;
                }
                return;
            case R.id.BtnPrev_ZhongkongSet6 /* -1609956407 */:
                int i8 = m_stBasicInfo.byLockUnlockFeekBackTone - 1;
                if (i8 < 0) {
                    i8 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 5, (byte) i8});
                return;
            case R.id.BtnPrev_ZhongkongSet7 /* -1609956396 */:
                int i9 = m_stBasicInfo.byHeadLampsOnSensitivity - 1;
                if (i9 < 0) {
                    i9 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 6, (byte) i9});
                break;
            case R.id.BtnPrev_ZhongkongSet8 /* -1609956386 */:
                int i10 = m_stBasicInfo.byHeadlampsAutotimer - 1;
                if (i10 < 0) {
                    i10 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 7, (byte) i10});
                return;
            case R.id.BtnPrev_ZhongkongSet9 /* -1609956385 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 16, (byte) ((checkBox == null || !checkBox.isChecked()) ? 0 : 1)});
                return;
            case R.id.btnDayAdd /* -1609954854 */:
                int i11 = m_stBasicInfo.bRadarDistanceFar + 1;
                if (i11 > 1) {
                    i11 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 23, (byte) i11});
                return;
            case R.id.btnDaySub /* -1609954853 */:
                int i12 = m_stBasicInfo.bRadarDistanceFar - 1;
                if (i12 < 0) {
                    i12 = 0;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 23, (byte) i12});
                return;
            case R.id.btnSave /* -1609954461 */:
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 11, 0});
                return;
            case R.id.ibpvAdd /* -1609953909 */:
                int i13 = m_stBasicInfo.byRadarVolVal + 1;
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 21, (byte) (i13 <= 5 ? i13 : 5)});
                return;
            case R.id.ibpvSub /* -1609953908 */:
                int i14 = m_stBasicInfo.byRadarVolVal - 1;
                if (i14 < 1) {
                    i14 = 1;
                }
                SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 21, (byte) i14});
                return;
            default:
                return;
        }
        int i15 = m_stBasicInfo.byHeadLampsOnSensitivity + 1;
        if (i15 > 4) {
            i15 = 4;
        }
        SendCmdLstToCanbus(new byte[]{EventUtils.CMD_SYS_RTC_TIME, 2, 6, (byte) i15});
    }
}
