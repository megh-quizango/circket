package com.google.firebase.installations;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1528j;
    public final /* synthetic */ FirebaseInstallations k;
    public final /* synthetic */ boolean l;

    public /* synthetic */ a(FirebaseInstallations firebaseInstallations, boolean z10, int i10) {
        this.f1528j = i10;
        this.k = firebaseInstallations;
        this.l = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1528j) {
            case 0:
                this.k.lambda$doRegistrationOrRefresh$3(this.l);
                break;
            default:
                this.k.lambda$getToken$2(this.l);
                break;
        }
    }
}
