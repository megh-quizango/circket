package p3;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends h2 implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o3.l f2860j;
    public final h2 k;

    public u(o3.l lVar, h2 h2Var) {
        this.f2860j = lVar;
        this.k = h2Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        o3.l lVar = this.f2860j;
        return this.k.compare(lVar.apply(obj), lVar.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f2860j.equals(uVar.f2860j) && this.k.equals(uVar.k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2860j, this.k});
    }

    public final String toString() {
        return this.k + ".onResultOf(" + this.f2860j + ")";
    }
}
