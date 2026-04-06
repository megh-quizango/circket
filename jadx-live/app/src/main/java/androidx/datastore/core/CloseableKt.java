package androidx.datastore.core;

import d9.g;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class CloseableKt {
    public static final <T extends Closeable, R> R use(T t2, c block) throws Throwable {
        s.g(t2, "<this>");
        s.g(block, "block");
        try {
            R r10 = (R) block.invoke(t2);
            try {
                t2.close();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            if (th == null) {
                return r10;
            }
            throw th;
        } catch (Throwable th2) {
            try {
                t2.close();
            } catch (Throwable th3) {
                g.a(th2, th3);
            }
            throw th2;
        }
    }
}
