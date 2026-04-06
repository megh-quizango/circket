package s0;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class g0 implements j0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0.d f3150a;
    public final m0.d b;

    public g0(u0.d dVar, m0.d dVar2) {
        this.f3150a = dVar;
        this.b = dVar2;
    }

    @Override // j0.l
    public final boolean a(Object obj, j0.j jVar) {
        return "android.resource".equals(((Uri) obj).getScheme());
    }

    @Override // j0.l
    public final l0.i0 b(Object obj, int i10, int i11, j0.j jVar) {
        l0.i0 i0VarC = this.f3150a.c((Uri) obj, jVar);
        if (i0VarC == null) {
            return null;
        }
        return u.a(this.b, (Drawable) ((u0.b) i0VarC).get(), i10, i11);
    }
}
