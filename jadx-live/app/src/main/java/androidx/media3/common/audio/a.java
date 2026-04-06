package androidx.media3.common.audio;

import androidx.media3.common.audio.AudioBecomingNoisyManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f538j;
    public final /* synthetic */ Object k;

    public /* synthetic */ a(Object obj, int i10) {
        this.f538j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f538j) {
            case 0:
                ((AudioBecomingNoisyManager) this.k).lambda$setEnabled$0();
                break;
            case 1:
                ((AudioBecomingNoisyManager) this.k).lambda$setEnabled$1();
                break;
            default:
                ((AudioBecomingNoisyManager.AudioBecomingNoisyReceiver) this.k).callListenerIfEnabled();
                break;
        }
    }
}
