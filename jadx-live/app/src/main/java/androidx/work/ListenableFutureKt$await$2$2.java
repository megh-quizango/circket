package androidx.work;

import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class ListenableFutureKt$await$2$2 extends t implements c {
    final /* synthetic */ f0 $this_await;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenableFutureKt$await$2$2(f0 f0Var) {
        super(1);
        this.$this_await = f0Var;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return r0.f1833a;
    }

    public final void invoke(Throwable th) {
        this.$this_await.cancel(false);
    }
}
