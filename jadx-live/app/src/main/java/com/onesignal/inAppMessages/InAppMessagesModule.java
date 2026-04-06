package com.onesignal.inAppMessages;

import com.onesignal.inAppMessages.internal.k;
import com.onesignal.inAppMessages.internal.triggers.impl.e;
import f6.d;
import kotlin.jvm.internal.s;
import u5.j;
import v5.b;
import y4.a;
import z4.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class InAppMessagesModule implements a {
    @Override // y4.a
    public void register(c builder) {
        s.g(builder, "builder");
        builder.register(e6.a.class).provides(e6.a.class);
        builder.register(y5.a.class).provides(y5.a.class);
        builder.register(b6.a.class).provides(a6.a.class);
        a5.a.A(builder, com.onesignal.inAppMessages.internal.repositories.impl.a.class, d6.a.class, com.onesignal.inAppMessages.internal.backend.impl.a.class, b.class);
        a5.a.A(builder, com.onesignal.inAppMessages.internal.lifecycle.impl.a.class, z5.b.class, d.class, d.class);
        a5.a.A(builder, e.class, f6.a.class, com.onesignal.inAppMessages.internal.triggers.impl.a.class, com.onesignal.inAppMessages.internal.triggers.impl.a.class);
        a5.a.A(builder, com.onesignal.inAppMessages.internal.display.impl.c.class, x5.a.class, com.onesignal.inAppMessages.internal.preview.a.class, p5.a.class);
        builder.register(com.onesignal.inAppMessages.internal.prompt.impl.c.class).provides(c6.a.class);
        builder.register(k.class).provides(j.class).provides(p5.b.class);
    }
}
