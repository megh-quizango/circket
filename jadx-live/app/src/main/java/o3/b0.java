package o3;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements a0, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient Object f2734j = new Object();
    public final a0 k;
    public volatile transient boolean l;
    public transient Object m;

    public b0(a0 a0Var) {
        this.k = a0Var;
    }

    @Override // o3.a0
    public final Object get() {
        if (!this.l) {
            synchronized (this.f2734j) {
                try {
                    if (!this.l) {
                        Object obj = this.k.get();
                        this.m = obj;
                        this.l = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.m;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.l) {
            obj = "<supplier that returned " + this.m + ">";
        } else {
            obj = this.k;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
