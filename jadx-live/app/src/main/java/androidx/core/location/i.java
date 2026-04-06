package androidx.core.location;

import android.location.Location;
import androidx.core.location.LocationManagerCompat;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f472j;
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport k;
    public final /* synthetic */ Object l;

    public /* synthetic */ i(LocationManagerCompat.LocationListenerTransport locationListenerTransport, Object obj, int i10) {
        this.f472j = i10;
        this.k = locationListenerTransport;
        this.l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f472j) {
            case 0:
                this.k.lambda$onLocationChanged$1((List) this.l);
                break;
            default:
                this.k.lambda$onLocationChanged$0((Location) this.l);
                break;
        }
    }
}
