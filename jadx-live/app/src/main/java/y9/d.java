package y9;

import ea.f0;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class d implements Iterable, t9.a {
    public static final a m = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4030j;
    public final int k;
    public final int l;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public a(k kVar) {
        }
    }

    public d(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f4030j = i10;
        this.k = f0.z(i10, i11, i12);
        this.l = i12;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final e iterator() {
        return new e(this.f4030j, this.k, this.l);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return this.f4030j == dVar.f4030j && this.k == dVar.k && this.l == dVar.l;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f4030j * 31) + this.k) * 31) + this.l;
    }

    public boolean isEmpty() {
        int i10 = this.l;
        int i11 = this.k;
        int i12 = this.f4030j;
        return i10 > 0 ? i12 > i11 : i12 < i11;
    }

    public String toString() {
        StringBuilder sb;
        int i10 = this.k;
        int i11 = this.f4030j;
        int i12 = this.l;
        if (i12 > 0) {
            sb = new StringBuilder();
            sb.append(i11);
            sb.append("..");
            sb.append(i10);
            sb.append(" step ");
            sb.append(i12);
        } else {
            sb = new StringBuilder();
            sb.append(i11);
            sb.append(" downTo ");
            sb.append(i10);
            sb.append(" step ");
            sb.append(-i12);
        }
        return sb.toString();
    }
}
