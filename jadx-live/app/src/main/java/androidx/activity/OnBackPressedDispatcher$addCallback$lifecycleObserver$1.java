package androidx.activity;

import androidx.activity.OnBackPressedCallback;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigationevent.NavigationEventDispatcher;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher$addCallback$lifecycleObserver$1 implements LifecycleEventObserver, AutoCloseable {
    final /* synthetic */ OnBackPressedCallback.OnBackPressedEventHandler $eventHandler;
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ OnBackPressedDispatcher this$0;

    public OnBackPressedDispatcher$addCallback$lifecycleObserver$1(OnBackPressedCallback.OnBackPressedEventHandler onBackPressedEventHandler, OnBackPressedDispatcher onBackPressedDispatcher, Lifecycle lifecycle) {
        this.$eventHandler = onBackPressedEventHandler;
        this.this$0 = onBackPressedDispatcher;
        this.$lifecycle = lifecycle;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.$lifecycle.removeObserver(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        kotlin.jvm.internal.s.g(source, "source");
        kotlin.jvm.internal.s.g(event, "event");
        if (ActivityFlags.isOnBackPressedLifecycleOrderMaintained) {
            if (event == Lifecycle.Event.ON_START) {
                this.$eventHandler.setLifecycleActive(true);
            } else if (event == Lifecycle.Event.ON_STOP) {
                this.$eventHandler.setLifecycleActive(false);
            }
        } else if (event == Lifecycle.Event.ON_START) {
            NavigationEventDispatcher.addHandler$default(this.this$0.getEventDispatcher$activity(), this.$eventHandler, 0, 2, null);
        } else if (event == Lifecycle.Event.ON_STOP) {
            this.$eventHandler.remove();
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.$eventHandler.remove();
            this.$lifecycle.removeObserver(this);
        }
    }
}
