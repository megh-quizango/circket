package androidx.compose.ui.spatial;

import androidx.compose.ui.spatial.ThrottledCallbacks;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RectManager$dispatchCallbacks$3$1 extends t implements e {
    final /* synthetic */ long $currentTime;
    final /* synthetic */ ThrottledCallbacks.Entry $entry;
    final /* synthetic */ RectManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RectManager$dispatchCallbacks$3$1(RectManager rectManager, ThrottledCallbacks.Entry entry, long j10) {
        super(2);
        this.this$0 = rectManager;
        this.$entry = entry;
        this.$currentTime = j10;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).longValue(), ((Number) obj2).longValue());
        return r0.f1833a;
    }

    public final void invoke(long j10, long j11) {
        this.this$0.throttledCallbacks.fireWithUpdatedRect$ui_release(this.$entry, j10, j11, this.$currentTime);
    }
}
