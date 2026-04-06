package o3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements a0 {
    public static final androidx.media3.exoplayer.analytics.x m = new androidx.media3.exoplayer.analytics.x(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2735j = new Object();
    public volatile a0 k;
    public Object l;

    public c0(a0 a0Var) {
        this.k = a0Var;
    }

    @Override // o3.a0
    public final Object get() {
        a0 a0Var = this.k;
        androidx.media3.exoplayer.analytics.x xVar = m;
        if (a0Var != xVar) {
            synchronized (this.f2735j) {
                try {
                    if (this.k != xVar) {
                        Object obj = this.k.get();
                        this.l = obj;
                        this.k = xVar;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.l;
    }

    public final String toString() {
        Object obj = this.k;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == m) {
            obj = "<supplier that returned " + this.l + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
