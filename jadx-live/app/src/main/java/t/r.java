package t;

import java.util.List;
import r.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class r implements u.a, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f3632a;
    public final u.e b;
    public z.r c;

    public r(w wVar, a0.a aVar, z.q qVar) {
        this.f3632a = wVar;
        qVar.getClass();
        u.e eVarA = qVar.f4053a.a();
        this.b = eVarA;
        aVar.g(eVarA);
        eVarA.a(this);
    }

    public static int d(int i10, int i11) {
        int i12 = i10 / i11;
        if ((i10 ^ i11) < 0 && i12 * i11 != i10) {
            i12--;
        }
        return i10 - (i12 * i11);
    }

    @Override // u.a
    public final void a() {
        this.f3632a.invalidateSelf();
    }

    @Override // t.d
    public final void b(List list, List list2) {
    }
}
