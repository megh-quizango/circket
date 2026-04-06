package a2;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.util.parcelable.WrappedParcelable;
import com.google.android.material.datepicker.e;
import com.google.android.material.datepicker.r;
import com.google.android.material.timepicker.k;
import java.util.Locale;
import r.g;
import s2.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f114a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f114a) {
            case 0:
                c cVar = new c();
                cVar.f117r = 255;
                cVar.f119t = -2;
                cVar.f120u = -2;
                cVar.f121v = -2;
                cVar.C = Boolean.TRUE;
                cVar.f115j = parcel.readInt();
                cVar.k = (Integer) parcel.readSerializable();
                cVar.l = (Integer) parcel.readSerializable();
                cVar.m = (Integer) parcel.readSerializable();
                cVar.n = (Integer) parcel.readSerializable();
                cVar.o = (Integer) parcel.readSerializable();
                cVar.p = (Integer) parcel.readSerializable();
                cVar.f116q = (Integer) parcel.readSerializable();
                cVar.f117r = parcel.readInt();
                cVar.f118s = parcel.readString();
                cVar.f119t = parcel.readInt();
                cVar.f120u = parcel.readInt();
                cVar.f121v = parcel.readInt();
                cVar.f123x = parcel.readString();
                cVar.f124y = parcel.readString();
                cVar.f125z = parcel.readInt();
                cVar.B = (Integer) parcel.readSerializable();
                cVar.D = (Integer) parcel.readSerializable();
                cVar.E = (Integer) parcel.readSerializable();
                cVar.F = (Integer) parcel.readSerializable();
                cVar.G = (Integer) parcel.readSerializable();
                cVar.H = (Integer) parcel.readSerializable();
                cVar.I = (Integer) parcel.readSerializable();
                cVar.L = (Integer) parcel.readSerializable();
                cVar.J = (Integer) parcel.readSerializable();
                cVar.K = (Integer) parcel.readSerializable();
                cVar.C = (Boolean) parcel.readSerializable();
                cVar.f122w = (Locale) parcel.readSerializable();
                cVar.M = (Boolean) parcel.readSerializable();
                cVar.N = (Integer) parcel.readSerializable();
                return cVar;
            case 1:
                return new com.google.android.material.datepicker.b((r) parcel.readParcelable(r.class.getClassLoader()), (r) parcel.readParcelable(r.class.getClassLoader()), (e) parcel.readParcelable(e.class.getClassLoader()), (r) parcel.readParcelable(r.class.getClassLoader()), parcel.readInt());
            case 2:
                return new e(parcel.readLong());
            case 3:
                return r.a(parcel.readInt(), parcel.readInt());
            case 4:
                return new k(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
            case 5:
                return new WrappedParcelable(parcel);
            case 6:
                i2.b bVar = new i2.b(parcel);
                bVar.f2320j = ((Integer) parcel.readValue(i2.b.class.getClassLoader())).intValue();
                return bVar;
            case 7:
                return new k3.c((PendingIntent) parcel.readParcelable(k3.b.class.getClassLoader()), parcel.readInt() != 0);
            case 8:
                g gVar = new g(parcel);
                gVar.f3005j = parcel.readString();
                gVar.l = parcel.readFloat();
                gVar.m = parcel.readInt() == 1;
                gVar.n = parcel.readString();
                gVar.o = parcel.readInt();
                gVar.p = parcel.readInt();
                return gVar;
            default:
                v2.k kVar = new v2.k();
                kVar.f3874j = parcel.readInt();
                kVar.k = (w) parcel.readParcelable(v2.k.class.getClassLoader());
                return kVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f114a) {
            case 0:
                return new c[i10];
            case 1:
                return new com.google.android.material.datepicker.b[i10];
            case 2:
                return new e[i10];
            case 3:
                return new r[i10];
            case 4:
                return new k[i10];
            case 5:
                return new WrappedParcelable[i10];
            case 6:
                return new i2.b[i10];
            case 7:
                return new k3.b[i10];
            case 8:
                return new g[i10];
            default:
                return new v2.k[i10];
        }
    }
}
