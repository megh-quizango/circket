package com.onesignal.core;

import c5.f;
import com.onesignal.inAppMessages.internal.l;
import f5.d;
import kotlin.jvm.internal.s;
import o5.b;
import o6.n;
import u5.j;
import y4.a;
import z4.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class CoreModule implements a {
    @Override // y4.a
    public void register(c builder) {
        s.g(builder, "builder");
        builder.register(com.onesignal.core.internal.preferences.impl.a.class).provides(b.class).provides(p5.b.class);
        a5.a.A(builder, com.onesignal.core.internal.http.impl.b.class, com.onesignal.core.internal.http.impl.c.class, com.onesignal.core.internal.http.impl.a.class, i5.c.class);
        a5.a.A(builder, com.onesignal.core.internal.application.impl.a.class, f.class, com.onesignal.core.internal.device.impl.a.class, h5.c.class);
        a5.a.A(builder, r5.a.class, q5.a.class, g5.b.class, d.class);
        a5.a.A(builder, com.onesignal.core.internal.device.impl.b.class, h5.d.class, com.onesignal.core.internal.config.b.class, com.onesignal.core.internal.config.b.class);
        a5.a.A(builder, com.onesignal.core.internal.backend.impl.a.class, d5.b.class, com.onesignal.core.internal.config.impl.a.class, p5.b.class);
        builder.register(com.onesignal.core.internal.operations.impl.a.class).provides(com.onesignal.core.internal.operations.impl.a.class);
        builder.register(com.onesignal.core.internal.operations.impl.b.class).provides(l5.f.class).provides(p5.b.class);
        builder.register(com.onesignal.core.internal.permissions.impl.a.class).provides(com.onesignal.core.internal.permissions.impl.a.class).provides(n5.f.class);
        builder.register(k5.a.class).provides(j5.a.class);
        builder.register(com.onesignal.core.internal.background.impl.a.class).provides(e5.a.class).provides(p5.b.class);
        builder.register(com.onesignal.core.internal.purchases.impl.a.class).provides(p5.b.class);
        builder.register(com.onesignal.notifications.internal.b.class).provides(n.class);
        a5.a.A(builder, l.class, j.class, com.onesignal.location.internal.b.class, g6.a.class);
    }
}
