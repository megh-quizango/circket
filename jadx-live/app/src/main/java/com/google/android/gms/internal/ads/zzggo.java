package com.google.android.gms.internal.ads;

import androidx.media3.extractor.metadata.dvbsi.AppInfoTableDecoder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzggo extends zzghb {
    private final zzgbf zza;

    public zzggo(zzawg zzawgVar, zzgfx zzgfxVar, zzgbf zzgbfVar, zzgoe zzgoeVar) {
        super("+u39B3Ru+as7tqO802m94mg9PjfYQkgFzji5XgHtCyBf/YnuIOHxMwz3OLEd09xH", "kRKvziikDPxXOyKPxf3roAGIVsl+QZcLY0mCgeB7yN4=", zzawgVar, zzgfxVar, zzgoeVar.zza(AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID));
        this.zza = zzgbfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzghb
    public final void zza(Method method, zzawg zzawgVar) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = (Object[]) method.invoke("", this.zza.zzb());
        objArr.getClass();
        synchronized (zzawgVar) {
            zzawgVar.zzb((String) objArr[0]);
            zzawgVar.zzaa((String) objArr[1]);
        }
    }
}
