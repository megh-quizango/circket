package n1;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements Executor {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Executor f2692j;

    public v(ExecutorService executorService) {
        this.f2692j = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f2692j.execute(new l0.a(runnable, 1));
    }
}
