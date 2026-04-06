package r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f3019a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ r(w wVar, int i10, int i11) {
        this.f3019a = wVar;
        this.b = i10;
        this.c = i11;
    }

    @Override // r.u
    public final void run() {
        boolean z10 = w.f3022d0;
        w wVar = this.f3019a;
        i iVar = wVar.f3028j;
        int i10 = this.b;
        int i11 = this.c;
        if (iVar == null) {
            wVar.o.add(new r(wVar, i10, i11));
        } else {
            wVar.k.i(i10, i11 + 0.99f);
        }
    }
}
