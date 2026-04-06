package androidx.compose.foundation.text.selection;

import androidx.compose.ui.input.pointer.PointerInputChange;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SelectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$2 extends t implements c {
    final /* synthetic */ MouseSelectionObserver $observer;
    final /* synthetic */ SelectionAdjustment $selectionAdjustment;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$2(MouseSelectionObserver mouseSelectionObserver, SelectionAdjustment selectionAdjustment) {
        super(1);
        this.$observer = mouseSelectionObserver;
        this.$selectionAdjustment = selectionAdjustment;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((PointerInputChange) obj);
        return r0.f1833a;
    }

    public final void invoke(PointerInputChange pointerInputChange) {
        if (this.$observer.mo1300onDrag3MmeM6k(pointerInputChange.m5415getPositionF1C5BW0(), this.$selectionAdjustment)) {
            pointerInputChange.consume();
        }
    }
}
