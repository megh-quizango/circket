package p2;

import android.content.Context;
import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.R$attr;
import x2.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static final int f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2820a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public a(@NonNull Context context) {
        this(c.b(context, R$attr.elevationOverlayEnabled, false), m2.a.a(context, R$attr.elevationOverlayColor, 0), m2.a.a(context, R$attr.elevationOverlayAccentColor, 0), m2.a.a(context, R$attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    public final int a(float f8, int i10) {
        int i11;
        if (!this.f2820a || ColorUtils.setAlphaComponent(i10, 255) != this.d) {
            return i10;
        }
        float fMin = (this.e <= 0.0f || f8 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f8 / r1)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i10);
        int iD = m2.a.d(fMin, ColorUtils.setAlphaComponent(i10, 255), this.b);
        if (fMin > 0.0f && (i11 = this.c) != 0) {
            iD = ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i11, f), iD);
        }
        return ColorUtils.setAlphaComponent(iD, iAlpha);
    }

    public a(boolean z10, @ColorInt int i10, @ColorInt int i11, @ColorInt int i12, float f8) {
        this.f2820a = z10;
        this.b = i10;
        this.c = i11;
        this.d = i12;
        this.e = f8;
    }
}
