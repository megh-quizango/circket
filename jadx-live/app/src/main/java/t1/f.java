package t1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f3647j;
    public static final f k;
    public static final f l;
    public static final /* synthetic */ f[] m;

    static {
        f fVar = new f("NETWORK_UNMETERED", 0);
        f3647j = fVar;
        f fVar2 = new f("DEVICE_IDLE", 1);
        k = fVar2;
        f fVar3 = new f("DEVICE_CHARGING", 2);
        l = fVar3;
        m = new f[]{fVar, fVar2, fVar3};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) m.clone();
    }
}
