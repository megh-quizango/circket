package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbfr extends zzbcs implements IInterface {
    public zzbfr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    public final zzbfm zze(zzbfp zzbfpVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzbcu.zzc(parcelZza, zzbfpVar);
        Parcel parcelZzcZ = zzcZ(1, parcelZza);
        zzbfm zzbfmVar = (zzbfm) zzbcu.zzb(parcelZzcZ, zzbfm.CREATOR);
        parcelZzcZ.recycle();
        return zzbfmVar;
    }

    public final zzbfm zzf(zzbfp zzbfpVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzbcu.zzc(parcelZza, zzbfpVar);
        Parcel parcelZzcZ = zzcZ(2, parcelZza);
        zzbfm zzbfmVar = (zzbfm) zzbcu.zzb(parcelZzcZ, zzbfm.CREATOR);
        parcelZzcZ.recycle();
        return zzbfmVar;
    }

    public final long zzg(zzbfp zzbfpVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzbcu.zzc(parcelZza, zzbfpVar);
        Parcel parcelZzcZ = zzcZ(3, parcelZza);
        long j10 = parcelZzcZ.readLong();
        parcelZzcZ.recycle();
        return j10;
    }
}
