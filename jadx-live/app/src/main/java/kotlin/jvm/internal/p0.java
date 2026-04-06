package kotlin.jvm.internal;

import androidx.compose.runtime.internal.ComposableLambda;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class p0 {
    public static Collection a(Object obj) {
        if ((obj instanceof t9.a) && !(obj instanceof t9.b)) {
            g(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            s.m(e, p0.class.getName());
            throw e;
        }
    }

    public static List b(List list) {
        if (!(list instanceof t9.a) || (list instanceof t9.c)) {
            return list;
        }
        g(list, "kotlin.collections.MutableList");
        throw null;
    }

    public static Map c(Object obj) {
        if ((obj instanceof t9.a) && !(obj instanceof t9.e)) {
            g(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            s.m(e, p0.class.getName());
            throw e;
        }
    }

    public static void d(int i10, Object obj) {
        if (obj == null || e(i10, obj)) {
            return;
        }
        g(obj, "kotlin.jvm.functions.Function" + i10);
        throw null;
    }

    public static boolean e(int i10, Object obj) {
        int arity;
        if (obj instanceof d9.h) {
            if (obj instanceof n) {
                arity = ((n) obj).getArity();
            } else if (obj instanceof s9.a) {
                arity = 0;
            } else if (obj instanceof s9.c) {
                arity = 1;
            } else if (obj instanceof s9.e) {
                arity = 2;
            } else if (obj instanceof s9.f) {
                arity = 3;
            } else if (obj instanceof s9.g) {
                arity = 4;
            } else if (obj instanceof s9.h) {
                arity = 5;
            } else if (obj instanceof s9.i) {
                arity = 6;
            } else if (obj instanceof s9.j) {
                arity = 7;
            } else {
                boolean z10 = obj instanceof ComposableLambda;
                arity = z10 ? 8 : z10 ? 9 : z10 ? 10 : z10 ? 11 : z10 ? 13 : z10 ? 14 : z10 ? 15 : z10 ? 16 : z10 ? 17 : z10 ? 18 : z10 ? 19 : z10 ? 20 : z10 ? 21 : -1;
            }
            if (arity == i10) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(Object obj) {
        if (obj instanceof Map.Entry) {
            return !(obj instanceof t9.a) || (obj instanceof t9.d);
        }
        return false;
    }

    public static void g(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(androidx.compose.foundation.b.t(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        s.m(classCastException, p0.class.getName());
        throw classCastException;
    }
}
