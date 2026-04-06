package com.onesignal.location;

import c5.f;
import com.onesignal.location.internal.controller.impl.d;
import com.onesignal.location.internal.controller.impl.g;
import com.onesignal.location.internal.controller.impl.h;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;
import z4.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class LocationModule implements y4.a {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends t implements c {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        @Override // s9.c
        public final l6.a invoke(b it) {
            s.g(it, "it");
            h5.c cVar = (h5.c) it.getService(h5.c.class);
            return (cVar.isAndroidDeviceType() && k6.b.INSTANCE.hasGMSLocationLibrary()) ? new com.onesignal.location.internal.controller.impl.b((f) it.getService(f.class), (g) it.getService(g.class)) : (cVar.isHuaweiDeviceType() && k6.b.INSTANCE.hasHMSLocationLibrary()) ? new d((f) it.getService(f.class)) : new h();
        }
    }

    @Override // y4.a
    public void register(z4.c builder) {
        s.g(builder, "builder");
        builder.register(com.onesignal.location.internal.permissions.b.class).provides(com.onesignal.location.internal.permissions.b.class).provides(p5.b.class);
        builder.register(com.onesignal.location.internal.controller.impl.a.class).provides(g.class);
        builder.register((c) a.INSTANCE).provides(l6.a.class);
        builder.register(n6.a.class).provides(m6.a.class);
        a5.a.A(builder, j6.a.class, i6.a.class, h6.a.class, e5.b.class);
        builder.register(com.onesignal.location.internal.a.class).provides(g6.a.class).provides(p5.b.class);
    }
}
