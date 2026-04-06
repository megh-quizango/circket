package g8;

import g8.v;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s implements i8.b, Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f2179j;
    public final v.a k;
    public Thread l;

    public s(Runnable runnable, v.a aVar) {
        this.f2179j = runnable;
        this.k = aVar;
    }

    @Override // i8.b
    public final void dispose() {
        if (this.l == Thread.currentThread()) {
            v.a aVar = this.k;
            if (aVar instanceof v8.l) {
                v8.l lVar = (v8.l) aVar;
                if (lVar.k) {
                    return;
                }
                lVar.k = true;
                lVar.f3902j.shutdown();
                return;
            }
        }
        this.k.dispose();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.l = Thread.currentThread();
        try {
            this.f2179j.run();
        } finally {
            dispose();
            this.l = null;
        }
    }
}
