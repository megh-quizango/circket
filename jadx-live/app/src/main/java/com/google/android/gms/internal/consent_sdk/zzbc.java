package com.google.android.gms.internal.consent_sdk;

import n3.d;
import n3.j;
import n3.k;
import n3.l;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzbc implements l, k {
    private final l zza;
    private final k zzb;

    public /* synthetic */ zzbc(l lVar, k kVar, zzbd zzbdVar) {
        this.zza = lVar;
        this.zzb = kVar;
    }

    @Override // n3.k
    public final void onConsentFormLoadFailure(j jVar) {
        this.zzb.onConsentFormLoadFailure(jVar);
    }

    @Override // n3.l
    public final void onConsentFormLoadSuccess(d dVar) {
        this.zza.onConsentFormLoadSuccess(dVar);
    }
}
