package z4;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    private final Set<Class<?>> services = new LinkedHashSet();

    public final Set<Class<?>> getServices() {
        return this.services;
    }

    public final <TService> e provides(Class<TService> c) {
        s.g(c, "c");
        this.services.add(c);
        return this;
    }

    public abstract Object resolve(b bVar);

    public final <TService> e provides() {
        s.n();
        throw null;
    }
}
