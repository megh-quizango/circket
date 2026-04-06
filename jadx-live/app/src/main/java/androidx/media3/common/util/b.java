package androidx.media3.common.util;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Handler.Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f562j;
    public final /* synthetic */ Object k;

    public /* synthetic */ b(Object obj, int i10) {
        this.f562j = i10;
        this.k = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f562j) {
            case 0:
                return ((ListenerSet) this.k).handleMessage(message);
            default:
                return ((StuckPlayerDetector) this.k).handleMessage(message);
        }
    }
}
