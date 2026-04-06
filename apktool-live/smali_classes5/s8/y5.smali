.class public final Ls8/y5;
.super Ljava/util/concurrent/atomic/AtomicBoolean;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final j:Lg8/r;

.field public final k:Ls8/z5;

.field public final l:Ls8/x5;

.field public m:Li8/b;


# direct methods
.method public constructor <init>(Lg8/r;Ls8/z5;Ls8/x5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/y5;->j:Lg8/r;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/y5;->k:Ls8/z5;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/y5;->l:Ls8/x5;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 6

    .line 1
    iget-object v0, p0, Ls8/y5;->m:Li8/b;

    .line 2
    .line 3
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_5

    .line 13
    .line 14
    iget-object v0, p0, Ls8/y5;->k:Ls8/z5;

    .line 15
    .line 16
    iget-object v1, p0, Ls8/y5;->l:Ls8/x5;

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v2, v0, Ls8/z5;->o:Ls8/x5;

    .line 20
    .line 21
    if-eqz v2, :cond_4

    .line 22
    .line 23
    if-eq v2, v1, :cond_0

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget-wide v2, v1, Ls8/x5;->l:J

    .line 27
    .line 28
    const-wide/16 v4, 0x1

    .line 29
    .line 30
    sub-long/2addr v2, v4

    .line 31
    iput-wide v2, v1, Ls8/x5;->l:J

    .line 32
    .line 33
    const-wide/16 v4, 0x0

    .line 34
    .line 35
    cmp-long v2, v2, v4

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    iget-boolean v2, v1, Ls8/x5;->m:Z

    .line 40
    .line 41
    if-nez v2, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iget-wide v2, v0, Ls8/z5;->l:J

    .line 45
    .line 46
    cmp-long v2, v2, v4

    .line 47
    .line 48
    if-nez v2, :cond_2

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ls8/z5;->e(Ls8/x5;)V

    .line 51
    .line 52
    .line 53
    monitor-exit v0

    .line 54
    return-void

    .line 55
    :catchall_0
    move-exception v1

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    new-instance v2, Ll8/g;

    .line 58
    .line 59
    invoke-direct {v2}, Ll8/g;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object v2, v1, Ls8/x5;->k:Ll8/g;

    .line 63
    .line 64
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    iget-object v3, v0, Ls8/z5;->n:Lg8/v;

    .line 66
    .line 67
    iget-wide v4, v0, Ls8/z5;->l:J

    .line 68
    .line 69
    iget-object v0, v0, Ls8/z5;->m:Ljava/util/concurrent/TimeUnit;

    .line 70
    .line 71
    invoke-virtual {v3, v1, v4, v5, v0}, Lg8/v;->d(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v2, v0}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    :goto_0
    :try_start_1
    monitor-exit v0

    .line 80
    return-void

    .line 81
    :cond_4
    :goto_1
    monitor-exit v0

    .line 82
    return-void

    .line 83
    :goto_2
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    throw v1

    .line 85
    :cond_5
    return-void
.end method

.method public final onComplete()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ls8/y5;->k:Ls8/z5;

    .line 10
    .line 11
    iget-object v1, p0, Ls8/y5;->l:Ls8/x5;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ls8/z5;->d(Ls8/x5;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Ls8/y5;->j:Lg8/r;

    .line 17
    .line 18
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ls8/y5;->k:Ls8/z5;

    .line 10
    .line 11
    iget-object v1, p0, Ls8/y5;->l:Ls8/x5;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ls8/z5;->d(Ls8/x5;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Ls8/y5;->j:Lg8/r;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/y5;->j:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/y5;->m:Li8/b;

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
    iput-object p1, p0, Ls8/y5;->m:Li8/b;

    .line 10
    .line 11
    iget-object p1, p0, Ls8/y5;->j:Lg8/r;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
