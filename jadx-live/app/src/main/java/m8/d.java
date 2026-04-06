package m8;

import java.util.HashSet;
import java.util.concurrent.Callable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f2642j;
    public static final /* synthetic */ d[] k;

    static {
        d dVar = new d("INSTANCE", 0);
        f2642j = dVar;
        k = new d[]{dVar};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) k.clone();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return new HashSet();
    }
}
