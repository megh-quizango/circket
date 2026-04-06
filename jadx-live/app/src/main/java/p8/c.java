package p8;

import g8.l;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends g8.f {
    public final l k;

    public c(l<Object> lVar) {
        this.k = lVar;
    }

    @Override // g8.f
    public final void b(g8.g gVar) {
        this.k.subscribe(new b(gVar));
    }
}
