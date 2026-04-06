package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzgwv {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean[] zzh;
    private final boolean zzi;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzgwv(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i10 = 0; i10 < cArr.length; i10++) {
            char c = cArr[i10];
            boolean z10 = true;
            zzgrc.zzc(c < 128, "Non-ASCII character: %s", c);
            if (bArr[c] != -1) {
                z10 = false;
            }
            zzgrc.zzc(z10, "Duplicate character: %s", c);
            bArr[c] = (byte) i10;
        }
        this(str, cArr, bArr, false);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzgwv) {
            zzgwv zzgwvVar = (zzgwv) obj;
            if (this.zzi == zzgwvVar.zzi && Arrays.equals(this.zzf, zzgwvVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + (true != this.zzi ? 1237 : 1231);
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int i10) {
        return this.zzf[i10];
    }

    public final boolean zzb(int i10) {
        return this.zzh[i10 % this.zzc];
    }

    public final int zzc(char c) throws zzgwy {
        if (c > 127) {
            throw new zzgwy("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
        }
        byte b = this.zzg[c];
        if (b != -1) {
            return b;
        }
        if (c <= ' ' || c == 127) {
            throw new zzgwy("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c))));
        }
        throw new zzgwy(androidx.compose.foundation.b.n(c, "Unrecognized character: ", new StringBuilder(String.valueOf(c).length() + 24)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    public final zzgwv zzd() {
        boolean z10;
        int i10 = 0;
        while (true) {
            char[] cArr = this.zzf;
            int length = cArr.length;
            if (i10 >= length) {
                return this;
            }
            if (zzgql.zzd(cArr[i10])) {
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z10 = false;
                        break;
                    }
                    if (zzgql.zzc(cArr[i11])) {
                        z10 = true;
                        break;
                    }
                    i11++;
                }
                zzgrc.zzj(!z10, "Cannot call lowerCase() on a mixed-case alphabet");
                char[] cArr2 = new char[cArr.length];
                for (int i12 = 0; i12 < cArr.length; i12++) {
                    char c = cArr[i12];
                    if (zzgql.zzd(c)) {
                        c ^= 32;
                    }
                    cArr2[i12] = (char) c;
                }
                zzgwv zzgwvVar = new zzgwv(this.zze.concat(".lowerCase()"), cArr2);
                if (!this.zzi || zzgwvVar.zzi) {
                    return zzgwvVar;
                }
                byte[] bArr = zzgwvVar.zzg;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                for (int i13 = 65; i13 <= 90; i13++) {
                    int i14 = i13 | 32;
                    byte b = bArr[i13];
                    byte b5 = bArr[i14];
                    if (b == -1) {
                        bArrCopyOf[i13] = b5;
                    } else {
                        char c10 = (char) i13;
                        char c11 = (char) i14;
                        if (b5 != -1) {
                            throw new IllegalStateException(zzgrt.zzd("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c10), Character.valueOf(c11)));
                        }
                        bArrCopyOf[i14] = b;
                    }
                }
                return new zzgwv(zzgwvVar.zze.concat(".ignoreCase()"), zzgwvVar.zzf, bArrCopyOf, true);
            }
            i10++;
        }
    }

    public final boolean zze(char c) {
        byte[] bArr = this.zzg;
        return bArr.length > 61 && bArr[61] != -1;
    }

    public final /* synthetic */ char[] zzf() {
        return this.zzf;
    }

    private zzgwv(String str, char[] cArr, byte[] bArr, boolean z10) {
        this.zze = str;
        cArr.getClass();
        this.zzf = cArr;
        try {
            int length = cArr.length;
            int iZza = zzgxs.zza(length, RoundingMode.UNNECESSARY);
            this.zzb = iZza;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iZza);
            int i10 = 1 << (3 - iNumberOfTrailingZeros);
            this.zzc = i10;
            this.zzd = iZza >> iNumberOfTrailingZeros;
            this.zza = length - 1;
            this.zzg = bArr;
            boolean[] zArr = new boolean[i10];
            for (int i11 = 0; i11 < this.zzd; i11++) {
                zArr[zzgxs.zzb(i11 * 8, this.zzb, RoundingMode.CEILING)] = true;
            }
            this.zzh = zArr;
            this.zzi = z10;
        } catch (ArithmeticException e) {
            int length2 = cArr.length;
            throw new IllegalArgumentException(androidx.compose.ui.graphics.vector.a.m(new StringBuilder(String.valueOf(length2).length() + 24), "Illegal alphabet length ", length2), e);
        }
    }
}
