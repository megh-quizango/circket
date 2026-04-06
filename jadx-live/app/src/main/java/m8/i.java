package m8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b4.c f2647a = new b4.c(22);
    public static final c b = new c(0);
    public static final b4.c c = new b4.c(19);
    public static final b4.c d = new b4.c(20);
    public static final b4.c e = new b4.c(23);
    public static final b4.c f = new b4.c(24);
    public static final b4.c g = new b4.c(21);
    public static final b9.b h = new b9.b(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f2648i = new f(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b4.c f2649j = new b4.c(25);

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void b(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void c(int i10, String str) {
        if (i10 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i10);
    }

    public static void d(long j10, String str) {
        if (j10 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + j10);
    }
}
