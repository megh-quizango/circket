package v8;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f3907j;
    public final v k;
    public final long l;

    public t(Runnable runnable, v vVar, long j10) {
        this.f3907j = runnable;
        this.k = vVar;
        this.l = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.k.m) {
            return;
        }
        long jA = g8.v.a(TimeUnit.MILLISECONDS);
        long j10 = this.l;
        if (j10 > jA) {
            try {
                Thread.sleep(j10 - jA);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                com.bumptech.glide.d.d0(e);
                return;
            }
        }
        if (this.k.m) {
            return;
        }
        this.f3907j.run();
    }
}
