package androidx.compose.material3.internal;

import androidx.compose.material3.MenuKt;
import androidx.compose.material3.internal.MenuPosition;
import androidx.compose.runtime.Immutable;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import d9.r0;
import e9.d0;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class DropdownMenuPositionProvider implements PopupPositionProvider {
    public static final int $stable = 0;
    private final MenuPosition.Vertical bottomToAnchorTop;
    private final MenuPosition.Vertical bottomToWindowBottom;
    private final MenuPosition.Vertical centerToAnchorTop;
    private final long contentOffset;
    private final Density density;
    private final MenuPosition.Horizontal endToAnchorEnd;
    private final MenuPosition.Horizontal leftToWindowLeft;
    private final e onPositionCalculated;
    private final MenuPosition.Horizontal rightToWindowRight;
    private final MenuPosition.Horizontal startToAnchorStart;
    private final MenuPosition.Vertical topToAnchorBottom;
    private final MenuPosition.Vertical topToWindowTop;
    private final int verticalMargin;

    /* JADX INFO: renamed from: androidx.compose.material3.internal.DropdownMenuPositionProvider$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements e {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(2);
        }

        public final void invoke(IntRect intRect, IntRect intRect2) {
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((IntRect) obj, (IntRect) obj2);
            return r0.f1833a;
        }
    }

    public /* synthetic */ DropdownMenuPositionProvider(long j10, Density density, int i10, e eVar, k kVar) {
        this(j10, density, i10, eVar);
    }

    /* JADX INFO: renamed from: copy-uVxBXkw$default, reason: not valid java name */
    public static /* synthetic */ DropdownMenuPositionProvider m2667copyuVxBXkw$default(DropdownMenuPositionProvider dropdownMenuPositionProvider, long j10, Density density, int i10, e eVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = dropdownMenuPositionProvider.contentOffset;
        }
        long j11 = j10;
        if ((i11 & 2) != 0) {
            density = dropdownMenuPositionProvider.density;
        }
        Density density2 = density;
        if ((i11 & 4) != 0) {
            i10 = dropdownMenuPositionProvider.verticalMargin;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            eVar = dropdownMenuPositionProvider.onPositionCalculated;
        }
        return dropdownMenuPositionProvider.m2669copyuVxBXkw(j11, density2, i12, eVar);
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo345calculatePositionllwVHH4(IntRect intRect, long j10, LayoutDirection layoutDirection, long j11) {
        int iMo2659position95KtPRI;
        int i10 = 0;
        List listI = d0.i(this.startToAnchorStart, this.endToAnchorEnd, IntOffset.m6967getXimpl(intRect.m6991getCenternOccac()) < IntSize.m7010getWidthimpl(j10) / 2 ? this.leftToWindowLeft : this.rightToWindowRight);
        int size = listI.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                iMo2659position95KtPRI = 0;
                break;
            }
            iMo2659position95KtPRI = ((MenuPosition.Horizontal) listI.get(i11)).mo2659position95KtPRI(intRect, j10, IntSize.m7010getWidthimpl(j11), layoutDirection);
            if (i11 == d0.h(listI) || (iMo2659position95KtPRI >= 0 && IntSize.m7010getWidthimpl(j11) + iMo2659position95KtPRI <= IntSize.m7010getWidthimpl(j10))) {
                break;
            }
            i11++;
        }
        List listI2 = d0.i(this.topToAnchorBottom, this.bottomToAnchorTop, this.centerToAnchorTop, IntOffset.m6968getYimpl(intRect.m6991getCenternOccac()) < IntSize.m7009getHeightimpl(j10) / 2 ? this.topToWindowTop : this.bottomToWindowBottom);
        int size2 = listI2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            int iMo2660positionJVtK1S4 = ((MenuPosition.Vertical) listI2.get(i12)).mo2660positionJVtK1S4(intRect, j10, IntSize.m7009getHeightimpl(j11));
            if (i12 == d0.h(listI2) || (iMo2660positionJVtK1S4 >= this.verticalMargin && IntSize.m7009getHeightimpl(j11) + iMo2660positionJVtK1S4 <= IntSize.m7009getHeightimpl(j10) - this.verticalMargin)) {
                i10 = iMo2660positionJVtK1S4;
                break;
            }
        }
        long jIntOffset = IntOffsetKt.IntOffset(iMo2659position95KtPRI, i10);
        this.onPositionCalculated.invoke(intRect, IntRectKt.m7000IntRectVbeCjmY(jIntOffset, j11));
        return jIntOffset;
    }

    /* JADX INFO: renamed from: component1-RKDOV3M, reason: not valid java name */
    public final long m2668component1RKDOV3M() {
        return this.contentOffset;
    }

    public final Density component2() {
        return this.density;
    }

    public final int component3() {
        return this.verticalMargin;
    }

    public final e component4() {
        return this.onPositionCalculated;
    }

    /* JADX INFO: renamed from: copy-uVxBXkw, reason: not valid java name */
    public final DropdownMenuPositionProvider m2669copyuVxBXkw(long j10, Density density, int i10, e eVar) {
        return new DropdownMenuPositionProvider(j10, density, i10, eVar, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) obj;
        return DpOffset.m6899equalsimpl0(this.contentOffset, dropdownMenuPositionProvider.contentOffset) && s.b(this.density, dropdownMenuPositionProvider.density) && this.verticalMargin == dropdownMenuPositionProvider.verticalMargin && s.b(this.onPositionCalculated, dropdownMenuPositionProvider.onPositionCalculated);
    }

    /* JADX INFO: renamed from: getContentOffset-RKDOV3M, reason: not valid java name */
    public final long m2670getContentOffsetRKDOV3M() {
        return this.contentOffset;
    }

    public final Density getDensity() {
        return this.density;
    }

    public final e getOnPositionCalculated() {
        return this.onPositionCalculated;
    }

    public final int getVerticalMargin() {
        return this.verticalMargin;
    }

    public int hashCode() {
        return this.onPositionCalculated.hashCode() + androidx.compose.foundation.b.c(this.verticalMargin, (this.density.hashCode() + (DpOffset.m6904hashCodeimpl(this.contentOffset) * 31)) * 31, 31);
    }

    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) DpOffset.m6907toStringimpl(this.contentOffset)) + ", density=" + this.density + ", verticalMargin=" + this.verticalMargin + ", onPositionCalculated=" + this.onPositionCalculated + ')';
    }

    private DropdownMenuPositionProvider(long j10, Density density, int i10, e eVar) {
        this.contentOffset = j10;
        this.density = density;
        this.verticalMargin = i10;
        this.onPositionCalculated = eVar;
        int iMo368roundToPx0680j_4 = density.mo368roundToPx0680j_4(DpOffset.m6900getXD9Ej5fM(j10));
        MenuPosition menuPosition = MenuPosition.INSTANCE;
        this.startToAnchorStart = menuPosition.startToAnchorStart(iMo368roundToPx0680j_4);
        this.endToAnchorEnd = menuPosition.endToAnchorEnd(iMo368roundToPx0680j_4);
        this.leftToWindowLeft = menuPosition.leftToWindowLeft(0);
        this.rightToWindowRight = menuPosition.rightToWindowRight(0);
        int iMo368roundToPx0680j_42 = density.mo368roundToPx0680j_4(DpOffset.m6902getYD9Ej5fM(j10));
        this.topToAnchorBottom = menuPosition.topToAnchorBottom(iMo368roundToPx0680j_42);
        this.bottomToAnchorTop = menuPosition.bottomToAnchorTop(iMo368roundToPx0680j_42);
        this.centerToAnchorTop = menuPosition.centerToAnchorTop(iMo368roundToPx0680j_42);
        this.topToWindowTop = menuPosition.topToWindowTop(i10);
        this.bottomToWindowBottom = menuPosition.bottomToWindowBottom(i10);
    }

    public /* synthetic */ DropdownMenuPositionProvider(long j10, Density density, int i10, e eVar, int i11, k kVar) {
        this(j10, density, (i11 & 4) != 0 ? density.mo368roundToPx0680j_4(MenuKt.getMenuVerticalMargin()) : i10, (i11 & 8) != 0 ? AnonymousClass2.INSTANCE : eVar, null);
    }
}
