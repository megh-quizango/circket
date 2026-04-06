package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzcoe implements zzdzq {
    private final zzcnp zza;
    private Context zzb;
    private zzbph zzc;

    public /* synthetic */ zzcoe(zzcnp zzcnpVar, byte[] bArr) {
        this.zza = zzcnpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdzq
    public final zzdzr zza() {
        zziko.zzc(this.zzb, Context.class);
        zziko.zzc(this.zzc, zzbph.class);
        return new zzcof(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzdzq
    public final /* bridge */ /* synthetic */ zzdzq zzb(zzbph zzbphVar) {
        zzbphVar.getClass();
        this.zzc = zzbphVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdzq
    public final /* bridge */ /* synthetic */ zzdzq zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }
}
