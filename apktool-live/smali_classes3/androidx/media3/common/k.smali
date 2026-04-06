.class public final synthetic Landroidx/media3/common/k;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lo3/a0;


# instance fields
.field public final synthetic j:Landroidx/media3/common/SimpleBasePlayer;

.field public final synthetic k:Landroidx/media3/common/SimpleBasePlayer$State;

.field public final synthetic l:Ljava/util/List;

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/SimpleBasePlayer;Landroidx/media3/common/SimpleBasePlayer$State;Ljava/util/List;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/media3/common/k;->j:Landroidx/media3/common/SimpleBasePlayer;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/media3/common/k;->k:Landroidx/media3/common/SimpleBasePlayer$State;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/media3/common/k;->l:Ljava/util/List;

    .line 9
    .line 10
    iput p4, p0, Landroidx/media3/common/k;->m:I

    .line 11
    .line 12
    iput p5, p0, Landroidx/media3/common/k;->n:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Landroidx/media3/common/k;->m:I

    .line 2
    .line 3
    iget v1, p0, Landroidx/media3/common/k;->n:I

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/media3/common/k;->j:Landroidx/media3/common/SimpleBasePlayer;

    .line 6
    .line 7
    iget-object v3, p0, Landroidx/media3/common/k;->k:Landroidx/media3/common/SimpleBasePlayer$State;

    .line 8
    .line 9
    iget-object v4, p0, Landroidx/media3/common/k;->l:Ljava/util/List;

    .line 10
    .line 11
    invoke-static {v2, v3, v4, v0, v1}, Landroidx/media3/common/SimpleBasePlayer;->v(Landroidx/media3/common/SimpleBasePlayer;Landroidx/media3/common/SimpleBasePlayer$State;Ljava/util/List;II)Landroidx/media3/common/SimpleBasePlayer$State;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
