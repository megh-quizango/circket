package androidx.compose.material3;

import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import com.google.firebase.messaging.Constants;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class StartIconMeasurePolicy implements MeasurePolicy {
    private final s9.a animationProgress;
    private final float indicatorHorizontalPadding;
    private final float indicatorVerticalPadding;
    private final float startIconToLabelHorizontalPadding;

    public /* synthetic */ StartIconMeasurePolicy(s9.a aVar, float f, float f8, float f10, k kVar) {
        this(aVar, f, f8, f10);
    }

    public final s9.a getAnimationProgress() {
        return this.animationProgress;
    }

    /* JADX INFO: renamed from: getIndicatorHorizontalPadding-D9Ej5fM, reason: not valid java name */
    public final float m2296getIndicatorHorizontalPaddingD9Ej5fM() {
        return this.indicatorHorizontalPadding;
    }

    /* JADX INFO: renamed from: getIndicatorVerticalPadding-D9Ej5fM, reason: not valid java name */
    public final float m2297getIndicatorVerticalPaddingD9Ej5fM() {
        return this.indicatorVerticalPadding;
    }

    /* JADX INFO: renamed from: getStartIconToLabelHorizontalPadding-D9Ej5fM, reason: not valid java name */
    public final float m2298getStartIconToLabelHorizontalPaddingD9Ej5fM() {
        return this.startIconToLabelHorizontalPadding;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i10) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            IntrinsicMeasurable intrinsicMeasurable = list.get(i11);
            if (s.b(TextFieldImplKt.getLayoutId(intrinsicMeasurable), "icon")) {
                int iMaxIntrinsicHeight = intrinsicMeasurable.maxIntrinsicHeight(i10);
                int size2 = list.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    IntrinsicMeasurable intrinsicMeasurable2 = list.get(i12);
                    if (s.b(TextFieldImplKt.getLayoutId(intrinsicMeasurable2), Constants.ScionAnalytics.PARAM_LABEL)) {
                        return Math.max(iMaxIntrinsicHeight, intrinsicMeasurable2.maxIntrinsicHeight(i10)) + intrinsicMeasureScope.mo368roundToPx0680j_4(Dp.m6839constructorimpl(this.indicatorVerticalPadding * 2));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i10) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            IntrinsicMeasurable intrinsicMeasurable = list.get(i11);
            if (s.b(TextFieldImplKt.getLayoutId(intrinsicMeasurable), "icon")) {
                int iMaxIntrinsicWidth = intrinsicMeasurable.maxIntrinsicWidth(i10);
                int size2 = list.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    IntrinsicMeasurable intrinsicMeasurable2 = list.get(i12);
                    if (s.b(TextFieldImplKt.getLayoutId(intrinsicMeasurable2), Constants.ScionAnalytics.PARAM_LABEL)) {
                        return iMaxIntrinsicWidth + intrinsicMeasurable2.maxIntrinsicWidth(i10) + intrinsicMeasureScope.mo368roundToPx0680j_4(Dp.m6839constructorimpl(Dp.m6839constructorimpl(this.indicatorHorizontalPadding * 2) + this.startIconToLabelHorizontalPadding));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo30measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j10) {
        MeasureScope measureScope2 = measureScope;
        float fFloatValue = ((Number) this.animationProgress.invoke()).floatValue();
        long jM6782copyZbe2FdA$default = Constraints.m6782copyZbe2FdA$default(j10, 0, 0, 0, 0, 10, null);
        float f = 2;
        long jM6811offsetNN6EwU = ConstraintsKt.m6811offsetNN6EwU(jM6782copyZbe2FdA$default, -measureScope2.mo368roundToPx0680j_4(Dp.m6839constructorimpl(this.indicatorHorizontalPadding * f)), -measureScope2.mo368roundToPx0680j_4(Dp.m6839constructorimpl(this.indicatorVerticalPadding * f)));
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            Measurable measurable = list.get(i10);
            if (s.b(LayoutIdKt.getLayoutId(measurable), "icon")) {
                Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(jM6811offsetNN6EwU);
                int size2 = list.size();
                int i11 = 0;
                while (i11 < size2) {
                    Measurable measurable2 = list.get(i11);
                    if (s.b(LayoutIdKt.getLayoutId(measurable2), Constants.ScionAnalytics.PARAM_LABEL)) {
                        Placeable placeableMo5543measureBRTryo02 = measurable2.mo5543measureBRTryo0(ConstraintsKt.m6812offsetNN6EwU$default(jM6811offsetNN6EwU, -(measureScope2.mo368roundToPx0680j_4(this.startIconToLabelHorizontalPadding) + placeableMo5543measureBRTryo0.getWidth()), 0, 2, null));
                        int iMo368roundToPx0680j_4 = measureScope2.mo368roundToPx0680j_4(Dp.m6839constructorimpl(Dp.m6839constructorimpl(this.indicatorHorizontalPadding * f) + this.startIconToLabelHorizontalPadding)) + placeableMo5543measureBRTryo02.getWidth() + placeableMo5543measureBRTryo0.getWidth();
                        int iMo368roundToPx0680j_42 = measureScope2.mo368roundToPx0680j_4(Dp.m6839constructorimpl(this.indicatorVerticalPadding * f)) + Math.max(placeableMo5543measureBRTryo0.getHeight(), placeableMo5543measureBRTryo02.getHeight());
                        int iB = u9.c.b(iMo368roundToPx0680j_4 * fFloatValue);
                        int size3 = list.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            Measurable measurable3 = list.get(i12);
                            if (s.b(LayoutIdKt.getLayoutId(measurable3), "indicatorRipple")) {
                                Placeable placeableMo5543measureBRTryo03 = measurable3.mo5543measureBRTryo0(ConstraintsKt.m6807constrainN9IONVI(jM6782copyZbe2FdA$default, Constraints.Companion.m6802fixedJhjzzOo(iMo368roundToPx0680j_4, iMo368roundToPx0680j_42)));
                                int size4 = list.size();
                                int i13 = 0;
                                while (i13 < size4) {
                                    Measurable measurable4 = list.get(i13);
                                    if (s.b(LayoutIdKt.getLayoutId(measurable4), "indicator")) {
                                        return NavigationItemKt.m2076placeLabelAndStartIconnru01g4(measureScope2, placeableMo5543measureBRTryo02, placeableMo5543measureBRTryo0, placeableMo5543measureBRTryo03, measurable4.mo5543measureBRTryo0(ConstraintsKt.m6807constrainN9IONVI(jM6782copyZbe2FdA$default, Constraints.Companion.m6802fixedJhjzzOo(iB, iMo368roundToPx0680j_42))), j10, this.startIconToLabelHorizontalPadding);
                                    }
                                    i13++;
                                    placeableMo5543measureBRTryo02 = placeableMo5543measureBRTryo02;
                                    placeableMo5543measureBRTryo0 = placeableMo5543measureBRTryo0;
                                    measureScope2 = measureScope;
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            i12++;
                            placeableMo5543measureBRTryo0 = placeableMo5543measureBRTryo0;
                            measureScope2 = measureScope;
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    i11++;
                    measureScope2 = measureScope;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i10++;
            measureScope2 = measureScope;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private StartIconMeasurePolicy(s9.a aVar, float f, float f8, float f10) {
        this.animationProgress = aVar;
        this.indicatorHorizontalPadding = f;
        this.indicatorVerticalPadding = f8;
        this.startIconToLabelHorizontalPadding = f10;
    }
}
