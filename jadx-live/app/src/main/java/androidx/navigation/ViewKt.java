package androidx.navigation;

import android.view.View;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewKt {
    public static final NavController findNavController(View findNavController) {
        s.h(findNavController, "$this$findNavController");
        NavController navControllerFindNavController = Navigation.findNavController(findNavController);
        s.c(navControllerFindNavController, "Navigation.findNavController(this)");
        return navControllerFindNavController;
    }
}
