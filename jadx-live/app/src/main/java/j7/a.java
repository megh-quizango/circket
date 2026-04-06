package j7;

import i9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static /* synthetic */ Object processNotification$default(b bVar, a7.c cVar, int i10, e eVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processNotification");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return bVar.processNotification(cVar, i10, eVar);
    }
}
