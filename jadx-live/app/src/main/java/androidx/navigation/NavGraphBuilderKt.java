package androidx.navigation;

import androidx.annotation.IdRes;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavGraphBuilderKt {
    public static final NavGraph navigation(NavigatorProvider navigation, @IdRes int i10, @IdRes int i11, c builder) {
        s.h(navigation, "$this$navigation");
        s.h(builder, "builder");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigation, i10, i11);
        builder.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    public static /* synthetic */ NavGraph navigation$default(NavigatorProvider navigation, int i10, int i11, c builder, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        s.h(navigation, "$this$navigation");
        s.h(builder, "builder");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigation, i10, i11);
        builder.invoke(navGraphBuilder);
        return navGraphBuilder.build();
    }

    public static final void navigation(NavGraphBuilder navigation, @IdRes int i10, @IdRes int i11, c builder) {
        s.h(navigation, "$this$navigation");
        s.h(builder, "builder");
        NavGraphBuilder navGraphBuilder = new NavGraphBuilder(navigation.getProvider(), i10, i11);
        builder.invoke(navGraphBuilder);
        navigation.destination(navGraphBuilder);
    }
}
