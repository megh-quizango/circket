.class public final synthetic Laa/n;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/a;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Laa/n;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Laa/n;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Laa/n;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lra/q;

    .line 9
    .line 10
    iget-object v1, v0, Lra/q;->k:[Lra/p;

    .line 11
    .line 12
    invoke-static {v0, v1}, Lta/u0;->d(Lra/p;[Lra/p;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :pswitch_0
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lpa/d;

    .line 24
    .line 25
    sget-object v1, Lra/c;->a:Lra/c;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    new-array v2, v2, [Lra/p;

    .line 29
    .line 30
    new-instance v3, Laa/o;

    .line 31
    .line 32
    const/16 v4, 0xb

    .line 33
    .line 34
    invoke-direct {v3, v0, v4}, Laa/o;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    const-string v4, "kotlinx.serialization.Polymorphic"

    .line 38
    .line 39
    invoke-static {v4, v1, v2, v3}, Lpa/e;->e(Ljava/lang/String;Lra/u;[Lra/p;Ls9/c;)Lra/q;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget-object v0, v0, Lpa/d;->a:Lz9/c;

    .line 44
    .line 45
    const-string v2, "context"

    .line 46
    .line 47
    invoke-static {v0, v2}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance v2, Lra/b;

    .line 51
    .line 52
    invoke-direct {v2, v1, v0}, Lra/b;-><init>(Lra/p;Lz9/c;)V

    .line 53
    .line 54
    .line 55
    return-object v2

    .line 56
    :pswitch_1
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v0, Lokio/internal/ResourceFileSystem;

    .line 59
    .line 60
    invoke-static {v0}, Lokio/internal/ResourceFileSystem;->b(Lokio/internal/ResourceFileSystem;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    return-object v0

    .line 65
    :pswitch_2
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Lkotlin/jvm/internal/l0;

    .line 68
    .line 69
    invoke-static {v0}, Lokhttp3/internal/ws/RealWebSocket;->c(Lkotlin/jvm/internal/l0;)Ld9/r0;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    return-object v0

    .line 74
    :pswitch_3
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast v0, Lokhttp3/internal/ws/WebSocketWriter;

    .line 77
    .line 78
    invoke-static {v0}, Lokhttp3/internal/ws/RealWebSocket;->a(Lokhttp3/internal/ws/WebSocketWriter;)Ld9/r0;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    return-object v0

    .line 83
    :pswitch_4
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v0, Lokhttp3/internal/ws/RealWebSocket;

    .line 86
    .line 87
    invoke-static {v0}, Lokhttp3/internal/ws/RealWebSocket;->b(Lokhttp3/internal/ws/RealWebSocket;)Ld9/r0;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    return-object v0

    .line 92
    :pswitch_5
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v0, Lokhttp3/internal/http2/Http2Connection;

    .line 95
    .line 96
    invoke-static {v0}, Lokhttp3/internal/http2/Http2Connection;->g(Lokhttp3/internal/http2/Http2Connection;)Ld9/r0;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    return-object v0

    .line 101
    :pswitch_6
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v0, Lokhttp3/Handshake;

    .line 104
    .line 105
    invoke-static {v0}, Lokhttp3/internal/connection/ConnectPlan;->b(Lokhttp3/Handshake;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    return-object v0

    .line 110
    :pswitch_7
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v0, Ls9/a;

    .line 113
    .line 114
    invoke-static {v0}, Lokhttp3/Handshake;->a(Ls9/a;)Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    return-object v0

    .line 119
    :pswitch_8
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v0, Landroidx/compose/ui/text/platform/style/ShaderBrushSpan;

    .line 122
    .line 123
    invoke-static {v0}, Landroidx/compose/ui/text/platform/style/ShaderBrushSpan;->a(Landroidx/compose/ui/text/platform/style/ShaderBrushSpan;)Landroid/graphics/Shader;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    return-object v0

    .line 128
    :pswitch_9
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, [Ljava/lang/Object;

    .line 131
    .line 132
    invoke-static {v0}, Lkotlin/jvm/internal/s;->l([Ljava/lang/Object;)Lkotlin/jvm/internal/e;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    return-object v0

    .line 137
    :pswitch_a
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v0, Landroidx/savedstate/SavedStateRegistryOwner;

    .line 140
    .line 141
    invoke-static {v0}, Landroidx/savedstate/SavedStateRegistryController$Companion;->a(Landroidx/savedstate/SavedStateRegistryOwner;)Ld9/r0;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    return-object v0

    .line 146
    :pswitch_b
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v0, Landroidx/compose/runtime/snapshots/SnapshotStateObserver;

    .line 149
    .line 150
    invoke-static {v0}, Landroidx/compose/runtime/snapshots/SnapshotStateObserver;->b(Landroidx/compose/runtime/snapshots/SnapshotStateObserver;)Ld9/r0;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    return-object v0

    .line 155
    :pswitch_c
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 156
    .line 157
    check-cast v0, Landroidx/activity/result/ActivityResultCallerLauncher;

    .line 158
    .line 159
    invoke-static {v0}, Landroidx/activity/result/ActivityResultCallerLauncher;->a(Landroidx/activity/result/ActivityResultCallerLauncher;)Landroidx/activity/result/ActivityResultCallerLauncher$resultContract$2$1;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    return-object v0

    .line 164
    :pswitch_d
    iget-object v0, p0, Laa/n;->k:Ljava/lang/Object;

    .line 165
    .line 166
    return-object v0

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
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
