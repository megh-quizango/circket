package androidx.profileinstaller;

import androidx.profileinstaller.ProfileInstaller;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f779j;
    public final /* synthetic */ ProfileInstaller.DiagnosticsCallback k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;

    public /* synthetic */ a(ProfileInstaller.DiagnosticsCallback diagnosticsCallback, int i10, Object obj, int i11) {
        this.f779j = i11;
        this.k = diagnosticsCallback;
        this.l = i10;
        this.m = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f779j) {
            case 0:
                this.k.onResultReceived(this.l, this.m);
                break;
            default:
                this.k.onDiagnosticReceived(this.l, this.m);
                break;
        }
    }
}
