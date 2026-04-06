package ta;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends p {
    public final z9.c b;
    public final c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(z9.c kClass, pa.b eSerializer) {
        super(eSerializer, null);
        kotlin.jvm.internal.s.g(kClass, "kClass");
        kotlin.jvm.internal.s.g(eSerializer, "eSerializer");
        this.b = kClass;
        this.c = new c(eSerializer.getDescriptor());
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

    @Override // ta.a
    public final Iterator d(Object obj) {
        Object[] objArr = (Object[]) obj;
        kotlin.jvm.internal.s.g(objArr, "<this>");
        return kotlin.jvm.internal.s.l(objArr);
    }

    @Override // ta.a
    public final int e(Object obj) {
        Object[] objArr = (Object[]) obj;
        kotlin.jvm.internal.s.g(objArr, "<this>");
        return objArr.length;
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return this.c;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        kotlin.jvm.internal.s.g(null, "<this>");
        e9.t.d(null);
        throw null;
    }

    @Override // ta.a
    public final Object j(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.s.g(arrayList, "<this>");
        z9.c eClass = this.b;
        kotlin.jvm.internal.s.g(eClass, "eClass");
        Object objNewInstance = Array.newInstance((Class<?>) pa.e.C(eClass), arrayList.size());
        kotlin.jvm.internal.s.e(objNewInstance, "null cannot be cast to non-null type kotlin.Array<E of kotlinx.serialization.internal.PlatformKt.toNativeArrayImpl>");
        Object[] array = arrayList.toArray((Object[]) objNewInstance);
        kotlin.jvm.internal.s.f(array, "toArray(...)");
        return array;
    }

    @Override // ta.p
    public final void k(int i10, Object obj, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        kotlin.jvm.internal.s.g(arrayList, "<this>");
        arrayList.add(i10, obj2);
    }
}
