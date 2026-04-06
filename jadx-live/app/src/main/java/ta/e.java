package ta;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends q {
    public final d b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(pa.b element) {
        super(element);
        kotlin.jvm.internal.s.g(element, "element");
        this.b = new d(element.getDescriptor());
    }

    @Override // ta.a
    public final Object a() {
        return new ArrayList();
    }

    @Override // ta.a
    public final int b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.s.g(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // ta.a
    public final void c(int i10, Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.s.g(arrayList, "<this>");
        arrayList.ensureCapacity(i10);
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return this.b;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        kotlin.jvm.internal.s.g(null, "<this>");
        return new ArrayList((Collection) null);
    }

    @Override // ta.a
    public final Object j(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.s.g(arrayList, "<this>");
        return arrayList;
    }

    @Override // ta.p
    public final void k(int i10, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.s.g(arrayList, "<this>");
        arrayList.add(i10, obj2);
    }
}
