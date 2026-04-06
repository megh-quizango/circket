.class public final synthetic Landroidx/media3/exoplayer/source/preload/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:Landroidx/media3/exoplayer/source/preload/PreCacheHelper;

.field public final synthetic k:J

.field public final synthetic l:J


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/source/preload/PreCacheHelper;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/l;->j:Landroidx/media3/exoplayer/source/preload/PreCacheHelper;

    .line 5
    .line 6
    iput-wide p2, p0, Landroidx/media3/exoplayer/source/preload/l;->k:J

    .line 7
    .line 8
    iput-wide p4, p0, Landroidx/media3/exoplayer/source/preload/l;->l:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/preload/l;->k:J

    .line 2
    .line 3
    iget-wide v2, p0, Landroidx/media3/exoplayer/source/preload/l;->l:J

    .line 4
    .line 5
    iget-object v4, p0, Landroidx/media3/exoplayer/source/preload/l;->j:Landroidx/media3/exoplayer/source/preload/PreCacheHelper;

    .line 6
    .line 7
    invoke-static {v4, v0, v1, v2, v3}, Landroidx/media3/exoplayer/source/preload/PreCacheHelper;->b(Landroidx/media3/exoplayer/source/preload/PreCacheHelper;JJ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
