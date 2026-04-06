package androidx.compose.ui.text.platform.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.platform.style.CustomBulletSpan;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import kotlin.jvm.internal.s;
import s9.a;
import u9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class CustomBulletSpan implements LeadingMarginSpan {
    public static final int $stable = 8;
    private final float alpha;
    private final Brush brush;
    private final float bulletHeightPx;
    private final float bulletWidthPx;
    private final Density density;
    private final int diff;
    private final DrawStyle drawStyle;
    private final int minimumRequiredIndent;
    private final Shape shape;

    public CustomBulletSpan(Shape shape, float f, float f8, float f10, Brush brush, float f11, DrawStyle drawStyle, Density density, float f12) {
        this.shape = shape;
        this.bulletWidthPx = f;
        this.bulletHeightPx = f8;
        this.brush = brush;
        this.alpha = f11;
        this.drawStyle = drawStyle;
        this.density = density;
        int iB = c.b(f + f10);
        this.minimumRequiredIndent = iB;
        this.diff = c.b(f12) - iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 drawLeadingMargin$lambda$1$lambda$0(CustomBulletSpan customBulletSpan, long j10, int i10, Canvas canvas, Paint paint, int i11, float f) {
        BulletSpan_androidKt.draw(customBulletSpan.shape.mo282createOutlinePq9zytI(j10, i10 > 0 ? LayoutDirection.Ltr : LayoutDirection.Rtl, customBulletSpan.density), canvas, paint, i11, f, i10);
        return r0.f1833a;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(final Canvas canvas, final Paint paint, int i10, final int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        if (canvas == null) {
            return;
        }
        final float f = (i12 + i14) / 2.0f;
        int i17 = i10 - this.minimumRequiredIndent;
        if (i17 < 0) {
            i17 = 0;
        }
        final int i18 = i17;
        s.e(charSequence, "null cannot be cast to non-null type android.text.Spanned");
        if (((Spanned) charSequence).getSpanStart(this) != i15 || paint == null) {
            return;
        }
        Paint.Style style = paint.getStyle();
        BulletSpan_androidKt.setDrawStyle(paint, this.drawStyle);
        float f8 = this.bulletWidthPx;
        final long jM3948constructorimpl = Size.m3948constructorimpl((((long) Float.floatToRawIntBits(this.bulletHeightPx)) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32));
        BulletSpan_androidKt.m6590setBrushAndDrawyzxVdVo(paint, this.brush, this.alpha, jM3948constructorimpl, new a() { // from class: i.a
            @Override // s9.a
            public final Object invoke() {
                return CustomBulletSpan.drawLeadingMargin$lambda$1$lambda$0(this.f2301j, jM3948constructorimpl, i11, canvas, paint, i18, f);
            }
        });
        paint.setStyle(style);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z10) {
        int i10 = this.diff;
        if (i10 >= 0) {
            return 0;
        }
        return Math.abs(i10);
    }
}
