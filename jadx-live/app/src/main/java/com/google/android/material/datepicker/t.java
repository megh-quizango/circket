package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f1253j;
    public final /* synthetic */ v k;

    public t(v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.k = vVar;
        this.f1253j = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        MaterialCalendarGridView materialCalendarGridView = this.f1253j;
        s sVarA = materialCalendarGridView.a();
        if (i10 < sVarA.a() || i10 > sVarA.c()) {
            return;
        }
        if (materialCalendarGridView.a().getItem(i10).longValue() >= this.k.c.f1246a.l.l.f1240j) {
            throw null;
        }
    }
}
