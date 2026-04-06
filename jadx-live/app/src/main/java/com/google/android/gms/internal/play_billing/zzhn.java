package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.internal.client.a;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzhn {
    public static final /* synthetic */ int zza = 0;
    private static final zzib zzb;

    static {
        int i10 = zzei.zza;
        zzb = new zzid();
    }

    public static void zzA(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzB(i10, list, z10);
    }

    public static void zzB(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzD(i10, list, z10);
    }

    public static void zzC(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzF(i10, list, z10);
    }

    public static void zzD(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzK(i10, list, z10);
    }

    public static void zzE(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzM(i10, list, z10);
    }

    public static boolean zzF(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @Deprecated
    public static int zza(int i10, zzhb zzhbVar, zzhl zzhlVar) {
        int iZzy = zzfc.zzy(i10 << 3);
        return ((zzeg) zzhbVar).zzi(zzhlVar) + iZzy + iZzy;
    }

    public static int zzb(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfv)) {
            int iZzz = 0;
            while (i10 < size) {
                iZzz += zzfc.zzz(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iZzz;
        }
        zzfv zzfvVar = (zzfv) list;
        int iZzz2 = 0;
        while (i10 < size) {
            iZzz2 += zzfc.zzz(zzfvVar.zze(i10));
            i10++;
        }
        return iZzz2;
    }

    public static int zzc(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzfc.zzy(i10 << 3) + 4) * size;
    }

    public static int zzd(List list) {
        return list.size() * 4;
    }

    public static int zze(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzfc.zzy(i10 << 3) + 8) * size;
    }

    public static int zzf(List list) {
        return list.size() * 8;
    }

    public static int zzg(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfv)) {
            int iZzz = 0;
            while (i10 < size) {
                iZzz += zzfc.zzz(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iZzz;
        }
        zzfv zzfvVar = (zzfv) list;
        int iZzz2 = 0;
        while (i10 < size) {
            iZzz2 += zzfc.zzz(zzfvVar.zze(i10));
            i10++;
        }
        return iZzz2;
    }

    public static int zzh(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgp)) {
            int iZzz = 0;
            while (i10 < size) {
                iZzz += zzfc.zzz(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iZzz;
        }
        zzgp zzgpVar = (zzgp) list;
        int iZzz2 = 0;
        while (i10 < size) {
            iZzz2 += zzfc.zzz(zzgpVar.zze(i10));
            i10++;
        }
        return iZzz2;
    }

    public static int zzi(int i10, Object obj, zzhl zzhlVar) {
        int i11 = i10 << 3;
        if (obj instanceof zzgi) {
            int iZzy = zzfc.zzy(i11);
            int iZza = ((zzgi) obj).zza();
            return a.w(iZza, iZza, iZzy);
        }
        int iZzy2 = zzfc.zzy(i11);
        int iZzi = ((zzeg) obj).zzi(zzhlVar);
        return a.w(iZzi, iZzi, iZzy2);
    }

    public static int zzj(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfv)) {
            int iZzy = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iZzy += zzfc.zzy((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iZzy;
        }
        zzfv zzfvVar = (zzfv) list;
        int iZzy2 = 0;
        while (i10 < size) {
            int iZze = zzfvVar.zze(i10);
            iZzy2 += zzfc.zzy((iZze >> 31) ^ (iZze + iZze));
            i10++;
        }
        return iZzy2;
    }

    public static int zzk(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgp)) {
            int iZzz = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iZzz += zzfc.zzz((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iZzz;
        }
        zzgp zzgpVar = (zzgp) list;
        int iZzz2 = 0;
        while (i10 < size) {
            long jZze = zzgpVar.zze(i10);
            iZzz2 += zzfc.zzz((jZze >> 63) ^ (jZze + jZze));
            i10++;
        }
        return iZzz2;
    }

    public static int zzl(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzfv)) {
            int iZzy = 0;
            while (i10 < size) {
                iZzy += zzfc.zzy(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iZzy;
        }
        zzfv zzfvVar = (zzfv) list;
        int iZzy2 = 0;
        while (i10 < size) {
            iZzy2 += zzfc.zzy(zzfvVar.zze(i10));
            i10++;
        }
        return iZzy2;
    }

    public static int zzm(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzgp)) {
            int iZzz = 0;
            while (i10 < size) {
                iZzz += zzfc.zzz(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iZzz;
        }
        zzgp zzgpVar = (zzgp) list;
        int iZzz2 = 0;
        while (i10 < size) {
            iZzz2 += zzfc.zzz(zzgpVar.zze(i10));
            i10++;
        }
        return iZzz2;
    }

    public static zzib zzn() {
        return zzb;
    }

    public static Object zzo(Object obj, int i10, int i11, Object obj2, zzib zzibVar) {
        if (obj2 == null) {
            obj2 = zzibVar.zza(obj);
        }
        ((zzic) obj2).zzj(i10 << 3, Long.valueOf(i11));
        return obj2;
    }

    public static void zzp(zzfi zzfiVar, Object obj, Object obj2) {
        if (((zzfr) obj2).zzb.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    public static void zzq(zzib zzibVar, Object obj, Object obj2) {
        zzfu zzfuVar = (zzfu) obj;
        zzic zzicVarZze = zzfuVar.zzc;
        zzic zzicVar = ((zzfu) obj2).zzc;
        if (!zzic.zzc().equals(zzicVar)) {
            if (zzic.zzc().equals(zzicVarZze)) {
                zzicVarZze = zzic.zze(zzicVarZze, zzicVar);
            } else {
                zzicVarZze.zzd(zzicVar);
            }
        }
        zzfuVar.zzc = zzicVarZze;
    }

    public static void zzr(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzc(i10, list, z10);
    }

    public static void zzs(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzg(i10, list, z10);
    }

    public static void zzt(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzj(i10, list, z10);
    }

    public static void zzu(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzl(i10, list, z10);
    }

    public static void zzv(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzn(i10, list, z10);
    }

    public static void zzw(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzp(i10, list, z10);
    }

    public static void zzx(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzs(i10, list, z10);
    }

    public static void zzy(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzu(i10, list, z10);
    }

    public static void zzz(int i10, List list, zzit zzitVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzitVar.zzz(i10, list, z10);
    }
}
