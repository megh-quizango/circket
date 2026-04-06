package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f3913a;

    static {
        Object objD;
        try {
            int i10 = d9.u.f1836j;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            kotlin.jvm.internal.s.f(property, "getProperty(...)");
            objD = ba.x.f(property);
        } catch (Throwable th) {
            int i11 = d9.u.f1836j;
            objD = com.bumptech.glide.d.D(th);
        }
        if (objD instanceof d9.t) {
            objD = null;
        }
        Integer num = (Integer) objD;
        f3913a = num != null ? num.intValue() : 2097152;
    }
}
