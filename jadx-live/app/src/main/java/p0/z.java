package p0;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends f1.m {
    @Override // f1.m
    public final void c(Object obj, Object obj2) {
        a0 a0Var = (a0) obj;
        a0Var.getClass();
        ArrayDeque arrayDeque = a0.b;
        synchronized (arrayDeque) {
            arrayDeque.offer(a0Var);
        }
    }
}
