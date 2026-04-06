package ja;

import ea.c2;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f2442a = new x("NO_THREAD_ELEMENTS");
    public static final i9.c b = new i9.c(3);
    public static final i9.c c = new i9.c(4);
    public static final i9.c d = new i9.c(5);

    public static final void a(i9.j jVar, Object obj) {
        if (obj == f2442a) {
            return;
        }
        if (!(obj instanceof c0)) {
            Object objFold = jVar.fold(null, c);
            kotlin.jvm.internal.s.e(objFold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((c2) objFold).restoreThreadContext(jVar, obj);
            return;
        }
        c0 c0Var = (c0) obj;
        c2[] c2VarArr = c0Var.c;
        int length = c2VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            c2 c2Var = c2VarArr[length];
            kotlin.jvm.internal.s.d(c2Var);
            c2Var.restoreThreadContext(jVar, c0Var.b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }

    public static final Object b(i9.j jVar) {
        Object objFold = jVar.fold(0, b);
        kotlin.jvm.internal.s.d(objFold);
        return objFold;
    }

    public static final Object c(i9.j jVar, Object obj) {
        if (obj == null) {
            obj = b(jVar);
        }
        return obj == 0 ? f2442a : obj instanceof Integer ? jVar.fold(new c0(jVar, ((Number) obj).intValue()), d) : ((c2) obj).updateThreadContext(jVar);
    }
}
