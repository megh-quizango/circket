package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r1 extends z0 {
    public static final r1 c;

    static {
        kotlin.jvm.internal.s.g(d9.i0.k, "<this>");
        c = new r1(s1.f3699a);
    }

    @Override // ta.a
    public final int e(Object obj) {
        long[] collectionSize = ((d9.k0) obj).f1826j;
        kotlin.jvm.internal.s.g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        q1 builder = (q1) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        long jDecodeLong = cVar.decodeInlineElement(this.b, i10).decodeLong();
        d9.h0 h0Var = d9.i0.k;
        builder.b(builder.d() + 1);
        long[] jArr = builder.f3695a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        jArr[i11] = jDecodeLong;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        long[] toBuilder = ((d9.k0) obj).f1826j;
        kotlin.jvm.internal.s.g(toBuilder, "$this$toBuilder");
        return new q1(toBuilder, null);
    }

    @Override // ta.z0
    public final Object l() {
        return new d9.k0(new long[0]);
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        long[] jArr = ((d9.k0) obj).f1826j;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            sa.f fVarEncodeInlineElement = encoder.encodeInlineElement(this.b, i11);
            long j10 = jArr[i11];
            d9.h0 h0Var = d9.i0.k;
            fVarEncodeInlineElement.encodeLong(j10);
        }
    }
}
