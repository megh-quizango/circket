package androidx.compose.material3;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationRailKt$NavigationRailItemLayout$1$2$1 extends t implements s9.c {
    final /* synthetic */ boolean $alwaysShowLabel;
    final /* synthetic */ s9.a $animationProgress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationRailKt$NavigationRailItemLayout$1$2$1(boolean z10, s9.a aVar) {
        super(1);
        this.$alwaysShowLabel = z10;
        this.$animationProgress = aVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((GraphicsLayerScope) obj);
        return r0.f1833a;
    }

    public final void invoke(GraphicsLayerScope graphicsLayerScope) {
        graphicsLayerScope.setAlpha(this.$alwaysShowLabel ? 1.0f : ((Number) this.$animationProgress.invoke()).floatValue());
    }
}
