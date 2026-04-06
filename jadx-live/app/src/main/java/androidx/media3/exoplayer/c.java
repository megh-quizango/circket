package androidx.media3.exoplayer;

import android.content.Context;
import androidx.media3.exoplayer.DefaultSuitableOutputChecker;
import androidx.media3.exoplayer.ExoPlayerImplInternal;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f612j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f612j = i10;
        this.l = obj;
        this.k = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f612j) {
            case 0:
                ((DefaultSuitableOutputChecker.ImplApi23) this.l).lambda$enable$1((Context) this.k);
                break;
            case 1:
                ((DefaultSuitableOutputChecker.ImplApi35) this.l).lambda$enable$1((Context) this.k);
                break;
            case 2:
                ((ExoPlayerImpl) this.l).lambda$new$1((ExoPlayerImplInternal.PlaybackInfoUpdate) this.k);
                break;
            default:
                ((ExoPlayerImplInternal) this.l).lambda$sendMessageToTargetThread$3((PlayerMessage) this.k);
                break;
        }
    }
}
