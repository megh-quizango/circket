package androidx.compose.ui.focus;

import androidx.compose.ui.Modifier;
import d9.e;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e
public interface FocusEventModifier extends Modifier.Element {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        public static boolean all(FocusEventModifier focusEventModifier, c cVar) {
            return FocusEventModifier.super.all(cVar);
        }

        @Deprecated
        public static boolean any(FocusEventModifier focusEventModifier, c cVar) {
            return FocusEventModifier.super.any(cVar);
        }

        @Deprecated
        public static <R> R foldIn(FocusEventModifier focusEventModifier, R r10, s9.e eVar) {
            return (R) FocusEventModifier.super.foldIn(r10, eVar);
        }

        @Deprecated
        public static <R> R foldOut(FocusEventModifier focusEventModifier, R r10, s9.e eVar) {
            return (R) FocusEventModifier.super.foldOut(r10, eVar);
        }

        @Deprecated
        public static Modifier then(FocusEventModifier focusEventModifier, Modifier modifier) {
            return FocusEventModifier.super.then(modifier);
        }
    }

    void onFocusEvent(FocusState focusState);
}
