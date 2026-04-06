package v8;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3896a;
    public final d[] b;
    public long c;

    public c(int i10, ThreadFactory threadFactory) {
        this.f3896a = i10;
        this.b = new d[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.b[i11] = new d(threadFactory);
        }
    }

    public final d a() {
        int i10 = this.f3896a;
        if (i10 == 0) {
            return e.g;
        }
        long j10 = this.c;
        this.c = 1 + j10;
        return this.b[(int) (j10 % ((long) i10))];
    }
}
