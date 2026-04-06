package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSelectionState$TextFieldTextDragObserver$onDrag$1 extends t implements a {
    final /* synthetic */ long $currentDragPosition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionState$TextFieldTextDragObserver$onDrag$1(long j10) {
        super(0);
        this.$currentDragPosition = j10;
    }

    @Override // s9.a
    public final String invoke() {
        return "Touch.onDrag at " + ((Object) Offset.m3896toStringimpl(this.$currentDragPosition));
    }
}
