package androidx.compose.material3;

import androidx.compose.runtime.saveable.SaverScope;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SwipeToDismissBoxState$Companion$Saver$1 extends t implements e {
    public static final SwipeToDismissBoxState$Companion$Saver$1 INSTANCE = new SwipeToDismissBoxState$Companion$Saver$1();

    public SwipeToDismissBoxState$Companion$Saver$1() {
        super(2);
    }

    @Override // s9.e
    public final SwipeToDismissBoxValue invoke(SaverScope saverScope, SwipeToDismissBoxState swipeToDismissBoxState) {
        return swipeToDismissBoxState.getCurrentValue();
    }
}
