package i9;

import java.io.Serializable;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements j, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f2337j;
    public final h k;

    public d(j left, h element) {
        s.g(left, "left");
        s.g(element, "element");
        this.f2337j = left;
        this.k = element;
    }

    public final boolean equals(Object obj) {
        boolean zB;
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            int i10 = 2;
            d dVar2 = dVar;
            int i11 = 2;
            while (true) {
                j jVar = dVar2.f2337j;
                dVar2 = jVar instanceof d ? (d) jVar : null;
                if (dVar2 == null) {
                    break;
                }
                i11++;
            }
            d dVar3 = this;
            while (true) {
                j jVar2 = dVar3.f2337j;
                dVar3 = jVar2 instanceof d ? (d) jVar2 : null;
                if (dVar3 == null) {
                    break;
                }
                i10++;
            }
            if (i11 == i10) {
                d dVar4 = this;
                while (true) {
                    h hVar = dVar4.k;
                    if (!s.b(dVar.get(hVar.getKey()), hVar)) {
                        zB = false;
                        break;
                    }
                    j jVar3 = dVar4.f2337j;
                    if (!(jVar3 instanceof d)) {
                        h hVar2 = (h) jVar3;
                        zB = s.b(dVar.get(hVar2.getKey()), hVar2);
                        break;
                    }
                    dVar4 = (d) jVar3;
                }
                if (zB) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // i9.j
    public final Object fold(Object obj, s9.e operation) {
        s.g(operation, "operation");
        return operation.invoke(this.f2337j.fold(obj, operation), this.k);
    }

    @Override // i9.j
    public final h get(i key) {
        s.g(key, "key");
        d dVar = this;
        while (true) {
            h hVar = dVar.k.get(key);
            if (hVar != null) {
                return hVar;
            }
            j jVar = dVar.f2337j;
            if (!(jVar instanceof d)) {
                return jVar.get(key);
            }
            dVar = (d) jVar;
        }
    }

    public final int hashCode() {
        return this.k.hashCode() + this.f2337j.hashCode();
    }

    @Override // i9.j
    public final j minusKey(i key) {
        s.g(key, "key");
        h hVar = this.k;
        h hVar2 = hVar.get(key);
        j jVar = this.f2337j;
        if (hVar2 != null) {
            return jVar;
        }
        j jVarMinusKey = jVar.minusKey(key);
        return jVarMinusKey == jVar ? this : jVarMinusKey == k.f2339j ? hVar : new d(jVarMinusKey, hVar);
    }

    @Override // i9.j
    public final j plus(j context) {
        s.g(context, "context");
        return context == k.f2339j ? this : (j) context.fold(this, new c(1));
    }

    public final String toString() {
        return androidx.compose.foundation.b.n(']', (String) fold("", new c(0)), new StringBuilder("["));
    }
}
