package o1;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f2731j;
    public final Provider k;

    public l(Provider<Context> provider, Provider<i> provider2) {
        this.f2731j = provider;
        this.k = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return new k((Context) this.f2731j.get(), (i) this.k.get());
    }
}
