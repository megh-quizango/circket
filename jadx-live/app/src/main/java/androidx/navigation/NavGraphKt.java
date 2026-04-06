package androidx.navigation;

import androidx.annotation.IdRes;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavGraphKt {
    public static final boolean contains(NavGraph contains, @IdRes int i10) {
        s.h(contains, "$this$contains");
        return contains.findNode(i10) != null;
    }

    public static final NavDestination get(NavGraph get, @IdRes int i10) {
        s.h(get, "$this$get");
        NavDestination navDestinationFindNode = get.findNode(i10);
        if (navDestinationFindNode != null) {
            return navDestinationFindNode;
        }
        throw new IllegalArgumentException("No destination for " + i10 + " was found in " + get);
    }

    public static final void minusAssign(NavGraph minusAssign, NavDestination node) {
        s.h(minusAssign, "$this$minusAssign");
        s.h(node, "node");
        minusAssign.remove(node);
    }

    public static final void plusAssign(NavGraph plusAssign, NavDestination node) {
        s.h(plusAssign, "$this$plusAssign");
        s.h(node, "node");
        plusAssign.addDestination(node);
    }

    public static final void plusAssign(NavGraph plusAssign, NavGraph other) {
        s.h(plusAssign, "$this$plusAssign");
        s.h(other, "other");
        plusAssign.addAll(other);
    }
}
