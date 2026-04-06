package x8;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f3992j;
    public static final /* synthetic */ i[] k;

    static {
        i iVar = new i("INSTANCE", 0);
        f3992j = iVar;
        k = new i[]{iVar};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) k.clone();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return new HashMap();
    }
}
