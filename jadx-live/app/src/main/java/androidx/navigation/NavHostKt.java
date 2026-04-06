package androidx.navigation;

import androidx.annotation.IdRes;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavHostKt {
    public static final NavGraph createGraph(NavHost createGraph, @IdRes int i10, @IdRes int i11, c builder) {
        s.h(createGraph, "$this$createGraph");
        s.h(builder, "builder");
        NavController navController = createGraph.getNavController();
        s.c(navController, "navController");
        NavigatorProvider navigatorProvider = navController.getNavigatorProvider();
        s.c(navigatorProvider, "navigatorProvider");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i10, i11);
        builder.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    public static /* synthetic */ NavGraph createGraph$default(NavHost createGraph, int i10, int i11, c builder, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        s.h(createGraph, "$this$createGraph");
        s.h(builder, "builder");
        NavController navController = createGraph.getNavController();
        s.c(navController, "navController");
        NavigatorProvider navigatorProvider = navController.getNavigatorProvider();
        s.c(navigatorProvider, "navigatorProvider");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigatorProvider, i10, i11);
        builder.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }
}
