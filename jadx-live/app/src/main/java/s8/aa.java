package s8;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class aa extends a {
    public final Callable k;
    public final int l;

    public aa(g8.p pVar, Callable<? extends g8.p> callable, int i10) {
        super(pVar);
        this.k = callable;
        this.l = i10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new z9(rVar, this.l, this.k));
    }
}
