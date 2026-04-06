package androidx.compose.material3.carousel;

import a5.a;
import androidx.compose.material3.carousel.CarouselAlignment;
import e9.d0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class KeylineListScopeImpl implements KeylineListScope {
    private float focalItemSize;
    private float pivotOffset;
    private int firstFocalIndex = -1;
    private int pivotIndex = -1;
    private final List<TmpKeyline> tmpKeylines = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class TmpKeyline {
        private final boolean isAnchor;
        private final float size;

        public TmpKeyline(float f, boolean z10) {
            this.size = f;
            this.isAnchor = z10;
        }

        public static /* synthetic */ TmpKeyline copy$default(TmpKeyline tmpKeyline, float f, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f = tmpKeyline.size;
            }
            if ((i10 & 2) != 0) {
                z10 = tmpKeyline.isAnchor;
            }
            return tmpKeyline.copy(f, z10);
        }

        public final float component1() {
            return this.size;
        }

        public final boolean component2() {
            return this.isAnchor;
        }

        public final TmpKeyline copy(float f, boolean z10) {
            return new TmpKeyline(f, z10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TmpKeyline)) {
                return false;
            }
            TmpKeyline tmpKeyline = (TmpKeyline) obj;
            return Float.compare(this.size, tmpKeyline.size) == 0 && this.isAnchor == tmpKeyline.isAnchor;
        }

        public final float getSize() {
            return this.size;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isAnchor) + (Float.hashCode(this.size) * 31);
        }

        public final boolean isAnchor() {
            return this.isAnchor;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("TmpKeyline(size=");
            sb.append(this.size);
            sb.append(", isAnchor=");
            return a.n(sb, this.isAnchor, ')');
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<androidx.compose.material3.carousel.Keyline> createKeylinesWithPivot(int r28, float r29, int r30, int r31, float r32, float r33, float r34, java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline> r35) {
        /*
            Method dump skipped, instruction units count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.carousel.KeylineListScopeImpl.createKeylinesWithPivot(int, float, int, int, float, float, float, java.util.List):java.util.List");
    }

    private final int findLastFocalIndex() {
        int i10 = this.firstFocalIndex;
        while (i10 < d0.h(this.tmpKeylines)) {
            int i11 = i10 + 1;
            if (this.tmpKeylines.get(i11).getSize() != this.focalItemSize) {
                break;
            }
            i10 = i11;
        }
        return i10;
    }

    private final boolean isCutoffLeft(float f, float f8) {
        float f10 = f / 2;
        return f8 - f10 < 0.0f && f8 + f10 > 0.0f;
    }

    private final boolean isCutoffRight(float f, float f8, float f10) {
        float f11 = f / 2;
        return f8 - f11 < f10 && f8 + f11 > f10;
    }

    @Override // androidx.compose.material3.carousel.KeylineListScope
    public void add(float f, boolean z10) {
        this.tmpKeylines.add(new TmpKeyline(f, z10));
        if (f > this.focalItemSize) {
            this.firstFocalIndex = d0.h(this.tmpKeylines);
            this.focalItemSize = f;
        }
    }

    /* JADX INFO: renamed from: createWithAlignment-waks0t8, reason: not valid java name */
    public final KeylineList m2655createWithAlignmentwaks0t8(float f, float f8, int i10) {
        float f10;
        int iFindLastFocalIndex = findLastFocalIndex();
        int i11 = this.firstFocalIndex;
        int i12 = iFindLastFocalIndex - i11;
        this.pivotIndex = i11;
        CarouselAlignment.Companion companion = CarouselAlignment.Companion;
        if (CarouselAlignment.m2639equalsimpl0(i10, companion.m2643getCenterNUL3oTo())) {
            float f11 = 0.0f;
            if (f8 != 0.0f) {
                int i13 = i12 % 2;
                if (i13 + ((((i13 ^ 2) & ((-i13) | i13)) >> 31) & 2) != 0) {
                    f11 = f8 / 2.0f;
                }
            }
            float f12 = 2;
            f10 = ((f / f12) - ((this.focalItemSize / f12) * i12)) - f11;
        } else {
            f10 = CarouselAlignment.m2639equalsimpl0(i10, companion.m2644getEndNUL3oTo()) ? f - (this.focalItemSize / 2) : this.focalItemSize / 2;
        }
        this.pivotOffset = f10;
        return new KeylineList(createKeylinesWithPivot(this.pivotIndex, f10, this.firstFocalIndex, iFindLastFocalIndex, this.focalItemSize, f, f8, this.tmpKeylines));
    }

    public final KeylineList createWithPivot(float f, float f8, int i10, float f10) {
        return new KeylineList(createKeylinesWithPivot(i10, f10, this.firstFocalIndex, findLastFocalIndex(), this.focalItemSize, f, f8, this.tmpKeylines));
    }
}
