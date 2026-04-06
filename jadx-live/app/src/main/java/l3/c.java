package l3;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements e, IInterface {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IBinder f2550j;

    public c(IBinder iBinder) {
        this.f2550j = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2550j;
    }
}
