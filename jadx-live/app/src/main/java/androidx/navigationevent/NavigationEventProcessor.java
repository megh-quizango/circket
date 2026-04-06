package androidx.navigationevent;

import androidx.navigationevent.NavigationEventTransitionState;
import e9.q;
import ha.l1;
import ha.m;
import ha.n1;
import ha.o1;
import ha.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavigationEventProcessor {
    private final v0 _history;
    private final v0 _transitionState;
    private final q defaultHandlers;
    private final Set<NavigationEventInput> defaultInputs;
    private boolean hasEnabledAnyHandlers;
    private boolean hasEnabledDefaultHandlers;
    private boolean hasEnabledOverlayHandlers;
    private final l1 history;
    private int inProgressDirection;
    private NavigationEventHandler<?> inProgressHandler;
    private NavigationEventInput inProgressInput;
    private final q overlayHandlers;
    private final Set<NavigationEventInput> overlayInputs;
    private final l1 transitionState;
    private final Set<NavigationEventInput> unspecifiedInputs;

    public NavigationEventProcessor() {
        n1 n1VarA = o1.a(NavigationEventTransitionState.Idle.INSTANCE);
        this._transitionState = n1VarA;
        this.transitionState = m.b(n1VarA);
        n1 n1VarA2 = o1.a(new NavigationEventHistory());
        this._history = n1VarA2;
        this.history = m.b(n1VarA2);
        this.overlayHandlers = new q();
        this.defaultHandlers = new q();
        this.unspecifiedInputs = new LinkedHashSet();
        this.defaultInputs = new LinkedHashSet();
        this.overlayInputs = new LinkedHashSet();
    }

    public static /* synthetic */ void addHandler$default(NavigationEventProcessor navigationEventProcessor, NavigationEventDispatcher navigationEventDispatcher, NavigationEventHandler navigationEventHandler, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 1;
        }
        navigationEventProcessor.addHandler(navigationEventDispatcher, navigationEventHandler, i10);
    }

    public static /* synthetic */ void dispatchOnStarted$default(NavigationEventProcessor navigationEventProcessor, NavigationEventInput navigationEventInput, int i10, NavigationEvent navigationEvent, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            navigationEvent = null;
        }
        navigationEventProcessor.dispatchOnStarted(navigationEventInput, i10, navigationEvent);
    }

    private final NavigationEventHandler<?> findHandler(c cVar) {
        Object obj;
        Object next;
        Iterator<E> it = this.overlayHandlers.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Boolean) cVar.invoke(next)).booleanValue()) {
                break;
            }
        }
        NavigationEventHandler<?> navigationEventHandler = (NavigationEventHandler) next;
        if (navigationEventHandler != null) {
            return navigationEventHandler;
        }
        Iterator<E> it2 = this.defaultHandlers.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((Boolean) cVar.invoke(next2)).booleanValue()) {
                obj = next2;
                break;
            }
        }
        return (NavigationEventHandler) obj;
    }

    private static /* synthetic */ void getInProgressDirection$annotations() {
    }

    private final List<NavigationEventInfo> resolveCombinedBackInfo() {
        ArrayList arrayList = new ArrayList();
        for (NavigationEventHandler navigationEventHandler : this.overlayHandlers) {
            if (navigationEventHandler.isBackEnabled() && !navigationEventHandler.getBackInfo().isEmpty()) {
                arrayList.addAll(navigationEventHandler.getBackInfo());
            }
        }
        for (NavigationEventHandler navigationEventHandler2 : this.defaultHandlers) {
            if (navigationEventHandler2.isBackEnabled() && !navigationEventHandler2.getBackInfo().isEmpty()) {
                arrayList.addAll(navigationEventHandler2.getBackInfo());
            }
        }
        return arrayList;
    }

    private final NavigationEventHandler<?> resolveEnabledHandler(int i10) {
        Object next;
        Object next2;
        Object next3;
        Object obj = null;
        if (i10 == -1) {
            Iterator<E> it = this.overlayHandlers.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((NavigationEventHandler) next).isBackEnabled()) {
                    break;
                }
            }
            NavigationEventHandler<?> navigationEventHandler = (NavigationEventHandler) next;
            if (navigationEventHandler != null) {
                return navigationEventHandler;
            }
            Iterator<E> it2 = this.defaultHandlers.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next4 = it2.next();
                if (((NavigationEventHandler) next4).isBackEnabled()) {
                    obj = next4;
                    break;
                }
            }
            return (NavigationEventHandler) obj;
        }
        if (i10 == 0) {
            Iterator<E> it3 = this.overlayHandlers.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                NavigationEventHandler navigationEventHandler2 = (NavigationEventHandler) next2;
                if (navigationEventHandler2.isBackEnabled() || navigationEventHandler2.isForwardEnabled()) {
                    break;
                }
            }
            NavigationEventHandler<?> navigationEventHandler3 = (NavigationEventHandler) next2;
            if (navigationEventHandler3 != null) {
                return navigationEventHandler3;
            }
            for (Object obj2 : this.defaultHandlers) {
                NavigationEventHandler navigationEventHandler4 = (NavigationEventHandler) obj2;
                if (navigationEventHandler4.isBackEnabled() || navigationEventHandler4.isForwardEnabled()) {
                    obj = obj2;
                    break;
                }
            }
            return (NavigationEventHandler) obj;
        }
        if (i10 != 1) {
            throw new IllegalStateException(("Unsupported direction: '" + i10 + "'.").toString());
        }
        Iterator<E> it4 = this.overlayHandlers.iterator();
        while (true) {
            if (!it4.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it4.next();
            if (((NavigationEventHandler) next3).isForwardEnabled()) {
                break;
            }
        }
        NavigationEventHandler<?> navigationEventHandler5 = (NavigationEventHandler) next3;
        if (navigationEventHandler5 != null) {
            return navigationEventHandler5;
        }
        Iterator<E> it5 = this.defaultHandlers.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next5 = it5.next();
            if (((NavigationEventHandler) next5).isForwardEnabled()) {
                obj = next5;
                break;
            }
        }
        return (NavigationEventHandler) obj;
    }

    public static /* synthetic */ NavigationEventHandler resolveEnabledHandler$default(NavigationEventProcessor navigationEventProcessor, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return navigationEventProcessor.resolveEnabledHandler(i10);
    }

    public final void addHandler(NavigationEventDispatcher dispatcher, NavigationEventHandler<?> handler, int i10) {
        s.g(dispatcher, "dispatcher");
        s.g(handler, "handler");
        if (handler.getDispatcher$navigationevent() != null) {
            throw new IllegalArgumentException(("Handler '" + handler + "' is already registered with a dispatcher").toString());
        }
        if (i10 == 0) {
            this.overlayHandlers.addFirst(handler);
        } else {
            if (i10 != 1) {
                throw new IllegalArgumentException(a5.a.h(i10, "Unsupported priority value: "));
            }
            this.defaultHandlers.addFirst(handler);
        }
        handler.setDispatcher$navigationevent(dispatcher);
        refreshEnabledHandlers();
    }

    public final void addInput(NavigationEventDispatcher dispatcher, NavigationEventInput input, int i10) {
        s.g(dispatcher, "dispatcher");
        s.g(input, "input");
        if (input.getDispatcher$navigationevent() == null) {
            (i10 != 0 ? i10 != 1 ? this.unspecifiedInputs : this.defaultInputs : this.overlayInputs).add(input);
            input.setDispatcher$navigationevent(dispatcher);
            input.doOnAdded$navigationevent(dispatcher);
            input.doOnHistoryChanged$navigationevent((NavigationEventHistory) this.history.getValue());
            input.doOnHasEnabledHandlersChanged$navigationevent(i10 != 0 ? i10 != 1 ? this.hasEnabledAnyHandlers : this.hasEnabledDefaultHandlers : this.hasEnabledOverlayHandlers);
            return;
        }
        throw new IllegalArgumentException(("Input '" + input + "' is already added to dispatcher " + input.getDispatcher$navigationevent() + '.').toString());
    }

    public final void dispatchOnCancelled(NavigationEventInput input, int i10) {
        s.g(input, "input");
        if (input.equals(this.inProgressInput) && i10 == this.inProgressDirection) {
            NavigationEventHandler<?> navigationEventHandlerResolveEnabledHandler = this.inProgressHandler;
            if (navigationEventHandlerResolveEnabledHandler == null) {
                navigationEventHandlerResolveEnabledHandler = resolveEnabledHandler(i10);
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
            if (i10 != -1) {
                if (i10 == 1 && navigationEventHandlerResolveEnabledHandler != null) {
                    navigationEventHandlerResolveEnabledHandler.doOnForwardCancelled$navigationevent();
                }
            } else if (navigationEventHandlerResolveEnabledHandler != null) {
                navigationEventHandlerResolveEnabledHandler.doOnBackCancelled$navigationevent();
            }
            ((n1) this._transitionState).i(NavigationEventTransitionState.Idle.INSTANCE);
        }
    }

    public final void dispatchOnCompleted(NavigationEventInput input, int i10, OnBackCompletedFallback onBackCompletedFallback) {
        s.g(input, "input");
        if (input.equals(this.inProgressInput) && i10 == this.inProgressDirection) {
            NavigationEventHandler<?> navigationEventHandlerResolveEnabledHandler = this.inProgressHandler;
            if (navigationEventHandlerResolveEnabledHandler == null) {
                navigationEventHandlerResolveEnabledHandler = resolveEnabledHandler(i10);
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
            if (i10 != -1) {
                if (i10 == 1 && navigationEventHandlerResolveEnabledHandler != null) {
                    navigationEventHandlerResolveEnabledHandler.doOnForwardCompleted$navigationevent();
                }
            } else if (navigationEventHandlerResolveEnabledHandler != null) {
                navigationEventHandlerResolveEnabledHandler.doOnBackCompleted$navigationevent();
            } else if (onBackCompletedFallback != null) {
                onBackCompletedFallback.onBackCompletedFallback();
            }
            ((n1) this._transitionState).i(NavigationEventTransitionState.Idle.INSTANCE);
        }
    }

    public final void dispatchOnProgressed(NavigationEventInput input, int i10, NavigationEvent event) {
        s.g(input, "input");
        s.g(event, "event");
        if (input.equals(this.inProgressInput) && i10 == this.inProgressDirection) {
            NavigationEventHandler<?> navigationEventHandlerResolveEnabledHandler = this.inProgressHandler;
            if (navigationEventHandlerResolveEnabledHandler == null) {
                navigationEventHandlerResolveEnabledHandler = resolveEnabledHandler(i10);
            }
            if (i10 != -1) {
                if (i10 == 1 && navigationEventHandlerResolveEnabledHandler != null) {
                    navigationEventHandlerResolveEnabledHandler.doOnForwardProgressed$navigationevent(event);
                }
            } else if (navigationEventHandlerResolveEnabledHandler != null) {
                navigationEventHandlerResolveEnabledHandler.doOnBackProgressed$navigationevent(event);
            }
            ((n1) this._transitionState).j(null, new NavigationEventTransitionState.InProgress(event, i10));
        }
    }

    public final void dispatchOnStarted(NavigationEventInput input, int i10, NavigationEvent navigationEvent) {
        s.g(input, "input");
        if (this.inProgressDirection != 0) {
            return;
        }
        NavigationEventHandler<?> navigationEventHandlerResolveEnabledHandler = resolveEnabledHandler(i10);
        this.inProgressHandler = navigationEventHandlerResolveEnabledHandler;
        this.inProgressDirection = i10;
        this.inProgressInput = input;
        if (navigationEvent != null) {
            if (i10 != -1) {
                if (i10 == 1 && navigationEventHandlerResolveEnabledHandler != null) {
                    navigationEventHandlerResolveEnabledHandler.doOnForwardStarted$navigationevent(navigationEvent);
                }
            } else if (navigationEventHandlerResolveEnabledHandler != null) {
                navigationEventHandlerResolveEnabledHandler.doOnBackStarted$navigationevent(navigationEvent);
            }
            ((n1) this._transitionState).j(null, new NavigationEventTransitionState.InProgress(navigationEvent, i10));
        }
    }

    public final l1 getHistory() {
        return this.history;
    }

    public final l1 getTransitionState() {
        return this.transitionState;
    }

    public final void refreshEnabledHandlers() {
        boolean z10;
        boolean z11;
        q<NavigationEventHandler> qVar = this.overlayHandlers;
        if (qVar == null || !qVar.isEmpty()) {
            for (NavigationEventHandler navigationEventHandler : qVar) {
                if (navigationEventHandler.isBackEnabled() || navigationEventHandler.isForwardEnabled()) {
                    z10 = true;
                    break;
                }
            }
            z10 = false;
        } else {
            z10 = false;
        }
        q<NavigationEventHandler> qVar2 = this.defaultHandlers;
        if (qVar2 == null || !qVar2.isEmpty()) {
            for (NavigationEventHandler navigationEventHandler2 : qVar2) {
                if (navigationEventHandler2.isBackEnabled() || navigationEventHandler2.isForwardEnabled()) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
        } else {
            z11 = false;
        }
        boolean z12 = z10 || z11;
        boolean z13 = this.hasEnabledOverlayHandlers != z10;
        boolean z14 = this.hasEnabledDefaultHandlers != z11;
        boolean z15 = this.hasEnabledAnyHandlers != z12;
        if (z13) {
            Iterator<NavigationEventInput> it = this.overlayInputs.iterator();
            while (it.hasNext()) {
                it.next().doOnHasEnabledHandlersChanged$navigationevent(z10);
            }
        }
        if (z14) {
            Iterator<NavigationEventInput> it2 = this.defaultInputs.iterator();
            while (it2.hasNext()) {
                it2.next().doOnHasEnabledHandlersChanged$navigationevent(z11);
            }
        }
        if (z15) {
            Iterator<NavigationEventInput> it3 = this.unspecifiedInputs.iterator();
            while (it3.hasNext()) {
                it3.next().doOnHasEnabledHandlersChanged$navigationevent(z12);
            }
        }
        this.hasEnabledOverlayHandlers = z10;
        this.hasEnabledDefaultHandlers = z11;
        this.hasEnabledAnyHandlers = z12;
        NavigationEventHandler<?> navigationEventHandlerResolveEnabledHandler$default = this.inProgressHandler;
        if (navigationEventHandlerResolveEnabledHandler$default == null) {
            navigationEventHandlerResolveEnabledHandler$default = resolveEnabledHandler$default(this, 0, 1, null);
        }
        updateEnabledHandlerInfo$navigationevent(navigationEventHandlerResolveEnabledHandler$default);
    }

    public final void removeHandler(NavigationEventHandler<?> handler) {
        s.g(handler, "handler");
        if (handler.equals(this.inProgressHandler)) {
            int i10 = this.inProgressDirection;
            if (i10 == -1) {
                handler.doOnBackCancelled$navigationevent();
            } else if (i10 == 1) {
                handler.doOnForwardCancelled$navigationevent();
            }
            this.inProgressHandler = null;
            this.inProgressDirection = 0;
            this.inProgressInput = null;
        }
        this.overlayHandlers.remove(handler);
        this.defaultHandlers.remove(handler);
        handler.setDispatcher$navigationevent(null);
        refreshEnabledHandlers();
    }

    public final void removeInput(NavigationEventInput input) {
        s.g(input, "input");
        this.overlayInputs.remove(input);
        this.defaultInputs.remove(input);
        this.unspecifiedInputs.remove(input);
        input.setDispatcher$navigationevent(null);
        input.doOnRemoved$navigationevent();
    }

    public final void updateEnabledHandlerInfo$navigationevent(NavigationEventHandler<?> navigationEventHandler) {
        NavigationEventHistory navigationEventHistory;
        NavigationEventHandler<?> navigationEventHandlerResolveEnabledHandler$default = this.inProgressHandler;
        if (navigationEventHandlerResolveEnabledHandler$default == null) {
            navigationEventHandlerResolveEnabledHandler$default = resolveEnabledHandler$default(this, 0, 1, null);
        }
        if (s.b(navigationEventHandlerResolveEnabledHandler$default, navigationEventHandler)) {
            if (navigationEventHandlerResolveEnabledHandler$default == null) {
                navigationEventHistory = new NavigationEventHistory();
            } else {
                navigationEventHistory = new NavigationEventHistory(navigationEventHandlerResolveEnabledHandler$default.getCurrentInfo(), resolveCombinedBackInfo(), navigationEventHandlerResolveEnabledHandler$default.getForwardInfo());
            }
            if (s.b((NavigationEventHistory) ((n1) this._history).getValue(), navigationEventHistory)) {
                return;
            }
            ((n1) this._history).j(null, navigationEventHistory);
            Iterator<NavigationEventInput> it = this.overlayInputs.iterator();
            while (it.hasNext()) {
                it.next().doOnHistoryChanged$navigationevent(navigationEventHistory);
            }
            Iterator<NavigationEventInput> it2 = this.defaultInputs.iterator();
            while (it2.hasNext()) {
                it2.next().doOnHistoryChanged$navigationevent(navigationEventHistory);
            }
            Iterator<NavigationEventInput> it3 = this.unspecifiedInputs.iterator();
            while (it3.hasNext()) {
                it3.next().doOnHistoryChanged$navigationevent(navigationEventHistory);
            }
        }
    }
}
