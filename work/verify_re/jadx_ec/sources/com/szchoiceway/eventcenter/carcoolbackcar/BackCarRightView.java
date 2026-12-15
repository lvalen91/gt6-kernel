package com.szchoiceway.eventcenter.carcoolbackcar;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.widget.LinearLayout;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.MultipleUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;

/* JADX INFO: loaded from: classes.dex */
public class BackCarRightView extends LinearLayout implements View.OnClickListener {
    private View navBarView;
    private int selectPos;
    private SysProviderOpt sysProviderOpt;

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return super.generateDefaultLayoutParams();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return super.generateLayoutParams(attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.generateLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public /* bridge */ /* synthetic */ ViewOverlay getOverlay() {
        return super.getOverlay();
    }

    public BackCarRightView(Context context) {
        this(context, null);
    }

    public BackCarRightView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BackCarRightView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        MultipleUtils.setCustomDensity44(null, getResources(), 1);
        this.navBarView = View.inflate(this.mContext, R.layout.layout_ckbackcar_tool, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        initView();
    }

    private void initView() {
        resume();
        this.sysProviderOpt = new SysProviderOpt(getContext());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int recordInteger = this.sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_CARINFOR_ID, 0);
        int id = view.getId();
        if (id != R.id.ibtn_audio) {
            switch (id) {
                case R.id.ibtn_media /* 1879638322 */:
                    break;
                case R.id.ibtn_mode /* 1879638323 */:
                    if (recordInteger != 29 || recordInteger == 30 || recordInteger == 31) {
                        sendCmdToCanbus(16);
                    } else {
                        sendCarCoolCanBusPos(1153, 17, (byte) 1);
                        SystemClock.sleep(50L);
                        sendCarCoolCanBusPos(1153, 17, (byte) 0);
                    }
                    break;
                case R.id.ibtn_music /* 1879638324 */:
                    if ((recordInteger != 29 || recordInteger == 30 || recordInteger == 31) && view.getId() == R.id.ibtn_music) {
                        sendCmdToCanbus(8);
                    } else if (recordInteger != 29 || recordInteger == 30 || recordInteger == 31) {
                        sendCmdToCanbus(7);
                    } else {
                        sendCarCoolCanBusPos(1153, 373, (byte) 1);
                        SystemClock.sleep(50L);
                        sendCarCoolCanBusPos(1153, 373, (byte) 0);
                    }
                    break;
                case R.id.ibtn_nav /* 1879638325 */:
                    if ((recordInteger != 29 || recordInteger == 30 || recordInteger == 31) && view.getId() == R.id.ibtn_phone) {
                        sendCmdToCanbus(7);
                    } else if ((recordInteger != 29 || recordInteger == 30 || recordInteger == 31) && view.getId() == R.id.ibtn_nav) {
                        sendCmdToCanbus(17);
                    } else {
                        sendCarCoolCanBusPos(1153, 254, (byte) 1);
                        SystemClock.sleep(50L);
                        sendCarCoolCanBusPos(1153, 254, (byte) 0);
                    }
                    break;
                case R.id.ibtn_nav1 /* 1879638326 */:
                    if (recordInteger == 29 || recordInteger == 30 || recordInteger == 31) {
                        sendCmdToCanbus(17);
                    } else {
                        int i = this.selectPos;
                        if (i != 11 && i != 13) {
                            sendCarCoolCanBusPos(1153, 373, (byte) 1);
                            SystemClock.sleep(50L);
                            sendCarCoolCanBusPos(1153, 373, (byte) 0);
                        } else {
                            sendCarCoolCanBusPos(1153, 254, (byte) 1);
                            SystemClock.sleep(50L);
                            sendCarCoolCanBusPos(1153, 254, (byte) 0);
                        }
                    }
                    break;
                default:
                    switch (id) {
                        case R.id.ibtn_phone /* 1879638329 */:
                            if (recordInteger != 29) {
                                sendCmdToCanbus(7);
                            } else {
                                sendCmdToCanbus(7);
                            }
                            if (recordInteger != 29) {
                                sendCmdToCanbus(17);
                            } else {
                                sendCmdToCanbus(17);
                            }
                            sendCarCoolCanBusPos(1153, 254, (byte) 1);
                            SystemClock.sleep(50L);
                            sendCarCoolCanBusPos(1153, 254, (byte) 0);
                            break;
                        case R.id.ibtn_phone1 /* 1879638330 */:
                        case R.id.ibtn_phone2 /* 1879638331 */:
                            if (recordInteger != 29) {
                                sendCmdToCanbus(8);
                            } else {
                                sendCmdToCanbus(8);
                            }
                            if (recordInteger != 29) {
                            }
                            sendCmdToCanbus(7);
                            break;
                        case R.id.ibtn_qiehuan /* 1879638332 */:
                            if (recordInteger != 29) {
                            }
                            sendCmdToCanbus(16);
                            break;
                    }
                    break;
            }
            return;
        }
        if (recordInteger == 29 || recordInteger == 30 || recordInteger == 31) {
            sendCmdToCanbus(8);
            return;
        }
        sendCarCoolCanBusPos(1153, 133, (byte) 1);
        SystemClock.sleep(50L);
        sendCarCoolCanBusPos(1153, 133, (byte) 0);
    }

