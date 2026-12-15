package com.szchoiceway.eventcenter.carcoolbackcar;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.SystemClock;
import android.os.UserHandle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.widget.LinearLayout;
import com.szchoiceway.eventcenter.EventService;
import com.szchoiceway.eventcenter.EventUtils;
import com.szchoiceway.eventcenter.IEventService;
import com.szchoiceway.eventcenter.R;
import com.szchoiceway.eventcenter.SysProviderOpt;
import com.szchoiceway.eventcenter.utils.MultipleUtils;
import com.szchoiceway.view.DayNightImageBtnDrawable;

/* JADX INFO: loaded from: classes.dex */
public class BackCarLeftView extends LinearLayout implements View.OnClickListener, View.OnTouchListener {
    private static final int REFRESH_RADAR = 2233;
    private ServiceConnection connection;
    private IEventService evtService;
    DayNightImageBtnDrawable ibtn_pcamera;
    private boolean isPress;
    private OnHomeLongClickListener mOnHomeLongClickListener;
    View navBarView;
    private BroadcastReceiver receiver;
    private SysProviderOpt sysProviderOpt;

    public interface OnHomeLongClickListener {
        void onHomeFinish();
    }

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

    public BackCarLeftView(Context context) {
        this(context, null);
    }

    public BackCarLeftView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BackCarLeftView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.receiver = new BroadcastReceiver() { // from class: com.szchoiceway.eventcenter.carcoolbackcar.BackCarLeftView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent.getAction().equals(EventUtils.ACTION_ASTL_POCHE)) {
                    DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) BackCarLeftView.this.findViewById(R.id.ibtn_pcamera);
                    DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) BackCarLeftView.this.findViewById(R.id.ibtn_p2blue);
                    int intExtra = intent.getIntExtra("fuzhu", 0);
                    int intExtra2 = intent.getIntExtra("radar", 0);
                    Log.e("receiver", "radar=" + intExtra2 + ",fuzhu=" + intExtra);
                    if (dayNightImageBtnDrawable2 != null) {
                        dayNightImageBtnDrawable2.onBtnSelect(intExtra == 1);
                    }
                    if (dayNightImageBtnDrawable != null) {
                        dayNightImageBtnDrawable.onBtnSelect(intExtra2 == 1);
                        return;
                    }
                    return;
                }
                if (intent.getAction().equals(EventUtils.ACTION_MESSAGE_TO_ICCOMMUNICATION)) {
                    String stringExtra = intent.getStringExtra(EventUtils.ZXW_MESSAGE_EXTRA);
                    if (!stringExtra.startsWith("START_STOP_STATE") || BackCarLeftView.this.ibtn_pcamera == null) {
                        return;
                    }
                    BackCarLeftView.this.ibtn_pcamera.onBtnSelect(stringExtra.contains("true"));
                }
            }
        };
        this.connection = new ServiceConnection() { // from class: com.szchoiceway.eventcenter.carcoolbackcar.BackCarLeftView.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                BackCarLeftView.this.evtService = IEventService.Stub.asInterface(iBinder);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                BackCarLeftView.this.evtService = null;
            }
        };
        this.isPress = false;
        MultipleUtils.setCustomDensity44(null, getResources(), 1);
        this.navBarView = View.inflate(this.mContext, R.layout.layout_ckbackcar_nav, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        registerBroadcastReceiver();
        initView();
        startService();
    }

    private void startService() {
        getContext().bindService(new Intent(getContext(), (Class<?>) EventService.class), this.connection, 1);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getContext().unregisterReceiver(this.receiver);
        getContext().unbindService(this.connection);
    }

    private void registerBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(EventUtils.ACTION_ASTL_POCHE);
        intentFilter.addAction(EventUtils.ACTION_MESSAGE_TO_ICCOMMUNICATION);
        getContext().registerReceiver(this.receiver, intentFilter);
    }

    private void initView() {
        this.sysProviderOpt = SysProviderOpt.createInstantProvider(getContext());
        resume();
    }

    public void resume() {
        int recordInteger = this.sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_ASTL_UI_SETTING, 0);
        DayNightImageBtnDrawable dayNightImageBtnDrawable = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_home);
        DayNightImageBtnDrawable dayNightImageBtnDrawable2 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_settings);
        this.ibtn_pcamera = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_pcamera);
        DayNightImageBtnDrawable dayNightImageBtnDrawable3 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtnOff);
        DayNightImageBtnDrawable dayNightImageBtnDrawable4 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_camera);
        DayNightImageBtnDrawable dayNightImageBtnDrawable5 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_p2blue);
        DayNightImageBtnDrawable dayNightImageBtnDrawable6 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_chuifeng);
        DayNightImageBtnDrawable dayNightImageBtnDrawable7 = (DayNightImageBtnDrawable) this.navBarView.findViewById(R.id.ibtn_homemenu);
        setVisibility(0);
        if (this.sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_BACKCAR_TYPE_KEY_SET, 0) != 0) {
            setVisibility(8);
        }
        if (recordInteger == 0 || recordInteger == 1) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
        } else if (recordInteger == 2) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
        } else if (recordInteger == 3) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable6.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
        } else if (recordInteger == 4) {
            setVisibility(8);
        } else if (recordInteger == 5) {
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
        } else if (recordInteger == 6) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
        } else if (recordInteger == 7) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
        } else if (recordInteger == 8) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
        } else if (recordInteger == 9) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
        } else if (recordInteger == 10) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
        } else if (recordInteger == 11) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable6.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
        } else if (recordInteger == 12) {
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
        } else if (recordInteger == 13) {
            dayNightImageBtnDrawable.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable7.setVisibility(8);
        } else if (recordInteger == 14) {
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
            dayNightImageBtnDrawable2.setVisibility(8);
        } else if (recordInteger == 15) {
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
        } else if (recordInteger == 16) {
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
        } else if (recordInteger == 17) {
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
        } else if (recordInteger == 18) {
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(0);
            dayNightImageBtnDrawable5.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable3.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
        } else if (recordInteger == 19) {
            dayNightImageBtnDrawable7.setVisibility(0);
            dayNightImageBtnDrawable2.setVisibility(0);
            this.ibtn_pcamera.setVisibility(0);
            dayNightImageBtnDrawable3.setVisibility(0);
            dayNightImageBtnDrawable4.setVisibility(8);
            dayNightImageBtnDrawable6.setVisibility(8);
            dayNightImageBtnDrawable.setVisibility(8);
            dayNightImageBtnDrawable5.setVisibility(8);
        }
        dayNightImageBtnDrawable.setOnClickListener(this);
        dayNightImageBtnDrawable2.setOnClickListener(this);
        dayNightImageBtnDrawable7.setOnClickListener(this);
        dayNightImageBtnDrawable5.setOnClickListener(this);
        this.ibtn_pcamera.setOnTouchListener(this);
        dayNightImageBtnDrawable4.setOnClickListener(this);
        dayNightImageBtnDrawable3.setOnClickListener(this);
        dayNightImageBtnDrawable6.setOnClickListener(this);
        dayNightImageBtnDrawable.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.carcoolbackcar.BackCarLeftView.3
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (BackCarLeftView.this.mOnHomeLongClickListener == null) {
                    return false;
                }
                BackCarLeftView.this.mOnHomeLongClickListener.onHomeFinish();
                return false;
            }
        });
        dayNightImageBtnDrawable7.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.carcoolbackcar.BackCarLeftView.4
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (BackCarLeftView.this.mOnHomeLongClickListener == null) {
                    return false;
                }
                BackCarLeftView.this.mOnHomeLongClickListener.onHomeFinish();
                return false;
            }
        });
        dayNightImageBtnDrawable2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.szchoiceway.eventcenter.carcoolbackcar.BackCarLeftView.5
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                return false;
            }
        });
        this.ibtn_pcamera.onBtnSelect(this.sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_STARTSTOP_STATE, 0) == 1);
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

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Log.e("onClick", "===============");
        int recordInteger = this.sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_CARINFOR_ID, 0);
        switch (view.getId()) {
            case R.id.ibtnOff /* 1879638316 */:
            case R.id.ibtn_camera /* 1879638318 */:
                if ((recordInteger == 29 || recordInteger == 30 || recordInteger == 31) && view.getId() == R.id.ibtn_camera) {
                    sendCmdToCanbus(34);
                } else if ((recordInteger == 29 || recordInteger == 30 || recordInteger == 31) && view.getId() == R.id.ibtnOff) {
                    sendCmdToCanbus(10);
                } else {
                    sendCarCoolCanBusPos(33, 373, (byte) 1);
                    SystemClock.sleep(50L);
                    sendCarCoolCanBusPos(33, 373, (byte) 0);
                }
                break;
            case R.id.ibtn_chuifeng /* 1879638319 */:
            case R.id.ibtn_p2blue /* 1879638327 */:
            case R.id.ibtn_settings /* 1879638333 */:
                if (recordInteger == 29 || recordInteger == 30 || recordInteger == 31) {
                    sendCmdToCanbus(15);
                } else {
                    sendCarCoolCanBusPos(33, 133, (byte) 1);
                    SystemClock.sleep(50L);
                    sendCarCoolCanBusPos(33, 133, (byte) 0);
                }
                break;
            case R.id.ibtn_home /* 1879638320 */:
            case R.id.ibtn_homemenu /* 1879638321 */:
                if (recordInteger == 29 || recordInteger == 30 || recordInteger == 31) {
                    sendCmdToCanbus(2);
                } else {
                    sendCarCoolCanBusPos(33, 17, (byte) 1);
                    SystemClock.sleep(50L);
                    sendCarCoolCanBusPos(33, 17, (byte) 0);
                }
                break;
            case R.id.ibtn_pcamera /* 1879638328 */:
                if (recordInteger != 29 && recordInteger != 30 && recordInteger != 31) {
                    sendCarCoolCanBusPos(33, 254, (byte) 1);
                    SystemClock.sleep(150L);
                    sendCarCoolCanBusPos(33, 254, (byte) 0);
                    break;
                }
                break;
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

    public void setOnHomeLongClickListener(OnHomeLongClickListener onHomeLongClickListener) {
        this.mOnHomeLongClickListener = onHomeLongClickListener;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int recordInteger = this.sysProviderOpt.getRecordInteger(SysProviderOpt.SYS_CARINFOR_ID, 0);
        if (view.getId() == R.id.ibtn_pcamera && motionEvent.getAction() == 0) {
            if (recordInteger == 29) {
                Intent intent = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
                intent.putExtra(EventUtils.MCU_CMD_DATA, new byte[]{73, 6, 1});
                getContext().sendBroadcastAsUser(intent, UserHandle.ALL);
            } else {
                this.isPress = true;
                this.ibtn_pcamera.onBtnPress(true);
                sendCarCoolCanBusPos(33, 254, (byte) 1);
            }
        } else if (view.getId() == R.id.ibtn_pcamera && motionEvent.getAction() == 1) {
            if (recordInteger == 29) {
                Intent intent2 = new Intent(EventUtils.ACTION_MCU_CMD_EVENT);
                intent2.putExtra(EventUtils.MCU_CMD_DATA, new byte[]{73, 6, 0});
                getContext().sendBroadcastAsUser(intent2, UserHandle.ALL);
            } else {
                this.isPress = false;
                sendCarCoolCanBusPos(33, 254, (byte) 0);
                this.ibtn_pcamera.onBtnPress(false);
            }
        }
        return true;
    }
}
