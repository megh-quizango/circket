package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zziw extends zzfu implements zzhc {
    private static final zziw zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private zzjf zzh;
    private int zzi;

    static {
        zziw zziwVar = new zziw();
        zzb = zziwVar;
        zzfu.zzB(zziw.class, zziwVar);
    }

    private zziw() {
    }

    public static /* synthetic */ void zzG(zziw zziwVar, zzke zzkeVar) {
        zzkeVar.getClass();
        zziwVar.zzf = zzkeVar;
        zziwVar.zze = 7;
    }

    public static /* synthetic */ void zzH(zziw zziwVar, zzku zzkuVar) {
        zzkuVar.getClass();
        zziwVar.zzf = zzkuVar;
        zziwVar.zze = 6;
    }

    public static /* synthetic */ void zzI(zziw zziwVar, int i10) {
        zziwVar.zzg = i10 - 1;
        zziwVar.zzd |= 1;
    }

    public static zziu zza() {
        return (zziu) zzb.zzp();
    }

    public static zziw zzc(byte[] bArr) throws zzgc {
        return (zziw) zzfu.zzt(zzb, bArr);
    }

    public static /* synthetic */ void zzf(zziw zziwVar, zzjk zzjkVar) {
        zziwVar.zzi = zzjkVar.zza();
        zziwVar.zzd |= 4;
    }

    public static /* synthetic */ void zzg(zziw zziwVar, zzjf zzjfVar) {
        zzjfVar.getClass();
        zziwVar.zzh = zzjfVar;
        zziwVar.zzd |= 2;
    }

    public static /* synthetic */ void zzh(zziw zziwVar, zzjy zzjyVar) {
        zzjyVar.getClass();
        zziwVar.zzf = zzjyVar;
        zziwVar.zze = 4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfu
    public final Object zzd(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzfu.zzy(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zzix.zza, "zzh", zzjy.class, "zzi", zzjj.zza, zzku.class, zzke.class});
        }
        if (i11 == 3) {
            return new zziw();
        }
        zziv zzivVar = null;
        if (i11 == 4) {
            return new zziu(zzivVar);
        }
        if (i11 == 5) {
            return zzb;
        }
        throw null;
    }

    public final zzke zze() {
        return this.zze == 7 ? (zzke) this.zzf : zzke.zzb();
    }
}
