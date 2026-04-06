package androidx.compose.ui.input.pointer;

import androidx.compose.ui.Modifier;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface PointerInputModifier extends Modifier.Element {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        public static boolean all(PointerInputModifier pointerInputModifier, c cVar) {
            return PointerInputModifier.super.all(cVar);
        }

        @Deprecated
        public static boolean any(PointerInputModifier pointerInputModifier, c cVar) {
            return PointerInputModifier.super.any(cVar);
        }

        @Deprecated
        public static <R> R foldIn(PointerInputModifier pointerInputModifier, R r10, e eVar) {
            return (R) PointerInputModifier.super.foldIn(r10, eVar);
        }

        @Deprecated
        public static <R> R foldOut(PointerInputModifier pointerInputModifier, R r10, e eVar) {
            return (R) PointerInputModifier.super.foldOut(r10, eVar);
        }

        @Deprecated
        public static Modifier then(PointerInputModifier pointerInputModifier, Modifier modifier) {
            return PointerInputModifier.super.then(modifier);
        }
    }

    PointerInputFilter getPointerInputFilter();
}
