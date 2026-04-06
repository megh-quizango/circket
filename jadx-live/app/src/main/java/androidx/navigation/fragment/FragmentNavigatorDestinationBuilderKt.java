package androidx.navigation.fragment;

import androidx.annotation.IdRes;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.Navigator;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class FragmentNavigatorDestinationBuilderKt {
    public static final <F extends Fragment> void fragment(NavGraphBuilder fragment, @IdRes int i10, c builder) {
        s.h(fragment, "$this$fragment");
        s.h(builder, "builder");
        Navigator navigator = fragment.getProvider().getNavigator((Class<Navigator>) FragmentNavigator.class);
        s.c(navigator, "getNavigator(clazz.java)");
        s.n();
        throw null;
    }

    public static final <F extends Fragment> void fragment(NavGraphBuilder fragment, @IdRes int i10) {
        s.h(fragment, "$this$fragment");
        Navigator navigator = fragment.getProvider().getNavigator((Class<Navigator>) FragmentNavigator.class);
        s.c(navigator, "getNavigator(clazz.java)");
        s.n();
        throw null;
    }
}
