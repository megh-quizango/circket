package com.onesignal.user;

import a8.e;
import com.onesignal.user.internal.f;
import com.onesignal.user.internal.operations.impl.executors.h;
import com.onesignal.user.internal.operations.impl.executors.j;
import com.onesignal.user.internal.operations.impl.executors.l;
import com.onesignal.user.internal.properties.b;
import kotlin.jvm.internal.s;
import l5.d;
import y4.a;
import z4.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class UserModule implements a {
    @Override // y4.a
    public void register(c builder) {
        s.g(builder, "builder");
        builder.register(com.onesignal.common.consistency.impl.a.class).provides(w4.c.class);
        builder.register(b.class).provides(b.class);
        builder.register(x7.b.class).provides(p5.a.class);
        a5.a.A(builder, v7.b.class, v7.b.class, x7.a.class, p5.a.class);
        builder.register(com.onesignal.user.internal.backend.impl.a.class).provides(s7.b.class);
        builder.register(com.onesignal.user.internal.operations.impl.executors.a.class).provides(com.onesignal.user.internal.operations.impl.executors.a.class).provides(d.class);
        builder.register(e.class).provides(e.class);
        a5.a.A(builder, x7.c.class, p5.a.class, com.onesignal.user.internal.backend.impl.c.class, s7.c.class);
        builder.register(j.class).provides(j.class).provides(d.class);
        builder.register(com.onesignal.user.internal.subscriptions.impl.b.class).provides(a8.b.class);
        builder.register(u7.a.class).provides(t7.a.class);
        builder.register(com.onesignal.user.internal.backend.impl.d.class).provides(s7.d.class);
        builder.register(l.class).provides(l.class).provides(d.class);
        builder.register(com.onesignal.user.internal.operations.impl.executors.e.class).provides(d.class);
        a5.a.A(builder, com.onesignal.user.internal.operations.impl.executors.c.class, d.class, h.class, d.class);
        a5.a.A(builder, f.class, r7.a.class, z7.a.class, p5.b.class);
        a5.a.A(builder, com.onesignal.user.internal.migrations.d.class, p5.b.class, com.onesignal.user.internal.migrations.c.class, p5.b.class);
        builder.register(y7.a.class).provides(y7.a.class);
    }
}
