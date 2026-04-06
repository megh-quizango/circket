package z9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ s[] f4105j;

    static {
        s[] sVarArr = {new s("PUBLIC", 0), new s("PROTECTED", 1), new s("INTERNAL", 2), new s("PRIVATE", 3)};
        f4105j = sVarArr;
        com.bumptech.glide.d.E(sVarArr);
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f4105j.clone();
    }
}
