package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import com.szchoiceway.canbus.R;
import com.szchoiceway.view.NotoggleCheckBox;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepAudio extends FragmentJeep implements View.OnClickListener {
    private View mMainView;
    private byte mVolume = 0;
    private byte mFader = 0;
    private byte mBalance = 0;
    private byte mBass = 0;
    private byte mMiddle = 0;
    private byte mTreble = 0;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_audio_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_audio_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        LoadSiyiCanSndSet();
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.btnVolSub, R.id.btnVolAdd, R.id.btnFadeSub, R.id.btnFadeAdd, R.id.btnBalSub, R.id.btnBalAdd, R.id.btnBassSub, R.id.btnBassAdd, R.id.btnMiddleSub, R.id.btnMiddleAdd, R.id.btnTrebleSub, R.id.btnTrebleAdd, R.id.chkAmplifier, R.id.chkSurroundSound, R.id.rdbSpeed0, R.id.rdbSpeed1, R.id.rdbSpeed2, R.id.rdbSpeed3};
        for (int i = 0; i < 18; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        String str;
        String str2;
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        ((TextView) view.findViewById(R.id.tvVolume)).setText("" + m_stBasicInfo.iVolume);
        TextView textView = (TextView) this.mMainView.findViewById(R.id.tvFade);
        if (m_stBasicInfo.iFader <= 9) {
            str = "F" + Math.abs(m_stBasicInfo.iFader - 10);
        } else {
            str = "R" + (m_stBasicInfo.iFader - 10);
        }
        textView.setText(str);
        TextView textView2 = (TextView) this.mMainView.findViewById(R.id.tvBalance);
        if (m_stBasicInfo.iBalance <= 9) {
            str2 = "F" + Math.abs(m_stBasicInfo.iBalance - 10);
        } else {
            str2 = "R" + (m_stBasicInfo.iBalance - 10);
        }
        textView2.setText(str2);
        ((TextView) this.mMainView.findViewById(R.id.tvBass)).setText((m_stBasicInfo.iBass - 10) + "");
        ((TextView) this.mMainView.findViewById(R.id.tvMiddle)).setText((m_stBasicInfo.iMiddle - 10) + "");
        ((TextView) this.mMainView.findViewById(R.id.tvTreble)).setText((m_stBasicInfo.iTreble - 10) + "");
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAmplifier)).setChecked(m_stBasicInfo.bAmp);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbSpeed3)).setChecked(m_stBasicInfo.bySpeed == 3);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbSpeed2)).setChecked(m_stBasicInfo.bySpeed == 2);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbSpeed1)).setChecked(m_stBasicInfo.bySpeed == 1);
        ((RadioButton) this.mMainView.findViewById(R.id.rdbSpeed0)).setChecked(m_stBasicInfo.bySpeed == 0);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkSurroundSound)).setChecked(m_stBasicInfo.bSurround_Sound);
        ((NotoggleCheckBox) this.mMainView.findViewById(R.id.chkAmpSwitch)).setChecked(m_stBasicInfo.bSurround_Sound);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnBalAdd /* -1609955013 */:
                byte b = (byte) (this.mBalance + 1);
                this.mBalance = b;
                if (b > 19) {
                    this.mBalance = (byte) 19;
                }
                SendXPAmpToCan((byte) 4, this.mBalance);
                break;
            case R.id.btnBalSub /* -1609955012 */:
                byte b2 = (byte) (this.mBalance - 1);
                this.mBalance = b2;
                if (b2 < 1) {
                    this.mBalance = (byte) 1;
                }
                SendXPAmpToCan((byte) 4, this.mBalance);
                break;
            case R.id.btnBassAdd /* -1609955011 */:
                byte b3 = (byte) (this.mBass + 1);
                this.mBass = b3;
                if (b3 > 19) {
                    this.mBass = (byte) 19;
                }
                SendXPAmpToCan((byte) 5, this.mBass);
                break;
            case R.id.btnBassSub /* -1609955010 */:
                byte b4 = (byte) (this.mBass - 1);
                this.mBass = b4;
                if (b4 < 1) {
                    this.mBass = (byte) 1;
                }
                SendXPAmpToCan((byte) 5, this.mBass);
                break;
            case R.id.btnFadeAdd /* -1609954820 */:
                byte b5 = (byte) (this.mFader + 1);
                this.mFader = b5;
                if (b5 > 19) {
                    this.mFader = (byte) 19;
                }
                SendXPAmpToCan((byte) 3, this.mFader);
                break;
            case R.id.btnFadeSub /* -1609954819 */:
                byte b6 = (byte) (this.mFader - 1);
                this.mFader = b6;
                if (b6 < 1) {
                    this.mFader = (byte) 1;
                }
                SendXPAmpToCan((byte) 3, this.mFader);
                break;
            case R.id.btnMiddleAdd /* -1609954709 */:
                byte b7 = (byte) (this.mMiddle + 1);
                this.mMiddle = b7;
                if (b7 > 19) {
                    this.mMiddle = (byte) 19;
                }
                SendXPAmpToCan((byte) 7, this.mMiddle);
                break;
            case R.id.btnMiddleSub /* -1609954708 */:
                byte b8 = (byte) (this.mMiddle - 1);
                this.mMiddle = b8;
                if (b8 < 1) {
                    this.mMiddle = (byte) 1;
                }
                SendXPAmpToCan((byte) 7, this.mMiddle);
                break;
            case R.id.btnTrebleAdd /* -1609954395 */:
                byte b9 = (byte) (this.mTreble + 1);
                this.mTreble = b9;
                if (b9 > 19) {
                    this.mTreble = (byte) 19;
                }
                SendXPAmpToCan((byte) 6, this.mTreble);
                break;
            case R.id.btnTrebleSub /* -1609954394 */:
                byte b10 = (byte) (this.mTreble - 1);
                this.mTreble = b10;
                if (b10 < 1) {
                    this.mTreble = (byte) 1;
                }
                SendXPAmpToCan((byte) 6, this.mTreble);
                break;
            case R.id.btnVolAdd /* -1609954386 */:
                byte b11 = (byte) (this.mVolume + 1);
                this.mVolume = b11;
                if (b11 > 38) {
                    this.mVolume = (byte) 38;
                }
                SendXPAmpToCan((byte) 2, this.mVolume);
                break;
            case R.id.btnVolSub /* -1609954383 */:
                byte b12 = (byte) (this.mVolume - 1);
                this.mVolume = b12;
                if (b12 < 0) {
                    this.mVolume = (byte) 0;
                }
                SendXPAmpToCan((byte) 2, this.mVolume);
                break;
            case R.id.chkSurroundSound /* -1609954145 */:
                m_stBasicInfo.bSurround_Sound = !m_stBasicInfo.bSurround_Sound;
                SendXPAmpToCan((byte) 10, m_stBasicInfo.bSurround_Sound ? 1 : 0);
                OnRefreshXPCarSetInofo();
                break;
            case R.id.rdbSpeed0 /* -1609953099 */:
                m_stBasicInfo.bySpeed = (byte) 0;
                SendXPAmpToCan((byte) 9, 0);
                OnRefreshXPCarSetInofo();
                break;
            case R.id.rdbSpeed1 /* -1609953098 */:
                m_stBasicInfo.bySpeed = (byte) 1;
                SendXPAmpToCan((byte) 9, 1);
                OnRefreshXPCarSetInofo();
                break;
            case R.id.rdbSpeed2 /* -1609953097 */:
                m_stBasicInfo.bySpeed = (byte) 2;
                SendXPAmpToCan((byte) 9, 2);
                OnRefreshXPCarSetInofo();
                break;
            case R.id.rdbSpeed3 /* -1609953096 */:
                m_stBasicInfo.bySpeed = (byte) 3;
                SendXPAmpToCan((byte) 9, 3);
                OnRefreshXPCarSetInofo();
                break;
        }
    }
}
