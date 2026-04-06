package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f1935a;

    static {
        new ja.x("ThreadLocalEventLoop");
        f1935a = new ThreadLocal();
    }

    public static v0 a() {
        ThreadLocal threadLocal = f1935a;
        v0 v0Var = (v0) threadLocal.get();
        if (v0Var != null) {
            return v0Var;
        }
        e eVar = new e(Thread.currentThread());
        threadLocal.set(eVar);
        return eVar;
    }
}
