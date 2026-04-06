package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p1 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Callable f3428j;

    public p1(Callable<? extends g8.p> callable) {
        this.f3428j = callable;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        try {
            Object objCall = this.f3428j.call();
            m8.i.b(objCall, "null ObservableSource supplied");
            ((g8.p) objCall).subscribe(rVar);
        } catch (Throwable th) {
            ea.f0.b0(th);
            l8.d.c(th, rVar);
        }
    }
}
