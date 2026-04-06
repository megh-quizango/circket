package androidx.core.location;

import androidx.core.location.LocationManagerCompat;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f475j;
    public final /* synthetic */ LocationManagerCompat.PreRGnssStatusTransport k;
    public final /* synthetic */ Executor l;

    public /* synthetic */ l(LocationManagerCompat.PreRGnssStatusTransport preRGnssStatusTransport, Executor executor, int i10) {
        this.f475j = i10;
        this.k = preRGnssStatusTransport;
        this.l = executor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f475j) {
            case 0:
                this.k.lambda$onStopped$1(this.l);
                break;
            default:
                this.k.lambda$onStarted$0(this.l);
                break;
        }
    }
}
