package ja;

import ea.g2;
import ea.h0;
import ea.k0;
import ea.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r extends ea.y implements k0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k0 f2437j;
    public final ea.y k;
    public final String l;

    /* JADX WARN: Multi-variable type inference failed */
    public r(ea.y yVar, String str) {
        k0 k0Var = yVar instanceof k0 ? (k0) yVar : null;
        this.f2437j = k0Var == null ? h0.f1944a : k0Var;
        this.k = yVar;
        this.l = str;
    }

    @Override // ea.y
    public final void dispatch(i9.j jVar, Runnable runnable) {
        this.k.dispatch(jVar, runnable);
    }

    @Override // ea.y
    public final void dispatchYield(i9.j jVar, Runnable runnable) {
        this.k.dispatchYield(jVar, runnable);
    }

    @Override // ea.k0
    public final void e(long j10, ea.k kVar) {
        this.f2437j.e(j10, kVar);
    }

    @Override // ea.k0
    public final r0 f(long j10, g2 g2Var, i9.j jVar) {
        return this.f2437j.f(j10, g2Var, jVar);
    }

    @Override // ea.y
    public final boolean isDispatchNeeded(i9.j jVar) {
        return this.k.isDispatchNeeded(jVar);
    }

    @Override // ea.y
    public final String toString() {
        return this.l;
    }
}
