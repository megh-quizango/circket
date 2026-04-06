package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends z0 {
    public static final n c = new n(o.f3689a);

    @Override // ta.a
    public final int e(Object obj) {
        char[] cArr = (char[]) obj;
        kotlin.jvm.internal.s.g(cArr, "<this>");
        return cArr.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        m builder = (m) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        char cDecodeCharElement = cVar.decodeCharElement(this.b, i10);
        builder.b(builder.d() + 1);
        char[] cArr = builder.f3685a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        cArr[i11] = cDecodeCharElement;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        char[] cArr = (char[]) obj;
        kotlin.jvm.internal.s.g(cArr, "<this>");
        return new m(cArr);
    }

    @Override // ta.z0
    public final Object l() {
        return new char[0];
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        char[] content = (char[]) obj;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        kotlin.jvm.internal.s.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.encodeCharElement(this.b, i11, content[i11]);
        }
    }
}
