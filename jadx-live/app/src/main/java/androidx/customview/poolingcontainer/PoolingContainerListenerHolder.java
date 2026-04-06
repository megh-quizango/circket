package androidx.customview.poolingcontainer;

import e9.d0;
import java.util.ArrayList;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class PoolingContainerListenerHolder {
    private final ArrayList<PoolingContainerListener> listeners = new ArrayList<>();

    public final void addListener(PoolingContainerListener listener) {
        s.g(listener, "listener");
        this.listeners.add(listener);
    }

    public final void onRelease() {
        for (int iH = d0.h(this.listeners); -1 < iH; iH--) {
            this.listeners.get(iH).onRelease();
        }
    }

    public final void removeListener(PoolingContainerListener listener) {
        s.g(listener, "listener");
        this.listeners.remove(listener);
    }
}
