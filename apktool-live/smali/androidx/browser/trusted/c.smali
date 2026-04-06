.class public final synthetic Landroidx/browser/trusted/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Landroidx/browser/trusted/c;->j:I

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/browser/trusted/c;->k:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/browser/trusted/c;->l:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/browser/trusted/c;->j:I

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/browser/trusted/c;->l:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/browser/trusted/c;->k:Ljava/lang/Object;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lu3/w;

    .line 11
    .line 12
    check-cast v1, Lp3/n0;

    .line 13
    .line 14
    invoke-virtual {v2, v1}, Lu3/w;->n(Lp3/n0;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    check-cast v2, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;

    .line 19
    .line 20
    check-cast v1, Landroid/app/job/JobParameters;

    .line 21
    .line 22
    sget v0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/JobInfoSchedulerService;->j:I

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {v2, v1, v0}, Landroid/app/job/JobService;->jobFinished(Landroid/app/job/JobParameters;Z)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_1
    check-cast v2, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    .line 30
    .line 31
    check-cast v1, Lu3/f0;

    .line 32
    .line 33
    invoke-static {v2, v1}, Landroidx/work/impl/workers/ConstraintTrackingWorker;->b(Landroidx/work/impl/workers/ConstraintTrackingWorker;Lu3/f0;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_2
    check-cast v2, Ljava/lang/String;

    .line 38
    .line 39
    check-cast v1, Landroidx/fragment/app/strictmode/Violation;

    .line 40
    .line 41
    invoke-static {v2, v1}, Landroidx/fragment/app/strictmode/FragmentStrictMode;->a(Ljava/lang/String;Landroidx/fragment/app/strictmode/Violation;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_3
    check-cast v2, Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;

    .line 46
    .line 47
    check-cast v1, Landroidx/fragment/app/strictmode/Violation;

    .line 48
    .line 49
    invoke-static {v2, v1}, Landroidx/fragment/app/strictmode/FragmentStrictMode;->b(Landroidx/fragment/app/strictmode/FragmentStrictMode$Policy;Landroidx/fragment/app/strictmode/Violation;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :pswitch_4
    check-cast v2, Lga/w;

    .line 54
    .line 55
    check-cast v1, Lcom/google/firebase/remoteconfig/ConfigUpdate;

    .line 56
    .line 57
    invoke-static {v2, v1}, Lcom/google/firebase/remoteconfig/RemoteConfigKt$configUpdates$1$registration$1;->a(Lga/w;Lcom/google/firebase/remoteconfig/ConfigUpdate;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :pswitch_5
    check-cast v2, Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;

    .line 62
    .line 63
    check-cast v1, Lcom/google/firebase/internal/InternalTokenResult;

    .line 64
    .line 65
    invoke-static {v2, v1}, Lcom/google/firebase/database/android/AndroidAuthTokenProvider;->c(Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;Lcom/google/firebase/internal/InternalTokenResult;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_6
    check-cast v2, Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;

    .line 70
    .line 71
    check-cast v1, Lcom/google/firebase/appcheck/AppCheckTokenResult;

    .line 72
    .line 73
    invoke-static {v2, v1}, Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider;->f(Lcom/google/firebase/database/core/TokenProvider$TokenChangeListener;Lcom/google/firebase/appcheck/AppCheckTokenResult;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :pswitch_7
    check-cast v2, Lcom/google/firebase/crashlytics/internal/metadata/UserMetadata;

    .line 78
    .line 79
    check-cast v1, Ljava/util/List;

    .line 80
    .line 81
    invoke-static {v2, v1}, Lcom/google/firebase/crashlytics/internal/metadata/UserMetadata;->b(Lcom/google/firebase/crashlytics/internal/metadata/UserMetadata;Ljava/util/List;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :pswitch_8
    check-cast v2, Landroidx/work/impl/utils/WorkForegroundRunnable;

    .line 86
    .line 87
    check-cast v1, Landroidx/work/impl/utils/futures/SettableFuture;

    .line 88
    .line 89
    invoke-static {v2, v1}, Landroidx/work/impl/utils/WorkForegroundRunnable;->a(Landroidx/work/impl/utils/WorkForegroundRunnable;Landroidx/work/impl/utils/futures/SettableFuture;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :pswitch_9
    check-cast v2, Ljava/util/List;

    .line 94
    .line 95
    check-cast v1, Landroidx/work/impl/constraints/trackers/ConstraintTracker;

    .line 96
    .line 97
    invoke-static {v2, v1}, Landroidx/work/impl/constraints/trackers/ConstraintTracker;->a(Ljava/util/List;Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V

    .line 98
    .line 99
    .line 100
    return-void

    .line 101
    :pswitch_a
    check-cast v2, Landroidx/work/impl/WorkerWrapper;

    .line 102
    .line 103
    check-cast v1, Lu3/f0;

    .line 104
    .line 105
    invoke-static {v2, v1}, Landroidx/work/impl/WorkerWrapper;->a(Landroidx/work/impl/WorkerWrapper;Lu3/f0;)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :pswitch_b
    check-cast v2, Ljava/lang/Runnable;

    .line 110
    .line 111
    check-cast v1, Landroidx/room/TransactionExecutor;

    .line 112
    .line 113
    invoke-static {v2, v1}, Landroidx/room/TransactionExecutor;->a(Ljava/lang/Runnable;Landroidx/room/TransactionExecutor;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :pswitch_c
    check-cast v2, Landroidx/room/MultiInstanceInvalidationClient;

    .line 118
    .line 119
    check-cast v1, [Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {v2, v1}, Landroidx/room/MultiInstanceInvalidationClient$callback$1;->a(Landroidx/room/MultiInstanceInvalidationClient;[Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :pswitch_d
    check-cast v2, Landroidx/media3/ui/PlayerView;

    .line 126
    .line 127
    check-cast v1, Landroid/graphics/Bitmap;

    .line 128
    .line 129
    invoke-static {v2, v1}, Landroidx/media3/ui/PlayerView;->a(Landroidx/media3/ui/PlayerView;Landroid/graphics/Bitmap;)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :pswitch_e
    check-cast v2, Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;

    .line 134
    .line 135
    check-cast v1, Landroid/graphics/SurfaceTexture;

    .line 136
    .line 137
    invoke-static {v2, v1}, Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;->b(Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;Landroid/graphics/SurfaceTexture;)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :pswitch_f
    check-cast v2, Landroidx/media3/exoplayer/analytics/MediaMetricsListener;

    .line 142
    .line 143
    check-cast v1, Landroid/media/metrics/PlaybackStateEvent;

    .line 144
    .line 145
    invoke-static {v2, v1}, Landroidx/media3/exoplayer/analytics/MediaMetricsListener;->e(Landroidx/media3/exoplayer/analytics/MediaMetricsListener;Landroid/media/metrics/PlaybackStateEvent;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :pswitch_10
    check-cast v2, Landroidx/media3/exoplayer/analytics/MediaMetricsListener;

    .line 150
    .line 151
    check-cast v1, Landroid/media/metrics/PlaybackMetrics;

    .line 152
    .line 153
    invoke-static {v2, v1}, Landroidx/media3/exoplayer/analytics/MediaMetricsListener;->b(Landroidx/media3/exoplayer/analytics/MediaMetricsListener;Landroid/media/metrics/PlaybackMetrics;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :pswitch_11
    check-cast v2, Landroidx/media3/exoplayer/analytics/MediaMetricsListener;

    .line 158
    .line 159
    check-cast v1, Landroid/media/metrics/PlaybackErrorEvent;

    .line 160
    .line 161
    invoke-static {v2, v1}, Landroidx/media3/exoplayer/analytics/MediaMetricsListener;->a(Landroidx/media3/exoplayer/analytics/MediaMetricsListener;Landroid/media/metrics/PlaybackErrorEvent;)V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :pswitch_12
    check-cast v2, Landroidx/media3/exoplayer/analytics/MediaMetricsListener;

    .line 166
    .line 167
    check-cast v1, Landroid/media/metrics/NetworkEvent;

    .line 168
    .line 169
    invoke-static {v2, v1}, Landroidx/media3/exoplayer/analytics/MediaMetricsListener;->c(Landroidx/media3/exoplayer/analytics/MediaMetricsListener;Landroid/media/metrics/NetworkEvent;)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :pswitch_13
    check-cast v2, Landroidx/media3/exoplayer/analytics/MediaMetricsListener;

    .line 174
    .line 175
    check-cast v1, Landroid/media/metrics/TrackChangeEvent;

    .line 176
    .line 177
    invoke-static {v2, v1}, Landroidx/media3/exoplayer/analytics/MediaMetricsListener;->d(Landroidx/media3/exoplayer/analytics/MediaMetricsListener;Landroid/media/metrics/TrackChangeEvent;)V

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :pswitch_14
    check-cast v2, Landroid/content/Context;

    .line 182
    .line 183
    check-cast v1, Landroidx/media3/common/util/ConditionVariable;

    .line 184
    .line 185
    invoke-static {v2, v1}, Landroidx/media3/common/audio/AudioManagerCompat;->a(Landroid/content/Context;Landroidx/media3/common/util/ConditionVariable;)V

    .line 186
    .line 187
    .line 188
    return-void

    .line 189
    :pswitch_15
    check-cast v2, Landroidx/media3/common/SimpleBasePlayer;

    .line 190
    .line 191
    check-cast v1, Lu3/f0;

    .line 192
    .line 193
    invoke-static {v2, v1}, Landroidx/media3/common/SimpleBasePlayer;->d(Landroidx/media3/common/SimpleBasePlayer;Lu3/f0;)V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :pswitch_16
    check-cast v2, Landroidx/core/content/res/ResourcesCompat$FontCallback;

    .line 198
    .line 199
    check-cast v1, Landroid/graphics/Typeface;

    .line 200
    .line 201
    invoke-static {v2, v1}, Landroidx/core/content/res/ResourcesCompat$FontCallback;->a(Landroidx/core/content/res/ResourcesCompat$FontCallback;Landroid/graphics/Typeface;)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :pswitch_17
    check-cast v2, Landroidx/constraintlayout/motion/widget/ViewTransition;

    .line 206
    .line 207
    check-cast v1, [Landroid/view/View;

    .line 208
    .line 209
    invoke-static {v2, v1}, Landroidx/constraintlayout/motion/widget/ViewTransition;->a(Landroidx/constraintlayout/motion/widget/ViewTransition;[Landroid/view/View;)V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :pswitch_18
    check-cast v2, Landroidx/browser/trusted/TrustedWebActivityServiceConnectionPool;

    .line 214
    .line 215
    check-cast v1, Landroid/net/Uri;

    .line 216
    .line 217
    invoke-static {v2, v1}, Landroidx/browser/trusted/TrustedWebActivityServiceConnectionPool;->a(Landroidx/browser/trusted/TrustedWebActivityServiceConnectionPool;Landroid/net/Uri;)V

    .line 218
    .line 219
    .line 220
    return-void

    .line 221
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
