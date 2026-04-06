package z4;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements a {
    private final List<e> registrations = new ArrayList();

    @Override // z4.a
    public d build() {
        return new d(this.registrations);
    }

    @Override // z4.a
    public <T> e register(Class<T> c) {
        s.g(c, "c");
        g gVar = new g(c);
        this.registrations.add(gVar);
        return gVar;
    }

    @Override // z4.a
    public <T> e register(s9.c create) {
        s.g(create, "create");
        f fVar = new f(create);
        this.registrations.add(fVar);
        return fVar;
    }

    @Override // z4.a
    public <T> e register(T t2) {
        h hVar = new h(t2);
        this.registrations.add(hVar);
        return hVar;
    }

    public final <T> e register() {
        s.n();
        throw null;
    }
}
