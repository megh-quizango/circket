package com.onesignal.session;

import com.onesignal.session.internal.outcomes.impl.b;
import com.onesignal.session.internal.outcomes.impl.d;
import com.onesignal.session.internal.outcomes.impl.g;
import com.onesignal.session.internal.outcomes.impl.i;
import com.onesignal.session.internal.outcomes.impl.j;
import com.onesignal.session.internal.outcomes.impl.l;
import kotlin.jvm.internal.s;
import y4.a;
import z4.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class SessionModule implements a {
    @Override // y4.a
    public void register(c builder) {
        s.g(builder, "builder");
        builder.register(j.class).provides(com.onesignal.session.internal.outcomes.impl.c.class);
        builder.register(l.class).provides(d.class);
        builder.register(g.class).provides(b.class);
        builder.register(i.class).provides(o7.b.class).provides(p5.b.class);
        builder.register(n7.g.class).provides(m7.a.class);
        builder.register(q7.d.class).provides(q7.d.class);
        builder.register(com.onesignal.session.internal.session.impl.b.class).provides(q7.b.class).provides(p5.b.class).provides(e5.b.class).provides(p5.a.class);
        builder.register(com.onesignal.session.internal.session.impl.a.class).provides(p5.b.class);
        builder.register(com.onesignal.session.internal.a.class).provides(l7.a.class);
    }
}
