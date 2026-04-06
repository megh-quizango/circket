package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends z0 {
    public static final g c = new g(h.f3674a);

    @Override // ta.a
    public final int e(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        kotlin.jvm.internal.s.g(zArr, "<this>");
        return zArr.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        f builder = (f) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        boolean zDecodeBooleanElement = cVar.decodeBooleanElement(this.b, i10);
        builder.b(builder.d() + 1);
        boolean[] zArr = builder.f3672a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        zArr[i11] = zDecodeBooleanElement;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        kotlin.jvm.internal.s.g(zArr, "<this>");
        return new f(zArr);
    }

    @Override // ta.z0
    public final Object l() {
        return new boolean[0];
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        boolean[] content = (boolean[]) obj;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        kotlin.jvm.internal.s.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.encodeBooleanElement(this.b, i11, content[i11]);
        }
    }
}
