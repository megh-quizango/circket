package g8;

import ea.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f implements za.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f2177j = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public final void a(g gVar) {
        try {
            b(gVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            f0.b0(th);
            com.bumptech.glide.d.d0(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void b(g gVar);
}
