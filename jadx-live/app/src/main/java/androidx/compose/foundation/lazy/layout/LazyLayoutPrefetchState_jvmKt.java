package androidx.compose.foundation.lazy.layout;

import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutPrefetchState_jvmKt {
    public static final long measureNanoTime(a aVar) {
        long jNanoTime = System.nanoTime();
        aVar.invoke();
        return System.nanoTime() - jNanoTime;
    }
}
