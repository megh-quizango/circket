package o3;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements o, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f2743j;

    public p(List list) {
        this.f2743j = list;
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        int i10 = 0;
        while (true) {
            List list = this.f2743j;
            if (i10 >= list.size()) {
                return true;
            }
            if (!((o) list.get(i10)).apply(obj)) {
                return false;
            }
            i10++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return this.f2743j.equals(((p) obj).f2743j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2743j.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z10 = true;
        for (Object obj : this.f2743j) {
            if (!z10) {
                sb.append(',');
            }
            sb.append(obj);
            z10 = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
