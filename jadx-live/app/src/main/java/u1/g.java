package u1;

import android.content.Context;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Provider {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Provider f3749j;

    public g(Provider<Context> provider) {
        this.f3749j = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        String packageName = ((Context) this.f3749j.get()).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
