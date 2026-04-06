package androidx.core.util;

import d9.r0;
import i9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableKt {
    public static final Runnable asRunnable(e<? super r0> eVar) {
        return new ContinuationRunnable(eVar);
    }
}
