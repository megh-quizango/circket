package androidx.compose.material3;

import androidx.compose.material3.TabRowDefaults;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TabRowDefaults$tabIndicatorOffset$2$1$1 extends t implements s9.c {
    final /* synthetic */ State<Dp> $indicatorOffset$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowDefaults$tabIndicatorOffset$2$1$1(State<Dp> state) {
        super(1);
        this.$indicatorOffset$delegate = state;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return IntOffset.m6958boximpl(m2354invokeBjo55l4((Density) obj));
    }

    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
    public final long m2354invokeBjo55l4(Density density) {
        return IntOffsetKt.IntOffset(density.mo368roundToPx0680j_4(TabRowDefaults.AnonymousClass2.invoke$lambda$1(this.$indicatorOffset$delegate)), 0);
    }
}
