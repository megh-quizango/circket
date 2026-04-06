package androidx.browser.trusted;

import android.app.job.JobParameters;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.Uri;
import android.view.View;
import androidx.constraintlayout.motion.widget.ViewTransition;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.Violation;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.audio.AudioManagerCompat;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import androidx.media3.ui.PlayerView;
import androidx.room.MultiInstanceInvalidationClient;
import androidx.room.MultiInstanceInvalidationClient$callback$1;
import androidx.room.TransactionExecutor;
import androidx.work.impl.WorkerWrapper;
import androidx.work.impl.constraints.trackers.ConstraintTracker;
import androidx.work.impl.utils.WorkForegroundRunnable;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.firebase.appcheck.AppCheckTokenResult;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.database.android.AndroidAppCheckTokenProvider;
import com.google.firebase.database.android.AndroidAuthTokenProvider;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.internal.InternalTokenResult;
import com.google.firebase.remoteconfig.ConfigUpdate;
import ga.w;
import java.util.List;
import p3.n0;
import u3.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f218j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f218j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f218j;
        Object obj = this.l;
        Object obj2 = this.k;
        switch (i10) {
            case 0:
                ((TrustedWebActivityServiceConnectionPool) obj2).lambda$connect$0((Uri) obj);
                break;
            case 1:
                ((ViewTransition) obj2).lambda$applyTransition$0((View[]) obj);
                break;
            case 2:
                ((ResourcesCompat.FontCallback) obj2).lambda$callbackSuccessAsync$0((Typeface) obj);
                break;
            case 3:
                ((SimpleBasePlayer) obj2).lambda$updateStateForPendingOperation$64((f0) obj);
                break;
            case 4:
                AudioManagerCompat.lambda$getAudioManager$0((Context) obj2, (ConditionVariable) obj);
                break;
            case 5:
                ((MediaMetricsListener) obj2).lambda$reportTrackChangeEvent$3((TrackChangeEvent) obj);
                break;
            case 6:
                ((MediaMetricsListener) obj2).lambda$maybeReportNetworkChange$1((NetworkEvent) obj);
                break;
            case 7:
                ((MediaMetricsListener) obj2).lambda$maybeReportPlaybackError$0((PlaybackErrorEvent) obj);
                break;
            case 8:
                ((MediaMetricsListener) obj2).lambda$finishCurrentSession$4((PlaybackMetrics) obj);
                break;
            case 9:
                ((MediaMetricsListener) obj2).lambda$maybeReportPlaybackStateChange$2((PlaybackStateEvent) obj);
                break;
            case 10:
                ((SphericalGLSurfaceView) obj2).lambda$onSurfaceTextureAvailable$1((SurfaceTexture) obj);
                break;
            case 11:
                ((PlayerView) obj2).lambda$onImageAvailable$1((Bitmap) obj);
                break;
            case 12:
                MultiInstanceInvalidationClient$callback$1.onInvalidation$lambda$0((MultiInstanceInvalidationClient) obj2, (String[]) obj);
                break;
            case 13:
                TransactionExecutor.execute$lambda$1$lambda$0((Runnable) obj2, (TransactionExecutor) obj);
                break;
            case 14:
                ((WorkerWrapper) obj2).lambda$runWorker$0((f0) obj);
                break;
            case 15:
                ConstraintTracker._set_state_$lambda$4$lambda$3((List) obj2, (ConstraintTracker) obj);
                break;
            case 16:
                ((WorkForegroundRunnable) obj2).lambda$run$0((SettableFuture) obj);
                break;
            case 17:
                ((UserMetadata) obj2).lambda$updateRolloutsState$1((List) obj);
                break;
            case 18:
                AndroidAppCheckTokenProvider.lambda$addTokenChangeListener$3((TokenProvider.TokenChangeListener) obj2, (AppCheckTokenResult) obj);
                break;
            case 19:
                AndroidAuthTokenProvider.lambda$addTokenChangeListener$3((TokenProvider.TokenChangeListener) obj2, (InternalTokenResult) obj);
                break;
            case 20:
                ea.f0.h0((w) obj2, (ConfigUpdate) obj);
                break;
            case 21:
                FragmentStrictMode.handlePolicyViolation$lambda$0((FragmentStrictMode.Policy) obj2, (Violation) obj);
                break;
            case 22:
                FragmentStrictMode.handlePolicyViolation$lambda$1((String) obj2, (Violation) obj);
                break;
            case 23:
                ConstraintTrackingWorker.setupAndRunConstraintTrackingWork$lambda$2((ConstraintTrackingWorker) obj2, (f0) obj);
                break;
            case 24:
                int i11 = JobInfoSchedulerService.f1063j;
                ((JobInfoSchedulerService) obj2).jobFinished((JobParameters) obj, false);
                break;
            default:
                ((u3.w) obj2).n((n0) obj);
                break;
        }
    }
}
