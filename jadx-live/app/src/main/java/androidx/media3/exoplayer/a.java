package androidx.media3.exoplayer;

import androidx.media3.exoplayer.DefaultSuitableOutputChecker;
import androidx.media3.exoplayer.StreamVolumeManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f571j;
    public final /* synthetic */ Object k;

    public /* synthetic */ a(Object obj, int i10) {
        this.f571j = i10;
        this.k = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f571j) {
            case 0:
                ((DefaultSuitableOutputChecker.ImplApi23) this.k).lambda$disable$2();
                break;
            case 1:
                ((DefaultSuitableOutputChecker.ImplApi35) this.k).lambda$disable$2();
                break;
            case 2:
                ((ExoPlayerImpl) this.k).lambda$new$3();
                break;
            case 3:
                ((StreamVolumeManager.VolumeChangeReceiver) this.k).lambda$onReceive$0();
                break;
            default:
                ((MetadataRetrieverInternal) this.k).lambda$close$0();
                break;
        }
    }
}
