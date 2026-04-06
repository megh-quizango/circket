package androidx.navigationevent.compose;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f777j;
    public final /* synthetic */ NavigationEventState k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ s9.a m;
    public final /* synthetic */ s9.a n;
    public final /* synthetic */ int o;
    public final /* synthetic */ int p;

    public /* synthetic */ f(NavigationEventState navigationEventState, boolean z10, s9.a aVar, s9.a aVar2, int i10, int i11, int i12) {
        this.f777j = i12;
        this.k = navigationEventState;
        this.l = z10;
        this.m = aVar;
        this.n = aVar2;
        this.o = i10;
        this.p = i11;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f777j) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return NavigationEventHandlerKt.NavigationForwardHandler$lambda$31(this.k, this.l, this.m, this.n, this.o, this.p, (Composer) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return NavigationEventHandlerKt.NavigationBackHandler$lambda$24(this.k, this.l, this.m, this.n, this.o, this.p, (Composer) obj, iIntValue2);
        }
    }
}
