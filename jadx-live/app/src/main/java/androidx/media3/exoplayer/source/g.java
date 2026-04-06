package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Consumer;
import androidx.media3.exoplayer.source.MediaSourceEventListener;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f688j;
    public final /* synthetic */ MediaSourceEventListener.EventDispatcher k;
    public final /* synthetic */ LoadEventInfo l;
    public final /* synthetic */ MediaLoadData m;

    public /* synthetic */ g(MediaSourceEventListener.EventDispatcher eventDispatcher, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, int i10) {
        this.f688j = i10;
        this.k = eventDispatcher;
        this.l = loadEventInfo;
        this.m = mediaLoadData;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        switch (this.f688j) {
            case 0:
                this.k.lambda$loadCompleted$1(this.l, this.m, (MediaSourceEventListener) obj);
                break;
            default:
                this.k.lambda$loadCanceled$2(this.l, this.m, (MediaSourceEventListener) obj);
                break;
        }
    }
}
