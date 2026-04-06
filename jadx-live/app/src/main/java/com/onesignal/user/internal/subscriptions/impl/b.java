package com.onesignal.user.internal.subscriptions.impl;

import a8.e;
import a8.g;
import android.os.Build;
import c5.f;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.h;
import com.onesignal.common.modeling.i;
import com.onesignal.common.modeling.j;
import d9.o;
import d9.r0;
import e9.m0;
import e9.p0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements a8.b, com.onesignal.common.modeling.d, q7.a {
    private final f _applicationService;
    private final q7.b _sessionService;
    private final e _subscriptionModelStore;
    private final com.onesignal.common.events.b events;
    private a8.c subscriptions;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends t implements s9.c {
        final /* synthetic */ c8.e $subscription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c8.e eVar) {
            super(1);
            this.$subscription = eVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((a8.a) obj);
            return r0.f1833a;
        }

        public final void invoke(a8.a it) {
            s.g(it, "it");
            it.onSubscriptionAdded(this.$subscription);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.subscriptions.impl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0224b extends t implements s9.c {
        final /* synthetic */ c8.e $subscription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0224b(c8.e eVar) {
            super(1);
            this.$subscription = eVar;
        }

        @Override // s9.c
        public /* synthetic */ Object invoke(Object obj) {
            if (obj != null) {
                throw new ClassCastException();
            }
            invoke((c8.c) null);
            return r0.f1833a;
        }

        public final void invoke(c8.c it) {
            s.g(it, "it");
            new c8.f(((com.onesignal.user.internal.b) this.$subscription).getSavedState(), ((com.onesignal.user.internal.b) this.$subscription).refreshState());
            it.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends t implements s9.c {
        final /* synthetic */ j $args;
        final /* synthetic */ c8.e $subscription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(c8.e eVar, j jVar) {
            super(1);
            this.$subscription = eVar;
            this.$args = jVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((a8.a) obj);
            return r0.f1833a;
        }

        public final void invoke(a8.a it) {
            s.g(it, "it");
            it.onSubscriptionChanged(this.$subscription, this.$args);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends t implements s9.c {
        final /* synthetic */ c8.e $subscription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c8.e eVar) {
            super(1);
            this.$subscription = eVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((a8.a) obj);
            return r0.f1833a;
        }

        public final void invoke(a8.a it) {
            s.g(it, "it");
            it.onSubscriptionRemoved(this.$subscription);
        }
    }

    public b(f _applicationService, q7.b _sessionService, e _subscriptionModelStore) {
        s.g(_applicationService, "_applicationService");
        s.g(_sessionService, "_sessionService");
        s.g(_subscriptionModelStore, "_subscriptionModelStore");
        this._applicationService = _applicationService;
        this._sessionService = _sessionService;
        this._subscriptionModelStore = _subscriptionModelStore;
        this.events = new com.onesignal.common.events.b();
        this.subscriptions = new a8.c(p0.f1915j, new com.onesignal.user.internal.e());
        Iterator<i> it = _subscriptionModelStore.list().iterator();
        while (it.hasNext()) {
            createSubscriptionAndAddToSubscriptionList((a8.d) it.next());
        }
        this._subscriptionModelStore.subscribe((com.onesignal.common.modeling.d) this);
        this._sessionService.subscribe(this);
    }

    private final void addSubscriptionToModels(g gVar, String str, a8.f fVar) {
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "SubscriptionManager.addSubscription(type: " + gVar + ", address: " + str + ')');
        a8.d dVar = new a8.d();
        dVar.setId(com.onesignal.common.d.INSTANCE.createLocalId());
        dVar.setOptedIn(true);
        dVar.setType(gVar);
        dVar.setAddress(str);
        if (fVar == null) {
            fVar = a8.f.SUBSCRIBED;
        }
        dVar.setStatus(fVar);
        com.onesignal.common.modeling.b.add$default(this._subscriptionModelStore, dVar, null, 2, null);
    }

    public static /* synthetic */ void addSubscriptionToModels$default(b bVar, g gVar, String str, a8.f fVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            fVar = null;
        }
        bVar.addSubscriptionToModels(gVar, str, fVar);
    }

    private final void createSubscriptionAndAddToSubscriptionList(a8.d dVar) {
        c8.e eVarCreateSubscriptionFromModel = createSubscriptionFromModel(dVar);
        ArrayList arrayListT = m0.T(getSubscriptions().getCollection());
        if (dVar.getType() == g.PUSH) {
            c8.b push = getSubscriptions().getPush();
            s.e(push, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription");
            com.onesignal.user.internal.b bVar = (com.onesignal.user.internal.b) push;
            s.e(eVarCreateSubscriptionFromModel, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription");
            ((com.onesignal.user.internal.b) eVarCreateSubscriptionFromModel).getChangeHandlersNotifier().subscribeAll(bVar.getChangeHandlersNotifier());
            arrayListT.remove(bVar);
        }
        arrayListT.add(eVarCreateSubscriptionFromModel);
        setSubscriptions(new a8.c(arrayListT, new com.onesignal.user.internal.e()));
        this.events.fire(new a(eVarCreateSubscriptionFromModel));
    }

    private final c8.e createSubscriptionFromModel(a8.d dVar) {
        int i10 = com.onesignal.user.internal.subscriptions.impl.a.$EnumSwitchMapping$0[dVar.getType().ordinal()];
        if (i10 == 1) {
            return new com.onesignal.user.internal.c(dVar);
        }
        if (i10 == 2) {
            return new com.onesignal.user.internal.a(dVar);
        }
        if (i10 == 3) {
            return new com.onesignal.user.internal.b(dVar);
        }
        throw new o();
    }

    private final void refreshPushSubscriptionState() {
        c8.e push = getSubscriptions().getPush();
        if (push instanceof com.onesignal.user.internal.e) {
            return;
        }
        s.e(push, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
        a8.d model = ((com.onesignal.user.internal.d) push).getModel();
        model.setSdk(h.INSTANCE.getSdkVersion());
        String RELEASE = Build.VERSION.RELEASE;
        s.f(RELEASE, "RELEASE");
        model.setDeviceOS(RELEASE);
        String carrierName = com.onesignal.common.c.INSTANCE.getCarrierName(this._applicationService.getAppContext());
        if (carrierName != null) {
            model.setCarrier(carrierName);
        }
        String appVersion = AndroidUtils.INSTANCE.getAppVersion(this._applicationService.getAppContext());
        if (appVersion != null) {
            model.setAppVersion(appVersion);
        }
    }

    private final void removeSubscriptionFromModels(c8.e eVar) {
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "SubscriptionManager.removeSubscription(subscription: " + eVar + ')');
        com.onesignal.common.modeling.b.remove$default(this._subscriptionModelStore, eVar.getId(), null, 2, null);
    }

    private final void removeSubscriptionFromSubscriptionList(c8.e eVar) {
        ArrayList arrayListT = m0.T(getSubscriptions().getCollection());
        arrayListT.remove(eVar);
        setSubscriptions(new a8.c(arrayListT, new com.onesignal.user.internal.e()));
        this.events.fire(new d(eVar));
    }

    @Override // a8.b
    public void addEmailSubscription(String email) {
        s.g(email, "email");
        addSubscriptionToModels$default(this, g.EMAIL, email, null, 4, null);
    }

    @Override // a8.b
    public void addOrUpdatePushSubscriptionToken(String str, a8.f pushTokenStatus) {
        s.g(pushTokenStatus, "pushTokenStatus");
        c8.e push = getSubscriptions().getPush();
        if (push instanceof com.onesignal.user.internal.e) {
            g gVar = g.PUSH;
            if (str == null) {
                str = "";
            }
            addSubscriptionToModels(gVar, str, pushTokenStatus);
            return;
        }
        s.e(push, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
        a8.d model = ((com.onesignal.user.internal.d) push).getModel();
        if (str != null) {
            model.setAddress(str);
        }
        model.setStatus(pushTokenStatus);
    }

    @Override // a8.b
    public void addSmsSubscription(String sms) {
        s.g(sms, "sms");
        addSubscriptionToModels$default(this, g.SMS, sms, null, 4, null);
    }

    @Override // a8.b, com.onesignal.common.events.d
    public boolean getHasSubscribers() {
        return this.events.getHasSubscribers();
    }

    @Override // a8.b
    public a8.d getPushSubscriptionModel() {
        c8.b push = getSubscriptions().getPush();
        s.e(push, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription");
        return ((com.onesignal.user.internal.b) push).getModel();
    }

    @Override // a8.b
    public a8.c getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.onesignal.common.modeling.d
    public void onModelUpdated(j args, String tag) {
        Object next;
        s.g(args, "args");
        s.g(tag, "tag");
        Iterator<T> it = getSubscriptions().getCollection().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            c8.e eVar = (c8.e) next;
            i model = args.getModel();
            s.e(eVar, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
            if (s.b(model, ((com.onesignal.user.internal.d) eVar).getModel())) {
                break;
            }
        }
        c8.e eVar2 = (c8.e) next;
        if (eVar2 == null) {
            i model2 = args.getModel();
            s.e(model2, "null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionModel");
            createSubscriptionAndAddToSubscriptionList((a8.d) model2);
        } else {
            if (eVar2 instanceof com.onesignal.user.internal.b) {
                ((com.onesignal.user.internal.b) eVar2).getChangeHandlersNotifier().fireOnMain(new C0224b(eVar2));
            }
            this.events.fire(new c(eVar2, args));
        }
    }

    @Override // q7.a
    public void onSessionActive() {
    }

    @Override // q7.a
    public void onSessionEnded(long j10) {
    }

    @Override // q7.a
    public void onSessionStarted() {
        refreshPushSubscriptionState();
    }

    @Override // a8.b
    public void removeEmailSubscription(String email) {
        Object next;
        s.g(email, "email");
        Iterator<T> it = getSubscriptions().getEmails().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            c8.a aVar = (c8.a) next;
            if ((aVar instanceof com.onesignal.user.internal.a) && s.b(aVar.getEmail(), email)) {
                break;
            }
        }
        c8.a aVar2 = (c8.a) next;
        if (aVar2 != null) {
            removeSubscriptionFromModels(aVar2);
        }
    }

    @Override // a8.b
    public void removeSmsSubscription(String sms) {
        Object next;
        s.g(sms, "sms");
        Iterator<T> it = getSubscriptions().getSmss().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            c8.d dVar = (c8.d) next;
            if ((dVar instanceof com.onesignal.user.internal.c) && s.b(dVar.getNumber(), sms)) {
                break;
            }
        }
        c8.d dVar2 = (c8.d) next;
        if (dVar2 != null) {
            removeSubscriptionFromModels(dVar2);
        }
    }

    @Override // a8.b
    public void setSubscriptions(a8.c cVar) {
        s.g(cVar, "<set-?>");
        this.subscriptions = cVar;
    }

    @Override // com.onesignal.common.modeling.d
    public void onModelAdded(a8.d model, String tag) {
        s.g(model, "model");
        s.g(tag, "tag");
        createSubscriptionAndAddToSubscriptionList(model);
    }

    @Override // com.onesignal.common.modeling.d
    public void onModelRemoved(a8.d model, String tag) {
        Object next;
        s.g(model, "model");
        s.g(tag, "tag");
        if (model.getType() == g.PUSH) {
            return;
        }
        Iterator<T> it = getSubscriptions().getCollection().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (s.b(((c8.e) next).getId(), model.getId())) {
                    break;
                }
            }
        }
        c8.e eVar = (c8.e) next;
        if (eVar != null) {
            removeSubscriptionFromSubscriptionList(eVar);
        }
    }

    @Override // a8.b, com.onesignal.common.events.d
    public void subscribe(a8.a handler) {
        s.g(handler, "handler");
        this.events.subscribe(handler);
    }

    @Override // a8.b, com.onesignal.common.events.d
    public void unsubscribe(a8.a handler) {
        s.g(handler, "handler");
        this.events.unsubscribe(handler);
    }
}
