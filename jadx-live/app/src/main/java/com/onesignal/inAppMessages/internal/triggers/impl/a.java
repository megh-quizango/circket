package com.onesignal.inAppMessages.internal.triggers.impl;

import com.onesignal.inAppMessages.internal.m;
import d9.r0;
import java.util.ArrayList;
import java.util.List;
import java.util.TimerTask;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements com.onesignal.common.events.d {
    public static final C0190a Companion = new C0190a(null);
    private static final long DEFAULT_LAST_IN_APP_TIME_AGO = 999999;
    private static final double REQUIRED_ACCURACY = 0.3d;
    private final q7.b _session;
    private final e6.a _state;
    private final q5.a _time;
    private final com.onesignal.common.events.b events;
    private final List<String> scheduledMessages;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.triggers.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0190a {
        public /* synthetic */ C0190a(k kVar) {
            this();
        }

        private C0190a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends t implements s9.c {
        final /* synthetic */ String $triggerId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.$triggerId = str;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((f6.b) obj);
            return r0.f1833a;
        }

        public final void invoke(f6.b it) {
            s.g(it, "it");
            it.onTriggerCompleted(this.$triggerId);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends TimerTask {
        final /* synthetic */ String $triggerId;

        /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.triggers.impl.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class C0191a extends t implements s9.c {
            final /* synthetic */ String $triggerId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0191a(String str) {
                super(1);
                this.$triggerId = str;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f6.b) obj);
                return r0.f1833a;
            }

            public final void invoke(f6.b it) {
                s.g(it, "it");
                it.onTriggerConditionChanged(this.$triggerId);
            }
        }

        public c(String str) {
            this.$triggerId = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a.this.scheduledMessages.remove(this.$triggerId);
            a.this.getEvents().fire(new C0191a(this.$triggerId));
        }
    }

    public a(e6.a _state, q7.b _session, q5.a _time) {
        s.g(_state, "_state");
        s.g(_session, "_session");
        s.g(_time, "_time");
        this._state = _state;
        this._session = _session;
        this._time = _time;
        this.events = new com.onesignal.common.events.b();
        this.scheduledMessages = new ArrayList();
    }

    private final boolean evaluateTimeIntervalWithOperator(double d, double d10, m.b bVar) {
        switch (com.onesignal.inAppMessages.internal.triggers.impl.b.$EnumSwitchMapping$1[bVar.ordinal()]) {
            case 1:
                return d10 < d;
            case 2:
                return d10 <= d || roughlyEqual(d, d10);
            case 3:
                return d10 >= d;
            case 4:
                return d10 >= d || roughlyEqual(d, d10);
            case 5:
                return roughlyEqual(d, d10);
            case 6:
                return !roughlyEqual(d, d10);
            default:
                com.onesignal.debug.internal.logging.b.error$default("Attempted to apply an invalid operator on a time-based in-app-message trigger: " + bVar, null, 2, null);
                return false;
        }
    }

    private final boolean roughlyEqual(double d, double d10) {
        return Math.abs(d - d10) < REQUIRED_ACCURACY;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0089 A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #0 {all -> 0x0057, blocks: (B:7:0x0014, B:11:0x001e, B:29:0x0067, B:31:0x0089, B:38:0x009c, B:42:0x00a6, B:16:0x0034, B:20:0x003e, B:23:0x004a, B:28:0x0065, B:27:0x0059), top: B:47:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dynamicTriggerShouldFire(com.onesignal.inAppMessages.internal.m r17) {
        /*
            r16 = this;
            r1 = r16
            java.lang.String r0 = "trigger"
            r2 = r17
            kotlin.jvm.internal.s.g(r2, r0)
            java.lang.Object r0 = r2.getValue()
            r7 = 0
            if (r0 != 0) goto L11
            return r7
        L11:
            java.util.List<java.lang.String> r8 = r1.scheduledMessages
            monitor-enter(r8)
            java.lang.Object r0 = r2.getValue()     // Catch: java.lang.Throwable -> L57
            boolean r0 = r0 instanceof java.lang.Number     // Catch: java.lang.Throwable -> L57
            if (r0 != 0) goto L1e
            monitor-exit(r8)
            return r7
        L1e:
            com.onesignal.inAppMessages.internal.m$a r0 = r2.getKind()     // Catch: java.lang.Throwable -> L57
            int[] r3 = com.onesignal.inAppMessages.internal.triggers.impl.b.$EnumSwitchMapping$0     // Catch: java.lang.Throwable -> L57
            int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> L57
            r0 = r3[r0]     // Catch: java.lang.Throwable -> L57
            r9 = 1
            r10 = 0
            if (r0 == r9) goto L59
            r3 = 2
            if (r0 == r3) goto L34
            r12 = r10
            goto L67
        L34:
            e6.a r0 = r1._state     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = r0.getInAppMessageIdShowing()     // Catch: java.lang.Throwable -> L57
            if (r0 == 0) goto L3e
            monitor-exit(r8)
            return r7
        L3e:
            e6.a r0 = r1._state     // Catch: java.lang.Throwable -> L57
            java.lang.Long r0 = r0.getLastTimeInAppDismissed()     // Catch: java.lang.Throwable -> L57
            if (r0 != 0) goto L4a
            r3 = 999999(0xf423f, double:4.94065E-318)
            goto L55
        L4a:
            q5.a r3 = r1._time     // Catch: java.lang.Throwable -> L57
            long r3 = r3.getCurrentTimeMillis()     // Catch: java.lang.Throwable -> L57
            long r5 = r0.longValue()     // Catch: java.lang.Throwable -> L57
            goto L65
        L55:
            r12 = r3
            goto L67
        L57:
            r0 = move-exception
            goto Lb7
        L59:
            q5.a r0 = r1._time     // Catch: java.lang.Throwable -> L57
            long r3 = r0.getCurrentTimeMillis()     // Catch: java.lang.Throwable -> L57
            q7.b r0 = r1._session     // Catch: java.lang.Throwable -> L57
            long r5 = r0.getStartTime()     // Catch: java.lang.Throwable -> L57
        L65:
            long r3 = r3 - r5
            goto L55
        L67:
            java.lang.String r0 = r2.getTriggerId()     // Catch: java.lang.Throwable -> L57
            java.lang.Object r3 = r2.getValue()     // Catch: java.lang.Throwable -> L57
            java.lang.Number r3 = (java.lang.Number) r3     // Catch: java.lang.Throwable -> L57
            kotlin.jvm.internal.s.d(r3)     // Catch: java.lang.Throwable -> L57
            double r3 = r3.doubleValue()     // Catch: java.lang.Throwable -> L57
            r5 = 1000(0x3e8, float:1.401E-42)
            double r5 = (double) r5     // Catch: java.lang.Throwable -> L57
            double r3 = r3 * r5
            long r14 = (long) r3     // Catch: java.lang.Throwable -> L57
            double r2 = (double) r14     // Catch: java.lang.Throwable -> L57
            double r4 = (double) r12     // Catch: java.lang.Throwable -> L57
            com.onesignal.inAppMessages.internal.m$b r6 = r17.getOperatorType()     // Catch: java.lang.Throwable -> L57
            boolean r2 = r1.evaluateTimeIntervalWithOperator(r2, r4, r6)     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto L95
            com.onesignal.common.events.b r2 = r1.events     // Catch: java.lang.Throwable -> L57
            com.onesignal.inAppMessages.internal.triggers.impl.a$b r3 = new com.onesignal.inAppMessages.internal.triggers.impl.a$b     // Catch: java.lang.Throwable -> L57
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L57
            r2.fire(r3)     // Catch: java.lang.Throwable -> L57
            monitor-exit(r8)
            return r9
        L95:
            long r14 = r14 - r12
            int r2 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r2 > 0) goto L9c
            monitor-exit(r8)
            return r7
        L9c:
            java.util.List<java.lang.String> r2 = r1.scheduledMessages     // Catch: java.lang.Throwable -> L57
            boolean r2 = r2.contains(r0)     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto La6
            monitor-exit(r8)
            return r7
        La6:
            com.onesignal.inAppMessages.internal.triggers.impl.c r2 = com.onesignal.inAppMessages.internal.triggers.impl.c.INSTANCE     // Catch: java.lang.Throwable -> L57
            com.onesignal.inAppMessages.internal.triggers.impl.a$c r3 = new com.onesignal.inAppMessages.internal.triggers.impl.a$c     // Catch: java.lang.Throwable -> L57
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L57
            r2.scheduleTrigger(r3, r0, r14)     // Catch: java.lang.Throwable -> L57
            java.util.List<java.lang.String> r2 = r1.scheduledMessages     // Catch: java.lang.Throwable -> L57
            r2.add(r0)     // Catch: java.lang.Throwable -> L57
            monitor-exit(r8)
            return r7
        Lb7:
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.triggers.impl.a.dynamicTriggerShouldFire(com.onesignal.inAppMessages.internal.m):boolean");
    }

    public final com.onesignal.common.events.b getEvents() {
        return this.events;
    }

    @Override // com.onesignal.common.events.d
    public boolean getHasSubscribers() {
        return this.events.getHasSubscribers();
    }

    @Override // com.onesignal.common.events.d
    public void subscribe(f6.b handler) {
        s.g(handler, "handler");
        this.events.subscribe(handler);
    }

    @Override // com.onesignal.common.events.d
    public void unsubscribe(f6.b handler) {
        s.g(handler, "handler");
        this.events.unsubscribe(handler);
    }
}
