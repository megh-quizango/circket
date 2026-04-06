package androidx.compose.material3;

import androidx.compose.foundation.ScrollState;
import androidx.compose.ui.unit.Density;
import e9.m0;
import ea.c0;
import ea.f0;
import java.util.List;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ScrollableTabData {
    private final c0 coroutineScope;
    private final ScrollState scrollState;
    private Integer selectedTab;

    public ScrollableTabData(ScrollState scrollState, c0 c0Var) {
        this.scrollState = scrollState;
        this.coroutineScope = c0Var;
    }

    private final int calculateTabOffset(TabPosition tabPosition, Density density, int i10, List<TabPosition> list) {
        int iMo368roundToPx0680j_4 = density.mo368roundToPx0680j_4(((TabPosition) m0.H(list)).m2348getRightD9Ej5fM()) + i10;
        int maxValue = iMo368roundToPx0680j_4 - this.scrollState.getMaxValue();
        int iMo368roundToPx0680j_42 = density.mo368roundToPx0680j_4(tabPosition.m2347getLeftD9Ej5fM()) - ((maxValue / 2) - (density.mo368roundToPx0680j_4(tabPosition.m2349getWidthD9Ej5fM()) / 2));
        int i11 = iMo368roundToPx0680j_4 - maxValue;
        if (i11 < 0) {
            i11 = 0;
        }
        return h.c(iMo368roundToPx0680j_42, 0, i11);
    }

    public final void onLaidOut(Density density, int i10, List<TabPosition> list, int i11) {
        int iCalculateTabOffset;
        Integer num = this.selectedTab;
        if (num != null && num.intValue() == i11) {
            return;
        }
        this.selectedTab = Integer.valueOf(i11);
        TabPosition tabPosition = (TabPosition) m0.D(list, i11);
        if (tabPosition == null || this.scrollState.getValue() == (iCalculateTabOffset = calculateTabOffset(tabPosition, density, i10, list))) {
            return;
        }
        f0.J(this.coroutineScope, null, new ScrollableTabData$onLaidOut$1$1(this, iCalculateTabOffset, null), 3);
    }
}
