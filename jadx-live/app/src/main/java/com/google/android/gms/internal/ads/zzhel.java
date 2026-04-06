package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhel extends zzhch {
    private final String zza;
    private final zzhek zzb;

    private zzhel(String str, zzhek zzhekVar) {
        this.zza = str;
        this.zzb = zzhekVar;
    }

    public static zzhel zzb(String str, zzhek zzhekVar) {
        return new zzhel(str, zzhekVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhel)) {
            return false;
        }
        zzhel zzhelVar = (zzhel) obj;
        return zzhelVar.zza.equals(this.zza) && zzhelVar.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Objects.hash(zzhel.class, this.zza, this.zzb);
    }

    public final String toString() {
        String string = this.zzb.toString();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45 + string.length() + 1);
        androidx.compose.ui.graphics.vector.a.A(sb, "LegacyKmsAead Parameters (keyUri: ", str, ", variant: ", string);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhbp
    public final boolean zza() {
        return this.zzb != zzhek.zzb;
    }

    public final String zzc() {
        return this.zza;
    }

    public final zzhek zzd() {
        return this.zzb;
    }
}
