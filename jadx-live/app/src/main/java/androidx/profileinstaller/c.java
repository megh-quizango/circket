package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f781j;
    public final /* synthetic */ Context k;

    public /* synthetic */ c(Context context, int i10) {
        this.f781j = i10;
        this.k = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException {
        switch (this.f781j) {
            case 0:
                ProfileInstallerInitializer.writeInBackground(this.k);
                break;
            default:
                ProfileInstaller.writeProfile(this.k);
                break;
        }
    }
}
