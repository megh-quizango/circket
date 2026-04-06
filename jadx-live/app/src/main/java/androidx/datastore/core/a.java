package androidx.datastore.core;

import androidx.datastore.core.MulticastFileObserver;
import ea.g2;
import ea.r0;
import fa.d;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements r0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f495j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f495j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // ea.r0
    public final void dispose() {
        switch (this.f495j) {
            case 0:
                MulticastFileObserver.Companion.observe$lambda$4((String) this.k, (c) this.l);
                break;
            default:
                d dVar = (d) this.k;
                dVar.f2041j.removeCallbacks((g2) this.l);
                break;
        }
    }
}
