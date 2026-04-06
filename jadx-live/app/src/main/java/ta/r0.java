package ta;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pa.b f3697a;
    public final d1 b;

    public r0(pa.b serializer) {
        kotlin.jvm.internal.s.g(serializer, "serializer");
        this.f3697a = serializer;
        this.b = new d1(serializer.getDescriptor());
    }

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        return decoder.decodeNotNullMark() ? decoder.decodeSerializableValue(this.f3697a) : decoder.decodeNull();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && r0.class == obj.getClass() && kotlin.jvm.internal.s.b(this.f3697a, ((r0) obj).f3697a);
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return this.b;
    }

    public final int hashCode() {
        return this.f3697a.hashCode();
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        if (obj == null) {
            fVar.encodeNull();
        } else {
            fVar.encodeNotNullMark();
            fVar.encodeSerializableValue(this.f3697a, obj);
        }
    }
}
