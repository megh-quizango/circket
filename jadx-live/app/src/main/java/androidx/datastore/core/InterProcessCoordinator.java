package androidx.datastore.core;

import ha.j;
import i9.e;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterProcessCoordinator {
    j getUpdateNotifications();

    Object getVersion(e<? super Integer> eVar);

    Object incrementAndGetVersion(e<? super Integer> eVar);

    <T> Object lock(c cVar, e<? super T> eVar);

    <T> Object tryLock(s9.e eVar, e<? super T> eVar2);
}
