package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends z0 {
    public static final o1 c;

    static {
        kotlin.jvm.internal.s.g(d9.e0.k, "<this>");
        c = new o1(p1.f3693a);
    }

    @Override // ta.a
    public final int e(Object obj) {
        int[] collectionSize = ((d9.g0) obj).f1822j;
        kotlin.jvm.internal.s.g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        n1 builder = (n1) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        int iDecodeInt = cVar.decodeInlineElement(this.b, i10).decodeInt();
        d9.d0 d0Var = d9.e0.k;
        builder.b(builder.d() + 1);
        int[] iArr = builder.f3688a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        iArr[i11] = iDecodeInt;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        int[] toBuilder = ((d9.g0) obj).f1822j;
        kotlin.jvm.internal.s.g(toBuilder, "$this$toBuilder");
        return new n1(toBuilder, null);
    }

    @Override // ta.z0
    public final Object l() {
        return new d9.g0(new int[0]);
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        int[] iArr = ((d9.g0) obj).f1822j;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            sa.f fVarEncodeInlineElement = encoder.encodeInlineElement(this.b, i11);
            int i12 = iArr[i11];
            d9.d0 d0Var = d9.e0.k;
            fVarEncodeInlineElement.encodeInt(i12);
        }
    }
}
