package p3;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s2 extends h2 implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h2 f2858j;

    public s2(h2 h2Var) {
        this.f2858j = h2Var;
    }

    @Override // p3.h2
    public final h2 a() {
        return this.f2858j;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f2858j.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s2) {
            return this.f2858j.equals(((s2) obj).f2858j);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f2858j.hashCode();
    }

    public final String toString() {
        return this.f2858j + ".reverse()";
    }
}
