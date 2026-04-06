package ua;

import d9.i0;
import kotlin.jvm.internal.m0;
import ta.a1;
import ta.s1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o implements pa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f3809a = new o();
    public static final a1 b = pa.e.a("kotlinx.serialization.json.JsonLiteral", ra.n.f3127a);

    @Override // pa.a
    public final Object deserialize(sa.e decoder) {
        kotlin.jvm.internal.s.g(decoder, "decoder");
        i iVarA = p9.a.h(decoder).a();
        if (iVarA instanceof n) {
            return (n) iVarA;
        }
        throw p9.a.e("Unexpected JSON element, expected JsonLiteral, had " + m0.a(iVarA.getClass()), iVarA.toString(), -1);
    }

    @Override // pa.i, pa.a
    public final ra.p getDescriptor() {
        return b;
    }

    @Override // pa.i
    public final void serialize(sa.f fVar, Object obj) {
        n value = (n) obj;
        kotlin.jvm.internal.s.g(value, "value");
        String str = value.l;
        p9.a.f(fVar);
        if (value.f3808j) {
            fVar.encodeString(str);
            return;
        }
        ra.p pVar = value.k;
        if (pVar != null) {
            fVar.encodeInline(pVar).encodeString(str);
            return;
        }
        Long lG = ba.x.g(str);
        if (lG != null) {
            fVar.encodeLong(lG.longValue());
            return;
        }
        i0 i0VarR0 = com.bumptech.glide.d.r0(str);
        if (i0VarR0 != null) {
            long j10 = i0VarR0.f1823j;
            kotlin.jvm.internal.s.g(i0.k, "<this>");
            fVar.encodeInline(s1.b).encodeLong(j10);
            return;
        }
        Boolean bool = null;
        Double dValueOf = ba.w.d(str) ? Double.valueOf(Double.parseDouble(str)) : null;
        if (dValueOf != null) {
            fVar.encodeDouble(dValueOf.doubleValue());
            return;
        }
        if (str.equals("true")) {
            bool = Boolean.TRUE;
        } else if (str.equals("false")) {
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            fVar.encodeBoolean(bool.booleanValue());
        } else {
            fVar.encodeString(str);
        }
    }
}
