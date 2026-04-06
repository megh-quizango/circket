.class public final Ls8/q9;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;
.implements Ljava/lang/Runnable;


# instance fields
.field public final j:Lg8/r;

.field public final k:J

.field public final l:I

.field public m:J

.field public n:Li8/b;

.field public o:Lc9/f;

.field public volatile p:Z


# direct methods
.method public constructor <init>(Lg8/r;JI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/q9;->j:Lg8/r;

    .line 5
    .line 6
    iput-wide p2, p0, Ls8/q9;->k:J

    .line 7
    .line 8
    iput p4, p0, Ls8/q9;->l:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Ls8/q9;->p:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/q9;->o:Lc9/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Ls8/q9;->o:Lc9/f;

    .line 7
    .line 8
    invoke-virtual {v0}, Lc9/f;->onComplete()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Ls8/q9;->j:Lg8/r;

    .line 12
    .line 13
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/q9;->o:Lc9/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Ls8/q9;->o:Lc9/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lc9/f;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Ls8/q9;->j:Lg8/r;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/q9;->o:Lc9/f;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Ls8/q9;->p:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget v0, p0, Ls8/q9;->l:I

    .line 10
    .line 11
    new-instance v1, Lc9/f;

    .line 12
    .line 13
    invoke-direct {v1, v0, p0}, Lc9/f;-><init>(ILjava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Ls8/q9;->o:Lc9/f;

    .line 17
    .line 18
    iget-object v0, p0, Ls8/q9;->j:Lg8/r;

    .line 19
    .line 20
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    move-object v0, v1

    .line 24
    :cond_0
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lc9/f;->onNext(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-wide v1, p0, Ls8/q9;->m:J

    .line 30
    .line 31
    const-wide/16 v3, 0x1

    .line 32
    .line 33
    add-long/2addr v1, v3

    .line 34
    iput-wide v1, p0, Ls8/q9;->m:J

    .line 35
    .line 36
    iget-wide v3, p0, Ls8/q9;->k:J

    .line 37
    .line 38
    cmp-long p1, v1, v3

    .line 39
    .line 40
    if-ltz p1, :cond_1

    .line 41
    .line 42
    const-wide/16 v1, 0x0

    .line 43
    .line 44
    iput-wide v1, p0, Ls8/q9;->m:J

    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    iput-object p1, p0, Ls8/q9;->o:Lc9/f;

    .line 48
    .line 49
    invoke-virtual {v0}, Lc9/f;->onComplete()V

    .line 50
    .line 51
    .line 52
    iget-boolean p1, p0, Ls8/q9;->p:Z

    .line 53
    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    iget-object p1, p0, Ls8/q9;->n:Li8/b;

    .line 57
    .line 58
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/q9;->n:Li8/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Ls8/q9;->n:Li8/b;

    .line 10
    .line 11
    iget-object p1, p0, Ls8/q9;->j:Lg8/r;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final run()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls8/q9;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ls8/q9;->n:Li8/b;

    .line 6
    .line 7
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
