package androidx.compose.material3.carousel;

import a5.a;
import androidx.compose.foundation.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ShiftPointRange {
    private final int fromStepIndex;
    private final float steppedInterpolation;
    private final int toStepIndex;

    public ShiftPointRange(int i10, int i11, float f) {
        this.fromStepIndex = i10;
        this.toStepIndex = i11;
        this.steppedInterpolation = f;
    }

    public static /* synthetic */ ShiftPointRange copy$default(ShiftPointRange shiftPointRange, int i10, int i11, float f, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = shiftPointRange.fromStepIndex;
        }
        if ((i12 & 2) != 0) {
            i11 = shiftPointRange.toStepIndex;
        }
        if ((i12 & 4) != 0) {
            f = shiftPointRange.steppedInterpolation;
        }
        return shiftPointRange.copy(i10, i11, f);
    }

    public final int component1() {
        return this.fromStepIndex;
    }

    public final int component2() {
        return this.toStepIndex;
    }

    public final float component3() {
        return this.steppedInterpolation;
    }

    public final ShiftPointRange copy(int i10, int i11, float f) {
        return new ShiftPointRange(i10, i11, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShiftPointRange)) {
            return false;
        }
        ShiftPointRange shiftPointRange = (ShiftPointRange) obj;
        return this.fromStepIndex == shiftPointRange.fromStepIndex && this.toStepIndex == shiftPointRange.toStepIndex && Float.compare(this.steppedInterpolation, shiftPointRange.steppedInterpolation) == 0;
    }

    public final int getFromStepIndex() {
        return this.fromStepIndex;
    }

    public final float getSteppedInterpolation() {
        return this.steppedInterpolation;
    }

    public final int getToStepIndex() {
        return this.toStepIndex;
    }

    public int hashCode() {
        return Float.hashCode(this.steppedInterpolation) + b.c(this.toStepIndex, Integer.hashCode(this.fromStepIndex) * 31, 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ShiftPointRange(fromStepIndex=");
        sb.append(this.fromStepIndex);
        sb.append(", toStepIndex=");
        sb.append(this.toStepIndex);
        sb.append(", steppedInterpolation=");
        return a.l(sb, this.steppedInterpolation, ')');
    }
}
