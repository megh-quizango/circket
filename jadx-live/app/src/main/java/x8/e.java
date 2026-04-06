package x8;

import g8.r;
import g8.x;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements g8.g, r, g8.i, x, g8.c, za.b, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f3989j;
    public static final /* synthetic */ e[] k;

    static {
        e eVar = new e("INSTANCE", 0);
        f3989j = eVar;
        k = new e[]{eVar};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) k.clone();
    }

    @Override // g8.g
    public final void a(za.b bVar) {
        bVar.cancel();
    }

    @Override // za.b
    public final void cancel() {
    }

    @Override // i8.b
    public final void dispose() {
    }

    @Override // g8.g
    public final void onComplete() {
    }

    @Override // g8.g
    public final void onError(Throwable th) {
        com.bumptech.glide.d.d0(th);
    }

    @Override // g8.g
    public final void onNext(Object obj) {
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        bVar.dispose();
    }

    @Override // g8.i, g8.x
    public final void onSuccess(Object obj) {
    }

    @Override // za.b
    public final void request(long j10) {
    }
}
