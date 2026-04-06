package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface zzak extends IInterface {
    void zzb(int i10, String[] strArr) throws RemoteException;

    void zzc(int i10, String[] strArr) throws RemoteException;

    void zzd(int i10, PendingIntent pendingIntent) throws RemoteException;
}
