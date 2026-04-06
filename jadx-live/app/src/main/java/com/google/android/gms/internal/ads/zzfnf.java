package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.concurrent.Callable;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfnf {
    public static final zzfnl zza(f0 f0Var, Object obj, zzfnm zzfnmVar) {
        return new zzfnl(zzfnmVar, obj, null, zzfnm.zza, Collections.EMPTY_LIST, f0Var, null);
    }

    public static final zzfnl zzb(Callable callable, Object obj, zzfnm zzfnmVar) {
        return zzc(callable, zzfnmVar.zze(), obj, zzfnmVar);
    }

    public static final zzfnl zzc(Callable callable, zzgzy zzgzyVar, Object obj, zzfnm zzfnmVar) {
        return new zzfnl(zzfnmVar, obj, null, zzfnm.zza, Collections.EMPTY_LIST, zzgzyVar.submit(callable), null);
    }

    public static final zzfnl zzd(final zzfna zzfnaVar, zzgzy zzgzyVar, Object obj, zzfnm zzfnmVar) {
        return zzc(new Callable() { // from class: com.google.android.gms.internal.ads.zzfne
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() throws Exception {
                zzfnaVar.zza();
                return null;
            }
        }, zzgzyVar, obj, zzfnmVar);
    }
}
