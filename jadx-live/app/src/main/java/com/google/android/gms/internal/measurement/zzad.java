package com.google.android.gms.internal.measurement;

import androidx.compose.ui.graphics.vector.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzad implements Iterator {
    final /* synthetic */ zzae zza;
    private int zzb;

    public zzad(zzae zzaeVar) {
        Objects.requireNonNull(zzaeVar);
        this.zza = zzaeVar;
        this.zzb = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zza.zzh();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzae zzaeVar = this.zza;
        if (this.zzb >= zzaeVar.zzh()) {
            int i10 = this.zzb;
            throw new NoSuchElementException(a.m(new StringBuilder(String.valueOf(i10).length() + 21), "Out of bounds index: ", i10));
        }
        int i11 = this.zzb;
        this.zzb = i11 + 1;
        return zzaeVar.zzl(i11);
    }
}
