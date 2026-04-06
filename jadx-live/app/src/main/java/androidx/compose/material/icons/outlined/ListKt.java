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
public final class ListKt {
    private static ImageVector _list;

    public static final ImageVector getList(Icons.Outlined outlined) {
        ImageVector imageVector = _list;
        if (imageVector != null) {
            s.d(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Outlined.List", Dp.m6839constructorimpl(24.0f), Dp.m6839constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int defaultFillType = VectorKt.getDefaultFillType();
        SolidColor solidColor = new SolidColor(Color.Companion.m4158getBlack0d7_KjU(), null);
        int iM4501getButtKaPHkGw = StrokeCap.Companion.m4501getButtKaPHkGw();
        int iM4511getBevelLxFBmk8 = StrokeJoin.Companion.m4511getBevelLxFBmk8();
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.moveTo(3.0f, 13.0f);
        pathBuilder.horizontalLineToRelative(2.0f);
        pathBuilder.verticalLineToRelative(-2.0f);
        a.v(pathBuilder, 3.0f, 11.0f, 2.0f);
        a.w(pathBuilder, 3.0f, 17.0f, 2.0f, -2.0f);
        a.v(pathBuilder, 3.0f, 15.0f, 2.0f);
        pathBuilder.moveTo(3.0f, 9.0f);
        pathBuilder.horizontalLineToRelative(2.0f);
        pathBuilder.lineTo(5.0f, 7.0f);
        a.v(pathBuilder, 3.0f, 7.0f, 2.0f);
        a.w(pathBuilder, 7.0f, 13.0f, 14.0f, -2.0f);
        a.v(pathBuilder, 7.0f, 11.0f, 2.0f);
        a.w(pathBuilder, 7.0f, 17.0f, 14.0f, -2.0f);
        a.v(pathBuilder, 7.0f, 15.0f, 2.0f);
        pathBuilder.moveTo(7.0f, 7.0f);
        pathBuilder.verticalLineToRelative(2.0f);
        pathBuilder.horizontalLineToRelative(14.0f);
        pathBuilder.lineTo(21.0f, 7.0f);
        pathBuilder.lineTo(7.0f, 7.0f);
        pathBuilder.close();
        a.w(pathBuilder, 3.0f, 13.0f, 2.0f, -2.0f);
        a.v(pathBuilder, 3.0f, 11.0f, 2.0f);
        a.w(pathBuilder, 3.0f, 17.0f, 2.0f, -2.0f);
        a.v(pathBuilder, 3.0f, 15.0f, 2.0f);
        pathBuilder.moveTo(3.0f, 9.0f);
        pathBuilder.horizontalLineToRelative(2.0f);
        pathBuilder.lineTo(5.0f, 7.0f);
        a.v(pathBuilder, 3.0f, 7.0f, 2.0f);
        a.w(pathBuilder, 7.0f, 13.0f, 14.0f, -2.0f);
        a.v(pathBuilder, 7.0f, 11.0f, 2.0f);
        a.w(pathBuilder, 7.0f, 17.0f, 14.0f, -2.0f);
        a.v(pathBuilder, 7.0f, 15.0f, 2.0f);
        pathBuilder.moveTo(7.0f, 7.0f);
        pathBuilder.verticalLineToRelative(2.0f);
        pathBuilder.horizontalLineToRelative(14.0f);
        ImageVector imageVectorBuild = ImageVector.Builder.m4857addPathoIyEayM$default(builder, a.D(pathBuilder, 21.0f, 7.0f, 7.0f, 7.0f), defaultFillType, "", solidColor, 1.0f, null, 1.0f, 1.0f, iM4501getButtKaPHkGw, iM4511getBevelLxFBmk8, 1.0f, 0.0f, 0.0f, 0.0f, 14336, null).build();
        _list = imageVectorBuild;
        s.d(imageVectorBuild);
        return imageVectorBuild;
    }

    @e
    public static /* synthetic */ void getList$annotations(Icons.Outlined outlined) {
    }
}
