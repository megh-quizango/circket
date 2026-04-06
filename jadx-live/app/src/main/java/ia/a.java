package ia;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends CancellationException {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient Object f2341j;

    public a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f2341j = obj;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
