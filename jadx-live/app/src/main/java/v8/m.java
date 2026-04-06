package v8;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f3903j;
    public final int k;
    public final boolean l;

    public m(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f3903j + '-' + incrementAndGet();
        Thread aVar = this.l ? new o0.a(str, runnable) : new Thread(runnable, str);
        aVar.setPriority(this.k);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return androidx.compose.foundation.b.w(new StringBuilder("RxThreadFactory["), this.f3903j, "]");
    }

    public m(String str, int i10) {
        this(str, i10, false);
    }

    public m(String str, int i10, boolean z10) {
        this.f3903j = str;
        this.k = i10;
        this.l = z10;
    }
}
