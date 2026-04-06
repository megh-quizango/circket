package la;

import ea.z0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class g extends z0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f2575j;

    public g() {
        this(0, 0, 0L, null, 15, null);
    }

    public void close() throws InterruptedException {
        this.f2575j.close();
    }

    @Override // ea.y
    public final void dispatch(i9.j jVar, Runnable runnable) {
        a.c(this.f2575j, runnable, 6);
    }

    @Override // ea.y
    public final void dispatchYield(i9.j jVar, Runnable runnable) {
        a.c(this.f2575j, runnable, 2);
    }

    public /* synthetic */ g(int i10, int i11, long j10, String str, int i12, kotlin.jvm.internal.k kVar) {
        this((i12 & 1) != 0 ? k.c : i10, (i12 & 2) != 0 ? k.d : i11, (i12 & 4) != 0 ? k.e : j10, (i12 & 8) != 0 ? "CoroutineScheduler" : str);
    }

    public g(int i10, int i11, long j10, String str) {
        this.f2575j = new a(i10, i11, j10, str);
    }
}
