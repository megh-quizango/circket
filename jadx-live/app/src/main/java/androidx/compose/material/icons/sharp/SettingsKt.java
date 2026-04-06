package androidx.compose.material.icons.sharp;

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
public final class SettingsKt {
    private static ImageVector _settings;

    public static final ImageVector getSettings(Icons.Sharp sharp) {
        ImageVector imageVector = _settings;
        if (imageVector != null) {
            s.d(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Sharp.Settings", Dp.m6839constructorimpl(24.0f), Dp.m6839constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int defaultFillType = VectorKt.getDefaultFillType();
        SolidColor solidColor = new SolidColor(Color.Companion.m4158getBlack0d7_KjU(), null);
        int iM4501getButtKaPHkGw = StrokeCap.Companion.m4501getButtKaPHkGw();
        int iM4511getBevelLxFBmk8 = StrokeJoin.Companion.m4511getBevelLxFBmk8();
        PathBuilder pathBuilderE = a.e(19.44f, 12.99f, -0.01f, 0.02f);
        pathBuilderE.curveToRelative(0.04f, -0.33f, 0.08f, -0.67f, 0.08f, -1.01f);
        pathBuilderE.curveToRelative(0.0f, -0.34f, -0.03f, -0.66f, -0.07f, -0.99f);
        pathBuilderE.lineToRelative(0.01f, 0.02f);
        pathBuilderE.lineToRelative(2.44f, -1.92f);
        pathBuilderE.lineToRelative(-2.43f, -4.22f);
        pathBuilderE.lineToRelative(-2.87f, 1.16f);
        pathBuilderE.lineToRelative(0.01f, 0.01f);
        pathBuilderE.curveToRelative(-0.52f, -0.4f, -1.09f, -0.74f, -1.71f, -1.0f);
        pathBuilderE.horizontalLineToRelative(0.01f);
        pathBuilderE.lineTo(14.44f, 2.0f);
        pathBuilderE.horizontalLineTo(9.57f);
        pathBuilderE.lineToRelative(-0.44f, 3.07f);
        pathBuilderE.horizontalLineToRelative(0.01f);
        pathBuilderE.curveToRelative(-0.62f, 0.26f, -1.19f, 0.6f, -1.71f, 1.0f);
        pathBuilderE.lineToRelative(0.01f, -0.01f);
        pathBuilderE.lineToRelative(-2.88f, -1.17f);
        pathBuilderE.lineToRelative(-2.44f, 4.22f);
        pathBuilderE.lineToRelative(2.44f, 1.92f);
        pathBuilderE.lineToRelative(0.01f, -0.02f);
        pathBuilderE.curveToRelative(-0.04f, 0.33f, -0.07f, 0.65f, -0.07f, 0.99f);
        pathBuilderE.curveToRelative(0.0f, 0.34f, 0.03f, 0.68f, 0.08f, 1.01f);
        pathBuilderE.lineToRelative(-0.01f, -0.02f);
        pathBuilderE.lineToRelative(-2.1f, 1.65f);
        pathBuilderE.lineToRelative(-0.33f, 0.26f);
        pathBuilderE.lineToRelative(2.43f, 4.2f);
        pathBuilderE.lineToRelative(2.88f, -1.15f);
        pathBuilderE.lineToRelative(-0.02f, -0.04f);
        pathBuilderE.curveToRelative(0.53f, 0.41f, 1.1f, 0.75f, 1.73f, 1.01f);
        pathBuilderE.horizontalLineToRelative(-0.03f);
        pathBuilderE.lineTo(9.58f, 22.0f);
        pathBuilderE.horizontalLineToRelative(4.85f);
        pathBuilderE.reflectiveCurveToRelative(0.03f, -0.18f, 0.06f, -0.42f);
        pathBuilderE.lineToRelative(0.38f, -2.65f);
        pathBuilderE.horizontalLineToRelative(-0.01f);
        pathBuilderE.curveToRelative(0.62f, -0.26f, 1.2f, -0.6f, 1.73f, -1.01f);
        pathBuilderE.lineToRelative(-0.02f, 0.04f);
        pathBuilderE.lineToRelative(2.88f, 1.15f);
        pathBuilderE.lineToRelative(2.43f, -4.2f);
        pathBuilderE.reflectiveCurveToRelative(-0.14f, -0.12f, -0.33f, -0.26f);
        pathBuilderE.lineToRelative(-2.11f, -1.66f);
        pathBuilderE.close();
        pathBuilderE.moveTo(12.0f, 15.5f);
        pathBuilderE.curveToRelative(-1.93f, 0.0f, -3.5f, -1.57f, -3.5f, -3.5f);
        pathBuilderE.reflectiveCurveToRelative(1.57f, -3.5f, 3.5f, -3.5f);
        pathBuilderE.reflectiveCurveToRelative(3.5f, 1.57f, 3.5f, 3.5f);
        ImageVector imageVectorBuild = ImageVector.Builder.m4857addPathoIyEayM$default(builder, com.google.android.gms.ads.internal.client.a.l(pathBuilderE, -1.57f, 3.5f, -3.5f, 3.5f), defaultFillType, "", solidColor, 1.0f, null, 1.0f, 1.0f, iM4501getButtKaPHkGw, iM4511getBevelLxFBmk8, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _settings = imageVectorBuild;
        s.d(imageVectorBuild);
        return imageVectorBuild;
    }
}
