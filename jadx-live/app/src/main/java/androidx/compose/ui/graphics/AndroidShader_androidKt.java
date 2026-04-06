package androidx.compose.ui.graphics;

import android.graphics.BitmapShader;
import android.graphics.ComposeShader;
import android.graphics.Shader;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import e9.d0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidShader_androidKt {
    /* JADX INFO: renamed from: ActualCompositeShader-7EN7VTw, reason: not valid java name */
    public static final Shader m4030ActualCompositeShader7EN7VTw(Shader shader, Shader shader2, int i10) {
        return Build.VERSION.SDK_INT >= 29 ? c.g(shader, shader2, AndroidBlendMode_androidKt.m3980toAndroidBlendModes9anfk8(i10)) : new ComposeShader(shader, shader2, AndroidBlendMode_androidKt.m3981toPorterDuffModes9anfk8(i10));
    }

    /* JADX INFO: renamed from: ActualImageShader-F49vj9s, reason: not valid java name */
    public static final Shader m4031ActualImageShaderF49vj9s(ImageBitmap imageBitmap, int i10, int i11) {
        return new BitmapShader(AndroidImageBitmap_androidKt.asAndroidBitmap(imageBitmap), AndroidTileMode_androidKt.m4036toAndroidTileMode0vamqd0(i10), AndroidTileMode_androidKt.m4036toAndroidTileMode0vamqd0(i11));
    }

    /* JADX INFO: renamed from: ActualLinearGradientShader-VjE6UOU, reason: not valid java name */
    public static final Shader m4032ActualLinearGradientShaderVjE6UOU(long j10, long j11, List<Color> list, List<Float> list2, int i10) {
        validateColorStops(list, list2);
        int iCountTransparentColors = countTransparentColors(list);
        return new android.graphics.LinearGradient(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), makeTransparentColors(list, iCountTransparentColors), makeTransparentStops(list2, list, iCountTransparentColors), AndroidTileMode_androidKt.m4036toAndroidTileMode0vamqd0(i10));
    }

    /* JADX INFO: renamed from: ActualRadialGradientShader-8uybcMk, reason: not valid java name */
    public static final Shader m4033ActualRadialGradientShader8uybcMk(long j10, float f, List<Color> list, List<Float> list2, int i10) {
        validateColorStops(list, list2);
        int iCountTransparentColors = countTransparentColors(list);
        return new android.graphics.RadialGradient(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), f, makeTransparentColors(list, iCountTransparentColors), makeTransparentStops(list2, list, iCountTransparentColors), AndroidTileMode_androidKt.m4036toAndroidTileMode0vamqd0(i10));
    }

    /* JADX INFO: renamed from: ActualSweepGradientShader-9KIMszo, reason: not valid java name */
    public static final Shader m4034ActualSweepGradientShader9KIMszo(long j10, List<Color> list, List<Float> list2) {
        validateColorStops(list, list2);
        int iCountTransparentColors = countTransparentColors(list);
        return new android.graphics.SweepGradient(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), makeTransparentColors(list, iCountTransparentColors), makeTransparentStops(list2, list, iCountTransparentColors));
    }

    @VisibleForTesting
    public static final int countTransparentColors(List<Color> list) {
        int i10 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int iH = d0.h(list);
        for (int i11 = 1; i11 < iH; i11++) {
            if (Color.m4134getAlphaimpl(list.get(i11).m4142unboximpl()) == 0.0f) {
                i10++;
            }
        }
        return i10;
    }

    @VisibleForTesting
    public static final int[] makeTransparentColors(List<Color> list, int i10) {
        int i11;
        int i12 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            while (i12 < size) {
                iArr[i12] = ColorKt.m4186toArgb8_81llA(list.get(i12).m4142unboximpl());
                i12++;
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i10];
        int iH = d0.h(list);
        int size2 = list.size();
        int i13 = 0;
        while (i12 < size2) {
            long jM4142unboximpl = list.get(i12).m4142unboximpl();
            if (Color.m4134getAlphaimpl(jM4142unboximpl) == 0.0f) {
                if (i12 == 0) {
                    i11 = i13 + 1;
                    iArr2[i13] = ColorKt.m4186toArgb8_81llA(Color.m4131copywmQWz5c$default(list.get(1).m4142unboximpl(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else if (i12 == iH) {
                    i11 = i13 + 1;
                    iArr2[i13] = ColorKt.m4186toArgb8_81llA(Color.m4131copywmQWz5c$default(list.get(i12 - 1).m4142unboximpl(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else {
                    int i14 = i13 + 1;
                    iArr2[i13] = ColorKt.m4186toArgb8_81llA(Color.m4131copywmQWz5c$default(list.get(i12 - 1).m4142unboximpl(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                    i13 += 2;
                    iArr2[i14] = ColorKt.m4186toArgb8_81llA(Color.m4131copywmQWz5c$default(list.get(i12 + 1).m4142unboximpl(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                }
                i13 = i11;
            } else {
                iArr2[i13] = ColorKt.m4186toArgb8_81llA(jM4142unboximpl);
                i13++;
            }
            i12++;
        }
        return iArr2;
    }

    @VisibleForTesting
    public static final float[] makeTransparentStops(List<Float> list, List<Color> list2, int i10) {
        int i11 = 0;
        if (i10 == 0) {
            if (list == null) {
                return null;
            }
            float[] fArr = new float[list.size()];
            Iterator<Float> it = list.iterator();
            while (it.hasNext()) {
                fArr[i11] = it.next().floatValue();
                i11++;
            }
            return fArr;
        }
        float[] fArr2 = new float[list2.size() + i10];
        fArr2[0] = list != null ? list.get(0).floatValue() : 0.0f;
        int iH = d0.h(list2);
        int i12 = 1;
        for (int i13 = 1; i13 < iH; i13++) {
            long jM4142unboximpl = list2.get(i13).m4142unboximpl();
            float fFloatValue = list != null ? list.get(i13).floatValue() : i13 / d0.h(list2);
            int i14 = i12 + 1;
            fArr2[i12] = fFloatValue;
            if (Color.m4134getAlphaimpl(jM4142unboximpl) == 0.0f) {
                i12 += 2;
                fArr2[i14] = fFloatValue;
            } else {
                i12 = i14;
            }
        }
        fArr2[i12] = list != null ? list.get(d0.h(list2)).floatValue() : 1.0f;
        return fArr2;
    }

    private static final void validateColorStops(List<Color> list, List<Float> list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }
}
