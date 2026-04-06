package ua;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f3806a = new k();
    public static final ra.q b = pa.e.e("kotlinx.serialization.json.JsonElement", ra.d.f3118a, new ra.p[0], new androidx.compose.ui.text.f(16));

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        return p9.a.h(decoder).a();
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        i value = (i) obj;
        kotlin.jvm.internal.s.g(value, "value");
        p9.a.f(fVar);
        if (value instanceof w) {
            fVar.encodeSerializableValue(x.f3815a, value);
        } else if (value instanceof t) {
            fVar.encodeSerializableValue(v.f3814a, value);
        } else {
            if (!(value instanceof c)) {
                throw new d9.o();
            }
            fVar.encodeSerializableValue(e.f3801a, value);
        }
    }
}
