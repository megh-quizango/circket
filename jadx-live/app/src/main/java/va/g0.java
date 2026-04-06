package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class g0 extends a {
    public final String e;

    public g0(String source) {
        kotlin.jvm.internal.s.g(source, "source");
        this.e = source;
    }

    @Override // va.a
    public boolean b() {
        int i10 = this.f3910a;
        if (i10 == -1) {
            return false;
        }
        while (true) {
            String str = this.e;
            if (i10 >= str.length()) {
                this.f3910a = i10;
                return false;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f3910a = i10;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i10++;
        }
    }

    @Override // va.a
    public final String d() {
        g('\"');
        int i10 = this.f3910a;
        String str = this.e;
        int iZ = ba.a0.z(str, '\"', i10, 4);
        if (iZ == -1) {
            j();
            o((byte) 1, false);
            throw null;
        }
        int i11 = i10;
        while (i11 < iZ) {
            if (str.charAt(i11) == '\\') {
                int iU = this.f3910a;
                char cCharAt = str.charAt(i11);
                boolean z10 = false;
                while (cCharAt != '\"') {
                    StringBuilder sb = this.d;
                    if (cCharAt == '\\') {
                        sb.append((CharSequence) q(), iU, i11);
                        int iU2 = u(i11 + 1);
                        if (iU2 == -1) {
                            a.n(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iA = iU2 + 1;
                        char cCharAt2 = str.charAt(iU2);
                        if (cCharAt2 == 'u') {
                            iA = a(str, iA);
                        } else {
                            char c = cCharAt2 < 'u' ? f.f3920a[cCharAt2] : (char) 0;
                            if (c == 0) {
                                a.n(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        iU = u(iA);
                        if (iU == -1) {
                            a.n(this, "Unexpected EOF", iU, null, 4);
                            throw null;
                        }
                    } else {
                        i11++;
                        if (i11 >= str.length()) {
                            sb.append((CharSequence) q(), iU, i11);
                            iU = u(i11);
                            if (iU == -1) {
                                a.n(this, "Unexpected EOF", iU, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            cCharAt = str.charAt(i11);
                        }
                    }
                    i11 = iU;
                    z10 = true;
                    cCharAt = str.charAt(i11);
                }
                String string = !z10 ? q().subSequence(iU, i11).toString() : l(iU, i11);
                this.f3910a = i11 + 1;
                return string;
            }
            i11++;
        }
        this.f3910a = iZ + 1;
        String strSubstring = str.substring(i10, iZ);
        kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        r4.f3910a = r3.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
    
        return 10;
     */
    @Override // va.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte e() {
        /*
            r4 = this;
            int r0 = r4.f3910a
        L2:
            r1 = -1
            r2 = 10
            java.lang.String r3 = r4.e
            if (r0 == r1) goto L2d
            int r1 = r3.length()
            if (r0 >= r1) goto L2d
            int r1 = r0 + 1
            char r0 = r3.charAt(r0)
            r3 = 32
            if (r0 == r3) goto L2b
            if (r0 == r2) goto L2b
            r2 = 13
            if (r0 == r2) goto L2b
            r2 = 9
            if (r0 != r2) goto L24
            goto L2b
        L24:
            r4.f3910a = r1
            byte r0 = pa.e.j(r0)
            return r0
        L2b:
            r0 = r1
            goto L2
        L2d:
            int r0 = r3.length()
            r4.f3910a = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: va.g0.e():byte");
    }

    @Override // va.a
    public void g(char c) {
        int i10 = this.f3910a;
        if (i10 == -1) {
            y(c);
            throw null;
        }
        while (true) {
            String str = this.e;
            if (i10 >= str.length()) {
                this.f3910a = -1;
                y(c);
                throw null;
            }
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f3910a = i11;
                if (cCharAt == c) {
                    return;
                }
                y(c);
                throw null;
            }
            i10 = i11;
        }
    }

    @Override // va.a
    public final String q() {
        return this.e;
    }

    @Override // va.a
    public final String r(String keyToMatch, boolean z10) {
        kotlin.jvm.internal.s.g(keyToMatch, "keyToMatch");
        int i10 = this.f3910a;
        try {
            if (e() == 6 && kotlin.jvm.internal.s.b(t(z10), keyToMatch)) {
                this.c = null;
                if (e() == 5) {
                    return t(z10);
                }
            }
            return null;
        } finally {
            this.f3910a = i10;
            this.c = null;
        }
    }

    @Override // va.a
    public final int u(int i10) {
        if (i10 < this.e.length()) {
            return i10;
        }
        return -1;
    }

    @Override // va.a
    public int v() {
        char cCharAt;
        int i10 = this.f3910a;
        if (i10 == -1) {
            return i10;
        }
        while (true) {
            String str = this.e;
            if (i10 >= str.length() || !((cCharAt = str.charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i10++;
        }
        this.f3910a = i10;
        return i10;
    }
}
