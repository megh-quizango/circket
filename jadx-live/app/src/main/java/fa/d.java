package fa;

import android.os.Handler;
import android.os.Looper;
import ea.f0;
import ea.g2;
import ea.k;
import ea.p0;
import ea.r0;
import ea.u1;
import i9.j;
import ja.p;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f2041j;
    public final String k;
    public final boolean l;
    public final d m;

    public d(Handler handler, String str, boolean z10) {
        super(null);
        this.f2041j = handler;
        this.k = str;
        this.l = z10;
        this.m = z10 ? this : new d(handler, str, true);
    }

    @Override // ea.y
    public final void dispatch(j jVar, Runnable runnable) {
        if (this.f2041j.post(runnable)) {
            return;
        }
        g(jVar, runnable);
    }

    @Override // ea.k0
    public final void e(long j10, k kVar) {
        c cVar = new c(kVar, this);
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f2041j.postDelayed(cVar, j10)) {
            kVar.q(new androidx.compose.runtime.k(8, this, cVar));
        } else {
            g(kVar.n, cVar);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f2041j == this.f2041j && dVar.l == this.l;
    }

    @Override // fa.e, ea.k0
    public final r0 f(long j10, g2 g2Var, j jVar) {
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f2041j.postDelayed(g2Var, j10)) {
            return new androidx.datastore.core.a(1, this, g2Var);
        }
        g(jVar, g2Var);
        return u1.f1968j;
    }

    public final void g(j jVar, Runnable runnable) {
        f0.k(jVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        la.d dVar = p0.f1961a;
        la.c.f2573j.dispatch(jVar, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f2041j) ^ (this.l ? 1231 : 1237);
    }

    @Override // ea.y
    public final boolean isDispatchNeeded(j jVar) {
        return (this.l && s.b(Looper.myLooper(), this.f2041j.getLooper())) ? false : true;
    }

    @Override // ea.r1, ea.y
    public final String toString() {
        d dVar;
        String str;
        la.d dVar2 = p0.f1961a;
        d dVar3 = p.f2435a;
        if (this == dVar3) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar3.m;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.k;
        if (string == null) {
            string = this.f2041j.toString();
        }
        return this.l ? androidx.compose.foundation.b.s(string, ".immediate") : string;
    }

    public /* synthetic */ d(Handler handler, String str, int i10, kotlin.jvm.internal.k kVar) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public d(Handler handler, String str) {
        this(handler, str, false);
    }
}
