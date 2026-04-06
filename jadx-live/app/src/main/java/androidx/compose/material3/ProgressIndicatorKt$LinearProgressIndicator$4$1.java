package androidx.compose.material3;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ProgressIndicatorKt$LinearProgressIndicator$4$1 extends t implements s9.c {
    final /* synthetic */ s9.a $coercedProgress;
    final /* synthetic */ long $color;
    final /* synthetic */ s9.c $drawStopIndicator;
    final /* synthetic */ float $gapSize;
    final /* synthetic */ int $strokeCap;
    final /* synthetic */ long $trackColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$LinearProgressIndicator$4$1(int i10, float f, s9.a aVar, long j10, long j11, s9.c cVar) {
        super(1);
        this.$strokeCap = i10;
        this.$gapSize = f;
        this.$coercedProgress = aVar;
        this.$trackColor = j10;
        this.$color = j11;
        this.$drawStopIndicator = cVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(DrawScope drawScope) {
        float fM6839constructorimpl;
        DrawScope drawScope2;
        float fM3954getHeightimpl = Size.m3954getHeightimpl(drawScope.mo4700getSizeNHjbRc());
        if (StrokeCap.m4497equalsimpl0(this.$strokeCap, StrokeCap.Companion.m4501getButtKaPHkGw()) || Size.m3954getHeightimpl(drawScope.mo4700getSizeNHjbRc()) > Size.m3957getWidthimpl(drawScope.mo4700getSizeNHjbRc())) {
            fM6839constructorimpl = this.$gapSize;
        } else {
            fM6839constructorimpl = Dp.m6839constructorimpl(drawScope.mo370toDpu2uoSUM(fM3954getHeightimpl) + this.$gapSize);
        }
        float fMo370toDpu2uoSUM = fM6839constructorimpl / drawScope.mo370toDpu2uoSUM(Size.m3957getWidthimpl(drawScope.mo4700getSizeNHjbRc()));
        float fFloatValue = ((Number) this.$coercedProgress.invoke()).floatValue();
        float fMin = Math.min(fFloatValue, fMo370toDpu2uoSUM) + fFloatValue;
        if (fMin <= 1.0f) {
            drawScope2 = drawScope;
            ProgressIndicatorKt.m2144drawLinearIndicatorqYKTg0g(drawScope2, fMin, 1.0f, this.$trackColor, fM3954getHeightimpl, this.$strokeCap);
        } else {
            drawScope2 = drawScope;
        }
        ProgressIndicatorKt.m2144drawLinearIndicatorqYKTg0g(drawScope2, 0.0f, fFloatValue, this.$color, fM3954getHeightimpl, this.$strokeCap);
        this.$drawStopIndicator.invoke(drawScope2);
    }
}
