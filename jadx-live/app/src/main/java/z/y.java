package z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final y f4063j;
    public static final y k;
    public static final /* synthetic */ y[] l;

    static {
        y yVar = new y("SIMULTANEOUSLY", 0);
        f4063j = yVar;
        y yVar2 = new y("INDIVIDUALLY", 1);
        k = yVar2;
        l = new y[]{yVar, yVar2};
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) l.clone();
    }
}
