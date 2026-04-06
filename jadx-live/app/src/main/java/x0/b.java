package x0;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import j0.j;
import l0.i0;
import s0.d0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f3974a;

    public b(@NonNull Context context) {
        this(context.getResources());
    }

    @Override // x0.e
    public final i0 a(i0 i0Var, j jVar) {
        if (i0Var == null) {
            return null;
        }
        return new d0(this.f3974a, i0Var);
    }

    @Deprecated
    public b(@NonNull Resources resources, m0.d dVar) {
        this(resources);
    }

    public b(@NonNull Resources resources) {
        f1.h.c(resources, "Argument must not be null");
        this.f3974a = resources;
    }
}
