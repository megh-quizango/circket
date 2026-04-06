package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzict implements zzidv {
    private static final zzida zzb = new zzicr();
    private final zzida zza;

    public zzict() {
        zzibk zzibkVarZza = zzibk.zza();
        int i10 = zziaa.zza;
        zzics zzicsVar = new zzics(zzibkVarZza, zzb);
        byte[] bArr = zzice.zzb;
        this.zza = zzicsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzidv
    public final zzidu zza(Class cls) {
        int i10 = zzidw.zza;
        if (!zzibr.class.isAssignableFrom(cls)) {
            int i11 = zziaa.zza;
        }
        zzicz zziczVarZzc = this.zza.zzc(cls);
        if (zziczVarZzc.zza()) {
            int i12 = zziaa.zza;
            return zzidg.zzh(zzidw.zzF(), zzibe.zza(), zziczVarZzc.zzb());
        }
        int i13 = zziaa.zza;
        return zzidf.zzm(cls, zziczVarZzc, zzidj.zza(), zzicp.zza(), zzidw.zzF(), zziczVarZzc.zzc() + (-1) != 1 ? zzibe.zza() : null, zzicy.zza());
    }
}
