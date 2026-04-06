package androidx.compose.material3;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RippleKt {
    private static final RippleNodeFactory DefaultBoundedRipple;
    private static final RippleNodeFactory DefaultUnboundedRipple;
    private static final ProvidableCompositionLocal<Boolean> LocalUseFallbackRippleImplementation = CompositionLocalKt.staticCompositionLocalOf(RippleKt$LocalUseFallbackRippleImplementation$1.INSTANCE);
    private static final ProvidableCompositionLocal<RippleConfiguration> LocalRippleConfiguration = CompositionLocalKt.compositionLocalOf$default(null, RippleKt$LocalRippleConfiguration$1.INSTANCE, 1, null);

    static {
        Dp.Companion companion = Dp.Companion;
        float fM6859getUnspecifiedD9Ej5fM = companion.m6859getUnspecifiedD9Ej5fM();
        Color.Companion companion2 = Color.Companion;
        DefaultBoundedRipple = new RippleNodeFactory(true, fM6859getUnspecifiedD9Ej5fM, companion2.m4168getUnspecified0d7_KjU(), (k) null);
        DefaultUnboundedRipple = new RippleNodeFactory(false, companion.m6859getUnspecifiedD9Ej5fM(), companion2.m4168getUnspecified0d7_KjU(), (k) null);
    }

    @ExperimentalMaterial3Api
    public static final ProvidableCompositionLocal<RippleConfiguration> getLocalRippleConfiguration() {
        return LocalRippleConfiguration;
    }

    @ExperimentalMaterial3Api
    public static /* synthetic */ void getLocalRippleConfiguration$annotations() {
    }

    @ExperimentalMaterial3Api
    public static final ProvidableCompositionLocal<Boolean> getLocalUseFallbackRippleImplementation() {
        return LocalUseFallbackRippleImplementation;
    }

    @ExperimentalMaterial3Api
    public static /* synthetic */ void getLocalUseFallbackRippleImplementation$annotations() {
    }

    @Stable
    /* JADX INFO: renamed from: ripple-H2RKhps, reason: not valid java name */
    public static final IndicationNodeFactory m2161rippleH2RKhps(boolean z10, float f, long j10) {
        return (Dp.m6844equalsimpl0(f, Dp.Companion.m6859getUnspecifiedD9Ej5fM()) && Color.m4133equalsimpl0(j10, Color.Companion.m4168getUnspecified0d7_KjU())) ? z10 ? DefaultBoundedRipple : DefaultUnboundedRipple : new RippleNodeFactory(z10, f, j10, (k) null);
    }

    /* JADX INFO: renamed from: ripple-H2RKhps$default, reason: not valid java name */
    public static /* synthetic */ IndicationNodeFactory m2162rippleH2RKhps$default(boolean z10, float f, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        if ((i10 & 4) != 0) {
            j10 = Color.Companion.m4168getUnspecified0d7_KjU();
        }
        return m2161rippleH2RKhps(z10, f, j10);
    }

    @Stable
    /* JADX INFO: renamed from: ripple-wH6b6FI, reason: not valid java name */
    public static final IndicationNodeFactory m2163ripplewH6b6FI(ColorProducer colorProducer, boolean z10, float f) {
        return new RippleNodeFactory(z10, f, colorProducer, (k) null);
    }

    /* JADX INFO: renamed from: ripple-wH6b6FI$default, reason: not valid java name */
    public static /* synthetic */ IndicationNodeFactory m2164ripplewH6b6FI$default(ColorProducer colorProducer, boolean z10, float f, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        return m2163ripplewH6b6FI(colorProducer, z10, f);
    }

    @Composable
    /* JADX INFO: renamed from: rippleOrFallbackImplementation-9IZ8Weo, reason: not valid java name */
    public static final Indication m2165rippleOrFallbackImplementation9IZ8Weo(boolean z10, float f, long j10, Composer composer, int i10, int i11) {
        Composer composer2;
        Indication indicationM2161rippleH2RKhps;
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i11 & 2) != 0) {
            f = Dp.Companion.m6859getUnspecifiedD9Ej5fM();
        }
        float f8 = f;
        if ((i11 & 4) != 0) {
            j10 = Color.Companion.m4168getUnspecified0d7_KjU();
        }
        long j11 = j10;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1315814667, i10, -1, "androidx.compose.material3.rippleOrFallbackImplementation (Ripple.kt:230)");
        }
        composer.startReplaceGroup(-1280632857);
        if (((Boolean) composer.consume(LocalUseFallbackRippleImplementation)).booleanValue()) {
            composer2 = composer;
            indicationM2161rippleH2RKhps = androidx.compose.material.ripple.RippleKt.m1481rememberRipple9IZ8Weo(z11, f8, j11, composer2, i10 & AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, 0);
        } else {
            composer2 = composer;
            indicationM2161rippleH2RKhps = m2161rippleH2RKhps(z11, f8, j11);
        }
        composer2.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return indicationM2161rippleH2RKhps;
    }
}
