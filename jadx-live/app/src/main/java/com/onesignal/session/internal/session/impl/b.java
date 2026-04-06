package com.onesignal.session.internal.session.impl;

import c5.e;
import c5.f;
import d9.r0;
import java.util.UUID;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import q7.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements q7.b, p5.a, p5.b, e5.b, e {
    private final f _applicationService;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final d _sessionModelStore;
    private final q5.a _time;
    private com.onesignal.core.internal.config.a config;
    private boolean hasFocused;
    private q7.c session;
    private final com.onesignal.common.events.b sessionLifeCycleNotifier;
    private boolean shouldFireOnSubscribe;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends t implements s9.c {
        final /* synthetic */ long $activeDuration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j10) {
            super(1);
            this.$activeDuration = j10;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((q7.a) obj);
            return r0.f1833a;
        }

        public final void invoke(q7.a it) {
            s.g(it, "it");
            it.onSessionEnded(this.$activeDuration);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.session.internal.session.impl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0218b extends t implements s9.c {
        public static final C0218b INSTANCE = new C0218b();

        public C0218b() {
            super(1);
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((q7.a) obj);
            return r0.f1833a;
        }

        public final void invoke(q7.a it) {
            s.g(it, "it");
            it.onSessionStarted();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends t implements s9.c {
        public static final c INSTANCE = new c();

        public c() {
            super(1);
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((q7.a) obj);
            return r0.f1833a;
        }

        public final void invoke(q7.a it) {
            s.g(it, "it");
            it.onSessionActive();
        }
    }

    public b(f _applicationService, com.onesignal.core.internal.config.b _configModelStore, d _sessionModelStore, q5.a _time) {
        s.g(_applicationService, "_applicationService");
        s.g(_configModelStore, "_configModelStore");
        s.g(_sessionModelStore, "_sessionModelStore");
        s.g(_time, "_time");
        this._applicationService = _applicationService;
        this._configModelStore = _configModelStore;
        this._sessionModelStore = _sessionModelStore;
        this._time = _time;
        this.sessionLifeCycleNotifier = new com.onesignal.common.events.b();
    }

    private final void endSession() {
        q7.c cVar = this.session;
        s.d(cVar);
        if (cVar.isValid()) {
            q7.c cVar2 = this.session;
            s.d(cVar2);
            long activeDuration = cVar2.getActiveDuration();
            com.onesignal.debug.internal.logging.b.debug$default(androidx.compose.foundation.b.q(activeDuration, "SessionService.backgroundRun: Session ended. activeDuration: "), null, 2, null);
            q7.c cVar3 = this.session;
            s.d(cVar3);
            cVar3.setValid(false);
            this.sessionLifeCycleNotifier.fire(new a(activeDuration));
            q7.c cVar4 = this.session;
            s.d(cVar4);
            cVar4.setActiveDuration(0L);
        }
    }

    @Override // e5.b
    public Object backgroundRun(i9.e<? super r0> eVar) {
        endSession();
        return r0.f1833a;
    }

    @Override // p5.a
    public void bootstrap() {
        this.session = (q7.c) this._sessionModelStore.getModel();
        this.config = (com.onesignal.core.internal.config.a) this._configModelStore.getModel();
    }

    @Override // q7.b, com.onesignal.common.events.d
    public boolean getHasSubscribers() {
        return this.sessionLifeCycleNotifier.getHasSubscribers();
    }

    @Override // e5.b
    public Long getScheduleBackgroundRunIn() {
        q7.c cVar = this.session;
        s.d(cVar);
        if (!cVar.isValid()) {
            return null;
        }
        com.onesignal.core.internal.config.a aVar = this.config;
        s.d(aVar);
        return Long.valueOf(aVar.getSessionFocusTimeout());
    }

    @Override // q7.b
    public long getStartTime() {
        q7.c cVar = this.session;
        s.d(cVar);
        return cVar.getStartTime();
    }

    @Override // c5.e
    public void onFocus(boolean z10) {
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "SessionService.onFocus() - fired from start: " + z10);
        if (!this.hasFocused) {
            this.hasFocused = true;
            endSession();
        }
        q7.c cVar = this.session;
        s.d(cVar);
        if (cVar.isValid()) {
            q7.c cVar2 = this.session;
            s.d(cVar2);
            cVar2.setFocusTime(this._time.getCurrentTimeMillis());
            this.sessionLifeCycleNotifier.fire(c.INSTANCE);
            return;
        }
        this.shouldFireOnSubscribe = z10;
        q7.c cVar3 = this.session;
        s.d(cVar3);
        String string = UUID.randomUUID().toString();
        s.f(string, "toString(...)");
        cVar3.setSessionId(string);
        q7.c cVar4 = this.session;
        s.d(cVar4);
        cVar4.setStartTime(this._time.getCurrentTimeMillis());
        q7.c cVar5 = this.session;
        s.d(cVar5);
        q7.c cVar6 = this.session;
        s.d(cVar6);
        cVar5.setFocusTime(cVar6.getStartTime());
        q7.c cVar7 = this.session;
        s.d(cVar7);
        cVar7.setValid(true);
        StringBuilder sb = new StringBuilder("SessionService: New session started at ");
        q7.c cVar8 = this.session;
        s.d(cVar8);
        sb.append(cVar8.getStartTime());
        com.onesignal.debug.internal.logging.b.debug$default(sb.toString(), null, 2, null);
        this.sessionLifeCycleNotifier.fire(C0218b.INSTANCE);
    }

    @Override // c5.e
    public void onUnfocused() {
        long currentTimeMillis = this._time.getCurrentTimeMillis();
        q7.c cVar = this.session;
        s.d(cVar);
        long focusTime = currentTimeMillis - cVar.getFocusTime();
        q7.c cVar2 = this.session;
        s.d(cVar2);
        cVar2.setActiveDuration(cVar2.getActiveDuration() + focusTime);
        s5.c cVar3 = s5.c.DEBUG;
        StringBuilder sbX = androidx.compose.foundation.b.x(focusTime, "SessionService.onUnfocused adding time ", " for total: ");
        q7.c cVar4 = this.session;
        s.d(cVar4);
        sbX.append(cVar4.getActiveDuration());
        com.onesignal.debug.internal.logging.b.log(cVar3, sbX.toString());
    }

    @Override // p5.b
    public void start() {
        this._applicationService.addApplicationLifecycleHandler(this);
    }

    @Override // q7.b, com.onesignal.common.events.d
    public void subscribe(q7.a handler) {
        s.g(handler, "handler");
        this.sessionLifeCycleNotifier.subscribe(handler);
        if (this.shouldFireOnSubscribe) {
            handler.onSessionStarted();
        }
    }

    @Override // q7.b, com.onesignal.common.events.d
    public void unsubscribe(q7.a handler) {
        s.g(handler, "handler");
        this.sessionLifeCycleNotifier.unsubscribe(handler);
    }
}
