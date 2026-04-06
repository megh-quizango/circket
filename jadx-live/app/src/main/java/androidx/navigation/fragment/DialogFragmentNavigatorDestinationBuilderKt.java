package androidx.navigation.fragment;

import androidx.annotation.IdRes;
import androidx.fragment.app.DialogFragment;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.Navigator;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class DialogFragmentNavigatorDestinationBuilderKt {
    public static final <F extends DialogFragment> void dialog(NavGraphBuilder dialog, @IdRes int i10, c builder) {
        s.h(dialog, "$this$dialog");
        s.h(builder, "builder");
        Navigator navigator = dialog.getProvider().getNavigator((Class<Navigator>) DialogFragmentNavigator.class);
        s.c(navigator, "getNavigator(clazz.java)");
        s.n();
        throw null;
    }

    public static final <F extends DialogFragment> void dialog(NavGraphBuilder dialog, @IdRes int i10) {
        s.h(dialog, "$this$dialog");
        Navigator navigator = dialog.getProvider().getNavigator((Class<Navigator>) DialogFragmentNavigator.class);
        s.c(navigator, "getNavigator(clazz.java)");
        s.n();
        throw null;
    }
}
