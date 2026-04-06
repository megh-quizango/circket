package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import d9.r0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$1 extends t implements s9.c {
    final /* synthetic */ h0 $draggingStart;
    final /* synthetic */ RangeSliderState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$rangeSliderPressDragModifier$1$1$1$finishInteraction$success$1(RangeSliderState rangeSliderState, h0 h0Var) {
        super(1);
        this.$state = rangeSliderState;
        this.$draggingStart = h0Var;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((PointerInputChange) obj);
        return r0.f1833a;
    }

    public final void invoke(PointerInputChange pointerInputChange) {
        float fM3888getXimpl = Offset.m3888getXimpl(PointerEventKt.positionChange(pointerInputChange));
        RangeSliderState rangeSliderState = this.$state;
        boolean z10 = this.$draggingStart.f2474j;
        if (rangeSliderState.isRtl$material3_release()) {
            fM3888getXimpl = -fM3888getXimpl;
        }
        rangeSliderState.onDrag$material3_release(z10, fM3888getXimpl);
    }
}
