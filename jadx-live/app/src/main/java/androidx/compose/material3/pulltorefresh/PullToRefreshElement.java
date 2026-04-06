package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class PullToRefreshElement extends ModifierNodeElement<PullToRefreshModifierNode> {
    public static final int $stable = 0;
    private final boolean enabled;
    private final boolean isRefreshing;
    private final a onRefresh;
    private final PullToRefreshState state;
    private final float threshold;

    public /* synthetic */ PullToRefreshElement(boolean z10, a aVar, boolean z11, PullToRefreshState pullToRefreshState, float f, k kVar) {
        this(z10, aVar, z11, pullToRefreshState, f);
    }

    /* JADX INFO: renamed from: copy-M2VBTUQ$default, reason: not valid java name */
    public static /* synthetic */ PullToRefreshElement m2757copyM2VBTUQ$default(PullToRefreshElement pullToRefreshElement, boolean z10, a aVar, boolean z11, PullToRefreshState pullToRefreshState, float f, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = pullToRefreshElement.isRefreshing;
        }
        if ((i10 & 2) != 0) {
            aVar = pullToRefreshElement.onRefresh;
        }
        if ((i10 & 4) != 0) {
            z11 = pullToRefreshElement.enabled;
        }
        if ((i10 & 8) != 0) {
            pullToRefreshState = pullToRefreshElement.state;
        }
        if ((i10 & 16) != 0) {
            f = pullToRefreshElement.threshold;
        }
        float f8 = f;
        boolean z12 = z11;
        return pullToRefreshElement.m2759copyM2VBTUQ(z10, aVar, z12, pullToRefreshState, f8);
    }

    public final boolean component1() {
        return this.isRefreshing;
    }

    public final a component2() {
        return this.onRefresh;
    }

    public final boolean component3() {
        return this.enabled;
    }

    public final PullToRefreshState component4() {
        return this.state;
    }

    /* JADX INFO: renamed from: component5-D9Ej5fM, reason: not valid java name */
    public final float m2758component5D9Ej5fM() {
        return this.threshold;
    }

    /* JADX INFO: renamed from: copy-M2VBTUQ, reason: not valid java name */
    public final PullToRefreshElement m2759copyM2VBTUQ(boolean z10, a aVar, boolean z11, PullToRefreshState pullToRefreshState, float f) {
        return new PullToRefreshElement(z10, aVar, z11, pullToRefreshState, f, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PullToRefreshElement)) {
            return false;
        }
        PullToRefreshElement pullToRefreshElement = (PullToRefreshElement) obj;
        return this.isRefreshing == pullToRefreshElement.isRefreshing && s.b(this.onRefresh, pullToRefreshElement.onRefresh) && this.enabled == pullToRefreshElement.enabled && s.b(this.state, pullToRefreshElement.state) && Dp.m6844equalsimpl0(this.threshold, pullToRefreshElement.threshold);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final a getOnRefresh() {
        return this.onRefresh;
    }

    public final PullToRefreshState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: getThreshold-D9Ej5fM, reason: not valid java name */
    public final float m2760getThresholdD9Ej5fM() {
        return this.threshold;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
        return Dp.m6845hashCodeimpl(this.threshold) + ((this.state.hashCode() + a5.a.d((this.onRefresh.hashCode() + (Boolean.hashCode(this.isRefreshing) * 31)) * 31, 31, this.enabled)) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("PullToRefreshModifierNode");
        a5.a.f(this.isRefreshing, inspectorInfo.getProperties(), "isRefreshing", inspectorInfo).set("onRefresh", this.onRefresh);
        a5.a.f(this.enabled, inspectorInfo.getProperties(), "enabled", inspectorInfo).set(RemoteConfigConstants.ResponseFieldKey.STATE, this.state);
        inspectorInfo.getProperties().set("threshold", Dp.m6837boximpl(this.threshold));
    }

    public final boolean isRefreshing() {
        return this.isRefreshing;
    }

    public String toString() {
        return "PullToRefreshElement(isRefreshing=" + this.isRefreshing + ", onRefresh=" + this.onRefresh + ", enabled=" + this.enabled + ", state=" + this.state + ", threshold=" + ((Object) Dp.m6850toStringimpl(this.threshold)) + ')';
    }

    private PullToRefreshElement(boolean z10, a aVar, boolean z11, PullToRefreshState pullToRefreshState, float f) {
        this.isRefreshing = z10;
        this.onRefresh = aVar;
        this.enabled = z11;
        this.state = pullToRefreshState;
        this.threshold = f;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public PullToRefreshModifierNode create() {
        return new PullToRefreshModifierNode(this.isRefreshing, this.onRefresh, this.enabled, this.state, this.threshold, null);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void update(PullToRefreshModifierNode pullToRefreshModifierNode) {
        pullToRefreshModifierNode.setOnRefresh(this.onRefresh);
        pullToRefreshModifierNode.setEnabled(this.enabled);
        pullToRefreshModifierNode.setState(this.state);
        pullToRefreshModifierNode.m2773setThreshold0680j_4(this.threshold);
        boolean zIsRefreshing = pullToRefreshModifierNode.isRefreshing();
        boolean z10 = this.isRefreshing;
        if (zIsRefreshing != z10) {
            pullToRefreshModifierNode.setRefreshing(z10);
            pullToRefreshModifierNode.update();
        }
    }
}
