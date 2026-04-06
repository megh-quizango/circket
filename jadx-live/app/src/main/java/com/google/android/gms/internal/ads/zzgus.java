package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class zzgus<K, V> extends zzgun<K, V> implements zzgvn<K, V> {
    private final transient zzgup<V> emptySet;
    private transient zzgup zza;

    public zzgus(zzgui zzguiVar, int i10, Comparator comparator) {
        super(zzguiVar, i10);
        this.emptySet = zzgwg.zza;
    }

    public final zzgup zza() {
        zzgup zzgupVar = this.zza;
        if (zzgupVar != null) {
            return zzgupVar;
        }
        zzgur zzgurVar = new zzgur(this);
        this.zza = zzgurVar;
        return zzgurVar;
    }
}
