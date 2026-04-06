package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends h0 {
    public static final g0 l = new g0("", 0);
    public static final g0 m = new g0("", 1);
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(Comparable comparable, int i10) {
        super(comparable);
        this.k = i10;
    }

    @Override // p3.h0
    /* JADX INFO: renamed from: a */
    public int compareTo(h0 h0Var) {
        switch (this.k) {
            case 0:
                return h0Var == this ? 0 : 1;
            case 1:
                return h0Var == this ? 0 : -1;
            default:
                return super.compareTo(h0Var);
        }
    }

    @Override // p3.h0
    public final void b(StringBuilder sb) {
        switch (this.k) {
            case 0:
                throw new AssertionError();
            case 1:
                sb.append("(-∞");
                return;
            default:
                sb.append('[');
                sb.append(this.f2842j);
                return;
        }
    }

    @Override // p3.h0
    public final void c(StringBuilder sb) {
        switch (this.k) {
            case 0:
                sb.append("+∞)");
                return;
            case 1:
                throw new AssertionError();
            default:
                sb.append(this.f2842j);
                sb.append(')');
                return;
        }
    }

    @Override // p3.h0, java.lang.Comparable
    public int compareTo(Object obj) {
        switch (this.k) {
            case 0:
                return ((h0) obj) == this ? 0 : 1;
            case 1:
                return ((h0) obj) == this ? 0 : -1;
            default:
                return super.compareTo(obj);
        }
    }

    @Override // p3.h0
    public Comparable d() {
        switch (this.k) {
            case 0:
                throw new IllegalStateException("range unbounded on this side");
            case 1:
                throw new IllegalStateException("range unbounded on this side");
            default:
                return super.d();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Comparable, java.lang.Object] */
    @Override // p3.h0
    public final boolean e(Comparable comparable) {
        switch (this.k) {
            case 0:
                break;
            case 1:
                break;
            default:
                i2 i2Var = i2.l;
                if (this.f2842j.compareTo(comparable) <= 0) {
                }
                break;
        }
        return true;
    }

    @Override // p3.h0
    public final int hashCode() {
        switch (this.k) {
            case 0:
                return System.identityHashCode(this);
            case 1:
                return System.identityHashCode(this);
            default:
                return this.f2842j.hashCode();
        }
    }

    public final String toString() {
        switch (this.k) {
            case 0:
                return "+∞";
            case 1:
                return "-∞";
            default:
                return "\\" + this.f2842j + "/";
        }
    }
}
