package ta;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends m0 {
    public final f0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(pa.b kSerializer, pa.b vSerializer) {
        super(kSerializer, vSerializer, null);
        kotlin.jvm.internal.s.g(kSerializer, "kSerializer");
        kotlin.jvm.internal.s.g(vSerializer, "vSerializer");
        this.c = new f0(kSerializer.getDescriptor(), vSerializer.getDescriptor());
    }

    @Override // ta.a
    public final Object a() {
        return new LinkedHashMap();
    }

    @Override // ta.a
    public final int b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        kotlin.jvm.internal.s.g(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    @Override // ta.a
    public final void c(int i10, Object obj) {
        kotlin.jvm.internal.s.g((LinkedHashMap) obj, "<this>");
    }

    @Override // ta.a
    public final Iterator d(Object obj) {
        Map map = (Map) obj;
        kotlin.jvm.internal.s.g(map, "<this>");
        return map.entrySet().iterator();
    }

    @Override // ta.a
    public final int e(Object obj) {
        Map map = (Map) obj;
        kotlin.jvm.internal.s.g(map, "<this>");
        return map.size();
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return this.c;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        kotlin.jvm.internal.s.g(null, "<this>");
        return new LinkedHashMap((Map) null);
    }

    @Override // ta.a
    public final Object j(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        kotlin.jvm.internal.s.g(linkedHashMap, "<this>");
        return linkedHashMap;
    }
}
