package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.NodeCoordinator;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NodeCoordinator$outOfBoundsHit$1 extends t implements s9.a {
    final /* synthetic */ float $distanceFromEdge;
    final /* synthetic */ HitTestResult $hitTestResult;
    final /* synthetic */ NodeCoordinator.HitTestSource $hitTestSource;
    final /* synthetic */ boolean $isHitInMinimumTouchTargetBetter;
    final /* synthetic */ boolean $isInLayer;
    final /* synthetic */ long $pointerPosition;
    final /* synthetic */ int $pointerType;
    final /* synthetic */ Modifier.Node $this_outOfBoundsHit;
    final /* synthetic */ NodeCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeCoordinator$outOfBoundsHit$1(NodeCoordinator nodeCoordinator, Modifier.Node node, NodeCoordinator.HitTestSource hitTestSource, long j10, HitTestResult hitTestResult, int i10, boolean z10, float f, boolean z11) {
        super(0);
        this.this$0 = nodeCoordinator;
        this.$this_outOfBoundsHit = node;
        this.$hitTestSource = hitTestSource;
        this.$pointerPosition = j10;
        this.$hitTestResult = hitTestResult;
        this.$pointerType = i10;
        this.$isInLayer = z10;
        this.$distanceFromEdge = f;
        this.$isHitInMinimumTouchTargetBetter = z11;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m5850invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m5850invoke() {
        this.this$0.m5826outOfBoundsHit8NAm7pk(NodeCoordinatorKt.m5854nextUntilhw7D004(this.$this_outOfBoundsHit, this.$hitTestSource.mo5847entityTypeOLwlOKw(), NodeKind.m5856constructorimpl(2)), this.$hitTestSource, this.$pointerPosition, this.$hitTestResult, this.$pointerType, this.$isInLayer, this.$distanceFromEdge, this.$isHitInMinimumTouchTargetBetter);
    }
}
