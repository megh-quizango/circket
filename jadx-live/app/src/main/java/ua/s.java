package ua;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f3811a = new s();
    public static final ra.q b = pa.e.e("kotlinx.serialization.json.JsonNull", ra.t.f3133a, new ra.p[0], new androidx.compose.ui.text.f(15));

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        p9.a.h(decoder);
        if (decoder.decodeNotNullMark()) {
            throw new va.n("Expected 'null' literal");
        }
        decoder.decodeNull();
        return r.INSTANCE;
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        r value = (r) obj;
        kotlin.jvm.internal.s.g(value, "value");
        p9.a.f(fVar);
        fVar.encodeNull();
    }
}
