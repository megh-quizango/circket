package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeyg implements zzfav {
    private final Boolean zza;

    public zzeyg(Boolean bool) {
        this.zza = bool;
    }

    @Override // com.google.android.gms.internal.ads.zzfav
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Boolean bool = this.zza;
        zzdah zzdahVar = (zzdah) obj;
        if (bool != null) {
            zzdahVar.zza.putBoolean("hw_accel", bool.booleanValue());
        }
    }
}
