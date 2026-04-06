package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends z0 {
    public static final x c = new x(y.f3713a);

    @Override // ta.a
    public final int e(Object obj) {
        float[] fArr = (float[]) obj;
        kotlin.jvm.internal.s.g(fArr, "<this>");
        return fArr.length;
    }

    @Override // ta.p, ta.a
    public final void h(sa.c cVar, int i10, Object obj) {
        w builder = (w) obj;
        kotlin.jvm.internal.s.g(builder, "builder");
        float fDecodeFloatElement = cVar.decodeFloatElement(this.b, i10);
        builder.b(builder.d() + 1);
        float[] fArr = builder.f3707a;
        int i11 = builder.b;
        builder.b = i11 + 1;
        fArr[i11] = fDecodeFloatElement;
    }

    @Override // ta.a
    public final Object i(Object obj) {
        float[] fArr = (float[]) obj;
        kotlin.jvm.internal.s.g(fArr, "<this>");
        return new w(fArr);
    }

    @Override // ta.z0
    public final Object l() {
        return new float[0];
    }

    @Override // ta.z0
    public final void m(sa.d encoder, Object obj, int i10) {
        float[] content = (float[]) obj;
        kotlin.jvm.internal.s.g(encoder, "encoder");
        kotlin.jvm.internal.s.g(content, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            encoder.encodeFloatElement(this.b, i11, content[i11]);
        }
    }
}
