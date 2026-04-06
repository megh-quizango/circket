package v8;

import g8.v;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends g8.v {
    public static final m d = new m("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));
    public final ThreadFactory c;

    public k() {
        this(d);
    }

    @Override // g8.v
    public final v.a b() {
        return new l(this.c);
    }

    public k(ThreadFactory threadFactory) {
        this.c = threadFactory;
    }
}
