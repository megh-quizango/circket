package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzgvv extends zzgse {
    final transient zzgru zza;

    public zzgvv(Map map, zzgru zzgruVar) {
        super(map);
        this.zza = zzgruVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgse, com.google.android.gms.internal.ads.zzgsv
    public final /* bridge */ /* synthetic */ Collection zzc() {
        return (List) this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgsv, com.google.android.gms.internal.ads.zzgsy
    public final Set zzh() {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgsv, com.google.android.gms.internal.ads.zzgsy
    public final Map zzl() {
        return zzm();
    }
}
