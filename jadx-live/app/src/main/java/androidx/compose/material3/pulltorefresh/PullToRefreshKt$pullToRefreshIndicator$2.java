package androidx.compose.material3.pulltorefresh;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PullToRefreshKt$pullToRefreshIndicator$2 extends t implements c {
    final /* synthetic */ float $elevation;
    final /* synthetic */ boolean $isRefreshing;
    final /* synthetic */ Shape $shape;
    final /* synthetic */ PullToRefreshState $state;
    final /* synthetic */ float $threshold;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullToRefreshKt$pullToRefreshIndicator$2(PullToRefreshState pullToRefreshState, boolean z10, float f, float f8, Shape shape) {
        super(1);
        this.$state = pullToRefreshState;
        this.$isRefreshing = z10;
        this.$threshold = f;
        this.$elevation = f8;
        this.$shape = shape;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((GraphicsLayerScope) obj);
        return r0.f1833a;
    }

    public final void invoke(GraphicsLayerScope graphicsLayerScope) {
        boolean z10 = this.$state.getDistanceFraction() > 0.0f || this.$isRefreshing;
        graphicsLayerScope.setTranslationY((this.$state.getDistanceFraction() * graphicsLayerScope.mo368roundToPx0680j_4(this.$threshold)) - Size.m3954getHeightimpl(graphicsLayerScope.mo4326getSizeNHjbRc()));
        graphicsLayerScope.setShadowElevation(z10 ? graphicsLayerScope.mo374toPx0680j_4(this.$elevation) : 0.0f);
        graphicsLayerScope.setShape(this.$shape);
        graphicsLayerScope.setClip(true);
    }
}
