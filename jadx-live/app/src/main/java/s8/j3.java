package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j3 extends g8.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object[] f3360j;

    public j3(Object[] objArr) {
        this.f3360j = objArr;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        i3 i3Var = new i3(rVar, this.f3360j);
        rVar.onSubscribe(i3Var);
        if (i3Var.m) {
            return;
        }
        Object[] objArr = i3Var.k;
        int length = objArr.length;
        for (int i10 = 0; i10 < length && !i3Var.n; i10++) {
            Object obj = objArr[i10];
            if (obj == null) {
                i3Var.f3353j.onError(new NullPointerException(androidx.compose.foundation.b.p(i10, "The element at index ", " is null")));
                return;
            }
            i3Var.f3353j.onNext(obj);
        }
        if (i3Var.n) {
            return;
        }
        i3Var.f3353j.onComplete();
    }
}
