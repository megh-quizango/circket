package androidx.navigationevent.compose;

import aa.o;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.NavigationEventDispatcherOwner;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class RememberNavigationEventDispatcherOwnerKt {
    @Composable
    public static final NavigationEventDispatcherOwner rememberNavigationEventDispatcherOwner(boolean z10, NavigationEventDispatcherOwner navigationEventDispatcherOwner, Composer composer, int i10, int i11) {
        boolean z11 = true;
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0 && (navigationEventDispatcherOwner = LocalNavigationEventDispatcherOwner.INSTANCE.getCurrent(composer, 6)) == null) {
            throw new IllegalStateException("No NavigationEventDispatcherOwner provided in LocalNavigationEventDispatcherOwner. If you intended to create a root dispatcher, explicitly pass null as the parent.");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-336636597, i10, -1, "androidx.navigationevent.compose.rememberNavigationEventDispatcherOwner (RememberNavigationEventDispatcherOwner.kt:65)");
        }
        boolean zChanged = composer.changed(navigationEventDispatcherOwner);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = navigationEventDispatcherOwner != null ? new NavigationEventDispatcher(navigationEventDispatcherOwner.getNavigationEventDispatcher()) : new NavigationEventDispatcher();
            composer.updateRememberedValue(objRememberedValue);
        }
        NavigationEventDispatcher navigationEventDispatcher = (NavigationEventDispatcher) objRememberedValue;
        Boolean boolValueOf = Boolean.valueOf(z10);
        boolean zChangedInstance = composer.changedInstance(navigationEventDispatcher);
        int i12 = i10 & 14;
        if (((i12 ^ 6) <= 4 || !composer.changed(z10)) && (i10 & 6) != 4) {
            z11 = false;
        }
        boolean z12 = zChangedInstance | z11;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z12 || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new RememberNavigationEventDispatcherOwnerKt$rememberNavigationEventDispatcherOwner$2$1(navigationEventDispatcher, z10, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.LaunchedEffect(boolValueOf, (s9.e) objRememberedValue2, composer, i12);
        boolean zChangedInstance2 = composer.changedInstance(navigationEventDispatcher);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue3 == Composer.Companion.getEmpty()) {
            objRememberedValue3 = new o(navigationEventDispatcher, 5);
            composer.updateRememberedValue(objRememberedValue3);
        }
        EffectsKt.DisposableEffect(navigationEventDispatcher, (s9.c) objRememberedValue3, composer, 0);
        boolean zChanged2 = composer.changed(navigationEventDispatcher);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue4 == Composer.Companion.getEmpty()) {
            objRememberedValue4 = new ComposeNavigationEventDispatcherOwner(navigationEventDispatcher);
            composer.updateRememberedValue(objRememberedValue4);
        }
        ComposeNavigationEventDispatcherOwner composeNavigationEventDispatcherOwner = (ComposeNavigationEventDispatcherOwner) objRememberedValue4;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return composeNavigationEventDispatcherOwner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberNavigationEventDispatcherOwner$lambda$5$lambda$4(final NavigationEventDispatcher navigationEventDispatcher, DisposableEffectScope disposableEffectScope) {
        return new DisposableEffectResult() { // from class: androidx.navigationevent.compose.RememberNavigationEventDispatcherOwnerKt$rememberNavigationEventDispatcherOwner$lambda$5$lambda$4$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                navigationEventDispatcher.dispose();
            }
        };
    }
}
