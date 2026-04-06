package h8;

import x8.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f2233a;

    static {
        try {
            e eVar = a.f2232a;
            if (eVar == null) {
                throw new NullPointerException("Scheduler Callable returned null");
            }
            f2233a = eVar;
        } catch (Throwable th) {
            throw h.d(th);
        }
    }
}
