package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f3922a;
    public boolean b;

    public g(l writer) {
        kotlin.jvm.internal.s.g(writer, "writer");
        this.f3922a = writer;
        this.b = true;
    }

    public void a() {
        this.b = true;
    }

    public void b() {
        this.b = false;
    }

    public void c() {
        this.b = false;
    }

    public void d(byte b) {
        ((w) this.f3922a).c(String.valueOf(b));
    }

    public final void e(char c) {
        w wVar = (w) this.f3922a;
        wVar.a(wVar.b, 1);
        char[] cArr = wVar.f3932a;
        int i10 = wVar.b;
        wVar.b = i10 + 1;
        cArr[i10] = c;
    }

    public void f(int i10) {
        ((w) this.f3922a).c(String.valueOf(i10));
    }

    public void g(long j10) {
        ((w) this.f3922a).c(String.valueOf(j10));
    }

    public final void h(String v10) {
        kotlin.jvm.internal.s.g(v10, "v");
        ((w) this.f3922a).c(v10);
    }

    public void i(short s10) {
        ((w) this.f3922a).c(String.valueOf(s10));
    }

    public void j(String value) {
        byte b;
        kotlin.jvm.internal.s.g(value, "value");
        w wVar = (w) this.f3922a;
        wVar.a(wVar.b, value.length() + 2);
        char[] cArr = wVar.f3932a;
        int i10 = wVar.b;
        int i11 = i10 + 1;
        cArr[i10] = '\"';
        int length = value.length();
        value.getChars(0, length, cArr, i11);
        int i12 = length + i11;
        int i13 = i11;
        while (i13 < i12) {
            char c = cArr[i13];
            byte[] bArr = i0.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = value.length();
                for (int i14 = i13 - i11; i14 < length2; i14++) {
                    wVar.a(i13, 2);
                    char cCharAt = value.charAt(i14);
                    byte[] bArr2 = i0.b;
                    if (cCharAt >= bArr2.length || (b = bArr2[cCharAt]) == 0) {
                        int i15 = i13 + 1;
                        wVar.f3932a[i13] = cCharAt;
                        i13 = i15;
                    } else {
                        if (b == 1) {
                            String str = i0.f3923a[cCharAt];
                            kotlin.jvm.internal.s.d(str);
                            wVar.a(i13, str.length());
                            str.getChars(0, str.length(), wVar.f3932a, i13);
                            int length3 = str.length() + i13;
                            wVar.b = length3;
                            i13 = length3;
                        } else {
                            char[] cArr2 = wVar.f3932a;
                            cArr2[i13] = '\\';
                            cArr2[i13 + 1] = (char) b;
                            i13 += 2;
                            wVar.b = i13;
                        }
                    }
                }
                wVar.a(i13, 1);
                wVar.f3932a[i13] = '\"';
                wVar.b = i13 + 1;
                return;
            }
            i13++;
        }
        cArr[i12] = '\"';
        wVar.b = i12 + 1;
    }

    public void k() {
    }

    public void l() {
    }
}
