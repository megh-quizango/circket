package a0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f74j;
    public static final d k;
    public static final d l;
    public static final /* synthetic */ d[] m;

    static {
        d dVar = new d("PRE_COMP", 0);
        f74j = dVar;
        d dVar2 = new d("SOLID", 1);
        d dVar3 = new d("IMAGE", 2);
        k = dVar3;
        d dVar4 = new d("NULL", 3);
        d dVar5 = new d("SHAPE", 4);
        d dVar6 = new d("TEXT", 5);
        d dVar7 = new d("UNKNOWN", 6);
        l = dVar7;
        m = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) m.clone();
    }
}
