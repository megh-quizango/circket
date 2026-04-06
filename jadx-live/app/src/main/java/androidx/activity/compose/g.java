package androidx.activity.compose;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f179j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ int l;
    public final /* synthetic */ int m;
    public final /* synthetic */ d9.h n;

    public /* synthetic */ g(boolean z10, d9.h hVar, int i10, int i11, int i12) {
        this.f179j = i12;
        this.k = z10;
        this.n = hVar;
        this.l = i10;
        this.m = i11;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f179j) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return BackHandlerKt.BackHandler$lambda$8(this.k, (s9.a) this.n, this.l, this.m, (Composer) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return PredictiveBackHandlerKt.PredictiveBackHandler$lambda$8(this.k, (s9.e) this.n, this.l, this.m, (Composer) obj, iIntValue2);
        }
    }
}
