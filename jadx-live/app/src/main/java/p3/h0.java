package p3;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h0 implements Comparable, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2842j;

    public h0(Comparable comparable) {
        this.f2842j = comparable;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Comparable, java.lang.Object] */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(h0 h0Var) {
        if (h0Var == g0.m) {
            return 1;
        }
        if (h0Var == g0.l) {
            return -1;
        }
        Object obj = h0Var.f2842j;
        i2 i2Var = i2.l;
        int iCompareTo = this.f2842j.compareTo(obj);
        return iCompareTo != 0 ? iCompareTo : Boolean.compare(false, false);
    }

    public abstract void b(StringBuilder sb);

    public abstract void c(StringBuilder sb);

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Comparable, java.lang.Object] */
    public Comparable d() {
        return this.f2842j;
    }

    public abstract boolean e(Comparable comparable);

    public final boolean equals(Object obj) {
        if (obj instanceof h0) {
            try {
                if (compareTo((h0) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();
}
