package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import ba.a0;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.a;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class ContextMenuScope {
    public static final int $stable = 0;
    private final SnapshotStateList<f> composables = SnapshotStateKt.mutableStateListOf();

    /* JADX INFO: renamed from: androidx.compose.foundation.contextmenu.ContextMenuScope$item$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements f {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ e $label;
        final /* synthetic */ f $leadingIcon;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ a $onClick;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, boolean z10, Modifier modifier, f fVar, a aVar) {
            super(3);
            this.$label = eVar;
            this.$enabled = z10;
            this.$modifier = modifier;
            this.$leadingIcon = fVar;
            this.$onClick = aVar;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((ContextMenuColors) obj, (Composer) obj2, ((Number) obj3).intValue());
            return r0.f1833a;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void invoke(ContextMenuColors contextMenuColors, Composer composer, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= composer.changed(contextMenuColors) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(262103052, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.item.<anonymous> (ContextMenuUi.android.kt:275)");
            }
            String str = (String) this.$label.invoke(composer, 0);
            if (a0.C(str)) {
                throw new IllegalStateException("Label must not be blank");
            }
            ContextMenuUi_androidKt.ContextMenuItem(str, this.$enabled, contextMenuColors, this.$modifier, this.$leadingIcon, this.$onClick, composer, (i10 << 6) & 896, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    public static /* synthetic */ void item$default(ContextMenuScope contextMenuScope, e eVar, Modifier modifier, boolean z10, f fVar, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            modifier = Modifier.Companion;
        }
        Modifier modifier2 = modifier;
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            fVar = null;
        }
        contextMenuScope.item(eVar, modifier2, z11, fVar, aVar);
    }

    @Composable
    public final void Content$foundation_release(ContextMenuColors contextMenuColors, Composer composer, int i10) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1320309496);
        int i11 = (i10 & 6) == 0 ? (composerStartRestartGroup.changed(contextMenuColors) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= composerStartRestartGroup.changed(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1320309496, i11, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.Content (ContextMenuUi.android.kt:233)");
            }
            SnapshotStateList<f> snapshotStateList = this.composables;
            int size = snapshotStateList.size();
            for (int i12 = 0; i12 < size; i12++) {
                snapshotStateList.get(i12).invoke(contextMenuColors, composerStartRestartGroup, Integer.valueOf(i11 & 14));
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new ContextMenuScope$Content$2(this, contextMenuColors, i10));
        }
    }

    public final void clear$foundation_release() {
        this.composables.clear();
    }

    @ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    public final void item(e eVar, Modifier modifier, boolean z10, f fVar, a aVar) {
        this.composables.add(ComposableLambdaKt.composableLambdaInstance(262103052, true, new AnonymousClass1(eVar, z10, modifier, fVar, aVar)));
    }
}
