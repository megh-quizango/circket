package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzdt extends zzdq {
    private final zzdv zza;

    public zzdt(zzdv zzdvVar, int i10) {
        super(zzdvVar.size(), i10);
        this.zza = zzdvVar;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdq
    public final Object zza(int i10) {
        return this.zza.get(i10);
    }
}
