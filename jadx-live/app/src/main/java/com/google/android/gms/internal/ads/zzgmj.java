package com.google.android.gms.internal.ads;

import java.util.List;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzgmj implements zzgmg {
    private final zzgct zza;
    private final zzgct zzb;
    private final zzika zzc;
    private final zzgoe zzd;

    public zzgmj(zzgct zzgctVar, zzgct zzgctVar2, zzika zzikaVar, zzgoe zzgoeVar) {
        this.zza = zzgctVar;
        this.zzb = zzgctVar2;
        this.zzc = zzikaVar;
        this.zzd = zzgoeVar;
    }

    private final f0 zzh(zzgdu zzgduVar) {
        f0 f0VarZzc = this.zza.zzc(zzgduVar);
        this.zzd.zze(20303, f0VarZzc);
        return f0VarZzc;
    }

    private final f0 zzi(byte[] bArr) {
        f0 f0VarZzc = this.zzb.zzc(bArr);
        this.zzd.zze(20305, f0VarZzc);
        return f0VarZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgkx
    public final f0 zza() {
        return zzgzo.zza(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.zzgkx
    public final f0 zzb() {
        f0 f0VarZzb = this.zza.zzb();
        this.zzd.zze(20302, f0VarZzb);
        return f0VarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgkx
    public final f0 zzc(final zzgdu zzgduVar, byte[] bArr, byte[] bArr2) {
        f0 f0VarZzc = ((zzgct) this.zzc.zzb()).zzc(bArr);
        this.zzd.zze(20307, f0VarZzc);
        return (zzgzg) zzgzo.zzj(zzgzg.zzw(zzgzo.zzl(f0VarZzc, zzi(bArr2))), new zzgyw() { // from class: com.google.android.gms.internal.ads.zzgmh
            @Override // com.google.android.gms.internal.ads.zzgyw
            public final /* synthetic */ f0 zza(Object obj) {
                return this.zza.zzg(zzgduVar, (List) obj);
            }
        }, zzhaf.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgkx
    public final f0 zzd(final zzgdu zzgduVar, byte[] bArr) {
        return (zzgzg) zzgzo.zzj(zzgzg.zzw(zzi(bArr)), new zzgyw() { // from class: com.google.android.gms.internal.ads.zzgmi
            @Override // com.google.android.gms.internal.ads.zzgyw
            public final /* synthetic */ f0 zza(Object obj) {
                return this.zza.zzf(zzgduVar, (Void) obj);
            }
        }, zzhaf.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgmg
    public final f0 zze() {
        f0 f0VarZzb = this.zzb.zzb();
        this.zzd.zze(20304, f0VarZzb);
        return f0VarZzb;
    }

    public final /* synthetic */ f0 zzf(zzgdu zzgduVar, Void r22) {
        return zzh(zzgduVar);
    }

    public final /* synthetic */ f0 zzg(zzgdu zzgduVar, List list) {
        return zzh(zzgduVar);
    }
}
