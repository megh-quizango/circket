package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Consumer;
import androidx.media3.extractor.SeekMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f691j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ j(int i10, Object obj, Object obj2) {
        this.f691j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f691j) {
            case 0:
                ((ProgressiveMediaPeriod) this.k).lambda$seekMap$1((SeekMap) this.l);
                break;
            default:
                ((Consumer) this.k).accept((MediaSourceEventListener) this.l);
                break;
        }
    }
}
