package e3;

import android.os.Parcel;
import android.os.Parcelable;
import g3.c0;
import s2.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1890a;

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f1890a) {
            case 0:
                return new b(parcel, classLoader);
            case 1:
                return new c0(parcel, classLoader);
            default:
                return new w(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f1890a) {
            case 0:
                return new b[i10];
            case 1:
                return new c0[i10];
            default:
                return new w[i10];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1890a) {
            case 0:
                return new b(parcel, null);
            case 1:
                return new c0(parcel, null);
            default:
                return new w(parcel, null);
        }
    }
}
