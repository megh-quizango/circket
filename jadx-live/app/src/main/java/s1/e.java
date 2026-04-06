package s1;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f3170j;
    public final Provider k;
    public final Provider l;
    public final Provider m;

    public e(Provider<Context> provider, Provider<u1.d> provider2, Provider<t1.e> provider3, Provider<w1.a> provider4) {
        this.f3170j = provider;
        this.k = provider2;
        this.l = provider3;
        this.m = provider4;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        Context context = (Context) this.f3170j.get();
        u1.d dVar = (u1.d) this.k.get();
        t1.e eVar = (t1.e) this.l.get();
        return new t1.d(context, dVar, eVar);
    }
}
