package androidx.compose.material.icons.outlined;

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
import d9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ExitToAppKt {
    private static ImageVector _exitToApp;

    public static final ImageVector getExitToApp(Icons.Outlined outlined) {
        ImageVector imageVector = _exitToApp;
        if (imageVector != null) {
            s.d(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.ExitToApp", Dp.m6839constructorimpl(24.0f), Dp.m6839constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int defaultFillType = VectorKt.getDefaultFillType();
        SolidColor solidColor = new SolidColor(Color.Companion.m4158getBlack0d7_KjU(), null);
        int iM4501getButtKaPHkGw = StrokeCap.Companion.m4501getButtKaPHkGw();
        int iM4511getBevelLxFBmk8 = StrokeJoin.Companion.m4511getBevelLxFBmk8();
        PathBuilder pathBuilderC = a.C(10.09f, 15.59f, 11.5f, 17.0f);
        pathBuilderC.lineToRelative(5.0f, -5.0f);
        pathBuilderC.lineToRelative(-5.0f, -5.0f);
        pathBuilderC.lineToRelative(-1.41f, 1.41f);
        pathBuilderC.lineTo(12.67f, 11.0f);
        pathBuilderC.horizontalLineTo(3.0f);
        pathBuilderC.verticalLineToRelative(2.0f);
        pathBuilderC.horizontalLineToRelative(9.67f);
        pathBuilderC.lineToRelative(-2.58f, 2.59f);
        pathBuilderC.close();
        pathBuilderC.moveTo(19.0f, 3.0f);
        pathBuilderC.horizontalLineTo(5.0f);
        pathBuilderC.curveToRelative(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        pathBuilderC.verticalLineToRelative(4.0f);
        pathBuilderC.horizontalLineToRelative(2.0f);
        pathBuilderC.verticalLineTo(5.0f);
        pathBuilderC.horizontalLineToRelative(14.0f);
        pathBuilderC.verticalLineToRelative(14.0f);
        pathBuilderC.horizontalLineTo(5.0f);
        pathBuilderC.verticalLineToRelative(-4.0f);
        pathBuilderC.horizontalLineTo(3.0f);
        pathBuilderC.verticalLineToRelative(4.0f);
        pathBuilderC.curveToRelative(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        pathBuilderC.horizontalLineToRelative(14.0f);
        pathBuilderC.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        pathBuilderC.verticalLineTo(5.0f);
        pathBuilderC.curveToRelative(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        pathBuilderC.close();
        ImageVector imageVectorBuild = ImageVector.Builder.m4857addPathoIyEayM$default(builder, pathBuilderC.getNodes(), defaultFillType, "", solidColor, 1.0f, null, 1.0f, 1.0f, iM4501getButtKaPHkGw, iM4511getBevelLxFBmk8, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _exitToApp = imageVectorBuild;
        s.d(imageVectorBuild);
        return imageVectorBuild;
    }

    @e
    public static /* synthetic */ void getExitToApp$annotations(Icons.Outlined outlined) {
    }
}
