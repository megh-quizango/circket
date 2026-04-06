package z8;

import g8.r;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f4104j;
    public static final /* synthetic */ f[] k;

    static {
        f fVar = new f("INSTANCE", 0);
        f4104j = fVar;
        k = new f[]{fVar};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) k.clone();
    }

    @Override // g8.r
    public final void onComplete() {
    }

    @Override // g8.r
    public final void onError(Throwable th) {
    }

    @Override // g8.r
    public final void onNext(Object obj) {
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
    }
}
