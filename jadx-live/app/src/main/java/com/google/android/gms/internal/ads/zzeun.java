package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.util.Map;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeun implements zzfax {
    final Context zza;
    private final String zzb;
    private final String zzc;
    private final long zzd;
    private final zzcxv zze;
    private final zzfks zzf;
    private final zzfjk zzg;
    private final com.google.android.gms.ads.internal.util.zzg zzh = com.google.android.gms.ads.internal.zzt.zzh().zzo();
    private final zzdxt zzi;
    private final zzcyj zzj;

    public zzeun(Context context, String str, String str2, zzcxv zzcxvVar, zzfks zzfksVar, zzfjk zzfjkVar, zzdxt zzdxtVar, zzcyj zzcyjVar, long j10) {
        this.zza = context;
        this.zzb = str;
        this.zzc = str2;
        this.zze = zzcxvVar;
        this.zzf = zzfksVar;
        this.zzg = zzfjkVar;
        this.zzi = zzdxtVar;
        this.zzj = zzcyjVar;
        this.zzd = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final f0 zza() {
        Bundle bundle = new Bundle();
        zzdxt zzdxtVar = this.zzi;
        Map mapZzc = zzdxtVar.zzc();
        String str = this.zzb;
        mapZzc.put("seq_num", str);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbhe.zzcK)).booleanValue()) {
            zzdxtVar.zzd("tsacc", String.valueOf(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() - this.zzd));
            com.google.android.gms.ads.internal.zzt.zzc();
            zzdxtVar.zzd(DownloadService.KEY_FOREGROUND, true != com.google.android.gms.ads.internal.util.zzs.zzL(this.zza) ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : "0");
        }
        zzcxv zzcxvVar = this.zze;
        zzfjk zzfjkVar = this.zzg;
        zzcxvVar.zzi(zzfjkVar.zzd);
        bundle.putAll(this.zzf.zzc());
        return zzgzo.zza(new zzeuo(this.zza, bundle, str, this.zzc, this.zzh, zzfjkVar.zzg, this.zzj));
    }

    @Override // com.google.android.gms.internal.ads.zzfax
    public final int zzb() {
        return 12;
    }
}
