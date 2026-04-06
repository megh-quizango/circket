.class public final synthetic Landroidx/media3/exoplayer/source/preload/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Landroidx/media3/exoplayer/source/preload/b;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/b;->k:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/media3/exoplayer/source/preload/b;->n:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Landroidx/media3/exoplayer/source/preload/b;->l:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, Landroidx/media3/exoplayer/source/preload/b;->m:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/b;->j:I

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/source/preload/b;->m:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/media3/exoplayer/source/preload/b;->l:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, Landroidx/media3/exoplayer/source/preload/b;->n:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, p0, Landroidx/media3/exoplayer/source/preload/b;->k:Ljava/lang/Object;

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast v4, Ls1/a;

    .line 15
    .line 16
    check-cast v3, Ln1/x;

    .line 17
    .line 18
    check-cast v2, Lk1/k;

    .line 19
    .line 20
    check-cast v1, Ln1/j;

    .line 21
    .line 22
    sget-object v0, Ls1/a;->f:Ljava/util/logging/Logger;

    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    sget-object v0, Ls1/a;->f:Ljava/util/logging/Logger;

    .line 28
    .line 29
    const-string v5, "Transport backend \'"

    .line 30
    .line 31
    :try_start_0
    iget-object v6, v4, Ls1/a;->c:Lo1/e;

    .line 32
    .line 33
    invoke-virtual {v3}, Ln1/x;->a()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v7

    .line 37
    check-cast v6, Lo1/k;

    .line 38
    .line 39
    invoke-virtual {v6, v7}, Lo1/k;->a(Ljava/lang/String;)Lo1/m;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    if-nez v6, :cond_0

    .line 44
    .line 45
    invoke-virtual {v3}, Ln1/x;->a()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-instance v3, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v1, "\' is not registered"

    .line 58
    .line 59
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 70
    .line 71
    invoke-direct {v3, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v2, v3}, Lk1/k;->a(Ljava/lang/Exception;)V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catch_0
    move-exception v1

    .line 79
    goto :goto_0

    .line 80
    :cond_0
    check-cast v6, Ll1/c;

    .line 81
    .line 82
    invoke-virtual {v6, v1}, Ll1/c;->a(Ln1/r;)Ln1/r;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iget-object v5, v4, Ls1/a;->e:Lv1/c;

    .line 87
    .line 88
    new-instance v6, Landroidx/media3/exoplayer/hls/a;

    .line 89
    .line 90
    const/16 v7, 0x9

    .line 91
    .line 92
    invoke-direct {v6, v4, v3, v1, v7}, Landroidx/media3/exoplayer/hls/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 93
    .line 94
    .line 95
    check-cast v5, Lu1/o;

    .line 96
    .line 97
    invoke-virtual {v5, v6}, Lu1/o;->f(Lv1/b;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    const/4 v1, 0x0

    .line 101
    invoke-interface {v2, v1}, Lk1/k;->a(Ljava/lang/Exception;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    const-string v4, "Error scheduling event "

    .line 108
    .line 109
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {v0, v3}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-interface {v2, v1}, Lk1/k;->a(Ljava/lang/Exception;)V

    .line 127
    .line 128
    .line 129
    :goto_1
    return-void

    .line 130
    :pswitch_0
    check-cast v4, Lcom/google/firebase/crashlytics/internal/metadata/UserMetadata;

    .line 131
    .line 132
    check-cast v3, Ljava/lang/String;

    .line 133
    .line 134
    check-cast v2, Ljava/util/Map;

    .line 135
    .line 136
    check-cast v1, Ljava/util/List;

    .line 137
    .line 138
    invoke-static {v4, v3, v2, v1}, Lcom/google/firebase/crashlytics/internal/metadata/UserMetadata;->c(Lcom/google/firebase/crashlytics/internal/metadata/UserMetadata;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :pswitch_1
    check-cast v4, Landroidx/media3/exoplayer/source/preload/BasePreloadManager;

    .line 143
    .line 144
    check-cast v3, Landroidx/media3/exoplayer/source/MediaSource;

    .line 145
    .line 146
    check-cast v2, Lo3/o;

    .line 147
    .line 148
    check-cast v1, Landroidx/media3/exoplayer/source/preload/PreloadException;

    .line 149
    .line 150
    invoke-static {v4, v3, v2, v1}, Landroidx/media3/exoplayer/source/preload/BasePreloadManager;->j(Landroidx/media3/exoplayer/source/preload/BasePreloadManager;Landroidx/media3/exoplayer/source/MediaSource;Lo3/o;Landroidx/media3/exoplayer/source/preload/PreloadException;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :pswitch_2
    check-cast v4, Landroidx/media3/exoplayer/source/preload/BasePreloadManager;

    .line 155
    .line 156
    check-cast v3, Landroidx/media3/common/MediaItem;

    .line 157
    .line 158
    check-cast v2, Lo3/o;

    .line 159
    .line 160
    check-cast v1, Landroidx/media3/exoplayer/source/preload/PreloadException;

    .line 161
    .line 162
    invoke-static {v4, v3, v2, v1}, Landroidx/media3/exoplayer/source/preload/BasePreloadManager;->i(Landroidx/media3/exoplayer/source/preload/BasePreloadManager;Landroidx/media3/common/MediaItem;Lo3/o;Landroidx/media3/exoplayer/source/preload/PreloadException;)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    nop

    .line 167
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
