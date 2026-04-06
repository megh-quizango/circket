package com.google.android.gms.internal.ads;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzfxx implements Closeable {
    public static zzfyj zza() {
        return new zzfyj();
    }

    public static zzfyj zzb(zzgru<Integer> zzgruVar, zzgru<Integer> zzgruVar2, zzfxz zzfxzVar) {
        return new zzfyj(zzgruVar, zzgruVar2, zzfxzVar);
    }

    public static zzfyj zzc(final int i10, zzfxz zzfxzVar) {
        return new zzfyj(new zzgru() { // from class: com.google.android.gms.internal.ads.zzfxw
            @Override // com.google.android.gms.internal.ads.zzgru
            public final /* synthetic */ Object zza() {
                return Integer.valueOf(i10);
            }
        }, zzfxv.zza, zzfxzVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer zzf() {
        return -1;
    }
}
