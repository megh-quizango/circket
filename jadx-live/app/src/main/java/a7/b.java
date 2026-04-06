package a7;

import i9.e;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object listNotificationsForOutstanding$default(d dVar, List list, e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listNotificationsForOutstanding");
        }
        if ((i10 & 1) != 0) {
            list = null;
        }
        return dVar.listNotificationsForOutstanding(list, eVar);
    }

    public static /* synthetic */ Object markAsConsumed$default(d dVar, int i10, boolean z10, String str, boolean z11, e eVar, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markAsConsumed");
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        return dVar.markAsConsumed(i10, z10, str2, z11, eVar);
    }
}
