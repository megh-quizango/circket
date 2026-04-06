package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import androidx.compose.material3.DatePickerDefaults;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f1249a;
    public final /* synthetic */ MaterialCalendar b;

    public o(MaterialCalendar materialCalendar, v vVar) {
        this.b = materialCalendar;
        this.f1249a = vVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        b bVar = this.f1249a.f1255a;
        MaterialCalendar materialCalendar = this.b;
        int iFindFirstVisibleItemPosition = i10 < 0 ? ((LinearLayoutManager) materialCalendar.f1215r.getLayoutManager()).findFirstVisibleItemPosition() : ((LinearLayoutManager) materialCalendar.f1215r.getLayoutManager()).findLastVisibleItemPosition();
        Calendar calendarA = b0.a(bVar.f1235j.f1251j);
        calendarA.add(2, iFindFirstVisibleItemPosition);
        r rVar = new r(calendarA);
        materialCalendar.n = rVar;
        MaterialButton materialButton = materialCalendar.f1220w;
        Calendar calendarA2 = b0.a(bVar.f1235j.f1251j);
        calendarA2.add(2, iFindFirstVisibleItemPosition);
        calendarA2.set(5, 1);
        Calendar calendarA3 = b0.a(calendarA2);
        calendarA3.get(2);
        calendarA3.get(1);
        calendarA3.getMaximum(7);
        calendarA3.getActualMaximum(5);
        calendarA3.getTimeInMillis();
        long timeInMillis = calendarA3.getTimeInMillis();
        Locale locale = Locale.getDefault();
        AtomicReference atomicReference = b0.f1236a;
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(DatePickerDefaults.YearMonthSkeleton, locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        materialButton.setText(instanceForSkeleton.format(new Date(timeInMillis)));
        materialCalendar.d(bVar.f1235j.d(rVar));
    }
}
