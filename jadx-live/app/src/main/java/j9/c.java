package j9;

import i9.j;
import kotlin.jvm.internal.p0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends k9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2419j;
    public final /* synthetic */ s9.e k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(i9.e eVar, j jVar, s9.e eVar2, Object obj) {
        super(eVar, jVar);
        this.k = eVar2;
        this.l = obj;
        s.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f2419j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f2419j = 2;
            com.bumptech.glide.d.p0(obj);
            return obj;
        }
        this.f2419j = 1;
        com.bumptech.glide.d.p0(obj);
        s9.e eVar = this.k;
        s.e(eVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        p0.d(2, eVar);
        return eVar.invoke(this.l, this);
    }
}
