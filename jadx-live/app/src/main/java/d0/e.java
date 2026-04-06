package d0;

import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends d {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ByteString f1775u = ByteString.encodeUtf8("'\\");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final ByteString f1776v = ByteString.encodeUtf8("\"\\");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ByteString f1777w = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");
    public final BufferedSource o;
    public final Buffer p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1778q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f1779r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1780s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f1781t;

    static {
        ByteString.encodeUtf8("\n\r");
        ByteString.encodeUtf8("*/");
    }

    public e(BufferedSource bufferedSource) {
        this.k = new int[32];
        this.l = new String[32];
        this.m = new int[32];
        this.f1778q = 0;
        if (bufferedSource == null) {
            throw new NullPointerException("source == null");
        }
        this.o = bufferedSource;
        this.p = bufferedSource.buffer();
        k(6);
    }

    @Override // d0.d
    public final void a() {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 3) {
            k(1);
            this.m[this.f1774j - 1] = 0;
            this.f1778q = 0;
        } else {
            throw new a("Expected BEGIN_ARRAY but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
        }
    }

    @Override // d0.d
    public final void b() {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 1) {
            k(3);
            this.f1778q = 0;
        } else {
            throw new a("Expected BEGIN_OBJECT but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
        }
    }

    @Override // d0.d
    public final void c() {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ != 4) {
            throw new a("Expected END_ARRAY but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
        }
        int i10 = this.f1774j;
        this.f1774j = i10 - 1;
        int[] iArr = this.m;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f1778q = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f1778q = 0;
        this.k[0] = 8;
        this.f1774j = 1;
        this.p.clear();
        this.o.close();
    }

    @Override // d0.d
    public final void d() {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ != 2) {
            throw new a("Expected END_OBJECT but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
        }
        int i10 = this.f1774j;
        int i11 = i10 - 1;
        this.f1774j = i11;
        this.l[i11] = null;
        int[] iArr = this.m;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f1778q = 0;
    }

    @Override // d0.d
    public final boolean e() throws EOFException, b {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        return (iQ == 2 || iQ == 4 || iQ == 18) ? false : true;
    }

    @Override // d0.d
    public final boolean f() throws EOFException, b {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 5) {
            this.f1778q = 0;
            int[] iArr = this.m;
            int i10 = this.f1774j - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iQ == 6) {
            this.f1778q = 0;
            int[] iArr2 = this.m;
            int i11 = this.f1774j - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return false;
        }
        throw new a("Expected a boolean but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
    }

    @Override // d0.d
    public final double g() {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 16) {
            this.f1778q = 0;
            int[] iArr = this.m;
            int i10 = this.f1774j - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f1779r;
        }
        if (iQ == 17) {
            this.f1781t = this.p.readUtf8(this.f1780s);
        } else if (iQ == 9) {
            this.f1781t = v(f1776v);
        } else if (iQ == 8) {
            this.f1781t = v(f1775u);
        } else if (iQ == 10) {
            this.f1781t = w();
        } else if (iQ != 11) {
            throw new a("Expected a double but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
        }
        this.f1778q = 11;
        try {
            double d = Double.parseDouble(this.f1781t);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new b("JSON forbids NaN and infinities: " + d + " at path " + getPath());
            }
            this.f1781t = null;
            this.f1778q = 0;
            int[] iArr2 = this.m;
            int i11 = this.f1774j - 1;
            iArr2[i11] = iArr2[i11] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new a("Expected a double but was " + this.f1781t + " at path " + getPath(), 0);
        }
    }

    @Override // d0.d
    public final int h() {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 16) {
            long j10 = this.f1779r;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f1778q = 0;
                int[] iArr = this.m;
                int i11 = this.f1774j - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new a("Expected an int but was " + this.f1779r + " at path " + getPath(), 0);
        }
        if (iQ == 17) {
            this.f1781t = this.p.readUtf8(this.f1780s);
        } else if (iQ == 9 || iQ == 8) {
            String strV = iQ == 9 ? v(f1776v) : v(f1775u);
            this.f1781t = strV;
            try {
                int i12 = Integer.parseInt(strV);
                this.f1778q = 0;
                int[] iArr2 = this.m;
                int i13 = this.f1774j - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iQ != 11) {
            throw new a("Expected an int but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
        }
        this.f1778q = 11;
        try {
            double d = Double.parseDouble(this.f1781t);
            int i14 = (int) d;
            if (i14 != d) {
                throw new a("Expected an int but was " + this.f1781t + " at path " + getPath(), 0);
            }
            this.f1781t = null;
            this.f1778q = 0;
            int[] iArr3 = this.m;
            int i15 = this.f1774j - 1;
            iArr3[i15] = iArr3[i15] + 1;
            return i14;
        } catch (NumberFormatException unused2) {
            throw new a("Expected an int but was " + this.f1781t + " at path " + getPath(), 0);
        }
    }

    @Override // d0.d
    public final String i() {
        String utf8;
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 10) {
            utf8 = w();
        } else if (iQ == 9) {
            utf8 = v(f1776v);
        } else if (iQ == 8) {
            utf8 = v(f1775u);
        } else if (iQ == 11) {
            utf8 = this.f1781t;
            this.f1781t = null;
        } else if (iQ == 16) {
            utf8 = Long.toString(this.f1779r);
        } else {
            if (iQ != 17) {
                throw new a("Expected a string but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
            }
            utf8 = this.p.readUtf8(this.f1780s);
        }
        this.f1778q = 0;
        int[] iArr = this.m;
        int i10 = this.f1774j - 1;
        iArr[i10] = iArr[i10] + 1;
        return utf8;
    }

    @Override // d0.d
    public final int j() throws EOFException, b {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        switch (iQ) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
            case 15:
                return 5;
            case 16:
            case 17:
                return 7;
            case 18:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    @Override // d0.d
    public final int l(c cVar) {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ < 12 || iQ > 15) {
            return -1;
        }
        if (iQ == 15) {
            return r(this.f1781t, cVar);
        }
        int iSelect = this.o.select((Options) cVar.l);
        if (iSelect != -1) {
            this.f1778q = 0;
            this.l[this.f1774j - 1] = ((String[]) cVar.k)[iSelect];
            return iSelect;
        }
        String str = this.l[this.f1774j - 1];
        String strT = t();
        int iR = r(strT, cVar);
        if (iR == -1) {
            this.f1778q = 15;
            this.f1781t = strT;
            this.l[this.f1774j - 1] = str;
        }
        return iR;
    }

    @Override // d0.d
    public final void m() {
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 14) {
            long jIndexOfElement = this.o.indexOfElement(f1777w);
            Buffer buffer = this.p;
            if (jIndexOfElement == -1) {
                jIndexOfElement = buffer.size();
            }
            buffer.skip(jIndexOfElement);
        } else if (iQ == 13) {
            y(f1776v);
        } else if (iQ == 12) {
            y(f1775u);
        } else if (iQ != 15) {
            throw new a("Expected a name but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
        }
        this.f1778q = 0;
        this.l[this.f1774j - 1] = "null";
    }

    @Override // d0.d
    public final void n() {
        int i10 = 0;
        do {
            int iQ = this.f1778q;
            if (iQ == 0) {
                iQ = q();
            }
            if (iQ == 3) {
                k(1);
            } else if (iQ == 1) {
                k(3);
            } else {
                if (iQ == 4) {
                    i10--;
                    if (i10 < 0) {
                        throw new a("Expected a value but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
                    }
                    this.f1774j--;
                } else if (iQ == 2) {
                    i10--;
                    if (i10 < 0) {
                        throw new a("Expected a value but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
                    }
                    this.f1774j--;
                } else {
                    Buffer buffer = this.p;
                    if (iQ == 14 || iQ == 10) {
                        long jIndexOfElement = this.o.indexOfElement(f1777w);
                        if (jIndexOfElement == -1) {
                            jIndexOfElement = buffer.size();
                        }
                        buffer.skip(jIndexOfElement);
                    } else if (iQ == 9 || iQ == 13) {
                        y(f1776v);
                    } else if (iQ == 8 || iQ == 12) {
                        y(f1775u);
                    } else if (iQ == 17) {
                        buffer.skip(this.f1780s);
                    } else if (iQ == 18) {
                        throw new a("Expected a value but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
                    }
                }
                this.f1778q = 0;
            }
            i10++;
            this.f1778q = 0;
        } while (i10 != 0);
        int[] iArr = this.m;
        int i11 = this.f1774j - 1;
        iArr[i11] = iArr[i11] + 1;
        this.l[i11] = "null";
    }

    public final void p() throws b {
        o("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x0195, code lost:
    
        if (s(r10) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0197, code lost:
    
        if (r1 != 2) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0199, code lost:
    
        if (r4 == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x019f, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01a1, code lost:
    
        if (r13 == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01a5, code lost:
    
        if (r8 != r17) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01a7, code lost:
    
        if (r13 != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01a9, code lost:
    
        if (r13 == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01ac, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01ad, code lost:
    
        r22.f1779r = r8;
        r7.skip(r2);
        r9 = 16;
        r22.f1778q = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01b8, code lost:
    
        if (r1 == 2) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01bb, code lost:
    
        if (r1 == 4) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01be, code lost:
    
        if (r1 != 7) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01c0, code lost:
    
        r22.f1780s = r2;
        r9 = 17;
        r22.f1778q = 17;
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01ed A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int q() throws java.io.EOFException, d0.b {
        /*
            Method dump skipped, instruction units count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.e.q():int");
    }

    public final int r(String str, c cVar) {
        int length = ((String[]) cVar.k).length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(((String[]) cVar.k)[i10])) {
                this.f1778q = 0;
                this.l[this.f1774j - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    public final boolean s(int i10) throws b {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        p();
        throw null;
    }

    public final String t() throws IOException {
        String strV;
        int iQ = this.f1778q;
        if (iQ == 0) {
            iQ = q();
        }
        if (iQ == 14) {
            strV = w();
        } else if (iQ == 13) {
            strV = v(f1776v);
        } else if (iQ == 12) {
            strV = v(f1775u);
        } else {
            if (iQ != 15) {
                throw new a("Expected a name but was " + com.google.android.gms.ads.internal.client.a.x(j()) + " at path " + getPath(), 0);
            }
            strV = this.f1781t;
        }
        this.f1778q = 0;
        this.l[this.f1774j - 1] = strV;
        return strV;
    }

    public final String toString() {
        return "JsonReader(" + this.o + ")";
    }

    public final int u(boolean z10) throws EOFException, b {
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            BufferedSource bufferedSource = this.o;
            if (!bufferedSource.request(i11)) {
                if (z10) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j10 = i10;
            Buffer buffer = this.p;
            byte b = buffer.getByte(j10);
            if (b != 10 && b != 32 && b != 13 && b != 9) {
                buffer.skip(j10);
                if (b == 47) {
                    if (bufferedSource.request(2L)) {
                        p();
                        throw null;
                    }
                } else if (b == 35) {
                    p();
                    throw null;
                }
                return b;
            }
            i10 = i11;
        }
    }

    public final String v(ByteString byteString) throws IOException {
        StringBuilder sb = null;
        while (true) {
            long jIndexOfElement = this.o.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                o("Unterminated string");
                throw null;
            }
            Buffer buffer = this.p;
            if (buffer.getByte(jIndexOfElement) != 92) {
                if (sb == null) {
                    String utf8 = buffer.readUtf8(jIndexOfElement);
                    buffer.readByte();
                    return utf8;
                }
                sb.append(buffer.readUtf8(jIndexOfElement));
                buffer.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(buffer.readUtf8(jIndexOfElement));
            buffer.readByte();
            sb.append(x());
        }
    }

    public final String w() throws IOException {
        long jIndexOfElement = this.o.indexOfElement(f1777w);
        Buffer buffer = this.p;
        return jIndexOfElement != -1 ? buffer.readUtf8(jIndexOfElement) : buffer.readUtf8();
    }

    public final char x() throws EOFException, b {
        int i10;
        BufferedSource bufferedSource = this.o;
        if (!bufferedSource.request(1L)) {
            o("Unterminated escape sequence");
            throw null;
        }
        Buffer buffer = this.p;
        byte b = buffer.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            o("Invalid escape sequence: \\" + ((char) b));
            throw null;
        }
        if (!bufferedSource.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            byte b5 = buffer.getByte(i11);
            char c10 = (char) (c << 4);
            if (b5 >= 48 && b5 <= 57) {
                i10 = b5 - 48;
            } else if (b5 >= 97 && b5 <= 102) {
                i10 = b5 - 87;
            } else {
                if (b5 < 65 || b5 > 70) {
                    o("\\u" + buffer.readUtf8(4L));
                    throw null;
                }
                i10 = b5 - 55;
            }
            c = (char) (i10 + c10);
        }
        buffer.skip(4L);
        return c;
    }

    public final void y(ByteString byteString) throws IOException {
        while (true) {
            long jIndexOfElement = this.o.indexOfElement(byteString);
            if (jIndexOfElement == -1) {
                o("Unterminated string");
                throw null;
            }
            Buffer buffer = this.p;
            if (buffer.getByte(jIndexOfElement) != 92) {
                buffer.skip(jIndexOfElement + 1);
                return;
            } else {
                buffer.skip(jIndexOfElement + 1);
                x();
            }
        }
    }
}
