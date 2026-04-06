package ua;

import kotlin.jvm.internal.m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f3815a = new x();
    public static final ra.q b = pa.e.e("kotlinx.serialization.json.JsonPrimitive", ra.n.f3127a, new ra.p[0], new androidx.compose.ui.text.f(15));

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        i iVarA = p9.a.h(decoder).a();
        if (iVarA instanceof w) {
            return (w) iVarA;
        }
        throw p9.a.e("Unexpected JSON element, expected JsonPrimitive, had " + m0.a(iVarA.getClass()), iVarA.toString(), -1);
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        w value = (w) obj;
        kotlin.jvm.internal.s.g(value, "value");
        p9.a.f(fVar);
        if (value instanceof r) {
            fVar.encodeSerializableValue(s.f3811a, r.INSTANCE);
        } else {
            fVar.encodeSerializableValue(o.f3809a, (n) value);
        }
    }
}
