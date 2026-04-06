package com.onesignal.notifications.internal.listeners;

import a8.f;
import com.bumptech.glide.d;
import com.onesignal.common.modeling.g;
import d9.r0;
import i9.e;
import k9.j;
import kotlin.jvm.internal.s;
import o6.n;
import o6.o;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class DeviceRegistrationListener implements p5.b, g, o, a8.a {
    private final x6.a _channelManager;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final n _notificationsManager;
    private final com.onesignal.notifications.internal.pushtoken.a _pushTokenManager;
    private final a8.b _subscriptionManager;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends j implements c {
        int label;

        public a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return DeviceRegistrationListener.this.new a(eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((a) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                n nVar = DeviceRegistrationListener.this._notificationsManager;
                this.label = 1;
                if (nVar.requestPermission(true, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends j implements c {
        int label;

        public b(e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return DeviceRegistrationListener.this.new b(eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((b) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                com.onesignal.notifications.internal.pushtoken.a aVar2 = DeviceRegistrationListener.this._pushTokenManager;
                this.label = 1;
                obj = aVar2.retrievePushToken(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            com.onesignal.notifications.internal.pushtoken.d dVar = (com.onesignal.notifications.internal.pushtoken.d) obj;
            DeviceRegistrationListener.this._subscriptionManager.addOrUpdatePushSubscriptionToken(dVar.getToken(), DeviceRegistrationListener.this._notificationsManager.mo7319getPermission() ? dVar.getStatus() : f.NO_PERMISSION);
            return r0.f1833a;
        }
    }

    public DeviceRegistrationListener(com.onesignal.core.internal.config.b _configModelStore, x6.a _channelManager, com.onesignal.notifications.internal.pushtoken.a _pushTokenManager, n _notificationsManager, a8.b _subscriptionManager) {
        s.g(_configModelStore, "_configModelStore");
        s.g(_channelManager, "_channelManager");
        s.g(_pushTokenManager, "_pushTokenManager");
        s.g(_notificationsManager, "_notificationsManager");
        s.g(_subscriptionManager, "_subscriptionManager");
        this._configModelStore = _configModelStore;
        this._channelManager = _channelManager;
        this._pushTokenManager = _pushTokenManager;
        this._notificationsManager = _notificationsManager;
        this._subscriptionManager = _subscriptionManager;
    }

    private final void retrievePushTokenAndUpdateSubscription() {
        this._subscriptionManager.getSubscriptions().getPush();
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new b(null), 1, null);
    }

    @Override // com.onesignal.common.modeling.g
    public void onModelUpdated(com.onesignal.common.modeling.j args, String tag) {
        s.g(args, "args");
        s.g(tag, "tag");
    }

    @Override // o6.o
    public void onNotificationPermissionChange(boolean z10) {
        retrievePushTokenAndUpdateSubscription();
    }

    @Override // a8.a
    public void onSubscriptionAdded(c8.e subscription) {
        s.g(subscription, "subscription");
    }

    @Override // a8.a
    public void onSubscriptionChanged(c8.e subscription, com.onesignal.common.modeling.j args) {
        s.g(subscription, "subscription");
        s.g(args, "args");
        if (s.b(args.getPath(), "optedIn") && s.b(args.getNewValue(), Boolean.TRUE) && !this._notificationsManager.mo7319getPermission()) {
            com.onesignal.common.threading.b.suspendifyOnThread$default(0, new a(null), 1, null);
        }
    }

    @Override // a8.a
    public void onSubscriptionRemoved(c8.e subscription) {
        s.g(subscription, "subscription");
    }

    @Override // p5.b
    public void start() {
        this._configModelStore.subscribe((g) this);
        this._notificationsManager.mo7316addPermissionObserver(this);
        this._subscriptionManager.subscribe(this);
    }

    @Override // com.onesignal.common.modeling.g
    public void onModelReplaced(com.onesignal.core.internal.config.a model, String tag) {
        s.g(model, "model");
        s.g(tag, "tag");
        if (tag.equals("HYDRATE")) {
            this._channelManager.processChannelList(model.getNotificationChannels());
            retrievePushTokenAndUpdateSubscription();
        }
    }
}
