package va;

import d9.n0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends sa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3927a;
    public final wa.d b;

    public m(a lexer, ua.b json) {
        kotlin.jvm.internal.s.g(lexer, "lexer");
        kotlin.jvm.internal.s.g(json, "json");
        this.f3927a = lexer;
        this.b = json.b;
    }

    @Override // sa.a, sa.e
    public final byte decodeByte() {
        d9.a0 a0Var;
        a aVar = this.f3927a;
        String strJ = aVar.j();
        try {
            kotlin.jvm.internal.s.g(strJ, "<this>");
            d9.e0 e0VarQ0 = com.bumptech.glide.d.q0(strJ);
            if (e0VarQ0 != null) {
                int i10 = e0VarQ0.f1819j;
                a0Var = Integer.compare(Integer.MIN_VALUE ^ i10, -2147483393) > 0 ? null : new d9.a0((byte) i10);
            }
            if (a0Var != null) {
                return a0Var.f1814j;
            }
            ba.x.e(strJ);
            throw null;
        } catch (IllegalArgumentException unused) {
            a.n(aVar, androidx.compose.ui.graphics.vector.a.h('\'', "Failed to parse type 'UByte' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    @Override // sa.c
    public final int decodeElementIndex(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // sa.a, sa.e
    public final int decodeInt() {
        a aVar = this.f3927a;
        String strJ = aVar.j();
        try {
            kotlin.jvm.internal.s.g(strJ, "<this>");
            d9.e0 e0VarQ0 = com.bumptech.glide.d.q0(strJ);
            if (e0VarQ0 != null) {
                return e0VarQ0.f1819j;
            }
            ba.x.e(strJ);
            throw null;
        } catch (IllegalArgumentException unused) {
            a.n(aVar, androidx.compose.ui.graphics.vector.a.h('\'', "Failed to parse type 'UInt' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    @Override // sa.a, sa.e
    public final long decodeLong() {
        a aVar = this.f3927a;
        String strJ = aVar.j();
        try {
            kotlin.jvm.internal.s.g(strJ, "<this>");
            d9.i0 i0VarR0 = com.bumptech.glide.d.r0(strJ);
            if (i0VarR0 != null) {
                return i0VarR0.f1823j;
            }
            ba.x.e(strJ);
            throw null;
        } catch (IllegalArgumentException unused) {
            a.n(aVar, androidx.compose.ui.graphics.vector.a.h('\'', "Failed to parse type 'ULong' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    @Override // sa.a, sa.e
    public final short decodeShort() {
        n0 n0Var;
        a aVar = this.f3927a;
        String strJ = aVar.j();
        try {
            kotlin.jvm.internal.s.g(strJ, "<this>");
            d9.e0 e0VarQ0 = com.bumptech.glide.d.q0(strJ);
            if (e0VarQ0 != null) {
                int i10 = e0VarQ0.f1819j;
                n0Var = Integer.compare(Integer.MIN_VALUE ^ i10, -2147418113) > 0 ? null : new n0((short) i10);
            }
            if (n0Var != null) {
                return n0Var.f1829j;
            }
            ba.x.e(strJ);
            throw null;
        } catch (IllegalArgumentException unused) {
            a.n(aVar, androidx.compose.ui.graphics.vector.a.h('\'', "Failed to parse type 'UShort' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    @Override // sa.c
    public final wa.d getSerializersModule() {
        return this.b;
    }
}
