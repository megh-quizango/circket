package androidx.compose.animation;

import androidx.compose.animation.core.AnimationVector4D;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ColorVectorConverterKt$ColorToVector$1 extends t implements c {
    public static final ColorVectorConverterKt$ColorToVector$1 INSTANCE = new ColorVectorConverterKt$ColorToVector$1();

    /* JADX INFO: renamed from: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m62invoke8_81llA(((Color) obj).m4142unboximpl());
        }

        /* JADX INFO: renamed from: invoke-8_81llA, reason: not valid java name */
        public final AnimationVector4D m62invoke8_81llA(long j10) {
            long jM4129convertvNxB06k = Color.m4129convertvNxB06k(j10, ColorSpaces.INSTANCE.getOklab());
            return new AnimationVector4D(Color.m4134getAlphaimpl(jM4129convertvNxB06k), Color.m4138getRedimpl(jM4129convertvNxB06k), Color.m4137getGreenimpl(jM4129convertvNxB06k), Color.m4135getBlueimpl(jM4129convertvNxB06k));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements c {
        final /* synthetic */ ColorSpace $colorSpace;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ColorSpace colorSpace) {
            super(1);
            this.$colorSpace = colorSpace;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Color.m4122boximpl(m63invokevNxB06k((AnimationVector4D) obj));
        }

        /* JADX INFO: renamed from: invoke-vNxB06k, reason: not valid java name */
        public final long m63invokevNxB06k(AnimationVector4D animationVector4D) {
            float v22 = animationVector4D.getV2();
            if (v22 < 0.0f) {
                v22 = 0.0f;
            }
            if (v22 > 1.0f) {
                v22 = 1.0f;
            }
            float v32 = animationVector4D.getV3();
            if (v32 < -0.5f) {
                v32 = -0.5f;
            }
            if (v32 > 0.5f) {
                v32 = 0.5f;
            }
            float v42 = animationVector4D.getV4();
            float f = v42 >= -0.5f ? v42 : -0.5f;
            float f8 = f <= 0.5f ? f : 0.5f;
            float v12 = animationVector4D.getV1();
            float f10 = v12 >= 0.0f ? v12 : 0.0f;
            return Color.m4129convertvNxB06k(ColorKt.Color(v22, v32, f8, f10 <= 1.0f ? f10 : 1.0f, ColorSpaces.INSTANCE.getOklab()), this.$colorSpace);
        }
    }

    public ColorVectorConverterKt$ColorToVector$1() {
        super(1);
    }

    @Override // s9.c
    public final TwoWayConverter<Color, AnimationVector4D> invoke(ColorSpace colorSpace) {
        return VectorConvertersKt.TwoWayConverter(AnonymousClass1.INSTANCE, new AnonymousClass2(colorSpace));
    }
}
