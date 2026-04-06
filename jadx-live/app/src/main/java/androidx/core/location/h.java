package androidx.core.location;

import androidx.core.location.LocationManagerCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f471j;
    public final /* synthetic */ LocationManagerCompat.LocationListenerTransport k;
    public final /* synthetic */ String l;

    public /* synthetic */ h(LocationManagerCompat.LocationListenerTransport locationListenerTransport, String str, int i10) {
        this.f471j = i10;
        this.k = locationListenerTransport;
        this.l = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f471j) {
            case 0:
                this.k.lambda$onProviderEnabled$4(this.l);
                break;
            default:
                this.k.lambda$onProviderDisabled$5(this.l);
                break;
        }
    }
}
