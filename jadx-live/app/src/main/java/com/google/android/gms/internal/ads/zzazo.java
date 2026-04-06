package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzazo extends Exception {
    public zzazo(zzazp zzazpVar) {
        Objects.requireNonNull(zzazpVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzazo(zzazp zzazpVar, Throwable th) {
        super(th);
        Objects.requireNonNull(zzazpVar);
    }
}
