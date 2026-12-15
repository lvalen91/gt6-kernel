package com.szchoiceway.siyi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import com.szchoiceway.canbus.R;

/* JADX INFO: loaded from: classes.dex */
public class FragmentJeepLanguage extends FragmentJeep implements View.OnClickListener {
    private View mMainView;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (this.mAirSupplierID == 12 && this.mLogoType == 282) {
            return inflater.inflate(R.layout.fragment_jeep_language_mmr_new, (ViewGroup) null, false);
        }
        return inflater.inflate(R.layout.fragment_jeep_language_siyi_new, (ViewGroup) null, false);
    }

    @Override // com.szchoiceway.canbus.FragmentCanBase, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mMainView = view;
        OnRefreshXPCarSetInofo();
        int[] iArr = {R.id.rdbEnglishUS, R.id.rdbFrench, R.id.rdbGerman, R.id.rdbSpanish, R.id.rdbItalian, R.id.rdbDutch, R.id.rdbPolish, R.id.rdbPortuguesePT, R.id.rdbTurkish, R.id.rdbChineseCN, R.id.rdbEnglishUK, R.id.rdbPortugueseBR, R.id.rdbRussian};
        for (int i = 0; i < 13; i++) {
            view.findViewById(iArr[i]).setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        byte b;
        switch (view.getId()) {
            case R.id.rdbChineseCN /* -1609953205 */:
                b = 10;
                break;
            case R.id.rdbDutch /* -1609953199 */:
                b = 6;
                break;
            case R.id.rdbEnglishUK /* -1609953195 */:
                b = 11;
                break;
            case R.id.rdbEnglishUS /* -1609953194 */:
                b = 1;
                break;
            case R.id.rdbFrench /* -1609953185 */:
                b = 2;
                break;
            case R.id.rdbGerman /* -1609953184 */:
                b = 3;
                break;
            case R.id.rdbItalian /* -1609953172 */:
                b = 5;
                break;
            case R.id.rdbPolish /* -1609953132 */:
                b = 7;
                break;
            case R.id.rdbPortugueseBR /* -1609953131 */:
                b = 12;
                break;
            case R.id.rdbPortuguesePT /* -1609953130 */:
                b = 8;
                break;
            case R.id.rdbRussian /* -1609953116 */:
                b = 13;
                break;
            case R.id.rdbSpanish /* -1609953100 */:
                b = 4;
                break;
            case R.id.rdbTurkish /* -1609953060 */:
                b = 9;
                break;
            default:
                b = 0;
                break;
        }
        byte[] bArr = {-58, 2, 0, 0};
        bArr[3] = b;
        SendCmdLstToCanbus(bArr);
    }

    @Override // com.szchoiceway.siyi.FragmentJeep
    public void OnRefreshXPCarSetInofo() {
        View view = this.mMainView;
        if (view == null) {
            return;
        }
        RadioButton[] radioButtonArr = {(RadioButton) view.findViewById(R.id.rdbEnglishUK), (RadioButton) this.mMainView.findViewById(R.id.rdbEnglishUS), (RadioButton) this.mMainView.findViewById(R.id.rdbFrench), (RadioButton) this.mMainView.findViewById(R.id.rdbGerman), (RadioButton) this.mMainView.findViewById(R.id.rdbSpanish), (RadioButton) this.mMainView.findViewById(R.id.rdbItalian), (RadioButton) this.mMainView.findViewById(R.id.rdbDutch), (RadioButton) this.mMainView.findViewById(R.id.rdbPolish), (RadioButton) this.mMainView.findViewById(R.id.rdbPortuguesePT), (RadioButton) this.mMainView.findViewById(R.id.rdbTurkish), (RadioButton) this.mMainView.findViewById(R.id.rdbChineseCN), (RadioButton) this.mMainView.findViewById(R.id.rdbEnglishUK), (RadioButton) this.mMainView.findViewById(R.id.rdbPortugueseBR), (RadioButton) this.mMainView.findViewById(R.id.rdbRussian)};
        int i = 1;
        while (i < 14) {
            radioButtonArr[i].setChecked(i == m_stBasicInfo.byLanguageSet);
            i++;
        }
        RadioButton radioButton = (RadioButton) this.mMainView.findViewById(R.id.rdbEnglishUK);
        if (m_stBasicInfo.byLanguageSet > 14 || m_stBasicInfo.byLanguageSet <= 0) {
            radioButton.setChecked(true);
        }
    }
}
