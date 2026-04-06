package d9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f1820j;
    public static final /* synthetic */ f[] k;

    static {
        f fVar = new f("WARNING", 0);
        f1820j = fVar;
        f[] fVarArr = {fVar, new f("ERROR", 1), new f("HIDDEN", 2)};
        k = fVarArr;
        com.bumptech.glide.d.E(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) k.clone();
    }
}
