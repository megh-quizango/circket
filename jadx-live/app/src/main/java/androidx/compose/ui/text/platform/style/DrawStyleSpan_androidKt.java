package androidx.compose.ui.text.platform.style;

import android.graphics.Paint;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class DrawStyleSpan_androidKt {
    /* JADX INFO: renamed from: toAndroidCap-BeK7IIE, reason: not valid java name */
    public static final Paint.Cap m6591toAndroidCapBeK7IIE(int i10) {
        StrokeCap.Companion companion = StrokeCap.Companion;
        return StrokeCap.m4497equalsimpl0(i10, companion.m4501getButtKaPHkGw()) ? Paint.Cap.BUTT : StrokeCap.m4497equalsimpl0(i10, companion.m4502getRoundKaPHkGw()) ? Paint.Cap.ROUND : StrokeCap.m4497equalsimpl0(i10, companion.m4503getSquareKaPHkGw()) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    /* JADX INFO: renamed from: toAndroidJoin-Ww9F2mQ, reason: not valid java name */
    public static final Paint.Join m6592toAndroidJoinWw9F2mQ(int i10) {
        StrokeJoin.Companion companion = StrokeJoin.Companion;
        return StrokeJoin.m4507equalsimpl0(i10, companion.m4512getMiterLxFBmk8()) ? Paint.Join.MITER : StrokeJoin.m4507equalsimpl0(i10, companion.m4513getRoundLxFBmk8()) ? Paint.Join.ROUND : StrokeJoin.m4507equalsimpl0(i10, companion.m4511getBevelLxFBmk8()) ? Paint.Join.BEVEL : Paint.Join.MITER;
    }
}
