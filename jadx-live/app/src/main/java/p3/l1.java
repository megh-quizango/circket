package p3;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l1 extends z2 {
    public final /* synthetic */ o3.l k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(Iterator it, o3.l lVar) {
        super(it);
        this.k = lVar;
    }

    @Override // p3.z2
    public final Object a(Object obj) {
        return this.k.apply(obj);
    }
}
