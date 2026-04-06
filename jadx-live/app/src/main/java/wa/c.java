package wa;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends IllegalArgumentException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String msg) {
        super(msg);
        s.g(msg, "msg");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(z9.c baseClass, z9.c concreteClass) {
        this("Serializer for " + concreteClass + " already registered in the scope of " + baseClass);
        s.g(baseClass, "baseClass");
        s.g(concreteClass, "concreteClass");
    }
}
