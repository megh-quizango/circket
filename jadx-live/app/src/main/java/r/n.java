package r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3015a;
    public final /* synthetic */ w b;
    public final /* synthetic */ String c;

    public /* synthetic */ n(w wVar, String str, int i10) {
        this.f3015a = i10;
        this.b = wVar;
        this.c = str;
    }

    @Override // r.u
    public final void run() {
        int i10 = this.f3015a;
        String str = this.c;
        w wVar = this.b;
        switch (i10) {
            case 0:
                boolean z10 = w.f3022d0;
                wVar.r(str);
                break;
            case 1:
                boolean z11 = w.f3022d0;
                wVar.q(str);
                break;
            default:
                boolean z12 = w.f3022d0;
                wVar.t(str);
                break;
        }
    }
}
