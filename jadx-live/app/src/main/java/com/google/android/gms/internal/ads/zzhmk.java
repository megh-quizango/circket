package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhmk extends zzhmn {
    private final int zza;
    private final int zzb;
    private final zzhmj zzc;
    private final zzhmi zzd;

    public /* synthetic */ zzhmk(int i10, int i11, zzhmj zzhmjVar, zzhmi zzhmiVar, byte[] bArr) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = zzhmjVar;
        this.zzd = zzhmiVar;
    }

    public static zzhmh zzb() {
        return new zzhmh(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhmk)) {
            return false;
        }
        zzhmk zzhmkVar = (zzhmk) obj;
        return zzhmkVar.zza == this.zza && zzhmkVar.zze() == zze() && zzhmkVar.zzc == this.zzc && zzhmkVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzhmk.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc, this.zzd);
    }

    public final String toString() {
        zzhmi zzhmiVar = this.zzd;
        String strValueOf = String.valueOf(this.zzc);
        String strValueOf2 = String.valueOf(zzhmiVar);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        int i10 = this.zzb;
        int length3 = String.valueOf(i10).length();
        int i11 = this.zza;
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 2 + length3 + 16 + String.valueOf(i11).length() + 10);
        androidx.compose.ui.graphics.vector.a.A(sb, "HMAC Parameters (variant: ", strValueOf, ", hashType: ", strValueOf2);
        androidx.compose.foundation.b.B(sb, ", ", i10, "-byte tags, and ", i11);
        sb.append("-byte key)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhbp
    public final boolean zza() {
        return this.zzc != zzhmj.zzd;
    }

    public final int zzc() {
        return this.zza;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final int zze() {
        zzhmj zzhmjVar = this.zzc;
        if (zzhmjVar == zzhmj.zzd) {
            return this.zzb;
        }
        if (zzhmjVar == zzhmj.zza || zzhmjVar == zzhmj.zzb || zzhmjVar == zzhmj.zzc) {
            return this.zzb + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final zzhmj zzf() {
        return this.zzc;
    }

    public final zzhmi zzg() {
        return this.zzd;
    }
}
