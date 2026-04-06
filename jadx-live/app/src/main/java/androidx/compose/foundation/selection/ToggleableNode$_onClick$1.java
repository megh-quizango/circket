package androidx.compose.foundation.selection;

import d9.r0;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ToggleableNode$_onClick$1 extends t implements a {
    final /* synthetic */ ToggleableNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleableNode$_onClick$1(ToggleableNode toggleableNode) {
        super(0);
        this.this$0 = toggleableNode;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m961invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m961invoke() {
        this.this$0.onValueChange.invoke(Boolean.valueOf(!this.this$0.value));
    }
}
