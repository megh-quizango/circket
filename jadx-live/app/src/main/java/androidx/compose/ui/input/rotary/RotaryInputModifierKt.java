package androidx.compose.ui.input.rotary;

import androidx.compose.ui.Modifier;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RotaryInputModifierKt {
    public static final Modifier onPreRotaryScrollEvent(Modifier modifier, c cVar) {
        return modifier.then(new RotaryInputElement(null, cVar));
    }

    public static final Modifier onRotaryScrollEvent(Modifier modifier, c cVar) {
        return modifier.then(new RotaryInputElement(cVar, null));
    }
}
