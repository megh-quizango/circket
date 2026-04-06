.class public final Ls8/j6;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li8/b;


# instance fields
.field public final j:Ls8/p6;

.field public final k:Lg8/r;

.field public l:Ljava/io/Serializable;

.field public volatile m:Z


# direct methods
.method public constructor <init>(Ls8/p6;Lg8/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/j6;->j:Ls8/p6;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/j6;->k:Lg8/r;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls8/j6;->m:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Ls8/j6;->m:Z

    .line 7
    .line 8
    iget-object v0, p0, Ls8/j6;->j:Ls8/p6;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ls8/p6;->a(Ls8/j6;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Ls8/j6;->l:Ljava/io/Serializable;

    .line 15
    .line 16
    :cond_0
    return-void
.end method
