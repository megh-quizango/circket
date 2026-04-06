package androidx.compose.material3;

import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class IconKt$Icon$4$1 extends t implements s9.c {
    final /* synthetic */ Painter $painter;
    final /* synthetic */ ColorProducer $tint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconKt$Icon$4$1(Painter painter, ColorProducer colorProducer) {
        super(1);
        this.$painter = painter;
        this.$tint = colorProducer;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(DrawScope drawScope) {
        ColorFilter colorFilterM4173tintxETnrds$default;
        Painter painter = this.$painter;
        ColorProducer colorProducer = this.$tint;
        long jMo4700getSizeNHjbRc = drawScope.mo4700getSizeNHjbRc();
        if (colorProducer != null) {
            colorFilterM4173tintxETnrds$default = ColorFilter.Companion.m4173tintxETnrds$default(ColorFilter.Companion, colorProducer.mo1806invoke0d7_KjU(), 0, 2, null);
        } else {
            colorFilterM4173tintxETnrds$default = null;
        }
        Painter.m4825drawx_KDEd0$default(painter, drawScope, jMo4700getSizeNHjbRc, 0.0f, colorFilterM4173tintxETnrds$default, 2, null);
    }
}
