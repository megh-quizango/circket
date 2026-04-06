package androidx.datastore.core;

import kotlin.jvm.internal.s;
import na.b;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class MutexUtilsKt {
    public static final <R> R withTryLock(na.a aVar, Object obj, c block) {
        s.g(aVar, "<this>");
        s.g(block, "block");
        b bVar = (b) aVar;
        boolean zE = bVar.e(obj);
        try {
            return (R) block.invoke(Boolean.valueOf(zE));
        } finally {
            if (zE) {
                bVar.f(obj);
            }
        }
    }

    public static /* synthetic */ Object withTryLock$default(na.a aVar, Object obj, c block, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        s.g(aVar, "<this>");
        s.g(block, "block");
        b bVar = (b) aVar;
        boolean zE = bVar.e(obj);
        try {
            return block.invoke(Boolean.valueOf(zE));
        } finally {
            if (zE) {
                bVar.f(obj);
            }
        }
    }
}
