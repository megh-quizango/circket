package com.google.android.gms.internal.ads;

import com.bumptech.glide.d;
import d9.r0;
import k9.j;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzfzl extends j implements e {
    /* synthetic */ Object zza;
    final /* synthetic */ String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfzl(String str, i9.e eVar) {
        super(2, eVar);
        this.zzb = str;
    }

    @Override // k9.a
    public final i9.e create(Object obj, i9.e eVar) {
        zzfzl zzfzlVar = new zzfzl(this.zzb, eVar);
        zzfzlVar.zza = obj;
        return zzfzlVar;
    }

    @Override // s9.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfzl) create((zzfyy) obj, (i9.e) obj2)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        d.p0(obj);
        zzfza zzfzaVarZza = zzfyz.zza((zzfyw) ((zzfyy) this.zza).zzcc());
        zzfzaVarZza.zzd(zzfzaVarZza.zzb(), this.zzb);
        return zzfzaVarZza.zza();
    }
}
