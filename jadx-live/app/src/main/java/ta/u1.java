package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u1 extends z0 {
    public static final u1 c;

    static {
        kotlin.jvm.internal.s.g(d9.n0.k, "<this>");
        c = new u1(v1.f3706a);
    }

    @Override // ta.a
    public final int e(Object obj) {
        short[] collectionSize = ((d9.p0) obj).f1831j;
        kotlin.jvm.internal.s.g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        t1 builder = (t1) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        short sDecodeShort = cVar.decodeInlineElement(this.b, i10).decodeShort();
        d9.m0 m0Var = d9.n0.k;
        builder.b(builder.d() + 1);
        short[] sArr = builder.f3701a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        sArr[i11] = sDecodeShort;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        short[] toBuilder = ((d9.p0) obj).f1831j;
        kotlin.jvm.internal.s.g(toBuilder, "$this$toBuilder");
        return new t1(toBuilder, null);
    }

    @Override // ta.z0
    public final Object l() {
        return new d9.p0(new short[0]);
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        short[] sArr = ((d9.p0) obj).f1831j;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            sa.f fVarEncodeInlineElement = encoder.encodeInlineElement(this.b, i11);
            short s10 = sArr[i11];
            d9.m0 m0Var = d9.n0.k;
            fVarEncodeInlineElement.encodeShort(s10);
        }
    }
}
