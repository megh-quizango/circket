package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.SizeKt;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class SweepGradient extends ShaderBrush {
    private final long center;
    private final List<Color> colors;
    private final List<Float> stops;

    public /* synthetic */ SweepGradient(long j10, List list, List list2, k kVar) {
        this(j10, list, list2);
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo4101createShaderuvyYCjk(long j10) {
        long jM3880constructorimpl;
        long j11 = this.center;
        if ((9223372034707292159L & j11) == androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats) {
            jM3880constructorimpl = SizeKt.m3967getCenteruvyYCjk(j10);
        } else {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j11 >> 32)) == Float.POSITIVE_INFINITY ? j10 >> 32 : this.center >> 32));
            if (Float.intBitsToFloat((int) (this.center & 4294967295L)) != Float.POSITIVE_INFINITY) {
                j10 = this.center;
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
            jM3880constructorimpl = Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
        }
        return ShaderKt.m4465SweepGradientShader9KIMszo(jM3880constructorimpl, this.colors, this.stops);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SweepGradient)) {
            return false;
        }
        SweepGradient sweepGradient = (SweepGradient) obj;
        return Offset.m3885equalsimpl0(this.center, sweepGradient.center) && s.b(this.colors, sweepGradient.colors) && s.b(this.stops, sweepGradient.stops);
    }

    public int hashCode() {
        int iHashCode = (this.colors.hashCode() + (Offset.m3890hashCodeimpl(this.center) * 31)) * 31;
        List<Float> list = this.stops;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str;
        if ((this.center & 9223372034707292159L) != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats) {
            str = "center=" + ((Object) Offset.m3896toStringimpl(this.center)) + ", ";
        } else {
            str = "";
        }
        StringBuilder sbU = a5.a.u("SweepGradient(", str, "colors=");
        sbU.append(this.colors);
        sbU.append(", stops=");
        sbU.append(this.stops);
        sbU.append(')');
        return sbU.toString();
    }

    public /* synthetic */ SweepGradient(long j10, List list, List list2, int i10, k kVar) {
        this(j10, list, (i10 & 4) != 0 ? null : list2, null);
    }

    private SweepGradient(long j10, List<Color> list, List<Float> list2) {
        this.center = j10;
        this.colors = list;
        this.stops = list2;
    }
}
