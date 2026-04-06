package androidx.activity;

import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.MainThread;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Consumer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigationevent.NavigationEvent;
import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.NavigationEventInput;
import androidx.navigationevent.OnBackCompletedFallback;
import androidx.navigationevent.OnBackInvokedDefaultInput;
import androidx.navigationevent.OnBackInvokedOverlayInput;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    private final NavigationEventDispatcher eventDispatcher;
    private final OnBackPressedEventInput eventInput;
    private final Runnable fallbackOnBackPressed;
    private boolean hasEnabledCallbacks;
    private final Consumer<Boolean> onHasEnabledCallbacksChanged;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public final class OnBackPressedEventInput extends NavigationEventInput {
        public OnBackPressedEventInput() {
        }

        public final void backCancelled() {
            dispatchOnBackCancelled();
        }

        public final void backCompleted() {
            dispatchOnBackCompleted();
        }

        public final void backProgressed(NavigationEvent event) {
            kotlin.jvm.internal.s.g(event, "event");
            dispatchOnBackProgressed(event);
        }

        public final void backStarted(NavigationEvent event) {
            kotlin.jvm.internal.s.g(event, "event");
            dispatchOnBackStarted(event);
        }

        @Override // androidx.navigationevent.NavigationEventInput
        public void onHasEnabledHandlersChanged(boolean z10) {
            OnBackPressedDispatcher.this.hasEnabledCallbacks = z10;
            Consumer consumer = OnBackPressedDispatcher.this.onHasEnabledCallbacksChanged;
            if (consumer != null) {
                consumer.accept(Boolean.valueOf(z10));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnBackPressedDispatcher() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void eventDispatcher$lambda$0(OnBackPressedDispatcher onBackPressedDispatcher) {
        Runnable runnable = onBackPressedDispatcher.fallbackOnBackPressed;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @MainThread
    public final void addCallback(OnBackPressedCallback onBackPressedCallback) {
        kotlin.jvm.internal.s.g(onBackPressedCallback, "onBackPressedCallback");
        NavigationEventDispatcher.addHandler$default(this.eventDispatcher, onBackPressedCallback.createNavigationEventHandler$activity(new OnBackPressedCallbackInfo(onBackPressedCallback, null, 2, 0 == true ? 1 : 0)), 0, 2, null);
    }

    @MainThread
    @VisibleForTesting
    public final void dispatchOnBackCancelled() {
        this.eventInput.backCancelled();
    }

    @MainThread
    @VisibleForTesting
    public final void dispatchOnBackProgressed(BackEventCompat backEvent) {
        kotlin.jvm.internal.s.g(backEvent, "backEvent");
        this.eventInput.backProgressed(backEvent.toNavigationEvent());
    }

    @MainThread
    @VisibleForTesting
    public final void dispatchOnBackStarted(BackEventCompat backEvent) {
        kotlin.jvm.internal.s.g(backEvent, "backEvent");
        this.eventInput.backStarted(backEvent.toNavigationEvent());
    }

    public final NavigationEventDispatcher getEventDispatcher$activity() {
        return this.eventDispatcher;
    }

    @MainThread
    public final boolean hasEnabledCallbacks() {
        return this.hasEnabledCallbacks;
    }

    @MainThread
    public final void onBackPressed() {
        this.eventInput.backCompleted();
    }

    @RequiresApi(33)
    public final void setOnBackInvokedDispatcher(OnBackInvokedDispatcher invoker) {
        kotlin.jvm.internal.s.g(invoker, "invoker");
        this.eventDispatcher.addInput(new OnBackInvokedDefaultInput(invoker), 1);
        this.eventDispatcher.addInput(new OnBackInvokedOverlayInput(invoker), 0);
    }

    public OnBackPressedDispatcher(Runnable runnable, Consumer<Boolean> consumer) {
        this.fallbackOnBackPressed = runnable;
        this.onHasEnabledCallbacksChanged = consumer;
        NavigationEventDispatcher navigationEventDispatcher = new NavigationEventDispatcher(new OnBackCompletedFallback() { // from class: androidx.activity.q
            @Override // androidx.navigationevent.OnBackCompletedFallback
            public final void onBackCompletedFallback() {
                OnBackPressedDispatcher.eventDispatcher$lambda$0(this.f197a);
            }
        });
        this.eventDispatcher = navigationEventDispatcher;
        OnBackPressedEventInput onBackPressedEventInput = new OnBackPressedEventInput();
        this.eventInput = onBackPressedEventInput;
        navigationEventDispatcher.addInput(onBackPressedEventInput);
    }

    @MainThread
    public final void addCallback(LifecycleOwner owner, OnBackPressedCallback onBackPressedCallback) {
        kotlin.jvm.internal.s.g(owner, "owner");
        kotlin.jvm.internal.s.g(onBackPressedCallback, "onBackPressedCallback");
        Lifecycle lifecycle = owner.getLifecycle();
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        OnBackPressedCallback.OnBackPressedEventHandler onBackPressedEventHandlerCreateNavigationEventHandler$activity = onBackPressedCallback.createNavigationEventHandler$activity(new OnBackPressedCallbackInfo(onBackPressedCallback, owner));
        if (ActivityFlags.isOnBackPressedLifecycleOrderMaintained) {
            onBackPressedEventHandlerCreateNavigationEventHandler$activity.setLifecycleActive(false);
            NavigationEventDispatcher.addHandler$default(this.eventDispatcher, onBackPressedEventHandlerCreateNavigationEventHandler$activity, 0, 2, null);
        }
        OnBackPressedDispatcher$addCallback$lifecycleObserver$1 onBackPressedDispatcher$addCallback$lifecycleObserver$1 = new OnBackPressedDispatcher$addCallback$lifecycleObserver$1(onBackPressedEventHandlerCreateNavigationEventHandler$activity, this, lifecycle);
        lifecycle.addObserver(onBackPressedDispatcher$addCallback$lifecycleObserver$1);
        onBackPressedCallback.addCloseable$activity(onBackPressedDispatcher$addCallback$lifecycleObserver$1);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }

    public /* synthetic */ OnBackPressedDispatcher(Runnable runnable, int i10, kotlin.jvm.internal.k kVar) {
        this((i10 & 1) != 0 ? null : runnable);
    }
}
