package com.google.android.gms.internal.ads;

import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import k9.j;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzgaa extends j implements e {
    int zza;
    final /* synthetic */ zzgaf zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgaa(zzgaf zzgafVar, i9.e eVar) {
        super(2, eVar);
        this.zzb = zzgafVar;
    }

    @Override // k9.a
    public final i9.e create(Object obj, i9.e eVar) {
        return new zzgaa(this.zzb, eVar);
    }

    @Override // s9.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgaa) create((c0) obj, (i9.e) obj2)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.zza;
        d.p0(obj);
        if (i10 == 0) {
            zzgaf zzgafVar = this.zzb;
            this.zza = 1;
            if (zzgafVar.zzh(this) == aVar) {
                return aVar;
            }
        }
        return r0.f1833a;
    }
}
