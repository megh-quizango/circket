package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.foundation.content.TransferableContent_androidKt;
import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt;
import androidx.compose.ui.platform.ClipEntry;
import androidx.compose.ui.platform.ClipMetadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldDecoratorModifierNode$dragAndDropNode$2 extends t implements s9.e {
    final /* synthetic */ TextFieldDecoratorModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldDecoratorModifierNode$dragAndDropNode$2(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode) {
        super(2);
        this.this$0 = textFieldDecoratorModifierNode;
    }

    @Override // s9.e
    public final Boolean invoke(ClipEntry clipEntry, ClipMetadata clipMetadata) {
        ClipEntry clipEntry2;
        this.this$0.emitDragExitEvent();
        this.this$0.getTextFieldSelectionState().clearHandleDragging();
        String plainText = TransferableContent_androidKt.readPlainText(clipEntry);
        ReceiveContentConfiguration receiveContentConfiguration = ReceiveContentConfigurationKt.getReceiveContentConfiguration(this.this$0);
        if (receiveContentConfiguration != null) {
            TransferableContent transferableContentOnReceive = receiveContentConfiguration.getReceiveContentListener().onReceive(new TransferableContent(clipEntry, clipMetadata, TransferableContent.Source.Companion.m337getDragAndDropkB6V9T0(), null, 8, null));
            plainText = (transferableContentOnReceive == null || (clipEntry2 = transferableContentOnReceive.getClipEntry()) == null) ? null : TransferableContent_androidKt.readPlainText(clipEntry2);
        }
        String str = plainText;
        if (str != null) {
            TransformedTextFieldState.replaceSelectedText$default(this.this$0.getTextFieldState(), str, false, null, 6, null);
        }
        return Boolean.TRUE;
    }
}
