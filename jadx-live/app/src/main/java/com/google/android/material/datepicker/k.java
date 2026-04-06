package com.google.android.material.datepicker;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1245a;
    public final /* synthetic */ MaterialCalendar b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(MaterialCalendar materialCalendar, Context context, int i10, int i11) {
        super(context, i10, false);
        this.b = materialCalendar;
        this.f1245a = i11;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(RecyclerView.State state, int[] iArr) {
        int i10 = this.f1245a;
        MaterialCalendar materialCalendar = this.b;
        if (i10 == 0) {
            iArr[0] = materialCalendar.f1215r.getWidth();
            iArr[1] = materialCalendar.f1215r.getWidth();
        } else {
            iArr[0] = materialCalendar.f1215r.getHeight();
            iArr[1] = materialCalendar.f1215r.getHeight();
        }
    }
}
