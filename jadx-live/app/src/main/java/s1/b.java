package s1;

import java.util.concurrent.Executor;
import javax.inject.Provider;
import t1.n;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f3168j;
    public final Provider k;
    public final Provider l;
    public final Provider m;
    public final Provider n;

    public b(Provider<Executor> provider, Provider<o1.e> provider2, Provider<n> provider3, Provider<u1.d> provider4, Provider<v1.c> provider5) {
        this.f3168j = provider;
        this.k = provider2;
        this.l = provider3;
        this.m = provider4;
        this.n = provider5;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new a((Executor) this.f3168j.get(), (o1.e) this.k.get(), (n) this.l.get(), (u1.d) this.m.get(), (v1.c) this.n.get());
    }
}
