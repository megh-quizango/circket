package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends g0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String source) {
        super(source);
        kotlin.jvm.internal.s.g(source, "source");
    }

    @Override // va.g0, va.a
    public final boolean b() {
        char cCharAt;
        int iV = v();
        String str = this.e;
        return (iV >= str.length() || iV == -1 || (cCharAt = str.charAt(iV)) == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
    }

    @Override // va.g0, va.a
    public final byte e() {
        int iV = v();
        String str = this.e;
        if (iV >= str.length() || iV == -1) {
            return (byte) 10;
        }
        this.f3910a = iV + 1;
        return pa.e.j(str.charAt(iV));
    }

    @Override // va.g0, va.a
    public final void g(char c) {
        int iV = v();
        String str = this.e;
        if (iV >= str.length() || iV == -1) {
            this.f3910a = -1;
            y(c);
            throw null;
        }
        char cCharAt = str.charAt(iV);
        this.f3910a = iV + 1;
        if (cCharAt == c) {
            return;
        }
        y(c);
        throw null;
    }

    @Override // va.a
    public final byte s() {
        int iV = v();
        String str = this.e;
        if (iV >= str.length() || iV == -1) {
            return (byte) 10;
        }
        this.f3910a = iV;
        return pa.e.j(str.charAt(iV));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        r8.f3910a = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
    
        return r0;
     */
    @Override // va.g0, va.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int v() {
        /*
            r8 = this;
            int r0 = r8.f3910a
            r1 = -1
            if (r0 != r1) goto L6
            return r0
        L6:
            java.lang.String r2 = r8.e
            int r3 = r2.length()
            if (r0 >= r3) goto L67
            char r3 = r2.charAt(r0)
            r4 = 32
            if (r3 == r4) goto L64
            r4 = 10
            if (r3 == r4) goto L64
            r5 = 13
            if (r3 == r5) goto L64
            r5 = 9
            if (r3 != r5) goto L23
            goto L64
        L23:
            r5 = 47
            if (r3 != r5) goto L67
            int r3 = r0 + 1
            int r6 = r2.length()
            if (r3 >= r6) goto L67
            char r3 = r2.charAt(r3)
            r6 = 42
            r7 = 4
            if (r3 == r6) goto L48
            if (r3 == r5) goto L3b
            goto L67
        L3b:
            int r0 = r0 + 2
            int r0 = ba.a0.z(r2, r4, r0, r7)
            if (r0 != r1) goto L64
            int r0 = r2.length()
            goto L6
        L48:
            int r0 = r0 + 2
        */
        //  java.lang.String r3 = "*/"
        /*
            r4 = 0
            int r0 = ba.a0.A(r2, r3, r0, r4, r7)
            if (r0 == r1) goto L56
            int r0 = r0 + 2
            goto L6
        L56:
            int r0 = r2.length()
            r8.f3910a = r0
        */
        //  java.lang.String r0 = "Expected end of the block comment: \"*/\", but had EOF instead"
        /*
            r1 = 6
            r2 = 0
            va.a.n(r8, r0, r4, r2, r1)
            throw r2
        L64:
            int r0 = r0 + 1
            goto L6
        L67:
            r8.f3910a = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: va.h0.v():int");
    }
}
