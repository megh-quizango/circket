package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends z0 {
    public static final s c = new s(t.f3700a);

    @Override // ta.a
    public final int e(Object obj) {
        double[] dArr = (double[]) obj;
        kotlin.jvm.internal.s.g(dArr, "<this>");
        return dArr.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        r builder = (r) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        double dDecodeDoubleElement = cVar.decodeDoubleElement(this.b, i10);
        builder.b(builder.d() + 1);
        double[] dArr = builder.f3696a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        dArr[i11] = dDecodeDoubleElement;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        double[] dArr = (double[]) obj;
        kotlin.jvm.internal.s.g(dArr, "<this>");
        return new r(dArr);
    }

    @Override // ta.z0
    public final Object l() {
        return new double[0];
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        double[] content = (double[]) obj;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        kotlin.jvm.internal.s.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.encodeDoubleElement(this.b, i11, content[i11]);
        }
    }
}
