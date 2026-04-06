package androidx.datastore.core;

import d9.r0;
import i9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface StorageConnection<T> extends Closeable {
    InterProcessCoordinator getCoordinator();

    <R> Object readScope(f fVar, e<? super R> eVar);

    Object writeScope(s9.e eVar, e<? super r0> eVar2);
}
