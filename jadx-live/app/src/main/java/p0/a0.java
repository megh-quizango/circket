package p0;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 {
    public static final ArrayDeque b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2780a;

    static {
        char[] cArr = f1.q.f1996a;
        b = new ArrayDeque(0);
    }

    public static a0 a(Object obj) {
        a0 a0Var;
        ArrayDeque arrayDeque = b;
        synchronized (arrayDeque) {
            a0Var = (a0) arrayDeque.poll();
        }
        if (a0Var == null) {
            a0Var = new a0();
        }
        a0Var.f2780a = obj;
        return a0Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a0) && this.f2780a.equals(((a0) obj).f2780a);
    }

    public final int hashCode() {
        return this.f2780a.hashCode();
    }
}
