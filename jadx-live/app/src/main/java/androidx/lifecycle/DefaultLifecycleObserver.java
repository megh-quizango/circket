package androidx.lifecycle;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public interface DefaultLifecycleObserver extends LifecycleObserver {
    default void onCreate(LifecycleOwner owner) {
        s.g(owner, "owner");
    }

    default void onDestroy(LifecycleOwner owner) {
        s.g(owner, "owner");
    }

    default void onPause(LifecycleOwner owner) {
        s.g(owner, "owner");
    }

    default void onResume(LifecycleOwner owner) {
        s.g(owner, "owner");
    }

    default void onStart(LifecycleOwner owner) {
        s.g(owner, "owner");
    }

    default void onStop(LifecycleOwner owner) {
        s.g(owner, "owner");
    }
}
