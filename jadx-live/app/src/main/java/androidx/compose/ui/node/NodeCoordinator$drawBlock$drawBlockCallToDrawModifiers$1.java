package androidx.compose.ui.node;

import androidx.compose.ui.graphics.Canvas;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1 extends t implements s9.a {
    final /* synthetic */ NodeCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1(NodeCoordinator nodeCoordinator) {
        super(0);
        this.this$0 = nodeCoordinator;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m5848invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m5848invoke() {
        NodeCoordinator nodeCoordinator = this.this$0;
        Canvas canvas = nodeCoordinator.drawBlockCanvas;
        s.d(canvas);
        nodeCoordinator.drawContainedDrawModifiers(canvas, this.this$0.drawBlockParentLayer);
    }
}
