package androidx.navigation;

import kotlin.jvm.internal.s;
import pa.e;
import z9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavigatorProviderKt {
    public static final <T extends Navigator<? extends NavDestination>> T get(NavigatorProvider get, String name) {
        s.h(get, "$this$get");
        s.h(name, "name");
        T t2 = (T) get.getNavigator(name);
        s.c(t2, "getNavigator(name)");
        return t2;
    }

    public static final void plusAssign(NavigatorProvider plusAssign, Navigator<? extends NavDestination> navigator) {
        s.h(plusAssign, "$this$plusAssign");
        s.h(navigator, "navigator");
        plusAssign.addNavigator(navigator);
    }

    public static final Navigator<? extends NavDestination> set(NavigatorProvider set, String name, Navigator<? extends NavDestination> navigator) {
        s.h(set, "$this$set");
        s.h(name, "name");
        s.h(navigator, "navigator");
        return set.addNavigator(name, navigator);
    }

    public static final <T extends Navigator<? extends NavDestination>> T get(NavigatorProvider get, c clazz) {
        s.h(get, "$this$get");
        s.h(clazz, "clazz");
        T t2 = (T) get.getNavigator(e.C(clazz));
        s.c(t2, "getNavigator(clazz.java)");
        return t2;
    }
}
