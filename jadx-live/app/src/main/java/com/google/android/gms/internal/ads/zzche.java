package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzche extends zzatf {
    static final zzche zzb = new zzche();

    @Override // com.google.android.gms.internal.ads.zzatf
    public final zzatj zza(String str, byte[] bArr, String str2) {
        return "moov".equals(str) ? new zzatl() : "mvhd".equals(str) ? new zzatm() : new zzatn(str);
    }
}
