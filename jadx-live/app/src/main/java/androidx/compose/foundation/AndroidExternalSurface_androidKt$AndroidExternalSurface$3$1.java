package androidx.compose.foundation;

import android.view.SurfaceView;
import androidx.compose.foundation.AndroidExternalSurfaceZOrder;
import androidx.compose.ui.unit.IntSize;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1 extends t implements c {
    final /* synthetic */ boolean $isOpaque;
    final /* synthetic */ boolean $isSecure;
    final /* synthetic */ long $surfaceSize;
    final /* synthetic */ int $zOrder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1(long j10, boolean z10, int i10, boolean z11) {
        super(1);
        this.$surfaceSize = j10;
        this.$isOpaque = z10;
        this.$zOrder = i10;
        this.$isSecure = z11;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((SurfaceView) obj);
        return r0.f1833a;
    }

    public final void invoke(SurfaceView surfaceView) {
        if (IntSize.m7008equalsimpl0(this.$surfaceSize, IntSize.Companion.m7015getZeroYbymL2g())) {
            surfaceView.getHolder().setSizeFromLayout();
        } else {
            surfaceView.getHolder().setFixedSize(IntSize.m7010getWidthimpl(this.$surfaceSize), IntSize.m7009getHeightimpl(this.$surfaceSize));
        }
        surfaceView.getHolder().setFormat(this.$isOpaque ? -1 : -3);
        int i10 = this.$zOrder;
        AndroidExternalSurfaceZOrder.Companion companion = AndroidExternalSurfaceZOrder.Companion;
        if (AndroidExternalSurfaceZOrder.m222equalsimpl0(i10, companion.m226getBehindB_4ceCc())) {
            surfaceView.setZOrderOnTop(false);
        } else if (AndroidExternalSurfaceZOrder.m222equalsimpl0(i10, companion.m227getMediaOverlayB_4ceCc())) {
            surfaceView.setZOrderMediaOverlay(true);
        } else if (AndroidExternalSurfaceZOrder.m222equalsimpl0(i10, companion.m228getOnTopB_4ceCc())) {
            surfaceView.setZOrderOnTop(true);
        }
        surfaceView.setSecure(this.$isSecure);
    }
}
