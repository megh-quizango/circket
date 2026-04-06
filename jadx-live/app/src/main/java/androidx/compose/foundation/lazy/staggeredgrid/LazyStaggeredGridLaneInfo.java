package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.b;
import androidx.compose.runtime.internal.StabilityInferred;
import e9.d0;
import e9.m0;
import e9.q;
import e9.t;
import java.util.Arrays;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class LazyStaggeredGridLaneInfo {
    public static final int FullSpan = -2;
    private static final int MaxCapacity = 131072;
    public static final int Unset = -1;
    private int anchor;
    private int[] lanes = new int[16];
    private final q spannedItems = new q();
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class SpannedItem {
        private int[] gaps;
        private final int index;

        public SpannedItem(int i10, int[] iArr) {
            this.index = i10;
            this.gaps = iArr;
        }

        public final int[] getGaps() {
            return this.gaps;
        }

        public final int getIndex() {
            return this.index;
        }

        public final void setGaps(int[] iArr) {
            this.gaps = iArr;
        }
    }

    private final void ensureCapacity(int i10, int i11) {
        if (i10 > 131072) {
            throw new IllegalArgumentException(b.p(i10, "Requested item capacity ", " is larger than max supported: 131072!").toString());
        }
        int[] iArr = this.lanes;
        if (iArr.length < i10) {
            int length = iArr.length;
            while (length < i10) {
                length *= 2;
            }
            int[] iArr2 = new int[length];
            t.l(i11, 0, 12, this.lanes, iArr2);
            this.lanes = iArr2;
        }
    }

    public static /* synthetic */ void ensureCapacity$default(LazyStaggeredGridLaneInfo lazyStaggeredGridLaneInfo, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        lazyStaggeredGridLaneInfo.ensureCapacity(i10, i11);
    }

    public final boolean assignedToLane(int i10, int i11) {
        int lane = getLane(i10);
        return lane == i11 || lane == -1 || lane == -2;
    }

    public final void ensureValidIndex(int i10) {
        int i11 = this.anchor;
        int i12 = i10 - i11;
        if (i12 < 0 || i12 >= 131072) {
            int iMax = Math.max(i10 - (this.lanes.length / 2), 0);
            this.anchor = iMax;
            int i13 = iMax - i11;
            if (i13 >= 0) {
                int[] iArr = this.lanes;
                if (i13 < iArr.length) {
                    t.f(0, i13, iArr.length, iArr, iArr);
                }
                int[] iArr2 = this.lanes;
                Arrays.fill(iArr2, Math.max(0, iArr2.length - i13), this.lanes.length, 0);
            } else {
                int i14 = -i13;
                int[] iArr3 = this.lanes;
                if (iArr3.length + i14 < 131072) {
                    ensureCapacity(iArr3.length + i14 + 1, i14);
                } else {
                    if (i14 < iArr3.length) {
                        t.f(i14, 0, iArr3.length - i14, iArr3, iArr3);
                    }
                    int[] iArr4 = this.lanes;
                    Arrays.fill(iArr4, 0, Math.min(iArr4.length, i14), 0);
                }
            }
        } else {
            ensureCapacity$default(this, i12 + 1, 0, 2, null);
        }
        while (!this.spannedItems.isEmpty() && ((SpannedItem) this.spannedItems.first()).getIndex() < lowerBound()) {
            this.spannedItems.removeFirst();
        }
        while (!this.spannedItems.isEmpty() && ((SpannedItem) this.spannedItems.last()).getIndex() > upperBound()) {
            this.spannedItems.removeLast();
        }
    }

    public final int findNextItemIndex(int i10, int i11) {
        int iUpperBound = upperBound();
        for (int i12 = i10 + 1; i12 < iUpperBound; i12++) {
            if (assignedToLane(i12, i11)) {
                return i12;
            }
        }
        return upperBound();
    }

    public final int findPreviousItemIndex(int i10, int i11) {
        do {
            i10--;
            if (-1 >= i10) {
                return -1;
            }
        } while (!assignedToLane(i10, i11));
        return i10;
    }

    public final int[] getGaps(int i10) {
        q qVar = this.spannedItems;
        SpannedItem spannedItem = (SpannedItem) m0.D(this.spannedItems, d0.e(qVar, qVar.size(), new LazyStaggeredGridLaneInfo$getGaps$$inlined$binarySearchBy$default$1(Integer.valueOf(i10))));
        if (spannedItem != null) {
            return spannedItem.getGaps();
        }
        return null;
    }

    public final int getLane(int i10) {
        if (i10 < lowerBound() || i10 >= upperBound()) {
            return -1;
        }
        return this.lanes[i10 - this.anchor] - 1;
    }

    public final int lowerBound() {
        return this.anchor;
    }

    public final void reset() {
        t.s(this.lanes, 0, 0, 6);
        this.spannedItems.clear();
    }

    public final void setGaps(int i10, int[] iArr) {
        q qVar = this.spannedItems;
        int iE = d0.e(qVar, qVar.size(), new LazyStaggeredGridLaneInfo$setGaps$$inlined$binarySearchBy$default$1(Integer.valueOf(i10)));
        if (iE < 0) {
            if (iArr == null) {
                return;
            }
            this.spannedItems.add(-(iE + 1), new SpannedItem(i10, iArr));
            return;
        }
        if (iArr == null) {
            this.spannedItems.remove(iE);
        } else {
            ((SpannedItem) this.spannedItems.get(iE)).setGaps(iArr);
        }
    }

    public final void setLane(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Negative lanes are not supported");
        }
        ensureValidIndex(i10);
        this.lanes[i10 - this.anchor] = i11 + 1;
    }

    public final int upperBound() {
        return this.anchor + this.lanes.length;
    }
}
