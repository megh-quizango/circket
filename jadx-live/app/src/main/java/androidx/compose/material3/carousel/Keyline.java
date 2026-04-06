package androidx.compose.material3.carousel;

import a5.a;
import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class Keyline {
    public static final int $stable = 0;
    private final float cutoff;
    private final boolean isAnchor;
    private final boolean isFocal;
    private final boolean isPivot;
    private final float offset;
    private final float size;
    private final float unadjustedOffset;

    public Keyline(float f, float f8, float f10, boolean z10, boolean z11, boolean z12, float f11) {
        this.size = f;
        this.offset = f8;
        this.unadjustedOffset = f10;
        this.isFocal = z10;
        this.isAnchor = z11;
        this.isPivot = z12;
        this.cutoff = f11;
    }

    public static /* synthetic */ Keyline copy$default(Keyline keyline, float f, float f8, float f10, boolean z10, boolean z11, boolean z12, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = keyline.size;
        }
        if ((i10 & 2) != 0) {
            f8 = keyline.offset;
        }
        if ((i10 & 4) != 0) {
            f10 = keyline.unadjustedOffset;
        }
        if ((i10 & 8) != 0) {
            z10 = keyline.isFocal;
        }
        if ((i10 & 16) != 0) {
            z11 = keyline.isAnchor;
        }
        if ((i10 & 32) != 0) {
            z12 = keyline.isPivot;
        }
        if ((i10 & 64) != 0) {
            f11 = keyline.cutoff;
        }
        boolean z13 = z12;
        float f12 = f11;
        boolean z14 = z11;
        float f13 = f10;
        return keyline.copy(f, f8, f13, z10, z14, z13, f12);
    }

    public final float component1() {
        return this.size;
    }

    public final float component2() {
        return this.offset;
    }

    public final float component3() {
        return this.unadjustedOffset;
    }

    public final boolean component4() {
        return this.isFocal;
    }

    public final boolean component5() {
        return this.isAnchor;
    }

    public final boolean component6() {
        return this.isPivot;
    }

    public final float component7() {
        return this.cutoff;
    }

    public final Keyline copy(float f, float f8, float f10, boolean z10, boolean z11, boolean z12, float f11) {
        return new Keyline(f, f8, f10, z10, z11, z12, f11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Keyline)) {
            return false;
        }
        Keyline keyline = (Keyline) obj;
        return Float.compare(this.size, keyline.size) == 0 && Float.compare(this.offset, keyline.offset) == 0 && Float.compare(this.unadjustedOffset, keyline.unadjustedOffset) == 0 && this.isFocal == keyline.isFocal && this.isAnchor == keyline.isAnchor && this.isPivot == keyline.isPivot && Float.compare(this.cutoff, keyline.cutoff) == 0;
    }

    public final float getCutoff() {
        return this.cutoff;
    }

    public final float getOffset() {
        return this.offset;
    }

    public final float getSize() {
        return this.size;
    }

    public final float getUnadjustedOffset() {
        return this.unadjustedOffset;
    }

    public int hashCode() {
        return Float.hashCode(this.cutoff) + a.d(a.d(a.d(a.b(this.unadjustedOffset, a.b(this.offset, Float.hashCode(this.size) * 31, 31), 31), 31, this.isFocal), 31, this.isAnchor), 31, this.isPivot);
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    public final boolean isFocal() {
        return this.isFocal;
    }

    public final boolean isPivot() {
        return this.isPivot;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Keyline(size=");
        sb.append(this.size);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", unadjustedOffset=");
        sb.append(this.unadjustedOffset);
        sb.append(", isFocal=");
        sb.append(this.isFocal);
        sb.append(", isAnchor=");
        sb.append(this.isAnchor);
        sb.append(", isPivot=");
        sb.append(this.isPivot);
        sb.append(", cutoff=");
        return a.l(sb, this.cutoff, ')');
    }
}
