package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface zzcvb extends zzdal {
    @Override // com.google.android.gms.internal.ads.zzdal
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    zzcvc zzh();

    zzcvb zzb(@Nullable zzffr zzffrVar);

    zzcvb zzc(@Nullable zzfgn zzfgnVar);

    zzcvb zzd(zzdml zzdmlVar);

    zzcvb zze(zzctu zzctuVar);

    zzcvb zzf(zzeoa zzeoaVar);

    zzcvb zzg(zzcvx zzcvxVar);

    @Override // com.google.android.gms.internal.ads.zzdal
    /* bridge */ /* synthetic */ default zzdal zzi(@Nullable zzffr zzffrVar) {
        zzb(zzffrVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdal
    /* bridge */ /* synthetic */ default zzdal zzj(@Nullable zzfgn zzfgnVar) {
        zzc(zzfgnVar);
        return this;
    }

    zzcvb zzk(zzepw zzepwVar);

    zzcvb zzl(zzdao zzdaoVar);

    zzcvb zzm(zzdhf zzdhfVar);
}
