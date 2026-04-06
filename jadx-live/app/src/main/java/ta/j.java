package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends z0 {
    public static final j c = new j(k.f3681a);

    @Override // ta.a
    public final int e(Object obj) {
        byte[] bArr = (byte[]) obj;
        kotlin.jvm.internal.s.g(bArr, "<this>");
        return bArr.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        i builder = (i) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        byte bDecodeByteElement = cVar.decodeByteElement(this.b, i10);
        builder.b(builder.d() + 1);
        byte[] bArr = builder.f3677a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        bArr[i11] = bDecodeByteElement;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        byte[] bArr = (byte[]) obj;
        kotlin.jvm.internal.s.g(bArr, "<this>");
        return new i(bArr);
    }

    @Override // ta.z0
    public final Object l() {
        return new byte[0];
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        byte[] content = (byte[]) obj;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        kotlin.jvm.internal.s.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.encodeByteElement(this.b, i11, content[i11]);
        }
    }
}
