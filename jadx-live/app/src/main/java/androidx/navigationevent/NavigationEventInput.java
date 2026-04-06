package androidx.navigationevent;

import androidx.annotation.EmptySuper;
import androidx.annotation.MainThread;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class NavigationEventInput {
    private NavigationEventDispatcher dispatcher;
    private boolean isPredictiveBackInProgress;
    private boolean isPredictiveForwardInProgress;

    @MainThread
    public final void dispatchOnBackCancelled() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.isPredictiveBackInProgress) {
            navigationEventDispatcher.dispatchOnStarted$navigationevent(this, -1, null);
        }
        navigationEventDispatcher.dispatchOnCancelled$navigationevent(this, -1);
        this.isPredictiveBackInProgress = false;
    }

    @MainThread
    public final void dispatchOnBackCompleted() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.isPredictiveBackInProgress) {
            navigationEventDispatcher.dispatchOnStarted$navigationevent(this, -1, null);
        }
        navigationEventDispatcher.dispatchOnCompleted$navigationevent(this, -1);
        this.isPredictiveBackInProgress = false;
    }

    @MainThread
    public final void dispatchOnBackProgressed(NavigationEvent event) {
        s.g(event, "event");
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.isPredictiveBackInProgress) {
            navigationEventDispatcher.dispatchOnProgressed$navigationevent(this, -1, event);
        }
    }

    @MainThread
    public final void dispatchOnBackStarted(NavigationEvent event) {
        s.g(event, "event");
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.isPredictiveBackInProgress) {
            return;
        }
        navigationEventDispatcher.dispatchOnStarted$navigationevent(this, -1, event);
        this.isPredictiveBackInProgress = true;
    }

    @MainThread
    public final void dispatchOnForwardCancelled() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.isPredictiveForwardInProgress) {
            navigationEventDispatcher.dispatchOnStarted$navigationevent(this, 1, null);
        }
        navigationEventDispatcher.dispatchOnCancelled$navigationevent(this, 1);
        this.isPredictiveForwardInProgress = false;
    }

    @MainThread
    public final void dispatchOnForwardCompleted() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.isPredictiveForwardInProgress) {
            navigationEventDispatcher.dispatchOnStarted$navigationevent(this, 1, null);
        }
        navigationEventDispatcher.dispatchOnCompleted$navigationevent(this, 1);
        this.isPredictiveForwardInProgress = false;
    }

    @MainThread
    public final void dispatchOnForwardProgressed(NavigationEvent event) {
        s.g(event, "event");
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.isPredictiveForwardInProgress) {
            navigationEventDispatcher.dispatchOnProgressed$navigationevent(this, 1, event);
        }
    }

    @MainThread
    public final void dispatchOnForwardStarted(NavigationEvent event) {
        s.g(event, "event");
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.isPredictiveForwardInProgress) {
            return;
        }
        navigationEventDispatcher.dispatchOnStarted$navigationevent(this, 1, event);
        this.isPredictiveForwardInProgress = true;
    }

    @MainThread
    public final void doOnAdded$navigationevent(NavigationEventDispatcher dispatcher) {
        s.g(dispatcher, "dispatcher");
        onAdded(dispatcher);
    }

    @MainThread
    public final void doOnHasEnabledHandlersChanged$navigationevent(boolean z10) {
        onHasEnabledHandlersChanged(z10);
    }

    @MainThread
    public final void doOnHistoryChanged$navigationevent(NavigationEventHistory history) {
        s.g(history, "history");
        onHistoryChanged(history);
    }

    @MainThread
    public final void doOnRemoved$navigationevent() {
        onRemoved();
    }

    public final NavigationEventDispatcher getDispatcher$navigationevent() {
        return this.dispatcher;
    }

    @EmptySuper
    @MainThread
    public void onAdded(NavigationEventDispatcher dispatcher) {
        s.g(dispatcher, "dispatcher");
    }

    @EmptySuper
    @MainThread
    public void onHasEnabledHandlersChanged(boolean z10) {
    }

    @EmptySuper
    @MainThread
    public void onHistoryChanged(NavigationEventHistory history) {
        s.g(history, "history");
    }

    @EmptySuper
    @MainThread
    public void onRemoved() {
    }

    public final void setDispatcher$navigationevent(NavigationEventDispatcher navigationEventDispatcher) {
        this.dispatcher = navigationEventDispatcher;
    }
}
