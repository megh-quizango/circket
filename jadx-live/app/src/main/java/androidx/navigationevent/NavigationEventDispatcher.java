package androidx.navigationevent;

import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import e9.i0;
import e9.m0;
import e9.q;
import ha.l1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavigationEventDispatcher {
    public static final Companion Companion = new Companion(null);
    public static final int PRIORITY_DEFAULT = 1;
    public static final int PRIORITY_OVERLAY = 0;
    private final Set<NavigationEventDispatcher> childDispatchers;
    private final Set<NavigationEventHandler<?>> handlers;
    private final Set<NavigationEventInput> inputs;
    private boolean isDisposed;
    private boolean isEnabled;
    private final OnBackCompletedFallback onBackCompletedFallback;
    private NavigationEventDispatcher parent;
    private final NavigationEventProcessor sharedProcessor;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface Priority {
    }

    private NavigationEventDispatcher(NavigationEventDispatcher navigationEventDispatcher, OnBackCompletedFallback onBackCompletedFallback) {
        NavigationEventProcessor navigationEventProcessor;
        this.parent = navigationEventDispatcher;
        this.onBackCompletedFallback = onBackCompletedFallback;
        this.isEnabled = true;
        this.sharedProcessor = (navigationEventDispatcher == null || (navigationEventProcessor = navigationEventDispatcher.sharedProcessor) == null) ? new NavigationEventProcessor() : navigationEventProcessor;
        this.childDispatchers = new LinkedHashSet();
        this.handlers = new LinkedHashSet();
        this.inputs = new LinkedHashSet();
        NavigationEventDispatcher navigationEventDispatcher2 = this.parent;
        if (navigationEventDispatcher2 != null) {
            navigationEventDispatcher2.childDispatchers.add(this);
        }
    }

    public static /* synthetic */ void addHandler$default(NavigationEventDispatcher navigationEventDispatcher, NavigationEventHandler navigationEventHandler, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        navigationEventDispatcher.addHandler(navigationEventHandler, i10);
    }

    private final void checkInvariants() {
        if (isDisposed()) {
            throw new IllegalStateException("This NavigationEventDispatcher has already been disposed and cannot be used.");
        }
    }

    private final boolean isDisposed() {
        NavigationEventDispatcher navigationEventDispatcher = this.parent;
        if (navigationEventDispatcher == null || !navigationEventDispatcher.isDisposed()) {
            return this.isDisposed;
        }
        return true;
    }

    @MainThread
    public final void addHandler(NavigationEventHandler<?> handler) {
        s.g(handler, "handler");
        addHandler$default(this, handler, 0, 2, null);
    }

    @MainThread
    public final void addInput(NavigationEventInput input) {
        s.g(input, "input");
        checkInvariants();
        if (this.inputs.add(input)) {
            this.sharedProcessor.addInput(this, input, -1);
        }
    }

    public final void dispatchOnCancelled$navigationevent(NavigationEventInput input, int i10) {
        s.g(input, "input");
        checkInvariants();
        if (isEnabled()) {
            this.sharedProcessor.dispatchOnCancelled(input, i10);
        }
    }

    public final void dispatchOnCompleted$navigationevent(NavigationEventInput input, int i10) {
        s.g(input, "input");
        checkInvariants();
        if (isEnabled()) {
            this.sharedProcessor.dispatchOnCompleted(input, i10, this.onBackCompletedFallback);
        }
    }

    public final void dispatchOnProgressed$navigationevent(NavigationEventInput input, int i10, NavigationEvent event) {
        s.g(input, "input");
        s.g(event, "event");
        checkInvariants();
        if (isEnabled()) {
            this.sharedProcessor.dispatchOnProgressed(input, i10, event);
        }
    }

    public final void dispatchOnStarted$navigationevent(NavigationEventInput input, int i10, NavigationEvent navigationEvent) {
        s.g(input, "input");
        checkInvariants();
        if (isEnabled()) {
            this.sharedProcessor.dispatchOnStarted(input, i10, navigationEvent);
        }
    }

    @MainThread
    public final void dispose() {
        Set<NavigationEventDispatcher> set;
        checkInvariants();
        this.isDisposed = true;
        q qVar = new q();
        qVar.addLast(this);
        while (!qVar.isEmpty()) {
            NavigationEventDispatcher navigationEventDispatcher = (NavigationEventDispatcher) qVar.removeFirst();
            navigationEventDispatcher.isDisposed = true;
            i0.r(navigationEventDispatcher.childDispatchers, qVar);
            Iterator it = m0.S(navigationEventDispatcher.inputs).iterator();
            while (it.hasNext()) {
                this.sharedProcessor.removeInput((NavigationEventInput) it.next());
            }
            navigationEventDispatcher.inputs.clear();
            Iterator it2 = m0.S(navigationEventDispatcher.handlers).iterator();
            while (it2.hasNext()) {
                ((NavigationEventHandler) it2.next()).remove();
            }
            navigationEventDispatcher.handlers.clear();
            navigationEventDispatcher.childDispatchers.clear();
            NavigationEventDispatcher navigationEventDispatcher2 = navigationEventDispatcher.parent;
            if (navigationEventDispatcher2 != null && (set = navigationEventDispatcher2.childDispatchers) != null) {
                set.remove(navigationEventDispatcher);
            }
            navigationEventDispatcher.parent = null;
        }
    }

    public final Set<NavigationEventDispatcher> getChildDispatchers$navigationevent() {
        return this.childDispatchers;
    }

    public final l1 getHistory() {
        return this.sharedProcessor.getHistory();
    }

    public final NavigationEventProcessor getSharedProcessor$navigationevent() {
        return this.sharedProcessor;
    }

    public final l1 getTransitionState() {
        return this.sharedProcessor.getTransitionState();
    }

    public final boolean isEnabled() {
        NavigationEventDispatcher navigationEventDispatcher = this.parent;
        if (navigationEventDispatcher == null || navigationEventDispatcher.isEnabled()) {
            return this.isEnabled;
        }
        return false;
    }

    public final void removeHandler$navigationevent(NavigationEventHandler<?> handler) {
        s.g(handler, "handler");
        if (this.handlers.remove(handler)) {
            this.sharedProcessor.removeHandler(handler);
        }
    }

    @MainThread
    public final void removeInput(NavigationEventInput input) {
        s.g(input, "input");
        checkInvariants();
        if (this.inputs.remove(input)) {
            this.sharedProcessor.removeInput(input);
        }
    }

    public final void setEnabled(boolean z10) {
        checkInvariants();
        if (this.isEnabled == z10) {
            return;
        }
        this.isEnabled = z10;
        this.sharedProcessor.refreshEnabledHandlers();
    }

    @MainThread
    public final void addHandler(NavigationEventHandler<?> handler, int i10) {
        s.g(handler, "handler");
        checkInvariants();
        if (this.handlers.add(handler)) {
            this.sharedProcessor.addHandler(this, handler, i10);
        }
    }

    @MainThread
    public final void addInput(NavigationEventInput input, int i10) {
        s.g(input, "input");
        checkInvariants();
        if (i10 != 1 && i10 != 0) {
            throw new IllegalArgumentException(a5.a.h(i10, "Unsupported priority value: ").toString());
        }
        if (this.inputs.add(input)) {
            this.sharedProcessor.addInput(this, input, i10);
        }
    }

    public NavigationEventDispatcher() {
        this(null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationEventDispatcher(OnBackCompletedFallback onBackCompletedFallback) {
        this(null, onBackCompletedFallback);
        s.g(onBackCompletedFallback, "onBackCompletedFallback");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationEventDispatcher(NavigationEventDispatcher parent) {
        this(parent, null);
        s.g(parent, "parent");
    }
}
