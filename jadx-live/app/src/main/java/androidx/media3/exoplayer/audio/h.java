package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f604j;
    public final /* synthetic */ Object k;

    public /* synthetic */ h(Object obj, int i10) {
        this.f604j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f604j) {
            case 0:
                AudioTrackAudioOutput.lambda$releaseAudioTrackAsync$0((ListenerSet) this.k);
                break;
            default:
                ((DefaultAudioSink) this.k).maybeReportSkippedSilence();
                break;
        }
    }
}
