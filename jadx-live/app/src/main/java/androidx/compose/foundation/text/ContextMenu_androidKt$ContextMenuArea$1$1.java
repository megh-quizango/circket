package androidx.compose.foundation.text;

import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.contextmenu.ContextMenuState_androidKt;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ContextMenu_androidKt$ContextMenuArea$1$1 extends t implements s9.a {
    final /* synthetic */ ContextMenuState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextMenu_androidKt$ContextMenuArea$1$1(ContextMenuState contextMenuState) {
        super(0);
        this.$state = contextMenuState;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1009invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1009invoke() {
        ContextMenuState_androidKt.close(this.$state);
    }
}
