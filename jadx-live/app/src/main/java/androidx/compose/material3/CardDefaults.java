package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.tokens.ElevatedCardTokens;
import androidx.compose.material3.tokens.FilledCardTokens;
import androidx.compose.material3.tokens.OutlinedCardTokens;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class CardDefaults {
    public static final int $stable = 0;
    public static final CardDefaults INSTANCE = new CardDefaults();

    private CardDefaults() {
    }

    @Composable
    public final CardColors cardColors(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1876034303, i10, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:476)");
        }
        CardColors defaultCardColors$material3_release = getDefaultCardColors$material3_release(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultCardColors$material3_release;
    }

    @Composable
    /* JADX INFO: renamed from: cardColors-ro_MJ88, reason: not valid java name */
    public final CardColors m1565cardColorsro_MJ88(long j10, long j11, long j12, long j13, Composer composer, int i10, int i11) {
        long j14;
        long jM4131copywmQWz5c$default;
        long jM4168getUnspecified0d7_KjU = (i11 & 1) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j10;
        long jM1668contentColorForek8zF_U = (i11 & 2) != 0 ? ColorSchemeKt.m1668contentColorForek8zF_U(jM4168getUnspecified0d7_KjU, composer, i10 & 14) : j11;
        long jM4168getUnspecified0d7_KjU2 = (i11 & 4) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j12;
        if ((i11 & 8) != 0) {
            long j15 = jM1668contentColorForek8zF_U;
            jM4131copywmQWz5c$default = Color.m4131copywmQWz5c$default(j15, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            j14 = j15;
        } else {
            j14 = jM1668contentColorForek8zF_U;
            jM4131copywmQWz5c$default = j13;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1589582123, i10, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:494)");
        }
        CardColors cardColorsM1560copyjRlVdoo = getDefaultCardColors$material3_release(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1560copyjRlVdoo(jM4168getUnspecified0d7_KjU, j14, jM4168getUnspecified0d7_KjU2, jM4131copywmQWz5c$default);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardColorsM1560copyjRlVdoo;
    }

    @Composable
    /* JADX INFO: renamed from: cardElevation-aqJV_2Y, reason: not valid java name */
    public final CardElevation m1566cardElevationaqJV_2Y(float f, float f8, float f10, float f11, float f12, float f13, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f = FilledCardTokens.INSTANCE.m3017getContainerElevationD9Ej5fM();
        }
        if ((i11 & 2) != 0) {
            f8 = FilledCardTokens.INSTANCE.m3023getPressedContainerElevationD9Ej5fM();
        }
        if ((i11 & 4) != 0) {
            f10 = FilledCardTokens.INSTANCE.m3020getFocusContainerElevationD9Ej5fM();
        }
        if ((i11 & 8) != 0) {
            f11 = FilledCardTokens.INSTANCE.m3021getHoverContainerElevationD9Ej5fM();
        }
        if ((i11 & 16) != 0) {
            f12 = FilledCardTokens.INSTANCE.m3019getDraggedContainerElevationD9Ej5fM();
        }
        float f14 = f12;
        if ((i11 & 32) != 0) {
            f13 = FilledCardTokens.INSTANCE.m3018getDisabledContainerElevationD9Ej5fM();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-574898487, i10, -1, "androidx.compose.material3.CardDefaults.cardElevation (Card.kt:405)");
        }
        float f15 = f13;
        float f16 = f10;
        float f17 = f;
        CardElevation cardElevation = new CardElevation(f17, f8, f16, f11, f14, f15, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardElevation;
    }

    @Composable
    public final CardColors elevatedCardColors(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1610137975, i10, -1, "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:522)");
        }
        CardColors defaultElevatedCardColors$material3_release = getDefaultElevatedCardColors$material3_release(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultElevatedCardColors$material3_release;
    }

    @Composable
    /* JADX INFO: renamed from: elevatedCardColors-ro_MJ88, reason: not valid java name */
    public final CardColors m1567elevatedCardColorsro_MJ88(long j10, long j11, long j12, long j13, Composer composer, int i10, int i11) {
        long j14;
        long jM4131copywmQWz5c$default;
        long jM4168getUnspecified0d7_KjU = (i11 & 1) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j10;
        long jM1668contentColorForek8zF_U = (i11 & 2) != 0 ? ColorSchemeKt.m1668contentColorForek8zF_U(jM4168getUnspecified0d7_KjU, composer, i10 & 14) : j11;
        long jM4168getUnspecified0d7_KjU2 = (i11 & 4) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j12;
        if ((i11 & 8) != 0) {
            long j15 = jM1668contentColorForek8zF_U;
            jM4131copywmQWz5c$default = Color.m4131copywmQWz5c$default(j15, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            j14 = j15;
        } else {
            j14 = jM1668contentColorForek8zF_U;
            jM4131copywmQWz5c$default = j13;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(139558303, i10, -1, "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:540)");
        }
        CardColors cardColorsM1560copyjRlVdoo = getDefaultElevatedCardColors$material3_release(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1560copyjRlVdoo(jM4168getUnspecified0d7_KjU, j14, jM4168getUnspecified0d7_KjU2, jM4131copywmQWz5c$default);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardColorsM1560copyjRlVdoo;
    }

    @Composable
    /* JADX INFO: renamed from: elevatedCardElevation-aqJV_2Y, reason: not valid java name */
    public final CardElevation m1568elevatedCardElevationaqJV_2Y(float f, float f8, float f10, float f11, float f12, float f13, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f = ElevatedCardTokens.INSTANCE.m2936getContainerElevationD9Ej5fM();
        }
        if ((i11 & 2) != 0) {
            f8 = ElevatedCardTokens.INSTANCE.m2942getPressedContainerElevationD9Ej5fM();
        }
        if ((i11 & 4) != 0) {
            f10 = ElevatedCardTokens.INSTANCE.m2939getFocusContainerElevationD9Ej5fM();
        }
        if ((i11 & 8) != 0) {
            f11 = ElevatedCardTokens.INSTANCE.m2940getHoverContainerElevationD9Ej5fM();
        }
        if ((i11 & 16) != 0) {
            f12 = ElevatedCardTokens.INSTANCE.m2938getDraggedContainerElevationD9Ej5fM();
        }
        float f14 = f12;
        if ((i11 & 32) != 0) {
            f13 = ElevatedCardTokens.INSTANCE.m2937getDisabledContainerElevationD9Ej5fM();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1154241939, i10, -1, "androidx.compose.material3.CardDefaults.elevatedCardElevation (Card.kt:434)");
        }
        float f15 = f13;
        float f16 = f10;
        float f17 = f;
        CardElevation cardElevation = new CardElevation(f17, f8, f16, f11, f14, f15, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardElevation;
    }

    public final CardColors getDefaultCardColors$material3_release(ColorScheme colorScheme) {
        CardColors defaultCardColorsCached$material3_release = colorScheme.getDefaultCardColorsCached$material3_release();
        if (defaultCardColorsCached$material3_release != null) {
            return defaultCardColorsCached$material3_release;
        }
        FilledCardTokens filledCardTokens = FilledCardTokens.INSTANCE;
        CardColors cardColors = new CardColors(ColorSchemeKt.fromToken(colorScheme, filledCardTokens.getContainerColor()), ColorSchemeKt.m1667contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, filledCardTokens.getContainerColor())), ColorKt.m4177compositeOverOWjLjI(Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filledCardTokens.getDisabledContainerColor()), filledCardTokens.getDisabledContainerOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filledCardTokens.getContainerColor())), Color.m4131copywmQWz5c$default(ColorSchemeKt.m1667contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, filledCardTokens.getContainerColor())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.setDefaultCardColorsCached$material3_release(cardColors);
        return cardColors;
    }

    public final CardColors getDefaultElevatedCardColors$material3_release(ColorScheme colorScheme) {
        CardColors defaultElevatedCardColorsCached$material3_release = colorScheme.getDefaultElevatedCardColorsCached$material3_release();
        if (defaultElevatedCardColorsCached$material3_release != null) {
            return defaultElevatedCardColorsCached$material3_release;
        }
        ElevatedCardTokens elevatedCardTokens = ElevatedCardTokens.INSTANCE;
        CardColors cardColors = new CardColors(ColorSchemeKt.fromToken(colorScheme, elevatedCardTokens.getContainerColor()), ColorSchemeKt.m1667contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, elevatedCardTokens.getContainerColor())), ColorKt.m4177compositeOverOWjLjI(Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, elevatedCardTokens.getDisabledContainerColor()), elevatedCardTokens.getDisabledContainerOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, elevatedCardTokens.getDisabledContainerColor())), Color.m4131copywmQWz5c$default(ColorSchemeKt.m1667contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, elevatedCardTokens.getContainerColor())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.setDefaultElevatedCardColorsCached$material3_release(cardColors);
        return cardColors;
    }

    public final CardColors getDefaultOutlinedCardColors$material3_release(ColorScheme colorScheme) {
        CardColors defaultOutlinedCardColorsCached$material3_release = colorScheme.getDefaultOutlinedCardColorsCached$material3_release();
        if (defaultOutlinedCardColorsCached$material3_release != null) {
            return defaultOutlinedCardColorsCached$material3_release;
        }
        OutlinedCardTokens outlinedCardTokens = OutlinedCardTokens.INSTANCE;
        CardColors cardColors = new CardColors(ColorSchemeKt.fromToken(colorScheme, outlinedCardTokens.getContainerColor()), ColorSchemeKt.m1667contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, outlinedCardTokens.getContainerColor())), ColorSchemeKt.fromToken(colorScheme, outlinedCardTokens.getContainerColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.m1667contentColorFor4WTKRHQ(colorScheme, ColorSchemeKt.fromToken(colorScheme, outlinedCardTokens.getContainerColor())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.setDefaultOutlinedCardColorsCached$material3_release(cardColors);
        return cardColors;
    }

    @Composable
    public final Shape getElevatedShape(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-133496185, i10, -1, "androidx.compose.material3.CardDefaults.<get-elevatedShape> (Card.kt:380)");
        }
        Shape value = ShapesKt.getValue(ElevatedCardTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    @Composable
    public final Shape getOutlinedShape(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1095404023, i10, -1, "androidx.compose.material3.CardDefaults.<get-outlinedShape> (Card.kt:384)");
        }
        Shape value = ShapesKt.getValue(OutlinedCardTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    @Composable
    public final Shape getShape(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1266660211, i10, -1, "androidx.compose.material3.CardDefaults.<get-shape> (Card.kt:376)");
        }
        Shape value = ShapesKt.getValue(FilledCardTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    @Composable
    public final BorderStroke outlinedCardBorder(boolean z10, Composer composer, int i10, int i11) {
        long jM4177compositeOverOWjLjI;
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-392936593, i10, -1, "androidx.compose.material3.CardDefaults.outlinedCardBorder (Card.kt:617)");
        }
        if (z10) {
            composer.startReplaceGroup(-134409770);
            jM4177compositeOverOWjLjI = ColorSchemeKt.getValue(OutlinedCardTokens.INSTANCE.getOutlineColor(), composer, 6);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-134330379);
            jM4177compositeOverOWjLjI = ColorKt.m4177compositeOverOWjLjI(Color.m4131copywmQWz5c$default(ColorSchemeKt.getValue(OutlinedCardTokens.INSTANCE.getDisabledOutlineColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.getValue(ElevatedCardTokens.INSTANCE.getContainerColor(), composer, 6));
            composer.endReplaceGroup();
        }
        boolean zChanged = composer.changed(jM4177compositeOverOWjLjI);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = BorderStrokeKt.m261BorderStrokecXLIe8U(OutlinedCardTokens.INSTANCE.m3122getOutlineWidthD9Ej5fM(), jM4177compositeOverOWjLjI);
            composer.updateRememberedValue(objRememberedValue);
        }
        BorderStroke borderStroke = (BorderStroke) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return borderStroke;
    }

    @Composable
    public final CardColors outlinedCardColors(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1204388929, i10, -1, "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:571)");
        }
        CardColors defaultOutlinedCardColors$material3_release = getDefaultOutlinedCardColors$material3_release(MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultOutlinedCardColors$material3_release;
    }

    @Composable
    /* JADX INFO: renamed from: outlinedCardColors-ro_MJ88, reason: not valid java name */
    public final CardColors m1569outlinedCardColorsro_MJ88(long j10, long j11, long j12, long j13, Composer composer, int i10, int i11) {
        long jM4168getUnspecified0d7_KjU = (i11 & 1) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j10;
        long jM1668contentColorForek8zF_U = (i11 & 2) != 0 ? ColorSchemeKt.m1668contentColorForek8zF_U(jM4168getUnspecified0d7_KjU, composer, i10 & 14) : j11;
        long jM4168getUnspecified0d7_KjU2 = (i11 & 4) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j12;
        long jM4131copywmQWz5c$default = (i11 & 8) != 0 ? Color.m4131copywmQWz5c$default(ColorSchemeKt.m1668contentColorForek8zF_U(jM4168getUnspecified0d7_KjU, composer, i10 & 14), 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j13;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1112362409, i10, -1, "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:589)");
        }
        CardColors cardColorsM1560copyjRlVdoo = getDefaultOutlinedCardColors$material3_release(MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1560copyjRlVdoo(jM4168getUnspecified0d7_KjU, jM1668contentColorForek8zF_U, jM4168getUnspecified0d7_KjU2, jM4131copywmQWz5c$default);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardColorsM1560copyjRlVdoo;
    }

    @Composable
    /* JADX INFO: renamed from: outlinedCardElevation-aqJV_2Y, reason: not valid java name */
    public final CardElevation m1570outlinedCardElevationaqJV_2Y(float f, float f8, float f10, float f11, float f12, float f13, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f = OutlinedCardTokens.INSTANCE.m3116getContainerElevationD9Ej5fM();
        }
        if ((i11 & 2) != 0) {
            f8 = f;
        }
        if ((i11 & 4) != 0) {
            f10 = f;
        }
        if ((i11 & 8) != 0) {
            f11 = f;
        }
        if ((i11 & 16) != 0) {
            f12 = OutlinedCardTokens.INSTANCE.m3118getDraggedContainerElevationD9Ej5fM();
        }
        float f14 = f12;
        if ((i11 & 32) != 0) {
            f13 = OutlinedCardTokens.INSTANCE.m3117getDisabledContainerElevationD9Ej5fM();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-97678773, i10, -1, "androidx.compose.material3.CardDefaults.outlinedCardElevation (Card.kt:463)");
        }
        float f15 = f13;
        float f16 = f10;
        float f17 = f;
        CardElevation cardElevation = new CardElevation(f17, f8, f16, f11, f14, f15, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return cardElevation;
    }
}
