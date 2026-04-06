package q3;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class e {
    public static final b e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f2928a;
    public final Character b;
    public volatile e c;
    public volatile e d;

    static {
        new c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new e("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new e("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        e = new b(new a("base16()", "0123456789ABCDEF".toCharArray()));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(q3.a r3, java.lang.Character r4) {
        /*
            r2 = this;
            r2.<init>()
            r2.f2928a = r3
            if (r4 == 0) goto L17
            char r0 = r4.charValue()
            byte[] r3 = r3.g
            int r1 = r3.length
            if (r0 >= r1) goto L17
            r3 = r3[r0]
            r0 = -1
            if (r3 == r0) goto L17
            r3 = 0
            goto L18
        L17:
            r3 = 1
        L18:
            java.lang.String r0 = "Padding character %s was already in alphabet"
            com.bumptech.glide.d.r(r3, r0, r4)
            r2.b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.e.<init>(q3.a, java.lang.Character):void");
    }

    public int a(byte[] bArr, CharSequence charSequence) {
        CharSequence charSequenceD = d(charSequence);
        int length = charSequenceD.length();
        a aVar = this.f2928a;
        boolean[] zArr = aVar.h;
        int i10 = aVar.d;
        int i11 = aVar.e;
        if (!zArr[length % i11]) {
            throw new d("Invalid input length " + charSequenceD.length());
        }
        int i12 = 0;
        for (int i13 = 0; i13 < charSequenceD.length(); i13 += i11) {
            long jA = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                jA <<= i10;
                if (i13 + i15 < charSequenceD.length()) {
                    jA |= (long) aVar.a(charSequenceD.charAt(i14 + i13));
                    i14++;
                }
            }
            int i16 = aVar.f;
            int i17 = (i16 * 8) - (i14 * i10);
            int i18 = (i16 - 1) * 8;
            while (i18 >= i17) {
                bArr[i12] = (byte) ((jA >>> i18) & 255);
                i18 -= 8;
                i12++;
            }
        }
        return i12;
    }

    public final void b(StringBuilder sb, byte[] bArr, int i10, int i11) {
        com.bumptech.glide.d.y(i10, i10 + i11, bArr.length);
        a aVar = this.f2928a;
        int i12 = aVar.f;
        int i13 = aVar.d;
        int i14 = 0;
        com.bumptech.glide.d.m(i11 <= i12);
        long j10 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            j10 = (j10 | ((long) (bArr[i10 + i15] & 255))) << 8;
        }
        int i16 = ((i11 + 1) * 8) - i13;
        while (i14 < i11 * 8) {
            sb.append(aVar.b[((int) (j10 >>> (i16 - i14))) & aVar.c]);
            i14 += i13;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i14 < aVar.f * 8) {
                sb.append(ch.charValue());
                i14 += i13;
            }
        }
    }

    public void c(StringBuilder sb, byte[] bArr, int i10) {
        int i11 = 0;
        com.bumptech.glide.d.y(0, i10, bArr.length);
        while (i11 < i10) {
            a aVar = this.f2928a;
            b(sb, bArr, i11, Math.min(aVar.f, i10 - i11));
            i11 += aVar.f;
        }
    }

    public final CharSequence d(CharSequence charSequence) {
        charSequence.getClass();
        Character ch = this.b;
        if (ch == null) {
            return charSequence;
        }
        char cCharValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f2928a.equals(eVar.f2928a) && Objects.equals(this.b, eVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2928a.hashCode() ^ Objects.hashCode(this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        a aVar = this.f2928a;
        sb.append(aVar);
        if (8 % aVar.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public e(String str, String str2) {
        this(new a(str, str2.toCharArray()), (Character) '=');
    }
}
