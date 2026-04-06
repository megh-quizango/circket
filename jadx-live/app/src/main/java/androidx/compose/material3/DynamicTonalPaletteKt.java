package androidx.compose.material3;

import android.content.Context;
import android.os.Build;
import androidx.annotation.FloatRange;
import androidx.annotation.RequiresApi;
import androidx.compose.material3.tokens.MotionTokens;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.core.math.MathUtils;
import androidx.media3.extractor.metadata.dvbsi.AppInfoTableDecoder;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DynamicTonalPaletteKt {
    private static final int delinearized(float f) {
        double d = f / 100;
        return MathUtils.clamp(u9.c.a((d <= 0.0031308d ? d * 12.92d : (Math.pow(d, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d), 0, 255);
    }

    @RequiresApi(31)
    public static final ColorScheme dynamicDarkColorScheme(Context context) {
        return Build.VERSION.SDK_INT >= 34 ? dynamicDarkColorScheme34(context) : dynamicDarkColorScheme31(dynamicTonalPalette(context));
    }

    @RequiresApi(31)
    public static final ColorScheme dynamicDarkColorScheme31(TonalPalette tonalPalette) {
        long jM2577getPrimary800d7_KjU = tonalPalette.m2577getPrimary800d7_KjU();
        long jM2571getPrimary200d7_KjU = tonalPalette.m2571getPrimary200d7_KjU();
        long jM2572getPrimary300d7_KjU = tonalPalette.m2572getPrimary300d7_KjU();
        long jM2578getPrimary900d7_KjU = tonalPalette.m2578getPrimary900d7_KjU();
        long jM2573getPrimary400d7_KjU = tonalPalette.m2573getPrimary400d7_KjU();
        long jM2590getSecondary800d7_KjU = tonalPalette.m2590getSecondary800d7_KjU();
        long jM2584getSecondary200d7_KjU = tonalPalette.m2584getSecondary200d7_KjU();
        long jM2585getSecondary300d7_KjU = tonalPalette.m2585getSecondary300d7_KjU();
        long jM2591getSecondary900d7_KjU = tonalPalette.m2591getSecondary900d7_KjU();
        long jM2603getTertiary800d7_KjU = tonalPalette.m2603getTertiary800d7_KjU();
        long jM2597getTertiary200d7_KjU = tonalPalette.m2597getTertiary200d7_KjU();
        long jM2598getTertiary300d7_KjU = tonalPalette.m2598getTertiary300d7_KjU();
        long jM2604getTertiary900d7_KjU = tonalPalette.m2604getTertiary900d7_KjU();
        long jM2556getNeutralVariant60d7_KjU = tonalPalette.m2556getNeutralVariant60d7_KjU();
        long jM2561getNeutralVariant900d7_KjU = tonalPalette.m2561getNeutralVariant900d7_KjU();
        long jM2556getNeutralVariant60d7_KjU2 = tonalPalette.m2556getNeutralVariant60d7_KjU();
        long jM2561getNeutralVariant900d7_KjU2 = tonalPalette.m2561getNeutralVariant900d7_KjU();
        long jM2552getNeutralVariant300d7_KjU = tonalPalette.m2552getNeutralVariant300d7_KjU();
        long jM2559getNeutralVariant800d7_KjU = tonalPalette.m2559getNeutralVariant800d7_KjU();
        long jM2561getNeutralVariant900d7_KjU3 = tonalPalette.m2561getNeutralVariant900d7_KjU();
        long jM2549getNeutralVariant200d7_KjU = tonalPalette.m2549getNeutralVariant200d7_KjU();
        long jM2557getNeutralVariant600d7_KjU = tonalPalette.m2557getNeutralVariant600d7_KjU();
        long jM2552getNeutralVariant300d7_KjU2 = tonalPalette.m2552getNeutralVariant300d7_KjU();
        long jM2544getNeutralVariant00d7_KjU = tonalPalette.m2544getNeutralVariant00d7_KjU();
        long jM2551getNeutralVariant240d7_KjU = tonalPalette.m2551getNeutralVariant240d7_KjU();
        long jM2556getNeutralVariant60d7_KjU3 = tonalPalette.m2556getNeutralVariant60d7_KjU();
        return ColorSchemeKt.m1670darkColorSchemeCXl9yA$default(jM2577getPrimary800d7_KjU, jM2571getPrimary200d7_KjU, jM2572getPrimary300d7_KjU, jM2578getPrimary900d7_KjU, jM2573getPrimary400d7_KjU, jM2590getSecondary800d7_KjU, jM2584getSecondary200d7_KjU, jM2585getSecondary300d7_KjU, jM2591getSecondary900d7_KjU, jM2603getTertiary800d7_KjU, jM2597getTertiary200d7_KjU, jM2598getTertiary300d7_KjU, jM2604getTertiary900d7_KjU, jM2556getNeutralVariant60d7_KjU, jM2561getNeutralVariant900d7_KjU, jM2556getNeutralVariant60d7_KjU2, jM2561getNeutralVariant900d7_KjU2, jM2552getNeutralVariant300d7_KjU, jM2559getNeutralVariant800d7_KjU, tonalPalette.m2577getPrimary800d7_KjU(), jM2561getNeutralVariant900d7_KjU3, jM2549getNeutralVariant200d7_KjU, 0L, 0L, 0L, 0L, jM2557getNeutralVariant600d7_KjU, jM2552getNeutralVariant300d7_KjU2, jM2544getNeutralVariant00d7_KjU, jM2551getNeutralVariant240d7_KjU, tonalPalette.m2547getNeutralVariant120d7_KjU(), tonalPalette.m2548getNeutralVariant170d7_KjU(), tonalPalette.m2550getNeutralVariant220d7_KjU(), tonalPalette.m2545getNeutralVariant100d7_KjU(), tonalPalette.m2553getNeutralVariant40d7_KjU(), jM2556getNeutralVariant60d7_KjU3, 62914560, 0, null);
    }

    @RequiresApi(34)
    public static final ColorScheme dynamicDarkColorScheme34(Context context) {
        ColorResourceHelper colorResourceHelper = ColorResourceHelper.INSTANCE;
        long jM1625getColorWaAFU9c = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_primary_dark);
        long jM1625getColorWaAFU9c2 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_primary_dark);
        long jM1625getColorWaAFU9c3 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_primary_container_dark);
        long jM1625getColorWaAFU9c4 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_primary_container_dark);
        long jM1625getColorWaAFU9c5 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_primary_light);
        long jM1625getColorWaAFU9c6 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_secondary_dark);
        long jM1625getColorWaAFU9c7 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_secondary_dark);
        long jM1625getColorWaAFU9c8 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_secondary_container_dark);
        long jM1625getColorWaAFU9c9 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_secondary_container_dark);
        long jM1625getColorWaAFU9c10 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_tertiary_dark);
        long jM1625getColorWaAFU9c11 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_tertiary_dark);
        long jM1625getColorWaAFU9c12 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_tertiary_container_dark);
        long jM1625getColorWaAFU9c13 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_tertiary_container_dark);
        long jM1625getColorWaAFU9c14 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_background_dark);
        long jM1625getColorWaAFU9c15 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_background_dark);
        long jM1625getColorWaAFU9c16 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_dark);
        long jM1625getColorWaAFU9c17 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_surface_dark);
        long jM1625getColorWaAFU9c18 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_variant_dark);
        long jM1625getColorWaAFU9c19 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_surface_variant_dark);
        long jM1625getColorWaAFU9c20 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_light);
        long jM1625getColorWaAFU9c21 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_surface_light);
        long jM1625getColorWaAFU9c22 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_outline_dark);
        long jM1625getColorWaAFU9c23 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_outline_variant_dark);
        long jM1625getColorWaAFU9c24 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_bright_dark);
        long jM1625getColorWaAFU9c25 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_dim_dark);
        return ColorSchemeKt.m1670darkColorSchemeCXl9yA$default(jM1625getColorWaAFU9c, jM1625getColorWaAFU9c2, jM1625getColorWaAFU9c3, jM1625getColorWaAFU9c4, jM1625getColorWaAFU9c5, jM1625getColorWaAFU9c6, jM1625getColorWaAFU9c7, jM1625getColorWaAFU9c8, jM1625getColorWaAFU9c9, jM1625getColorWaAFU9c10, jM1625getColorWaAFU9c11, jM1625getColorWaAFU9c12, jM1625getColorWaAFU9c13, jM1625getColorWaAFU9c14, jM1625getColorWaAFU9c15, jM1625getColorWaAFU9c16, jM1625getColorWaAFU9c17, jM1625getColorWaAFU9c18, jM1625getColorWaAFU9c19, colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_primary_dark), jM1625getColorWaAFU9c20, jM1625getColorWaAFU9c21, 0L, 0L, 0L, 0L, jM1625getColorWaAFU9c22, jM1625getColorWaAFU9c23, 0L, jM1625getColorWaAFU9c24, colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_container_dark), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_container_high_dark), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_container_highest_dark), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_container_low_dark), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_container_lowest_dark), jM1625getColorWaAFU9c25, 331350016, 0, null);
    }

    @RequiresApi(31)
    public static final ColorScheme dynamicLightColorScheme(Context context) {
        return Build.VERSION.SDK_INT >= 34 ? dynamicLightColorScheme34(context) : dynamicLightColorScheme31(dynamicTonalPalette(context));
    }

    @RequiresApi(31)
    public static final ColorScheme dynamicLightColorScheme31(TonalPalette tonalPalette) {
        long jM2573getPrimary400d7_KjU = tonalPalette.m2573getPrimary400d7_KjU();
        long jM2570getPrimary1000d7_KjU = tonalPalette.m2570getPrimary1000d7_KjU();
        long jM2578getPrimary900d7_KjU = tonalPalette.m2578getPrimary900d7_KjU();
        long jM2569getPrimary100d7_KjU = tonalPalette.m2569getPrimary100d7_KjU();
        long jM2577getPrimary800d7_KjU = tonalPalette.m2577getPrimary800d7_KjU();
        long jM2586getSecondary400d7_KjU = tonalPalette.m2586getSecondary400d7_KjU();
        long jM2583getSecondary1000d7_KjU = tonalPalette.m2583getSecondary1000d7_KjU();
        long jM2591getSecondary900d7_KjU = tonalPalette.m2591getSecondary900d7_KjU();
        long jM2582getSecondary100d7_KjU = tonalPalette.m2582getSecondary100d7_KjU();
        long jM2599getTertiary400d7_KjU = tonalPalette.m2599getTertiary400d7_KjU();
        long jM2596getTertiary1000d7_KjU = tonalPalette.m2596getTertiary1000d7_KjU();
        long jM2604getTertiary900d7_KjU = tonalPalette.m2604getTertiary900d7_KjU();
        long jM2595getTertiary100d7_KjU = tonalPalette.m2595getTertiary100d7_KjU();
        long jM2566getNeutralVariant980d7_KjU = tonalPalette.m2566getNeutralVariant980d7_KjU();
        long jM2545getNeutralVariant100d7_KjU = tonalPalette.m2545getNeutralVariant100d7_KjU();
        long jM2566getNeutralVariant980d7_KjU2 = tonalPalette.m2566getNeutralVariant980d7_KjU();
        long jM2545getNeutralVariant100d7_KjU2 = tonalPalette.m2545getNeutralVariant100d7_KjU();
        long jM2561getNeutralVariant900d7_KjU = tonalPalette.m2561getNeutralVariant900d7_KjU();
        long jM2552getNeutralVariant300d7_KjU = tonalPalette.m2552getNeutralVariant300d7_KjU();
        long jM2549getNeutralVariant200d7_KjU = tonalPalette.m2549getNeutralVariant200d7_KjU();
        long jM2564getNeutralVariant950d7_KjU = tonalPalette.m2564getNeutralVariant950d7_KjU();
        long jM2555getNeutralVariant500d7_KjU = tonalPalette.m2555getNeutralVariant500d7_KjU();
        long jM2559getNeutralVariant800d7_KjU = tonalPalette.m2559getNeutralVariant800d7_KjU();
        long jM2544getNeutralVariant00d7_KjU = tonalPalette.m2544getNeutralVariant00d7_KjU();
        long jM2566getNeutralVariant980d7_KjU3 = tonalPalette.m2566getNeutralVariant980d7_KjU();
        long jM2560getNeutralVariant870d7_KjU = tonalPalette.m2560getNeutralVariant870d7_KjU();
        return ColorSchemeKt.m1674lightColorSchemeCXl9yA$default(jM2573getPrimary400d7_KjU, jM2570getPrimary1000d7_KjU, jM2578getPrimary900d7_KjU, jM2569getPrimary100d7_KjU, jM2577getPrimary800d7_KjU, jM2586getSecondary400d7_KjU, jM2583getSecondary1000d7_KjU, jM2591getSecondary900d7_KjU, jM2582getSecondary100d7_KjU, jM2599getTertiary400d7_KjU, jM2596getTertiary1000d7_KjU, jM2604getTertiary900d7_KjU, jM2595getTertiary100d7_KjU, jM2566getNeutralVariant980d7_KjU, jM2545getNeutralVariant100d7_KjU, jM2566getNeutralVariant980d7_KjU2, jM2545getNeutralVariant100d7_KjU2, jM2561getNeutralVariant900d7_KjU, jM2552getNeutralVariant300d7_KjU, tonalPalette.m2573getPrimary400d7_KjU(), jM2549getNeutralVariant200d7_KjU, jM2564getNeutralVariant950d7_KjU, 0L, 0L, 0L, 0L, jM2555getNeutralVariant500d7_KjU, jM2559getNeutralVariant800d7_KjU, jM2544getNeutralVariant00d7_KjU, jM2566getNeutralVariant980d7_KjU3, tonalPalette.m2563getNeutralVariant940d7_KjU(), tonalPalette.m2562getNeutralVariant920d7_KjU(), tonalPalette.m2561getNeutralVariant900d7_KjU(), tonalPalette.m2565getNeutralVariant960d7_KjU(), tonalPalette.m2546getNeutralVariant1000d7_KjU(), jM2560getNeutralVariant870d7_KjU, 62914560, 0, null);
    }

    @RequiresApi(34)
    public static final ColorScheme dynamicLightColorScheme34(Context context) {
        ColorResourceHelper colorResourceHelper = ColorResourceHelper.INSTANCE;
        long jM1625getColorWaAFU9c = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_primary_light);
        long jM1625getColorWaAFU9c2 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_primary_light);
        long jM1625getColorWaAFU9c3 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_primary_container_light);
        long jM1625getColorWaAFU9c4 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_primary_container_light);
        long jM1625getColorWaAFU9c5 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_primary_dark);
        long jM1625getColorWaAFU9c6 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_secondary_light);
        long jM1625getColorWaAFU9c7 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_secondary_light);
        long jM1625getColorWaAFU9c8 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_secondary_container_light);
        long jM1625getColorWaAFU9c9 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_secondary_container_light);
        long jM1625getColorWaAFU9c10 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_tertiary_light);
        long jM1625getColorWaAFU9c11 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_tertiary_light);
        long jM1625getColorWaAFU9c12 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_tertiary_container_light);
        long jM1625getColorWaAFU9c13 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_tertiary_container_light);
        long jM1625getColorWaAFU9c14 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_background_light);
        long jM1625getColorWaAFU9c15 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_background_light);
        long jM1625getColorWaAFU9c16 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_light);
        long jM1625getColorWaAFU9c17 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_surface_light);
        long jM1625getColorWaAFU9c18 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_variant_light);
        long jM1625getColorWaAFU9c19 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_surface_variant_light);
        long jM1625getColorWaAFU9c20 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_dark);
        long jM1625getColorWaAFU9c21 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_on_surface_dark);
        long jM1625getColorWaAFU9c22 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_outline_light);
        long jM1625getColorWaAFU9c23 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_outline_variant_light);
        long jM1625getColorWaAFU9c24 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_bright_light);
        long jM1625getColorWaAFU9c25 = colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_dim_light);
        return ColorSchemeKt.m1674lightColorSchemeCXl9yA$default(jM1625getColorWaAFU9c, jM1625getColorWaAFU9c2, jM1625getColorWaAFU9c3, jM1625getColorWaAFU9c4, jM1625getColorWaAFU9c5, jM1625getColorWaAFU9c6, jM1625getColorWaAFU9c7, jM1625getColorWaAFU9c8, jM1625getColorWaAFU9c9, jM1625getColorWaAFU9c10, jM1625getColorWaAFU9c11, jM1625getColorWaAFU9c12, jM1625getColorWaAFU9c13, jM1625getColorWaAFU9c14, jM1625getColorWaAFU9c15, jM1625getColorWaAFU9c16, jM1625getColorWaAFU9c17, jM1625getColorWaAFU9c18, jM1625getColorWaAFU9c19, colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_primary_light), jM1625getColorWaAFU9c20, jM1625getColorWaAFU9c21, 0L, 0L, 0L, 0L, jM1625getColorWaAFU9c22, jM1625getColorWaAFU9c23, 0L, jM1625getColorWaAFU9c24, colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_container_light), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_container_high_light), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_container_highest_light), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_container_low_light), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_surface_container_lowest_light), jM1625getColorWaAFU9c25, 331350016, 0, null);
    }

    @RequiresApi(31)
    public static final TonalPalette dynamicTonalPalette(Context context) {
        ColorResourceHelper colorResourceHelper = ColorResourceHelper.INSTANCE;
        return new TonalPalette(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_0), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_10), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 98.0f), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 96.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_50), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 94.0f), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 92.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_100), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 87.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_200), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_300), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_400), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_500), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_700), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 24.0f), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 22.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_800), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 17.0f), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 12.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_900), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 6.0f), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_600), 4.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral1_1000), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_0), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_10), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 98.0f), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 96.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_50), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 94.0f), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 92.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_100), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 87.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_200), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_300), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_400), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_500), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_700), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 24.0f), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 22.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_800), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 17.0f), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 12.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_900), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 6.0f), m1825setLuminanceDxMtmZc(colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_600), 4.0f), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_neutral2_1000), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_0), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_10), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_50), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_100), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_200), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_300), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_400), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_500), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_600), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_700), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_800), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_900), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent1_1000), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_0), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_10), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_50), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_100), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_200), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_300), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_400), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_500), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_600), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_700), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_800), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_900), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent2_1000), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_0), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_10), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_50), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_100), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_200), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_300), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_400), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_500), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_600), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_700), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_800), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_900), colorResourceHelper.m1625getColorWaAFU9c(context, android.R.color.system_accent3_1000), null);
    }

    private static final float labInvf(float f) {
        float f8 = f * f * f;
        return f8 > 0.008856452f ? f8 : ((AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID * f) - 16) / 903.2963f;
    }

    /* JADX INFO: renamed from: setLuminance-DxMtmZc, reason: not valid java name */
    public static final long m1825setLuminanceDxMtmZc(long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = MotionTokens.DurationShort2) float f) {
        double d = f;
        if ((d < 1.0E-4d) || (d > 99.9999d)) {
            int iDelinearized = delinearized(100 * labInvf((f + 16) / AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID));
            return ColorKt.Color$default(iDelinearized, iDelinearized, iDelinearized, 0, 8, null);
        }
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        long jM4129convertvNxB06k = Color.m4129convertvNxB06k(j10, colorSpaces.getCieLab());
        return Color.m4129convertvNxB06k(ColorKt.Color$default(f, Color.m4137getGreenimpl(jM4129convertvNxB06k), Color.m4135getBlueimpl(jM4129convertvNxB06k), 0.0f, colorSpaces.getCieLab(), 8, null), colorSpaces.getSrgb());
    }
}
