package androidx.compose.ui.platform;

import androidx.compose.ui.Modifier;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class InspectableValueKt {
    private static final s9.c NoInspectorInfo = InspectableValueKt$NoInspectorInfo$1.INSTANCE;
    private static boolean isDebugInspectorInfoEnabled;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.InspectableValueKt$debugInspectorInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        final /* synthetic */ s9.c $definitions;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(s9.c cVar) {
            super(1);
            this.$definitions = cVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InspectorInfo) obj);
            return r0.f1833a;
        }

        public final void invoke(InspectorInfo inspectorInfo) {
            this.$definitions.invoke(inspectorInfo);
        }
    }

    public static final s9.c debugInspectorInfo(s9.c cVar) {
        return isDebugInspectorInfoEnabled() ? new AnonymousClass1(cVar) : getNoInspectorInfo();
    }

    public static final s9.c getNoInspectorInfo() {
        return NoInspectorInfo;
    }

    @d9.e
    public static final Modifier inspectable(Modifier modifier, s9.c cVar, s9.c cVar2) {
        return inspectableWrapper(modifier, cVar, (Modifier) cVar2.invoke(Modifier.Companion));
    }

    public static final Modifier inspectableWrapper(Modifier modifier, s9.c cVar, Modifier modifier2) {
        InspectableModifier inspectableModifier = new InspectableModifier(cVar);
        return modifier.then(inspectableModifier).then(modifier2).then(inspectableModifier.getEnd());
    }

    public static final boolean isDebugInspectorInfoEnabled() {
        return isDebugInspectorInfoEnabled;
    }

    public static final void setDebugInspectorInfoEnabled(boolean z10) {
        isDebugInspectorInfoEnabled = z10;
    }
}
