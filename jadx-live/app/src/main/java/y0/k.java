package y0;

import androidx.lifecycle.Lifecycle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f4010j;
    public final /* synthetic */ l k;

    public k(l lVar, Lifecycle lifecycle) {
        this.k = lVar;
        this.f4010j = lifecycle;
    }

    @Override // y0.j
    public final void onDestroy() {
        ((HashMap) this.k.f4011a).remove(this.f4010j);
    }

    @Override // y0.j
    public final void onStart() {
    }

    @Override // y0.j
    public final void onStop() {
    }
}
