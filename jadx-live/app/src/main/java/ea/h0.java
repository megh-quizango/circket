package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k0 f1944a;

    static {
        String property;
        k0 k0Var;
        int i10 = ja.y.f2441a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            la.d dVar = p0.f1961a;
            fa.d dVar2 = ja.p.f2435a;
            fa.d dVar3 = dVar2.m;
            k0Var = dVar2;
        } else {
            k0Var = g0.f1942q;
        }
        f1944a = k0Var;
    }
}
