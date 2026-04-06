.class public final synthetic Landroidx/media3/common/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lo3/a0;


# instance fields
.field public final synthetic j:Landroidx/media3/common/SimpleBasePlayer;

.field public final synthetic k:Ljava/util/List;

.field public final synthetic l:Landroidx/media3/common/SimpleBasePlayer$State;

.field public final synthetic m:I

.field public final synthetic n:J


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/SimpleBasePlayer;Ljava/util/List;Landroidx/media3/common/SimpleBasePlayer$State;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/common/l;->j:Landroidx/media3/common/SimpleBasePlayer;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/media3/common/l;->k:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/media3/common/l;->l:Landroidx/media3/common/SimpleBasePlayer$State;

    .line 9
    .line 10
    iput p4, p0, Landroidx/media3/common/l;->m:I

    .line 11
    .line 12
    iput-wide p5, p0, Landroidx/media3/common/l;->n:J

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 6

    .line 1
    iget v3, p0, Landroidx/media3/common/l;->m:I

    .line 2
    .line 3
    iget-wide v4, p0, Landroidx/media3/common/l;->n:J

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/media3/common/l;->j:Landroidx/media3/common/SimpleBasePlayer;

    .line 6
    .line 7
    iget-object v1, p0, Landroidx/media3/common/l;->k:Ljava/util/List;

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/media3/common/l;->l:Landroidx/media3/common/SimpleBasePlayer$State;

    .line 10
    .line 11
    invoke-static/range {v0 .. v5}, Landroidx/media3/common/SimpleBasePlayer;->a(Landroidx/media3/common/SimpleBasePlayer;Ljava/util/List;Landroidx/media3/common/SimpleBasePlayer$State;IJ)Landroidx/media3/common/SimpleBasePlayer$State;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
