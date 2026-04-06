package va;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.m0;
import ta.n0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends n0 implements ua.h {
    public final ua.b c;
    public final ua.i d;
    public final String e;
    public final ua.g f;

    public /* synthetic */ b(ua.b bVar, ua.i iVar, String str, int i10, kotlin.jvm.internal.k kVar) {
        this(bVar, iVar, (i10 & 4) != 0 ? null : str, null);
    }

    @Override // ua.h
    public final ua.i a() {
        return u();
    }

    @Override // ta.j1
    public final boolean b(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.s.g(tag, "tag");
        ua.i iVarT = t(tag);
        if (!(iVarT instanceof ua.w)) {
            throw p9.a.e("Expected " + m0.a(ua.w.class).c() + ", but had " + m0.a(iVarT.getClass()).c() + " as the serialized body of boolean at element: " + w(tag), iVarT.toString(), -1);
        }
        ua.w wVar = (ua.w) iVarT;
        try {
            ta.a0 a0Var = ua.j.f3805a;
            String strA = wVar.a();
            String[] strArr = i0.f3923a;
            kotlin.jvm.internal.s.g(strA, "<this>");
            Boolean bool = strA.equalsIgnoreCase("true") ? Boolean.TRUE : strA.equalsIgnoreCase("false") ? Boolean.FALSE : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            x(wVar, TypedValues.Custom.S_BOOLEAN, tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            x(wVar, TypedValues.Custom.S_BOOLEAN, tag);
            throw null;
        }
    }

    @Override // ta.j1, sa.e
    public sa.c beginStructure(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        ua.i iVarU = u();
        ra.u kind = descriptor.getKind();
        boolean zB = kotlin.jvm.internal.s.b(kind, ra.w.f3135a);
        ua.b bVar = this.c;
        if (zB || (kind instanceof ra.e)) {
            String strH = descriptor.h();
            if (iVarU instanceof ua.c) {
                return new y(bVar, (ua.c) iVarU);
            }
            throw p9.a.e("Expected " + m0.a(ua.c.class).c() + ", but had " + m0.a(iVarU.getClass()).c() + " as the serialized body of " + strH + " at element: " + s(), iVarU.toString(), -1);
        }
        if (!kotlin.jvm.internal.s.b(kind, ra.x.f3136a)) {
            String strH2 = descriptor.h();
            if (iVarU instanceof ua.t) {
                return new x(this.c, (ua.t) iVarU, this.e, null, 8, null);
            }
            throw p9.a.e("Expected " + m0.a(ua.t.class).c() + ", but had " + m0.a(iVarU.getClass()).c() + " as the serialized body of " + strH2 + " at element: " + s(), iVarU.toString(), -1);
        }
        ra.p pVarF = pa.e.f(descriptor.g(0), bVar.b);
        ra.u kind2 = pVarF.getKind();
        if ((kind2 instanceof ra.o) || kotlin.jvm.internal.s.b(kind2, ra.t.f3133a)) {
            String strH3 = descriptor.h();
            if (iVarU instanceof ua.t) {
                return new z(bVar, (ua.t) iVarU);
            }
            throw p9.a.e("Expected " + m0.a(ua.t.class).c() + ", but had " + m0.a(iVarU.getClass()).c() + " as the serialized body of " + strH3 + " at element: " + s(), iVarU.toString(), -1);
        }
        if (!bVar.f3798a.d) {
            throw p9.a.c(pVarF);
        }
        String strH4 = descriptor.h();
        if (iVarU instanceof ua.c) {
            return new y(bVar, (ua.c) iVarU);
        }
        throw p9.a.e("Expected " + m0.a(ua.c.class).c() + ", but had " + m0.a(iVarU.getClass()).c() + " as the serialized body of " + strH4 + " at element: " + s(), iVarU.toString(), -1);
    }

    @Override // ta.j1
    public final byte c(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.s.g(tag, "tag");
        ua.i iVarT = t(tag);
        if (!(iVarT instanceof ua.w)) {
            throw p9.a.e("Expected " + m0.a(ua.w.class).c() + ", but had " + m0.a(iVarT.getClass()).c() + " as the serialized body of byte at element: " + w(tag), iVarT.toString(), -1);
        }
        ua.w wVar = (ua.w) iVarT;
        try {
            int iA = ua.j.a(wVar);
            Byte bValueOf = (-128 > iA || iA > 127) ? null : Byte.valueOf((byte) iA);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            x(wVar, "byte", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            x(wVar, "byte", tag);
            throw null;
        }
    }

    @Override // ta.j1
    public final char d(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.s.g(tag, "tag");
        ua.i iVarT = t(tag);
        if (!(iVarT instanceof ua.w)) {
            throw p9.a.e("Expected " + m0.a(ua.w.class).c() + ", but had " + m0.a(iVarT.getClass()).c() + " as the serialized body of char at element: " + w(tag), iVarT.toString(), -1);
        }
        ua.w wVar = (ua.w) iVarT;
        try {
            String strA = wVar.a();
            kotlin.jvm.internal.s.g(strA, "<this>");
            int length = strA.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strA.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            x(wVar, "char", tag);
            throw null;
        }
    }

    @Override // ta.j1, sa.e
    public final sa.e decodeInline(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        if (e9.m0.I(this.f3680a) != null) {
            return super.decodeInline(descriptor);
        }
        return new v(this.c, v(), this.e).decodeInline(descriptor);
    }

    @Override // ta.j1, sa.e
    public boolean decodeNotNullMark() {
        return !(u() instanceof ua.r);
    }

    @Override // ta.j1, sa.e
    public final Object decodeSerializableValue(pa.a deserializer) {
        kotlin.jvm.internal.s.g(deserializer, "deserializer");
        if (deserializer instanceof ta.b) {
            ua.b bVar = this.c;
            if (!bVar.f3798a.f3803i) {
                ta.b bVar2 = (ta.b) deserializer;
                String strO = pa.e.o(bVar2.getDescriptor(), bVar);
                ua.i iVarU = u();
                String strH = bVar2.getDescriptor().h();
                if (!(iVarU instanceof ua.t)) {
                    throw p9.a.e("Expected " + m0.a(ua.t.class).c() + ", but had " + m0.a(iVarU.getClass()).c() + " as the serialized body of " + strH + " at element: " + s(), iVarU.toString(), -1);
                }
                ua.t tVar = (ua.t) iVarU;
                ua.i iVar = (ua.i) tVar.get(strO);
                String strA = null;
                if (iVar != null) {
                    ua.w wVarB = ua.j.b(iVar);
                    if (!(wVarB instanceof ua.r)) {
                        strA = wVarB.a();
                    }
                }
                try {
                    return p9.a.F(bVar, strO, tVar, pa.e.x((ta.b) deserializer, this, strA));
                } catch (pa.h e) {
                    String message = e.getMessage();
                    kotlin.jvm.internal.s.d(message);
                    throw p9.a.e(message, tVar.toString(), -1);
                }
            }
        }
        return deserializer.deserialize(this);
    }

    @Override // ta.j1
    public final double e(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.s.g(tag, "tag");
        ua.i iVarT = t(tag);
        if (!(iVarT instanceof ua.w)) {
            throw p9.a.e("Expected " + m0.a(ua.w.class).c() + ", but had " + m0.a(iVarT.getClass()).c() + " as the serialized body of double at element: " + w(tag), iVarT.toString(), -1);
        }
        ua.w wVar = (ua.w) iVarT;
        try {
            ta.a0 a0Var = ua.j.f3805a;
            double d = Double.parseDouble(wVar.a());
            if (this.c.f3798a.k || !(Double.isInfinite(d) || Double.isNaN(d))) {
                return d;
            }
            throw p9.a.a(Double.valueOf(d), tag, u().toString());
        } catch (IllegalArgumentException unused) {
            x(wVar, "double", tag);
            throw null;
        }
    }

    @Override // ta.j1, sa.c
    public void endStructure(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
    }

    @Override // ta.j1
    public final float f(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.s.g(tag, "tag");
        ua.i iVarT = t(tag);
        if (!(iVarT instanceof ua.w)) {
            throw p9.a.e("Expected " + m0.a(ua.w.class).c() + ", but had " + m0.a(iVarT.getClass()).c() + " as the serialized body of float at element: " + w(tag), iVarT.toString(), -1);
        }
        ua.w wVar = (ua.w) iVarT;
        try {
            ta.a0 a0Var = ua.j.f3805a;
            float f = Float.parseFloat(wVar.a());
            if (this.c.f3798a.k || !(Float.isInfinite(f) || Float.isNaN(f))) {
                return f;
            }
            throw p9.a.a(Float.valueOf(f), tag, u().toString());
        } catch (IllegalArgumentException unused) {
            x(wVar, TypedValues.Custom.S_FLOAT, tag);
            throw null;
        }
    }

    @Override // ta.j1
    public final sa.e g(Object obj, ra.p inlineDescriptor) {
        String tag = (String) obj;
        kotlin.jvm.internal.s.g(tag, "tag");
        kotlin.jvm.internal.s.g(inlineDescriptor, "inlineDescriptor");
        if (!f0.a(inlineDescriptor)) {
            this.f3680a.add(tag);
            return this;
        }
        ua.i iVarT = t(tag);
        String strH = inlineDescriptor.h();
        if (iVarT instanceof ua.w) {
            String source = ((ua.w) iVarT).a();
            ua.b json = this.c;
            kotlin.jvm.internal.s.g(json, "json");
            kotlin.jvm.internal.s.g(source, "source");
            return new m(!json.f3798a.o ? new g0(source) : new h0(source), json);
        }
        throw p9.a.e("Expected " + m0.a(ua.w.class).c() + ", but had " + m0.a(iVarT.getClass()).c() + " as the serialized body of " + strH + " at element: " + w(tag), iVarT.toString(), -1);
    }

    @Override // ta.j1, sa.c
    public final wa.d getSerializersModule() {
        return this.c.b;
    }

    @Override // ta.j1
    public final int h(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.s.g(tag, "tag");
        ua.i iVarT = t(tag);
        if (iVarT instanceof ua.w) {
            ua.w wVar = (ua.w) iVarT;
            try {
                return ua.j.a(wVar);
            } catch (IllegalArgumentException unused) {
                x(wVar, "int", tag);
                throw null;
            }
        }
        throw p9.a.e("Expected " + m0.a(ua.w.class).c() + ", but had " + m0.a(iVarT.getClass()).c() + " as the serialized body of int at element: " + w(tag), iVarT.toString(), -1);
    }

    @Override // ta.j1
    public final long i(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.s.g(tag, "tag");
        ua.i iVarT = t(tag);
        if (iVarT instanceof ua.w) {
            ua.w wVar = (ua.w) iVarT;
            try {
                ta.a0 a0Var = ua.j.f3805a;
                try {
                    return new g0(wVar.a()).h();
                } catch (n e) {
                    throw new NumberFormatException(e.getMessage());
                }
            } catch (IllegalArgumentException unused) {
                x(wVar, "long", tag);
                throw null;
            }
        }
        throw p9.a.e("Expected " + m0.a(ua.w.class).c() + ", but had " + m0.a(iVarT.getClass()).c() + " as the serialized body of long at element: " + w(tag), iVarT.toString(), -1);
    }

    @Override // ta.j1
    public final boolean j(Object obj) {
        return t((String) obj) != ua.r.INSTANCE;
    }

    @Override // ta.j1
    public final short k(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.s.g(tag, "tag");
        ua.i iVarT = t(tag);
        if (!(iVarT instanceof ua.w)) {
            throw p9.a.e("Expected " + m0.a(ua.w.class).c() + ", but had " + m0.a(iVarT.getClass()).c() + " as the serialized body of short at element: " + w(tag), iVarT.toString(), -1);
        }
        ua.w wVar = (ua.w) iVarT;
        try {
            int iA = ua.j.a(wVar);
            Short shValueOf = (-32768 > iA || iA > 32767) ? null : Short.valueOf((short) iA);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            x(wVar, "short", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            x(wVar, "short", tag);
            throw null;
        }
    }

    @Override // ta.j1
    public final String l(Object obj) {
        String tag = (String) obj;
        kotlin.jvm.internal.s.g(tag, "tag");
        ua.i iVarT = t(tag);
        if (!(iVarT instanceof ua.w)) {
            throw p9.a.e("Expected " + m0.a(ua.w.class).c() + ", but had " + m0.a(iVarT.getClass()).c() + " as the serialized body of string at element: " + w(tag), iVarT.toString(), -1);
        }
        ua.w wVar = (ua.w) iVarT;
        if (!(wVar instanceof ua.n)) {
            StringBuilder sbU = a5.a.u("Expected string value for a non-null key '", tag, "', got null literal instead at element: ");
            sbU.append(w(tag));
            throw p9.a.e(sbU.toString(), u().toString(), -1);
        }
        ua.n nVar = (ua.n) wVar;
        if (nVar.f3808j || this.c.f3798a.c) {
            return nVar.l;
        }
        StringBuilder sbU2 = a5.a.u("String literal for key '", tag, "' should be quoted at element: ");
        sbU2.append(w(tag));
        sbU2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw p9.a.e(sbU2.toString(), u().toString(), -1);
    }

    @Override // ta.n0
    public final String p(String str, String str2) {
        return str2;
    }

    public abstract ua.i t(String str);

    public final ua.i u() {
        ua.i iVarT;
        String str = (String) e9.m0.I(this.f3680a);
        return (str == null || (iVarT = t(str)) == null) ? v() : iVarT;
    }

    public ua.i v() {
        return this.d;
    }

    public final String w(String currentTag) {
        kotlin.jvm.internal.s.g(currentTag, "currentTag");
        return s() + '.' + currentTag;
    }

    public final void x(ua.w wVar, String str, String str2) {
        throw p9.a.e("Failed to parse literal '" + wVar + "' as " + (ba.y.s(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + w(str2), u().toString(), -1);
    }

    public b(ua.b bVar, ua.i iVar, String str, kotlin.jvm.internal.k kVar) {
        this.c = bVar;
        this.d = iVar;
        this.e = str;
        this.f = bVar.f3798a;
    }
}
