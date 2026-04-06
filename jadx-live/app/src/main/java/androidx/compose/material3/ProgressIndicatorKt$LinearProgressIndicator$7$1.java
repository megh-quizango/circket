package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ProgressIndicatorKt$LinearProgressIndicator$7$1 extends t implements s9.c {
    final /* synthetic */ long $color;
    final /* synthetic */ State<Float> $firstLineHead;
    final /* synthetic */ State<Float> $firstLineTail;
    final /* synthetic */ float $gapSize;
    final /* synthetic */ State<Float> $secondLineHead;
    final /* synthetic */ State<Float> $secondLineTail;
    final /* synthetic */ int $strokeCap;
    final /* synthetic */ long $trackColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressIndicatorKt$LinearProgressIndicator$7$1(int i10, float f, State<Float> state, long j10, State<Float> state2, long j11, State<Float> state3, State<Float> state4) {
        super(1);
        this.$strokeCap = i10;
        this.$gapSize = f;
        this.$firstLineHead = state;
        this.$trackColor = j10;
        this.$firstLineTail = state2;
        this.$color = j11;
        this.$secondLineHead = state3;
        this.$secondLineTail = state4;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(DrawScope drawScope) {
        DrawScope drawScope2;
        float fM3954getHeightimpl = Size.m3954getHeightimpl(drawScope.mo4700getSizeNHjbRc());
        float fM6839constructorimpl = ((StrokeCap.m4497equalsimpl0(this.$strokeCap, StrokeCap.Companion.m4501getButtKaPHkGw()) || Size.m3954getHeightimpl(drawScope.mo4700getSizeNHjbRc()) > Size.m3957getWidthimpl(drawScope.mo4700getSizeNHjbRc())) ? this.$gapSize : Dp.m6839constructorimpl(drawScope.mo370toDpu2uoSUM(fM3954getHeightimpl) + this.$gapSize)) / drawScope.mo370toDpu2uoSUM(Size.m3957getWidthimpl(drawScope.mo4700getSizeNHjbRc()));
        if (this.$firstLineHead.getValue().floatValue() < 1.0f - fM6839constructorimpl) {
            drawScope2 = drawScope;
            ProgressIndicatorKt.m2144drawLinearIndicatorqYKTg0g(drawScope2, this.$firstLineHead.getValue().floatValue() > 0.0f ? this.$firstLineHead.getValue().floatValue() + fM6839constructorimpl : 0.0f, 1.0f, this.$trackColor, fM3954getHeightimpl, this.$strokeCap);
        } else {
            drawScope2 = drawScope;
        }
        if (this.$firstLineHead.getValue().floatValue() - this.$firstLineTail.getValue().floatValue() > 0.0f) {
            ProgressIndicatorKt.m2144drawLinearIndicatorqYKTg0g(drawScope2, this.$firstLineHead.getValue().floatValue(), this.$firstLineTail.getValue().floatValue(), this.$color, fM3954getHeightimpl, this.$strokeCap);
        }
        if (this.$firstLineTail.getValue().floatValue() > fM6839constructorimpl) {
            ProgressIndicatorKt.m2144drawLinearIndicatorqYKTg0g(drawScope2, this.$secondLineHead.getValue().floatValue() > 0.0f ? this.$secondLineHead.getValue().floatValue() + fM6839constructorimpl : 0.0f, this.$firstLineTail.getValue().floatValue() < 1.0f ? this.$firstLineTail.getValue().floatValue() - fM6839constructorimpl : 1.0f, this.$trackColor, fM3954getHeightimpl, this.$strokeCap);
        }
        if (this.$secondLineHead.getValue().floatValue() - this.$secondLineTail.getValue().floatValue() > 0.0f) {
            ProgressIndicatorKt.m2144drawLinearIndicatorqYKTg0g(drawScope2, this.$secondLineHead.getValue().floatValue(), this.$secondLineTail.getValue().floatValue(), this.$color, fM3954getHeightimpl, this.$strokeCap);
        }
        if (this.$secondLineTail.getValue().floatValue() > fM6839constructorimpl) {
            ProgressIndicatorKt.m2144drawLinearIndicatorqYKTg0g(drawScope2, 0.0f, this.$secondLineTail.getValue().floatValue() < 1.0f ? this.$secondLineTail.getValue().floatValue() - fM6839constructorimpl : 1.0f, this.$trackColor, fM3954getHeightimpl, this.$strokeCap);
        }
    }
}
