package androidx.compose.ui.platform;

import androidx.compose.ui.draganddrop.DragAndDropTransferData;
import androidx.compose.ui.geometry.Size;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class AndroidComposeView$dragAndDropManager$1 extends kotlin.jvm.internal.p implements s9.f {
    public AndroidComposeView$dragAndDropManager$1(Object obj) {
        super(3, obj, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m5965invoke12SF9DM((DragAndDropTransferData) obj, ((Size) obj2).m3962unboximpl(), (s9.c) obj3);
    }

    /* JADX INFO: renamed from: invoke-12SF9DM, reason: not valid java name */
    public final Boolean m5965invoke12SF9DM(DragAndDropTransferData dragAndDropTransferData, long j10, s9.c cVar) {
        return Boolean.valueOf(((AndroidComposeView) this.receiver).m5963startDrag12SF9DM(dragAndDropTransferData, j10, cVar));
    }
}
