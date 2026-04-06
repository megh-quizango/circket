package androidx.compose.material.icons.twotone;

import androidx.compose.material.icons.Icons;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.graphics.vector.a;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class StarKt {
    private static ImageVector _star;

    public static final ImageVector getStar(Icons.TwoTone twoTone) {
        ImageVector imageVector = _star;
        if (imageVector != null) {
            s.d(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("TwoTone.Star", Dp.m6839constructorimpl(24.0f), Dp.m6839constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int defaultFillType = VectorKt.getDefaultFillType();
        Color.Companion companion = Color.Companion;
        SolidColor solidColor = new SolidColor(companion.m4158getBlack0d7_KjU(), null);
        StrokeCap.Companion companion2 = StrokeCap.Companion;
        int iM4501getButtKaPHkGw = companion2.m4501getButtKaPHkGw();
        StrokeJoin.Companion companion3 = StrokeJoin.Companion;
        int iM4511getBevelLxFBmk8 = companion3.m4511getBevelLxFBmk8();
        PathBuilder pathBuilderE = a.e(12.0f, 15.4f, -3.76f, 2.27f);
        pathBuilderE.lineToRelative(1.0f, -4.28f);
        pathBuilderE.lineToRelative(-3.32f, -2.88f);
        pathBuilderE.lineToRelative(4.38f, -0.38f);
        pathBuilderE.lineToRelative(1.7f, -4.03f);
        pathBuilderE.lineToRelative(1.71f, 4.04f);
        pathBuilderE.lineToRelative(4.38f, 0.38f);
        ImageVector.Builder.m4857addPathoIyEayM$default(builder, a.q(pathBuilderE, -3.32f, 2.88f, 1.0f, 4.28f), defaultFillType, "", solidColor, 0.3f, null, 0.3f, 1.0f, iM4501getButtKaPHkGw, iM4511getBevelLxFBmk8, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null);
        int defaultFillType2 = VectorKt.getDefaultFillType();
        SolidColor solidColor2 = new SolidColor(companion.m4158getBlack0d7_KjU(), null);
        int iM4501getButtKaPHkGw2 = companion2.m4501getButtKaPHkGw();
        int iM4511getBevelLxFBmk82 = companion3.m4511getBevelLxFBmk8();
        PathBuilder pathBuilderE2 = a.e(22.0f, 9.24f, -7.19f, -0.62f);
        pathBuilderE2.lineTo(12.0f, 2.0f);
        pathBuilderE2.lineTo(9.19f, 8.63f);
        pathBuilderE2.lineTo(2.0f, 9.24f);
        pathBuilderE2.lineToRelative(5.46f, 4.73f);
        pathBuilderE2.lineTo(5.82f, 21.0f);
        pathBuilderE2.lineTo(12.0f, 17.27f);
        pathBuilderE2.lineTo(18.18f, 21.0f);
        pathBuilderE2.lineToRelative(-1.63f, -7.03f);
        pathBuilderE2.lineTo(22.0f, 9.24f);
        pathBuilderE2.close();
        pathBuilderE2.moveTo(12.0f, 15.4f);
        pathBuilderE2.lineToRelative(-3.76f, 2.27f);
        pathBuilderE2.lineToRelative(1.0f, -4.28f);
        pathBuilderE2.lineToRelative(-3.32f, -2.88f);
        pathBuilderE2.lineToRelative(4.38f, -0.38f);
        pathBuilderE2.lineTo(12.0f, 6.1f);
        pathBuilderE2.lineToRelative(1.71f, 4.04f);
        pathBuilderE2.lineToRelative(4.38f, 0.38f);
        pathBuilderE2.lineToRelative(-3.32f, 2.88f);
        pathBuilderE2.lineToRelative(1.0f, 4.28f);
        pathBuilderE2.lineTo(12.0f, 15.4f);
        pathBuilderE2.close();
        ImageVector imageVectorBuild = ImageVector.Builder.m4857addPathoIyEayM$default(builder, pathBuilderE2.getNodes(), defaultFillType2, "", solidColor2, 1.0f, null, 1.0f, 1.0f, iM4501getButtKaPHkGw2, iM4511getBevelLxFBmk82, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _star = imageVectorBuild;
        s.d(imageVectorBuild);
        return imageVectorBuild;
    }
}
