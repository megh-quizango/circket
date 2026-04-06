package androidx.compose.material3;

import androidx.compose.material3.internal.MenuPosition;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import d9.r0;
import e9.d0;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public final class ExposedDropdownMenuPositionProvider implements PopupPositionProvider {
    public static final int $stable = 0;
    private final MenuPosition.Vertical bottomToAnchorTop;
    private final MenuPosition.Vertical bottomToWindowBottom;
    private final Density density;
    private final MenuPosition.Horizontal endToAnchorEnd;
    private final State<r0> keyboardSignalState;
    private final MenuPosition.Horizontal leftToWindowLeft;
    private final e onPositionCalculated;
    private final MenuPosition.Horizontal rightToWindowRight;
    private final MenuPosition.Horizontal startToAnchorStart;
    private final MenuPosition.Vertical topToAnchorBottom;
    private final MenuPosition.Vertical topToWindowTop;
    private final int topWindowInsets;
    private final int verticalMargin;

    /* JADX INFO: renamed from: androidx.compose.material3.ExposedDropdownMenuPositionProvider$2, reason: invalid class name */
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

    public ExposedDropdownMenuPositionProvider(Density density, int i10, State<r0> state, int i11, e eVar) {
        this.density = density;
        this.topWindowInsets = i10;
        this.keyboardSignalState = state;
        this.verticalMargin = i11;
        this.onPositionCalculated = eVar;
        MenuPosition menuPosition = MenuPosition.INSTANCE;
        this.startToAnchorStart = MenuPosition.startToAnchorStart$default(menuPosition, 0, 1, null);
        this.endToAnchorEnd = MenuPosition.endToAnchorEnd$default(menuPosition, 0, 1, null);
        this.leftToWindowLeft = MenuPosition.leftToWindowLeft$default(menuPosition, 0, 1, null);
        this.rightToWindowRight = MenuPosition.rightToWindowRight$default(menuPosition, 0, 1, null);
        this.topToAnchorBottom = MenuPosition.topToAnchorBottom$default(menuPosition, 0, 1, null);
        this.bottomToAnchorTop = MenuPosition.bottomToAnchorTop$default(menuPosition, 0, 1, null);
        this.topToWindowTop = menuPosition.topToWindowTop(i11);
        this.bottomToWindowBottom = menuPosition.bottomToWindowBottom(i11);
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo345calculatePositionllwVHH4(IntRect intRect, long j10, LayoutDirection layoutDirection, long j11) {
        int iMo2659position95KtPRI;
        State<r0> state = this.keyboardSignalState;
        if (state != null) {
            state.getValue();
        }
        long jIntSize = IntSizeKt.IntSize(IntSize.m7010getWidthimpl(j10), IntSize.m7009getHeightimpl(j10) + this.topWindowInsets);
        int i10 = 0;
        List listI = d0.i(this.startToAnchorStart, this.endToAnchorEnd, IntOffset.m6967getXimpl(intRect.m6991getCenternOccac()) < IntSize.m7010getWidthimpl(jIntSize) / 2 ? this.leftToWindowLeft : this.rightToWindowRight);
        int size = listI.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                iMo2659position95KtPRI = 0;
                break;
            }
            iMo2659position95KtPRI = ((MenuPosition.Horizontal) listI.get(i11)).mo2659position95KtPRI(intRect, jIntSize, IntSize.m7010getWidthimpl(j11), layoutDirection);
            if (i11 == d0.h(listI) || (iMo2659position95KtPRI >= 0 && IntSize.m7010getWidthimpl(j11) + iMo2659position95KtPRI <= IntSize.m7010getWidthimpl(jIntSize))) {
                break;
            }
            i11++;
        }
        List listI2 = d0.i(this.topToAnchorBottom, this.bottomToAnchorTop, IntOffset.m6968getYimpl(intRect.m6991getCenternOccac()) < IntSize.m7009getHeightimpl(jIntSize) / 2 ? this.topToWindowTop : this.bottomToWindowBottom);
        int size2 = listI2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            int iMo2660positionJVtK1S4 = ((MenuPosition.Vertical) listI2.get(i12)).mo2660positionJVtK1S4(intRect, jIntSize, IntSize.m7009getHeightimpl(j11));
            if (i12 == d0.h(listI2) || (iMo2660positionJVtK1S4 >= 0 && IntSize.m7009getHeightimpl(j11) + iMo2660positionJVtK1S4 <= IntSize.m7009getHeightimpl(jIntSize))) {
                i10 = iMo2660positionJVtK1S4;
                break;
            }
        }
        long jIntOffset = IntOffsetKt.IntOffset(iMo2659position95KtPRI, i10);
        this.onPositionCalculated.invoke(intRect, IntRectKt.m7000IntRectVbeCjmY(jIntOffset, j11));
        return jIntOffset;
    }

    public final Density getDensity() {
        return this.density;
    }

    public final State<r0> getKeyboardSignalState() {
        return this.keyboardSignalState;
    }

    public final e getOnPositionCalculated() {
        return this.onPositionCalculated;
    }

    public final int getTopWindowInsets() {
        return this.topWindowInsets;
    }

    public final int getVerticalMargin() {
        return this.verticalMargin;
    }

    public /* synthetic */ ExposedDropdownMenuPositionProvider(Density density, int i10, State state, int i11, e eVar, int i12, k kVar) {
        this(density, i10, (i12 & 4) != 0 ? null : state, (i12 & 8) != 0 ? density.mo368roundToPx0680j_4(MenuKt.getMenuVerticalMargin()) : i11, (i12 & 16) != 0 ? AnonymousClass2.INSTANCE : eVar);
    }
}
