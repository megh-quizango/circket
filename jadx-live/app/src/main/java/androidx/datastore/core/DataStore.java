package androidx.datastore.core;

import ha.j;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface DataStore<T> {
    j getData();

    Object updateData(e eVar, i9.e<? super T> eVar2);
}
