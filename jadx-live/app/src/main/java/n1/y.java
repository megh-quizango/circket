package n1;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements k1.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f2693a;
    public final x b;
    public final a0 c;

    public y(Set set, x xVar, a0 a0Var) {
        this.f2693a = set;
        this.b = xVar;
        this.c = a0Var;
    }

    public final z a(String str, k1.c cVar, k1.h hVar) {
        Set set = this.f2693a;
        if (set.contains(cVar)) {
            return new z(this.b, str, cVar, hVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, set));
    }
}
