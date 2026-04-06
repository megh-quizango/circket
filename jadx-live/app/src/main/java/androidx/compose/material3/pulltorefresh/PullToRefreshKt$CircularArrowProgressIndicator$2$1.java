package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PullToRefreshKt$CircularArrowProgressIndicator$2$1 extends t implements c {
    final /* synthetic */ State<Float> $alphaState;
    final /* synthetic */ long $color;
    final /* synthetic */ Path $path;
    final /* synthetic */ a $progress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullToRefreshKt$CircularArrowProgressIndicator$2$1(a aVar, State<Float> state, long j10, Path path) {
        super(1);
        this.$progress = aVar;
        this.$alphaState = state;
        this.$color = j10;
        this.$path = path;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(DrawScope drawScope) {
        ArrowValues ArrowValues = PullToRefreshKt.ArrowValues(((Number) this.$progress.invoke()).floatValue());
        float fFloatValue = this.$alphaState.getValue().floatValue();
        float rotation = ArrowValues.getRotation();
        long j10 = this.$color;
        Path path = this.$path;
        long jMo4699getCenterF1C5BW0 = drawScope.mo4699getCenterF1C5BW0();
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4627rotateUv8p0NA(rotation, jMo4699getCenterF1C5BW0);
            Rect rectM3927Rect3MmeM6k = RectKt.m3927Rect3MmeM6k(SizeKt.m3967getCenteruvyYCjk(drawScope.mo4700getSizeNHjbRc()), (drawScope.mo374toPx0680j_4(PullToRefreshKt.StrokeWidth) / 2.0f) + drawScope.mo374toPx0680j_4(PullToRefreshKt.ArcRadius));
            PullToRefreshKt.m2766drawCircularIndicatorKzyDr3Q(drawScope, j10, fFloatValue, ArrowValues, rectM3927Rect3MmeM6k, PullToRefreshKt.StrokeWidth);
            PullToRefreshKt.m2765drawArrowuDrxG_w(drawScope, path, rectM3927Rect3MmeM6k, j10, fFloatValue, ArrowValues, PullToRefreshKt.StrokeWidth);
        } finally {
            a5.a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }
}
