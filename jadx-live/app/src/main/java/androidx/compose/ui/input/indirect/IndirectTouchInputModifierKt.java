package androidx.compose.ui.input.indirect;

import androidx.compose.ui.ExperimentalIndirectTouchTypeApi;
import androidx.compose.ui.Modifier;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class IndirectTouchInputModifierKt {
    @ExperimentalIndirectTouchTypeApi
    public static final Modifier onIndirectTouchEvent(Modifier modifier, c cVar) {
        return modifier.then(new IndirectTouchInputElement(cVar, null));
    }

    @ExperimentalIndirectTouchTypeApi
    public static final Modifier onPreIndirectTouchEvent(Modifier modifier, c cVar) {
        return modifier.then(new IndirectTouchInputElement(null, cVar));
    }
}
