package fa;

import ea.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i f2040j;
    public final /* synthetic */ d k;

    public c(i iVar, d dVar) {
        this.f2040j = iVar;
        this.k = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2040j.m(this.k);
    }
}
