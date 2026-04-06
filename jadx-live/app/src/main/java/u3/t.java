package u3;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class t extends i {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p9.a f3781s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final e0 f3782t = new e0(t.class);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile Set f3783q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile int f3784r;

    static {
        Throwable th;
        p9.a sVar;
        try {
            sVar = new r(AtomicReferenceFieldUpdater.newUpdater(t.class, Set.class, "q"), AtomicIntegerFieldUpdater.newUpdater(t.class, "r"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            sVar = new s();
        }
        f3781s = sVar;
        if (th != null) {
            f3782t.a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
