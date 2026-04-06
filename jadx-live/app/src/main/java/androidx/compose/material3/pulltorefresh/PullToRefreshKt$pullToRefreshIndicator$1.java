package androidx.compose.material3.pulltorefresh;

import a5.a;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PullToRefreshKt$pullToRefreshIndicator$1 extends t implements c {
    public static final PullToRefreshKt$pullToRefreshIndicator$1 INSTANCE = new PullToRefreshKt$pullToRefreshIndicator$1();

    public PullToRefreshKt$pullToRefreshIndicator$1() {
        super(1);
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ContentDrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(ContentDrawScope contentDrawScope) {
        int iM4121getIntersectrtfAjoo = ClipOp.Companion.m4121getIntersectrtfAjoo();
        DrawContext drawContext = contentDrawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4624clipRectN_I0leg(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, iM4121getIntersectrtfAjoo);
            contentDrawScope.drawContent();
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }
}
