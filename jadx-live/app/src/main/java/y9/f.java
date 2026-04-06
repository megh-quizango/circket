package y9;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends d implements c {
    public static final a n = new a(null);
    public static final f o = new f(1, 0);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(k kVar) {
        }
    }

    public f(int i10, int i11) {
        super(i10, i11, 1);
    }

    public final boolean b(int i10) {
        return this.f4030j <= i10 && i10 <= this.k;
    }

    @Override // y9.d
    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        return this.f4030j == fVar.f4030j && this.k == fVar.k;
    }

    @Override // y9.c
    public final Comparable getEndInclusive() {
        return Integer.valueOf(this.k);
    }

    @Override // y9.c
    public final Comparable getStart() {
        return Integer.valueOf(this.f4030j);
    }

    @Override // y9.d
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f4030j * 31) + this.k;
    }

    @Override // y9.d
    public final boolean isEmpty() {
        return this.f4030j > this.k;
    }

    @Override // y9.d
    public final String toString() {
        return this.f4030j + ".." + this.k;
    }
}
