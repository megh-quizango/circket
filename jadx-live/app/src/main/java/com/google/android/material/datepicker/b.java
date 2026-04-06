package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.ObjectsCompat;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a2.b(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f1235j;
    public final r k;
    public final e l;
    public final r m;
    public final int n;
    public final int o;
    public final int p;

    public b(r rVar, r rVar2, e eVar, r rVar3, int i10) {
        Objects.requireNonNull(rVar, "start cannot be null");
        Objects.requireNonNull(rVar2, "end cannot be null");
        Objects.requireNonNull(eVar, "validator cannot be null");
        this.f1235j = rVar;
        this.k = rVar2;
        this.m = rVar3;
        this.n = i10;
        this.l = eVar;
        if (rVar3 != null && rVar.f1251j.compareTo(rVar3.f1251j) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (rVar3 != null && rVar3.f1251j.compareTo(rVar2.f1251j) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > b0.c(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.p = rVar.d(rVar2) + 1;
        this.o = (rVar2.l - rVar.l) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1235j.equals(bVar.f1235j) && this.k.equals(bVar.k) && ObjectsCompat.equals(this.m, bVar.m) && this.n == bVar.n && this.l.equals(bVar.l);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1235j, this.k, this.m, Integer.valueOf(this.n), this.l});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f1235j, 0);
        parcel.writeParcelable(this.k, 0);
        parcel.writeParcelable(this.m, 0);
        parcel.writeParcelable(this.l, 0);
        parcel.writeInt(this.n);
    }
}
