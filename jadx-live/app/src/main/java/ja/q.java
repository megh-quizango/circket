package ja;

import ea.g2;
import ea.k0;
import ea.r0;
import ea.r1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends r1 implements k0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Throwable f2436j;
    public final String k;

    public /* synthetic */ q(Throwable th, String str, int i10, kotlin.jvm.internal.k kVar) {
        this(th, (i10 & 2) != 0 ? null : str);
    }

    @Override // ea.y
    public final void dispatch(i9.j jVar, Runnable runnable) {
        g();
        throw null;
    }

    @Override // ea.k0
    public final void e(long j10, ea.k kVar) {
        g();
        throw null;
    }

    @Override // ea.k0
    public final r0 f(long j10, g2 g2Var, i9.j jVar) {
        g();
        throw null;
    }

    public final void g() {
        String strConcat;
        Throwable th = this.f2436j;
        if (th == null) {
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        }
        String str = this.k;
        if (str == null || (strConcat = ". ".concat(str)) == null) {
            strConcat = "";
        }
        throw new IllegalStateException("Module with the Main dispatcher had failed to initialize".concat(strConcat), th);
    }

    @Override // ea.y
    public final boolean isDispatchNeeded(i9.j jVar) {
        g();
        throw null;
    }

    @Override // ea.r1, ea.y
    public final ea.y limitedParallelism(int i10, String str) {
        g();
        throw null;
    }

    @Override // ea.r1, ea.y
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dispatchers.Main[missing");
        Throwable th = this.f2436j;
        if (th != null) {
            str = ", cause=" + th;
        } else {
            str = "";
        }
        return androidx.compose.foundation.b.n(']', str, sb);
    }

    public q(Throwable th, String str) {
        this.f2436j = th;
        this.k = str;
    }
}
