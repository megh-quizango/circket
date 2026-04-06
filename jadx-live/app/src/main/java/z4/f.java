package z4;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends e {
    private final s9.c create;
    private Object obj;

    public f(s9.c create) {
        s.g(create, "create");
        this.create = create;
    }

    @Override // z4.e
    public Object resolve(b provider) {
        s.g(provider, "provider");
        Object obj = this.obj;
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.create.invoke(provider);
        this.obj = objInvoke;
        return objInvoke;
    }
}
