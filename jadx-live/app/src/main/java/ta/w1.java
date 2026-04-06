package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w1 implements pa.b {
    public static final w1 b = new w1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f3711a = new s0("kotlin.Unit", d9.r0.f1833a);

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        this.f3711a.deserialize(decoder);
        return d9.r0.f1833a;
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return this.f3711a.getDescriptor();
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        d9.r0 value = (d9.r0) obj;
        kotlin.jvm.internal.s.g(value, "value");
        this.f3711a.serialize(fVar, value);
    }
}
