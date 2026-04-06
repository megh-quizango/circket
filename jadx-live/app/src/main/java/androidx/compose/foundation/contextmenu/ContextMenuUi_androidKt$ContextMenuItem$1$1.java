package androidx.compose.foundation.contextmenu;

import d9.r0;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ContextMenuUi_androidKt$ContextMenuItem$1$1 extends t implements a {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ a $onClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContextMenuUi_androidKt$ContextMenuItem$1$1(boolean z10, a aVar) {
        super(0);
        this.$enabled = z10;
        this.$onClick = aVar;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m363invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m363invoke() {
        if (this.$enabled) {
            this.$onClick.invoke();
        }
    }
}
