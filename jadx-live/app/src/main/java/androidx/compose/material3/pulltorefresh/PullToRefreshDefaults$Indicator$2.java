package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PullToRefreshDefaults$Indicator$2 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $color;
    final /* synthetic */ long $containerColor;
    final /* synthetic */ boolean $isRefreshing;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ PullToRefreshState $state;
    final /* synthetic */ float $threshold;
    final /* synthetic */ PullToRefreshDefaults $tmp0_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PullToRefreshDefaults$Indicator$2(PullToRefreshDefaults pullToRefreshDefaults, PullToRefreshState pullToRefreshState, boolean z10, Modifier modifier, long j10, long j11, float f, int i10, int i11) {
        super(2);
        this.$tmp0_rcvr = pullToRefreshDefaults;
        this.$state = pullToRefreshState;
        this.$isRefreshing = z10;
        this.$modifier = modifier;
        this.$containerColor = j10;
        this.$color = j11;
        this.$threshold = f;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        this.$tmp0_rcvr.m2754Indicator2poqoh4(this.$state, this.$isRefreshing, this.$modifier, this.$containerColor, this.$color, this.$threshold, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
    }
}
