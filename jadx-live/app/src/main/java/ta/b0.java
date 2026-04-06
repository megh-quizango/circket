package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pa.b f3667a;

    public b0(pa.b bVar) {
        this.f3667a = bVar;
    }

    @Override // ta.z
    public final pa.b[] childSerializers() {
        return new pa.b[]{this.f3667a};
    }

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        throw new IllegalStateException("unsupported");
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        throw new IllegalStateException("unsupported");
    }

    @Override // ta.z
    public final pa.b[] typeParametersSerializers() {
        return u0.b;
    }
}
