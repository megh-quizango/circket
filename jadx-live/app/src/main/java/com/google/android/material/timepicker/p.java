package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import com.google.android.material.chip.Chip;
import s2.h0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p extends h0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1457j;
    public final /* synthetic */ Object k;

    public /* synthetic */ p(Object obj, int i10) {
        this.f1457j = i10;
        this.k = obj;
    }

    @Override // s2.h0, android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i10 = this.f1457j;
        Object obj = this.k;
        switch (i10) {
            case 0:
                k kVar = ((s) obj).k;
                try {
                    if (TextUtils.isEmpty(editable)) {
                        kVar.n = 0;
                    } else {
                        kVar.n = Integer.parseInt(editable.toString()) % 60;
                    }
                } catch (NumberFormatException unused) {
                    return;
                }
                break;
            case 1:
                s sVar = (s) obj;
                try {
                    if (TextUtils.isEmpty(editable)) {
                        sVar.k.c(0);
                    } else {
                        sVar.k.c(Integer.parseInt(editable.toString()));
                    }
                } catch (NumberFormatException unused2) {
                    return;
                }
                break;
            default:
                ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) obj;
                Chip chip = chipTextInputComboView.f1409j;
                if (!TextUtils.isEmpty(editable)) {
                    int i11 = ChipTextInputComboView.n;
                    String strA = k.a(chipTextInputComboView.getResources(), editable, "%02d");
                    if (TextUtils.isEmpty(strA)) {
                        strA = k.a(chipTextInputComboView.getResources(), "00", "%02d");
                    }
                    chip.setText(strA);
                } else {
                    chip.setText(k.a(chipTextInputComboView.getResources(), "00", "%02d"));
                }
                break;
        }
    }
}
