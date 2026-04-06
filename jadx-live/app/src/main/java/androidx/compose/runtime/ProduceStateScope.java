package androidx.compose.runtime;

import ea.c0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface ProduceStateScope<T> extends MutableState<T>, c0 {
    Object awaitDispose(s9.a aVar, i9.e<?> eVar);

    @Override // ea.c0
    /* synthetic */ i9.j getCoroutineContext();
}
