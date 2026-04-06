package ta;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q extends p {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(pa.b element) {
        super(element, null);
        kotlin.jvm.internal.s.g(element, "element");
    }

    @Override // ta.a
    public final Iterator d(Object obj) {
        Collection collection = (Collection) obj;
        kotlin.jvm.internal.s.g(collection, "<this>");
        return collection.iterator();
    }

    @Override // ta.a
    public final int e(Object obj) {
        Collection collection = (Collection) obj;
        kotlin.jvm.internal.s.g(collection, "<this>");
        return collection.size();
    }
}
