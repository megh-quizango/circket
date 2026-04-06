package ea;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface i1 extends i9.h {
    o b(n1 n1Var);

    r0 c(s9.c cVar);

    void cancel(CancellationException cancellationException);

    CancellationException d();

    r0 i(boolean z10, boolean z11, l1 l1Var);

    boolean isActive();

    boolean isCancelled();

    Object j(i9.e eVar);

    boolean start();
}
