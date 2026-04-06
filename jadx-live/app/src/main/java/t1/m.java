package t1;

import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f3657j;
    public final Provider k;
    public final Provider l;
    public final Provider m;

    public m(Provider<Executor> provider, Provider<u1.d> provider2, Provider<n> provider3, Provider<v1.c> provider4) {
        this.f3657j = provider;
        this.k = provider2;
        this.l = provider3;
        this.m = provider4;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new l((Executor) this.f3657j.get(), (u1.d) this.k.get(), (n) this.l.get(), (v1.c) this.m.get());
    }
}
