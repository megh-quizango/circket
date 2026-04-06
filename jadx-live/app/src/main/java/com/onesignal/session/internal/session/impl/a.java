package com.onesignal.session.internal.session.impl;

import com.bumptech.glide.d;
import d9.r0;
import i9.e;
import k9.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import l5.f;
import s9.c;
import w7.m;
import w7.n;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements p5.b, q7.a {
    public static final C0217a Companion = new C0217a(null);
    public static final long SECONDS_IN_A_DAY = 86400;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final v7.b _identityModelStore;
    private final f _operationRepo;
    private final o7.b _outcomeEventsController;
    private final com.onesignal.user.internal.properties.b _propertiesModelStore;
    private final q7.b _sessionService;

    /* JADX INFO: renamed from: com.onesignal.session.internal.session.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0217a {
        public /* synthetic */ C0217a(k kVar) {
            this();
        }

        private C0217a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends j implements c {
        final /* synthetic */ long $durationInSeconds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, e<? super b> eVar) {
            super(1, eVar);
            this.$durationInSeconds = j10;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return a.this.new b(this.$durationInSeconds, eVar);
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
                o7.b bVar = a.this._outcomeEventsController;
                long j10 = this.$durationInSeconds;
                this.label = 1;
                if (bVar.sendSessionEndOutcomeEvent(j10, this) == aVar) {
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

    public a(f _operationRepo, q7.b _sessionService, com.onesignal.core.internal.config.b _configModelStore, v7.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, o7.b _outcomeEventsController) {
        s.g(_operationRepo, "_operationRepo");
        s.g(_sessionService, "_sessionService");
        s.g(_configModelStore, "_configModelStore");
        s.g(_identityModelStore, "_identityModelStore");
        s.g(_propertiesModelStore, "_propertiesModelStore");
        s.g(_outcomeEventsController, "_outcomeEventsController");
        this._operationRepo = _operationRepo;
        this._sessionService = _sessionService;
        this._configModelStore = _configModelStore;
        this._identityModelStore = _identityModelStore;
        this._propertiesModelStore = _propertiesModelStore;
        this._outcomeEventsController = _outcomeEventsController;
    }

    @Override // q7.a
    public void onSessionActive() {
        ((com.onesignal.user.internal.properties.a) this._propertiesModelStore.getModel()).setTimezone(com.onesignal.common.k.INSTANCE.getTimeZoneId());
    }

    @Override // q7.a
    public void onSessionEnded(long j10) {
        long j11 = j10 / ((long) 1000);
        if (j11 < 1 || j11 > SECONDS_IN_A_DAY) {
            com.onesignal.debug.internal.logging.b.error$default("SessionListener.onSessionEnded sending duration of " + j11 + " seconds", null, 2, null);
        }
        l5.e.enqueue$default(this._operationRepo, new m(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId(), ((v7.a) this._identityModelStore.getModel()).getOnesignalId(), j11), false, 2, null);
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new b(j11, null), 1, null);
    }

    @Override // q7.a
    public void onSessionStarted() {
        ((com.onesignal.user.internal.properties.a) this._propertiesModelStore.getModel()).setTimezone(com.onesignal.common.k.INSTANCE.getTimeZoneId());
        this._operationRepo.enqueue(new n(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId(), ((v7.a) this._identityModelStore.getModel()).getOnesignalId()), true);
    }

    @Override // p5.b
    public void start() {
        this._sessionService.subscribe(this);
    }
}
