package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzhys {
    public abstract void zza(zzhzs zzhzsVar, Object obj) throws IOException;

    public final zzhys zzc() {
        return !(this instanceof zzhyr) ? new zzhyr(this, null) : this;
    }
}
