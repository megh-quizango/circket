package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import e9.m0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridDslKt$rememberRowHeightSums$1$1 extends t implements e {
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ GridCells $rows;
    final /* synthetic */ Arrangement.Vertical $verticalArrangement;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyGridDslKt$rememberRowHeightSums$1$1(PaddingValues paddingValues, GridCells gridCells, Arrangement.Vertical vertical) {
        super(2);
        this.$contentPadding = paddingValues;
        this.$rows = gridCells;
        this.$verticalArrangement = vertical;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m826invoke0kLqBqw((Density) obj, ((Constraints) obj2).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
    public final LazyGridSlots m826invoke0kLqBqw(Density density, long j10) {
        if (Constraints.m6791getMaxHeightimpl(j10) == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.");
        }
        int iM6791getMaxHeightimpl = Constraints.m6791getMaxHeightimpl(j10) - density.mo368roundToPx0680j_4(Dp.m6839constructorimpl(this.$contentPadding.mo643calculateBottomPaddingD9Ej5fM() + this.$contentPadding.mo646calculateTopPaddingD9Ej5fM()));
        GridCells gridCells = this.$rows;
        Arrangement.Vertical vertical = this.$verticalArrangement;
        int[] iArrR = m0.R(gridCells.calculateCrossAxisCellSizes(density, iM6791getMaxHeightimpl, density.mo368roundToPx0680j_4(vertical.mo579getSpacingD9Ej5fM())));
        int[] iArr = new int[iArrR.length];
        vertical.arrange(density, iM6791getMaxHeightimpl, iArrR, iArr);
        return new LazyGridSlots(iArrR, iArr);
    }
}
