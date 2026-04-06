package r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3018a;
    public final /* synthetic */ w b;
    public final /* synthetic */ float c;

    public /* synthetic */ q(w wVar, float f, int i10) {
        this.f3018a = i10;
        this.b = wVar;
        this.c = f;
    }

    @Override // r.u
    public final void run() {
        int i10 = this.f3018a;
        float f = this.c;
        w wVar = this.b;
        switch (i10) {
            case 0:
                boolean z10 = w.f3022d0;
                i iVar = wVar.f3028j;
                if (iVar != null) {
                    e0.g gVar = wVar.k;
                    gVar.i(gVar.f1859s, e0.i.f(iVar.l, iVar.m, f));
                } else {
                    wVar.o.add(new q(wVar, f, 0));
                }
                break;
            case 1:
                boolean z11 = w.f3022d0;
                i iVar2 = wVar.f3028j;
                if (iVar2 != null) {
                    wVar.s((int) e0.i.f(iVar2.l, iVar2.m, f));
                } else {
                    wVar.o.add(new q(wVar, f, 1));
                }
                break;
            default:
                boolean z12 = w.f3022d0;
                wVar.u(f);
                break;
        }
    }
}
