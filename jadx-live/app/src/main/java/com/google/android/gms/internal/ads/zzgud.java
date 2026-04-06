package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzgud extends zzgsc {
    private final zzguf zza;

    public zzgud(zzguf zzgufVar, int i10) {
        super(zzgufVar.size(), i10);
        this.zza = zzgufVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgsc
    public final Object zza(int i10) {
        return this.zza.get(i10);
    }
}
