package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzi {
    public static final zzi zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;

    @Nullable
    public final byte[] zze;
    public final int zzf;
    public final int zzg;
    private int zzh;

    static {
        zzh zzhVar = new zzh();
        zzhVar.zza(1);
        zzhVar.zzb(2);
        zzhVar.zzc(3);
        zza = zzhVar.zzg();
        zzh zzhVar2 = new zzh();
        zzhVar2.zza(1);
        zzhVar2.zzb(1);
        zzhVar2.zzc(2);
        zzhVar2.zzg();
        String str = zzfj.zza;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ zzi(int i10, int i11, int i12, byte[] bArr, int i13, int i14, byte[] bArr2) {
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = i12;
        this.zze = bArr;
        this.zzf = i13;
        this.zzg = i14;
    }

    public static boolean zza(@Nullable zzi zziVar) {
        if (zziVar == null) {
            return true;
        }
        int i10 = zziVar.zzb;
        if (i10 != -1 && i10 != 1 && i10 != 2) {
            return false;
        }
        int i11 = zziVar.zzc;
        if (i11 != -1 && i11 != 2) {
            return false;
        }
        int i12 = zziVar.zzd;
        if ((i12 != -1 && i12 != 3) || zziVar.zze != null) {
            return false;
        }
        int i13 = zziVar.zzg;
        if (i13 != -1 && i13 != 8) {
            return false;
        }
        int i14 = zziVar.zzf;
        return i14 == -1 || i14 == 8;
    }

    public static int zzb(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int zzc(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 4) {
            return 10;
        }
        if (i10 == 13) {
            return 2;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String zzh(int i10) {
        return i10 != -1 ? i10 != 6 ? i10 != 1 ? i10 != 2 ? androidx.compose.ui.graphics.vector.a.m(new StringBuilder(String.valueOf(i10).length() + 22), "Undefined color space ", i10) : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    private static String zzi(int i10) {
        return i10 != -1 ? i10 != 10 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 6 ? i10 != 7 ? androidx.compose.ui.graphics.vector.a.m(new StringBuilder(String.valueOf(i10).length() + 25), "Undefined color transfer ", i10) : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    private static String zzj(int i10) {
        return i10 != -1 ? i10 != 1 ? i10 != 2 ? androidx.compose.ui.graphics.vector.a.m(new StringBuilder(String.valueOf(i10).length() + 22), "Undefined color range ", i10) : "Limited range" : "Full range" : "Unset color range";
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzi.class == obj.getClass()) {
            zzi zziVar = (zzi) obj;
            if (this.zzb == zziVar.zzb && this.zzc == zziVar.zzc && this.zzd == zziVar.zzd && Arrays.equals(this.zze, zziVar.zze) && this.zzf == zziVar.zzf && this.zzg == zziVar.zzg) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzh;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((((Arrays.hashCode(this.zze) + ((((((this.zzb + 527) * 31) + this.zzc) * 31) + this.zzd) * 31)) * 31) + this.zzf) * 31) + this.zzg;
        this.zzh = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        int i10 = this.zzf;
        int i11 = this.zzd;
        int i12 = this.zzc;
        String strZzh = zzh(this.zzb);
        String strZzj = zzj(i12);
        String strZzi = zzi(i11);
        String strU = i10 != -1 ? androidx.compose.foundation.b.u(new StringBuilder(String.valueOf(i10).length() + 8), "bit Luma", i10) : "NA";
        int i13 = this.zzg;
        String strU2 = i13 != -1 ? androidx.compose.foundation.b.u(new StringBuilder(String.valueOf(i13).length() + 10), "bit Chroma", i13) : "NA";
        boolean z10 = this.zze != null;
        StringBuilder sb = new StringBuilder(androidx.compose.ui.graphics.vector.a.c(androidx.compose.ui.graphics.vector.a.c(androidx.compose.ui.graphics.vector.a.c(androidx.compose.ui.graphics.vector.a.c(strZzh.length() + 12, 2, strZzj) + strZzi.length() + 2, 2, String.valueOf(z10)), 2, strU), 1, strU2));
        sb.append("ColorInfo(");
        sb.append(strZzh);
        sb.append(", ");
        sb.append(strZzj);
        sb.append(", ");
        sb.append(strZzi);
        sb.append(", ");
        sb.append(z10);
        androidx.compose.ui.graphics.vector.a.A(sb, ", ", strU, ", ", strU2);
        sb.append(")");
        return sb.toString();
    }

    public final zzh zzd() {
        return new zzh(this, null);
    }

    public final boolean zze() {
        return (this.zzf == -1 || this.zzg == -1) ? false : true;
    }

    public final boolean zzf() {
        return (this.zzb == -1 || this.zzc == -1 || this.zzd == -1) ? false : true;
    }

    public final String zzg() {
        String str;
        String string;
        if (zzf()) {
            String strZzh = zzh(this.zzb);
            String strZzj = zzj(this.zzc);
            String strZzi = zzi(this.zzd);
            String str2 = zzfj.zza;
            Locale locale = Locale.US;
            str = strZzh + "/" + strZzj + "/" + strZzi;
        } else {
            str = "NA/NA/NA";
        }
        if (zze()) {
            int i10 = this.zzf;
            int i11 = this.zzg;
            StringBuilder sb = new StringBuilder(com.google.android.gms.ads.internal.client.a.a(i10, 1) + String.valueOf(i11).length());
            sb.append(i10);
            sb.append("/");
            sb.append(i11);
            string = sb.toString();
        } else {
            string = "NA/NA";
        }
        return androidx.compose.ui.graphics.vector.a.n(new StringBuilder(string.length() + str.length() + 1), str, "/", string);
    }
}
