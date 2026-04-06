package com.google.android.gms.internal.ads;

import java.util.Map;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfza {
    private final zzfyw zza;

    public final /* synthetic */ zzfyy zza() {
        zzibr zzibrVarZzbu = this.zza.zzbu();
        s.f(zzibrVarZzbu, "build(...)");
        return (zzfyy) zzibrVarZzbu;
    }

    public final /* synthetic */ zziev zzb() {
        Map mapZzb = this.zza.zzb();
        s.f(mapZzb, "getQueryIdToAdQualityDataMapMap(...)");
        return new zziev(mapZzb);
    }

    public final void zzc(zziev zzievVar, String key, zzfyu value) {
        s.g(zzievVar, "<this>");
        s.g(key, "key");
        s.g(value, "value");
        this.zza.zzc(key, value);
    }

    public final /* synthetic */ void zzd(zziev zzievVar, String key) {
        s.g(zzievVar, "<this>");
        s.g(key, "key");
        this.zza.zza(key);
    }
}
