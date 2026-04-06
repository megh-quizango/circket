package androidx.compose.material3.tokens;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class ShapeTokens {
    public static final int $stable = 0;
    private static final RoundedCornerShape CornerExtraLarge;
    private static final RoundedCornerShape CornerExtraLargeTop;
    private static final RoundedCornerShape CornerExtraSmall;
    private static final RoundedCornerShape CornerExtraSmallTop;
    private static final RoundedCornerShape CornerFull;
    private static final RoundedCornerShape CornerLarge;
    private static final RoundedCornerShape CornerLargeEnd;
    private static final RoundedCornerShape CornerLargeTop;
    private static final RoundedCornerShape CornerMedium;
    private static final Shape CornerNone;
    private static final RoundedCornerShape CornerSmall;
    public static final ShapeTokens INSTANCE = new ShapeTokens();

    static {
        float f = (float) 28.0d;
        CornerExtraLarge = RoundedCornerShapeKt.m980RoundedCornerShape0680j_4(Dp.m6839constructorimpl(f));
        float fM6839constructorimpl = Dp.m6839constructorimpl(f);
        float fM6839constructorimpl2 = Dp.m6839constructorimpl(f);
        float f8 = (float) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        CornerExtraLargeTop = RoundedCornerShapeKt.m981RoundedCornerShapea9UjIt4(fM6839constructorimpl, fM6839constructorimpl2, Dp.m6839constructorimpl(f8), Dp.m6839constructorimpl(f8));
        float f10 = (float) 4.0d;
        CornerExtraSmall = RoundedCornerShapeKt.m980RoundedCornerShape0680j_4(Dp.m6839constructorimpl(f10));
        CornerExtraSmallTop = RoundedCornerShapeKt.m981RoundedCornerShapea9UjIt4(Dp.m6839constructorimpl(f10), Dp.m6839constructorimpl(f10), Dp.m6839constructorimpl(f8), Dp.m6839constructorimpl(f8));
        CornerFull = RoundedCornerShapeKt.getCircleShape();
        float f11 = (float) 16.0d;
        CornerLarge = RoundedCornerShapeKt.m980RoundedCornerShape0680j_4(Dp.m6839constructorimpl(f11));
        CornerLargeEnd = RoundedCornerShapeKt.m981RoundedCornerShapea9UjIt4(Dp.m6839constructorimpl(f8), Dp.m6839constructorimpl(f11), Dp.m6839constructorimpl(f11), Dp.m6839constructorimpl(f8));
        CornerLargeTop = RoundedCornerShapeKt.m981RoundedCornerShapea9UjIt4(Dp.m6839constructorimpl(f11), Dp.m6839constructorimpl(f11), Dp.m6839constructorimpl(f8), Dp.m6839constructorimpl(f8));
        CornerMedium = RoundedCornerShapeKt.m980RoundedCornerShape0680j_4(Dp.m6839constructorimpl((float) 12.0d));
        CornerNone = RectangleShapeKt.getRectangleShape();
        CornerSmall = RoundedCornerShapeKt.m980RoundedCornerShape0680j_4(Dp.m6839constructorimpl((float) 8.0d));
    }

    private ShapeTokens() {
    }

    public final RoundedCornerShape getCornerExtraLarge() {
        return CornerExtraLarge;
    }

    public final RoundedCornerShape getCornerExtraLargeTop() {
        return CornerExtraLargeTop;
    }

    public final RoundedCornerShape getCornerExtraSmall() {
        return CornerExtraSmall;
    }

    public final RoundedCornerShape getCornerExtraSmallTop() {
        return CornerExtraSmallTop;
    }

    public final RoundedCornerShape getCornerFull() {
        return CornerFull;
    }

    public final RoundedCornerShape getCornerLarge() {
        return CornerLarge;
    }

    public final RoundedCornerShape getCornerLargeEnd() {
        return CornerLargeEnd;
    }

    public final RoundedCornerShape getCornerLargeTop() {
        return CornerLargeTop;
    }

    public final RoundedCornerShape getCornerMedium() {
        return CornerMedium;
    }

    public final Shape getCornerNone() {
        return CornerNone;
    }

    public final RoundedCornerShape getCornerSmall() {
        return CornerSmall;
    }
}
