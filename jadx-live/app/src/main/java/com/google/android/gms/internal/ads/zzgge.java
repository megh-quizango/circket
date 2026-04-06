package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzgge extends zzghb {
    private final Activity zza;
    private final View zzb;

    public zzgge(zzawg zzawgVar, zzgfx zzgfxVar, View view, Activity activity, zzgoe zzgoeVar) {
        super("bnVSgdPP2gLWa4hBN3KENgNw/HH5/Lu+gCRQEGIHMH/zN0uabg0EmprGntHqQpss", "4mb2wE47WPzlH8QFuj7X929jGLgzTiMr8Iu3TogjJ0U=", zzawgVar, zzgfxVar, zzgoeVar.zza(FacebookMediationAdapter.ERROR_ADVIEW_CONSTRUCTOR_EXCEPTION));
        this.zzb = view;
        this.zza = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzghb
    public final void zza(Method method, zzawg zzawgVar) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = (Object[]) method.invoke("", this.zzb, this.zza);
        objArr.getClass();
        synchronized (zzawgVar) {
            zzawgVar.zzS(((Long) objArr[0]).longValue());
            zzawgVar.zzT(((Long) objArr[1]).longValue());
            zzawgVar.zzU((String) objArr[2]);
        }
    }
}
