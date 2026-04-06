package androidx.compose.ui.text;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class Bullet implements AnnotatedString.Annotation {
    private static final Bullet Default;
    private static final long DefaultPadding;
    private static final long DefaultSize;
    private final float alpha;
    private final Brush brush;
    private final DrawStyle drawStyle;
    private final long height;
    private final long padding;
    private final Shape shape;
    private final long width;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final long DefaultIndentation = TextUnitKt.getEm(1);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final Bullet getDefault() {
            return Bullet.Default;
        }

        /* JADX INFO: renamed from: getDefaultIndentation-XSAIIZE, reason: not valid java name */
        public final long m6150getDefaultIndentationXSAIIZE() {
            return Bullet.DefaultIndentation;
        }

        /* JADX INFO: renamed from: getDefaultPadding-XSAIIZE, reason: not valid java name */
        public final long m6151getDefaultPaddingXSAIIZE() {
            return Bullet.DefaultPadding;
        }

        /* JADX INFO: renamed from: getDefaultSize-XSAIIZE, reason: not valid java name */
        public final long m6152getDefaultSizeXSAIIZE() {
            return Bullet.DefaultSize;
        }

        private Companion() {
        }
    }

    static {
        long em = TextUnitKt.getEm(0.25d);
        DefaultSize = em;
        long em2 = TextUnitKt.getEm(0.25d);
        DefaultPadding = em2;
        Default = new Bullet(CircleShape.INSTANCE, em, em, em2, null, 0.0f, null, 112, null);
    }

    public /* synthetic */ Bullet(Shape shape, long j10, long j11, long j12, Brush brush, float f, DrawStyle drawStyle, k kVar) {
        this(shape, j10, j11, j12, brush, f, drawStyle);
    }

    /* JADX INFO: renamed from: copy-w_4Rhrw$default, reason: not valid java name */
    public static /* synthetic */ Bullet m6145copyw_4Rhrw$default(Bullet bullet, Shape shape, long j10, long j11, long j12, Brush brush, float f, DrawStyle drawStyle, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            shape = bullet.shape;
        }
        if ((i10 & 2) != 0) {
            j10 = bullet.width;
        }
        if ((i10 & 4) != 0) {
            j11 = bullet.height;
        }
        if ((i10 & 8) != 0) {
            j12 = bullet.padding;
        }
        if ((i10 & 16) != 0) {
            brush = bullet.brush;
        }
        if ((i10 & 32) != 0) {
            f = bullet.alpha;
        }
        if ((i10 & 64) != 0) {
            drawStyle = bullet.drawStyle;
        }
        DrawStyle drawStyle2 = drawStyle;
        Brush brush2 = brush;
        long j13 = j12;
        long j14 = j11;
        return bullet.m6146copyw_4Rhrw(shape, j10, j14, j13, brush2, f, drawStyle2);
    }

    /* JADX INFO: renamed from: copy-w_4Rhrw, reason: not valid java name */
    public final Bullet m6146copyw_4Rhrw(Shape shape, long j10, long j11, long j12, Brush brush, float f, DrawStyle drawStyle) {
        return new Bullet(shape, j10, j11, j12, brush, f, drawStyle, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof Bullet)) {
            Bullet bullet = (Bullet) obj;
            return s.b(this.shape, bullet.shape) && TextUnit.m7030equalsimpl0(this.width, bullet.width) && TextUnit.m7030equalsimpl0(this.height, bullet.height) && TextUnit.m7030equalsimpl0(this.padding, bullet.padding) && s.b(this.brush, bullet.brush) && this.alpha == bullet.alpha && s.b(this.drawStyle, bullet.drawStyle);
        }
        return false;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final Brush getBrush() {
        return this.brush;
    }

    public final DrawStyle getDrawStyle() {
        return this.drawStyle;
    }

    /* JADX INFO: renamed from: getHeight-XSAIIZE, reason: not valid java name */
    public final long m6147getHeightXSAIIZE() {
        return this.height;
    }

    /* JADX INFO: renamed from: getPadding-XSAIIZE, reason: not valid java name */
    public final long m6148getPaddingXSAIIZE() {
        return this.padding;
    }

    public final Shape getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: getWidth-XSAIIZE, reason: not valid java name */
    public final long m6149getWidthXSAIIZE() {
        return this.width;
    }

    public int hashCode() {
        int iM7034hashCodeimpl = (TextUnit.m7034hashCodeimpl(this.padding) + ((TextUnit.m7034hashCodeimpl(this.height) + ((TextUnit.m7034hashCodeimpl(this.width) + (this.shape.hashCode() * 31)) * 31)) * 31)) * 31;
        Brush brush = this.brush;
        return this.drawStyle.hashCode() + a5.a.b(this.alpha, (iM7034hashCodeimpl + (brush != null ? brush.hashCode() : 0)) * 31, 31);
    }

    public String toString() {
        return "Bullet(shape=" + this.shape + ", size=(" + ((Object) TextUnit.m7040toStringimpl(this.width)) + ", " + ((Object) TextUnit.m7040toStringimpl(this.height)) + "), padding=" + ((Object) TextUnit.m7040toStringimpl(this.padding)) + ", brush=" + this.brush + ", alpha=" + this.alpha + ", drawStyle=" + this.drawStyle + ')';
    }

    private Bullet(Shape shape, long j10, long j11, long j12, Brush brush, float f, DrawStyle drawStyle) {
        this.shape = shape;
        this.width = j10;
        this.height = j11;
        this.padding = j12;
        this.brush = brush;
        this.alpha = f;
        this.drawStyle = drawStyle;
    }

    public /* synthetic */ Bullet(Shape shape, long j10, long j11, long j12, Brush brush, float f, DrawStyle drawStyle, int i10, k kVar) {
        this(shape, j10, j11, j12, (i10 & 16) != 0 ? null : brush, (i10 & 32) != 0 ? Float.NaN : f, (i10 & 64) != 0 ? Fill.INSTANCE : drawStyle, null);
    }
}
