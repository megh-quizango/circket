package s0;

import android.os.Build;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements j0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f3147a;

    public e0(s sVar) {
        this.f3147a = sVar;
    }

    @Override // j0.l
    public final boolean a(Object obj, j0.j jVar) {
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
        String str = Build.MANUFACTURER;
        if (("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) && parcelFileDescriptor.getStatSize() > 536870912) {
            return false;
        }
        this.f3147a.getClass();
        return !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // j0.l
    public final l0.i0 b(Object obj, int i10, int i11, j0.j jVar) {
        s sVar = this.f3147a;
        return sVar.a(new l0.h((ParcelFileDescriptor) obj, sVar.d, sVar.c), i10, i11, jVar, s.k);
    }
}
