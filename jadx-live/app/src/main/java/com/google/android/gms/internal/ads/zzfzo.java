package com.google.android.gms.internal.ads;

import com.bumptech.glide.d;
import d9.r0;
import k9.j;
import kotlin.jvm.internal.s;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
final class zzfzo extends j implements e {
    public zzfzo(i9.e eVar) {
        super(2, eVar);
    }

    @Override // k9.a
    public final i9.e create(Object obj, i9.e eVar) {
        return new zzfzo(eVar);
    }

    @Override // s9.e
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfzo) create((zzfyy) obj, (i9.e) obj2)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        d.p0(obj);
        zzfyy zzfyyVarZzd = zzfyy.zzd();
        s.f(zzfyyVarZzd, "getDefaultInstance(...)");
        return zzfyyVarZzd;
    }
}
