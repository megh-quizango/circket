package u1;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f3757j;
    public final Provider k;
    public final Provider l;

    public s(Provider<Context> provider, Provider<String> provider2, Provider<Integer> provider3) {
        this.f3757j = provider;
        this.k = provider2;
        this.l = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new r((Context) this.f3757j.get(), (String) this.k.get(), ((Integer) this.l.get()).intValue());
    }
}
