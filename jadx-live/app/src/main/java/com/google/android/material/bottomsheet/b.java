package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f1171j;

    public b(e eVar) {
        this.f1171j = eVar;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        e eVar = this.f1171j;
        d dVar = eVar.f1175q;
        if (dVar != null) {
            eVar.f1174j.f1150h0.remove(dVar);
        }
        if (windowInsetsCompat != null) {
            d dVar2 = new d(eVar.m, windowInsetsCompat);
            eVar.f1175q = dVar2;
            dVar2.e(eVar.getWindow());
            BottomSheetBehavior bottomSheetBehavior = eVar.f1174j;
            d dVar3 = eVar.f1175q;
            ArrayList arrayList = bottomSheetBehavior.f1150h0;
            if (!arrayList.contains(dVar3)) {
                arrayList.add(dVar3);
            }
        }
        return windowInsetsCompat;
    }
}
