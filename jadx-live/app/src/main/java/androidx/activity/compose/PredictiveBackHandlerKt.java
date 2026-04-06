package androidx.activity.compose;

import android.annotation.SuppressLint;
import androidx.activity.ActivityFlags;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.compose.internal.BackHandlerDispatcherCompat;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult;
import androidx.navigationevent.NavigationEventDispatcherOwner;
import androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner;
import d9.r0;
import ea.c0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PredictiveBackHandlerKt {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Composable
    @SuppressLint({"RememberReturnType"})
    public static final void PredictiveBackHandler(boolean z10, s9.e eVar, Composer composer, int i10, int i11) {
        int i12;
        Composer composerStartRestartGroup = composer.startRestartGroup(-642000585);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = i10 | (composerStartRestartGroup.changed(z10) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= composerStartRestartGroup.changedInstance(eVar) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                z10 = true;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-642000585, i12, -1, "androidx.activity.compose.PredictiveBackHandler (PredictiveBackHandler.kt:116)");
            }
            NavigationEventDispatcherOwner current = LocalNavigationEventDispatcherOwner.INSTANCE.getCurrent(composerStartRestartGroup, LocalNavigationEventDispatcherOwner.$stable);
            OnBackPressedDispatcherOwner current2 = LocalOnBackPressedDispatcherOwner.INSTANCE.getCurrent(composerStartRestartGroup, 6);
            Object obj = current == null ? current2 : current;
            if (obj == null) {
                throw new IllegalArgumentException("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new BackHandlerDispatcherCompat(current != null ? current.getNavigationEventDispatcher() : null, current2 != null ? current2.getOnBackPressedDispatcher() : null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final BackHandlerDispatcherCompat backHandlerDispatcherCompat = (BackHandlerDispatcherCompat) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(i9.k.f2339j, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            c0 c0Var = (c0) objRememberedValue2;
            long currentCompositeKeyHashCode = ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0);
            boolean zChanged = composerStartRestartGroup.changed(backHandlerDispatcherCompat) | composerStartRestartGroup.changed(currentCompositeKeyHashCode);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new ComposePredictiveBackHandler(c0Var, new PredictiveBackHandlerInfo(obj, currentCompositeKeyHashCode));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final ComposePredictiveBackHandler composePredictiveBackHandler = (ComposePredictiveBackHandler) objRememberedValue3;
            if (ActivityFlags.isOnBackPressedLifecycleOrderMaintained) {
                composerStartRestartGroup.startReplaceGroup(-348495408);
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(composePredictiveBackHandler) | composerStartRestartGroup.changedInstance(eVar);
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                    objRememberedValue4 = new c(composePredictiveBackHandler, eVar, 1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                EffectsKt.SideEffect((s9.a) objRememberedValue4, composerStartRestartGroup, 0);
                Boolean boolValueOf = Boolean.valueOf(z10);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(composePredictiveBackHandler);
                boolean z11 = true;
                int i14 = i12 & 14;
                if (i14 != 4) {
                    z11 = false;
                }
                boolean z12 = zChangedInstance2 | z11;
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (z12 || objRememberedValue5 == companion.getEmpty()) {
                    objRememberedValue5 = new d(composePredictiveBackHandler, z10, 1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                LifecycleEffectKt.LifecycleStartEffect(boolValueOf, composePredictiveBackHandler, null, (s9.c) objRememberedValue5, composerStartRestartGroup, i14, 4);
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(backHandlerDispatcherCompat) | composerStartRestartGroup.changedInstance(composePredictiveBackHandler);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance3 || objRememberedValue6 == companion.getEmpty()) {
                    final int i15 = 0;
                    objRememberedValue6 = new s9.c() { // from class: androidx.activity.compose.i
                        @Override // s9.c
                        public final Object invoke(Object obj2) {
                            switch (i15) {
                                case 0:
                                    return PredictiveBackHandlerKt.PredictiveBackHandler$lambda$5$0(backHandlerDispatcherCompat, composePredictiveBackHandler, (DisposableEffectScope) obj2);
                                default:
                                    return PredictiveBackHandlerKt.PredictiveBackHandler$lambda$7$0(backHandlerDispatcherCompat, composePredictiveBackHandler, (LifecycleStartStopEffectScope) obj2);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                EffectsKt.DisposableEffect(backHandlerDispatcherCompat, composePredictiveBackHandler, (s9.c) objRememberedValue6, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-347830644);
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(composePredictiveBackHandler) | ((i12 & 14) == 4) | composerStartRestartGroup.changedInstance(eVar);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4 || objRememberedValue7 == companion.getEmpty()) {
                    objRememberedValue7 = new f(composePredictiveBackHandler, z10, eVar, 1);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                EffectsKt.SideEffect((s9.a) objRememberedValue7, composerStartRestartGroup, 0);
                boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(backHandlerDispatcherCompat) | composerStartRestartGroup.changedInstance(composePredictiveBackHandler);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance5 || objRememberedValue8 == companion.getEmpty()) {
                    final int i16 = 1;
                    objRememberedValue8 = new s9.c() { // from class: androidx.activity.compose.i
                        @Override // s9.c
                        public final Object invoke(Object obj2) {
                            switch (i16) {
                                case 0:
                                    return PredictiveBackHandlerKt.PredictiveBackHandler$lambda$5$0(backHandlerDispatcherCompat, composePredictiveBackHandler, (DisposableEffectScope) obj2);
                                default:
                                    return PredictiveBackHandlerKt.PredictiveBackHandler$lambda$7$0(backHandlerDispatcherCompat, composePredictiveBackHandler, (LifecycleStartStopEffectScope) obj2);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                LifecycleEffectKt.LifecycleStartEffect(backHandlerDispatcherCompat, composePredictiveBackHandler, null, (s9.c) objRememberedValue8, composerStartRestartGroup, 0, 4);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        boolean z13 = z10;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new g(z13, eVar, i10, i11, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 PredictiveBackHandler$lambda$3$0(ComposePredictiveBackHandler composePredictiveBackHandler, s9.e eVar) {
        composePredictiveBackHandler.setCurrentOnBack(eVar);
        return r0.f1833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecycleStopOrDisposeEffectResult PredictiveBackHandler$lambda$4$0(final ComposePredictiveBackHandler composePredictiveBackHandler, boolean z10, final LifecycleStartStopEffectScope lifecycleStartStopEffectScope) {
        composePredictiveBackHandler.setBackEnabled(z10);
        return new LifecycleStopOrDisposeEffectResult() { // from class: androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$lambda$4$0$$inlined$onStopOrDispose$1
            @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
            public void runStopOrDisposeEffect() {
                composePredictiveBackHandler.setBackEnabled(false);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult PredictiveBackHandler$lambda$5$0(final BackHandlerDispatcherCompat backHandlerDispatcherCompat, final ComposePredictiveBackHandler composePredictiveBackHandler, DisposableEffectScope disposableEffectScope) {
        backHandlerDispatcherCompat.addHandler(composePredictiveBackHandler);
        return new DisposableEffectResult() { // from class: androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$lambda$5$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() throws Exception {
                backHandlerDispatcherCompat.removeHandler(composePredictiveBackHandler);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 PredictiveBackHandler$lambda$6$0(ComposePredictiveBackHandler composePredictiveBackHandler, boolean z10, s9.e eVar) {
        composePredictiveBackHandler.setBackEnabled(z10);
        composePredictiveBackHandler.setCurrentOnBack(eVar);
        return r0.f1833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecycleStopOrDisposeEffectResult PredictiveBackHandler$lambda$7$0(final BackHandlerDispatcherCompat backHandlerDispatcherCompat, final ComposePredictiveBackHandler composePredictiveBackHandler, final LifecycleStartStopEffectScope lifecycleStartStopEffectScope) {
        backHandlerDispatcherCompat.addHandler(composePredictiveBackHandler);
        return new LifecycleStopOrDisposeEffectResult() { // from class: androidx.activity.compose.PredictiveBackHandlerKt$PredictiveBackHandler$lambda$7$0$$inlined$onStopOrDispose$1
            @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
            public void runStopOrDisposeEffect() throws Exception {
                backHandlerDispatcherCompat.removeHandler(composePredictiveBackHandler);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 PredictiveBackHandler$lambda$8(boolean z10, s9.e eVar, int i10, int i11, Composer composer, int i12) {
        PredictiveBackHandler(z10, eVar, composer, RecomposeScopeImplKt.updateChangedFlags(i10 | 1), i11);
        return r0.f1833a;
    }
}
