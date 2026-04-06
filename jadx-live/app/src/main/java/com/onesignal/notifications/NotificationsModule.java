package com.onesignal.notifications;

import a7.d;
import c5.f;
import com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager;
import com.onesignal.notifications.internal.h;
import com.onesignal.notifications.internal.listeners.DeviceRegistrationListener;
import com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager;
import com.onesignal.notifications.internal.registration.impl.e;
import com.onesignal.notifications.internal.registration.impl.g;
import com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import o6.n;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class NotificationsModule implements y4.a {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends t implements c {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        @Override // s9.c
        public final p6.a invoke(z4.b it) {
            s.g(it, "it");
            return q6.a.Companion.canTrack() ? new q6.a((f) it.getService(f.class), (com.onesignal.core.internal.config.b) it.getService(com.onesignal.core.internal.config.b.class), (q5.a) it.getService(q5.a.class)) : new q6.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends t implements c {
        public static final b INSTANCE = new b();

        public b() {
            super(1);
        }

        @Override // s9.c
        public final Object invoke(z4.b it) {
            s.g(it, "it");
            h5.c cVar = (h5.c) it.getService(h5.c.class);
            return cVar.isFireOSDeviceType() ? new com.onesignal.notifications.internal.registration.impl.c((f) it.getService(f.class)) : cVar.isAndroidDeviceType() ? cVar.getHasFCMLibrary() ? new e((com.onesignal.core.internal.config.b) it.getService(com.onesignal.core.internal.config.b.class), (f) it.getService(f.class), (com.onesignal.notifications.internal.registration.impl.a) it.getService(com.onesignal.notifications.internal.registration.impl.a.class), cVar) : new g() : new com.onesignal.notifications.internal.registration.impl.f(cVar, (f) it.getService(f.class));
        }
    }

    @Override // y4.a
    public void register(z4.c builder) {
        s.g(builder, "builder");
        builder.register(com.onesignal.notifications.internal.backend.impl.a.class).provides(r6.a.class);
        builder.register(NotificationRestoreWorkManager.class).provides(j7.c.class);
        builder.register(com.onesignal.notifications.internal.data.impl.a.class).provides(a7.a.class);
        a5.a.A(builder, com.onesignal.notifications.internal.badges.impl.a.class, s6.a.class, com.onesignal.notifications.internal.data.impl.b.class, d.class);
        a5.a.A(builder, NotificationGenerationWorkManager.class, c7.b.class, w6.a.class, v6.b.class);
        a5.a.A(builder, y6.b.class, x6.a.class, com.onesignal.notifications.internal.limiting.impl.a.class, e7.b.class);
        a5.a.A(builder, com.onesignal.notifications.internal.display.impl.c.class, b7.b.class, com.onesignal.notifications.internal.display.impl.d.class, b7.c.class);
        a5.a.A(builder, com.onesignal.notifications.internal.display.impl.b.class, b7.a.class, com.onesignal.notifications.internal.generation.impl.a.class, c7.a.class);
        a5.a.A(builder, com.onesignal.notifications.internal.restoration.impl.a.class, j7.b.class, com.onesignal.notifications.internal.summary.impl.a.class, k7.a.class);
        a5.a.A(builder, com.onesignal.notifications.internal.open.impl.b.class, f7.a.class, com.onesignal.notifications.internal.open.impl.c.class, f7.b.class);
        builder.register(com.onesignal.notifications.internal.permissions.impl.b.class).provides(g7.b.class);
        builder.register(com.onesignal.notifications.internal.lifecycle.impl.a.class).provides(d7.b.class).provides(com.onesignal.notifications.internal.a.class);
        builder.register((c) a.INSTANCE).provides(p6.a.class);
        builder.register((c) b.INSTANCE).provides(i7.b.class).provides(com.onesignal.notifications.internal.registration.impl.b.class);
        builder.register(com.onesignal.notifications.internal.registration.impl.a.class).provides(com.onesignal.notifications.internal.registration.impl.a.class);
        builder.register(com.onesignal.notifications.internal.pushtoken.c.class).provides(com.onesignal.notifications.internal.pushtoken.a.class);
        a5.a.A(builder, ReceiveReceiptWorkManager.class, h7.b.class, com.onesignal.notifications.internal.receivereceipt.impl.a.class, h7.a.class);
        a5.a.A(builder, DeviceRegistrationListener.class, p5.b.class, h.class, n.class);
    }
}
