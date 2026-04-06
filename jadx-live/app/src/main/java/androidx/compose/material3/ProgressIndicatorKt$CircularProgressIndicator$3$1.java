package androidx.compose.material3;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ProgressIndicatorKt$CircularProgressIndicator$3$1 extends t implements s9.c {
    final /* synthetic */ s9.a $coercedProgress;
    final /* synthetic */ long $color;
    final /* synthetic */ float $gapSize;
    final /* synthetic */ Stroke $stroke;
    final /* synthetic */ int $strokeCap;
    final /* synthetic */ float $strokeWidth;
    final /* synthetic */ long $trackColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$CircularProgressIndicator$3$1(s9.a aVar, int i10, float f, float f8, long j10, Stroke stroke, long j11) {
        super(1);
        this.$coercedProgress = aVar;
        this.$strokeCap = i10;
        this.$gapSize = f;
        this.$strokeWidth = f8;
        this.$trackColor = j10;
        this.$stroke = stroke;
        this.$color = j11;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(DrawScope drawScope) {
        float fFloatValue = ((Number) this.$coercedProgress.invoke()).floatValue() * 360.0f;
        float fM6839constructorimpl = (((StrokeCap.m4497equalsimpl0(this.$strokeCap, StrokeCap.Companion.m4501getButtKaPHkGw()) || Size.m3954getHeightimpl(drawScope.mo4700getSizeNHjbRc()) > Size.m3957getWidthimpl(drawScope.mo4700getSizeNHjbRc())) ? this.$gapSize : Dp.m6839constructorimpl(this.$gapSize + this.$strokeWidth)) / ((float) (((double) drawScope.mo370toDpu2uoSUM(Size.m3957getWidthimpl(drawScope.mo4700getSizeNHjbRc()))) * 3.141592653589793d))) * 360.0f;
        ProgressIndicatorKt.m2140drawCircularIndicator42QJj7c(drawScope, Math.min(fFloatValue, fM6839constructorimpl) + 270.0f + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fM6839constructorimpl) * 2), this.$trackColor, this.$stroke);
        ProgressIndicatorKt.m2142drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, this.$color, this.$stroke);
    }
}
