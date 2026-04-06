package androidx.compose.ui.graphics;

import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class LightingColorFilter extends ColorFilter {
    private final long add;
    private final long multiply;

    public /* synthetic */ LightingColorFilter(long j10, long j11, android.graphics.ColorFilter colorFilter, k kVar) {
        this(j10, j11, colorFilter);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightingColorFilter)) {
            return false;
        }
        LightingColorFilter lightingColorFilter = (LightingColorFilter) obj;
        return Color.m4133equalsimpl0(this.multiply, lightingColorFilter.multiply) && Color.m4133equalsimpl0(this.add, lightingColorFilter.add);
    }

    /* JADX INFO: renamed from: getAdd-0d7_KjU, reason: not valid java name */
    public final long m4369getAdd0d7_KjU() {
        return this.add;
    }

    /* JADX INFO: renamed from: getMultiply-0d7_KjU, reason: not valid java name */
    public final long m4370getMultiply0d7_KjU() {
        return this.multiply;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.add) + (Color.m4139hashCodeimpl(this.multiply) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LightingColorFilter(multiply=");
        androidx.compose.foundation.b.z(this.multiply, ", add=", sb);
        sb.append((Object) Color.m4140toStringimpl(this.add));
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ LightingColorFilter(long j10, long j11, k kVar) {
        this(j10, j11);
    }

    private LightingColorFilter(long j10, long j11, android.graphics.ColorFilter colorFilter) {
        super(colorFilter);
        this.multiply = j10;
        this.add = j11;
    }

    private LightingColorFilter(long j10, long j11) {
        this(j10, j11, AndroidColorFilter_androidKt.m3994actualLightingColorFilterOWjLjI(j10, j11), null);
    }
}
