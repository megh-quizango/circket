package androidx.activity;

import android.content.IntentSender;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.profileinstaller.DeviceProfileWriter;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f194j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;

    public /* synthetic */ l(int i10, int i11, Object obj, Object obj2) {
        this.f194j = i11;
        this.k = obj;
        this.l = i10;
        this.m = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f194j) {
            case 0:
                ComponentActivity$activityResultRegistry$1.onLaunch$lambda$0((ComponentActivity$activityResultRegistry$1) this.k, this.l, (ActivityResultContract.SynchronousResult) this.m);
                break;
            case 1:
                ComponentActivity$activityResultRegistry$1.onLaunch$lambda$1((ComponentActivity$activityResultRegistry$1) this.k, this.l, (IntentSender.SendIntentException) this.m);
                break;
            case 2:
                ListenerSet.lambda$queueEvent$0((CopyOnWriteArraySet) this.k, this.l, (ListenerSet.Event) this.m);
                break;
            case 3:
                ((DrmSessionEventListener.EventDispatcher) this.k).lambda$drmSessionAcquired$0((DrmSessionEventListener) this.m, this.l);
                break;
            default:
                ((DeviceProfileWriter) this.k).lambda$result$0(this.l, this.m);
                break;
        }
    }

    public /* synthetic */ l(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i10) {
        this.f194j = 3;
        this.k = eventDispatcher;
        this.m = drmSessionEventListener;
        this.l = i10;
    }
}
