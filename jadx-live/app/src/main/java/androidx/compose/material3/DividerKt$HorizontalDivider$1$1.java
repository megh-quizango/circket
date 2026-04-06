package androidx.compose.material3;

import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DividerKt$HorizontalDivider$1$1 extends t implements s9.c {
    final /* synthetic */ long $color;
    final /* synthetic */ float $thickness;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DividerKt$HorizontalDivider$1$1(float f, long j10) {
        super(1);
        this.$thickness = f;
        this.$color = j10;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(DrawScope drawScope) {
        float f = 2;
        DrawScope.m4686drawLineNGM6Ib0$default(drawScope, this.$color, OffsetKt.Offset(0.0f, drawScope.mo374toPx0680j_4(this.$thickness) / f), OffsetKt.Offset(Size.m3957getWidthimpl(drawScope.mo4700getSizeNHjbRc()), drawScope.mo374toPx0680j_4(this.$thickness) / f), drawScope.mo374toPx0680j_4(this.$thickness), 0, null, 0.0f, null, 0, 496, null);
    }
}
