package com.google.android.material.datepicker;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1242j;
    public final /* synthetic */ v k;
    public final /* synthetic */ MaterialCalendar l;

    public /* synthetic */ h(MaterialCalendar materialCalendar, v vVar, int i10) {
        this.f1242j = i10;
        this.l = materialCalendar;
        this.k = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1242j) {
            case 0:
                MaterialCalendar materialCalendar = this.l;
                int iFindLastVisibleItemPosition = ((LinearLayoutManager) materialCalendar.f1215r.getLayoutManager()).findLastVisibleItemPosition() - 1;
                Calendar calendarA = b0.a(this.k.f1255a.f1235j.f1251j);
                calendarA.add(2, iFindLastVisibleItemPosition);
                materialCalendar.b(new r(calendarA));
                break;
            default:
                MaterialCalendar materialCalendar2 = this.l;
                int iFindFirstVisibleItemPosition = ((LinearLayoutManager) materialCalendar2.f1215r.getLayoutManager()).findFirstVisibleItemPosition() + 1;
                Calendar calendarA2 = b0.a(this.k.f1255a.f1235j.f1251j);
                calendarA2.add(2, iFindFirstVisibleItemPosition);
                materialCalendar2.b(new r(calendarA2));
                break;
        }
    }
}
