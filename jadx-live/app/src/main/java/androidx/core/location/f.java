package androidx.core.location;

import androidx.core.location.LocationManagerCompat;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f469j;
    public final /* synthetic */ Executor k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;

    public /* synthetic */ f(Object obj, Executor executor, int i10, int i11) {
        this.f469j = i11;
        this.m = obj;
        this.k = executor;
        this.l = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f469j) {
            case 0:
                ((LocationManagerCompat.GnssMeasurementsTransport) this.m).lambda$onStatusChanged$1(this.k, this.l);
                break;
            case 1:
                ((LocationManagerCompat.GpsStatusTransport) this.m).lambda$onGpsStatusChanged$2(this.k, this.l);
                break;
            default:
                ((LocationManagerCompat.PreRGnssStatusTransport) this.m).lambda$onFirstFix$2(this.k, this.l);
                break;
        }
    }
}
