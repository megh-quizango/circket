package androidx.compose.ui.graphics;

import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class SolidColor extends Brush {
    private final long value;

    public /* synthetic */ SolidColor(long j10, k kVar) {
        this(j10);
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public void mo4078applyToPq9zytI(long j10, Paint paint, float f) {
        long jM4131copywmQWz5c$default;
        paint.setAlpha(1.0f);
        if (f == 1.0f) {
            jM4131copywmQWz5c$default = this.value;
        } else {
            long j11 = this.value;
            jM4131copywmQWz5c$default = Color.m4131copywmQWz5c$default(j11, Color.m4134getAlphaimpl(j11) * f, 0.0f, 0.0f, 0.0f, 14, null);
        }
        paint.mo4009setColor8_81llA(jM4131copywmQWz5c$default);
        if (paint.getShader() != null) {
            paint.setShader(null);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SolidColor) && Color.m4133equalsimpl0(this.value, ((SolidColor) obj).value);
    }

    /* JADX INFO: renamed from: getValue-0d7_KjU, reason: not valid java name */
    public final long m4483getValue0d7_KjU() {
        return this.value;
    }

    public int hashCode() {
        return Color.m4139hashCodeimpl(this.value);
    }

    public String toString() {
        return "SolidColor(value=" + ((Object) Color.m4140toStringimpl(this.value)) + ')';
    }

    private SolidColor(long j10) {
        super(null);
        this.value = j10;
    }
}
