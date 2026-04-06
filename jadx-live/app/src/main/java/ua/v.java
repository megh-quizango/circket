package ua;

import java.util.Map;
import ta.g0;
import ta.i1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f3814a = new v();
    public static final u b = u.b;

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        p9.a.h(decoder);
        return new t((Map) new g0(i1.f3679a, k.f3806a).deserialize(decoder));
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        t value = (t) obj;
        kotlin.jvm.internal.s.g(value, "value");
        p9.a.f(fVar);
        new g0(i1.f3679a, k.f3806a).serialize(fVar, value);
    }
}
