package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SearchBar_androidKt$SearchBarImpl$animatedShape$1$1 extends t implements f {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $animationProgress;
    final /* synthetic */ Density $density;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBar_androidKt$SearchBarImpl$animatedShape$1$1(Density density, Animatable<Float, AnimationVector1D> animatable) {
        super(3);
        this.$density = density;
        this.$animationProgress = animatable;
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m2191invoke12SF9DM((Path) obj, ((Size) obj2).m3962unboximpl(), (LayoutDirection) obj3);
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-12SF9DM, reason: not valid java name */
    public final void m2191invoke12SF9DM(Path path, long j10, LayoutDirection layoutDirection) {
        Path.addRoundRect$default(path, RoundRectKt.m3943RoundRectsniSvfs(SizeKt.m3978toRectuvyYCjk(j10), CornerRadiusKt.CornerRadius$default(this.$density.mo374toPx0680j_4(Dp.m6839constructorimpl((1 - this.$animationProgress.getValue().floatValue()) * SearchBar_androidKt.SearchBarCornerRadius)), 0.0f, 2, null)), null, 2, null);
    }
}
