package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzgom extends zzgou {
    private String zza;
    private String zzb;

    @Override // com.google.android.gms.internal.ads.zzgou
    public final zzgou zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgou
    public final zzgou zzb(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgou
    public final zzgov zzc() {
        return new zzgon(this.zza, this.zzb, null);
    }
}
