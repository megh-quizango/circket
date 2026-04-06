package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.material3.DatePickerDefaults;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements Comparable, Parcelable {
    public static final Parcelable.Creator<r> CREATOR = new a2.b(3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Calendar f1251j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final long o;
    public String p;

    public r(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarA = b0.a(calendar);
        this.f1251j = calendarA;
        this.k = calendarA.get(2);
        this.l = calendarA.get(1);
        this.m = calendarA.getMaximum(7);
        this.n = calendarA.getActualMaximum(5);
        this.o = calendarA.getTimeInMillis();
    }

    public static r a(int i10, int i11) {
        Calendar calendarC = b0.c(null);
        calendarC.set(1, i10);
        calendarC.set(2, i11);
        return new r(calendarC);
    }

    public static r b(long j10) {
        Calendar calendarC = b0.c(null);
        calendarC.setTimeInMillis(j10);
        return new r(calendarC);
    }

    public final String c() {
        if (this.p == null) {
            long timeInMillis = this.f1251j.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = b0.f1236a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(DatePickerDefaults.YearMonthSkeleton, locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.p = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.p;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f1251j.compareTo(((r) obj).f1251j);
    }

    public final int d(r rVar) {
        if (!(this.f1251j instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (rVar.k - this.k) + ((rVar.l - this.l) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.k == rVar.k && this.l == rVar.l;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.k), Integer.valueOf(this.l)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.l);
        parcel.writeInt(this.k);
    }
}
