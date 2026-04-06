package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Base64;
import androidx.annotation.NonNull;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzayv {
    public static final String zza(@NonNull Context context, @NonNull String str, long j10, boolean z10) {
        try {
            zzaxp zzaxpVarZza = zzaxq.zza();
            zzaxpVarZza.zzb(str);
            zzaxpVarZza.zza("0.825731049");
            zzaxpVarZza.zzd(context.getPackageName());
            zzaxpVarZza.zzf((System.currentTimeMillis() - j10) / 1000);
            zzaxpVarZza.zzc(System.currentTimeMillis() / 1000);
            try {
                zzaxpVarZza.zze(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
                zzaxpVarZza.zze(-1L);
            }
            zzaxw zzaxwVarZzc = zzayg.zzc(((zzaxq) zzaxpVarZza.zzbu()).zzaN(), null);
            zzaxwVarZzc.zzc(5);
            zzaxwVarZzc.zzd(2);
            return Base64.encodeToString(((zzaxx) zzaxwVarZzc.zzbu()).zzaN(), 11);
        } catch (UnsupportedEncodingException | GeneralSecurityException unused2) {
            return Integer.toString(7);
        }
    }
}
