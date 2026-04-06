package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SliderDefaults$Track$4$1 extends t implements e {
    final /* synthetic */ SliderColors $colors;
    final /* synthetic */ boolean $enabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderDefaults$Track$4$1(SliderColors sliderColors, boolean z10) {
        super(2);
        this.$colors = sliderColors;
        this.$enabled = z10;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m2258invokeUv8p0NA((DrawScope) obj, ((Offset) obj2).m3898unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
    public final void m2258invokeUv8p0NA(DrawScope drawScope, long j10) {
        SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
        sliderDefaults.m2248drawStopIndicatorx3O1jOs(drawScope, j10, sliderDefaults.m2256getTrackStopIndicatorSizeD9Ej5fM(), this.$colors.m2245trackColorWaAFU9c$material3_release(this.$enabled, true));
    }
}
