package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.PlatformMagnifierFactoryApi28Impl;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.InlineClassHelperKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Density;
import u9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
@RequiresApi(29)
public final class PlatformMagnifierFactoryApi29Impl implements PlatformMagnifierFactory {
    public static final int $stable = 0;
    public static final PlatformMagnifierFactoryApi29Impl INSTANCE = new PlatformMagnifierFactoryApi29Impl();
    private static final boolean canUpdateZoom = true;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 1)
    @RequiresApi(29)
    public static final class PlatformMagnifierImpl extends PlatformMagnifierFactoryApi28Impl.PlatformMagnifierImpl {
        public static final int $stable = 0;

        public PlatformMagnifierImpl(Magnifier magnifier) {
            super(magnifier);
        }

        @Override // androidx.compose.foundation.PlatformMagnifierFactoryApi28Impl.PlatformMagnifierImpl, androidx.compose.foundation.PlatformMagnifier
        /* JADX INFO: renamed from: update-Wko1d7g */
        public void mo326updateWko1d7g(long j10, long j11, float f) {
            if (!Float.isNaN(f)) {
                getMagnifier().setZoom(f);
            }
            if (OffsetKt.m3907isSpecifiedk4lQ0M(j11)) {
                getMagnifier().show(Offset.m3888getXimpl(j10), Offset.m3889getYimpl(j10), Offset.m3888getXimpl(j11), Offset.m3889getYimpl(j11));
            } else {
                getMagnifier().show(Offset.m3888getXimpl(j10), Offset.m3889getYimpl(j10));
            }
        }
    }

    private PlatformMagnifierFactoryApi29Impl() {
    }

    @Override // androidx.compose.foundation.PlatformMagnifierFactory
    public boolean getCanUpdateZoom() {
        return canUpdateZoom;
    }

    @Override // androidx.compose.foundation.PlatformMagnifierFactory
    /* JADX INFO: renamed from: create-nHHXs2Y */
    public PlatformMagnifierImpl mo327createnHHXs2Y(View view, boolean z10, long j10, float f, float f8, boolean z11, Density density, float f10) {
        if (z10) {
            return new PlatformMagnifierImpl(new Magnifier(view));
        }
        long jMo375toSizeXkaWNTQ = density.mo375toSizeXkaWNTQ(j10);
        float fMo374toPx0680j_4 = density.mo374toPx0680j_4(f);
        float fMo374toPx0680j_42 = density.mo374toPx0680j_4(f8);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jMo375toSizeXkaWNTQ != InlineClassHelperKt.UnspecifiedPackedFloats) {
            builder.setSize(c.b(Size.m3957getWidthimpl(jMo375toSizeXkaWNTQ)), c.b(Size.m3954getHeightimpl(jMo375toSizeXkaWNTQ)));
        }
        if (!Float.isNaN(fMo374toPx0680j_4)) {
            builder.setCornerRadius(fMo374toPx0680j_4);
        }
        if (!Float.isNaN(fMo374toPx0680j_42)) {
            builder.setElevation(fMo374toPx0680j_42);
        }
        if (!Float.isNaN(f10)) {
            builder.setInitialZoom(f10);
        }
        builder.setClippingEnabled(z11);
        return new PlatformMagnifierImpl(builder.build());
    }
}
