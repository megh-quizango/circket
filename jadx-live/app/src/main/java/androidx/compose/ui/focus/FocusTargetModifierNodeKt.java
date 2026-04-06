package androidx.compose.ui.focus;

import d9.e;
import d9.r0;
import kotlin.jvm.internal.p;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FocusTargetModifierNodeKt {

    /* JADX INFO: renamed from: androidx.compose.ui.focus.FocusTargetModifierNodeKt$FocusTargetModifierNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class AnonymousClass1 extends p implements c {
        public AnonymousClass1(Object obj) {
            super(1, obj, InvalidateSemantics.class, "onDispatchEventsCompleted", "onDispatchEventsCompleted(Landroidx/compose/ui/focus/FocusTargetNode;)V", 0);
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((FocusTargetNode) obj);
            return r0.f1833a;
        }

        public final void invoke(FocusTargetNode focusTargetNode) {
            ((InvalidateSemantics) this.receiver).onDispatchEventsCompleted(focusTargetNode);
        }
    }

    @e
    public static final /* synthetic */ FocusTargetModifierNode FocusTargetModifierNode() {
        return new FocusTargetNode(0, null, new AnonymousClass1(InvalidateSemantics.INSTANCE), 3, null);
    }

    /* JADX INFO: renamed from: FocusTargetModifierNode-PYyLHbc, reason: not valid java name */
    public static final FocusTargetModifierNode m3799FocusTargetModifierNodePYyLHbc(int i10, s9.e eVar) {
        return new FocusTargetNode(i10, eVar, null, 4, null);
    }

    /* JADX INFO: renamed from: FocusTargetModifierNode-PYyLHbc$default, reason: not valid java name */
    public static /* synthetic */ FocusTargetModifierNode m3800FocusTargetModifierNodePYyLHbc$default(int i10, s9.e eVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = Focusability.Companion.m3822getAlwaysLCbbffg();
        }
        if ((i11 & 2) != 0) {
            eVar = null;
        }
        return m3799FocusTargetModifierNodePYyLHbc(i10, eVar);
    }
}
