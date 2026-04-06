package androidx.datastore.core;

import d9.r0;
import i9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface DataMigration<T> {
    Object cleanUp(e<? super r0> eVar);

    Object migrate(T t2, e<? super T> eVar);

    Object shouldMigrate(T t2, e<? super Boolean> eVar);
}
