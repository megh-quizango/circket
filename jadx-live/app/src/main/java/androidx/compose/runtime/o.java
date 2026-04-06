package androidx.compose.runtime;

import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f374j;
    public final /* synthetic */ s9.c k;

    public /* synthetic */ o(s9.c cVar, int i10) {
        this.f374j = i10;
        this.k = cVar;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f374j) {
            case 0:
                return Updater.init_impl$lambda$4(this.k, obj, (r0) obj2);
            default:
                return Updater.reconcile_impl$lambda$5(this.k, obj, (r0) obj2);
        }
    }
}
