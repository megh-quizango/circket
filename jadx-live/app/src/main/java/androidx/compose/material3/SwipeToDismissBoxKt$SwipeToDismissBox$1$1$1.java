package androidx.compose.material3;

import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.DraggableAnchorsConfig;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import d9.q;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1 extends t implements e {
    final /* synthetic */ boolean $enableDismissFromEndToStart;
    final /* synthetic */ boolean $enableDismissFromStartToEnd;
    final /* synthetic */ boolean $isRtl;
    final /* synthetic */ SwipeToDismissBoxState $state;

    /* JADX INFO: renamed from: androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        final /* synthetic */ boolean $enableDismissFromEndToStart;
        final /* synthetic */ boolean $enableDismissFromStartToEnd;
        final /* synthetic */ boolean $isRtl;
        final /* synthetic */ float $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z10, boolean z11, float f, boolean z12) {
            super(1);
            this.$enableDismissFromStartToEnd = z10;
            this.$isRtl = z11;
            this.$width = f;
            this.$enableDismissFromEndToStart = z12;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((DraggableAnchorsConfig<SwipeToDismissBoxValue>) obj);
            return r0.f1833a;
        }

        public final void invoke(DraggableAnchorsConfig<SwipeToDismissBoxValue> draggableAnchorsConfig) {
            draggableAnchorsConfig.at(SwipeToDismissBoxValue.Settled, 0.0f);
            if (this.$enableDismissFromStartToEnd) {
                draggableAnchorsConfig.at(SwipeToDismissBoxValue.StartToEnd, this.$isRtl ? -this.$width : this.$width);
            }
            if (this.$enableDismissFromEndToStart) {
                draggableAnchorsConfig.at(SwipeToDismissBoxValue.EndToStart, this.$isRtl ? this.$width : -this.$width);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1(SwipeToDismissBoxState swipeToDismissBoxState, boolean z10, boolean z11, boolean z12) {
        super(2);
        this.$state = swipeToDismissBoxState;
        this.$enableDismissFromStartToEnd = z10;
        this.$isRtl = z11;
        this.$enableDismissFromEndToStart = z12;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m2316invokeGpV2Q24(((IntSize) obj).m7014unboximpl(), ((Constraints) obj2).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-GpV2Q24, reason: not valid java name */
    public final q m2316invokeGpV2Q24(long j10, long j11) {
        return new q(AnchoredDraggableKt.DraggableAnchors(new AnonymousClass1(this.$enableDismissFromStartToEnd, this.$isRtl, IntSize.m7010getWidthimpl(j10), this.$enableDismissFromEndToStart)), this.$state.getTargetValue());
    }
}
