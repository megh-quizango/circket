package androidx.media3.exoplayer.analytics;

import android.app.Activity;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.drm.KeyRequestInfo;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import ea.i0;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements ListenerSet.Event, ListenerSet.IterationFinishedEvent, CallbackToFutureAdapter.Resolver, Continuation, OnCompleteListener, v1.b, u1.m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f573j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f573j = i10;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095 A[Catch: all -> 0x0129, TryCatch #0 {all -> 0x0129, blocks: (B:22:0x008f, B:24:0x0095, B:26:0x00a5, B:27:0x00b1), top: B:54:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    @Override // u1.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.analytics.a.apply(java.lang.Object):java.lang.Object");
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return CoroutineAdapterKt.asListenableFuture$lambda$0((i0) this.k, this.l, completer);
    }

    @Override // v1.b
    public Object execute() {
        switch (this.f573j) {
            case 17:
                t1.j jVar = (t1.j) this.k;
                Iterable iterable = (Iterable) this.l;
                u1.o oVar = (u1.o) jVar.c;
                oVar.getClass();
                if (iterable.iterator().hasNext()) {
                    oVar.a().compileStatement("DELETE FROM events WHERE _id in " + u1.o.g(iterable)).execute();
                    break;
                }
                break;
            default:
                t1.j jVar2 = (t1.j) this.k;
                for (Map.Entry entry : ((HashMap) this.l).entrySet()) {
                    ((u1.o) jVar2.f3652i).e(((Integer) entry.getValue()).intValue(), q1.d.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f573j) {
            case 0:
                ((AnalyticsListener) obj).onPlaybackParametersChanged((AnalyticsListener.EventTime) this.k, (PlaybackParameters) this.l);
                break;
            case 1:
                ((AnalyticsListener) obj).onTrackSelectionParametersChanged((AnalyticsListener.EventTime) this.k, (TrackSelectionParameters) this.l);
                break;
            case 2:
                ((AnalyticsListener) obj).onAvailableCommandsChanged((AnalyticsListener.EventTime) this.k, (Player.Commands) this.l);
                break;
            case 3:
            default:
                ((AnalyticsListener) obj).onCues((AnalyticsListener.EventTime) this.k, (CueGroup) this.l);
                break;
            case 4:
                ((AnalyticsListener) obj).onAudioAttributesChanged((AnalyticsListener.EventTime) this.k, (AudioAttributes) this.l);
                break;
            case 5:
                ((AnalyticsListener) obj).onMetadata((AnalyticsListener.EventTime) this.k, (Metadata) this.l);
                break;
            case 6:
                ((AnalyticsListener) obj).onTracksChanged((AnalyticsListener.EventTime) this.k, (Tracks) this.l);
                break;
            case 7:
                DefaultAnalyticsCollector.lambda$onDrmKeysLoaded$65((AnalyticsListener.EventTime) this.k, (KeyRequestInfo) this.l, (AnalyticsListener) obj);
                break;
            case 8:
                ((AnalyticsListener) obj).onCues((AnalyticsListener.EventTime) this.k, (List<Cue>) this.l);
                break;
            case 9:
                ((AnalyticsListener) obj).onDeviceInfoChanged((AnalyticsListener.EventTime) this.k, (DeviceInfo) this.l);
                break;
            case 10:
                DefaultAnalyticsCollector.lambda$onVideoSizeChanged$59((AnalyticsListener.EventTime) this.k, (VideoSize) this.l, (AnalyticsListener) obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        d0.c cVar = (d0.c) this.k;
        Activity activity = (Activity) this.l;
        if (!task.isSuccessful()) {
            p4.c.a(activity, activity.getPackageName());
            return;
        }
        Task taskL = cVar.l(activity, (k3.b) task.getResult());
        taskL.addOnCompleteListener(new g3.z(2));
        taskL.addOnFailureListener(new p4.b(activity, 0));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f573j) {
            case 13:
                return ((ConfigFetchHandler) this.k).lambda$fetchIfCacheExpiredAndNotThrottled$3((Date) this.l, task);
            case 14:
                return ((ConfigFetchHandler) this.k).lambda$fetchNowWithTypeAndAttemptNumber$1((HashMap) this.l, task);
            default:
                return ((ConfigRealtimeHttpClient) this.k).lambda$beginRealtimeHttpStream$1((Task) this.l, task);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        ((DefaultAnalyticsCollector) this.k).lambda$setPlayer$0((Player) this.l, (AnalyticsListener) obj, flagSet);
    }
}
