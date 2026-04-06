package androidx.lifecycle;

import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface LiveDataScope<T> {
    Object emit(T t2, i9.e<? super r0> eVar);

    Object emitSource(LiveData<T> liveData, i9.e<? super ea.r0> eVar);

    T getLatestValue();
}
