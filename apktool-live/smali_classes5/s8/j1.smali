.class public final Ls8/j1;
.super Lz8/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Ls8/k1;

.field public final l:J

.field public final m:Ljava/lang/Object;

.field public n:Z

.field public final o:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>(Ls8/k1;JLjava/lang/Object;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lz8/c;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ls8/j1;->o:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    .line 11
    iput-object p1, p0, Ls8/j1;->k:Ls8/k1;

    .line 12
    .line 13
    iput-wide p2, p0, Ls8/j1;->l:J

    .line 14
    .line 15
    iput-object p4, p0, Ls8/j1;->m:Ljava/lang/Object;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    iget-object v0, p0, Ls8/j1;->o:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Ls8/j1;->k:Ls8/k1;

    .line 12
    .line 13
    iget-wide v1, p0, Ls8/j1;->l:J

    .line 14
    .line 15
    iget-object v3, p0, Ls8/j1;->m:Ljava/lang/Object;

    .line 16
    .line 17
    iget-wide v4, v0, Ls8/k1;->n:J

    .line 18
    .line 19
    cmp-long v1, v1, v4

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    iget-object v0, v0, Ls8/k1;->j:Lz8/e;

    .line 24
    .line 25
    invoke-virtual {v0, v3}, Lz8/e;->onNext(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls8/j1;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ls8/j1;->n:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Ls8/j1;->a()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls8/j1;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Ls8/j1;->n:Z

    .line 11
    .line 12
    iget-object v0, p0, Ls8/j1;->k:Ls8/k1;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Ls8/k1;->onError(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Ls8/j1;->n:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Ls8/j1;->n:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Lz8/c;->dispose()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Ls8/j1;->a()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
