package androidx.compose.ui.text.font;

import aa.o;
import android.content.Context;
import android.graphics.fonts.FontVariationAxis;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.compose.ui.graphics.e;
import androidx.compose.ui.text.font.FontVariation;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.util.ListUtilsKt;
import java.util.List;
import kotlin.jvm.internal.s;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class PlatformFontVariationSettings_androidKt {
    private static final float coerceInWeight(float f) {
        return h.b(f, 1.0f, 1000.0f);
    }

    public static final int getFontWeightAdjustment(Context context) {
        if (context == null || Build.VERSION.SDK_INT < 31 || context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE) {
            return 0;
        }
        return context.getResources().getConfiguration().fontWeightAdjustment;
    }

    @RequiresApi(26)
    public static final FontVariationAxis[] toAndroidArray(FontVariation.Settings settings, Density density, int i10) {
        int size;
        FontVariationAxis fontVariationAxisN;
        int i11 = 0;
        if (i10 == 0) {
            int size2 = settings.getSettings().size();
            FontVariationAxis[] fontVariationAxisArr = new FontVariationAxis[size2];
            while (i11 < size2) {
                e.q();
                fontVariationAxisArr[i11] = e.n(settings.getSettings().get(i11).getAxisName(), settings.getSettings().get(i11).toVariationValue(density));
                i11++;
            }
            return fontVariationAxisArr;
        }
        int size3 = settings.getSettings().size();
        int i12 = 0;
        while (true) {
            if (i12 >= size3) {
                size = settings.getSettings().size() + 1;
                break;
            }
            if (s.b(settings.getSettings().get(i12).getAxisName(), "wght")) {
                size = settings.getSettings().size();
                break;
            }
            i12++;
        }
        FontVariationAxis[] fontVariationAxisArr2 = new FontVariationAxis[size];
        while (i11 < size) {
            if (i11 == settings.getSettings().size()) {
                e.q();
                fontVariationAxisN = e.m(coerceInWeight(i10 + 400.0f));
            } else if (s.b(settings.getSettings().get(i11).getAxisName(), "wght")) {
                e.q();
                fontVariationAxisN = e.m(coerceInWeight(settings.getSettings().get(i11).toVariationValue(density) + i10));
            } else {
                e.q();
                fontVariationAxisN = e.n(settings.getSettings().get(i11).getAxisName(), settings.getSettings().get(i11).toVariationValue(density));
            }
            fontVariationAxisArr2[i11] = fontVariationAxisN;
            i11++;
        }
        return fontVariationAxisArr2;
    }

    @VisibleForTesting
    public static final String toAndroidString(FontVariation.Settings settings, Density density, int i10) {
        boolean z10;
        float variationValue;
        if (i10 == 0) {
            return ListUtilsKt.fastJoinToString$default(settings.getSettings(), null, null, null, 0, null, new o(density, 3), 31, null);
        }
        List<FontVariation.Setting> settings2 = settings.getSettings();
        int size = settings2.size();
        int i11 = 0;
        String str = "";
        boolean z11 = false;
        while (i11 < size) {
            FontVariation.Setting setting = settings2.get(i11);
            if (s.b(setting.getAxisName(), "wght")) {
                variationValue = coerceInWeight(setting.toVariationValue(density) + i10);
                z10 = true;
            } else {
                z10 = z11;
                variationValue = setting.toVariationValue(density);
            }
            if (i11 != 0) {
                str = str + ',';
            }
            str = str + '\'' + setting.getAxisName() + "' " + variationValue;
            i11++;
            z11 = z10;
        }
        if (z11) {
            return str;
        }
        float fCoerceInWeight = coerceInWeight(i10 + 400.0f);
        if (!settings.getSettings().isEmpty()) {
            str = str + ',';
        }
        return str + "'wght' " + fCoerceInWeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toAndroidString$lambda$0(Density density, FontVariation.Setting setting) {
        return "'" + setting.getAxisName() + "' " + setting.toVariationValue(density);
    }

    public static final String toAndroidString(FontVariation.Settings settings, Context context) {
        return toAndroidString(settings, AndroidDensity_androidKt.Density(context), getFontWeightAdjustment(context));
    }
}
