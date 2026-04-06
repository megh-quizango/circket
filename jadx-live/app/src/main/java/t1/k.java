package t1;

import android.content.Context;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f3653j;
    public final Provider k;
    public final Provider l;
    public final Provider m;
    public final Provider n;
    public final Provider o;
    public final Provider p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Provider f3654q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Provider f3655r;

    public k(Provider<Context> provider, Provider<o1.e> provider2, Provider<u1.d> provider3, Provider<n> provider4, Provider<Executor> provider5, Provider<v1.c> provider6, Provider<w1.a> provider7, Provider<w1.a> provider8, Provider<u1.c> provider9) {
        this.f3653j = provider;
        this.k = provider2;
        this.l = provider3;
        this.m = provider4;
        this.n = provider5;
        this.o = provider6;
        this.p = provider7;
        this.f3654q = provider8;
        this.f3655r = provider9;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new j((Context) this.f3653j.get(), (o1.e) this.k.get(), (u1.d) this.l.get(), (n) this.m.get(), (Executor) this.n.get(), (v1.c) this.o.get(), (w1.a) this.p.get(), (w1.a) this.f3654q.get(), (u1.c) this.f3655r.get());
    }
}
