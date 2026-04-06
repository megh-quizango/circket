package androidx.media3.exoplayer.mediacodec;

import androidx.media3.exoplayer.FormatHolder;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f656j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f656j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f656j) {
            case 0:
                ((AsynchronousMediaCodecAdapter) this.k).lambda$useInputBuffer$0((Runnable) this.l);
                break;
            default:
                ((MediaCodecRenderer) this.k).lambda$feedInputBuffer$0((FormatHolder) this.l);
                break;
        }
    }
}
