package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Handler.Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f683j;
    public final /* synthetic */ CompositeMediaSource k;

    public /* synthetic */ b(CompositeMediaSource compositeMediaSource, int i10) {
        this.f683j = i10;
        this.k = compositeMediaSource;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f683j) {
            case 0:
                return ((ConcatenatingMediaSource) this.k).handleMessage(message);
            default:
                return ((ConcatenatingMediaSource2) this.k).handleMessage(message);
        }
    }
}
