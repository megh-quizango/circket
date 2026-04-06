package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m1 implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m1 f3687a = new m1();
    public static final a0 b = u0.a("kotlin.UByte", k.f3681a);

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        return new d9.a0(decoder.decodeInline(b).decodeByte());
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        fVar.encodeInline(b).encodeByte(((d9.a0) obj).f1814j);
    }
}
