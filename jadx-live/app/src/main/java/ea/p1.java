package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ja.x f1962a = new ja.x("COMPLETING_ALREADY");
    public static final ja.x b = new ja.x("COMPLETING_WAITING_CHILDREN");
    public static final ja.x c = new ja.x("COMPLETING_RETRY");
    public static final ja.x d = new ja.x("TOO_LATE_TO_CANCEL");
    public static final ja.x e = new ja.x("SEALED");
    public static final u0 f = new u0(false);
    public static final u0 g = new u0(true);

    public static final Object a(Object obj) {
        d1 d1Var;
        e1 e1Var = obj instanceof e1 ? (e1) obj : null;
        return (e1Var == null || (d1Var = e1Var.f1937a) == null) ? obj : d1Var;
    }
}
