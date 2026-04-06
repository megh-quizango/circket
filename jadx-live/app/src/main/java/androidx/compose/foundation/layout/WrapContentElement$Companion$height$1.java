package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class WrapContentElement$Companion$height$1 extends t implements e {
    final /* synthetic */ Alignment.Vertical $align;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapContentElement$Companion$height$1(Alignment.Vertical vertical) {
        super(2);
        this.$align = vertical;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return IntOffset.m6958boximpl(m792invoke5SAbXVA(((IntSize) obj).m7014unboximpl(), (LayoutDirection) obj2));
    }

    /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
    public final long m792invoke5SAbXVA(long j10, LayoutDirection layoutDirection) {
        return IntOffsetKt.IntOffset(0, this.$align.align(0, IntSize.m7009getHeightimpl(j10)));
    }
}
