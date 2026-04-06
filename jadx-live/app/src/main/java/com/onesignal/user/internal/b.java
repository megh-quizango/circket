package com.onesignal.user.internal;

import c8.g;
import com.onesignal.common.modeling.i;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends d implements c8.b {
    private final com.onesignal.common.events.b changeHandlersNotifier;
    private g savedState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a8.d model) {
        super(model);
        s.g(model, "model");
        this.changeHandlersNotifier = new com.onesignal.common.events.b();
        this.savedState = fetchState();
    }

    private final g fetchState() {
        return new g(getId(), getToken(), getOptedIn());
    }

    @Override // c8.b
    public void addObserver(c8.c observer) {
        s.g(observer, "observer");
        this.changeHandlersNotifier.subscribe(observer);
    }

    public final com.onesignal.common.events.b getChangeHandlersNotifier() {
        return this.changeHandlersNotifier;
    }

    @Override // c8.b
    public boolean getOptedIn() {
        return getModel().getOptedIn() && getModel().getStatus() != a8.f.NO_PERMISSION;
    }

    public final g getSavedState() {
        return this.savedState;
    }

    @Override // c8.b
    public String getToken() {
        return getModel().getAddress();
    }

    @Override // c8.b
    public void optIn() {
        i.setBooleanProperty$default(getModel(), "optedIn", true, null, true, 4, null);
    }

    @Override // c8.b
    public void optOut() {
        getModel().setOptedIn(false);
    }

    public final g refreshState() {
        g gVarFetchState = fetchState();
        this.savedState = gVarFetchState;
        return gVarFetchState;
    }

    @Override // c8.b
    public void removeObserver(c8.c observer) {
        s.g(observer, "observer");
        this.changeHandlersNotifier.unsubscribe(observer);
    }
}
