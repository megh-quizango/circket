package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k0 implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f3682a = new k0();
    public static final a1 b = new a1("kotlin.Long", ra.l.f3125a);

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        return Long.valueOf(decoder.decodeLong());
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        fVar.encodeLong(((Number) obj).longValue());
    }
}
