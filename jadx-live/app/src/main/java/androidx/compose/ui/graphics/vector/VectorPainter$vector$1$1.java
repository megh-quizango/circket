package androidx.compose.ui.graphics.vector;

import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class VectorPainter$vector$1$1 extends t implements s9.a {
    final /* synthetic */ VectorPainter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VectorPainter$vector$1$1(VectorPainter vectorPainter) {
        super(0);
        this.this$0 = vectorPainter;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m4882invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m4882invoke() {
        if (this.this$0.drawCount == this.this$0.getInvalidateCount()) {
            this.this$0.setInvalidateCount(this.this$0.getInvalidateCount() + 1);
        }
    }
}
