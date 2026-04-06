package androidx.navigationevent.compose;

import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.NavigationEventDispatcherOwner;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class ComposeNavigationEventDispatcherOwner implements NavigationEventDispatcherOwner {
    private final NavigationEventDispatcher navigationEventDispatcher;

    public ComposeNavigationEventDispatcherOwner(NavigationEventDispatcher navigationEventDispatcher) {
        this.navigationEventDispatcher = navigationEventDispatcher;
    }

    @Override // androidx.navigationevent.NavigationEventDispatcherOwner
    public NavigationEventDispatcher getNavigationEventDispatcher() {
        return this.navigationEventDispatcher;
    }
}
