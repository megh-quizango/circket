package u1;

import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f3754j;
    public final Provider k;
    public final Provider l;
    public final Provider m;
    public final Provider n;

    public p(Provider<w1.a> provider, Provider<w1.a> provider2, Provider<a> provider3, Provider<r> provider4, Provider<String> provider5) {
        this.f3754j = provider;
        this.k = provider2;
        this.l = provider3;
        this.m = provider4;
        this.n = provider5;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new o((w1.a) this.f3754j.get(), (w1.a) this.k.get(), (a) this.l.get(), (r) this.m.get(), this.n);
    }
}
