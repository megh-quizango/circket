package d9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final n f1828j;
    public static final n k;
    public static final /* synthetic */ n[] l;

    static {
        n nVar = new n("SYNCHRONIZED", 0);
        n nVar2 = new n("PUBLICATION", 1);
        f1828j = nVar2;
        n nVar3 = new n("NONE", 2);
        k = nVar3;
        n[] nVarArr = {nVar, nVar2, nVar3};
        l = nVarArr;
        com.bumptech.glide.d.E(nVarArr);
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) l.clone();
    }
}
