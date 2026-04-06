package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import d9.e;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e
public interface FocusOrderModifier extends Modifier.Element {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        public static boolean all(FocusOrderModifier focusOrderModifier, c cVar) {
            return FocusOrderModifier.super.all(cVar);
        }

        @Deprecated
        public static boolean any(FocusOrderModifier focusOrderModifier, c cVar) {
            return FocusOrderModifier.super.any(cVar);
        }

        @Deprecated
        public static <R> R foldIn(FocusOrderModifier focusOrderModifier, R r10, s9.e eVar) {
            return (R) FocusOrderModifier.super.foldIn(r10, eVar);
        }

        @Deprecated
        public static <R> R foldOut(FocusOrderModifier focusOrderModifier, R r10, s9.e eVar) {
            return (R) FocusOrderModifier.super.foldOut(r10, eVar);
        }

        @Deprecated
        public static Modifier then(FocusOrderModifier focusOrderModifier, Modifier modifier) {
            return FocusOrderModifier.super.then(modifier);
        }
    }

    void populateFocusOrder(FocusOrder focusOrder);
}
