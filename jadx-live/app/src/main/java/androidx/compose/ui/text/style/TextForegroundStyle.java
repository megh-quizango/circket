package androidx.compose.ui.text.style;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.SolidColor;
import d9.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface TextForegroundStyle {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final TextForegroundStyle from(Brush brush, float f) {
            if (brush == null) {
                return Unspecified.INSTANCE;
            }
            if (brush instanceof SolidColor) {
                return m6744from8_81llA(TextDrawStyleKt.m6743modulateDxMtmZc(((SolidColor) brush).m4483getValue0d7_KjU(), f));
            }
            if (brush instanceof ShaderBrush) {
                return new BrushStyle((ShaderBrush) brush, f);
            }
            throw new o();
        }

        /* JADX INFO: renamed from: from-8_81llA, reason: not valid java name */
        public final TextForegroundStyle m6744from8_81llA(long j10) {
            return j10 != 16 ? new ColorStyle(j10, null) : Unspecified.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 1)
    public static final class Unspecified implements TextForegroundStyle {
        public static final int $stable = 0;
        public static final Unspecified INSTANCE = new Unspecified();

        private Unspecified() {
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public float getAlpha() {
            return Float.NaN;
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public Brush getBrush() {
            return null;
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        /* JADX INFO: renamed from: getColor-0d7_KjU */
        public long mo6609getColor0d7_KjU() {
            return Color.Companion.m4168getUnspecified0d7_KjU();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static float merge$lambda$0(TextForegroundStyle textForegroundStyle) {
        return ((BrushStyle) textForegroundStyle).getAlpha();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static TextForegroundStyle merge$lambda$1(TextForegroundStyle textForegroundStyle) {
        return textForegroundStyle;
    }

    float getAlpha();

    Brush getBrush();

    /* JADX INFO: renamed from: getColor-0d7_KjU */
    long mo6609getColor0d7_KjU();

    default TextForegroundStyle merge(TextForegroundStyle textForegroundStyle) {
        boolean z10 = textForegroundStyle instanceof BrushStyle;
        if (z10 && (this instanceof BrushStyle)) {
            BrushStyle brushStyle = (BrushStyle) textForegroundStyle;
            final int i10 = 0;
            return new BrushStyle(brushStyle.getValue(), TextDrawStyleKt.takeOrElse(brushStyle.getAlpha(), new s9.a(this) { // from class: androidx.compose.ui.text.style.a
                public final /* synthetic */ TextForegroundStyle k;

                {
                    this.k = this;
                }

                @Override // s9.a
                public final Object invoke() {
                    switch (i10) {
                        case 0:
                            return Float.valueOf(TextForegroundStyle.merge$lambda$0(this.k));
                        default:
                            return TextForegroundStyle.merge$lambda$1(this.k);
                    }
                }
            }));
        }
        if (z10 && !(this instanceof BrushStyle)) {
            return textForegroundStyle;
        }
        if (!z10 && (this instanceof BrushStyle)) {
            return this;
        }
        final int i11 = 1;
        return textForegroundStyle.takeOrElse(new s9.a(this) { // from class: androidx.compose.ui.text.style.a
            public final /* synthetic */ TextForegroundStyle k;

            {
                this.k = this;
            }

            @Override // s9.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return Float.valueOf(TextForegroundStyle.merge$lambda$0(this.k));
                    default:
                        return TextForegroundStyle.merge$lambda$1(this.k);
                }
            }
        });
    }

    default TextForegroundStyle takeOrElse(s9.a aVar) {
        return !equals(Unspecified.INSTANCE) ? this : (TextForegroundStyle) aVar.invoke();
    }
}
