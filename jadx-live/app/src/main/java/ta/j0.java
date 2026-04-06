package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends z0 {
    public static final j0 c = new j0(k0.f3682a);

    @Override // ta.a
    public final int e(Object obj) {
        long[] jArr = (long[]) obj;
        kotlin.jvm.internal.s.g(jArr, "<this>");
        return jArr.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        i0 builder = (i0) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        long jDecodeLongElement = cVar.decodeLongElement(this.b, i10);
        builder.b(builder.d() + 1);
        long[] jArr = builder.f3678a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        jArr[i11] = jDecodeLongElement;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        long[] jArr = (long[]) obj;
        kotlin.jvm.internal.s.g(jArr, "<this>");
        return new i0(jArr);
    }

    @Override // ta.z0
    public final Object l() {
        return new long[0];
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        long[] content = (long[]) obj;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        kotlin.jvm.internal.s.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.encodeLongElement(this.b, i11, content[i11]);
        }
    }
}
