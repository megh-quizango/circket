package androidx.compose.ui.focus;

import androidx.compose.runtime.internal.StabilityInferred;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class FocusOrderToProperties implements FocusPropertiesScope {
    public static final int $stable = 0;
    private final c focusOrderReceiver;

    public FocusOrderToProperties(c cVar) {
        this.focusOrderReceiver = cVar;
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesScope
    public void apply(FocusProperties focusProperties) {
        this.focusOrderReceiver.invoke(new FocusOrder(focusProperties));
    }

    public final c getFocusOrderReceiver() {
        return this.focusOrderReceiver;
    }
}
