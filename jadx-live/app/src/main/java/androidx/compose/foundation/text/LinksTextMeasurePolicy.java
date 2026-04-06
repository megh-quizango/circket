package androidx.compose.foundation.text;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class LinksTextMeasurePolicy implements MeasurePolicy {
    private final s9.a shouldMeasureLinks;

    public LinksTextMeasurePolicy(s9.a aVar) {
        this.shouldMeasureLinks = aVar;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo30measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j10) {
        return MeasureScope.layout$default(measureScope, Constraints.m6792getMaxWidthimpl(j10), Constraints.m6791getMaxHeightimpl(j10), null, new LinksTextMeasurePolicy$measure$1(list, this), 4, null);
    }
}
