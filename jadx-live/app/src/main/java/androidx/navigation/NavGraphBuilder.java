package androidx.navigation;

import androidx.annotation.IdRes;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@NavDestinationDsl
public class NavGraphBuilder extends NavDestinationBuilder<NavGraph> {
    private final List<NavDestination> destinations;
    private final NavigatorProvider provider;
    private int startDestination;

    /* JADX WARN: Illegal instructions before constructor call */
    public NavGraphBuilder(NavigatorProvider provider, @IdRes int i10, @IdRes int i11) {
        s.h(provider, "provider");
        Navigator navigator = provider.getNavigator((Class<Navigator>) NavGraphNavigator.class);
        s.c(navigator, "getNavigator(clazz.java)");
        super(navigator, i10);
        this.provider = provider;
        this.startDestination = i11;
        this.destinations = new ArrayList();
    }

    public final void addDestination(NavDestination destination) {
        s.h(destination, "destination");
        this.destinations.add(destination);
    }

    public final <D extends NavDestination> void destination(NavDestinationBuilder<? extends D> navDestination) {
        s.h(navDestination, "navDestination");
        this.destinations.add(navDestination.build());
    }

    public final NavigatorProvider getProvider() {
        return this.provider;
    }

    public final void unaryPlus(NavDestination unaryPlus) {
        s.h(unaryPlus, "$this$unaryPlus");
        addDestination(unaryPlus);
    }

    @Override // androidx.navigation.NavDestinationBuilder
    public NavGraph build() {
        NavGraph navGraph = (NavGraph) super.build();
        navGraph.addDestinations(this.destinations);
        int i10 = this.startDestination;
        if (i10 == 0) {
            throw new IllegalStateException("You must set a startDestination");
        }
        navGraph.setStartDestination(i10);
        return navGraph;
    }
}
