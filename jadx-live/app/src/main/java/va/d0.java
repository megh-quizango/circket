package va;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class d0 extends sa.a implements ua.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ua.b f3915a;
    public final j0 b;
    public final va.a c;
    public final wa.d d;
    public int e;
    public a f;
    public final ua.g g;
    public final p h;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3916a;

        public a(String str) {
            this.f3916a = str;
        }
    }

    public d0(ua.b json, j0 mode, va.a lexer, ra.p descriptor, a aVar) {
        kotlin.jvm.internal.s.g(json, "json");
        kotlin.jvm.internal.s.g(mode, "mode");
        kotlin.jvm.internal.s.g(lexer, "lexer");
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        this.f3915a = json;
        this.b = mode;
        this.c = lexer;
        this.d = json.b;
        this.e = -1;
        this.f = aVar;
        ua.g gVar = json.f3798a;
        this.g = gVar;
        this.h = gVar.f ? null : new p(descriptor);
    }

    @Override // ua.h
    public final ua.i a() {
        return new c0(this.f3915a.f3798a, this.c).b();
    }

    @Override // sa.a, sa.e
    public final sa.c beginStructure(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        ua.b bVar = this.f3915a;
        j0 j0VarN = pa.e.N(descriptor, bVar);
        va.a aVar = this.c;
        u uVar = aVar.b;
        uVar.getClass();
        int i10 = uVar.c + 1;
        uVar.c = i10;
        Object[] objArr = uVar.f3931a;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i11);
            kotlin.jvm.internal.s.f(objArrCopyOf, "copyOf(...)");
            uVar.f3931a = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf(uVar.b, i11);
            kotlin.jvm.internal.s.f(iArrCopyOf, "copyOf(...)");
            uVar.b = iArrCopyOf;
        }
        uVar.f3931a[i10] = descriptor;
        aVar.g(j0VarN.f3925j);
        if (aVar.s() == 4) {
            va.a.n(aVar, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = j0VarN.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new d0(this.f3915a, j0VarN, this.c, descriptor, this.f);
        }
        if (this.b == j0VarN && bVar.f3798a.f) {
            return this;
        }
        return new d0(this.f3915a, j0VarN, this.c, descriptor, this.f);
    }

    @Override // sa.a, sa.e
    public final boolean decodeBoolean() {
        boolean z10;
        boolean z11;
        va.a aVar = this.c;
        int iV = aVar.v();
        if (iV == aVar.q().length()) {
            va.a.n(aVar, "EOF", 0, null, 6);
            throw null;
        }
        if (aVar.q().charAt(iV) == '\"') {
            iV++;
            z10 = true;
        } else {
            z10 = false;
        }
        int iU = aVar.u(iV);
        if (iU >= aVar.q().length() || iU == -1) {
            va.a.n(aVar, "EOF", 0, null, 6);
            throw null;
        }
        int i10 = iU + 1;
        int iCharAt = aVar.q().charAt(iU) | ' ';
        if (iCharAt == 102) {
            aVar.c(i10, "alse");
            z11 = false;
        } else {
            if (iCharAt != 116) {
                va.a.n(aVar, "Expected valid boolean literal prefix, but had '" + aVar.j() + '\'', 0, null, 6);
                throw null;
            }
            aVar.c(i10, "rue");
            z11 = true;
        }
        if (!z10) {
            return z11;
        }
        if (aVar.f3910a == aVar.q().length()) {
            va.a.n(aVar, "EOF", 0, null, 6);
            throw null;
        }
        if (aVar.q().charAt(aVar.f3910a) == '\"') {
            aVar.f3910a++;
            return z11;
        }
        va.a.n(aVar, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // sa.a, sa.e
    public final byte decodeByte() {
        va.a aVar = this.c;
        long jH = aVar.h();
        byte b = (byte) jH;
        if (jH == b) {
            return b;
        }
        va.a.n(aVar, "Failed to parse byte for input '" + jH + '\'', 0, null, 6);
        throw null;
    }

    @Override // sa.a, sa.e
    public final char decodeChar() {
        va.a aVar = this.c;
        String strJ = aVar.j();
        if (strJ.length() == 1) {
            return strJ.charAt(0);
        }
        va.a.n(aVar, androidx.compose.ui.graphics.vector.a.h('\'', "Expected single char, but got '", strJ), 0, null, 6);
        throw null;
    }

    @Override // sa.a, sa.e
    public final double decodeDouble() {
        va.a aVar = this.c;
        String strJ = aVar.j();
        try {
            double d = Double.parseDouble(strJ);
            if (this.f3915a.f3798a.k || !(Double.isInfinite(d) || Double.isNaN(d))) {
                return d;
            }
            p9.a.K(aVar, Double.valueOf(d));
            throw null;
        } catch (IllegalArgumentException unused) {
            va.a.n(aVar, androidx.compose.ui.graphics.vector.a.h('\'', "Failed to parse type 'double' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x012c, code lost:
    
        if (r10 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x012e, code lost:
    
        r1 = r10.f3928a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0132, code lost:
    
        if (r6 >= 64) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0134, code lost:
    
        r1.c |= 1 << r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x013b, code lost:
    
        r10 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x013e, code lost:
    
        r3 = (r6 >>> 6) - 1;
        r1 = r1.d;
        r1[r3] = (1 << (r6 & 63)) | r1[r3];
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x023a A[EDGE_INSN: B:196:0x023a->B:149:0x023a BREAK  A[LOOP:1: B:115:0x01a6->B:120:0x01b7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01b7 A[SYNTHETIC] */
    @Override // sa.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int decodeElementIndex(ra.p r23) {
        /*
            Method dump skipped, instruction units count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: va.d0.decodeElementIndex(ra.p):int");
    }

    @Override // sa.a
    public final int decodeEnum(ra.p enumDescriptor) {
        kotlin.jvm.internal.s.g(enumDescriptor, "enumDescriptor");
        return s.c(enumDescriptor, this.f3915a, decodeString(), " at path ".concat(this.c.b.a()));
    }

    @Override // sa.a, sa.e
    public final float decodeFloat() {
        va.a aVar = this.c;
        String strJ = aVar.j();
        try {
            float f = Float.parseFloat(strJ);
            if (this.f3915a.f3798a.k || !(Float.isInfinite(f) || Float.isNaN(f))) {
                return f;
            }
            p9.a.K(aVar, Float.valueOf(f));
            throw null;
        } catch (IllegalArgumentException unused) {
            va.a.n(aVar, androidx.compose.ui.graphics.vector.a.h('\'', "Failed to parse type 'float' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    @Override // sa.a, sa.e
    public final sa.e decodeInline(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return f0.a(descriptor) ? new m(this.c, this.f3915a) : super.decodeInline(descriptor);
    }

    @Override // sa.a, sa.e
    public final int decodeInt() {
        va.a aVar = this.c;
        long jH = aVar.h();
        int i10 = (int) jH;
        if (jH == i10) {
            return i10;
        }
        va.a.n(aVar, "Failed to parse int for input '" + jH + '\'', 0, null, 6);
        throw null;
    }

    @Override // sa.a, sa.e
    public final long decodeLong() {
        return this.c.h();
    }

    @Override // sa.a, sa.e
    public final boolean decodeNotNullMark() {
        p pVar = this.h;
        return ((pVar != null ? pVar.b : false) || this.c.x(true)) ? false : true;
    }

    @Override // sa.a, sa.e
    public final Void decodeNull() {
        return null;
    }

    @Override // sa.a, sa.c
    public final Object decodeSerializableElement(ra.p descriptor, int i10, pa.a deserializer, Object obj) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        kotlin.jvm.internal.s.g(deserializer, "deserializer");
        boolean z10 = this.b == j0.n && (i10 & 1) == 0;
        va.a aVar = this.c;
        if (z10) {
            u uVar = aVar.b;
            int[] iArr = uVar.b;
            int i11 = uVar.c;
            if (iArr[i11] == -2) {
                uVar.f3931a[i11] = t.f3930a;
            }
        }
        Object objDecodeSerializableElement = super.decodeSerializableElement(descriptor, i10, deserializer, obj);
        if (z10) {
            u uVar2 = aVar.b;
            int[] iArr2 = uVar2.b;
            int i12 = uVar2.c;
            if (iArr2[i12] != -2) {
                int i13 = i12 + 1;
                uVar2.c = i13;
                Object[] objArr = uVar2.f3931a;
                if (i13 == objArr.length) {
                    int i14 = i13 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i14);
                    kotlin.jvm.internal.s.f(objArrCopyOf, "copyOf(...)");
                    uVar2.f3931a = objArrCopyOf;
                    int[] iArrCopyOf = Arrays.copyOf(uVar2.b, i14);
                    kotlin.jvm.internal.s.f(iArrCopyOf, "copyOf(...)");
                    uVar2.b = iArrCopyOf;
                }
            }
            Object[] objArr2 = uVar2.f3931a;
            int i15 = uVar2.c;
            objArr2[i15] = objDecodeSerializableElement;
            uVar2.b[i15] = -2;
        }
        return objDecodeSerializableElement;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013a  */
    @Override // sa.a, sa.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object decodeSerializableValue(pa.a r11) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: va.d0.decodeSerializableValue(pa.a):java.lang.Object");
    }

    @Override // sa.a, sa.e
    public final short decodeShort() {
        va.a aVar = this.c;
        long jH = aVar.h();
        short s10 = (short) jH;
        if (jH == s10) {
            return s10;
        }
        va.a.n(aVar, "Failed to parse short for input '" + jH + '\'', 0, null, 6);
        throw null;
    }

    @Override // sa.a, sa.e
    public final String decodeString() {
        boolean z10 = this.g.c;
        va.a aVar = this.c;
        return z10 ? aVar.k() : aVar.i();
    }

    @Override // sa.a, sa.c
    public final void endStructure(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        ua.b bVar = this.f3915a;
        if (bVar.f3798a.b && descriptor.d() == 0) {
            while (decodeElementIndex(descriptor) != -1) {
            }
        }
        va.a aVar = this.c;
        if (aVar.w() && !bVar.f3798a.n) {
            p9.a.x(aVar, "");
            throw null;
        }
        aVar.g(this.b.k);
        u uVar = aVar.b;
        int i10 = uVar.c;
        int[] iArr = uVar.b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            uVar.c = i10 - 1;
        }
        int i11 = uVar.c;
        if (i11 != -1) {
            uVar.c = i11 - 1;
        }
    }

    @Override // sa.c
    public final wa.d getSerializersModule() {
        return this.d;
    }
}
