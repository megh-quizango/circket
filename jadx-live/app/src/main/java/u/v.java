package u;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3730a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v(Object obj, int i10) {
        this.f3730a = i10;
        this.b = obj;
    }

    @Override // u.a
    public final void a() {
        switch (this.f3730a) {
            case 0:
                ((w) this.b).k = true;
                break;
            case 1:
                ((w) this.b).k = true;
                break;
            case 2:
                ((w) this.b).k = true;
                break;
            default:
                a0.a aVar = (a0.a) this.b;
                boolean z10 = aVar.f65r.m() == 1.0f;
                if (z10 != aVar.f71x) {
                    aVar.f71x = z10;
                    aVar.o.invalidateSelf();
                }
                break;
        }
    }
}
