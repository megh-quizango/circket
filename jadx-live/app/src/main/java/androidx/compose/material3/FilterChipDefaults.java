package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.FilterChipTokens;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class FilterChipDefaults {
    public static final int $stable = 0;
    private static final float Height;
    public static final FilterChipDefaults INSTANCE = new FilterChipDefaults();
    private static final float IconSize;

    static {
        FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
        Height = filterChipTokens.m3043getContainerHeightD9Ej5fM();
        IconSize = filterChipTokens.m3059getIconSizeD9Ej5fM();
    }

    private FilterChipDefaults() {
    }

    @Composable
    public final SelectableChipColors elevatedFilterChipColors(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1082953289, i10, -1, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipColors (Chip.kt:1430)");
        }
        SelectableChipColors defaultElevatedFilterChipColors$material3_release = getDefaultElevatedFilterChipColors$material3_release(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultElevatedFilterChipColors$material3_release;
    }

    @Composable
    /* JADX INFO: renamed from: elevatedFilterChipColors-XqyqHi0, reason: not valid java name */
    public final SelectableChipColors m1860elevatedFilterChipColorsXqyqHi0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, Composer composer, int i10, int i11, int i12) {
        long j22;
        long j23;
        long jM4168getUnspecified0d7_KjU = (i12 & 1) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j10;
        long jM4168getUnspecified0d7_KjU2 = (i12 & 2) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j11;
        long jM4168getUnspecified0d7_KjU3 = (i12 & 4) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j12;
        long jM4168getUnspecified0d7_KjU4 = (i12 & 8) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j13;
        long jM4168getUnspecified0d7_KjU5 = (i12 & 16) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j14;
        long jM4168getUnspecified0d7_KjU6 = (i12 & 32) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j15;
        long jM4168getUnspecified0d7_KjU7 = (i12 & 64) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j16;
        long jM4168getUnspecified0d7_KjU8 = (i12 & 128) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j17;
        long j24 = jM4168getUnspecified0d7_KjU;
        long jM4168getUnspecified0d7_KjU9 = (i12 & 256) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j18;
        long jM4168getUnspecified0d7_KjU10 = (i12 & 512) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j19;
        long jM4168getUnspecified0d7_KjU11 = (i12 & 1024) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j20;
        long jM4168getUnspecified0d7_KjU12 = (i12 & 2048) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j21;
        if (ComposerKt.isTraceInProgress()) {
            j22 = jM4168getUnspecified0d7_KjU11;
            j23 = jM4168getUnspecified0d7_KjU2;
            ComposerKt.traceEventStart(-915841711, i10, i11, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipColors (Chip.kt:1465)");
        } else {
            j22 = jM4168getUnspecified0d7_KjU11;
            j23 = jM4168getUnspecified0d7_KjU2;
        }
        SelectableChipColors selectableChipColorsM2219copydaRQuJA = getDefaultElevatedFilterChipColors$material3_release(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m2219copydaRQuJA(j24, j23, jM4168getUnspecified0d7_KjU3, jM4168getUnspecified0d7_KjU3, jM4168getUnspecified0d7_KjU4, jM4168getUnspecified0d7_KjU5, jM4168getUnspecified0d7_KjU6, jM4168getUnspecified0d7_KjU7, jM4168getUnspecified0d7_KjU8, jM4168getUnspecified0d7_KjU9, jM4168getUnspecified0d7_KjU10, j22, jM4168getUnspecified0d7_KjU12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return selectableChipColorsM2219copydaRQuJA;
    }

    @Composable
    /* JADX INFO: renamed from: elevatedFilterChipElevation-aqJV_2Y, reason: not valid java name */
    public final SelectableChipElevation m1861elevatedFilterChipElevationaqJV_2Y(float f, float f8, float f10, float f11, float f12, float f13, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f = FilterChipTokens.INSTANCE.m3045getElevatedContainerElevationD9Ej5fM();
        }
        if ((i11 & 2) != 0) {
            f8 = FilterChipTokens.INSTANCE.m3049getElevatedPressedContainerElevationD9Ej5fM();
        }
        if ((i11 & 4) != 0) {
            f10 = FilterChipTokens.INSTANCE.m3047getElevatedFocusContainerElevationD9Ej5fM();
        }
        if ((i11 & 8) != 0) {
            f11 = FilterChipTokens.INSTANCE.m3048getElevatedHoverContainerElevationD9Ej5fM();
        }
        if ((i11 & 16) != 0) {
            f12 = FilterChipTokens.INSTANCE.m3044getDraggedContainerElevationD9Ej5fM();
        }
        float f14 = f12;
        if ((i11 & 32) != 0) {
            f13 = FilterChipTokens.INSTANCE.m3046getElevatedDisabledContainerElevationD9Ej5fM();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(684803697, i10, -1, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipElevation (Chip.kt:1536)");
        }
        float f15 = f13;
        float f16 = f10;
        float f17 = f;
        SelectableChipElevation selectableChipElevation = new SelectableChipElevation(f17, f8, f16, f11, f14, f15, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return selectableChipElevation;
    }

    @Composable
    /* JADX INFO: renamed from: filterChipBorder-_7El2pE, reason: not valid java name */
    public final BorderStroke m1862filterChipBorder_7El2pE(boolean z10, boolean z11, long j10, long j11, long j12, long j13, float f, float f8, Composer composer, int i10, int i11) {
        long jM4131copywmQWz5c$default;
        long value = (i11 & 4) != 0 ? ColorSchemeKt.getValue(FilterChipTokens.INSTANCE.getFlatUnselectedOutlineColor(), composer, 6) : j10;
        long jM4167getTransparent0d7_KjU = (i11 & 8) != 0 ? Color.Companion.m4167getTransparent0d7_KjU() : j11;
        if ((i11 & 16) != 0) {
            FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
            jM4131copywmQWz5c$default = Color.m4131copywmQWz5c$default(ColorSchemeKt.getValue(filterChipTokens.getFlatDisabledUnselectedOutlineColor(), composer, 6), filterChipTokens.getFlatDisabledUnselectedOutlineOpacity(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM4131copywmQWz5c$default = j12;
        }
        long jM4167getTransparent0d7_KjU2 = (i11 & 32) != 0 ? Color.Companion.m4167getTransparent0d7_KjU() : j13;
        float fM3057getFlatUnselectedOutlineWidthD9Ej5fM = (i11 & 64) != 0 ? FilterChipTokens.INSTANCE.m3057getFlatUnselectedOutlineWidthD9Ej5fM() : f;
        float fM3053getFlatSelectedOutlineWidthD9Ej5fM = (i11 & 128) != 0 ? FilterChipTokens.INSTANCE.m3053getFlatSelectedOutlineWidthD9Ej5fM() : f8;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1138342447, i10, -1, "androidx.compose.material3.FilterChipDefaults.filterChipBorder (Chip.kt:1415)");
        }
        if (!z10) {
            value = z11 ? jM4167getTransparent0d7_KjU2 : jM4131copywmQWz5c$default;
        } else if (z11) {
            value = jM4167getTransparent0d7_KjU;
        }
        if (z11) {
            fM3057getFlatUnselectedOutlineWidthD9Ej5fM = fM3053getFlatSelectedOutlineWidthD9Ej5fM;
        }
        BorderStroke borderStrokeM261BorderStrokecXLIe8U = BorderStrokeKt.m261BorderStrokecXLIe8U(fM3057getFlatUnselectedOutlineWidthD9Ej5fM, value);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return borderStrokeM261BorderStrokecXLIe8U;
    }

    @Composable
    public final SelectableChipColors filterChipColors(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1743772077, i10, -1, "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1273)");
        }
        SelectableChipColors defaultFilterChipColors$material3_release = getDefaultFilterChipColors$material3_release(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultFilterChipColors$material3_release;
    }

    @Composable
    /* JADX INFO: renamed from: filterChipColors-XqyqHi0, reason: not valid java name */
    public final SelectableChipColors m1863filterChipColorsXqyqHi0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, Composer composer, int i10, int i11, int i12) {
        long j22;
        long j23;
        long jM4168getUnspecified0d7_KjU = (i12 & 1) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j10;
        long jM4168getUnspecified0d7_KjU2 = (i12 & 2) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j11;
        long jM4168getUnspecified0d7_KjU3 = (i12 & 4) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j12;
        long jM4168getUnspecified0d7_KjU4 = (i12 & 8) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j13;
        long jM4168getUnspecified0d7_KjU5 = (i12 & 16) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j14;
        long jM4168getUnspecified0d7_KjU6 = (i12 & 32) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j15;
        long jM4168getUnspecified0d7_KjU7 = (i12 & 64) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j16;
        long jM4168getUnspecified0d7_KjU8 = (i12 & 128) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j17;
        long j24 = jM4168getUnspecified0d7_KjU;
        long jM4168getUnspecified0d7_KjU9 = (i12 & 256) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j18;
        long jM4168getUnspecified0d7_KjU10 = (i12 & 512) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j19;
        long jM4168getUnspecified0d7_KjU11 = (i12 & 1024) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j20;
        long jM4168getUnspecified0d7_KjU12 = (i12 & 2048) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j21;
        if (ComposerKt.isTraceInProgress()) {
            j22 = jM4168getUnspecified0d7_KjU11;
            j23 = jM4168getUnspecified0d7_KjU2;
            ComposerKt.traceEventStart(-1831479801, i10, i11, "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1308)");
        } else {
            j22 = jM4168getUnspecified0d7_KjU11;
            j23 = jM4168getUnspecified0d7_KjU2;
        }
        SelectableChipColors selectableChipColorsM2219copydaRQuJA = getDefaultFilterChipColors$material3_release(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m2219copydaRQuJA(j24, j23, jM4168getUnspecified0d7_KjU3, jM4168getUnspecified0d7_KjU3, jM4168getUnspecified0d7_KjU4, jM4168getUnspecified0d7_KjU5, jM4168getUnspecified0d7_KjU6, jM4168getUnspecified0d7_KjU7, jM4168getUnspecified0d7_KjU8, jM4168getUnspecified0d7_KjU9, jM4168getUnspecified0d7_KjU10, j22, jM4168getUnspecified0d7_KjU12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return selectableChipColorsM2219copydaRQuJA;
    }

    @Composable
    /* JADX INFO: renamed from: filterChipElevation-aqJV_2Y, reason: not valid java name */
    public final SelectableChipElevation m1864filterChipElevationaqJV_2Y(float f, float f8, float f10, float f11, float f12, float f13, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f = FilterChipTokens.INSTANCE.m3050getFlatContainerElevationD9Ej5fM();
        }
        if ((i11 & 2) != 0) {
            f8 = FilterChipTokens.INSTANCE.m3054getFlatSelectedPressedContainerElevationD9Ej5fM();
        }
        if ((i11 & 4) != 0) {
            f10 = FilterChipTokens.INSTANCE.m3051getFlatSelectedFocusContainerElevationD9Ej5fM();
        }
        if ((i11 & 8) != 0) {
            f11 = FilterChipTokens.INSTANCE.m3052getFlatSelectedHoverContainerElevationD9Ej5fM();
        }
        if ((i11 & 16) != 0) {
            f12 = FilterChipTokens.INSTANCE.m3044getDraggedContainerElevationD9Ej5fM();
        }
        float f14 = f12;
        if ((i11 & 32) != 0) {
            f13 = f;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-757972185, i10, -1, "androidx.compose.material3.FilterChipDefaults.filterChipElevation (Chip.kt:1378)");
        }
        float f15 = f13;
        float f16 = f10;
        float f17 = f;
        SelectableChipElevation selectableChipElevation = new SelectableChipElevation(f17, f8, f16, f11, f14, f15, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return selectableChipElevation;
    }

    public final SelectableChipColors getDefaultElevatedFilterChipColors$material3_release(ColorScheme colorScheme) {
        SelectableChipColors defaultElevatedFilterChipColorsCached$material3_release = colorScheme.getDefaultElevatedFilterChipColorsCached$material3_release();
        if (defaultElevatedFilterChipColorsCached$material3_release != null) {
            return defaultElevatedFilterChipColorsCached$material3_release;
        }
        FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
        SelectableChipColors selectableChipColors = new SelectableChipColors(ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getElevatedUnselectedContainerColor()), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getUnselectedLabelTextColor()), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getUnselectedLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getUnselectedLeadingIconColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getElevatedDisabledContainerColor()), filterChipTokens.getElevatedDisabledContainerOpacity(), 0.0f, 0.0f, 0.0f, 14, null), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getDisabledLabelTextColor()), filterChipTokens.getDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getDisabledLeadingIconColor()), filterChipTokens.getDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getDisabledLeadingIconColor()), filterChipTokens.getDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getElevatedSelectedContainerColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getElevatedDisabledContainerColor()), filterChipTokens.getElevatedDisabledContainerOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getSelectedLabelTextColor()), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getSelectedLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getSelectedLeadingIconColor()), null);
        colorScheme.setDefaultElevatedFilterChipColorsCached$material3_release(selectableChipColors);
        return selectableChipColors;
    }

    public final SelectableChipColors getDefaultFilterChipColors$material3_release(ColorScheme colorScheme) {
        SelectableChipColors defaultFilterChipColorsCached$material3_release = colorScheme.getDefaultFilterChipColorsCached$material3_release();
        if (defaultFilterChipColorsCached$material3_release != null) {
            return defaultFilterChipColorsCached$material3_release;
        }
        Color.Companion companion = Color.Companion;
        long jM4167getTransparent0d7_KjU = companion.m4167getTransparent0d7_KjU();
        FilterChipTokens filterChipTokens = FilterChipTokens.INSTANCE;
        SelectableChipColors selectableChipColors = new SelectableChipColors(jM4167getTransparent0d7_KjU, ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getUnselectedLabelTextColor()), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getUnselectedLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getUnselectedLeadingIconColor()), companion.m4167getTransparent0d7_KjU(), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getDisabledLabelTextColor()), filterChipTokens.getDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getDisabledLeadingIconColor()), filterChipTokens.getDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getDisabledLeadingIconColor()), filterChipTokens.getDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getFlatSelectedContainerColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getFlatDisabledSelectedContainerColor()), filterChipTokens.getFlatDisabledSelectedContainerOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getSelectedLabelTextColor()), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getSelectedLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, filterChipTokens.getSelectedLeadingIconColor()), null);
        colorScheme.setDefaultFilterChipColorsCached$material3_release(selectableChipColors);
        return selectableChipColors;
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public final float m1865getHeightD9Ej5fM() {
        return Height;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1866getIconSizeD9Ej5fM() {
        return IconSize;
    }

    @Composable
    public final Shape getShape(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1598643637, i10, -1, "androidx.compose.material3.FilterChipDefaults.<get-shape> (Chip.kt:1547)");
        }
        Shape value = ShapesKt.getValue(FilterChipTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }
}
