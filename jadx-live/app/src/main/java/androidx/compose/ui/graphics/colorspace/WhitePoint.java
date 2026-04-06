package androidx.compose.ui.graphics.colorspace;

import androidx.annotation.Size;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class WhitePoint {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f392x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f393y;

    public WhitePoint(float f, float f8) {
        this.f392x = f;
        this.f393y = f8;
    }

    public static /* synthetic */ WhitePoint copy$default(WhitePoint whitePoint, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = whitePoint.f392x;
        }
        if ((i10 & 2) != 0) {
            f8 = whitePoint.f393y;
        }
        return whitePoint.copy(f, f8);
    }

    public final float component1() {
        return this.f392x;
    }

    public final float component2() {
        return this.f393y;
    }

    public final WhitePoint copy(float f, float f8) {
        return new WhitePoint(f, f8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WhitePoint)) {
            return false;
        }
        WhitePoint whitePoint = (WhitePoint) obj;
        return Float.compare(this.f392x, whitePoint.f392x) == 0 && Float.compare(this.f393y, whitePoint.f393y) == 0;
    }

    public final float getX() {
        return this.f392x;
    }

    public final float getY() {
        return this.f393y;
    }

    public int hashCode() {
        return Float.hashCode(this.f393y) + (Float.hashCode(this.f392x) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WhitePoint(x=");
        sb.append(this.f392x);
        sb.append(", y=");
        return a5.a.l(sb, this.f393y, ')');
    }

    @Size(3)
    public final float[] toXyz$ui_graphics_release() {
        float f = this.f392x;
        float f8 = this.f393y;
        return new float[]{f / f8, 1.0f, ((1.0f - f) - f8) / f8};
    }

    public WhitePoint(float f, float f8, float f10) {
        this(f, f8, f10, f + f8 + f10);
    }

    private WhitePoint(float f, float f8, float f10, float f11) {
        this(f / f11, f8 / f11);
    }
}
