package l5;

import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface f {
    Object awaitInitialized(i9.e<? super r0> eVar);

    <T extends g> boolean containsInstanceOf(z9.c cVar);

    void enqueue(g gVar, boolean z10);

    Object enqueueAndWait(g gVar, boolean z10, i9.e<? super Boolean> eVar);

    void forceExecuteOperations();
}
