package androidx.compose.material3;

import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ModalBottomSheet_androidKt$ModalBottomSheetDialog$2$1 extends t implements s9.a {
    final /* synthetic */ ModalBottomSheetDialogWrapper $dialog;
    final /* synthetic */ LayoutDirection $layoutDirection;
    final /* synthetic */ s9.a $onDismissRequest;
    final /* synthetic */ ModalBottomSheetProperties $properties;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheet_androidKt$ModalBottomSheetDialog$2$1(ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper, s9.a aVar, ModalBottomSheetProperties modalBottomSheetProperties, LayoutDirection layoutDirection) {
        super(0);
        this.$dialog = modalBottomSheetDialogWrapper;
        this.$onDismissRequest = aVar;
        this.$properties = modalBottomSheetProperties;
        this.$layoutDirection = layoutDirection;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m2003invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m2003invoke() {
        this.$dialog.updateParameters(this.$onDismissRequest, this.$properties, this.$layoutDirection);
    }
}
