package a2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new b(0);
    public int A;
    public Integer B;
    public Integer D;
    public Integer E;
    public Integer F;
    public Integer G;
    public Integer H;
    public Integer I;
    public Integer J;
    public Integer K;
    public Integer L;
    public Boolean M;
    public Integer N;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f115j;
    public Integer k;
    public Integer l;
    public Integer m;
    public Integer n;
    public Integer o;
    public Integer p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Integer f116q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f118s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Locale f122w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f123x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f124y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f125z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f117r = 255;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f119t = -2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f120u = -2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f121v = -2;
    public Boolean C = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f115j);
        parcel.writeSerializable(this.k);
        parcel.writeSerializable(this.l);
        parcel.writeSerializable(this.m);
        parcel.writeSerializable(this.n);
        parcel.writeSerializable(this.o);
        parcel.writeSerializable(this.p);
        parcel.writeSerializable(this.f116q);
        parcel.writeInt(this.f117r);
        parcel.writeString(this.f118s);
        parcel.writeInt(this.f119t);
        parcel.writeInt(this.f120u);
        parcel.writeInt(this.f121v);
        CharSequence charSequence = this.f123x;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = this.f124y;
        parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
        parcel.writeInt(this.f125z);
        parcel.writeSerializable(this.B);
        parcel.writeSerializable(this.D);
        parcel.writeSerializable(this.E);
        parcel.writeSerializable(this.F);
        parcel.writeSerializable(this.G);
        parcel.writeSerializable(this.H);
        parcel.writeSerializable(this.I);
        parcel.writeSerializable(this.L);
        parcel.writeSerializable(this.J);
        parcel.writeSerializable(this.K);
        parcel.writeSerializable(this.C);
        parcel.writeSerializable(this.f122w);
        parcel.writeSerializable(this.M);
        parcel.writeSerializable(this.N);
    }
}
