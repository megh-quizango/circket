package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import n3.a;
import n3.b;
import n3.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzn {
    private final Application zza;
    private final zzaq zzb;

    public zzn(Application application, zzaq zzaqVar) {
        this.zza = application;
        this.zzb = zzaqVar;
    }

    public final zzcl zzc(Activity activity, i iVar) throws zzg {
        iVar.getClass();
        a aVar = new a(this.zza);
        boolean z10 = true;
        if (!zzdb.zza(true)) {
            if (!aVar.f2696a.contains(zzct.zza(aVar.b))) {
                z10 = false;
            }
        }
        return zzp.zza(new zzp(this, activity, new b(z10, aVar), iVar, null));
    }
}
