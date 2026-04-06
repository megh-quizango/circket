package androidx.compose.material3.carousel;

import androidx.compose.ui.unit.Density;
import d9.r0;
import e9.a0;
import kotlin.jvm.internal.t;
import s9.c;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class KeylinesKt {

    /* JADX INFO: renamed from: androidx.compose.material3.carousel.KeylinesKt$createLeftAlignedKeylineList$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ Arrangement $arrangement;
        final /* synthetic */ float $leftAnchorSize;
        final /* synthetic */ float $rightAnchorSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(float f, Arrangement arrangement, float f8) {
            super(1);
            this.$leftAnchorSize = f;
            this.$arrangement = arrangement;
            this.$rightAnchorSize = f8;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((KeylineListScope) obj);
            return r0.f1833a;
        }

        public final void invoke(KeylineListScope keylineListScope) {
            keylineListScope.add(this.$leftAnchorSize, true);
            int largeCount = this.$arrangement.getLargeCount();
            Arrangement arrangement = this.$arrangement;
            for (int i10 = 0; i10 < largeCount; i10++) {
                KeylineListScope.add$default(keylineListScope, arrangement.getLargeSize(), false, 2, null);
            }
            int mediumCount = this.$arrangement.getMediumCount();
            Arrangement arrangement2 = this.$arrangement;
            for (int i11 = 0; i11 < mediumCount; i11++) {
                KeylineListScope.add$default(keylineListScope, arrangement2.getMediumSize(), false, 2, null);
            }
            int smallCount = this.$arrangement.getSmallCount();
            Arrangement arrangement3 = this.$arrangement;
            for (int i12 = 0; i12 < smallCount; i12++) {
                KeylineListScope.add$default(keylineListScope, arrangement3.getSmallSize(), false, 2, null);
            }
            keylineListScope.add(this.$rightAnchorSize, true);
        }
    }

    private static final float calculateMediumChildSize(float f, float f8, float f10) {
        float fMax = Math.max(1.5f * f10, f);
        float f11 = f8 * 0.85f;
        return fMax > f11 ? Math.max(f11, f10 * 1.2f) : fMax;
    }

    public static final KeylineList createLeftAlignedKeylineList(float f, float f8, float f10, float f11, Arrangement arrangement) {
        return KeylineListKt.m2654keylineListOfWNYm7Xg(f, f8, CarouselAlignment.Companion.m2645getStartNUL3oTo(), new AnonymousClass1(f10, arrangement, f11));
    }

    public static final KeylineList multiBrowseKeylineList(Density density, float f, float f8, float f10, int i10, float f11, float f12) {
        float f13;
        if (f == 0.0f || f8 == 0.0f) {
            return KeylineListKt.emptyKeylineList();
        }
        int[] iArr = {1};
        int[] iArr2 = {1, 0};
        float fMin = Math.min(f8, f);
        float fB = h.b(fMin / 3.0f, f11, f12);
        float f14 = (fMin + fB) / 2.0f;
        if (f < 2 * f11) {
            iArr = new int[]{0};
        }
        int[] iArr3 = iArr;
        int iCeil = (int) Math.ceil(f / fMin);
        int iMax = (iCeil - Math.max(1, (int) Math.floor(((f - (a0.H(iArr2) * f14)) - (a0.H(iArr3) * f12)) / fMin))) + 1;
        int[] iArr4 = new int[iMax];
        for (int i11 = 0; i11 < iMax; i11++) {
            iArr4[i11] = iCeil - i11;
        }
        float fMo374toPx0680j_4 = density.mo374toPx0680j_4(CarouselDefaults.INSTANCE.m2646getAnchorSizeD9Ej5fM$material3_release());
        Arrangement arrangementFindLowestCostArrangement = Arrangement.Companion.findLowestCostArrangement(f, f10, fB, f11, f12, iArr3, f14, iArr2, fMin, iArr4);
        if (arrangementFindLowestCostArrangement == null || arrangementFindLowestCostArrangement.itemCount() <= i10) {
            f13 = f;
        } else {
            int smallCount = arrangementFindLowestCostArrangement.getSmallCount();
            int mediumCount = arrangementFindLowestCostArrangement.getMediumCount();
            for (int iItemCount = arrangementFindLowestCostArrangement.itemCount() - i10; iItemCount > 0; iItemCount--) {
                if (smallCount > 0) {
                    smallCount--;
                } else if (mediumCount > 1) {
                    mediumCount--;
                }
            }
            f13 = f;
            arrangementFindLowestCostArrangement = Arrangement.Companion.findLowestCostArrangement(f13, f10, fB, f11, f12, new int[]{smallCount}, f14, new int[]{mediumCount}, fMin, iArr4);
        }
        return arrangementFindLowestCostArrangement == null ? KeylineListKt.emptyKeylineList() : createLeftAlignedKeylineList(f13, f10, fMo374toPx0680j_4, fMo374toPx0680j_4, arrangementFindLowestCostArrangement);
    }

    public static /* synthetic */ KeylineList multiBrowseKeylineList$default(Density density, float f, float f8, float f10, int i10, float f11, float f12, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            f11 = density.mo374toPx0680j_4(CarouselDefaults.INSTANCE.m2648getMinSmallItemSizeD9Ej5fM$material3_release());
        }
        float f13 = f11;
        if ((i11 & 64) != 0) {
            f12 = density.mo374toPx0680j_4(CarouselDefaults.INSTANCE.m2647getMaxSmallItemSizeD9Ej5fM$material3_release());
        }
        return multiBrowseKeylineList(density, f, f8, f10, i10, f13, f12);
    }

    public static final KeylineList uncontainedKeylineList(Density density, float f, float f8, float f10) {
        if (f == 0.0f || f8 == 0.0f) {
            return KeylineListKt.emptyKeylineList();
        }
        float fMin = Math.min(f8 + f10, f);
        int iMax = Math.max(1, (int) Math.floor(f / fMin));
        float f11 = f - (iMax * fMin);
        int i10 = f11 <= 0.0f ? 0 : 1;
        float fMo374toPx0680j_4 = density.mo374toPx0680j_4(CarouselDefaults.INSTANCE.m2646getAnchorSizeD9Ej5fM$material3_release());
        float fCalculateMediumChildSize = calculateMediumChildSize(fMo374toPx0680j_4, fMin, f11);
        return createLeftAlignedKeylineList(f, f10, Math.max(Math.min(fMo374toPx0680j_4, f8), fCalculateMediumChildSize * 0.5f), fMo374toPx0680j_4, new Arrangement(0, 0.0f, 0, fCalculateMediumChildSize, i10, fMin, iMax));
    }
}
