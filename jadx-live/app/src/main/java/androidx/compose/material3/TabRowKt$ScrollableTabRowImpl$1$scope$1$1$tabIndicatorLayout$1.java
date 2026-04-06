package androidx.compose.material3;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import kotlin.jvm.internal.t;
import s9.f;
import s9.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TabRowKt$ScrollableTabRowImpl$1$scope$1$1$tabIndicatorLayout$1 extends t implements f {
    final /* synthetic */ g $measure;
    final /* synthetic */ TabRowKt$ScrollableTabRowImpl$1$scope$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabRowKt$ScrollableTabRowImpl$1$scope$1$1$tabIndicatorLayout$1(g gVar, TabRowKt$ScrollableTabRowImpl$1$scope$1$1 tabRowKt$ScrollableTabRowImpl$1$scope$1$1) {
        super(3);
        this.$measure = gVar;
        this.this$0 = tabRowKt$ScrollableTabRowImpl$1$scope$1$1;
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m2369invoke3p2s80s((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
    public final MeasureResult m2369invoke3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        return (MeasureResult) this.$measure.invoke(measureScope, measurable, Constraints.m6779boximpl(j10), this.this$0.getTabPositions().getValue());
    }
}
