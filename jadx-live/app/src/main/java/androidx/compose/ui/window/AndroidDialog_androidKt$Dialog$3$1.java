package androidx.compose.ui.window;

import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidDialog_androidKt$Dialog$3$1 extends t implements s9.a {
    final /* synthetic */ DialogWrapper $dialog;
    final /* synthetic */ LayoutDirection $layoutDirection;
    final /* synthetic */ s9.a $onDismissRequest;
    final /* synthetic */ DialogProperties $properties;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDialog_androidKt$Dialog$3$1(DialogWrapper dialogWrapper, s9.a aVar, DialogProperties dialogProperties, LayoutDirection layoutDirection) {
        super(0);
        this.$dialog = dialogWrapper;
        this.$onDismissRequest = aVar;
        this.$properties = dialogProperties;
        this.$layoutDirection = layoutDirection;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m7099invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m7099invoke() {
        this.$dialog.updateParameters(this.$onDismissRequest, this.$properties, this.$layoutDirection);
    }
}
