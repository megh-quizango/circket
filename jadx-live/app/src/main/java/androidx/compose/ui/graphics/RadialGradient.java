package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class RadialGradient extends ShaderBrush {
    private final long center;
    private final List<Color> colors;
    private final float radius;
    private final List<Float> stops;
    private final int tileMode;

    public /* synthetic */ RadialGradient(List list, List list2, long j10, float f, int i10, k kVar) {
        this(list, list2, j10, f, i10);
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo4101createShaderuvyYCjk(long j10) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j11 = this.center;
        if ((9223372034707292159L & j11) == androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats) {
            long jM3967getCenteruvyYCjk = SizeKt.m3967getCenteruvyYCjk(j10);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jM3967getCenteruvyYCjk >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM3967getCenteruvyYCjk & 4294967295L));
        } else {
            fIntBitsToFloat = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j11 >> 32)) == Float.POSITIVE_INFINITY ? j10 >> 32 : this.center >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (this.center & 4294967295L)) == Float.POSITIVE_INFINITY ? j10 & 4294967295L : this.center & 4294967295L));
        }
        List<Color> list = this.colors;
        List<Float> list2 = this.stops;
        long jM3880constructorimpl = Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2))));
        float fM3956getMinDimensionimpl = this.radius;
        if (fM3956getMinDimensionimpl == Float.POSITIVE_INFINITY) {
            fM3956getMinDimensionimpl = Size.m3956getMinDimensionimpl(j10) / 2;
        }
        return ShaderKt.m4463RadialGradientShader8uybcMk(jM3880constructorimpl, fM3956getMinDimensionimpl, list, list2, this.tileMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadialGradient)) {
            return false;
        }
        RadialGradient radialGradient = (RadialGradient) obj;
        return s.b(this.colors, radialGradient.colors) && s.b(this.stops, radialGradient.stops) && Offset.m3885equalsimpl0(this.center, radialGradient.center) && this.radius == radialGradient.radius && TileMode.m4517equalsimpl0(this.tileMode, radialGradient.tileMode);
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo4079getIntrinsicSizeNHjbRc() {
        if ((Float.floatToRawIntBits(this.radius) & Integer.MAX_VALUE) >= 2139095040) {
            return Size.Companion.m3965getUnspecifiedNHjbRc();
        }
        float f = this.radius;
        float f8 = 2;
        return Size.m3948constructorimpl((((long) Float.floatToRawIntBits(f * f8)) << 32) | (((long) Float.floatToRawIntBits(f * f8)) & 4294967295L));
    }

    public int hashCode() {
        int iHashCode = this.colors.hashCode() * 31;
        List<Float> list = this.stops;
        return TileMode.m4518hashCodeimpl(this.tileMode) + a5.a.b(this.radius, (Offset.m3890hashCodeimpl(this.center) + ((iHashCode + (list != null ? list.hashCode() : 0)) * 31)) * 31, 31);
    }

    public String toString() {
        String str;
        String str2 = "";
        if ((this.center & 9223372034707292159L) != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats) {
            str = "center=" + ((Object) Offset.m3896toStringimpl(this.center)) + ", ";
        } else {
            str = "";
        }
        if ((Float.floatToRawIntBits(this.radius) & Integer.MAX_VALUE) < 2139095040) {
            str2 = "radius=" + this.radius + ", ";
        }
        return "RadialGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str + str2 + "tileMode=" + ((Object) TileMode.m4519toStringimpl(this.tileMode)) + ')';
    }

    public /* synthetic */ RadialGradient(List list, List list2, long j10, float f, int i10, int i11, k kVar) {
        this(list, (i11 & 2) != 0 ? null : list2, j10, f, (i11 & 16) != 0 ? TileMode.Companion.m4521getClamp3opZhB0() : i10, null);
    }

    private RadialGradient(List<Color> list, List<Float> list2, long j10, float f, int i10) {
        this.colors = list;
        this.stops = list2;
        this.center = j10;
        this.radius = f;
        this.tileMode = i10;
    }
}
