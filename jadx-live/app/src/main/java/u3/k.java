package u3;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class k {
    public static /* synthetic */ boolean a(Unsafe unsafe, p pVar, long j10, d dVar, d dVar2) {
        while (!unsafe.compareAndSwapObject(pVar, j10, dVar, dVar2)) {
            if (unsafe.getObject(pVar, j10) != dVar) {
                return false;
            }
        }
        return true;
    }
}
