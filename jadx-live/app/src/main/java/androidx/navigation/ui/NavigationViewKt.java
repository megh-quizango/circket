package androidx.navigation.ui;

import androidx.navigation.NavController;
import kotlin.jvm.internal.s;
import v2.y;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavigationViewKt {
    public static final void setupWithNavController(y setupWithNavController, NavController navController) {
        s.h(setupWithNavController, "$this$setupWithNavController");
        s.h(navController, "navController");
        NavigationUI.setupWithNavController(setupWithNavController, navController);
    }
}
