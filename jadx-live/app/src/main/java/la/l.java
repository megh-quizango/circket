package la;

import ea.y;
import ja.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final l f2578j = new l();

    @Override // ea.y
    public final void dispatch(i9.j jVar, Runnable runnable) {
        d.k.f2575j.b(runnable, true, false);
    }

    @Override // ea.y
    public final void dispatchYield(i9.j jVar, Runnable runnable) {
        d.k.f2575j.b(runnable, true, true);
    }

    @Override // ea.y
    public final y limitedParallelism(int i10, String str) {
        com.bumptech.glide.d.w(i10);
        return i10 >= k.d ? str != null ? new r(this, str) : this : super.limitedParallelism(i10, str);
    }

    @Override // ea.y
    public final String toString() {
        return "Dispatchers.IO";
    }
}
