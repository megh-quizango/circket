package d9;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f1832j;
    public final Object k;

    public q(Object obj, Object obj2) {
        this.f1832j = obj;
        this.k = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.s.b(this.f1832j, qVar.f1832j) && kotlin.jvm.internal.s.b(this.k, qVar.k);
    }

    public final int hashCode() {
        Object obj = this.f1832j;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.k;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f1832j + ", " + this.k + ')';
    }
}
