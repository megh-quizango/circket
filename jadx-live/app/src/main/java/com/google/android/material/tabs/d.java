package com.google.android.material.tabs;

import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f1369a;
    public final /* synthetic */ TabLayout.c b;

    public d(TabLayout.c cVar, View view) {
        this.b = cVar;
        this.f1369a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        View view2 = this.f1369a;
        if (view2.getVisibility() == 0) {
            int i18 = TabLayout.c.f1362u;
            this.b.c(view2);
        }
    }
}
