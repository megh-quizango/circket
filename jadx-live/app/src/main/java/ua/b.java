package ua;

import va.d0;
import va.e0;
import va.g0;
import va.h0;
import va.j0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f3798a;
    public final wa.d b;
    public final va.k c = new va.k();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends b {
        public a(kotlin.jvm.internal.k kVar) {
            super(new g(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), wa.h.f3961a, null);
        }
    }

    public b(g gVar, wa.d dVar, kotlin.jvm.internal.k kVar) {
        this.f3798a = gVar;
        this.b = dVar;
    }

    public final Object a(pa.a deserializer, String str) {
        kotlin.jvm.internal.s.g(deserializer, "deserializer");
        g0 g0Var = !this.f3798a.o ? new g0(str) : new h0(str);
        Object objDecodeSerializableValue = new d0(this, j0.l, g0Var, deserializer.getDescriptor(), null).decodeSerializableValue(deserializer);
        if (g0Var.e() == 10) {
            return objDecodeSerializableValue;
        }
        va.a.n(g0Var, "Expected EOF after parsing, but had " + g0Var.e.charAt(g0Var.f3910a - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final String b(pa.i serializer, Object obj) {
        kotlin.jvm.internal.s.g(serializer, "serializer");
        va.w wVar = new va.w();
        try {
            new e0(wVar, this, j0.l, new m[j0.f3924q.size()]).encodeSerializableValue(serializer, obj);
            return wVar.toString();
        } finally {
            wVar.b();
        }
    }
}
