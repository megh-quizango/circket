package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q0 f3694a = new q0();
    public static final p0 b = p0.f3692a;

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        throw new pa.h("'kotlin.Nothing' does not have instances");
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        Void value = (Void) obj;
        kotlin.jvm.internal.s.g(value, "value");
        throw new pa.h("'kotlin.Nothing' cannot be serialized");
    }
}
