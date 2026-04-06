package androidx.core.location;

import android.location.Location;
import androidx.core.util.Consumer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f467j;
    public final /* synthetic */ Consumer k;
    public final /* synthetic */ Location l;

    public /* synthetic */ d(Consumer consumer, Location location, int i10) {
        this.f467j = i10;
        this.k = consumer;
        this.l = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f467j) {
            case 0:
                this.k.accept(this.l);
                break;
            default:
                this.k.accept(this.l);
                break;
        }
    }
}
