package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzahy implements zzao {
    public final String zza;
    public final String zzb;
    public final long zzc;
    public final long zzd;
    public final byte[] zze;
    private int zzf;

    static {
        zzt zztVar = new zzt();
        zztVar.zzm(MimeTypes.APPLICATION_ID3);
        zztVar.zzM();
        zzt zztVar2 = new zzt();
        zztVar2.zzm(MimeTypes.APPLICATION_SCTE35);
        zztVar2.zzM();
    }

    public zzahy(String str, String str2, long j10, long j11, byte[] bArr) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j10;
        this.zzd = j11;
        this.zze = bArr;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzahy.class == obj.getClass()) {
            zzahy zzahyVar = (zzahy) obj;
            if (this.zzc == zzahyVar.zzc && this.zzd == zzahyVar.zzd && Objects.equals(this.zza, zzahyVar.zza) && Objects.equals(this.zzb, zzahyVar.zzb) && Arrays.equals(this.zze, zzahyVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzf;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = this.zza.hashCode() + 527;
        int iHashCode2 = this.zzb.hashCode() + (iHashCode * 31);
        long j10 = this.zzc;
        long j11 = this.zzd;
        int iHashCode3 = Arrays.hashCode(this.zze) + (((((iHashCode2 * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) j11)) * 31);
        this.zzf = iHashCode3;
        return iHashCode3;
    }

    public final String toString() {
        long j10 = this.zzd;
        int length = String.valueOf(j10).length();
        long j11 = this.zzc;
        int length2 = String.valueOf(j11).length();
        String str = this.zza;
        int length3 = str.length() + 18 + length + 13 + length2;
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(str2.length() + length3 + 8);
        androidx.compose.ui.graphics.vector.a.z(sb, "EMSG: scheme=", str, ", id=");
        sb.append(j10);
        androidx.compose.foundation.b.C(sb, ", durationMs=", j11, ", value=");
        sb.append(str2);
        return sb.toString();
    }
}
