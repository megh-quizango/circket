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
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EditKt {
    private static ImageVector _edit;

    public static final ImageVector getEdit(Icons.Outlined outlined) {
        ImageVector imageVector = _edit;
        if (imageVector != null) {
            s.d(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Edit", Dp.m6839constructorimpl(24.0f), Dp.m6839constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int defaultFillType = VectorKt.getDefaultFillType();
        SolidColor solidColor = new SolidColor(Color.Companion.m4158getBlack0d7_KjU(), null);
        int iM4501getButtKaPHkGw = StrokeCap.Companion.m4501getButtKaPHkGw();
        int iM4511getBevelLxFBmk8 = StrokeJoin.Companion.m4511getBevelLxFBmk8();
        PathBuilder pathBuilderE = a.e(14.06f, 9.02f, 0.92f, 0.92f);
        pathBuilderE.lineTo(5.92f, 19.0f);
        pathBuilderE.lineTo(5.0f, 19.0f);
        pathBuilderE.verticalLineToRelative(-0.92f);
        pathBuilderE.lineToRelative(9.06f, -9.06f);
        pathBuilderE.moveTo(17.66f, 3.0f);
        pathBuilderE.curveToRelative(-0.25f, 0.0f, -0.51f, 0.1f, -0.7f, 0.29f);
        pathBuilderE.lineToRelative(-1.83f, 1.83f);
        pathBuilderE.lineToRelative(3.75f, 3.75f);
        pathBuilderE.lineToRelative(1.83f, -1.83f);
        pathBuilderE.curveToRelative(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        pathBuilderE.lineToRelative(-2.34f, -2.34f);
        pathBuilderE.curveToRelative(-0.2f, -0.2f, -0.45f, -0.29f, -0.71f, -0.29f);
        pathBuilderE.close();
        pathBuilderE.moveTo(14.06f, 6.19f);
        pathBuilderE.lineTo(3.0f, 17.25f);
        pathBuilderE.lineTo(3.0f, 21.0f);
        pathBuilderE.horizontalLineToRelative(3.75f);
        pathBuilderE.lineTo(17.81f, 9.94f);
        pathBuilderE.lineToRelative(-3.75f, -3.75f);
        pathBuilderE.close();
        ImageVector imageVectorBuild = ImageVector.Builder.m4857addPathoIyEayM$default(builder, pathBuilderE.getNodes(), defaultFillType, "", solidColor, 1.0f, null, 1.0f, 1.0f, iM4501getButtKaPHkGw, iM4511getBevelLxFBmk8, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _edit = imageVectorBuild;
        s.d(imageVectorBuild);
        return imageVectorBuild;
    }
}
