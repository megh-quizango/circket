package s0;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class a implements j0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0.l f3139a;
    public final Resources b;

    public a(Context context, j0.l lVar) {
        this(context.getResources(), lVar);
    }

    @Override // j0.l
    public final boolean a(Object obj, j0.j jVar) {
        return this.f3139a.a(obj, jVar);
    }

    @Override // j0.l
    public final l0.i0 b(Object obj, int i10, int i11, j0.j jVar) {
        l0.i0 i0VarB = this.f3139a.b(obj, i10, i11, jVar);
        if (i0VarB == null) {
            return null;
        }
        return new d0(this.b, i0VarB);
    }

    @Deprecated
    public a(Resources resources, m0.d dVar, j0.l lVar) {
        this(resources, lVar);
    }

    public a(@NonNull Resources resources, @NonNull j0.l lVar) {
        f1.h.c(resources, "Argument must not be null");
        this.b = resources;
        f1.h.c(lVar, "Argument must not be null");
        this.f3139a = lVar;
    }
}
