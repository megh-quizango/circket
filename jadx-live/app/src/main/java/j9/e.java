package j9;

import i9.j;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends k9.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i9.e eVar, j jVar) {
        super(eVar, jVar);
        s.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        com.bumptech.glide.d.p0(obj);
        return obj;
    }
}
