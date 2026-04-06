package n1;

import java.io.Closeable;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements Closeable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Provider f2685j;
    public com.bumptech.glide.load.data.i k;
    public Provider l;
    public u1.s m;
    public Provider n;
    public Provider o;
    public s1.e p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public s1.b f2686q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public t1.k f2687r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Provider f2688s;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((u1.o) ((u1.d) this.o.get())).close();
    }
}
