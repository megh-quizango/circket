package r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3016a;
    public final /* synthetic */ w b;
    public final /* synthetic */ int c;

    public /* synthetic */ o(w wVar, int i10, int i11) {
        this.f3016a = i11;
        this.b = wVar;
        this.c = i10;
    }

    @Override // r.u
    public final void run() {
        int i10 = this.f3016a;
        int i11 = this.c;
        w wVar = this.b;
        switch (i10) {
            case 0:
                boolean z10 = w.f3022d0;
                wVar.p(i11);
                break;
            case 1:
                boolean z11 = w.f3022d0;
                wVar.s(i11);
                break;
            default:
                boolean z12 = w.f3022d0;
                wVar.o(i11);
                break;
        }
    }
}
