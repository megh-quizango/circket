package androidx.activity.compose;

import androidx.activity.FullyDrawnReporter;
import androidx.activity.FullyDrawnReporterOwner;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ReportDrawnKt {
    @Composable
    public static final void ReportDrawn(Composer composer, final int i10) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1357012904);
        if (composerStartRestartGroup.shouldExecute(i10 != 0, i10 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1357012904, i10, -1, "androidx.activity.compose.ReportDrawn (ReportDrawn.kt:135)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new h(5);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ReportDrawnWhen((s9.a) objRememberedValue, composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new s9.e() { // from class: androidx.activity.compose.l
                @Override // s9.e
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return ReportDrawnKt.ReportDrawn$lambda$1(i10, (Composer) obj, iIntValue);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ReportDrawn$lambda$0$0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 ReportDrawn$lambda$1(int i10, Composer composer, int i11) {
        ReportDrawn(composer, RecomposeScopeImplKt.updateChangedFlags(i10 | 1));
        return r0.f1833a;
    }

    @Composable
    public static final void ReportDrawnAfter(final s9.c cVar, Composer composer, final int i10) {
        int i11;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        s9.e eVar;
        FullyDrawnReporter fullyDrawnReporter;
        Composer composerStartRestartGroup = composer.startRestartGroup(945311272);
        if ((i10 & 6) == 0) {
            i11 = (composerStartRestartGroup.changedInstance(cVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (composerStartRestartGroup.shouldExecute((i11 & 3) != 2, i11 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(945311272, i11, -1, "androidx.activity.compose.ReportDrawnAfter (ReportDrawn.kt:148)");
            }
            FullyDrawnReporterOwner current = LocalFullyDrawnReporterOwner.INSTANCE.getCurrent(composerStartRestartGroup, 6);
            if (current == null || (fullyDrawnReporter = current.getFullyDrawnReporter()) == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final int i12 = 0;
                    eVar = new s9.e() { // from class: androidx.activity.compose.m
                        @Override // s9.e
                        public final Object invoke(Object obj, Object obj2) {
                            int i13 = i12;
                            Composer composer2 = (Composer) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            switch (i13) {
                                case 0:
                                    return ReportDrawnKt.ReportDrawnAfter$lambda$0(cVar, i10, composer2, iIntValue);
                                default:
                                    return ReportDrawnKt.ReportDrawnAfter$lambda$2(cVar, i10, composer2, iIntValue);
                            }
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(eVar);
                }
                return;
            }
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(fullyDrawnReporter) | composerStartRestartGroup.changedInstance(cVar);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ReportDrawnKt$ReportDrawnAfter$1$1(fullyDrawnReporter, cVar, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(cVar, fullyDrawnReporter, (s9.e) objRememberedValue, composerStartRestartGroup, i11 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final int i13 = 1;
            eVar = new s9.e() { // from class: androidx.activity.compose.m
                @Override // s9.e
                public final Object invoke(Object obj, Object obj2) {
                    int i132 = i13;
                    Composer composer2 = (Composer) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    switch (i132) {
                        case 0:
                            return ReportDrawnKt.ReportDrawnAfter$lambda$0(cVar, i10, composer2, iIntValue);
                        default:
                            return ReportDrawnKt.ReportDrawnAfter$lambda$2(cVar, i10, composer2, iIntValue);
                    }
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 ReportDrawnAfter$lambda$0(s9.c cVar, int i10, Composer composer, int i11) {
        ReportDrawnAfter(cVar, composer, RecomposeScopeImplKt.updateChangedFlags(i10 | 1));
        return r0.f1833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 ReportDrawnAfter$lambda$2(s9.c cVar, int i10, Composer composer, int i11) {
        ReportDrawnAfter(cVar, composer, RecomposeScopeImplKt.updateChangedFlags(i10 | 1));
        return r0.f1833a;
    }

    @Composable
    public static final void ReportDrawnWhen(s9.a aVar, Composer composer, int i10) {
        int i11;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        k kVar;
        FullyDrawnReporter fullyDrawnReporter;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2047119994);
        if ((i10 & 6) == 0) {
            i11 = (composerStartRestartGroup.changedInstance(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (composerStartRestartGroup.shouldExecute((i11 & 3) != 2, i11 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2047119994, i11, -1, "androidx.activity.compose.ReportDrawnWhen (ReportDrawn.kt:116)");
            }
            FullyDrawnReporterOwner current = LocalFullyDrawnReporterOwner.INSTANCE.getCurrent(composerStartRestartGroup, 6);
            if (current == null || (fullyDrawnReporter = current.getFullyDrawnReporter()) == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    kVar = new k(aVar, i10, 0);
                    scopeUpdateScopeEndRestartGroup.updateScope(kVar);
                }
                return;
            }
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(fullyDrawnReporter) | ((i11 & 14) == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new e(2, fullyDrawnReporter, aVar);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.DisposableEffect(fullyDrawnReporter, aVar, (s9.c) objRememberedValue, composerStartRestartGroup, (i11 << 3) & 112);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            kVar = new k(aVar, i10, 1);
            scopeUpdateScopeEndRestartGroup.updateScope(kVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 ReportDrawnWhen$lambda$0(s9.a aVar, int i10, Composer composer, int i11) {
        ReportDrawnWhen(aVar, composer, RecomposeScopeImplKt.updateChangedFlags(i10 | 1));
        return r0.f1833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult ReportDrawnWhen$lambda$1$0(FullyDrawnReporter fullyDrawnReporter, s9.a aVar, DisposableEffectScope disposableEffectScope) {
        if (fullyDrawnReporter.isFullyDrawnReported()) {
            return new DisposableEffectResult() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$lambda$1$0$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                }
            };
        }
        final ReportDrawnComposition reportDrawnComposition = new ReportDrawnComposition(fullyDrawnReporter, aVar);
        return new DisposableEffectResult() { // from class: androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$lambda$1$0$$inlined$onDispose$2
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                reportDrawnComposition.removeReporter();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 ReportDrawnWhen$lambda$2(s9.a aVar, int i10, Composer composer, int i11) {
        ReportDrawnWhen(aVar, composer, RecomposeScopeImplKt.updateChangedFlags(i10 | 1));
        return r0.f1833a;
    }
}
