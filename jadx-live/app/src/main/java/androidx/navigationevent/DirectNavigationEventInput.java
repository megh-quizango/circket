package androidx.navigationevent;

import androidx.annotation.MainThread;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class DirectNavigationEventInput extends NavigationEventInput {
    @MainThread
    public final void backCancelled() {
        dispatchOnBackCancelled();
    }

    @MainThread
    public final void backCompleted() {
        dispatchOnBackCompleted();
    }

    @MainThread
    public final void backProgressed(NavigationEvent event) {
        s.g(event, "event");
        dispatchOnBackProgressed(event);
    }

    @MainThread
    public final void backStarted(NavigationEvent event) {
        s.g(event, "event");
        dispatchOnBackStarted(event);
    }

    @MainThread
    public final void forwardCancelled() {
        dispatchOnForwardCancelled();
    }

    @MainThread
    public final void forwardCompleted() {
        dispatchOnForwardCompleted();
    }

    @MainThread
    public final void forwardProgressed(NavigationEvent event) {
        s.g(event, "event");
        dispatchOnForwardProgressed(event);
    }

    @MainThread
    public final void forwardStarted(NavigationEvent event) {
        s.g(event, "event");
        dispatchOnForwardStarted(event);
    }
}
