package androidx.appcompat.app;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f206j;
    public final /* synthetic */ Context k;

    public /* synthetic */ a(Context context, int i10) {
        this.f206j = i10;
        this.k = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f206j) {
            case 0:
                AppCompatDelegate.lambda$syncRequestedAndStoredLocales$1(this.k);
                break;
            default:
                AppCompatDelegate.syncRequestedAndStoredLocales(this.k);
                break;
        }
    }
}
