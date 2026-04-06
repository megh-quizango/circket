package l0;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0.g f2489a;
    public final boolean b;
    public i0 c;

    public c(j0.g gVar, c0 c0Var, ReferenceQueue referenceQueue, boolean z10) {
        i0 i0Var;
        super(c0Var, referenceQueue);
        f1.h.c(gVar, "Argument must not be null");
        this.f2489a = gVar;
        if (c0Var.f2490j && z10) {
            i0Var = c0Var.l;
            f1.h.c(i0Var, "Argument must not be null");
        } else {
            i0Var = null;
        }
        this.c = i0Var;
        this.b = c0Var.f2490j;
    }
}
