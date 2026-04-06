package androidx.compose.foundation.layout;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import d9.r0;
import java.util.List;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FlowMeasureLazyPolicy$measure$measurablesIterator$1 extends t implements e {
    final /* synthetic */ SubcomposeMeasureScope $this_measure;
    final /* synthetic */ FlowMeasureLazyPolicy this$0;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.FlowMeasureLazyPolicy$measure$measurablesIterator$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements e {
        final /* synthetic */ int $index;
        final /* synthetic */ FlowLineInfo $info;
        final /* synthetic */ FlowMeasureLazyPolicy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FlowMeasureLazyPolicy flowMeasureLazyPolicy, int i10, FlowLineInfo flowLineInfo) {
            super(2);
            this.this$0 = flowMeasureLazyPolicy;
            this.$index = i10;
            this.$info = flowLineInfo;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        @Composable
        public final void invoke(Composer composer, int i10) {
            if ((i10 & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-195060736, i10, -1, "androidx.compose.foundation.layout.FlowMeasureLazyPolicy.measure.<anonymous>.<anonymous> (ContextualFlowLayout.kt:452)");
            }
            this.this$0.getComposable.invoke(Integer.valueOf(this.$index), this.$info, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowMeasureLazyPolicy$measure$measurablesIterator$1(SubcomposeMeasureScope subcomposeMeasureScope, FlowMeasureLazyPolicy flowMeasureLazyPolicy) {
        super(2);
        this.$this_measure = subcomposeMeasureScope;
        this.this$0 = flowMeasureLazyPolicy;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), (FlowLineInfo) obj2);
    }

    public final List<Measurable> invoke(int i10, FlowLineInfo flowLineInfo) {
        return this.$this_measure.subcompose(Integer.valueOf(i10), ComposableLambdaKt.composableLambdaInstance(-195060736, true, new AnonymousClass1(this.this$0, i10, flowLineInfo)));
    }
}
