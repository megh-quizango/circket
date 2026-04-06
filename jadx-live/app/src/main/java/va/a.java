package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3910a;
    public String c;
    public final u b = new u();
    public final StringBuilder d = new StringBuilder();

    public static /* synthetic */ void n(a aVar, String str, int i10, String str2, int i11) {
        if ((i11 & 2) != 0) {
            i10 = aVar.f3910a;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        aVar.m(i10, str, str2);
        throw null;
    }

    public final int a(CharSequence charSequence, int i10) {
        int i11 = i10 + 4;
        if (i11 < charSequence.length()) {
            this.d.append((char) (p(charSequence, i10 + 3) + (p(charSequence, i10) << 12) + (p(charSequence, i10 + 1) << 8) + (p(charSequence, i10 + 2) << 4)));
            return i11;
        }
        this.f3910a = i10;
        if (i11 < charSequence.length()) {
            return a(charSequence, this.f3910a);
        }
        n(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public abstract boolean b();

    public final void c(int i10, String str) {
        if (q().length() - i10 < str.length()) {
            n(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != (q().charAt(i10 + i11) | ' ')) {
                n(this, "Expected valid boolean literal prefix, but had '" + j() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f3910a = str.length() + i10;
    }

    public abstract String d();

    public abstract byte e();

    public final byte f(byte b) {
        byte bE = e();
        if (bE == b) {
            return bE;
        }
        o(b, true);
        throw null;
    }

    public abstract void g(char c);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01aa, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ab, code lost:
    
        n(r21, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b1, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01b7, code lost:
    
        throw new d9.o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01b8, code lost:
    
        if (r13 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01ba, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01bf, code lost:
    
        if (r14 == Long.MIN_VALUE) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c2, code lost:
    
        return -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c3, code lost:
    
        n(r21, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01c9, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01ca, code lost:
    
        n(r21, "Expected numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01cf, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010e, code lost:
    
        n(r21, "Unexpected symbol '" + r7 + "' in numeric literal", r6, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0127, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012c, code lost:
    
        if (r11 == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012e, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0130, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0131, code lost:
    
        if (r1 == r11) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0133, code lost:
    
        if (r13 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0137, code lost:
    
        if (r1 == (r11 - 1)) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x013f, code lost:
    
        if (r19 == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0141, code lost:
    
        if (r2 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014d, code lost:
    
        if (q().charAt(r11) != '\"') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014f, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0152, code lost:
    
        n(r21, "Expected closing quotation mark", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x015a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x015b, code lost:
    
        n(r21, "EOF", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0161, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0162, code lost:
    
        r21.f3910a = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0164, code lost:
    
        if (r20 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0166, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0169, code lost:
    
        if (r8 != 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x016b, code lost:
    
        r5 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0173, code lost:
    
        if (r8 != 1) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0175, code lost:
    
        r5 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x017a, code lost:
    
        r1 = r1 * r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x017f, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0185, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x018d, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018f, code lost:
    
        r14 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0191, code lost:
    
        n(r21, "Can't convert " + r1 + " to Long", 0, null, 6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long h() {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: va.a.h():long");
    }

    public final String i() {
        String str = this.c;
        if (str == null) {
            return d();
        }
        kotlin.jvm.internal.s.d(str);
        this.c = null;
        return str;
    }

    public final String j() {
        String strL;
        String str = this.c;
        if (str != null) {
            kotlin.jvm.internal.s.d(str);
            this.c = null;
            return str;
        }
        int iV = v();
        if (iV >= q().length() || iV == -1) {
            n(this, "EOF", iV, null, 4);
            throw null;
        }
        byte bJ = pa.e.j(q().charAt(iV));
        if (bJ == 1) {
            return i();
        }
        if (bJ != 0) {
            n(this, "Expected beginning of the string, but got " + q().charAt(iV), 0, null, 6);
            throw null;
        }
        boolean z10 = false;
        while (pa.e.j(q().charAt(iV)) == 0) {
            iV++;
            if (iV >= q().length()) {
                this.d.append((CharSequence) q(), this.f3910a, iV);
                int iU = u(iV);
                if (iU == -1) {
                    this.f3910a = iV;
                    return l(0, 0);
                }
                iV = iU;
                z10 = true;
            }
        }
        if (z10) {
            strL = l(this.f3910a, iV);
        } else {
            strL = q().subSequence(this.f3910a, iV).toString();
        }
        this.f3910a = iV;
        return strL;
    }

    public final String k() {
        String strJ = j();
        if (!kotlin.jvm.internal.s.b(strJ, "null") || q().charAt(this.f3910a - 1) == '\"') {
            return strJ;
        }
        n(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public final String l(int i10, int i11) {
        String strQ = q();
        StringBuilder sb = this.d;
        sb.append((CharSequence) strQ, i10, i11);
        String string = sb.toString();
        kotlin.jvm.internal.s.f(string, "toString(...)");
        sb.setLength(0);
        return string;
    }

    public final void m(int i10, String message, String hint) {
        kotlin.jvm.internal.s.g(message, "message");
        kotlin.jvm.internal.s.g(hint, "hint");
        String strConcat = hint.length() == 0 ? "" : "\n".concat(hint);
        StringBuilder sbT = a5.a.t(message, " at path: ");
        sbT.append(this.b.a());
        sbT.append(strConcat);
        throw p9.a.e(sbT.toString(), q(), i10);
    }

    public final void o(byte b, boolean z10) {
        String strO = pa.e.O(b);
        int i10 = z10 ? this.f3910a - 1 : this.f3910a;
        n(this, androidx.compose.ui.graphics.vector.a.l("Expected ", strO, ", but had '", (this.f3910a == q().length() || i10 < 0) ? "EOF" : String.valueOf(q().charAt(i10)), "' instead"), i10, null, 4);
        throw null;
    }

    public final int p(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        n(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public abstract String q();

    public abstract String r(String str, boolean z10);

    public byte s() {
        String strQ = q();
        int i10 = this.f3910a;
        while (true) {
            int iU = u(i10);
            if (iU == -1) {
                this.f3910a = iU;
                return (byte) 10;
            }
            char cCharAt = strQ.charAt(iU);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f3910a = iU;
                return pa.e.j(cCharAt);
            }
            i10 = iU + 1;
        }
    }

    public final String t(boolean z10) {
        String strI;
        byte bS = s();
        if (z10) {
            if (bS != 1 && bS != 0) {
                return null;
            }
            strI = j();
        } else {
            if (bS != 1) {
                return null;
            }
            strI = i();
        }
        this.c = strI;
        return strI;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonReader(source='");
        sb.append((Object) q());
        sb.append("', currentPosition=");
        return a5.a.m(sb, this.f3910a, ')');
    }

    public abstract int u(int i10);

    public abstract int v();

    public final boolean w() {
        int iV = v();
        String strQ = q();
        if (iV >= strQ.length() || iV == -1 || strQ.charAt(iV) != ',') {
            return false;
        }
        this.f3910a++;
        return true;
    }

    public final boolean x(boolean z10) {
        int iU = u(v());
        int length = q().length() - iU;
        if (length >= 4 && iU != -1) {
            int i10 = 0;
            while (true) {
                if (i10 < 4) {
                    if ("null".charAt(i10) != q().charAt(iU + i10)) {
                        break;
                    }
                    i10++;
                } else if (length <= 4 || pa.e.j(q().charAt(iU + 4)) != 0) {
                    if (z10) {
                        this.f3910a = iU + 4;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final void y(char c) {
        int i10 = this.f3910a;
        if (i10 > 0 && c == '\"') {
            try {
                this.f3910a = i10 - 1;
                String strJ = j();
                this.f3910a = i10;
                if (kotlin.jvm.internal.s.b(strJ, "null")) {
                    m(this.f3910a - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.f3910a = i10;
                throw th;
            }
        }
        o(pa.e.j(c), true);
        throw null;
    }
}
