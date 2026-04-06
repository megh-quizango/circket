package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhev extends zzhch {
    private final zzheu zza;
    private final String zzb;
    private final zzhet zzc;
    private final zzhch zzd;

    public /* synthetic */ zzhev(zzheu zzheuVar, String str, zzhet zzhetVar, zzhch zzhchVar, byte[] bArr) {
        this.zza = zzheuVar;
        this.zzb = str;
        this.zzc = zzhetVar;
        this.zzd = zzhchVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhev)) {
            return false;
        }
        zzhev zzhevVar = (zzhev) obj;
        return zzhevVar.zzc.equals(this.zzc) && zzhevVar.zzd.equals(this.zzd) && zzhevVar.zzb.equals(this.zzb) && zzhevVar.zza.equals(this.zza);
    }

    public final int hashCode() {
        return Objects.hash(zzhev.class, this.zzb, this.zzc, this.zzd, this.zza);
    }

    public final String toString() {
        zzheu zzheuVar = this.zza;
        zzhch zzhchVar = this.zzd;
        String strValueOf = String.valueOf(this.zzc);
        String strValueOf2 = String.valueOf(zzhchVar);
        String strValueOf3 = String.valueOf(zzheuVar);
        String str = this.zzb;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        StringBuilder sb = new StringBuilder(length + 64 + length2 + 27 + strValueOf2.length() + 11 + strValueOf3.length() + 1);
        androidx.compose.ui.graphics.vector.a.A(sb, "LegacyKmsEnvelopeAead Parameters (kekUri: ", str, ", dekParsingStrategy: ", strValueOf);
        androidx.compose.ui.graphics.vector.a.A(sb, ", dekParametersForNewKeys: ", strValueOf2, ", variant: ", strValueOf3);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhbp
    public final boolean zza() {
        return this.zza != zzheu.zzb;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final zzheu zzc() {
        return this.zza;
    }

    public final zzhch zzd() {
        return this.zzd;
    }
}
