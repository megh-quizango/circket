package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface DrawModifier extends Modifier.Element {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        public static boolean all(DrawModifier drawModifier, c cVar) {
            return DrawModifier.super.all(cVar);
        }

        @Deprecated
        public static boolean any(DrawModifier drawModifier, c cVar) {
            return DrawModifier.super.any(cVar);
        }

        @Deprecated
        public static <R> R foldIn(DrawModifier drawModifier, R r10, e eVar) {
            return (R) DrawModifier.super.foldIn(r10, eVar);
        }

        @Deprecated
        public static <R> R foldOut(DrawModifier drawModifier, R r10, e eVar) {
            return (R) DrawModifier.super.foldOut(r10, eVar);
        }

        @Deprecated
        public static Modifier then(DrawModifier drawModifier, Modifier modifier) {
            return DrawModifier.super.then(modifier);
        }
    }

    void draw(ContentDrawScope contentDrawScope);
}
