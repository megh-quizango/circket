package va;

import va.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends sa.b implements ua.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f3918a;
    public final ua.b b;
    public final j0 c;
    public final ua.m[] d;
    public final wa.d e;
    public final ua.g f;
    public boolean g;
    public String h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3919i;

    public e0(g composer, ua.b json, j0 mode, ua.m[] mVarArr) {
        kotlin.jvm.internal.s.g(composer, "composer");
        kotlin.jvm.internal.s.g(json, "json");
        kotlin.jvm.internal.s.g(mode, "mode");
        this.f3918a = composer;
        this.b = json;
        this.c = mode;
        this.d = mVarArr;
        this.e = json.b;
        this.f = json.f3798a;
        int iOrdinal = mode.ordinal();
        if (mVarArr != null) {
            ua.m mVar = mVarArr[iOrdinal];
            if (mVar == null && mVar == this) {
                return;
            }
            mVarArr[iOrdinal] = this;
        }
    }

    @Override // sa.b, sa.f
    public final sa.d beginStructure(ra.p descriptor) {
        ua.m mVar;
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        ua.b bVar = this.b;
        j0 j0VarN = pa.e.N(descriptor, bVar);
        char c = j0VarN.f3925j;
        g gVar = this.f3918a;
        gVar.e(c);
        gVar.a();
        String str = this.h;
        if (str != null) {
            String strH = this.f3919i;
            if (strH == null) {
                strH = descriptor.h();
            }
            gVar.b();
            encodeString(str);
            gVar.e(':');
            gVar.k();
            encodeString(strH);
            this.h = null;
            this.f3919i = null;
        }
        if (this.c == j0VarN) {
            return this;
        }
        ua.m[] mVarArr = this.d;
        return (mVarArr == null || (mVar = mVarArr[j0VarN.ordinal()]) == null) ? new e0(gVar, bVar, j0VarN, mVarArr) : mVar;
    }

    @Override // sa.b, sa.f
    public final void encodeBoolean(boolean z10) {
        if (this.g) {
            encodeString(String.valueOf(z10));
            return;
        }
        ((w) this.f3918a.f3922a).c(String.valueOf(z10));
    }

    @Override // sa.b, sa.f
    public final void encodeByte(byte b) {
        if (this.g) {
            encodeString(String.valueOf((int) b));
        } else {
            this.f3918a.d(b);
        }
    }

    @Override // sa.b, sa.f
    public final void encodeChar(char c) {
        encodeString(String.valueOf(c));
    }

    @Override // sa.b, sa.f
    public final void encodeDouble(double d) {
        boolean z10 = this.g;
        g gVar = this.f3918a;
        if (z10) {
            encodeString(String.valueOf(d));
        } else {
            ((w) gVar.f3922a).c(String.valueOf(d));
        }
        if (this.f.k) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw p9.a.b(gVar.f3922a.toString(), Double.valueOf(d));
        }
    }

    @Override // sa.b
    public final boolean encodeElement(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        int iOrdinal = this.c.ordinal();
        g gVar = this.f3918a;
        if (iOrdinal == 1) {
            if (!gVar.b) {
                gVar.e(',');
            }
            gVar.b();
            return true;
        }
        boolean z10 = false;
        if (iOrdinal == 2) {
            if (gVar.b) {
                this.g = true;
                gVar.b();
                return true;
            }
            if (i10 % 2 == 0) {
                gVar.e(',');
                gVar.b();
                z10 = true;
            } else {
                gVar.e(':');
                gVar.k();
            }
            this.g = z10;
            return true;
        }
        if (iOrdinal == 3) {
            if (i10 == 0) {
                this.g = true;
            }
            if (i10 == 1) {
                gVar.e(',');
                gVar.k();
                this.g = false;
            }
            return true;
        }
        if (!gVar.b) {
            gVar.e(',');
        }
        gVar.b();
        k.a aVar = s.f3929a;
        ua.b json = this.b;
        kotlin.jvm.internal.s.g(json, "json");
        s.d(descriptor, json);
        encodeString(descriptor.e(i10));
        gVar.e(':');
        gVar.k();
        return true;
    }

    @Override // sa.b, sa.f
    public final void encodeFloat(float f) {
        boolean z10 = this.g;
        g gVar = this.f3918a;
        if (z10) {
            encodeString(String.valueOf(f));
        } else {
            ((w) gVar.f3922a).c(String.valueOf(f));
        }
        if (this.f.k) {
            return;
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw p9.a.b(gVar.f3922a.toString(), Float.valueOf(f));
        }
    }

    @Override // sa.b, sa.f
    public final sa.f encodeInline(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        boolean zA = f0.a(descriptor);
        j0 j0Var = this.c;
        ua.b bVar = this.b;
        g hVar = this.f3918a;
        if (zA) {
            if (!(hVar instanceof i)) {
                hVar = new i(hVar.f3922a, this.g);
            }
            return new e0(hVar, bVar, j0Var, (ua.m[]) null);
        }
        if (descriptor.isInline() && descriptor.equals(ua.j.f3805a)) {
            if (!(hVar instanceof h)) {
                hVar = new h(hVar.f3922a, this.g);
            }
            return new e0(hVar, bVar, j0Var, (ua.m[]) null);
        }
        if (this.h == null) {
            return super.encodeInline(descriptor);
        }
        this.f3919i = descriptor.h();
        return this;
    }

    @Override // sa.b, sa.f
    public final void encodeInt(int i10) {
        if (this.g) {
            encodeString(String.valueOf(i10));
        } else {
            this.f3918a.f(i10);
        }
    }

    @Override // sa.b, sa.f
    public final void encodeLong(long j10) {
        if (this.g) {
            encodeString(String.valueOf(j10));
        } else {
            this.f3918a.g(j10);
        }
    }

    @Override // sa.b, sa.f
    public final void encodeNull() {
        this.f3918a.h("null");
    }

    @Override // sa.b, sa.d
    public final void encodeNullableSerializableElement(ra.p descriptor, int i10, pa.i serializer, Object obj) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        kotlin.jvm.internal.s.g(serializer, "serializer");
        if (obj != null || this.f.f) {
            super.encodeNullableSerializableElement(descriptor, i10, serializer, obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    @Override // sa.b, sa.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void encodeSerializableValue(pa.i r6, java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: va.e0.encodeSerializableValue(pa.i, java.lang.Object):void");
    }

    @Override // sa.b, sa.f
    public final void encodeShort(short s10) {
        if (this.g) {
            encodeString(String.valueOf((int) s10));
        } else {
            this.f3918a.i(s10);
        }
    }

    @Override // sa.b, sa.f
    public final void encodeString(String value) {
        kotlin.jvm.internal.s.g(value, "value");
        this.f3918a.j(value);
    }

    @Override // sa.b, sa.d
    public final void endStructure(ra.p descriptor) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        j0 j0Var = this.c;
        char c = j0Var.k;
        g gVar = this.f3918a;
        gVar.l();
        gVar.c();
        gVar.e(j0Var.k);
    }

    @Override // sa.f
    public final wa.d getSerializersModule() {
        return this.e;
    }

    @Override // sa.b, sa.d
    public final boolean shouldEncodeElementDefault(ra.p descriptor, int i10) {
        kotlin.jvm.internal.s.g(descriptor, "descriptor");
        return this.f.f3802a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e0(l output, ua.b json, j0 mode, ua.m[] modeReuseCache) {
        this(json.f3798a.e ? new j(output, json) : new g(output), json, mode, modeReuseCache);
        kotlin.jvm.internal.s.g(output, "output");
        kotlin.jvm.internal.s.g(json, "json");
        kotlin.jvm.internal.s.g(mode, "mode");
        kotlin.jvm.internal.s.g(modeReuseCache, "modeReuseCache");
    }
}
