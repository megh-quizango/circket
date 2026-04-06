package o1;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f2729j;
    public final Provider k;
    public final Provider l;

    public j(Provider<Context> provider, Provider<w1.a> provider2, Provider<w1.a> provider3) {
        this.f2729j = provider;
        this.k = provider2;
        this.l = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new i((Context) this.f2729j.get(), (w1.a) this.k.get(), (w1.a) this.l.get());
    }
}
