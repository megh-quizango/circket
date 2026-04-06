package o0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import u3.z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements ThreadFactory {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f2721j;
    public final String k;
    public final boolean m;
    public final AtomicInteger n = new AtomicInteger();
    public final d l = d.f2722a;

    public c(b bVar, String str, boolean z10) {
        this.f2721j = bVar;
        this.k = str;
        this.m = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        z zVar = new z(1, this, runnable);
        this.f2721j.getClass();
        a aVar = new a(zVar);
        aVar.setName("glide-" + this.k + "-thread-" + this.n.getAndIncrement());
        return aVar;
    }
}
