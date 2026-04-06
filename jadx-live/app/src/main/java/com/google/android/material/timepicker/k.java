package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class k implements Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new a2.b(4);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f1453j;
    public final i k;
    public final int l;
    public int m;
    public int n;
    public int o;
    public int p;

    public k() {
        this(0);
    }

    public static String a(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public final int b() {
        if (this.l == 1) {
            return this.m % 24;
        }
        int i10 = this.m;
        if (i10 % 12 == 0) {
            return 12;
        }
        return this.p == 1 ? i10 - 12 : i10;
    }

    public final void c(int i10) {
        if (this.l == 1) {
            this.m = i10;
        } else {
            this.m = (i10 % 12) + (this.p != 1 ? 0 : 12);
        }
    }

    public final void d(int i10) {
        if (i10 != this.p) {
            this.p = i10;
            int i11 = this.m;
            if (i11 < 12 && i10 == 1) {
                this.m = i11 + 12;
            } else {
                if (i11 < 12 || i10 != 0) {
                    return;
                }
                this.m = i11 - 12;
            }
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.m == kVar.m && this.n == kVar.n && this.l == kVar.l && this.o == kVar.o;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.l), Integer.valueOf(this.m), Integer.valueOf(this.n), Integer.valueOf(this.o)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o);
        parcel.writeInt(this.l);
    }

    public k(int i10) {
        this(0, 0, 10, i10);
    }

    public k(int i10, int i11, int i12, int i13) {
        this.m = i10;
        this.n = i11;
        this.o = i12;
        this.l = i13;
        this.p = i10 >= 12 ? 1 : 0;
        this.f1453j = new i(59);
        this.k = new i(i13 == 1 ? 23 : 12);
    }
}
