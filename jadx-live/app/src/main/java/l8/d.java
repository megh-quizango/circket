package l8;

import g8.r;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements n8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f2561j;
    public static final d k;
    public static final /* synthetic */ d[] l;

    static {
        d dVar = new d("INSTANCE", 0);
        f2561j = dVar;
        d dVar2 = new d("NEVER", 1);
        k = dVar2;
        l = new d[]{dVar, dVar2};
    }

    public static void a(r rVar) {
        rVar.onSubscribe(f2561j);
        rVar.onComplete();
    }

    public static void c(Throwable th, r rVar) {
        rVar.onSubscribe(f2561j);
        rVar.onError(th);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) l.clone();
    }

    @Override // n8.c
    public final int b(int i10) {
        return 2;
    }

    @Override // n8.f
    public final void clear() {
    }

    @Override // i8.b
    public final void dispose() {
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return true;
    }

    @Override // n8.f
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // n8.f
    public final Object poll() {
        return null;
    }
}
