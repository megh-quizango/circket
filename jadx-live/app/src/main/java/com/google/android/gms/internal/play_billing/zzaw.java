package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaw extends zzas implements zzay {
    public zzaw(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    @Override // com.google.android.gms.internal.play_billing.zzay
    public final void zza(String str, String str2, zzba zzbaVar) throws RemoteException {
        Parcel parcelZzt = zzt();
        parcelZzt.writeString(str);
        parcelZzt.writeString(str2);
        zzau.zzc(parcelZzt, zzbaVar);
        zzw(1, parcelZzt);
    }
}
