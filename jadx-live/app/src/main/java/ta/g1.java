package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 extends z0 {
    public static final g1 c = new g1(h1.f3676a);

    @Override // ta.a
    public final int e(Object obj) {
        short[] sArr = (short[]) obj;
        kotlin.jvm.internal.s.g(sArr, "<this>");
        return sArr.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        f1 builder = (f1) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        short sDecodeShortElement = cVar.decodeShortElement(this.b, i10);
        builder.b(builder.d() + 1);
        short[] sArr = builder.f3673a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        sArr[i11] = sDecodeShortElement;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        short[] sArr = (short[]) obj;
        kotlin.jvm.internal.s.g(sArr, "<this>");
        return new f1(sArr);
    }

    @Override // ta.z0
    public final Object l() {
        return new short[0];
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        short[] content = (short[]) obj;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        kotlin.jvm.internal.s.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.encodeShortElement(this.b, i11, content[i11]);
        }
    }
}
