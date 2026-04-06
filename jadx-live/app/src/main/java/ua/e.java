package ua;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f3801a = new e();
    public static final d b = d.b;

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        p9.a.h(decoder);
        return new c((List) qa.a.b(k.f3806a).deserialize(decoder));
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        c value = (c) obj;
        kotlin.jvm.internal.s.g(value, "value");
        p9.a.f(fVar);
        qa.a.b(k.f3806a).serialize(fVar, value);
    }
}
