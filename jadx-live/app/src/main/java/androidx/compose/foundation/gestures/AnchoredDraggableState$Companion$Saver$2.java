package androidx.compose.foundation.gestures;

import androidx.compose.runtime.saveable.SaverScope;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState$Companion$Saver$2 extends t implements e {
    public static final AnchoredDraggableState$Companion$Saver$2 INSTANCE = new AnchoredDraggableState$Companion$Saver$2();

    public AnchoredDraggableState$Companion$Saver$2() {
        super(2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    @Override // s9.e
    public final T invoke(SaverScope saverScope, AnchoredDraggableState<T> anchoredDraggableState) {
        return anchoredDraggableState.getCurrentValue();
    }
}
