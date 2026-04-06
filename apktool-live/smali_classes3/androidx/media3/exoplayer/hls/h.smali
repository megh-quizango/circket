.class public final synthetic Landroidx/media3/exoplayer/hls/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:Ljava/lang/Object;

.field public final synthetic o:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p5, p0, Landroidx/media3/exoplayer/hls/h;->j:I

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/media3/exoplayer/hls/h;->n:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, Landroidx/media3/exoplayer/hls/h;->k:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, Landroidx/media3/exoplayer/hls/h;->l:I

    .line 8
    .line 9
    iput p3, p0, Landroidx/media3/exoplayer/hls/h;->m:I

    .line 10
    .line 11
    iput-object p6, p0, Landroidx/media3/exoplayer/hls/h;->o:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/hls/h;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/h;->n:Ljava/lang/Object;

    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 10
    .line 11
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/h;->o:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v5, v0

    .line 14
    check-cast v5, Ljava/io/IOException;

    .line 15
    .line 16
    move-object v6, p1

    .line 17
    check-cast v6, Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader$Listener;

    .line 18
    .line 19
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/h;->k:Ljava/lang/Object;

    .line 20
    .line 21
    iget v3, p0, Landroidx/media3/exoplayer/hls/h;->l:I

    .line 22
    .line 23
    iget v4, p0, Landroidx/media3/exoplayer/hls/h;->m:I

    .line 24
    .line 25
    invoke-static/range {v1 .. v6}, Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader;->e(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;Ljava/lang/Object;IILjava/io/IOException;Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader$Listener;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_0
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/h;->n:Ljava/lang/Object;

    .line 30
    .line 31
    move-object v1, v0

    .line 32
    check-cast v1, Landroidx/media3/common/MediaItem;

    .line 33
    .line 34
    iget-object v0, p0, Landroidx/media3/exoplayer/hls/h;->o:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v5, v0

    .line 37
    check-cast v5, Landroidx/media3/common/Metadata;

    .line 38
    .line 39
    move-object v6, p1

    .line 40
    check-cast v6, Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader$Listener;

    .line 41
    .line 42
    iget-object v2, p0, Landroidx/media3/exoplayer/hls/h;->k:Ljava/lang/Object;

    .line 43
    .line 44
    iget v3, p0, Landroidx/media3/exoplayer/hls/h;->l:I

    .line 45
    .line 46
    iget v4, p0, Landroidx/media3/exoplayer/hls/h;->m:I

    .line 47
    .line 48
    invoke-static/range {v1 .. v6}, Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader$PlayerListener;->f(Landroidx/media3/common/MediaItem;Ljava/lang/Object;IILandroidx/media3/common/Metadata;Landroidx/media3/exoplayer/hls/HlsInterstitialsAdsLoader$Listener;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
