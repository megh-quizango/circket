package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdnf implements zzikg {
    private final zzdnd zza;

    private zzdnf(zzdnd zzdndVar) {
        this.zza = zzdndVar;
    }

    public static zzdnf zzc(zzdnd zzdndVar) {
        return new zzdnf(zzdndVar);
    }

    public static JSONObject zzd(zzdnd zzdndVar) {
        JSONObject jSONObjectZzc = zzdndVar.zzc();
        zziko.zzb(jSONObjectZzc);
        return jSONObjectZzc;
    }

    public final JSONObject zza() {
        return zzd(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* synthetic */ Object zzb() {
        return zzd(this.zza);
    }
}
