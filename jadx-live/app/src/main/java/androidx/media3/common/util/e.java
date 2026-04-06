package androidx.media3.common.util;

import android.media.AudioTrack;
import android.os.Handler;
import androidx.media3.common.Format;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioTrackAudioOutput;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.KeyRequestInfo;
import androidx.room.QueryInterceptorDatabase;
import androidx.work.WorkRequest;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.WorkerUpdater;
import androidx.work.impl.utils.futures.SettableFuture;
import com.google.android.gms.common.util.BiConsumer;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.onesignal.core.activities.PermissionsActivity;
import java.util.ArrayList;
import java.util.Map;
import u3.f0;
import u3.l0;
import u3.u;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f565j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ e(Object obj, Object obj2, Object obj3, int i10) {
        this.f565j = i10;
        this.l = obj;
        this.k = obj2;
        this.m = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f565j) {
            case 0:
                Util.lambda$transformFutureAsync$2((f0) this.l, (l0) this.k, (u) this.m);
                break;
            case 1:
                Util.lambda$postOrRunWithCompletion$0((l0) this.k, (Runnable) this.l, this.m);
                break;
            case 2:
                ((AudioRendererEventListener.EventDispatcher) this.l).lambda$inputFormatChanged$2((Format) this.k, (DecoderReuseEvaluation) this.m);
                break;
            case 3:
                AudioTrackAudioOutput.lambda$releaseAudioTrackAsync$1((AudioTrack) this.l, (Handler) this.k, (ListenerSet) this.m);
                break;
            case 4:
                ((DrmSessionEventListener.EventDispatcher) this.l).lambda$drmSessionManagerError$2((DrmSessionEventListener) this.k, (Exception) this.m);
                break;
            case 5:
                ((DrmSessionEventListener.EventDispatcher) this.l).lambda$drmKeysLoaded$1((DrmSessionEventListener) this.k, (KeyRequestInfo) this.m);
                break;
            case 6:
                QueryInterceptorDatabase.query$lambda$7((QueryInterceptorDatabase) this.l, (String) this.k, (Object[]) this.m);
                break;
            case 7:
                QueryInterceptorDatabase.execSQL$lambda$11((QueryInterceptorDatabase) this.l, (String) this.k, (ArrayList) this.m);
                break;
            case 8:
                WorkerUpdater.updateWorkImpl$lambda$2((SettableFuture) this.l, (WorkManagerImpl) this.k, (WorkRequest) this.m);
                break;
            case 9:
                PermissionsActivity.onRequestPermissionsResult$lambda$0((PermissionsActivity) this.l, (String[]) this.k, (int[]) this.m);
                break;
            case 10:
                ((CrashlyticsCore) this.l).lambda$logException$1((Throwable) this.k, (Map) this.m);
                break;
            case 11:
                ((BiConsumer) this.l).accept((String) this.k, (ConfigContainer) this.m);
                break;
            default:
                com.onesignal.core.internal.application.impl.a.decorViewReady$lambda$1((com.onesignal.core.internal.application.impl.a) this.l, (Runnable) this.k, (com.onesignal.core.internal.application.impl.a) this.m);
                break;
        }
    }

    public /* synthetic */ e(l0 l0Var, Runnable runnable, Object obj) {
        this.f565j = 1;
        this.k = l0Var;
        this.l = runnable;
        this.m = obj;
    }
}
