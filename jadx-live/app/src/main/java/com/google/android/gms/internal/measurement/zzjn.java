package com.google.android.gms.internal.measurement;

import android.content.Context;
import androidx.compose.ui.graphics.vector.a;
import o3.a0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzjn extends zzkh {
    private final Context zza;
    private final a0 zzb;

    public zzjn(Context context, a0 a0Var) {
        this.zza = context;
        this.zzb = a0Var;
    }

    public final boolean equals(Object obj) {
        a0 a0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzkh) {
            zzkh zzkhVar = (zzkh) obj;
            if (this.zza.equals(zzkhVar.zza()) && ((a0Var = this.zzb) != null ? a0Var.equals(zzkhVar.zzb()) : zzkhVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        a0 a0Var = this.zzb;
        return (iHashCode * 1000003) ^ (a0Var == null ? 0 : a0Var.hashCode());
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(length + 45 + strValueOf.length() + 1);
        a.A(sb, "FlagsContext{context=", string, ", hermeticFileOverrides=", strValueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzkh
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzkh
    public final a0 zzb() {
        return this.zzb;
    }
}
