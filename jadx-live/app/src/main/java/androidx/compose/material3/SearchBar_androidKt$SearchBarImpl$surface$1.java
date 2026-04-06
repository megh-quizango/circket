package androidx.compose.material3;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Shape;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SearchBar_androidKt$SearchBarImpl$surface$1 extends t implements e {
    final /* synthetic */ Shape $animatedShape;
    final /* synthetic */ SearchBarColors $colors;
    final /* synthetic */ float $shadowElevation;
    final /* synthetic */ float $tonalElevation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBar_androidKt$SearchBarImpl$surface$1(Shape shape, SearchBarColors searchBarColors, float f, float f8) {
        super(2);
        this.$animatedShape = shape;
        this.$colors = searchBarColors;
        this.$tonalElevation = f;
        this.$shadowElevation = f8;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void invoke(Composer composer, int i10) {
        if ((i10 & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-170534294, i10, -1, "androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.android.kt:893)");
        }
        SurfaceKt.m2307SurfaceT9BRK9s(null, this.$animatedShape, this.$colors.m2170getContainerColor0d7_KjU(), ColorSchemeKt.m1668contentColorForek8zF_U(this.$colors.m2170getContainerColor0d7_KjU(), composer, 0), this.$tonalElevation, this.$shadowElevation, null, ComposableSingletons$SearchBar_androidKt.INSTANCE.m1717getLambda2$material3_release(), composer, 12582912, 65);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
