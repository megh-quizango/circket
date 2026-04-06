package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l1 extends z0 {
    public static final l1 c;

    static {
        kotlin.jvm.internal.s.g(d9.a0.k, "<this>");
        c = new l1(m1.f3687a);
    }

    @Override // ta.a
    public final int e(Object obj) {
        byte[] collectionSize = ((d9.c0) obj).f1817j;
        kotlin.jvm.internal.s.g(collectionSize, "$this$collectionSize");
        return collectionSize.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        k1 builder = (k1) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        byte bDecodeByte = cVar.decodeInlineElement(this.b, i10).decodeByte();
        d9.z zVar = d9.a0.k;
        builder.b(builder.d() + 1);
        byte[] bArr = builder.f3683a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        bArr[i11] = bDecodeByte;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        byte[] toBuilder = ((d9.c0) obj).f1817j;
        kotlin.jvm.internal.s.g(toBuilder, "$this$toBuilder");
        return new k1(toBuilder, null);
    }

    @Override // ta.z0
    public final Object l() {
        return new d9.c0(new byte[0]);
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        byte[] bArr = ((d9.c0) obj).f1817j;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        for (int i11 = 0; i11 < i10; i11++) {
            sa.f fVarEncodeInlineElement = encoder.encodeInlineElement(this.b, i11);
            byte b = bArr[i11];
            d9.z zVar = d9.a0.k;
            fVarEncodeInlineElement.encodeByte(b);
        }
    }
}
