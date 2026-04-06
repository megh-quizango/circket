package androidx.compose.ui.platform;

import androidx.compose.ui.geometry.Rect;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface TextToolbar {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        public static void showMenu(TextToolbar textToolbar, Rect rect, s9.a aVar, s9.a aVar2, s9.a aVar3, s9.a aVar4, s9.a aVar5) {
            TextToolbar.super.showMenu(rect, aVar, aVar2, aVar3, aVar4, aVar5);
        }
    }

    static /* synthetic */ void showMenu$default(TextToolbar textToolbar, Rect rect, s9.a aVar, s9.a aVar2, s9.a aVar3, s9.a aVar4, s9.a aVar5, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMenu");
        }
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = null;
        }
        if ((i10 & 8) != 0) {
            aVar3 = null;
        }
        if ((i10 & 16) != 0) {
            aVar4 = null;
        }
        if ((i10 & 32) != 0) {
            aVar5 = null;
        }
        textToolbar.showMenu(rect, aVar, aVar2, aVar3, aVar4, aVar5);
    }

    TextToolbarStatus getStatus();

    void hide();

    void showMenu(Rect rect, s9.a aVar, s9.a aVar2, s9.a aVar3, s9.a aVar4);

    default void showMenu(Rect rect, s9.a aVar, s9.a aVar2, s9.a aVar3, s9.a aVar4, s9.a aVar5) {
        showMenu(rect, aVar, aVar2, aVar3, aVar4);
    }

    static /* synthetic */ void showMenu$default(TextToolbar textToolbar, Rect rect, s9.a aVar, s9.a aVar2, s9.a aVar3, s9.a aVar4, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMenu");
        }
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = null;
        }
        if ((i10 & 8) != 0) {
            aVar3 = null;
        }
        if ((i10 & 16) != 0) {
            aVar4 = null;
        }
        textToolbar.showMenu(rect, aVar, aVar2, aVar3, aVar4);
    }
}
