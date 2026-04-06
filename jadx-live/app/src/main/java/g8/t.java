package g8;

import ea.f0;
import g8.v;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements i8.b, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f2180j;
    public final v.a k;
    public volatile boolean l;

    public t(Runnable runnable, v.a aVar) {
        this.f2180j = runnable;
        this.k = aVar;
    }

    @Override // i8.b
    public final void dispose() {
        this.l = true;
        this.k.dispose();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.l) {
            return;
        }
        try {
            this.f2180j.run();
        } catch (Throwable th) {
            f0.b0(th);
            this.k.dispose();
            throw x8.h.d(th);
        }
    }
}
