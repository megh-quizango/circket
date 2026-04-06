package com.google.android.gms.internal.ads;

import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzggk extends zzghb {
    public zzggk(zzawg zzawgVar, zzgfx zzgfxVar, zzgoe zzgoeVar) {
        super("0t12poYWosmBpngKvXFsIJ660Q+4XUg0b7zXGmPDXQpDG3a/Lo5YnElAjbhGuK/3", "2X8cf0JDVCgUXbkJnirLCT8PfoAeQLAghvQ5pw2PRcc=", zzawgVar, zzgfxVar, zzgoeVar.zza(114));
    }

    @Override // com.google.android.gms.internal.ads.zzghb
    public final void zza(Method method, zzawg zzawgVar) throws IllegalAccessException, InvocationTargetException {
        synchronized (zzawgVar) {
            zzawgVar.zza(ExifInterface.LONGITUDE_EAST);
            zzawgVar.zzB(0L);
            zzawgVar.zzV("D");
        }
        Object[] objArr = (Object[]) method.invoke("", null);
        objArr.getClass();
        synchronized (zzawgVar) {
            zzawgVar.zza((String) objArr[0]);
            zzawgVar.zzB(((Long) objArr[1]).longValue());
            zzawgVar.zzV((String) objArr[2]);
        }
    }
}
