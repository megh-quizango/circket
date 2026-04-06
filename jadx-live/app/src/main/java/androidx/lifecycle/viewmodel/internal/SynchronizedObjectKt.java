package androidx.lifecycle.viewmodel.internal;

import kotlin.jvm.internal.s;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class SynchronizedObjectKt {
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <T> T m7158synchronized(SynchronizedObject lock, a action) {
        T t2;
        s.g(lock, "lock");
        s.g(action, "action");
        synchronized (lock) {
            t2 = (T) action.invoke();
        }
        return t2;
    }
}
