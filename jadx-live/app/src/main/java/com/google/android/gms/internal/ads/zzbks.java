package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface zzbks extends IInterface {
    IObjectWrapper zzb() throws RemoteException;

    Uri zzc() throws RemoteException;

    double zzd() throws RemoteException;

    int zze() throws RemoteException;

    int zzf() throws RemoteException;

    @Nullable
    Map zzg() throws RemoteException;
}
