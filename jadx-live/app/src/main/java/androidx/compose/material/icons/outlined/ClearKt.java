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
public final class ClearKt {
    private static ImageVector _clear;

    public static final ImageVector getClear(Icons.Outlined outlined) {
        ImageVector imageVector = _clear;
        if (imageVector != null) {
            s.d(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.Clear", Dp.m6839constructorimpl(24.0f), Dp.m6839constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int defaultFillType = VectorKt.getDefaultFillType();
        SolidColor solidColor = new SolidColor(Color.Companion.m4158getBlack0d7_KjU(), null);
        int iM4501getButtKaPHkGw = StrokeCap.Companion.m4501getButtKaPHkGw();
        int iM4511getBevelLxFBmk8 = StrokeJoin.Companion.m4511getBevelLxFBmk8();
        PathBuilder pathBuilderC = a.C(19.0f, 6.41f, 17.59f, 5.0f);
        pathBuilderC.lineTo(12.0f, 10.59f);
        pathBuilderC.lineTo(6.41f, 5.0f);
        pathBuilderC.lineTo(5.0f, 6.41f);
        pathBuilderC.lineTo(10.59f, 12.0f);
        pathBuilderC.lineTo(5.0f, 17.59f);
        pathBuilderC.lineTo(6.41f, 19.0f);
        pathBuilderC.lineTo(12.0f, 13.41f);
        pathBuilderC.lineTo(17.59f, 19.0f);
        pathBuilderC.lineTo(19.0f, 17.59f);
        ImageVector imageVectorBuild = ImageVector.Builder.m4857addPathoIyEayM$default(builder, a.D(pathBuilderC, 13.41f, 12.0f, 19.0f, 6.41f), defaultFillType, "", solidColor, 1.0f, null, 1.0f, 1.0f, iM4501getButtKaPHkGw, iM4511getBevelLxFBmk8, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _clear = imageVectorBuild;
        s.d(imageVectorBuild);
        return imageVectorBuild;
    }
}
