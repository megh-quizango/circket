package androidx.compose.material3;

import androidx.compose.material3.tokens.ColorDarkTokens;
import androidx.compose.material3.tokens.ColorLightTokens;
import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.material3.tokens.PaletteTokens;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ReadOnlyComposable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import androidx.media3.common.C;
import d9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ColorSchemeKt {
    public static final float DisabledAlpha = 0.38f;
    private static final ProvidableCompositionLocal<ColorScheme> LocalColorScheme = CompositionLocalKt.staticCompositionLocalOf(ColorSchemeKt$LocalColorScheme$1.INSTANCE);
    private static final ProvidableCompositionLocal<Boolean> LocalTonalElevationEnabled = CompositionLocalKt.staticCompositionLocalOf(ColorSchemeKt$LocalTonalElevationEnabled$1.INSTANCE);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ColorSchemeKeyTokens.values().length];
            try {
                iArr[ColorSchemeKeyTokens.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Error.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColorSchemeKeyTokens.ErrorContainer.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ColorSchemeKeyTokens.InverseOnSurface.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ColorSchemeKeyTokens.InversePrimary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ColorSchemeKeyTokens.InverseSurface.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnBackground.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnErrorContainer.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnPrimary.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnPrimaryContainer.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSecondary.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSecondaryContainer.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSurface.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnSurfaceVariant.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceTint.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnTertiary.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OnTertiaryContainer.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Outline.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[ColorSchemeKeyTokens.OutlineVariant.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Primary.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[ColorSchemeKeyTokens.PrimaryContainer.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Scrim.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Secondary.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SecondaryContainer.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Surface.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceVariant.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceBright.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainer.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerHigh.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerHighest.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerLow.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceContainerLowest.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[ColorSchemeKeyTokens.SurfaceDim.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[ColorSchemeKeyTokens.Tertiary.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[ColorSchemeKeyTokens.TertiaryContainer.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Composable
    @ReadOnlyComposable
    /* JADX INFO: renamed from: applyTonalElevation-RFCenO8, reason: not valid java name */
    public static final long m1666applyTonalElevationRFCenO8(ColorScheme colorScheme, long j10, float f, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1610977682, i10, -1, "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:895)");
        }
        boolean zBooleanValue = ((Boolean) composer.consume(LocalTonalElevationEnabled)).booleanValue();
        if (Color.m4133equalsimpl0(j10, colorScheme.m1654getSurface0d7_KjU()) && zBooleanValue) {
            j10 = m1677surfaceColorAtElevation3ABfNKs(colorScheme, f);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return j10;
    }

    @Stable
    /* JADX INFO: renamed from: contentColorFor-4WTKRHQ, reason: not valid java name */
    public static final long m1667contentColorFor4WTKRHQ(ColorScheme colorScheme, long j10) {
        return Color.m4133equalsimpl0(j10, colorScheme.m1649getPrimary0d7_KjU()) ? colorScheme.m1639getOnPrimary0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1652getSecondary0d7_KjU()) ? colorScheme.m1641getOnSecondary0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1664getTertiary0d7_KjU()) ? colorScheme.m1645getOnTertiary0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1630getBackground0d7_KjU()) ? colorScheme.m1636getOnBackground0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1631getError0d7_KjU()) ? colorScheme.m1637getOnError0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1650getPrimaryContainer0d7_KjU()) ? colorScheme.m1640getOnPrimaryContainer0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1653getSecondaryContainer0d7_KjU()) ? colorScheme.m1642getOnSecondaryContainer0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1665getTertiaryContainer0d7_KjU()) ? colorScheme.m1646getOnTertiaryContainer0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1632getErrorContainer0d7_KjU()) ? colorScheme.m1638getOnErrorContainer0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1635getInverseSurface0d7_KjU()) ? colorScheme.m1633getInverseOnSurface0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1654getSurface0d7_KjU()) ? colorScheme.m1643getOnSurface0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1663getSurfaceVariant0d7_KjU()) ? colorScheme.m1644getOnSurfaceVariant0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1655getSurfaceBright0d7_KjU()) ? colorScheme.m1643getOnSurface0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1656getSurfaceContainer0d7_KjU()) ? colorScheme.m1643getOnSurface0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1657getSurfaceContainerHigh0d7_KjU()) ? colorScheme.m1643getOnSurface0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1658getSurfaceContainerHighest0d7_KjU()) ? colorScheme.m1643getOnSurface0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1659getSurfaceContainerLow0d7_KjU()) ? colorScheme.m1643getOnSurface0d7_KjU() : Color.m4133equalsimpl0(j10, colorScheme.m1660getSurfaceContainerLowest0d7_KjU()) ? colorScheme.m1643getOnSurface0d7_KjU() : Color.Companion.m4168getUnspecified0d7_KjU();
    }

    @Composable
    @ReadOnlyComposable
    /* JADX INFO: renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m1668contentColorForek8zF_U(long j10, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(509589638, i10, -1, "androidx.compose.material3.contentColorFor (ColorScheme.kt:878)");
        }
        composer.startReplaceGroup(-1680936624);
        long jM1667contentColorFor4WTKRHQ = m1667contentColorFor4WTKRHQ(MaterialTheme.INSTANCE.getColorScheme(composer, 6), j10);
        if (jM1667contentColorFor4WTKRHQ == 16) {
            jM1667contentColorFor4WTKRHQ = ((Color) composer.consume(ContentColorKt.getLocalContentColor())).m4142unboximpl();
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jM1667contentColorFor4WTKRHQ;
    }

    /* JADX INFO: renamed from: darkColorScheme-C-Xl9yA, reason: not valid java name */
    public static final ColorScheme m1669darkColorSchemeCXl9yA(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45) {
        return new ColorScheme(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j45, j40, j41, j42, j43, j44, null);
    }

    /* JADX INFO: renamed from: darkColorScheme-C-Xl9yA$default, reason: not valid java name */
    public static /* synthetic */ ColorScheme m1670darkColorSchemeCXl9yA$default(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, int i10, int i11, Object obj) {
        long jM2833getPrimary0d7_KjU = (i10 & 1) != 0 ? ColorDarkTokens.INSTANCE.m2833getPrimary0d7_KjU() : j10;
        long jM2817getOnPrimary0d7_KjU = (i10 & 2) != 0 ? ColorDarkTokens.INSTANCE.m2817getOnPrimary0d7_KjU() : j11;
        long jM2834getPrimaryContainer0d7_KjU = (i10 & 4) != 0 ? ColorDarkTokens.INSTANCE.m2834getPrimaryContainer0d7_KjU() : j12;
        long jM2818getOnPrimaryContainer0d7_KjU = (i10 & 8) != 0 ? ColorDarkTokens.INSTANCE.m2818getOnPrimaryContainer0d7_KjU() : j13;
        long jM2812getInversePrimary0d7_KjU = (i10 & 16) != 0 ? ColorDarkTokens.INSTANCE.m2812getInversePrimary0d7_KjU() : j14;
        long jM2838getSecondary0d7_KjU = (i10 & 32) != 0 ? ColorDarkTokens.INSTANCE.m2838getSecondary0d7_KjU() : j15;
        long jM2821getOnSecondary0d7_KjU = (i10 & 64) != 0 ? ColorDarkTokens.INSTANCE.m2821getOnSecondary0d7_KjU() : j16;
        long jM2839getSecondaryContainer0d7_KjU = (i10 & 128) != 0 ? ColorDarkTokens.INSTANCE.m2839getSecondaryContainer0d7_KjU() : j17;
        long j46 = jM2833getPrimary0d7_KjU;
        long jM2822getOnSecondaryContainer0d7_KjU = (i10 & 256) != 0 ? ColorDarkTokens.INSTANCE.m2822getOnSecondaryContainer0d7_KjU() : j18;
        long jM2852getTertiary0d7_KjU = (i10 & 512) != 0 ? ColorDarkTokens.INSTANCE.m2852getTertiary0d7_KjU() : j19;
        long jM2827getOnTertiary0d7_KjU = (i10 & 1024) != 0 ? ColorDarkTokens.INSTANCE.m2827getOnTertiary0d7_KjU() : j20;
        long jM2853getTertiaryContainer0d7_KjU = (i10 & 2048) != 0 ? ColorDarkTokens.INSTANCE.m2853getTertiaryContainer0d7_KjU() : j21;
        long jM2828getOnTertiaryContainer0d7_KjU = (i10 & 4096) != 0 ? ColorDarkTokens.INSTANCE.m2828getOnTertiaryContainer0d7_KjU() : j22;
        long jM2808getBackground0d7_KjU = (i10 & 8192) != 0 ? ColorDarkTokens.INSTANCE.m2808getBackground0d7_KjU() : j23;
        long jM2814getOnBackground0d7_KjU = (i10 & 16384) != 0 ? ColorDarkTokens.INSTANCE.m2814getOnBackground0d7_KjU() : j24;
        long jM2842getSurface0d7_KjU = (i10 & 32768) != 0 ? ColorDarkTokens.INSTANCE.m2842getSurface0d7_KjU() : j25;
        long jM2825getOnSurface0d7_KjU = (i10 & 65536) != 0 ? ColorDarkTokens.INSTANCE.m2825getOnSurface0d7_KjU() : j26;
        long jM2851getSurfaceVariant0d7_KjU = (i10 & 131072) != 0 ? ColorDarkTokens.INSTANCE.m2851getSurfaceVariant0d7_KjU() : j27;
        long jM2826getOnSurfaceVariant0d7_KjU = (i10 & 262144) != 0 ? ColorDarkTokens.INSTANCE.m2826getOnSurfaceVariant0d7_KjU() : j28;
        long j47 = (i10 & 524288) != 0 ? j46 : j29;
        long jM2813getInverseSurface0d7_KjU = (i10 & 1048576) != 0 ? ColorDarkTokens.INSTANCE.m2813getInverseSurface0d7_KjU() : j30;
        long jM2811getInverseOnSurface0d7_KjU = (i10 & 2097152) != 0 ? ColorDarkTokens.INSTANCE.m2811getInverseOnSurface0d7_KjU() : j31;
        long jM2809getError0d7_KjU = (i10 & 4194304) != 0 ? ColorDarkTokens.INSTANCE.m2809getError0d7_KjU() : j32;
        long jM2815getOnError0d7_KjU = (i10 & 8388608) != 0 ? ColorDarkTokens.INSTANCE.m2815getOnError0d7_KjU() : j33;
        long jM2810getErrorContainer0d7_KjU = (i10 & 16777216) != 0 ? ColorDarkTokens.INSTANCE.m2810getErrorContainer0d7_KjU() : j34;
        long jM2816getOnErrorContainer0d7_KjU = (i10 & 33554432) != 0 ? ColorDarkTokens.INSTANCE.m2816getOnErrorContainer0d7_KjU() : j35;
        long jM2831getOutline0d7_KjU = (i10 & 67108864) != 0 ? ColorDarkTokens.INSTANCE.m2831getOutline0d7_KjU() : j36;
        long jM2832getOutlineVariant0d7_KjU = (i10 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? ColorDarkTokens.INSTANCE.m2832getOutlineVariant0d7_KjU() : j37;
        long jM2837getScrim0d7_KjU = (i10 & 268435456) != 0 ? ColorDarkTokens.INSTANCE.m2837getScrim0d7_KjU() : j38;
        long jM2843getSurfaceBright0d7_KjU = (i10 & C.BUFFER_FLAG_LAST_SAMPLE) != 0 ? ColorDarkTokens.INSTANCE.m2843getSurfaceBright0d7_KjU() : j39;
        long jM2844getSurfaceContainer0d7_KjU = (i10 & 1073741824) != 0 ? ColorDarkTokens.INSTANCE.m2844getSurfaceContainer0d7_KjU() : j40;
        long jM2845getSurfaceContainerHigh0d7_KjU = (i10 & Integer.MIN_VALUE) != 0 ? ColorDarkTokens.INSTANCE.m2845getSurfaceContainerHigh0d7_KjU() : j41;
        long jM2846getSurfaceContainerHighest0d7_KjU = (i11 & 1) != 0 ? ColorDarkTokens.INSTANCE.m2846getSurfaceContainerHighest0d7_KjU() : j42;
        long jM2847getSurfaceContainerLow0d7_KjU = (i11 & 2) != 0 ? ColorDarkTokens.INSTANCE.m2847getSurfaceContainerLow0d7_KjU() : j43;
        long jM2848getSurfaceContainerLowest0d7_KjU = (i11 & 4) != 0 ? ColorDarkTokens.INSTANCE.m2848getSurfaceContainerLowest0d7_KjU() : j44;
        if ((i11 & 8) != 0) {
            j45 = ColorDarkTokens.INSTANCE.m2849getSurfaceDim0d7_KjU();
        }
        return m1669darkColorSchemeCXl9yA(j46, jM2817getOnPrimary0d7_KjU, jM2834getPrimaryContainer0d7_KjU, jM2818getOnPrimaryContainer0d7_KjU, jM2812getInversePrimary0d7_KjU, jM2838getSecondary0d7_KjU, jM2821getOnSecondary0d7_KjU, jM2839getSecondaryContainer0d7_KjU, jM2822getOnSecondaryContainer0d7_KjU, jM2852getTertiary0d7_KjU, jM2827getOnTertiary0d7_KjU, jM2853getTertiaryContainer0d7_KjU, jM2828getOnTertiaryContainer0d7_KjU, jM2808getBackground0d7_KjU, jM2814getOnBackground0d7_KjU, jM2842getSurface0d7_KjU, jM2825getOnSurface0d7_KjU, jM2851getSurfaceVariant0d7_KjU, jM2826getOnSurfaceVariant0d7_KjU, j47, jM2813getInverseSurface0d7_KjU, jM2811getInverseOnSurface0d7_KjU, jM2809getError0d7_KjU, jM2815getOnError0d7_KjU, jM2810getErrorContainer0d7_KjU, jM2816getOnErrorContainer0d7_KjU, jM2831getOutline0d7_KjU, jM2832getOutlineVariant0d7_KjU, jM2837getScrim0d7_KjU, jM2843getSurfaceBright0d7_KjU, jM2844getSurfaceContainer0d7_KjU, jM2845getSurfaceContainerHigh0d7_KjU, jM2846getSurfaceContainerHighest0d7_KjU, jM2847getSurfaceContainerLow0d7_KjU, jM2848getSurfaceContainerLowest0d7_KjU, j45);
    }

    @e
    /* JADX INFO: renamed from: darkColorScheme-G1PFc-w, reason: not valid java name */
    public static final /* synthetic */ ColorScheme m1671darkColorSchemeG1PFcw(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38) {
        return m1670darkColorSchemeCXl9yA$default(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -536870912, 15, null);
    }

    /* JADX INFO: renamed from: darkColorScheme-G1PFc-w$default, reason: not valid java name */
    public static /* synthetic */ ColorScheme m1672darkColorSchemeG1PFcw$default(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, int i10, Object obj) {
        long jM2833getPrimary0d7_KjU = (i10 & 1) != 0 ? ColorDarkTokens.INSTANCE.m2833getPrimary0d7_KjU() : j10;
        long jM2817getOnPrimary0d7_KjU = (i10 & 2) != 0 ? ColorDarkTokens.INSTANCE.m2817getOnPrimary0d7_KjU() : j11;
        long jM2834getPrimaryContainer0d7_KjU = (i10 & 4) != 0 ? ColorDarkTokens.INSTANCE.m2834getPrimaryContainer0d7_KjU() : j12;
        long jM2818getOnPrimaryContainer0d7_KjU = (i10 & 8) != 0 ? ColorDarkTokens.INSTANCE.m2818getOnPrimaryContainer0d7_KjU() : j13;
        long jM2812getInversePrimary0d7_KjU = (i10 & 16) != 0 ? ColorDarkTokens.INSTANCE.m2812getInversePrimary0d7_KjU() : j14;
        long jM2838getSecondary0d7_KjU = (i10 & 32) != 0 ? ColorDarkTokens.INSTANCE.m2838getSecondary0d7_KjU() : j15;
        long jM2821getOnSecondary0d7_KjU = (i10 & 64) != 0 ? ColorDarkTokens.INSTANCE.m2821getOnSecondary0d7_KjU() : j16;
        long jM2839getSecondaryContainer0d7_KjU = (i10 & 128) != 0 ? ColorDarkTokens.INSTANCE.m2839getSecondaryContainer0d7_KjU() : j17;
        long j39 = jM2833getPrimary0d7_KjU;
        long jM2822getOnSecondaryContainer0d7_KjU = (i10 & 256) != 0 ? ColorDarkTokens.INSTANCE.m2822getOnSecondaryContainer0d7_KjU() : j18;
        long jM2852getTertiary0d7_KjU = (i10 & 512) != 0 ? ColorDarkTokens.INSTANCE.m2852getTertiary0d7_KjU() : j19;
        long jM2827getOnTertiary0d7_KjU = (i10 & 1024) != 0 ? ColorDarkTokens.INSTANCE.m2827getOnTertiary0d7_KjU() : j20;
        long jM2853getTertiaryContainer0d7_KjU = (i10 & 2048) != 0 ? ColorDarkTokens.INSTANCE.m2853getTertiaryContainer0d7_KjU() : j21;
        long jM2828getOnTertiaryContainer0d7_KjU = (i10 & 4096) != 0 ? ColorDarkTokens.INSTANCE.m2828getOnTertiaryContainer0d7_KjU() : j22;
        long jM2808getBackground0d7_KjU = (i10 & 8192) != 0 ? ColorDarkTokens.INSTANCE.m2808getBackground0d7_KjU() : j23;
        long jM2814getOnBackground0d7_KjU = (i10 & 16384) != 0 ? ColorDarkTokens.INSTANCE.m2814getOnBackground0d7_KjU() : j24;
        long jM2842getSurface0d7_KjU = (i10 & 32768) != 0 ? ColorDarkTokens.INSTANCE.m2842getSurface0d7_KjU() : j25;
        long jM2825getOnSurface0d7_KjU = (i10 & 65536) != 0 ? ColorDarkTokens.INSTANCE.m2825getOnSurface0d7_KjU() : j26;
        long jM2851getSurfaceVariant0d7_KjU = (i10 & 131072) != 0 ? ColorDarkTokens.INSTANCE.m2851getSurfaceVariant0d7_KjU() : j27;
        long jM2826getOnSurfaceVariant0d7_KjU = (i10 & 262144) != 0 ? ColorDarkTokens.INSTANCE.m2826getOnSurfaceVariant0d7_KjU() : j28;
        long j40 = (i10 & 524288) != 0 ? j39 : j29;
        long jM2813getInverseSurface0d7_KjU = (i10 & 1048576) != 0 ? ColorDarkTokens.INSTANCE.m2813getInverseSurface0d7_KjU() : j30;
        long jM2811getInverseOnSurface0d7_KjU = (i10 & 2097152) != 0 ? ColorDarkTokens.INSTANCE.m2811getInverseOnSurface0d7_KjU() : j31;
        long jM2809getError0d7_KjU = (i10 & 4194304) != 0 ? ColorDarkTokens.INSTANCE.m2809getError0d7_KjU() : j32;
        long jM2815getOnError0d7_KjU = (i10 & 8388608) != 0 ? ColorDarkTokens.INSTANCE.m2815getOnError0d7_KjU() : j33;
        long jM2810getErrorContainer0d7_KjU = (i10 & 16777216) != 0 ? ColorDarkTokens.INSTANCE.m2810getErrorContainer0d7_KjU() : j34;
        long jM2816getOnErrorContainer0d7_KjU = (i10 & 33554432) != 0 ? ColorDarkTokens.INSTANCE.m2816getOnErrorContainer0d7_KjU() : j35;
        long jM2831getOutline0d7_KjU = (i10 & 67108864) != 0 ? ColorDarkTokens.INSTANCE.m2831getOutline0d7_KjU() : j36;
        long jM2832getOutlineVariant0d7_KjU = (i10 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? ColorDarkTokens.INSTANCE.m2832getOutlineVariant0d7_KjU() : j37;
        if ((i10 & 268435456) != 0) {
            j38 = ColorDarkTokens.INSTANCE.m2837getScrim0d7_KjU();
        }
        return m1671darkColorSchemeG1PFcw(j39, jM2817getOnPrimary0d7_KjU, jM2834getPrimaryContainer0d7_KjU, jM2818getOnPrimaryContainer0d7_KjU, jM2812getInversePrimary0d7_KjU, jM2838getSecondary0d7_KjU, jM2821getOnSecondary0d7_KjU, jM2839getSecondaryContainer0d7_KjU, jM2822getOnSecondaryContainer0d7_KjU, jM2852getTertiary0d7_KjU, jM2827getOnTertiary0d7_KjU, jM2853getTertiaryContainer0d7_KjU, jM2828getOnTertiaryContainer0d7_KjU, jM2808getBackground0d7_KjU, jM2814getOnBackground0d7_KjU, jM2842getSurface0d7_KjU, jM2825getOnSurface0d7_KjU, jM2851getSurfaceVariant0d7_KjU, jM2826getOnSurfaceVariant0d7_KjU, j40, jM2813getInverseSurface0d7_KjU, jM2811getInverseOnSurface0d7_KjU, jM2809getError0d7_KjU, jM2815getOnError0d7_KjU, jM2810getErrorContainer0d7_KjU, jM2816getOnErrorContainer0d7_KjU, jM2831getOutline0d7_KjU, jM2832getOutlineVariant0d7_KjU, j38);
    }

    public static final ColorScheme expressiveLightColorScheme() {
        PaletteTokens paletteTokens = PaletteTokens.INSTANCE;
        return m1674lightColorSchemeCXl9yA$default(0L, 0L, 0L, paletteTokens.m3192getPrimary300d7_KjU(), 0L, 0L, 0L, 0L, paletteTokens.m3205getSecondary300d7_KjU(), 0L, 0L, 0L, paletteTokens.m3205getSecondary300d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -4361, 15, null);
    }

    @Stable
    public static final long fromToken(ColorScheme colorScheme, ColorSchemeKeyTokens colorSchemeKeyTokens) {
        switch (WhenMappings.$EnumSwitchMapping$0[colorSchemeKeyTokens.ordinal()]) {
            case 1:
                return colorScheme.m1630getBackground0d7_KjU();
            case 2:
                return colorScheme.m1631getError0d7_KjU();
            case 3:
                return colorScheme.m1632getErrorContainer0d7_KjU();
            case 4:
                return colorScheme.m1633getInverseOnSurface0d7_KjU();
            case 5:
                return colorScheme.m1634getInversePrimary0d7_KjU();
            case 6:
                return colorScheme.m1635getInverseSurface0d7_KjU();
            case 7:
                return colorScheme.m1636getOnBackground0d7_KjU();
            case 8:
                return colorScheme.m1637getOnError0d7_KjU();
            case 9:
                return colorScheme.m1638getOnErrorContainer0d7_KjU();
            case 10:
                return colorScheme.m1639getOnPrimary0d7_KjU();
            case 11:
                return colorScheme.m1640getOnPrimaryContainer0d7_KjU();
            case 12:
                return colorScheme.m1641getOnSecondary0d7_KjU();
            case 13:
                return colorScheme.m1642getOnSecondaryContainer0d7_KjU();
            case 14:
                return colorScheme.m1643getOnSurface0d7_KjU();
            case 15:
                return colorScheme.m1644getOnSurfaceVariant0d7_KjU();
            case 16:
                return colorScheme.m1662getSurfaceTint0d7_KjU();
            case 17:
                return colorScheme.m1645getOnTertiary0d7_KjU();
            case 18:
                return colorScheme.m1646getOnTertiaryContainer0d7_KjU();
            case 19:
                return colorScheme.m1647getOutline0d7_KjU();
            case 20:
                return colorScheme.m1648getOutlineVariant0d7_KjU();
            case 21:
                return colorScheme.m1649getPrimary0d7_KjU();
            case 22:
                return colorScheme.m1650getPrimaryContainer0d7_KjU();
            case 23:
                return colorScheme.m1651getScrim0d7_KjU();
            case 24:
                return colorScheme.m1652getSecondary0d7_KjU();
            case 25:
                return colorScheme.m1653getSecondaryContainer0d7_KjU();
            case 26:
                return colorScheme.m1654getSurface0d7_KjU();
            case 27:
                return colorScheme.m1663getSurfaceVariant0d7_KjU();
            case 28:
                return colorScheme.m1655getSurfaceBright0d7_KjU();
            case 29:
                return colorScheme.m1656getSurfaceContainer0d7_KjU();
            case 30:
                return colorScheme.m1657getSurfaceContainerHigh0d7_KjU();
            case 31:
                return colorScheme.m1658getSurfaceContainerHighest0d7_KjU();
            case 32:
                return colorScheme.m1659getSurfaceContainerLow0d7_KjU();
            case 33:
                return colorScheme.m1660getSurfaceContainerLowest0d7_KjU();
            case 34:
                return colorScheme.m1661getSurfaceDim0d7_KjU();
            case 35:
                return colorScheme.m1664getTertiary0d7_KjU();
            case 36:
                return colorScheme.m1665getTertiaryContainer0d7_KjU();
            default:
                return Color.Companion.m4168getUnspecified0d7_KjU();
        }
    }

    public static final ProvidableCompositionLocal<ColorScheme> getLocalColorScheme() {
        return LocalColorScheme;
    }

    public static final ProvidableCompositionLocal<Boolean> getLocalTonalElevationEnabled() {
        return LocalTonalElevationEnabled;
    }

    @Composable
    @ReadOnlyComposable
    public static final long getValue(ColorSchemeKeyTokens colorSchemeKeyTokens, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-810780884, i10, -1, "androidx.compose.material3.<get-value> (ColorScheme.kt:1009)");
        }
        long jFromToken = fromToken(MaterialTheme.INSTANCE.getColorScheme(composer, 6), colorSchemeKeyTokens);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jFromToken;
    }

    /* JADX INFO: renamed from: lightColorScheme-C-Xl9yA, reason: not valid java name */
    public static final ColorScheme m1673lightColorSchemeCXl9yA(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45) {
        return new ColorScheme(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j45, j40, j41, j42, j43, j44, null);
    }

    /* JADX INFO: renamed from: lightColorScheme-C-Xl9yA$default, reason: not valid java name */
    public static /* synthetic */ ColorScheme m1674lightColorSchemeCXl9yA$default(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, int i10, int i11, Object obj) {
        long jM2881getPrimary0d7_KjU = (i10 & 1) != 0 ? ColorLightTokens.INSTANCE.m2881getPrimary0d7_KjU() : j10;
        long jM2865getOnPrimary0d7_KjU = (i10 & 2) != 0 ? ColorLightTokens.INSTANCE.m2865getOnPrimary0d7_KjU() : j11;
        long jM2882getPrimaryContainer0d7_KjU = (i10 & 4) != 0 ? ColorLightTokens.INSTANCE.m2882getPrimaryContainer0d7_KjU() : j12;
        long jM2866getOnPrimaryContainer0d7_KjU = (i10 & 8) != 0 ? ColorLightTokens.INSTANCE.m2866getOnPrimaryContainer0d7_KjU() : j13;
        long jM2860getInversePrimary0d7_KjU = (i10 & 16) != 0 ? ColorLightTokens.INSTANCE.m2860getInversePrimary0d7_KjU() : j14;
        long jM2886getSecondary0d7_KjU = (i10 & 32) != 0 ? ColorLightTokens.INSTANCE.m2886getSecondary0d7_KjU() : j15;
        long jM2869getOnSecondary0d7_KjU = (i10 & 64) != 0 ? ColorLightTokens.INSTANCE.m2869getOnSecondary0d7_KjU() : j16;
        long jM2887getSecondaryContainer0d7_KjU = (i10 & 128) != 0 ? ColorLightTokens.INSTANCE.m2887getSecondaryContainer0d7_KjU() : j17;
        long j46 = jM2881getPrimary0d7_KjU;
        long jM2870getOnSecondaryContainer0d7_KjU = (i10 & 256) != 0 ? ColorLightTokens.INSTANCE.m2870getOnSecondaryContainer0d7_KjU() : j18;
        long jM2900getTertiary0d7_KjU = (i10 & 512) != 0 ? ColorLightTokens.INSTANCE.m2900getTertiary0d7_KjU() : j19;
        long jM2875getOnTertiary0d7_KjU = (i10 & 1024) != 0 ? ColorLightTokens.INSTANCE.m2875getOnTertiary0d7_KjU() : j20;
        long jM2901getTertiaryContainer0d7_KjU = (i10 & 2048) != 0 ? ColorLightTokens.INSTANCE.m2901getTertiaryContainer0d7_KjU() : j21;
        long jM2876getOnTertiaryContainer0d7_KjU = (i10 & 4096) != 0 ? ColorLightTokens.INSTANCE.m2876getOnTertiaryContainer0d7_KjU() : j22;
        long jM2856getBackground0d7_KjU = (i10 & 8192) != 0 ? ColorLightTokens.INSTANCE.m2856getBackground0d7_KjU() : j23;
        long jM2862getOnBackground0d7_KjU = (i10 & 16384) != 0 ? ColorLightTokens.INSTANCE.m2862getOnBackground0d7_KjU() : j24;
        long jM2890getSurface0d7_KjU = (i10 & 32768) != 0 ? ColorLightTokens.INSTANCE.m2890getSurface0d7_KjU() : j25;
        long jM2873getOnSurface0d7_KjU = (i10 & 65536) != 0 ? ColorLightTokens.INSTANCE.m2873getOnSurface0d7_KjU() : j26;
        long jM2899getSurfaceVariant0d7_KjU = (i10 & 131072) != 0 ? ColorLightTokens.INSTANCE.m2899getSurfaceVariant0d7_KjU() : j27;
        long jM2874getOnSurfaceVariant0d7_KjU = (i10 & 262144) != 0 ? ColorLightTokens.INSTANCE.m2874getOnSurfaceVariant0d7_KjU() : j28;
        long j47 = (i10 & 524288) != 0 ? j46 : j29;
        long jM2861getInverseSurface0d7_KjU = (i10 & 1048576) != 0 ? ColorLightTokens.INSTANCE.m2861getInverseSurface0d7_KjU() : j30;
        long jM2859getInverseOnSurface0d7_KjU = (i10 & 2097152) != 0 ? ColorLightTokens.INSTANCE.m2859getInverseOnSurface0d7_KjU() : j31;
        long jM2857getError0d7_KjU = (i10 & 4194304) != 0 ? ColorLightTokens.INSTANCE.m2857getError0d7_KjU() : j32;
        long jM2863getOnError0d7_KjU = (i10 & 8388608) != 0 ? ColorLightTokens.INSTANCE.m2863getOnError0d7_KjU() : j33;
        long jM2858getErrorContainer0d7_KjU = (i10 & 16777216) != 0 ? ColorLightTokens.INSTANCE.m2858getErrorContainer0d7_KjU() : j34;
        long jM2864getOnErrorContainer0d7_KjU = (i10 & 33554432) != 0 ? ColorLightTokens.INSTANCE.m2864getOnErrorContainer0d7_KjU() : j35;
        long jM2879getOutline0d7_KjU = (i10 & 67108864) != 0 ? ColorLightTokens.INSTANCE.m2879getOutline0d7_KjU() : j36;
        long jM2880getOutlineVariant0d7_KjU = (i10 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? ColorLightTokens.INSTANCE.m2880getOutlineVariant0d7_KjU() : j37;
        long jM2885getScrim0d7_KjU = (i10 & 268435456) != 0 ? ColorLightTokens.INSTANCE.m2885getScrim0d7_KjU() : j38;
        long jM2891getSurfaceBright0d7_KjU = (i10 & C.BUFFER_FLAG_LAST_SAMPLE) != 0 ? ColorLightTokens.INSTANCE.m2891getSurfaceBright0d7_KjU() : j39;
        long jM2892getSurfaceContainer0d7_KjU = (i10 & 1073741824) != 0 ? ColorLightTokens.INSTANCE.m2892getSurfaceContainer0d7_KjU() : j40;
        long jM2893getSurfaceContainerHigh0d7_KjU = (i10 & Integer.MIN_VALUE) != 0 ? ColorLightTokens.INSTANCE.m2893getSurfaceContainerHigh0d7_KjU() : j41;
        long jM2894getSurfaceContainerHighest0d7_KjU = (i11 & 1) != 0 ? ColorLightTokens.INSTANCE.m2894getSurfaceContainerHighest0d7_KjU() : j42;
        long jM2895getSurfaceContainerLow0d7_KjU = (i11 & 2) != 0 ? ColorLightTokens.INSTANCE.m2895getSurfaceContainerLow0d7_KjU() : j43;
        long jM2896getSurfaceContainerLowest0d7_KjU = (i11 & 4) != 0 ? ColorLightTokens.INSTANCE.m2896getSurfaceContainerLowest0d7_KjU() : j44;
        if ((i11 & 8) != 0) {
            j45 = ColorLightTokens.INSTANCE.m2897getSurfaceDim0d7_KjU();
        }
        return m1673lightColorSchemeCXl9yA(j46, jM2865getOnPrimary0d7_KjU, jM2882getPrimaryContainer0d7_KjU, jM2866getOnPrimaryContainer0d7_KjU, jM2860getInversePrimary0d7_KjU, jM2886getSecondary0d7_KjU, jM2869getOnSecondary0d7_KjU, jM2887getSecondaryContainer0d7_KjU, jM2870getOnSecondaryContainer0d7_KjU, jM2900getTertiary0d7_KjU, jM2875getOnTertiary0d7_KjU, jM2901getTertiaryContainer0d7_KjU, jM2876getOnTertiaryContainer0d7_KjU, jM2856getBackground0d7_KjU, jM2862getOnBackground0d7_KjU, jM2890getSurface0d7_KjU, jM2873getOnSurface0d7_KjU, jM2899getSurfaceVariant0d7_KjU, jM2874getOnSurfaceVariant0d7_KjU, j47, jM2861getInverseSurface0d7_KjU, jM2859getInverseOnSurface0d7_KjU, jM2857getError0d7_KjU, jM2863getOnError0d7_KjU, jM2858getErrorContainer0d7_KjU, jM2864getOnErrorContainer0d7_KjU, jM2879getOutline0d7_KjU, jM2880getOutlineVariant0d7_KjU, jM2885getScrim0d7_KjU, jM2891getSurfaceBright0d7_KjU, jM2892getSurfaceContainer0d7_KjU, jM2893getSurfaceContainerHigh0d7_KjU, jM2894getSurfaceContainerHighest0d7_KjU, jM2895getSurfaceContainerLow0d7_KjU, jM2896getSurfaceContainerLowest0d7_KjU, j45);
    }

    @e
    /* JADX INFO: renamed from: lightColorScheme-G1PFc-w, reason: not valid java name */
    public static final /* synthetic */ ColorScheme m1675lightColorSchemeG1PFcw(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38) {
        return m1674lightColorSchemeCXl9yA$default(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -536870912, 15, null);
    }

    /* JADX INFO: renamed from: lightColorScheme-G1PFc-w$default, reason: not valid java name */
    public static /* synthetic */ ColorScheme m1676lightColorSchemeG1PFcw$default(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, int i10, Object obj) {
        long jM2881getPrimary0d7_KjU = (i10 & 1) != 0 ? ColorLightTokens.INSTANCE.m2881getPrimary0d7_KjU() : j10;
        long jM2865getOnPrimary0d7_KjU = (i10 & 2) != 0 ? ColorLightTokens.INSTANCE.m2865getOnPrimary0d7_KjU() : j11;
        long jM2882getPrimaryContainer0d7_KjU = (i10 & 4) != 0 ? ColorLightTokens.INSTANCE.m2882getPrimaryContainer0d7_KjU() : j12;
        long jM2866getOnPrimaryContainer0d7_KjU = (i10 & 8) != 0 ? ColorLightTokens.INSTANCE.m2866getOnPrimaryContainer0d7_KjU() : j13;
        long jM2860getInversePrimary0d7_KjU = (i10 & 16) != 0 ? ColorLightTokens.INSTANCE.m2860getInversePrimary0d7_KjU() : j14;
        long jM2886getSecondary0d7_KjU = (i10 & 32) != 0 ? ColorLightTokens.INSTANCE.m2886getSecondary0d7_KjU() : j15;
        long jM2869getOnSecondary0d7_KjU = (i10 & 64) != 0 ? ColorLightTokens.INSTANCE.m2869getOnSecondary0d7_KjU() : j16;
        long jM2887getSecondaryContainer0d7_KjU = (i10 & 128) != 0 ? ColorLightTokens.INSTANCE.m2887getSecondaryContainer0d7_KjU() : j17;
        long j39 = jM2881getPrimary0d7_KjU;
        long jM2870getOnSecondaryContainer0d7_KjU = (i10 & 256) != 0 ? ColorLightTokens.INSTANCE.m2870getOnSecondaryContainer0d7_KjU() : j18;
        long jM2900getTertiary0d7_KjU = (i10 & 512) != 0 ? ColorLightTokens.INSTANCE.m2900getTertiary0d7_KjU() : j19;
        long jM2875getOnTertiary0d7_KjU = (i10 & 1024) != 0 ? ColorLightTokens.INSTANCE.m2875getOnTertiary0d7_KjU() : j20;
        long jM2901getTertiaryContainer0d7_KjU = (i10 & 2048) != 0 ? ColorLightTokens.INSTANCE.m2901getTertiaryContainer0d7_KjU() : j21;
        long jM2876getOnTertiaryContainer0d7_KjU = (i10 & 4096) != 0 ? ColorLightTokens.INSTANCE.m2876getOnTertiaryContainer0d7_KjU() : j22;
        long jM2856getBackground0d7_KjU = (i10 & 8192) != 0 ? ColorLightTokens.INSTANCE.m2856getBackground0d7_KjU() : j23;
        long jM2862getOnBackground0d7_KjU = (i10 & 16384) != 0 ? ColorLightTokens.INSTANCE.m2862getOnBackground0d7_KjU() : j24;
        long jM2890getSurface0d7_KjU = (i10 & 32768) != 0 ? ColorLightTokens.INSTANCE.m2890getSurface0d7_KjU() : j25;
        long jM2873getOnSurface0d7_KjU = (i10 & 65536) != 0 ? ColorLightTokens.INSTANCE.m2873getOnSurface0d7_KjU() : j26;
        long jM2899getSurfaceVariant0d7_KjU = (i10 & 131072) != 0 ? ColorLightTokens.INSTANCE.m2899getSurfaceVariant0d7_KjU() : j27;
        long jM2874getOnSurfaceVariant0d7_KjU = (i10 & 262144) != 0 ? ColorLightTokens.INSTANCE.m2874getOnSurfaceVariant0d7_KjU() : j28;
        long j40 = (i10 & 524288) != 0 ? j39 : j29;
        long jM2861getInverseSurface0d7_KjU = (i10 & 1048576) != 0 ? ColorLightTokens.INSTANCE.m2861getInverseSurface0d7_KjU() : j30;
        long jM2859getInverseOnSurface0d7_KjU = (i10 & 2097152) != 0 ? ColorLightTokens.INSTANCE.m2859getInverseOnSurface0d7_KjU() : j31;
        long jM2857getError0d7_KjU = (i10 & 4194304) != 0 ? ColorLightTokens.INSTANCE.m2857getError0d7_KjU() : j32;
        long jM2863getOnError0d7_KjU = (i10 & 8388608) != 0 ? ColorLightTokens.INSTANCE.m2863getOnError0d7_KjU() : j33;
        long jM2858getErrorContainer0d7_KjU = (i10 & 16777216) != 0 ? ColorLightTokens.INSTANCE.m2858getErrorContainer0d7_KjU() : j34;
        long jM2864getOnErrorContainer0d7_KjU = (i10 & 33554432) != 0 ? ColorLightTokens.INSTANCE.m2864getOnErrorContainer0d7_KjU() : j35;
        long jM2879getOutline0d7_KjU = (i10 & 67108864) != 0 ? ColorLightTokens.INSTANCE.m2879getOutline0d7_KjU() : j36;
        long jM2880getOutlineVariant0d7_KjU = (i10 & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? ColorLightTokens.INSTANCE.m2880getOutlineVariant0d7_KjU() : j37;
        if ((i10 & 268435456) != 0) {
            j38 = ColorLightTokens.INSTANCE.m2885getScrim0d7_KjU();
        }
        return m1675lightColorSchemeG1PFcw(j39, jM2865getOnPrimary0d7_KjU, jM2882getPrimaryContainer0d7_KjU, jM2866getOnPrimaryContainer0d7_KjU, jM2860getInversePrimary0d7_KjU, jM2886getSecondary0d7_KjU, jM2869getOnSecondary0d7_KjU, jM2887getSecondaryContainer0d7_KjU, jM2870getOnSecondaryContainer0d7_KjU, jM2900getTertiary0d7_KjU, jM2875getOnTertiary0d7_KjU, jM2901getTertiaryContainer0d7_KjU, jM2876getOnTertiaryContainer0d7_KjU, jM2856getBackground0d7_KjU, jM2862getOnBackground0d7_KjU, jM2890getSurface0d7_KjU, jM2873getOnSurface0d7_KjU, jM2899getSurfaceVariant0d7_KjU, jM2874getOnSurfaceVariant0d7_KjU, j40, jM2861getInverseSurface0d7_KjU, jM2859getInverseOnSurface0d7_KjU, jM2857getError0d7_KjU, jM2863getOnError0d7_KjU, jM2858getErrorContainer0d7_KjU, jM2864getOnErrorContainer0d7_KjU, jM2879getOutline0d7_KjU, jM2880getOutlineVariant0d7_KjU, j38);
    }

    @Stable
    /* JADX INFO: renamed from: surfaceColorAtElevation-3ABfNKs, reason: not valid java name */
    public static final long m1677surfaceColorAtElevation3ABfNKs(ColorScheme colorScheme, float f) {
        if (Dp.m6844equalsimpl0(f, Dp.m6839constructorimpl(0))) {
            return colorScheme.m1654getSurface0d7_KjU();
        }
        return ColorKt.m4177compositeOverOWjLjI(Color.m4131copywmQWz5c$default(colorScheme.m1662getSurfaceTint0d7_KjU(), ((((float) Math.log(f + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), colorScheme.m1654getSurface0d7_KjU());
    }
}
