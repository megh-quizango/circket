package z8;

import g8.r;
import m8.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b implements r {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i8.b f4100j;

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        i8.b bVar2 = this.f4100j;
        Class<?> cls = getClass();
        i.b(bVar, "next is null");
        if (bVar2 == null) {
            this.f4100j = bVar;
            return;
        }
        bVar.dispose();
        if (bVar2 != l8.c.f2560j) {
            pa.e.K(cls);
        }
    }
}
