package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutModifierKt {
    public static final Modifier layout(Modifier modifier, f fVar) {
        return modifier.then(new LayoutElement(fVar));
    }
}
