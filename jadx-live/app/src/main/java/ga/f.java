package ga;

import ea.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f2196a = new o(-1, null, null, 0);
    public static final int b = f0.Z(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = f0.Z(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final ja.x d = new ja.x("BUFFERED");
    public static final ja.x e = new ja.x("SHOULD_BUFFER");
    public static final ja.x f = new ja.x("S_RESUMING_BY_RCV");
    public static final ja.x g = new ja.x("RESUMING_BY_EB");
    public static final ja.x h = new ja.x("POISONED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ja.x f2197i = new ja.x("DONE_RCV");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ja.x f2198j = new ja.x("INTERRUPTED_SEND");
    public static final ja.x k = new ja.x("INTERRUPTED_RCV");
    public static final ja.x l = new ja.x("CHANNEL_CLOSED");
    public static final ja.x m = new ja.x("SUSPEND");
    public static final ja.x n = new ja.x("SUSPEND_NO_WAITER");
    public static final ja.x o = new ja.x("FAILED");
    public static final ja.x p = new ja.x("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ja.x f2199q = new ja.x("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ja.x f2200r = new ja.x("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ja.x f2201s = new ja.x("NO_CLOSE_CAUSE");

    public static final boolean a(ea.i iVar, Object obj, s9.f fVar) {
        ja.x xVarP = iVar.p(obj, fVar);
        if (xVarP == null) {
            return false;
        }
        iVar.s(xVarP);
        return true;
    }
}
