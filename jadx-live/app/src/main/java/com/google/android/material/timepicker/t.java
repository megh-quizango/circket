package com.google.android.material.timepicker;

import com.google.android.material.R$id;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1462a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i10) {
        this.f1462a = i10;
        this.b = obj;
    }

    public final void a(int i10, boolean z10) {
        int i11 = this.f1462a;
        Object obj = this.b;
        switch (i11) {
            case 0:
                TimePickerView timePickerView = (TimePickerView) obj;
                if (!z10) {
                    int i12 = TimePickerView.f1442r;
                } else {
                    m mVar = timePickerView.o;
                    if (mVar != null) {
                        mVar.k.d(i10 == R$id.material_clock_period_pm_button ? 1 : 0);
                    }
                }
                break;
            default:
                s sVar = (s) obj;
                if (z10) {
                    sVar.k.d(i10 == R$id.material_clock_period_pm_button ? 1 : 0);
                    break;
                }
                break;
        }
    }
}
