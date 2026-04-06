package s2;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements x2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3173a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i10) {
        this.f3173a = i10;
        this.b = cVar;
    }

    @Override // x2.a
    public final void a(Typeface typeface) {
        switch (this.f3173a) {
            case 0:
                c cVar = this.b;
                if (cVar.t(typeface)) {
                    cVar.l(false);
                }
                break;
            default:
                c cVar2 = this.b;
                if (cVar2.z(typeface)) {
                    cVar2.l(false);
                }
                break;
        }
    }
}
