package androidx.core.location;

import android.location.GnssMeasurementsEvent;
import android.location.GnssStatus;
import androidx.core.location.LocationManagerCompat;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f468j;
    public final /* synthetic */ Executor k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ e(Object obj, Executor executor, Object obj2, int i10) {
        this.f468j = i10;
        this.l = obj;
        this.k = executor;
        this.m = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f468j) {
            case 0:
                ((LocationManagerCompat.GnssMeasurementsTransport) this.l).lambda$onGnssMeasurementsReceived$0(this.k, (GnssMeasurementsEvent) this.m);
                break;
            case 1:
                ((LocationManagerCompat.GpsStatusTransport) this.l).lambda$onGpsStatusChanged$3(this.k, (GnssStatusCompat) this.m);
                break;
            default:
                ((LocationManagerCompat.PreRGnssStatusTransport) this.l).lambda$onSatelliteStatusChanged$3(this.k, (GnssStatus) this.m);
                break;
        }
    }
}
