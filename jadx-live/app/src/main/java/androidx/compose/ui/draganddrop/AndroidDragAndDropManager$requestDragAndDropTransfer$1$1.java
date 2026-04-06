package androidx.compose.ui.draganddrop;

import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidDragAndDropManager$requestDragAndDropTransfer$1$1 extends t implements a {
    final /* synthetic */ h0 $isTransferStarted;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDragAndDropManager$requestDragAndDropTransfer$1$1(h0 h0Var) {
        super(0);
        this.$isTransferStarted = h0Var;
    }

    @Override // s9.a
    public final Boolean invoke() {
        return Boolean.valueOf(this.$isTransferStarted.f2474j);
    }
}
