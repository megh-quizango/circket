package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends z0 {
    public static final d0 c = new d0(e0.f3671a);

    @Override // ta.a
    public final int e(Object obj) {
        int[] iArr = (int[]) obj;
        kotlin.jvm.internal.s.g(iArr, "<this>");
        return iArr.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        c0 builder = (c0) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        int iDecodeIntElement = cVar.decodeIntElement(this.b, i10);
        builder.b(builder.d() + 1);
        int[] iArr = builder.f3669a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        iArr[i11] = iDecodeIntElement;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        int[] iArr = (int[]) obj;
        kotlin.jvm.internal.s.g(iArr, "<this>");
        return new c0(iArr);
    }

    @Override // ta.z0
    public final Object l() {
        return new int[0];
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        int[] content = (int[]) obj;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        kotlin.jvm.internal.s.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.encodeIntElement(this.b, i11, content[i11]);
        }
    }
}
