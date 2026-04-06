package androidx.compose.ui.spatial;

import android.os.Trace;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RectManager$dispatchLambda$1 extends t implements a {
    final /* synthetic */ RectManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RectManager$dispatchLambda$1(RectManager rectManager) {
        super(0);
        this.this$0 = rectManager;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m6100invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m6100invoke() {
        this.this$0.dispatchToken = null;
        RectManager rectManager = this.this$0;
        Trace.beginSection("OnPositionedDispatch");
        try {
            rectManager.dispatchCallbacks();
        } finally {
            Trace.endSection();
        }
    }
}
