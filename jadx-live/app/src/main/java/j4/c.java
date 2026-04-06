package j4;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2414a;
    public final b b = new b(this);
    public long c;
    public long d;
    public final boolean e;
    public long f;

    public c(long j10, long j11, boolean z10) {
        this.c = j10;
        this.f2414a = j11;
        this.e = z10;
    }

    public abstract void a();

    public final void b() {
        long j10 = this.d;
        if (j10 > 0) {
            this.c = j10;
            this.f = SystemClock.elapsedRealtime() + this.c;
            b bVar = this.b;
            bVar.sendMessage(bVar.obtainMessage(1));
            this.d = 0L;
        }
    }
}