    private void sendCarCoolCanBusPos(int i, int i2, byte b) {
        Log.e("sendCarCoolCanBusPos", "sendCarCoolCanBusPos" + i + "====" + i2);
        byte[] bArr = new byte[10];
        bArr[0] = -1;
        bArr[1] = EventUtils.MCU_KEY_RETURN;
        bArr[2] = -120;
        bArr[3] = 5;
        bArr[4] = b;
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
        bArr[7] = (byte) ((i2 >> 8) & 255);
        bArr[8] = (byte) (i2 & 255);
        bArr[9] = (byte) (bArr[2] + bArr[3] + bArr[4] + bArr[5] + bArr[6] + bArr[7] + bArr[8]);
        sendCanbusData(bArr);
    }

    public void sendCanbusData(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        Log.i("TAG==========", "sendCanbusData:" + EventUtils.bytesToHexString(bArr));
        byte[] bArr2 = new byte[bArr.length + 2];
        bArr2[0] = 13;
        bArr2[1] = 8;
        System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
        Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
        intent.putExtra(EventUtils.MCU_CMD_DATA, bArr2);
        getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
    }

    public void resume() {
        SysProviderOpt sysProviderOpt = new SysProviderOpt(getContext());
        this.selectPos = sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_ASTL_UI_SETTING, 0);
        DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_mode);
        DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_media);
        DayNightImageBtnDrawable dayNightImageBtnDrawable3 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_phone);
        DayNightImageBtnDrawable dayNightImageBtnDrawable4 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_music);
        DayNightImageBtnDrawable dayNightImageBtnDrawable5 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_nav1);
        DayNightImageBtnDrawable dayNightImageBtnDrawable6 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_qiehuan);
        DayNightImageBtnDrawable dayNightImageBtnDrawable7 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_audio);
        DayNightImageBtnDrawable dayNightImageBtnDrawable8 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_nav);
        DayNightImageBtnDrawable dayNightImageBtnDrawable9 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_phone1);
        DayNightImageBtnDrawable dayNightImageBtnDrawable10 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_phone2);
        dayNightImageBtnDrawable.setOnClickListener(this);
        dayNightImageBtnDrawable2.setOnClickListener(this);
        dayNightImageBtnDrawable3.setOnClickListener(this);
        dayNightImageBtnDrawable4.setOnClickListener(this);
        dayNightImageBtnDrawable5.setOnClickListener(this);
        dayNightImageBtnDrawable6.setOnClickListener(this);
        dayNightImageBtnDrawable7.setOnClickListener(this);
        dayNightImageBtnDrawable8.setOnClickListener(this);
        dayNightImageBtnDrawable9.setOnClickListener(this);
        dayNightImageBtnDrawable10.setOnClickListener(this);
        setVisibility(0);
        if (sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_BACKCAR_TYPE_KEY_SET, 0) != 0) {
            setVisibility(8);
        }
        int i = this.selectPos;
        if (i == 0) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 1) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 2) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 3) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 4) {
            setVisibility(8);
            return;
        }
        if (i == 5) {
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable8.setVisibility(0);
            dayNightImageBtnDrawable9.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 6) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 7) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 8) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 9) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 10) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 11) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 12) {
            dayNightImageBtnDrawable6.setVisibility(0);
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable8.setVisibility(0);
            dayNightImageBtnDrawable9.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 13) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            dayNightImageBtnDrawable10.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable9.setVisibility(8);
            return;
        }
        if (i == 14) {
            dayNightImageBtnDrawable6.setVisibility(0);
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable8.setVisibility(0);
            dayNightImageBtnDrawable9.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 15) {
            dayNightImageBtnDrawable6.setVisibility(0);
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable8.setVisibility(0);
            dayNightImageBtnDrawable9.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 16) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable9.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable8.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 17) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable8.setVisibility(0);
            dayNightImageBtnDrawable9.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 18) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable8.setVisibility(0);
            dayNightImageBtnDrawable9.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
            return;
        }
        if (i == 19) {
            dayNightImageBtnDrawable6.setVisibility(0);
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable8.setVisibility(0);
            dayNightImageBtnDrawable9.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable10.setVisibility(8);
        }
    }

    private void sendCmdToCanbus(int i) {
        byte[] bArr = new byte[6];
        bArr[0] = -1;
        bArr[1] = EventUtils.MCU_KEY_RETURN;
        bArr[2] = -113;
        bArr[3] = 1;
        bArr[4] = (byte) i;
        bArr[5] = (byte) (bArr[2] + bArr[3] + bArr[4]);
        sendCanbusData(bArr);
    }
}
