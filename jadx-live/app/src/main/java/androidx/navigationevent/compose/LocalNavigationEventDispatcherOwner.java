package androidx.navigationevent.compose;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigationevent.NavigationEventDispatcherOwner;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
public final class LocalNavigationEventDispatcherOwner {
    public static final int $stable = 0;
    public static final LocalNavigationEventDispatcherOwner INSTANCE = new LocalNavigationEventDispatcherOwner();
    private static final ProvidableCompositionLocal<NavigationEventDispatcherOwner> LocalNavigationEventDispatcherOwner = CompositionLocalKt.compositionLocalOf$default(null, new b(4), 1, null);

    private LocalNavigationEventDispatcherOwner() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEventDispatcherOwner LocalNavigationEventDispatcherOwner$lambda$0() {
        return null;
    }

    @Composable
    public final NavigationEventDispatcherOwner getCurrent(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-942026292, i10, -1, "androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner.<get-current> (LocalNavigationEventDispatcherOwner.kt:38)");
        }
        NavigationEventDispatcherOwner navigationEventDispatcherOwnerFindViewTreeNavigationEventDispatcherOwner = (NavigationEventDispatcherOwner) composer.consume(LocalNavigationEventDispatcherOwner);
        if (navigationEventDispatcherOwnerFindViewTreeNavigationEventDispatcherOwner == null) {
            composer.startReplaceGroup(950836184);
            navigationEventDispatcherOwnerFindViewTreeNavigationEventDispatcherOwner = LocalNavigationEventDispatcherOwner_androidKt.findViewTreeNavigationEventDispatcherOwner(composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(950834231);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return navigationEventDispatcherOwnerFindViewTreeNavigationEventDispatcherOwner;
    }

    public final ProvidedValue<NavigationEventDispatcherOwner> provides(NavigationEventDispatcherOwner navigationEventDispatcherOwner) {
        return LocalNavigationEventDispatcherOwner.provides(navigationEventDispatcherOwner);
    }
}
