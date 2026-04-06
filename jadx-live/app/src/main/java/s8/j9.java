package s8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j9 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.v f3365j;
    public final long k;
    public final TimeUnit l;

    public j9(long j10, TimeUnit timeUnit, g8.v vVar) {
        this.k = j10;
        this.l = timeUnit;
        this.f3365j = vVar;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        i9 i9Var = new i9(rVar);
        rVar.onSubscribe(i9Var);
        i8.b bVarD = this.f3365j.d(i9Var, this.k, this.l);
        while (!i9Var.compareAndSet(null, bVarD)) {
            if (i9Var.get() != null) {
                if (i9Var.get() == l8.c.f2560j) {
                    bVarD.dispose();
                    return;
                }
                return;
            }
        }
    }
}
