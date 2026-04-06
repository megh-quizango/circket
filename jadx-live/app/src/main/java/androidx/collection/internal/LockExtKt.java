package androidx.collection.internal;

import kotlin.jvm.internal.s;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LockExtKt {
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <T> T m27synchronized(Lock lock, a block) {
        T t2;
        s.g(lock, "<this>");
        s.g(block, "block");
        synchronized (lock) {
            t2 = (T) block.invoke();
        }
        return t2;
    }
}
