package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i1 implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i1 f3679a = new i1();
    public static final a1 b = new a1("kotlin.String", ra.n.f3127a);

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        return decoder.decodeString();
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        String value = (String) obj;
        kotlin.jvm.internal.s.g(value, "value");
        fVar.encodeString(value);
    }
}
