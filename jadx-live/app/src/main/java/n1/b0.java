package n1;

import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f2668j;
    public final Provider k;
    public final Provider l;
    public final Provider m;
    public final Provider n;

    public b0(Provider<w1.a> provider, Provider<w1.a> provider2, Provider<s1.c> provider3, Provider<t1.j> provider4, Provider<t1.l> provider5) {
        this.f2668j = provider;
        this.k = provider2;
        this.l = provider3;
        this.m = provider4;
        this.n = provider5;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new a0((w1.a) this.f2668j.get(), (w1.a) this.k.get(), (s1.c) this.l.get(), (t1.j) this.m.get(), (t1.l) this.n.get());
    }
}
