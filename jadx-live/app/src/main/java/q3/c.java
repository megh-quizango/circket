package q3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends e {
    /* JADX WARN: Illegal instructions before constructor call */
    public c(String str, String str2) {
        char[] charArray = str2.toCharArray();
        super(new a(str, charArray), (Character) '=');
        com.bumptech.glide.d.m(charArray.length == 64);
    }

    @Override // q3.e
    public final int a(byte[] bArr, CharSequence charSequence) throws d {
        CharSequence charSequenceD = d(charSequence);
        int length = charSequenceD.length();
        a aVar = this.f2928a;
        if (!aVar.h[length % aVar.e]) {
            throw new d("Invalid input length " + charSequenceD.length());
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < charSequenceD.length()) {
            int i12 = i10 + 2;
            int iA = (aVar.a(charSequenceD.charAt(i10 + 1)) << 12) | (aVar.a(charSequenceD.charAt(i10)) << 18);
            int i13 = i11 + 1;
            bArr[i11] = (byte) (iA >>> 16);
            if (i12 < charSequenceD.length()) {
                int i14 = i10 + 3;
                int iA2 = iA | (aVar.a(charSequenceD.charAt(i12)) << 6);
                int i15 = i11 + 2;
                bArr[i13] = (byte) ((iA2 >>> 8) & 255);
                if (i14 < charSequenceD.length()) {
                    i10 += 4;
                    i11 += 3;
                    bArr[i15] = (byte) ((iA2 | aVar.a(charSequenceD.charAt(i14))) & 255);
                } else {
                    i11 = i15;
                    i10 = i14;
                }
            } else {
                i11 = i13;
                i10 = i12;
            }
        }
        return i11;
    }

    @Override // q3.e
    public final void c(StringBuilder sb, byte[] bArr, int i10) {
        int i11 = 0;
        com.bumptech.glide.d.y(0, i10, bArr.length);
        for (int i12 = i10; i12 >= 3; i12 -= 3) {
            int i13 = i11 + 2;
            int i14 = ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11] & 255) << 16);
            i11 += 3;
            int i15 = i14 | (bArr[i13] & 255);
            a aVar = this.f2928a;
            char[] cArr = aVar.b;
            char[] cArr2 = aVar.b;
            sb.append(cArr[i15 >>> 18]);
            sb.append(cArr2[(i15 >>> 12) & 63]);
            sb.append(cArr2[(i15 >>> 6) & 63]);
            sb.append(cArr2[i15 & 63]);
        }
        if (i11 < i10) {
            b(sb, bArr, i11, i10 - i11);
        }
    }
}
