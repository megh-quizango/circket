package androidx.navigationevent;

import androidx.annotation.EmptySuper;
import androidx.navigationevent.NavigationEventInfo;
import androidx.navigationevent.NavigationEventTransitionState;
import e9.p0;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class NavigationEventHandler<T extends NavigationEventInfo> {
    private List<? extends T> backInfo;
    private T currentInfo;
    private NavigationEventDispatcher dispatcher;
    private List<? extends T> forwardInfo;
    private boolean isBackEnabled;
    private boolean isForwardEnabled;
    private NavigationEventTransitionState transitionState;

    public NavigationEventHandler(T initialInfo, boolean z10, boolean z11) {
        s.g(initialInfo, "initialInfo");
        this.currentInfo = initialInfo;
        p0 p0Var = p0.f1915j;
        this.backInfo = p0Var;
        this.forwardInfo = p0Var;
        this.transitionState = NavigationEventTransitionState.Idle.INSTANCE;
        this.isBackEnabled = z10;
        this.isForwardEnabled = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setInfo$default(NavigationEventHandler navigationEventHandler, NavigationEventInfo navigationEventInfo, List list, List list2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setInfo");
        }
        int i11 = i10 & 2;
        p0 p0Var = p0.f1915j;
        if (i11 != 0) {
            list = p0Var;
        }
        if ((i10 & 4) != 0) {
            list2 = p0Var;
        }
        navigationEventHandler.setInfo(navigationEventInfo, list, list2);
    }

    public final void doOnBackCancelled$navigationevent() {
        this.transitionState = NavigationEventTransitionState.Idle.INSTANCE;
        onBackCancelled();
    }

    public final void doOnBackCompleted$navigationevent() {
        this.transitionState = NavigationEventTransitionState.Idle.INSTANCE;
        onBackCompleted();
    }

    public final void doOnBackProgressed$navigationevent(NavigationEvent event) {
        s.g(event, "event");
        this.transitionState = new NavigationEventTransitionState.InProgress(event, -1);
        onBackProgressed(event);
    }

    public final void doOnBackStarted$navigationevent(NavigationEvent event) {
        s.g(event, "event");
        this.transitionState = new NavigationEventTransitionState.InProgress(event, -1);
        onBackStarted(event);
    }

    public final void doOnForwardCancelled$navigationevent() {
        this.transitionState = NavigationEventTransitionState.Idle.INSTANCE;
        onForwardCancelled();
    }

    public final void doOnForwardCompleted$navigationevent() {
        this.transitionState = NavigationEventTransitionState.Idle.INSTANCE;
        onForwardCompleted();
    }

    public final void doOnForwardProgressed$navigationevent(NavigationEvent event) {
        s.g(event, "event");
        this.transitionState = new NavigationEventTransitionState.InProgress(event, 1);
        onForwardProgressed(event);
    }

    public final void doOnForwardStarted$navigationevent(NavigationEvent event) {
        s.g(event, "event");
        this.transitionState = new NavigationEventTransitionState.InProgress(event, 1);
        onForwardStarted(event);
    }

    public final List<T> getBackInfo() {
        return this.backInfo;
    }

    public final T getCurrentInfo() {
        return this.currentInfo;
    }

    public final NavigationEventDispatcher getDispatcher$navigationevent() {
        return this.dispatcher;
    }

    public final List<T> getForwardInfo() {
        return this.forwardInfo;
    }

    public final NavigationEventTransitionState getTransitionState() {
        return this.transitionState;
    }

    public final boolean isBackEnabled() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null || navigationEventDispatcher.isEnabled()) {
            return this.isBackEnabled;
        }
        return false;
    }

    public final boolean isForwardEnabled() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null || navigationEventDispatcher.isEnabled()) {
            return this.isForwardEnabled;
        }
        return false;
    }

    @EmptySuper
    public void onBackCancelled() {
    }

    @EmptySuper
    public void onBackCompleted() {
        throw new UnsupportedOperationException("A handler that receives a 'backCompleted' event must override 'onBackCompleted()' to handle the callback.");
    }

    @EmptySuper
    public void onBackProgressed(NavigationEvent event) {
        s.g(event, "event");
    }

    @EmptySuper
    public void onBackStarted(NavigationEvent event) {
        s.g(event, "event");
    }

    @EmptySuper
    public void onForwardCancelled() {
    }

    @EmptySuper
    public void onForwardCompleted() {
        throw new UnsupportedOperationException("A handler that receives a 'forwardCompleted' event must override 'onForwardCompleted()' to handle the callback.");
    }

    @EmptySuper
    public void onForwardProgressed(NavigationEvent event) {
        s.g(event, "event");
    }

    @EmptySuper
    public void onForwardStarted(NavigationEvent event) {
        s.g(event, "event");
    }

    public final void remove() {
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher != null) {
            navigationEventDispatcher.removeHandler$navigationevent(this);
        }
    }

    public final void setBackEnabled(boolean z10) {
        NavigationEventProcessor sharedProcessor$navigationevent;
        if (this.isBackEnabled == z10) {
            return;
        }
        this.isBackEnabled = z10;
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null || (sharedProcessor$navigationevent = navigationEventDispatcher.getSharedProcessor$navigationevent()) == null) {
            return;
        }
        sharedProcessor$navigationevent.refreshEnabledHandlers();
    }

    public final void setDispatcher$navigationevent(NavigationEventDispatcher navigationEventDispatcher) {
        this.dispatcher = navigationEventDispatcher;
    }

    public final void setForwardEnabled(boolean z10) {
        NavigationEventProcessor sharedProcessor$navigationevent;
        if (this.isForwardEnabled == z10) {
            return;
        }
        this.isForwardEnabled = z10;
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null || (sharedProcessor$navigationevent = navigationEventDispatcher.getSharedProcessor$navigationevent()) == null) {
            return;
        }
        sharedProcessor$navigationevent.refreshEnabledHandlers();
    }

    public final void setInfo(T currentInfo) {
        s.g(currentInfo, "currentInfo");
        setInfo$default(this, currentInfo, null, null, 6, null);
    }

    public final void setInfo(T currentInfo, List<? extends T> backInfo) {
        s.g(currentInfo, "currentInfo");
        s.g(backInfo, "backInfo");
        setInfo$default(this, currentInfo, backInfo, null, 4, null);
    }

    public final void setInfo(T currentInfo, List<? extends T> backInfo, List<? extends T> forwardInfo) {
        NavigationEventProcessor sharedProcessor$navigationevent;
        s.g(currentInfo, "currentInfo");
        s.g(backInfo, "backInfo");
        s.g(forwardInfo, "forwardInfo");
        this.currentInfo = currentInfo;
        this.backInfo = backInfo;
        this.forwardInfo = forwardInfo;
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null || (sharedProcessor$navigationevent = navigationEventDispatcher.getSharedProcessor$navigationevent()) == null) {
            return;
        }
        sharedProcessor$navigationevent.updateEnabledHandlerInfo$navigationevent(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationEventHandler(T initialInfo, boolean z10) {
        this(initialInfo, z10, false);
        s.g(initialInfo, "initialInfo");
    }
}
