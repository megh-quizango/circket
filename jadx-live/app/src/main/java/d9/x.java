package d9;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f1839j;
    public final Object k;
    public final Object l;

    public x(Object obj, Object obj2, Object obj3) {
        this.f1839j = obj;
        this.k = obj2;
        this.l = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return kotlin.jvm.internal.s.b(this.f1839j, xVar.f1839j) && kotlin.jvm.internal.s.b(this.k, xVar.k) && kotlin.jvm.internal.s.b(this.l, xVar.l);
    }

    public final int hashCode() {
        Object obj = this.f1839j;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.k;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.l;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f1839j + ", " + this.k + ", " + this.l + ')';
    }
}
