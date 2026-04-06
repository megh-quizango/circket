package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zziep extends zzieo {
    @Override // com.google.android.gms.internal.ads.zzieo
    public final int zzb(int i10, byte[] bArr, int i11, int i12) {
        while (i11 < i12 && bArr[i11] >= 0) {
            i11++;
        }
        if (i11 >= i12) {
            return 0;
        }
        while (i11 < i12) {
            int i13 = i11 + 1;
            byte b = bArr[i11];
            if (b >= 0) {
                i11 = i13;
            } else {
                if (b < -32) {
                    if (i13 >= i12) {
                        return b;
                    }
                    if (b >= -62) {
                        i11 += 2;
                        if (bArr[i13] > -65) {
                        }
                    }
                    return -1;
                }
                if (b >= -16) {
                    if (i13 >= i12 - 2) {
                        return zzier.zzf(bArr, i13, i12);
                    }
                    int i14 = i11 + 2;
                    byte b5 = bArr[i13];
                    if (b5 <= -65) {
                        if ((((b5 + 112) + (b << 28)) >> 30) == 0) {
                            int i15 = i11 + 3;
                            if (bArr[i14] <= -65) {
                                i11 += 4;
                                if (bArr[i15] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                if (i13 >= i12 - 1) {
                    return zzier.zzf(bArr, i13, i12);
                }
                int i16 = i11 + 2;
                byte b10 = bArr[i13];
                if (b10 > -65 || (b == -32 && b10 < -96)) {
                    return -1;
                }
                if (b == -19 && b10 >= -96) {
                    return -1;
                }
                i11 += 3;
                if (bArr[i16] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }
}
