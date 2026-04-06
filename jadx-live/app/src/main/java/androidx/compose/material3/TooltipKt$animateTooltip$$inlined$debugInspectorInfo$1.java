package androidx.compose.material3;

import androidx.compose.animation.core.Transition;
import androidx.compose.ui.platform.InspectorInfo;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TooltipKt$animateTooltip$$inlined$debugInspectorInfo$1 extends t implements s9.c {
    final /* synthetic */ Transition $transition$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipKt$animateTooltip$$inlined$debugInspectorInfo$1(Transition transition) {
        super(1);
        this.$transition$inlined = transition;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((InspectorInfo) obj);
        return r0.f1833a;
    }

    public final void invoke(InspectorInfo inspectorInfo) {
        inspectorInfo.setName("animateTooltip");
        inspectorInfo.getProperties().set("transition", this.$transition$inlined);
    }
}
