package g8;

import ea.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w implements y {
    public final void b(x xVar) {
        m8.i.b(xVar, "observer is null");
        try {
            c(xVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            f0.b0(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void c(x xVar);
}
