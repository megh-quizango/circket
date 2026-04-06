.class public final synthetic Landroidx/media3/common/util/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Landroidx/media3/common/util/e;->j:I

    iput-object p1, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lu3/l0;Ljava/lang/Runnable;Ljava/lang/Object;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Landroidx/media3/common/util/e;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/media3/common/util/e;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    .line 9
    .line 10
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/lang/Runnable;

    .line 13
    .line 14
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, Lcom/onesignal/core/internal/application/impl/a;->b(Lcom/onesignal/core/internal/application/impl/a;Ljava/lang/Runnable;Lcom/onesignal/core/internal/application/impl/a;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lcom/google/android/gms/common/util/BiConsumer;

    .line 25
    .line 26
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v2, Lcom/google/firebase/remoteconfig/internal/ConfigContainer;

    .line 33
    .line 34
    invoke-static {v0, v1, v2}, Lcom/google/firebase/remoteconfig/internal/ConfigGetParameterHandler;->a(Lcom/google/android/gms/common/util/BiConsumer;Ljava/lang/String;Lcom/google/firebase/remoteconfig/internal/ConfigContainer;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lcom/google/firebase/crashlytics/internal/common/CrashlyticsCore;

    .line 41
    .line 42
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Ljava/lang/Throwable;

    .line 45
    .line 46
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v2, Ljava/util/Map;

    .line 49
    .line 50
    invoke-static {v0, v1, v2}, Lcom/google/firebase/crashlytics/internal/common/CrashlyticsCore;->i(Lcom/google/firebase/crashlytics/internal/common/CrashlyticsCore;Ljava/lang/Throwable;Ljava/util/Map;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :pswitch_2
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Lcom/onesignal/core/activities/PermissionsActivity;

    .line 57
    .line 58
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, [Ljava/lang/String;

    .line 61
    .line 62
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, [I

    .line 65
    .line 66
    invoke-static {v0, v1, v2}, Lcom/onesignal/core/activities/PermissionsActivity;->a(Lcom/onesignal/core/activities/PermissionsActivity;[Ljava/lang/String;[I)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_3
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast v0, Landroidx/work/impl/utils/futures/SettableFuture;

    .line 73
    .line 74
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v1, Landroidx/work/impl/WorkManagerImpl;

    .line 77
    .line 78
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast v2, Landroidx/work/WorkRequest;

    .line 81
    .line 82
    invoke-static {v0, v1, v2}, Landroidx/work/impl/WorkerUpdater;->b(Landroidx/work/impl/utils/futures/SettableFuture;Landroidx/work/impl/WorkManagerImpl;Landroidx/work/WorkRequest;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :pswitch_4
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, Landroidx/room/QueryInterceptorDatabase;

    .line 89
    .line 90
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v1, Ljava/lang/String;

    .line 93
    .line 94
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v2, Ljava/util/ArrayList;

    .line 97
    .line 98
    invoke-static {v0, v1, v2}, Landroidx/room/QueryInterceptorDatabase;->a(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_5
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Landroidx/room/QueryInterceptorDatabase;

    .line 105
    .line 106
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v1, Ljava/lang/String;

    .line 109
    .line 110
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v2, [Ljava/lang/Object;

    .line 113
    .line 114
    invoke-static {v0, v1, v2}, Landroidx/room/QueryInterceptorDatabase;->g(Landroidx/room/QueryInterceptorDatabase;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :pswitch_6
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 119
    .line 120
    check-cast v0, Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;

    .line 121
    .line 122
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v1, Landroidx/media3/exoplayer/drm/DrmSessionEventListener;

    .line 125
    .line 126
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v2, Landroidx/media3/exoplayer/drm/KeyRequestInfo;

    .line 129
    .line 130
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;->f(Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;Landroidx/media3/exoplayer/drm/DrmSessionEventListener;Landroidx/media3/exoplayer/drm/KeyRequestInfo;)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :pswitch_7
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v0, Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;

    .line 137
    .line 138
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v1, Landroidx/media3/exoplayer/drm/DrmSessionEventListener;

    .line 141
    .line 142
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v2, Ljava/lang/Exception;

    .line 145
    .line 146
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;->d(Landroidx/media3/exoplayer/drm/DrmSessionEventListener$EventDispatcher;Landroidx/media3/exoplayer/drm/DrmSessionEventListener;Ljava/lang/Exception;)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :pswitch_8
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v0, Landroid/media/AudioTrack;

    .line 153
    .line 154
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v1, Landroid/os/Handler;

    .line 157
    .line 158
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v2, Landroidx/media3/common/util/ListenerSet;

    .line 161
    .line 162
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/audio/AudioTrackAudioOutput;->a(Landroid/media/AudioTrack;Landroid/os/Handler;Landroidx/media3/common/util/ListenerSet;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :pswitch_9
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v0, Landroidx/media3/exoplayer/audio/AudioRendererEventListener$EventDispatcher;

    .line 169
    .line 170
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v1, Landroidx/media3/common/Format;

    .line 173
    .line 174
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v2, Landroidx/media3/exoplayer/DecoderReuseEvaluation;

    .line 177
    .line 178
    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/audio/AudioRendererEventListener$EventDispatcher;->i(Landroidx/media3/exoplayer/audio/AudioRendererEventListener$EventDispatcher;Landroidx/media3/common/Format;Landroidx/media3/exoplayer/DecoderReuseEvaluation;)V

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :pswitch_a
    iget-object v0, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v0, Lu3/l0;

    .line 185
    .line 186
    iget-object v1, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 187
    .line 188
    check-cast v1, Ljava/lang/Runnable;

    .line 189
    .line 190
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 191
    .line 192
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/Util;->a(Lu3/l0;Ljava/lang/Runnable;Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    return-void

    .line 196
    :pswitch_b
    iget-object v0, p0, Landroidx/media3/common/util/e;->l:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v0, Lu3/f0;

    .line 199
    .line 200
    iget-object v1, p0, Landroidx/media3/common/util/e;->k:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v1, Lu3/l0;

    .line 203
    .line 204
    iget-object v2, p0, Landroidx/media3/common/util/e;->m:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v2, Lu3/u;

    .line 207
    .line 208
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/Util;->c(Lu3/f0;Lu3/l0;Lu3/u;)V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    nop

    .line 213
    :pswitch_data_0
    .packed-switch 0x0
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
